package o;

import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class om7 {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final boolean a(Throwable th, String str) {
            cr3.f(th, "throwable");
            cr3.f(str, "info");
            StackTraceElement[] stackTrace = th.getStackTrace();
            cr3.e(stackTrace, "throwable.stackTrace");
            for (StackTraceElement stackTraceElement : stackTrace) {
                if (stackTraceElement != null) {
                    String stackTraceElement2 = stackTraceElement.toString();
                    cr3.e(stackTraceElement2, "stackTraceElement.toString()");
                    if (StringsKt__StringsKt.R(stackTraceElement2, str, false, 2, null)) {
                        return true;
                    }
                }
            }
            return false;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final boolean a(Throwable th, String str) {
        return a.a(th, str);
    }
}
