package o;

import android.text.TextUtils;
import com.iab.omid.library.mmadbridge.adsession.CreativeType;
import com.iab.omid.library.mmadbridge.adsession.ImpressionType;
import com.iab.omid.library.mmadbridge.adsession.Owner;
/* loaded from: classes2.dex */
public abstract class zh9 {
    public static void a() {
        if (we5.b()) {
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

    public static void f(bf9 bf9Var) {
        i(bf9Var);
        g(bf9Var);
    }

    public static void g(bf9 bf9Var) {
        if (!bf9Var.u()) {
            return;
        }
        throw new IllegalStateException("AdSession is finished");
    }

    public static void h(bf9 bf9Var) {
        if (!bf9Var.z()) {
            return;
        }
        throw new IllegalStateException("AdSession is started");
    }

    public static void i(bf9 bf9Var) {
        if (bf9Var.z()) {
            return;
        }
        throw new IllegalStateException("AdSession is not started");
    }

    public static void j(bf9 bf9Var) {
        if (bf9Var.x()) {
            return;
        }
        throw new IllegalStateException("Impression event is not expected from the Native AdSession");
    }

    public static void k(bf9 bf9Var) {
        if (bf9Var.y()) {
            return;
        }
        throw new IllegalStateException("Cannot create MediaEvents for JavaScript AdSession");
    }

    public static void l(bf9 bf9Var) {
        if (bf9Var.w().q() == null) {
            return;
        }
        throw new IllegalStateException("AdEvents already exists for AdSession");
    }

    public static void m(bf9 bf9Var) {
        if (bf9Var.w().r() == null) {
            return;
        }
        throw new IllegalStateException("MediaEvents already exists for AdSession");
    }
}
