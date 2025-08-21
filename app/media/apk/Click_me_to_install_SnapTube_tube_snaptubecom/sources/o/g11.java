package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.extractor.pluginlib.utils.PluginContextUtil;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.base.config.GlobalConfig;
import o.jh4;
/* loaded from: classes4.dex */
public final class g11 implements jh4 {
    public final boolean a;

    public g11(boolean z) {
        this.a = z;
    }

    public static final Integer b() {
        return Integer.valueOf(nb6.a());
    }

    @Override // java.lang.Runnable
    public void run() {
        Context y = PhoenixApplication.y();
        ze7 ze7Var = ze7.a;
        cr3.e(y, "context");
        ze7Var.b(y);
        GlobalConfig.setAppContext(y);
        j78.d(y);
        if (this.a) {
            GlobalConfig.setRandomId(new GlobalConfig.a() { // from class: o.f11
                @Override // com.wandoujia.base.config.GlobalConfig.a
                public final Object get() {
                    Integer b;
                    b = g11.b();
                    return b;
                }
            });
            PluginContextUtil.setAppContext(y);
        }
    }

    @Override // o.vg3
    public String tag() {
        return "ConfigInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
