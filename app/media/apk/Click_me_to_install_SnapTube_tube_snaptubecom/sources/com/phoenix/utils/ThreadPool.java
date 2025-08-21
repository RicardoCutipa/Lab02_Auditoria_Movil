package com.phoenix.utils;

import com.wandoujia.base.utils.ThreadPool;
/* loaded from: classes3.dex */
public class ThreadPool {

    /* loaded from: classes3.dex */
    public enum Priority {
        NORMAL,
        LOW
    }

    public static void a(Runnable runnable) {
        b(runnable, Priority.NORMAL);
    }

    public static void b(Runnable runnable, Priority priority) {
        ThreadPool.Priority priority2 = ThreadPool.Priority.NORMAL;
        if (priority == Priority.LOW) {
            priority2 = ThreadPool.Priority.LOW;
        }
        com.wandoujia.base.utils.ThreadPool.b(runnable, priority2);
    }
}
