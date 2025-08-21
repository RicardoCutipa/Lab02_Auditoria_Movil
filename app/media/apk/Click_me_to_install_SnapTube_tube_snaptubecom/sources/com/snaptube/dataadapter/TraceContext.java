package com.snaptube.dataadapter;

import com.snaptube.dataadapter.youtube.YouTubeResponse;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class TraceContext {
    public static final String TYPE_EXCEPTION = "exception";
    public static final String TYPE_HTTP_RESPONSE = "http_response";
    public static final String TYPE_LOG = "log";
    private YouTubeResponse youTubeResponse;
    private static final ThreadLocal<TraceContext> traceContextThreadLocal = new ThreadLocal<>();
    private static boolean sEnable = false;
    private final List<TraceItem> items = new ArrayList();
    private int id = 0;

    /* loaded from: classes3.dex */
    public static final class TraceItem {
        private final int id;
        private final String message;
        private final long timestamp;
        private final String type;

        public TraceItem(int i, String str, long j, String str2) {
            this.id = i;
            this.type = str;
            this.timestamp = j;
            this.message = str2;
        }

        public boolean equals(Object obj) {
            if (obj == this) {
                return true;
            }
            if (!(obj instanceof TraceItem)) {
                return false;
            }
            TraceItem traceItem = (TraceItem) obj;
            if (getId() != traceItem.getId() || getTimestamp() != traceItem.getTimestamp()) {
                return false;
            }
            String type = getType();
            String type2 = traceItem.getType();
            if (type != null ? !type.equals(type2) : type2 != null) {
                return false;
            }
            String message = getMessage();
            String message2 = traceItem.getMessage();
            if (message != null ? message.equals(message2) : message2 == null) {
                return true;
            }
            return false;
        }

        public int getId() {
            return this.id;
        }

        public String getMessage() {
            return this.message;
        }

        public long getTimestamp() {
            return this.timestamp;
        }

        public String getType() {
            return this.type;
        }

        public int hashCode() {
            int hashCode;
            long timestamp = getTimestamp();
            String type = getType();
            int id = (((getId() + 59) * 59) + ((int) (timestamp ^ (timestamp >>> 32)))) * 59;
            int i = 43;
            if (type == null) {
                hashCode = 43;
            } else {
                hashCode = type.hashCode();
            }
            int i2 = id + hashCode;
            String message = getMessage();
            int i3 = i2 * 59;
            if (message != null) {
                i = message.hashCode();
            }
            return i3 + i;
        }

        public String toString() {
            int id = getId();
            String type = getType();
            long timestamp = getTimestamp();
            String message = getMessage();
            return "TraceContext.TraceItem(id=" + id + ", type=" + type + ", timestamp=" + timestamp + ", message=" + message + ")";
        }
    }

    private TraceContext() {
    }

    public static void add(String str, String str2) {
        if (sEnable) {
            TraceContext current = current();
            List<TraceItem> list = current.items;
            int i = current.id;
            current.id = i + 1;
            list.add(new TraceItem(i, str, System.currentTimeMillis(), str2));
        }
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
        Throwable originCause;
        if (sEnable && (originCause = getOriginCause(th)) != null) {
            StringWriter stringWriter = new StringWriter();
            PrintWriter printWriter = new PrintWriter(stringWriter);
            originCause.printStackTrace(printWriter);
            printWriter.flush();
            add("exception", stringWriter.toString());
        }
    }

    public static List<TraceItem> getItems() {
        return current().items;
    }

    private static Throwable getOriginCause(Throwable th) {
        while (th != null && th.getCause() != null) {
            th = th.getCause();
        }
        return th;
    }

    public static void http(String str) {
        add("http_response", str);
    }

    public static void log(String str) {
        add("log", str);
    }

    public static void reset() {
        traceContextThreadLocal.remove();
    }

    public static void setEnable(boolean z) {
        sEnable = z;
    }

    public YouTubeResponse getYouTubeResponse() {
        return this.youTubeResponse;
    }

    public void setYouTubeResponse(YouTubeResponse youTubeResponse) {
        this.youTubeResponse = youTubeResponse;
    }
}
