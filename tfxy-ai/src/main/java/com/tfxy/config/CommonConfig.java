package com.tfxy.config;

import com.tfxy.repositroy.RedisChatMemoryStore;
import dev.langchain4j.community.store.embedding.redis.RedisEmbeddingStore;
import dev.langchain4j.data.document.Document;
import dev.langchain4j.data.document.DocumentSplitter;
import dev.langchain4j.data.document.loader.ClassPathDocumentLoader;
import dev.langchain4j.data.document.parser.TextDocumentParser;
import dev.langchain4j.data.document.parser.apache.pdfbox.ApachePdfBoxDocumentParser;
import dev.langchain4j.data.document.splitter.DocumentSplitters;
import dev.langchain4j.memory.ChatMemory;
import dev.langchain4j.memory.chat.ChatMemoryProvider;
import dev.langchain4j.memory.chat.MessageWindowChatMemory;
import dev.langchain4j.model.embedding.EmbeddingModel;
import dev.langchain4j.rag.content.retriever.ContentRetriever;
import dev.langchain4j.rag.content.retriever.EmbeddingStoreContentRetriever;
import dev.langchain4j.store.embedding.EmbeddingStore;
import dev.langchain4j.store.embedding.EmbeddingStoreIngestor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.data.redis.core.StringRedisTemplate;

import java.util.List;


@Configuration
public class CommonConfig {

    @Autowired
    private RedisChatMemoryStore redisChatMemoryStore;
    @Autowired
    private EmbeddingModel embeddingModel;
    @Autowired
    private RedisEmbeddingStore redisEmbeddingStore;
    @Autowired
    StringRedisTemplate redisTemplate;

    //向量数据库
    //1.根据url路径加载,
//        List<Document> documents = UrlDocumentLoader.load("https://raw.githubusercontent.com");
    //2.根据本地磁盘绝对路径加载
//        List<Document> documents = FileSystemDocumentLoader.loadDocuments("D:\\langchain\\content");
    //@Bean
    public EmbeddingStore store(){

        //加载文档到内存
        //3.相对于类路径加载                                                                         //new ApachePdfBoxDocumentParser()
        List<Document> documents = ClassPathDocumentLoader.loadDocuments("content",new TextDocumentParser());
        //构建向量数据库操作对象，操作的是内存版本的简易向量数据库
        //InMemoryEmbeddingStore store = new InMemoryEmbeddingStore();

        //?构建文档分割器对象
        DocumentSplitter ds = DocumentSplitters.recursive(500,100);
        //构建一个EmbeddingStore对象,完成文本数据的切割，向量话，存储
        EmbeddingStoreIngestor  ingestor = EmbeddingStoreIngestor.builder()
                //.embeddingStore(store)
                .embeddingStore(redisEmbeddingStore) //?使用redis数据库存储
                                                     //!替代内存数据库store
                .documentSplitter(ds) //?文档分割器对象
                .embeddingModel(embeddingModel) //?向量化模型对象
                .build();
        ingestor.ingest(documents);

        return redisEmbeddingStore;
    }
    //构建ContentRetriever对象
    @Bean
    public ContentRetriever contentRetriever(/*@Qualifier("store") EmbeddingStore store*/){
        return EmbeddingStoreContentRetriever.builder()
                //.embeddingStore(store)//设置向量数据库操作对象
                .embeddingStore(redisEmbeddingStore) //?使用redis数据库存储
                .minScore(0.5)//设置最小分数
                .maxResults(3)//设置最大检索结果数量
                .embeddingModel(embeddingModel) //?向量化模型对象
                .build();
    }


    //创建会话记忆对象
    @Bean
    public ChatMemoryProvider chatMemoryProvider(){
        ChatMemoryProvider chatMemoryProvider = new ChatMemoryProvider() {
            @Override
            public ChatMemory get(Object memoryId) {
                return MessageWindowChatMemory.builder()
                        .id(memoryId)
                        .maxMessages(20)
                        .chatMemoryStore(redisChatMemoryStore)//配置ChatMemoryStore
                        .build();
            }
        };
        return chatMemoryProvider;
    }

    //设置会话记忆对象
    @Bean
    public ChatMemory chatMemory(){
        return MessageWindowChatMemory.builder()
                .maxMessages(20) //最大保存的会话记录数量（token）
                .build();
    }

//    @Bean
//    public ConsultantService consultantService(OpenAiChatModel openAiChatModel,
//                                               OpenAiStreamingChatModel openAiStreamingChatModel,
//                                               ChatMemoryProvider chatMemoryProvider,
//                                               ContentRetriever contentRetriever,
//                                               ReservationTool reservationTool) {
//        // 手动构建 AiService 代理，精确绑定所需组件
//        return AiServices.builder(ConsultantService.class)
//                .chatModel(openAiChatModel)
//                .streamingChatModel(openAiStreamingChatModel)
//                .chatMemoryProvider(chatMemoryProvider)
//                .contentRetriever(contentRetriever)
//                .tools(reservationTool)
//                .build();
//    }
//    @Autowired
//    private OpenAiChatModel openAiChatModel;
//
//    @Autowired
//    private OpenAiStreamingChatModel openAiStreamingChatModel;
//
//    @Bean
//    public ConsultantService consultantService() {
//        ConsultantService cs = AiServices.builder(ConsultantService.class)
//                .chatModel(openAiChatModel)
//                .streamingChatModel(openAiStreamingChatModel)
//                .build();
//        return cs;
//    }
}