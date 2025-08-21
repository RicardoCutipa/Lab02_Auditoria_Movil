package com.snaptube.plugin.extension.nonlifecycle.viewmodel;

import android.content.Context;
import android.os.Bundle;
import androidx.activity.result.ActivityResult;
import com.mbridge.msdk.c.h;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.player_guide.f;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader;
import com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import javax.inject.Inject;
import kotlin.Metadata;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.cr3;
import o.dd8;
import o.fb1;
import o.j24;
import o.k24;
import o.lv2;
import o.mv2;
import o.n6;
import o.nf1;
import o.o6;
import o.o7;
import o.qr7;
import o.r6;
import o.rd5;
import o.t6;
import o.tb;
import o.uv2;
import o.vu2;
import o.w3;
import o.yh;
import o.zc3;
import o.zd0;
@Metadata(d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 F2\u00020\u0001:\u0002GHB\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\r\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\fJC\u0010\u0016\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0010\u001a\u00020\b2\"\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u0011H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0016\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u001aR\"\u0010\"\u001a\u00020\u001b8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010*\u001a\u00020#8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\"\u00102\u001a\u00020+8\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\"\u0010:\u001a\u0002038\u0006@\u0006X\u0087.¢\u0006\u0012\n\u0004\b4\u00105\u001a\u0004\b6\u00107\"\u0004\b8\u00109R2\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u00020\u0012\u0012\u0004\u0012\u00020\u0013\u0012\u0006\u0012\u0004\u0018\u00010\u0014\u0012\u0004\u0012\u00020\n\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b;\u0010<R\u001c\u0010A\u001a\b\u0012\u0004\u0012\u00020>0=8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010@R\u0018\u0010E\u001a\u0004\u0018\u00010B8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bC\u0010D¨\u0006I"}, d2 = {"Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/AdRewardLoader;", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/RewardLoader;", "", "placementId", "Landroid/os/Bundle;", "frequencyExtraInfo", "<init>", "(Ljava/lang/String;Landroid/os/Bundle;)V", "Lo/j24;", "owner", "Lo/dd8;", "u", "(Lo/j24;)V", "onDestroy", "Landroid/content/Context;", "context", "lifecycleOwner", "Lkotlin/Function3;", "Lcom/snaptube/plugin/extension/nonlifecycle/viewmodel/RewardLoader$RewardedResult;", "", "Lnet/pubnative/mediation/request/model/PubnativeAdModel;", "pendingRewardRunnable", "d", "(Landroid/content/Context;Lo/j24;Lo/lv2;)V", com.snaptube.player_guide.c.a, "Ljava/lang/String;", "Landroid/os/Bundle;", "Lcom/snaptube/premium/ads/a;", "e", "Lcom/snaptube/premium/ads/a;", "getAdPreloadAgent", "()Lcom/snaptube/premium/ads/a;", "setAdPreloadAgent", "(Lcom/snaptube/premium/ads/a;)V", "adPreloadAgent", "Lo/zc3;", f.c, "Lo/zc3;", "getAdManager", "()Lo/zc3;", "setAdManager", "(Lo/zc3;)V", "adManager", "Lo/o7;", "g", "Lo/o7;", CampaignEx.JSON_KEY_AD_R, "()Lo/o7;", "setAdCache", "(Lo/o7;)V", "adCache", "Lo/tb;", h.a, "Lo/tb;", "s", "()Lo/tb;", "setAdRepositoryService", "(Lo/tb;)V", "adRepositoryService", "i", "Lo/lv2;", "Lo/t6;", "Landroid/content/Intent;", "j", "Lo/t6;", "rewardActivityLauncher", "Lo/qr7;", CampaignEx.JSON_KEY_AD_K, "Lo/qr7;", "rewardSubscription", "l", "a", "b", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class AdRewardLoader extends RewardLoader {
    public static final a l = new a(null);
    public final String c;
    public final Bundle d;
    @Inject
    public com.snaptube.premium.ads.a e;
    @Inject
    public zc3 f;
    @Inject
    public o7 g;
    @Inject
    public tb h;
    public lv2 i;
    public t6 j;
    public qr7 k;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void l(AdRewardLoader adRewardLoader);
    }

    /* loaded from: classes3.dex */
    public static final class c implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public c(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public AdRewardLoader(String str, Bundle bundle) {
        cr3.f(str, "placementId");
        this.c = str;
        this.d = bundle;
        ((b) fb1.a(PhoenixApplication.y())).l(this);
    }

    public static final void t(ActivityResult activityResult) {
    }

    public static final void y(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader
    public void d(Context context, j24 j24Var, lv2 lv2Var) {
        cr3.f(context, "context");
        cr3.f(j24Var, "lifecycleOwner");
        zd0.d(k24.a(j24Var), null, null, new AdRewardLoader$launchAdReward$1(this, j24Var, context, lv2Var, null), 3, null);
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader, o.jg1
    public void onDestroy(j24 j24Var) {
        cr3.f(j24Var, "owner");
        ProductionEnv.d("AdRewardLoader", "onDestroy: ");
        qr7 qr7Var = this.k;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        super.onDestroy(j24Var);
    }

    public final o7 r() {
        o7 o7Var = this.g;
        if (o7Var != null) {
            return o7Var;
        }
        cr3.w("adCache");
        return null;
    }

    public final tb s() {
        tb tbVar = this.h;
        if (tbVar != null) {
            return tbVar;
        }
        cr3.w("adRepositoryService");
        return null;
    }

    @Override // com.snaptube.plugin.extension.nonlifecycle.viewmodel.RewardLoader, o.jg1
    public void u(j24 j24Var) {
        cr3.f(j24Var, "owner");
        super.u(j24Var);
        ProductionEnv.d("AdRewardLoader", "onCreate: ");
        t6 registerForActivityResult = ((o6) j24Var).registerForActivityResult(new r6(), new n6() { // from class: o.dc
            @Override // o.n6
            public final void onActivityResult(Object obj) {
                AdRewardLoader.t((ActivityResult) obj);
            }
        });
        cr3.e(registerForActivityResult, "owner as ActivityResultC…) {\n      // no-op \n    }");
        this.j = registerForActivityResult;
        rx.c W = RxBus.d().c(1252, 1253, 1261).W(yh.c());
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.plugin.extension.nonlifecycle.viewmodel.AdRewardLoader$onCreate$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((RxBus.d) obj);
                return dd8.a;
            }

            public final void invoke(RxBus.d dVar) {
                String str;
                lv2 lv2Var;
                RewardLoader.RewardedResult rewardedResult;
                Object obj = dVar.d;
                str = AdRewardLoader.this.c;
                if (cr3.a(obj, str)) {
                    Object obj2 = dVar.d;
                    int i = dVar.a;
                    ProductionEnv.d("AdRewardLoader", "invoke: " + obj2 + ", " + i);
                    lv2Var = AdRewardLoader.this.i;
                    if (lv2Var != null) {
                        int i2 = dVar.a;
                        if (i2 == 1252) {
                            rewardedResult = RewardLoader.RewardedResult.REWARDED;
                        } else if (i2 != 1253) {
                            rewardedResult = RewardLoader.RewardedResult.UNKNOWN;
                        } else {
                            rewardedResult = RewardLoader.RewardedResult.UNREWARDED;
                        }
                        Integer valueOf = Integer.valueOf(dVar.b);
                        Object obj3 = dVar.e;
                        lv2Var.invoke(rewardedResult, valueOf, obj3 instanceof PubnativeAdModel ? (PubnativeAdModel) obj3 : null);
                    }
                    AdRewardLoader.this.i = null;
                }
            }
        };
        this.k = W.r0(new w3() { // from class: o.ec
            @Override // o.w3
            public final void call(Object obj) {
                AdRewardLoader.y(vu2.this, obj);
            }
        });
    }
}
