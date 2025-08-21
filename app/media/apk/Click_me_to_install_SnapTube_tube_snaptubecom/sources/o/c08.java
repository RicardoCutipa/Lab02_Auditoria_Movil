package o;

import android.content.res.Resources;
import java.lang.ref.WeakReference;
/* loaded from: classes.dex */
public final class c08 {
    public static final c08 a = new c08();
    public static volatile b08 b;

    public static final b08 a(Resources resources, WeakReference weakReference) {
        Resources b2;
        b08 b08Var;
        cr3.f(resources, "originResources");
        cr3.f(weakReference, "langSwitchRef");
        b08 b08Var2 = b;
        Resources resources2 = null;
        if (b08Var2 == null) {
            b2 = null;
        } else {
            b2 = b08Var2.b();
        }
        if (cr3.a(b2, resources) && (b08Var = b) != null) {
            return b08Var;
        }
        b08 b08Var3 = b;
        if (b08Var3 != null) {
            resources2 = b08Var3.b();
        }
        if (cr3.a(resources2, resources)) {
            b08 b08Var4 = b;
            if (b08Var4 == null) {
                b08 b08Var5 = new b08(resources, weakReference);
                b = b08Var5;
                return b08Var5;
            }
            return b08Var4;
        }
        b08 b08Var6 = new b08(resources, weakReference);
        b = b08Var6;
        return b08Var6;
    }
}
