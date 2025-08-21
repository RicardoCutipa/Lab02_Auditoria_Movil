package com.snaptube.ads_log_v2;

import com.snaptube.ads.base.AdsPos;
import com.snaptube.ads_log_v2.AdLogV2Event;
import o.ca8;
import o.cr3;
import o.dd8;
import o.di4;
import o.uc;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class AdImpressionSceneTrack {
    public static final AdImpressionSceneTrack a = new AdImpressionSceneTrack();

    public final void a(String str, uc ucVar) {
        cr3.f(str, "adsPos");
        cr3.f(ucVar, "validResult");
        b(str, ucVar, new vu2() { // from class: com.snaptube.ads_log_v2.AdImpressionSceneTrack$report$1
            public final void invoke(@NotNull AdLogV2Event.a aVar) {
                cr3.f(aVar, "it");
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AdLogV2Event.a) obj);
                return dd8.a;
            }
        });
    }

    public final void b(String str, uc ucVar, vu2 vu2Var) {
        cr3.f(str, "adsPos");
        cr3.f(ucVar, "validResult");
        cr3.f(vu2Var, "block");
        AdLogV2Event.a b = AdLogV2Event.a.b(AdLogV2Action.AD_IMPRESSION_SCENE_TRACK);
        vu2Var.invoke(b);
        b.g().j(b.k(str).P(ucVar.a()).O(ucVar.b()).a());
    }

    public final void c(final boolean z, uc ucVar) {
        cr3.f(ucVar, "validResult");
        String pos = AdsPos.INTERSTITIAL_LAUNCH.pos();
        cr3.e(pos, "INTERSTITIAL_LAUNCH.pos()");
        b(pos, ucVar, new vu2() { // from class: com.snaptube.ads_log_v2.AdImpressionSceneTrack$report$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AdLogV2Event.a) obj);
                return dd8.a;
            }

            public final void invoke(@NotNull AdLogV2Event.a aVar) {
                cr3.f(aVar, "it");
                aVar.x(di4.e(ca8.a("arg_bool", Boolean.valueOf(z))));
            }
        });
    }
}
