package o;

import android.content.Context;
import android.text.TextUtils;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.ads.splash.RewardSplashAdActivity;
import java.util.Map;
import o.wj7;
/* loaded from: classes3.dex */
public class o9 extends com.snaptube.player_guide.resAction.d {
    public final AppRes i;
    public final boolean j;

    /* loaded from: classes3.dex */
    public static final class a implements wj7 {
        public final /* synthetic */ Context a;
        public final /* synthetic */ o9 b;

        public a(Context context, o9 o9Var) {
            this.a = context;
            this.b = o9Var;
        }

        @Override // o.wj7
        public void a() {
            if (bs5.c(this.a)) {
                bs5.e(this.a, this.b.i.getLog().e, this.b.i.getBaseInfo().a, this.b.i.getGuideTask().f386o, this.b.i.getGuideTask().n);
            } else {
                NavigationManager.q0(this.a, this.b.h(), true);
            }
            RewardSplashAdActivity.r.c();
        }

        @Override // o.wj7
        public void j() {
            wj7.a.a(this);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public o9(AppRes appRes, Map map, boolean z) {
        super(appRes, map, z);
        cr3.f(appRes, "appRes");
        this.i = appRes;
        this.j = z;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean k() {
        if (super.k() && this.i.getLog() != null && !TextUtils.isEmpty(this.i.getLog().e)) {
            return true;
        }
        return false;
    }

    @Override // com.snaptube.player_guide.resAction.d
    public boolean l(Context context) {
        cr3.f(context, "context");
        if (super.l(context)) {
            return true;
        }
        RewardSplashAdActivity.a aVar = RewardSplashAdActivity.r;
        boolean q1 = NavigationManager.q1(context, aVar.b(context, true, "ad_guide_res", this.i.getGuideTask().q, null, null, !t()));
        if (q1) {
            aVar.a(new a(context, this));
        }
        return q1;
    }

    public final boolean t() {
        return cr3.a(this.i.getGuideTask().q, PlayerGuideAdPos.AD_POS_DOWNLOAD_OUTSIDE_REWARD.getName());
    }
}
