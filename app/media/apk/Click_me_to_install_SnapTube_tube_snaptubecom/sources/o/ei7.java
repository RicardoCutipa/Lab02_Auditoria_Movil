package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.sz;
/* loaded from: classes4.dex */
public final class ei7 implements sz {
    @Override // java.lang.Runnable
    public void run() {
        Context y = PhoenixApplication.y();
        r77.b().a(y);
        y.getSharedPreferences("pref.switches", 0);
        y.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        y.getSharedPreferences(fk5.a, 0);
        y.getSharedPreferences("com.snaptube.licensing", 0);
        y.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
        ProductionEnv.checkBackdoorLoggerEnable();
    }

    @Override // o.vg3
    public String tag() {
        return "SpPreloadTask";
    }

    @Override // o.vg3
    public Policy x() {
        return sz.a.a(this);
    }
}
