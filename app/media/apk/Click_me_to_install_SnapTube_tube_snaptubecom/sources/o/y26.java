package o;

import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import o.sz;
/* loaded from: classes4.dex */
public final class y26 implements sz {
    public final void a() {
        try {
            q60 i = new xi6().i(xm1.c);
            cr3.e(i, "RequestOptions()\n       …y(DiskCacheStrategy.DATA)");
            xi6 xi6Var = (xi6) i;
            for (String str : oh5.a.a()) {
                com.bumptech.glide.a.v(PhoenixApplication.y()).y(str).a(xi6Var).V0();
            }
        } catch (Exception e) {
            ProductionEnv.logException("Glide_ClassNotFoundException", e);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        a();
    }

    @Override // o.vg3
    public String tag() {
        return "PreloadOnlinePicTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
