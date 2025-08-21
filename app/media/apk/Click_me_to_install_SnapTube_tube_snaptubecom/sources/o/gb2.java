package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.common.HttpException;
import kotlin.Result;
import kotlin.text.StringsKt__StringsKt;
import o.w18;
/* loaded from: classes4.dex */
public final class gb2 {
    public static final gb2 a = new gb2();

    public static final boolean b(Throwable th) {
        return ka2.b(th);
    }

    public static final boolean c(String str) {
        if (str == null) {
            return false;
        }
        return TextUtils.equals("player", ab2.c(str));
    }

    public static final boolean e(Throwable th) {
        if (!(th instanceof HttpException) && !th.getClass().getName().equals("com.snaptube.extractor.pluginlib.common.HttpException")) {
            return false;
        }
        return true;
    }

    public static final boolean f(Integer num) {
        if (num == null || num.intValue() < 100 || num.intValue() > 199) {
            return false;
        }
        return true;
    }

    public static final boolean g(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsKt.R(str, "LOGIN_REQUIRED", false, 2, null);
    }

    public static final boolean h(Integer num) {
        if (num != null && num.intValue() == 12) {
            return true;
        }
        return false;
    }

    public static final boolean i(Throwable th) {
        return h(Integer.valueOf(ka2.a(th)));
    }

    public static final boolean j(Integer num) {
        if (num != null && num.intValue() == 14) {
            return true;
        }
        return false;
    }

    public static final boolean k(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsKt.R(str, "ERROR", false, 2, null);
    }

    public static final boolean l(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsKt.R(str, "LIVE_STREAM_OFFLINE", false, 2, null);
    }

    public static final boolean m(String str) {
        if (str == null) {
            return false;
        }
        return StringsKt__StringsKt.R(str, "UNPLAYABLE", false, 2, null);
    }

    public static final boolean n(Throwable th) {
        if (th != null) {
            return a.d(th);
        }
        return false;
    }

    public static final String o(String str) {
        String e = ab2.e(str, "extract_from");
        cr3.e(e, "removeQueryParameter(url…XTRACT_SOURCE_QUERY_NAME)");
        return e;
    }

    public final boolean d(Throwable th) {
        String message;
        cr3.f(th, "<this>");
        Throwable e = w18.e(th, new w18.b() { // from class: o.fb2
            @Override // o.w18.b
            public final boolean a(Throwable th2) {
                boolean e2;
                e2 = gb2.e(th2);
                return e2;
            }
        });
        if (e != null) {
            Integer p = p(e);
            if (p != null && p.intValue() == 401) {
                return true;
            }
            return false;
        }
        Exception f = w18.f(th);
        if (f != null && (message = f.getMessage()) != null && StringsKt__StringsKt.R(message, "error status 401", false, 2, null)) {
            return true;
        }
        return false;
    }

    public final Integer p(Throwable th) {
        Object m508constructorimpl;
        try {
            Result.a aVar = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl((Integer) ne6.n(th).b("getStatusCode").i());
        } catch (Throwable th2) {
            Result.a aVar2 = Result.Companion;
            m508constructorimpl = Result.m508constructorimpl(kotlin.c.a(th2));
        }
        if (Result.m513isFailureimpl(m508constructorimpl)) {
            m508constructorimpl = null;
        }
        return (Integer) m508constructorimpl;
    }
}
