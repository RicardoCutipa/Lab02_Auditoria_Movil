package e3;

import android.util.Log;
import com.nemo.vidmate.MyApplication;
import com.tencent.shadow.core.common.ILoggerFactory;
import com.tencent.shadow.core.common.Logger;
import com.tencent.shadow.core.common.LoggerFactory;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: AndroidLogLoggerFactory.java */
/* loaded from: classes.dex */
public final class a implements ILoggerFactory {

    /* renamed from: a  reason: collision with root package name */
    public final ConcurrentHashMap f1193a = new ConcurrentHashMap();

    /* compiled from: AndroidLogLoggerFactory.java */
    /* renamed from: e3.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0018a implements Logger {

        /* renamed from: b  reason: collision with root package name */
        public static final /* synthetic */ int f1194b = 0;

        /* renamed from: a  reason: collision with root package name */
        public String f1195a;

        static {
            new Random().nextInt();
        }

        public C0018a(String str) {
            this.f1195a = str;
        }

        public final void a(int i6, String str, Throwable th) {
            String valueOf = String.valueOf(this.f1195a);
            if (i6 != 1 && i6 == 2) {
                if (th == null) {
                    Log.w(valueOf, str);
                } else {
                    Log.w(valueOf, str, th);
                }
            }
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void debug(String str) {
            a(4, str, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void error(String str) {
            a(1, str, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final String getName() {
            return this.f1195a;
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void info(String str) {
            a(3, str, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final boolean isDebugEnabled() {
            return true;
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final boolean isErrorEnabled() {
            return true;
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final boolean isInfoEnabled() {
            return true;
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final boolean isTraceEnabled() {
            return true;
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final boolean isWarnEnabled() {
            return true;
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void report(String str) {
            if (!str.equals("EnterFinished") || MyApplication.f1034j == 0) {
                return;
            }
            LoggerFactory.getLogger(MyApplication.class).report("EnterFinished", new y2.b());
            MyApplication.f1034j = 0L;
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void report(String str, Map<String, String> map) {
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void report(String str, Map<String, String> map, Throwable th) {
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void trace(String str) {
            a(5, str, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void warn(String str) {
            a(2, str, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void debug(String str, Object obj) {
            a(4, u1.a.o(obj, str).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void error(String str, Object obj) {
            a(1, u1.a.o(obj, str).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void info(String str, Object obj) {
            a(3, u1.a.o(obj, str).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void trace(String str, Object obj) {
            a(5, u1.a.o(obj, str).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void warn(String str, Object obj) {
            a(2, u1.a.o(obj, str).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void debug(String str, Object obj, Object obj2) {
            a(4, u1.a.p(str, obj, obj2).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void error(String str, Object obj, Object obj2) {
            a(1, u1.a.p(str, obj, obj2).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void info(String str, Object obj, Object obj2) {
            a(3, u1.a.p(str, obj, obj2).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void trace(String str, Object obj, Object obj2) {
            a(5, u1.a.p(str, obj, obj2).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void warn(String str, Object obj, Object obj2) {
            a(2, u1.a.p(str, obj, obj2).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void debug(String str, Object... objArr) {
            a(4, u1.a.i(str, objArr).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void error(String str, Object... objArr) {
            a(1, u1.a.i(str, objArr).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void info(String str, Object... objArr) {
            a(3, u1.a.i(str, objArr).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void trace(String str, Object... objArr) {
            a(5, u1.a.i(str, objArr).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void warn(String str, Object... objArr) {
            a(2, u1.a.i(str, objArr).f1197a, null);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void debug(String str, Throwable th) {
            a(4, str, th);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void error(String str, Throwable th) {
            a(1, str, th);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void info(String str, Throwable th) {
            a(3, str, th);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void trace(String str, Throwable th) {
            a(5, str, th);
        }

        @Override // com.tencent.shadow.core.common.Logger
        public final void warn(String str, Throwable th) {
            a(2, str, th);
        }
    }

    static {
        new a();
    }

    @Override // com.tencent.shadow.core.common.ILoggerFactory
    public final Logger getLogger(String str) {
        Logger logger = (Logger) this.f1193a.get(str);
        if (logger != null) {
            return logger;
        }
        C0018a c0018a = new C0018a(str);
        Logger logger2 = (Logger) this.f1193a.putIfAbsent(str, c0018a);
        if (logger2 != null) {
            return logger2;
        }
        return c0018a;
    }
}
