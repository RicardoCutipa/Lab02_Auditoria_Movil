package com.snaptube.premium.preview.guide;

import android.app.Activity;
import android.content.Intent;
import android.content.SharedPreferences;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.player_guide.strategy.model.AppRes;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.preview.guide.pojo.SecondGuideInfo;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Map;
import kotlin.b;
import o.az3;
import o.cr3;
import o.ho3;
import o.i14;
import o.m03;
import o.nf1;
import o.pd1;
import o.tu2;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public final class LocalPlayGuideHelper {
    public static final a h = new a(null);
    public final Intent a;
    public final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.preview.guide.LocalPlayGuideHelper$playerGuide$2
        @Override // o.tu2
        public final IPlayerGuide invoke() {
            return m03.b0();
        }
    });
    public AppRes c;
    public SecondGuideInfo d;
    public PlayerGuideAdPos e;
    public AppRes f;
    public PlayerGuideAdPos g;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final int l() {
            return GlobalConfig.getGenericSharedPrefs().getInt("key_current_day_play_count", 0);
        }

        public final long m() {
            return GlobalConfig.getGenericSharedPrefs().getLong("key_direct_jump_gp_time", 0L);
        }

        public final PlayerGuideAdPos n(String str) {
            PlayerGuideAdPos playerGuideAdPos;
            String str2;
            if (cr3.a(str, "TYPE_AUDIO")) {
                playerGuideAdPos = PlayerGuideAdPos.AD_POS_LOCAL_PLAY_AUDIO_GP;
                str2 = "AD_POS_LOCAL_PLAY_AUDIO_GP";
            } else {
                playerGuideAdPos = PlayerGuideAdPos.AD_POS_LOCAL_PLAY_VIDEO_GP;
                str2 = "AD_POS_LOCAL_PLAY_VIDEO_GP";
            }
            cr3.e(playerGuideAdPos, str2);
            return playerGuideAdPos;
        }

        public final int o() {
            return GlobalConfig.getGenericSharedPrefs().getInt("key_second_app_check_trigger_count", 1);
        }

        public final int p() {
            return GlobalConfig.getGenericSharedPrefs().getInt("key_second_app_guide_trigger_count", 1);
        }

        public final long q() {
            return GlobalConfig.getGenericSharedPrefs().getLong("key_second_app_trigger_time", 0L);
        }

        public final SecondGuideInfo r(PlayerGuideAdPos playerGuideAdPos) {
            JSONObject jSONObject;
            JSONObject optJSONObject;
            IPlayerGuideConfig.a g = m03.b0().c().g(playerGuideAdPos);
            if (g != null && (jSONObject = g.c) != null && (optJSONObject = jSONObject.optJSONObject("secondary_guide_info")) != null) {
                return new SecondGuideInfo(optJSONObject.optInt("days_since_first_app_installed", 60), optJSONObject.optInt("trigger_max_count_in_day", 5), optJSONObject.optInt("trigger_start_pos", 1), optJSONObject.optInt("trigger_interval", 1), optJSONObject.optBoolean("prioritize_active", true), optJSONObject.optString("sub_adpos_new"), optJSONObject.optString("sub_adpos"));
            }
            return null;
        }

        public final void s(int i) {
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            SharedPreferences.Editor edit = genericSharedPrefs.edit();
            cr3.e(edit, "editor");
            edit.putInt("key_current_day_play_count", i);
            edit.apply();
        }

        public final void t(long j) {
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            SharedPreferences.Editor edit = genericSharedPrefs.edit();
            cr3.e(edit, "editor");
            edit.putLong("key_direct_jump_gp_time", j);
            edit.apply();
        }

        public final void u(int i) {
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            SharedPreferences.Editor edit = genericSharedPrefs.edit();
            cr3.e(edit, "editor");
            edit.putInt("key_second_app_check_trigger_count", i);
            edit.apply();
        }

        public final void v(int i) {
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            SharedPreferences.Editor edit = genericSharedPrefs.edit();
            cr3.e(edit, "editor");
            edit.putInt("key_second_app_guide_trigger_count", i);
            edit.apply();
        }

        public final void w(long j) {
            SharedPreferences genericSharedPrefs = GlobalConfig.getGenericSharedPrefs();
            cr3.e(genericSharedPrefs, "getGenericSharedPrefs()");
            SharedPreferences.Editor edit = genericSharedPrefs.edit();
            cr3.e(edit, "editor");
            edit.putLong("key_second_app_trigger_time", j);
            edit.apply();
        }

        public final void x(Activity activity) {
            Intent intent;
            if (activity != null && (intent = activity.getIntent()) != null && intent.getBooleanExtra("extra_is_secret_media", false)) {
                return;
            }
            s(l() + 1);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public LocalPlayGuideHelper(Intent intent) {
        this.a = intent;
    }

    public final boolean a(PlayerGuideAdPos playerGuideAdPos, AppRes appRes) {
        String str;
        AppRes.a baseInfo = appRes.getBaseInfo();
        if (baseInfo != null) {
            str = baseInfo.a;
        } else {
            str = null;
        }
        if (ho3.k(GlobalConfig.getAppContext(), str)) {
            return l().w(playerGuideAdPos, az3.a.j(playerGuideAdPos, str, k(), 0L));
        }
        return false;
    }

    public final boolean b(PlayerGuideAdPos playerGuideAdPos) {
        SecondGuideInfo secondGuideInfo;
        AppRes i;
        if (this.c != null && (secondGuideInfo = this.d) != null && (i = l().i(playerGuideAdPos)) != null && i.getBaseInfo() != null) {
            String str = i.getBaseInfo().a;
            cr3.e(str, "firstAppRes.baseInfo.packageName");
            if (n(str, secondGuideInfo.getDaysSinceFirstAppInstalled())) {
                return false;
            }
            a aVar = h;
            if (!p(aVar.q())) {
                aVar.u(1);
                aVar.v(1);
            }
            int o2 = aVar.o();
            int p = aVar.p();
            aVar.w(System.currentTimeMillis());
            aVar.u(aVar.o() + 1);
            int triggerMaxCountInDay = secondGuideInfo.getTriggerMaxCountInDay();
            ProductionEnv.d("LocalPlayGuideHelper", "secondAppCheckTriggerCount = " + o2 + " triggerGuideCount = " + p + " triggerMaxCountInDay = " + triggerMaxCountInDay);
            if (q(o2, secondGuideInfo.getTriggerStartPos(), secondGuideInfo.getTriggerInterval()) && p <= secondGuideInfo.getTriggerMaxCountInDay()) {
                aVar.v(aVar.p() + 1);
                return true;
            }
        }
        return false;
    }

    public final boolean c(PlayerGuideAdPos playerGuideAdPos, Map map) {
        cr3.f(playerGuideAdPos, "guidePos");
        cr3.f(map, SnapAdConstants.KEY_PARAMS);
        if (b(playerGuideAdPos)) {
            return l().h(this.e, map, null);
        }
        return false;
    }

    public final boolean d(PlayerGuideAdPos playerGuideAdPos, Map map) {
        cr3.f(playerGuideAdPos, "guidePos");
        cr3.f(map, SnapAdConstants.KEY_PARAMS);
        if (GlobalConfig.getFirstLaunchAppDay() > 1) {
            return false;
        }
        if (f()) {
            NavigationManager.h0(GlobalConfig.getAppContext());
            return true;
        }
        return l().h(playerGuideAdPos, map, null);
    }

    public final boolean e(PlayerGuideAdPos playerGuideAdPos, Map map) {
        cr3.f(playerGuideAdPos, "guidePos");
        cr3.f(map, SnapAdConstants.KEY_PARAMS);
        if (GlobalConfig.getFirstLaunchAppDay() <= 1) {
            return false;
        }
        a aVar = h;
        if (!p(aVar.m())) {
            aVar.s(0);
        }
        aVar.t(System.currentTimeMillis());
        if (!cr3.a(j(), "myfiles_download") || g() || aVar.l() < 3) {
            return false;
        }
        return l().h(playerGuideAdPos, map, null);
    }

    public final boolean f() {
        return cr3.a(j(), "download_ok_notification");
    }

    public final boolean g() {
        return cr3.a(m(), "play_bar");
    }

    public final boolean h() {
        Intent intent;
        if (!cr3.a(m(), "play_bar") || (intent = this.a) == null || intent.getIntExtra("option_action", 0) != 0) {
            return false;
        }
        return true;
    }

    public final boolean i() {
        Intent intent;
        if (!cr3.a(j(), "offline_music_notification_bar") || (intent = this.a) == null || intent.getIntExtra("option_action", 0) != 0) {
            return false;
        }
        return true;
    }

    public final String j() {
        Intent intent = this.a;
        if (intent != null) {
            return intent.getStringExtra("from");
        }
        return null;
    }

    public final String k() {
        Intent intent = this.a;
        if (intent != null) {
            return intent.getStringExtra("file_path");
        }
        return null;
    }

    public final IPlayerGuide l() {
        Object value = this.b.getValue();
        cr3.e(value, "<get-playerGuide>(...)");
        return (IPlayerGuide) value;
    }

    public final String m() {
        Intent intent = this.a;
        if (intent != null) {
            return intent.getStringExtra("extra_trigger_tag");
        }
        return null;
    }

    public final boolean n(String str, int i) {
        int a2 = pd1.a(ho3.e(GlobalConfig.getAppContext(), str));
        ProductionEnv.d("LocalPlayGuideHelper", "distanceTodayFirstAppInstalled = " + a2 + "  daysSinceFirstAppInstalled = " + i);
        if ((-a2) < i) {
            return true;
        }
        return false;
    }

    public final void o(PlayerGuideAdPos playerGuideAdPos) {
        String str;
        String str2;
        String str3;
        cr3.f(playerGuideAdPos, "guidePos");
        SecondGuideInfo r = h.r(playerGuideAdPos);
        this.d = r;
        String str4 = null;
        if (r != null) {
            str = r.getSubAdpos();
        } else {
            str = null;
        }
        if (str != null) {
            SecondGuideInfo secondGuideInfo = this.d;
            if (secondGuideInfo != null) {
                str2 = secondGuideInfo.getSubAdpos();
            } else {
                str2 = null;
            }
            this.e = new PlayerGuideAdPos(str2, playerGuideAdPos.getName());
            this.c = l().q(l().c().g(this.e));
            SecondGuideInfo secondGuideInfo2 = this.d;
            if (secondGuideInfo2 != null) {
                str3 = secondGuideInfo2.getSubOldAdpos();
            } else {
                str3 = null;
            }
            if (str3 != null) {
                SecondGuideInfo secondGuideInfo3 = this.d;
                if (secondGuideInfo3 != null) {
                    str4 = secondGuideInfo3.getSubOldAdpos();
                }
                this.g = new PlayerGuideAdPos(str4, playerGuideAdPos.getName());
                this.f = l().q(l().c().g(this.g));
            }
        }
    }

    public final boolean p(long j) {
        if (j == 0 || pd1.a(j) == 0) {
            return true;
        }
        return false;
    }

    public final boolean q(int i, int i2, int i3) {
        ProductionEnv.d("LocalPlayGuideHelper", "matchTriggerCount triggerStartPos = " + i2 + " triggerInterval = " + i3);
        if (i == i2 || i3 == 0 || (i - i2) % (i3 + 1) == 0) {
            return true;
        }
        return false;
    }

    public final boolean r(PlayerGuideAdPos playerGuideAdPos) {
        cr3.f(playerGuideAdPos, "guidePos");
        if (h() || i() || !m03.b0().b(playerGuideAdPos)) {
            return false;
        }
        return l().w(playerGuideAdPos, az3.a.k(playerGuideAdPos, k(), 0L));
    }

    public final boolean s(boolean z) {
        SecondGuideInfo secondGuideInfo;
        PlayerGuideAdPos playerGuideAdPos;
        if (this.c != null && (secondGuideInfo = this.d) != null && ((secondGuideInfo == null || secondGuideInfo.getPrioritizeActive()) && !h() && !i())) {
            PlayerGuideAdPos playerGuideAdPos2 = this.e;
            cr3.c(playerGuideAdPos2);
            AppRes appRes = this.c;
            cr3.c(appRes);
            if (a(playerGuideAdPos2, appRes)) {
                return true;
            }
            if (!z && this.f != null && (playerGuideAdPos = this.g) != null) {
                cr3.c(playerGuideAdPos);
                AppRes appRes2 = this.f;
                cr3.c(appRes2);
                if (a(playerGuideAdPos, appRes2)) {
                    return true;
                }
            }
        }
        return false;
    }
}
