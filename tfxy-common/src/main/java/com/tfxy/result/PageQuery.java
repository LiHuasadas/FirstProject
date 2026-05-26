package com.tfxy.result;

import com.baomidou.mybatisplus.core.metadata.OrderItem;
import com.baomidou.mybatisplus.extension.plugins.pagination.Page;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Schema(description = "分页查询参数")
public class PageQuery {

    private Long pageNo = 1L;
    private Long pageSize = 10L;
    private String sortBy; //排序字段
    private Boolean isAsc =  true; //是否是升序

    public <T> Page<T> toMpPage(OrderItem...orders){
        //1.分页条件
        Page<T> p = Page.of(pageNo, pageSize);
        //2.排序条件
        //判断是否传递排序字段
        if(sortBy != null && !sortBy.isEmpty()){
            OrderItem orderItem = new OrderItem();
            orderItem.setColumn(sortBy).setAsc(isAsc);
            p.addOrder(orderItem);
            return p;
        }
        //再判断是否手动指定排序字段
        if(orders != null && orders.length > 0){
            p.addOrder(orders);
        }
        return p;
    }

    public <T> Page<T> toMpPageDefaultSortByCreateTimeDesc() {
        return toMpPage("create_time", false);
    }
    public <T> Page<T> toMpPageDefaultSortByUpdateTimeDesc() {
        return toMpPage("update_time", false);
    }
    public <T> Page<T> toMpPage(String defaultSortBy, boolean isAsc){
        OrderItem orderItem = new OrderItem();
        orderItem.setColumn(defaultSortBy).setAsc(isAsc);
        return this.toMpPage(orderItem);

    }
}
