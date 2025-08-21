package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.LpFirstLaunchCheck;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.app.PhoenixApplication;
import o.cp;
/* loaded from: classes3.dex */
public class q81 extends l81 {
    public final String g;

    /* loaded from: classes3.dex */
    public class a extends cp.a {
        public final /* synthetic */ Context b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(boolean z, Context context, String str, String str2) {
            super(z);
            this.b = context;
            this.c = str;
            this.d = str2;
        }

        @Override // o.cp.a
        public void b(boolean z) {
            boolean z2;
            if (ho3.k(this.b, "com.android.vending") && je2.c()) {
                z2 = true;
            } else {
                z2 = false;
            }
            boolean B = z35.B(this.b);
            if (z && B && z2) {
                NavigationManager.f0(PhoenixApplication.y(), this.c, this.d);
            }
        }
    }

    public q81(String str, String str2) {
        super("play_store", str, null);
        this.g = str2;
    }

    @Override // o.l81
    public boolean g() {
        if (super.g() && !TextUtils.isEmpty(this.g)) {
            return true;
        }
        return false;
    }

    @Override // o.l81
    public boolean h(Context context) {
        a aVar;
        co3.a(this.d);
        IPlayerGuideConfig.a p = m03.p(this.d);
        if (com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.USE_REFERRER_PROVIDER_WHEN_INSTALLED.getName(), Boolean.TRUE).booleanValue()) {
            com.snaptube.player_guide.e.a.c(this.d, this.c);
        }
        boolean booleanValue = com.snaptube.player_guide.h.b(p, IPlayerGuideConfig.Key.ENABLE_GP_GUIDE_TIP.getName(), Boolean.FALSE).booleanValue();
        String g = com.snaptube.player_guide.h.g(p, IPlayerGuideConfig.Key.GP_GUIDE_TIP_DESCRIPTION.getName(), "");
        String g2 = com.snaptube.player_guide.h.g(p, IPlayerGuideConfig.Key.GP_GUIDE_TIP_CTA.getName(), "");
        if (booleanValue && !TextUtils.isEmpty(g) && !TextUtils.isEmpty(g2)) {
            aVar = new a(true, context, g, g2);
            cp.a.a(aVar);
        } else {
            aVar = null;
        }
        boolean e = bs5.e(context, this.g, this.c, m03.r(this.d), m03.s(this.d));
        PlayerGuideAdPos playerGuideAdPos = this.d;
        if (playerGuideAdPos != null) {
            if (m03.M(playerGuideAdPos)) {
                m03.b0().e(m03.z(this.d));
            } else if (m03.L(this.d) && e) {
                LpFirstLaunchCheck.a.k(this.d);
            }
        }
        if (!e && aVar != null) {
            cp.a.f(aVar);
        }
        return e;
    }

    public q81(String str, String str2, PlayerGuideAdPos playerGuideAdPos) {
        super("play_store", str, playerGuideAdPos);
        this.g = str2;
    }
}
