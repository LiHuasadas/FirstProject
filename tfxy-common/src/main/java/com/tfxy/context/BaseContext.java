package com.tfxy.context;

import org.slf4j.MDC;

public class BaseContext {

//    public static ThreadLocal<Long> threadLocal = new ThreadLocal<>();
//
//    public static void setCurrentId(Long id){
//        threadLocal.set(id);
//    }
//
//    public static Long getCurrentId(){
//        return threadLocal.get();
//    }
//
//    public static void removeCurrentId(){
//        threadLocal.remove();
//    }

    // 用于普通请求
    private static final ThreadLocal<Long> THREAD_LOCAL = new ThreadLocal<>();
    // 用于可继承的上下文（支持线程池）
    private static final InheritableThreadLocal<Long> INHERITABLE_THREAD_LOCAL = new InheritableThreadLocal<>();
    public static void setCurrentId(Long userId) {
        THREAD_LOCAL.set(userId);
        INHERITABLE_THREAD_LOCAL.set(userId);
        MDC.put("USER_ID", userId != null ? userId.toString() : null);
    }
    public static Long getCurrentId() {
        Long userId = THREAD_LOCAL.get();
        if (userId == null) {
            userId = INHERITABLE_THREAD_LOCAL.get();
        }
        if (userId == null) {
            String userIdStr = MDC.get("USER_ID");
            if (userIdStr != null) {
                userId = Long.valueOf(userIdStr);
            }
        }
        return userId;
    }

    public static void removeCurrentId() {
        THREAD_LOCAL.remove();
        INHERITABLE_THREAD_LOCAL.remove();
        MDC.remove("USER_ID");
    }
}
