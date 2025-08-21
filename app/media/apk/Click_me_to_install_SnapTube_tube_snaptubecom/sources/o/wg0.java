package o;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.campaign.floating.CampaignFloatingView;
import com.snaptube.premium.campaign.floating.ScreenShotFloatingView;
import com.snaptube.premium.campaign.floating.base.BaseFloatingView;
import com.snaptube.premium.campaign.floating.base.FloatingViewType;
import com.snaptube.premium.campaign.model.MiniWindowConfig;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
/* loaded from: classes4.dex */
public class wg0 {
    public MiniWindowConfig a;

    /* loaded from: classes4.dex */
    public class a implements go2 {
        public a() {
        }

        @Override // o.go2
        public void a(BaseFloatingView baseFloatingView) {
            ProductionEnv.debugLog("CampaignManager", "onRemove");
        }

        @Override // o.go2
        public void b(BaseFloatingView baseFloatingView) {
            ProductionEnv.debugLog("CampaignManager", "onAdd view " + baseFloatingView);
            if (baseFloatingView instanceof CampaignFloatingView) {
                wg0.this.v("key.show_campaign_count");
                wg0.this.t("show");
            } else if (baseFloatingView instanceof ScreenShotFloatingView) {
                wg0.this.v("key.show_screen_count");
            }
        }

        @Override // o.go2
        public void onClick(View view) {
            wg0.this.j(view.getContext(), view);
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public static final wg0 a = new wg0();
    }

    public static wg0 i() {
        return b.a;
    }

    public static /* synthetic */ void o(Throwable th) {
        ProductionEnv.debugLog("CampaignManager", "error " + th);
    }

    public static /* synthetic */ void q(Throwable th) {
        ProductionEnv.debugLog("CampaignManager", "error subscribe: " + th);
    }

    public final int h(String str) {
        String string = Config.c0().getString(str, null);
        if (TextUtils.isEmpty(string)) {
            return 0;
        }
        try {
            int indexOf = string.indexOf(":");
            if (rd1.h(Long.parseLong(string.substring(0, indexOf)), System.currentTimeMillis())) {
                return Integer.parseInt(string.substring(indexOf + 1));
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return 0;
    }

    public final void j(Context context, View view) {
        do2.j().m();
        if (context != null && view != null && view.getId() == R.id.vg_campaign_content) {
            t("click");
            MiniWindowConfig.MiniWindowConfigData miniWindowConfigData = this.a.data;
            if (miniWindowConfigData != null) {
                NavigationManager.X0(context, miniWindowConfigData.link, miniWindowConfigData.campaignName, false, null, null, true);
            }
        }
    }

    public final void k() {
        if (PhoenixApplication.y().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getBoolean("key.switch_campaign", false)) {
            ((un) fb1.a(PhoenixApplication.y())).q0().a().x0(q18.c).W(yh.c()).s0(new w3() { // from class: o.rg0
                @Override // o.w3
                public final void call(Object obj) {
                    wg0.this.n((MiniWindowConfig) obj);
                }
            }, new w3() { // from class: o.sg0
                @Override // o.w3
                public final void call(Object obj) {
                    wg0.o((Throwable) obj);
                }
            });
            RxBus.d().c(1114).s0(new w3() { // from class: o.tg0
                @Override // o.w3
                public final void call(Object obj) {
                    wg0.this.p((RxBus.d) obj);
                }
            }, new w3() { // from class: o.ug0
                @Override // o.w3
                public final void call(Object obj) {
                    wg0.q((Throwable) obj);
                }
            });
        }
    }

    public void l() {
        do2.j().l(new a());
    }

    public final boolean m() {
        MiniWindowConfig miniWindowConfig = this.a;
        if (miniWindowConfig == null || !TextUtils.equals(miniWindowConfig.result, "ok") || this.a.data == null) {
            return false;
        }
        if (this.a.data.displayTimes <= h("key.show_campaign_count")) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void n(MiniWindowConfig miniWindowConfig) {
        this.a = miniWindowConfig;
        if (miniWindowConfig != null && TextUtils.equals(miniWindowConfig.result, "ok")) {
            r(this.a.data.imgUrl);
        }
    }

    public final /* synthetic */ void p(RxBus.d dVar) {
        new Handler().postDelayed(new Runnable() { // from class: o.vg0
            @Override // java.lang.Runnable
            public final void run() {
                wg0.this.u();
            }
        }, 400L);
    }

    public final void r(String str) {
        com.bumptech.glide.a.v(PhoenixApplication.y()).y(str).a((xi6) new xi6().i(xm1.c)).T0();
    }

    public final void s(String str) {
        Config.c0().edit().putString(str, System.currentTimeMillis() + ":1").apply();
    }

    public final void t(String str) {
        new ReportPropertyBuilder().setEventName("Dialog").setAction(str).setProperty("type", "DIALOG_TYPE_FLOAT").reportEvent();
    }

    public boolean u() {
        if (!m()) {
            return false;
        }
        do2.j().b(FloatingViewType.CAMPAIGN).p(this.a.data.description).o(this.a.data.imgUrl);
        return true;
    }

    public final void v(String str) {
        String string = Config.c0().getString(str, null);
        if (TextUtils.isEmpty(string)) {
            s(str);
            return;
        }
        try {
            int indexOf = string.indexOf(":");
            long parseLong = Long.parseLong(string.substring(0, indexOf));
            if (rd1.h(parseLong, System.currentTimeMillis())) {
                Config.c0().edit().putString(str, parseLong + ":" + (Integer.parseInt(string.substring(indexOf + 1)) + 1)).apply();
            } else {
                s(str);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public wg0() {
        k();
    }
}
