package o;

import android.content.Context;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads.mintegral.MintegralSdk;
import com.snaptube.ads.pangle.PangleSDK;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import kotlin.text.StringsKt__StringsKt;
import net.pubnative.mediation.config.PubnativeConfigManager;
import net.pubnative.mediation.config.model.PubnativeConfigModel;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import net.pubnative.mediation.config.model.PubnativePriorityRuleModel;
import o.jh4;
/* loaded from: classes4.dex */
public final class oe implements jh4 {
    public static final void c(final Context context, final oe oeVar) {
        cr3.f(oeVar, "this$0");
        PubnativeConfigManager.getInstance(context).getConfig(context, "7ea75bf2a9aedf2f86ae351283c1910cf273643bbf7bc1d9bc490c4f6e5bd0f5", null, new PubnativeConfigManager.Listener() { // from class: o.ne
            @Override // net.pubnative.mediation.config.PubnativeConfigManager.Listener
            public final void onConfigLoaded(PubnativeConfigModel pubnativeConfigModel) {
                oe.d(oe.this, context, pubnativeConfigModel);
            }
        });
    }

    public static final void d(oe oeVar, Context context, PubnativeConfigModel pubnativeConfigModel) {
        PubnativePlacementModel placement;
        Integer num;
        String str;
        cr3.f(oeVar, "this$0");
        if (pubnativeConfigModel != null && (placement = pubnativeConfigModel.getPlacement(AdsPos.INTERSTITIAL_LAUNCH.pos())) != null) {
            cr3.e(placement, "getPlacement(AdsPos.INTERSTITIAL_LAUNCH.pos())");
            for (PubnativePriorityRuleModel pubnativePriorityRuleModel : placement.priority_rules) {
                long currentTimeMillis = System.currentTimeMillis();
                String str2 = null;
                if (pubnativePriorityRuleModel != null && (str = pubnativePriorityRuleModel.network_code) != null) {
                    cr3.e(str, "network_code");
                    if (StringsKt__StringsKt.R(str, "pangle", false, 2, null) && wd.b("pangle")) {
                        PangleSDK.Companion companion = PangleSDK.c;
                        cr3.e(context, "context");
                        companion.c(context);
                    } else if (StringsKt__StringsKt.R(str, "vungle", false, 2, null) && wd.b("vungle")) {
                        qw8.m(context, null);
                    } else if (wd.b("mintegral") && (StringsKt__StringsKt.R(str, "_MTG", false, 2, null) || StringsKt__StringsKt.R(str, "mintegral", false, 2, null))) {
                        MintegralSdk mintegralSdk = MintegralSdk.a;
                        cr3.e(context, "context");
                        mintegralSdk.h(context);
                    }
                }
                String tag = oeVar.tag();
                if (pubnativePriorityRuleModel != null) {
                    num = Integer.valueOf(pubnativePriorityRuleModel.id);
                } else {
                    num = null;
                }
                if (pubnativePriorityRuleModel != null) {
                    str2 = pubnativePriorityRuleModel.network_code;
                }
                ProductionEnv.debugLog(tag, num + " " + str2 + " costTime = " + (System.currentTimeMillis() - currentTimeMillis));
            }
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        PhoenixApplication.B().x();
        final Context applicationContext = PhoenixApplication.B().getApplicationContext();
        o18.h(new Runnable() { // from class: o.me
            @Override // java.lang.Runnable
            public final void run() {
                oe.c(applicationContext, this);
            }
        });
    }

    @Override // o.vg3
    public String tag() {
        return "AdsManagerInitTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
