package com.snaptube.premium.search.plugin.log;

import androidx.annotation.Keep;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
@Keep
/* loaded from: classes4.dex */
public class TraceContext {
    public static final String TYPE_EXCEPTION = "exception";
    public static final String TYPE_HTTP_RESPONSE = "http_response";
    public static final String TYPE_LOG = "log";
    private static final ThreadLocal<TraceContext> traceContextThreadLocal = new ThreadLocal<>();
    private List<a> items = new ArrayList();
    private int id = 0;

    /* loaded from: classes4.dex */
    public static class a {
        public int a;
        public String b;
        public long c;
        public String d;

        public a(int i, String str, long j, String str2) {
            this.a = i;
            this.b = str;
            this.c = j;
            this.d = str2;
        }

        public int a() {
            return this.a;
        }

        public String b() {
            return this.d;
        }

        public long c() {
            return this.c;
        }

        public String d() {
            return this.b;
        }

        public String toString() {
            return "TraceContext.TraceItem(id=" + a() + ", type=" + d() + ", timestamp=" + c() + ", message=" + b() + ")";
        }
    }

    private TraceContext() {
    }

    public static void add(String str, String str2) {
        TraceContext current = current();
        List<a> list = current.items;
        int i = current.id;
        current.id = i + 1;
        list.add(new a(i, str, System.currentTimeMillis(), str2));
    }

    public static TraceContext current() {
        ThreadLocal<TraceContext> threadLocal = traceContextThreadLocal;
        TraceContext traceContext = threadLocal.get();
        if (traceContext == null) {
            TraceContext traceContext2 = new TraceContext();
            threadLocal.set(traceContext2);
            return traceContext2;
        }
        return traceContext;
    }

    public static void error(Throwable th) {
        StringWriter stringWriter = new StringWriter();
        PrintWriter printWriter = new PrintWriter(stringWriter);
        Throwable th2 = th;
        while (th2 != null) {
            th.printStackTrace(printWriter);
            th2 = th2.getCause();
            if (th2 != null) {
                printWriter.append("\n Caused by:\n");
            }
        }
        add("exception", stringWriter.toString());
    }

    public static void finish(int i) {
        List<a> list = current().items;
        if (list.size() > i) {
            current().items = new ArrayList(list.subList(0, i));
        }
    }

    public static List<a> getItems() {
        return current().items;
    }

    public static void http(String str) {
        add("http_response", str);
    }

    public static void log(String str) {
        add("log", str);
    }

    private static void reset() {
        traceContextThreadLocal.remove();
    }

    public static int start() {
        return current().items.size();
    }
}
