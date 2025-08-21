package o;

import android.text.TextUtils;
import com.iab.omid.library.vungle.adsession.CreativeType;
import com.iab.omid.library.vungle.adsession.ImpressionType;
import com.iab.omid.library.vungle.adsession.Owner;
/* loaded from: classes2.dex */
public abstract class bi9 {
    public static void a() {
        if (ve5.b()) {
            return;
        }
        throw new IllegalStateException("Method called before OM SDK activation");
    }

    public static void b(Owner owner, CreativeType creativeType, ImpressionType impressionType) {
        if (owner != Owner.NONE) {
            if (creativeType == CreativeType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            }
            if (impressionType == ImpressionType.DEFINED_BY_JAVASCRIPT && owner == Owner.NATIVE) {
                throw new IllegalArgumentException("ImpressionType/CreativeType can only be defined as DEFINED_BY_JAVASCRIPT if Impression Owner is JavaScript");
            }
            return;
        }
        throw new IllegalArgumentException("Impression owner is none");
    }

    public static void c(Object obj, String str) {
        if (obj != null) {
            return;
        }
        throw new IllegalArgumentException(str);
    }

    public static void d(String str, int i, String str2) {
        if (str.length() <= i) {
            return;
        }
        throw new IllegalArgumentException(str2);
    }

    public static void e(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return;
        }
        throw new IllegalArgumentException(str2);
    }

    public static void f(se9 se9Var) {
        h(se9Var);
        g(se9Var);
    }

    public static void g(se9 se9Var) {
        if (!se9Var.n()) {
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public static void h(se9 se9Var) {
        if (se9Var.r()) {
            return;
        }
        throw new IllegalStateException("AdSession is not started");
    }

    public static void i(se9 se9Var) {
        if (se9Var.q()) {
            return;
        }
        throw new IllegalStateException("Impression event is not expected from the Native AdSession");
    }

    public static void j(se9 se9Var) {
        if (se9Var.p().o() == null) {
            return;
        }
        throw new IllegalStateException("AdEvents already exists for AdSession");
    }
}
