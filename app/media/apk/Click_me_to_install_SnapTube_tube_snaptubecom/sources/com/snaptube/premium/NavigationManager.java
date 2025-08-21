package com.snaptube.premium;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.PendingIntent;
import android.content.ActivityNotFoundException;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.webkit.URLUtil;
import androidx.annotation.Keep;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import com.dayuwuxian.clean.base.CleanDetailActivity;
import com.dayuwuxian.clean.base.PhotoCleanDetailActivity;
import com.dayuwuxian.clean.ui.base.CleanBaseActivity;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.CleanActivity;
import com.snaptube.premium.activity.CleanSettingActivity;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.GPInstallTipActivity;
import com.snaptube.premium.activity.InsideScanActivity;
import com.snaptube.premium.activity.InstallGuideOverlayActivity;
import com.snaptube.premium.activity.LockFromInsideActivity;
import com.snaptube.premium.activity.MultiSelectActivity;
import com.snaptube.premium.activity.PhoneBoostActivity;
import com.snaptube.premium.activity.PlayerGuideActivity;
import com.snaptube.premium.activity.SwitchStorageActivity;
import com.snaptube.premium.activity.VaultActivity;
import com.snaptube.premium.activity.VideoPlaybackActivity;
import com.snaptube.premium.activity.VideoPlaybackActivityTransTheme;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.activity.YouTubeLoginActivity;
import com.snaptube.premium.activity.YoutubeVideoWebViewActivity;
import com.snaptube.premium.ads.SplashAdManager;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.youtube.popup.YtLoginPopFragment;
import com.snaptube.premium.hybrid.HybridWebViewActivity;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.mything.MyThingItem;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.preview.audio.LocalMediaPreviewActivity;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.snaptube.premium.search.local.VaultLocalSearchActivity;
import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import com.snaptube.premium.selfupgrade.normal.NormalUpdateActivity;
import com.snaptube.premium.sites.BookmarkActivity;
import com.snaptube.premium.sites.SpeeddialInfo;
import com.snaptube.premium.user.activity.MeAboutActivity;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.premium.vault.ui.ImagePreviewActivity;
import com.snaptube.premium.views.CommonPopupView;
import com.snaptube.premium.whatsapp.gallery.GalleryActivity;
import com.snaptube.search.view.SocialLoginPopupFragment;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.livechat.LiveChatManager;
import com.wandoujia.zendesk.ZendeskActivity;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.pubnative.mediation.adapter.model.FallbackNativeAdModel;
import o.bo6;
import o.cx6;
import o.dq3;
import o.e7;
import o.fa5;
import o.g6;
import o.gb9;
import o.gm8;
import o.h27;
import o.ho3;
import o.je2;
import o.l47;
import o.lr;
import o.m03;
import o.md9;
import o.nf2;
import o.nf3;
import o.og8;
import o.q45;
import o.q48;
import o.vv7;
import o.wc0;
import o.x54;
import o.xy2;
import o.yn5;
import o.zc0;
/* loaded from: classes2.dex */
public class NavigationManager {
    public static final String[] a = {"com.android.browser", "com.android.chrome", "com.sec.android.app.sbrowser"};
    public static String b = "from_music_shortcut";

    /* loaded from: classes2.dex */
    public class a implements b {
        public final /* synthetic */ String a;
        public final /* synthetic */ SpeeddialInfo b;
        public final /* synthetic */ boolean c;
        public final /* synthetic */ String d;
        public final /* synthetic */ String e;

        public a(String str, SpeeddialInfo speeddialInfo, boolean z, String str2, String str3) {
            this.a = str;
            this.b = speeddialInfo;
            this.c = z;
            this.d = str2;
            this.e = str3;
        }

        @Override // com.snaptube.premium.NavigationManager.b
        public void a(String str) {
            if (!TextUtils.isEmpty(str)) {
                NavigationManager.p1(this.b, str, FallbackNativeAdModel.NETWORK_NAME, str, this.c, this.d);
            }
        }

        @Override // com.snaptube.premium.NavigationManager.b
        public void b(Intent intent) {
            intent.putExtra(IntentUtil.POS, this.a);
        }

        @Override // com.snaptube.premium.NavigationManager.b
        public void c(String str) {
            NavigationManager.p1(this.b, this.e, MBridgeConstans.DYNAMIC_VIEW_WX_APP, str, this.c, this.d);
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(String str);

        void b(Intent intent);

        void c(String str);
    }

    public static String A(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case 406483632:
                if (str.equals("downloading_notification")) {
                    c = 0;
                    break;
                }
                break;
            case 1031605977:
                if (str.equals("download_error_notification")) {
                    c = 1;
                    break;
                }
                break;
            case 1871081184:
                if (str.equals("download_finish_notification")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return "notification_downloading";
            case 1:
                return "notification_download_fail";
            case 2:
                return "notification_download_ok";
            default:
                return "notification_download_other";
        }
    }

    public static void A0(Context context) {
        l0(context, Config.u1(), false, "ugc_publish_guide_popup");
    }

    public static boolean A1(Context context, Intent intent) {
        try {
            l47.b(context, intent);
            return true;
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("StartServiceException", e);
            return false;
        }
    }

    public static Intent B(Context context, String str) {
        if (context == null) {
            return null;
        }
        Intent intent = new Intent(context, VaultActivity.class);
        intent.putExtra("vault_from", str);
        return intent;
    }

    public static void B0(Context context, String str) {
        q1(context, B(context, str));
    }

    public static boolean B1(Context context, Intent intent) {
        try {
            context.startService(intent);
            return true;
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("StartServiceException", e);
            return false;
        }
    }

    public static Class C() {
        if (WindowPlayUtils.h()) {
            return VideoPlaybackActivity.class;
        }
        return VideoPlaybackActivityTransTheme.class;
    }

    public static void C0(Context context, String str, String str2, int i) {
        Intent intent = new Intent(context, VaultActivity.class);
        intent.putExtra("file_path", str);
        intent.putExtra("vault_from", str2);
        intent.putExtra("media_type", i);
        q1(context, intent);
    }

    public static void C1(Context context) {
        q48.l(context, R.string.no_browser);
    }

    public static Intent D(Context context, String str) {
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setClass(context, VideoWebViewActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.putExtra("show_actionbar", false);
        intent.putExtra("show_address_bar", false);
        intent.putExtra("show_toolbar", false);
        return intent;
    }

    public static void D0(Context context, String str) {
        Intent intent = new Intent(context, VaultActivity.class);
        intent.addFlags(32768);
        intent.addFlags(67108864);
        intent.putExtra("vault_from", str);
        q1(context, intent);
    }

    public static void D1(Context context, Intent intent) {
        FragmentActivity c;
        if (vv7.U(context) && (c = g6.c(context)) != null && c.getSupportFragmentManager() != null) {
            intent.putExtra("phoenix.intent.extra.SHOW_LOGIN_LANDING_PAGE", false);
            YtLoginPopFragment.b3(c.getSupportFragmentManager(), intent);
        }
    }

    public static boolean E(String str) {
        if (!"action_send".equals(str) && !"clip".equals(str) && !"notification".equals(str)) {
            return false;
        }
        return true;
    }

    public static void E0(Context context, List list, boolean z, String str) {
        Intent intent = new Intent(context, LockFromInsideActivity.class);
        intent.setAction("action_from_inner");
        intent.putExtra("is_lock", z);
        intent.putExtra("from", str);
        intent.putStringArrayListExtra("data_paths", new ArrayList<>(list));
        q1(context, intent);
    }

    public static boolean F(String str) {
        if (!"setting_entrance".equals(str) && !"download_format_extract_fail".equals(str) && !"download_task_extract_fail".equals(str) && !"from_watch_detail".equals(str)) {
            return false;
        }
        return true;
    }

    public static void F0(Context context, String str) {
        q1(context, s(context, str));
    }

    public static /* synthetic */ Boolean G(Context context, Intent intent) {
        return Boolean.valueOf(q1(context, intent));
    }

    public static void G0(Context context, String str, String str2, String str3) {
        if (cx6.d(context, str)) {
            return;
        }
        Bundle bundle = new Bundle(p(context, str, str2, str2, str3, null, str3, null).getExtras());
        bundle.putString("action", "android.intent.action.SEARCH");
        STNavigator.a.a(context, "/search_mixed_result", bundle, LaunchFlag.STANDARD);
    }

    public static /* synthetic */ Boolean H(Context context, Intent intent) {
        return Boolean.valueOf(q1(context, intent));
    }

    public static void H0(Context context, String str, String str2, String str3, String str4) {
        if (cx6.d(context, str)) {
            return;
        }
        Bundle bundle = new Bundle(p(context, str, str2, str3, str4, null, str4, null).getExtras());
        bundle.putString("action", "android.intent.action.SEARCH");
        STNavigator.a.a(context, "/search_mixed_result", bundle, LaunchFlag.STANDARD);
    }

    public static void I(Context context) {
        int size;
        Intent intent;
        Intent intent2;
        Intent intent3;
        List<ActivityManager.AppTask> appTasks = ((ActivityManager) context.getSystemService("activity")).getAppTasks();
        if (appTasks == null) {
            size = 0;
        } else {
            size = appTasks.size();
        }
        int i = 0;
        while (true) {
            if (i >= size) {
                break;
            }
            ActivityManager.AppTask appTask = appTasks.get(i);
            ActivityManager.RecentTaskInfo taskInfo = appTask.getTaskInfo();
            if (taskInfo != null) {
                intent = taskInfo.baseIntent;
                if (intent != null) {
                    intent2 = taskInfo.baseIntent;
                    if (intent2.getComponent() != null) {
                        String name = ExploreActivity.class.getName();
                        intent3 = taskInfo.baseIntent;
                        if (name.equals(intent3.getComponent().getClassName())) {
                            try {
                                appTask.moveToFront();
                                return;
                            } catch (Exception e) {
                                e.printStackTrace();
                            }
                        }
                    } else {
                        continue;
                    }
                } else {
                    continue;
                }
            }
            i++;
        }
        Intent intent4 = new Intent(context, ExploreActivity.class);
        intent4.setPackage(PhoenixApplication.y().getPackageName());
        intent4.setFlags(335544320);
        try {
            yn5.e(context, 0, intent4, 134217728, true).send();
        } catch (PendingIntent.CanceledException e2) {
            e2.printStackTrace();
            h(context);
        }
    }

    public static void I0(Context context, String str, String str2, String str3) {
        if (cx6.d(context, str)) {
            return;
        }
        Intent p = p(context, str, str2, str2, str3, null, str3, null);
        p.setFlags(335544320);
        Bundle bundle = new Bundle(p.getExtras());
        bundle.putString("action", "android.intent.action.SEARCH");
        STNavigator.a.a(context, "/search_mixed_result", bundle, LaunchFlag.SINGLE_TASK);
    }

    public static void J(Context context, String str, List list, List list2, List list3, boolean z) {
        String feedbackUrl = GlobalConfig.getFeedbackUrl();
        if (GlobalConfig.ZENDESK.equalsIgnoreCase(feedbackUrl)) {
            if (!md9.g()) {
                md9.f(PhoenixApplication.B().E(), PhoenixApplication.B().b().w0(), new nf2(PhoenixApplication.y()));
            }
            ZendeskActivity.B0(context);
        } else if (og8.l(feedbackUrl)) {
            V0(context, feedbackUrl, 0);
        } else {
            LiveChatManager.a.s(context, str);
        }
    }

    public static void J0(Context context, String str, String str2) {
        if (!TextUtils.isEmpty(gb9.f(str))) {
            STNavigator.a.a(context, "/shorts_play", gm8.d(str, null, null, gb9.f(str), str2).getExtras(), LaunchFlag.SINGLE_TOP);
        }
    }

    public static void K(Context context, String str, boolean z) {
        J(context, str, null, null, null, z);
    }

    public static void K0(Context context, String str, CommonPopupView.g gVar) {
        FragmentActivity c;
        if (vv7.U(context) && (c = g6.c(context)) != null && c.getSupportFragmentManager() != null) {
            Bundle bundle = new Bundle();
            bundle.putString("search_site", str);
            bundle.putBoolean("site_login_guide", true);
            SocialLoginPopupFragment.A.b(c.getSupportFragmentManager(), bundle, false, gVar);
        }
    }

    public static void L(Context context, String str) {
        Intent intent = new Intent(context, PhoneBoostActivity.class);
        intent.putExtra("clean_from", str);
        intent.putExtra("fragment_name", CleanBaseActivity.m);
        q1(context, intent);
    }

    public static void L0(Context context, SpeeddialInfo speeddialInfo, boolean z, String str) {
        M0(context, speeddialInfo, false, str, null);
    }

    public static void M(Context context, String str, String str2, String str3) {
        Uri build = Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/playlist").appendQueryParameter("url", str).build();
        Intent intent = new Intent(context, MultiSelectActivity.class);
        intent.setData(build);
        intent.putExtra(IntentUtil.POS, str2);
        if (!TextUtils.isEmpty(str3)) {
            intent.putExtra("referrer", str3);
        }
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("app_start_pos", str2);
            intent.putExtra("app_start_pos_new", str2);
        }
        intent.putExtra("full_url", str);
        intent.setFlags(335544320);
        q1(context, intent);
    }

    public static void M0(Context context, SpeeddialInfo speeddialInfo, boolean z, String str, String str2) {
        if (speeddialInfo == null) {
            return;
        }
        String url = speeddialInfo.getUrl();
        if (TextUtils.isEmpty(url)) {
            return;
        }
        if (URLUtil.isNetworkUrl(url)) {
            Y0(context, url, speeddialInfo.getTitle(), false, str, null, true, 0);
            p1(speeddialInfo, url, "web", speeddialInfo.getUrl(), z, str2);
        } else if (url.startsWith("intent://")) {
            o0(context, url, speeddialInfo.getTitle(), new a(str, speeddialInfo, z, str2, url));
        }
    }

    public static void N(Context context, long j) {
        Intent intent = new Intent(context, SwitchStorageActivity.class);
        intent.putExtra("extra_required_size", j);
        intent.setFlags(335544320);
        q1(context, intent);
    }

    public static void N0(Context context) {
        STNavigator.a.a(context, "/search_sub_channel_list", null, LaunchFlag.STANDARD);
    }

    public static void O(Context context, String str) {
        q1(context, q(context, str));
    }

    public static void O0(Context context, String str, List list) {
        try {
            Iterator it2 = list.iterator();
            while (true) {
                if (it2.hasNext()) {
                    String str2 = (String) it2.next();
                    if (m03.W(str2)) {
                        context.startActivity(context.getPackageManager().getLaunchIntentForPackage(str2));
                        break;
                    }
                } else {
                    q48.g(context, R.string.install_first, str);
                    break;
                }
            }
        } catch (Exception unused) {
        }
    }

    public static void P(Context context) {
        q1(context, new Intent(context, MeAboutActivity.class));
    }

    public static void P0(Activity activity, int i) {
        Bundle bundle = new Bundle();
        bundle.putInt("key_toolbar_setting_start_from", i);
        STNavigator.a.a(activity, "/setting_notification", bundle, LaunchFlag.SINGLE_TOP);
    }

    public static void Q(Context context, int i) {
        R(context, i, null, false, null, null, null, null);
    }

    public static void Q0(Context context, String str, ArrayList arrayList) {
    }

    public static void R(Context context, int i, String str, boolean z, Bundle bundle, Bundle bundle2, String str2, String str3) {
        Intent intent = new Intent(context, LocalMediaPreviewActivity.class);
        intent.setFlags(805306368);
        intent.setPackage(context.getPackageName());
        intent.putExtra("option_action", i);
        intent.putExtra("extra_play_id", str);
        intent.putExtra("EXTRA_MEDIA_TYPE", "TYPE_AUDIO");
        intent.putExtra("extra_is_secret_media", z);
        x54.b(z);
        intent.putExtra("from", str2);
        intent.putExtra("extra_trigger_tag", str3);
        intent.putExtra("report_params", bundle);
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        q1(context, intent);
    }

    public static void R0(Context context, String str, boolean z, String str2, int i, int i2, String str3) {
        Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("/watch").appendQueryParameter("url", str);
        Intent intent = new Intent();
        intent.setData(appendQueryParameter.build());
        intent.putExtra("is_enter_pip_immediately", true);
        intent.putExtra("is_caption_on", z);
        intent.putExtra("key_history_id", str2);
        intent.putExtra("height", i);
        intent.putExtra("width", i2);
        intent.putExtra(IntentUtil.COVER_URL, str3);
        if (!TextUtils.isEmpty(gb9.a(str))) {
            intent.putExtra("playlistUrl", str);
        }
        intent.setClass(context, VideoPlaybackActivity.class);
        intent.addFlags(67108864);
        q1(context, intent);
    }

    public static void S(Context context, String str) {
        q1(context, j(context, str));
    }

    public static void S0(Context context, String str, boolean z, Bundle bundle, Bundle bundle2, boolean z2, long j, String str2) {
        String str3;
        Intent intent = new Intent(context, LocalMediaPreviewActivity.class);
        intent.setFlags(805306368);
        intent.setPackage(context.getPackageName());
        intent.putExtra("EXTRA_MEDIA_TYPE", "TYPE_VIDEO");
        intent.putExtra("extra_is_secret_media", z);
        intent.putExtra("phoenix.intent.extra.MEDIA_ID", str);
        x54.b(z);
        if (bundle != null) {
            str3 = bundle.getString("position_source");
        } else {
            str3 = null;
        }
        if (!TextUtils.isEmpty(str3)) {
            intent.putExtra("from", str3);
        }
        intent.putExtra("extra_trigger_tag", str2);
        intent.putExtra("EXTRA_PLAY_WHEN_READY", z2);
        intent.putExtra("play_start_position", j);
        intent.putExtra("report_params", bundle);
        if (bundle2 != null) {
            intent.putExtras(bundle2);
        }
        q1(context, intent);
    }

    public static void T(Context context) {
        U(context, false);
    }

    public static void T0(Context context, String str, String str2) {
        ProductionEnv.d(NotificationCompat.CATEGORY_NAVIGATION, "navigateToWatch");
        Intent t = t(context, str, str2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", t);
        STNavigator.a.a(context, "/search_video_play", bundle, LaunchFlag.SINGLE_TOP);
    }

    public static void U(Context context, boolean z) {
        Intent intent = new Intent(context, BookmarkActivity.class);
        intent.setPackage(context.getPackageName());
        intent.setData(m("sites", "add"));
        intent.putExtra("is_add_sites", z);
        q1(context, intent);
    }

    public static void U0(Context context) {
        W0(context, "speeddial://tabs", "", false, null);
    }

    public static boolean V(Context context, String str) {
        if (context == null) {
            return false;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            return q1(context, intent);
        } catch (ActivityNotFoundException unused) {
            C1(context);
            return false;
        }
    }

    public static void V0(Context context, String str, int i) {
        Y0(context, str, null, false, null, null, false, i);
    }

    public static void W(Context context, String str) {
        X(context, str, CleanBaseActivity.c);
    }

    public static void W0(Context context, String str, String str2, boolean z, String str3) {
        X0(context, str, str2, z, str3, null, true);
    }

    public static void X(Context context, String str, String str2) {
        q1(context, k(context, str, str2));
    }

    public static void X0(Context context, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        Y0(context, str, str2, z, str3, str4, false, !z2 ? 1 : 0);
    }

    public static void Y(Context context) {
        q1(context, new Intent(context, CleanSettingActivity.class));
    }

    public static void Y0(final Context context, String str, String str2, boolean z, String str3, String str4, boolean z2, int i) {
        if (TextUtils.isEmpty(str)) {
            ProductionEnv.throwExceptForDebugging(new NullPointerException("url is null, title = " + str2 + ", pos =" + str3 + ", logDownloadUrl = " + str4));
        } else if (d(str)) {
            b1(context, str, i);
        } else {
            final Intent intent = new Intent();
            intent.setPackage(context.getPackageName());
            intent.setClass(context, zc0.a.a());
            intent.setAction("android.intent.action.VIEW");
            intent.setData(Uri.parse(str));
            intent.putExtra("title", str2);
            intent.putExtra("auto_download", z);
            intent.putExtra(IntentUtil.POS, str3);
            intent.putExtra("click_time", SystemClock.elapsedRealtime());
            o1(intent, i);
            if (str4 != null) {
                intent.putExtra("log_download_url", str4);
            }
            q45 q45Var = new q45() { // from class: o.k25
                @Override // o.q45
                public final Object run() {
                    Boolean G;
                    G = NavigationManager.G(context, intent);
                    return G;
                }
            };
            if (z2) {
                new wc0().n(context, intent, q45Var);
            } else {
                q45Var.run();
            }
        }
    }

    public static void Z(Activity activity) {
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setPackage(activity.getPackageName());
        intent.setData(m("credits"));
        q1(activity, intent);
    }

    public static boolean Z0(Context context, String str, int i) {
        String[] strArr;
        if (context == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        for (String str2 : a) {
            if (h27.k(context, str2)) {
                intent.setPackage(str2);
                if (q1(context, intent)) {
                    return true;
                }
            }
        }
        o1(intent, i);
        intent.setPackage(null);
        return q1(context, intent);
    }

    public static void a0(Context context, String str, Bundle bundle) {
        Intent t = t(context, str, "");
        t.putExtras(bundle);
        Bundle bundle2 = new Bundle();
        t.setClass(context, ExploreActivity.class);
        bundle2.putParcelable("intent", t);
        if (bundle != null) {
            bundle2.putAll(bundle);
        }
        STNavigator.a.a(context, "/search_video_play", bundle2, LaunchFlag.SINGLE_TOP);
    }

    public static void a1(Context context, String str, String str2, String str3, String str4) {
        Intent intent = new Intent();
        intent.putExtra("is_back_2_home_page", true);
        intent.setPackage(context.getPackageName());
        intent.setClass(context, YoutubeVideoWebViewActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.putExtra("show_actionbar", true);
        intent.putExtra("show_address_bar", false);
        intent.putExtra("show_toolbar", false);
        intent.putExtra("referrer", str3);
        intent.putExtra("full_url", str);
        intent.putExtra("app_start_pos", str2);
        intent.putExtra("app_start_pos_new", str2);
        intent.putExtra(IntentUtil.POS, str4);
        q1(context, intent);
    }

    public static boolean b0(Context context, Intent intent) {
        intent.setPackage("com.android.vending");
        if (intent.resolveActivity(context.getPackageManager()) != null) {
            return q1(context, intent);
        }
        if (intent.getData() == null) {
            return false;
        }
        String queryParameter = intent.getData().getQueryParameter("id");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        Intent intent2 = new Intent("android.intent.action.VIEW");
        intent2.setData(Uri.parse("https://play.google.com/store/apps/details?id=" + queryParameter));
        return q1(context, intent2);
    }

    public static boolean b1(Context context, String str, int i) {
        Intent D = D(context, str);
        o1(D, i);
        return q1(context, D);
    }

    public static boolean c0(Context context, String str, String str2) {
        return d0(context, str, str2, null, null);
    }

    public static void c1(final Context context, String str, String str2, boolean z, boolean z2, String str3, boolean z3) {
        final Intent intent = new Intent();
        intent.addFlags(268435456);
        intent.setPackage(context.getPackageName());
        intent.setClass(context, zc0.a.a());
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.putExtra("full_url", str);
        intent.putExtra("title", str2);
        intent.putExtra("auto_download", z);
        intent.putExtra(IntentUtil.POS, str3);
        intent.putExtra("finish_on_back_pressed", z2);
        intent.putExtra("new_web_tab", z3);
        if (z2) {
            intent.setFlags(intent.getFlags() | 268435456);
        }
        new wc0().n(context, intent, new q45() { // from class: o.j25
            @Override // o.q45
            public final Object run() {
                Boolean H;
                H = NavigationManager.H(context, intent);
                return H;
            }
        });
    }

    public static boolean d(String str) {
        try {
            return Boolean.parseBoolean(Uri.parse(str).getQueryParameter("needFullScreen"));
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    public static boolean d0(Context context, String str, String str2, String str3, String str4) {
        Intent z = z(context, str, str2, str3, str4);
        if (z == null) {
            return false;
        }
        return q1(context, z);
    }

    public static void d1(Context context) {
        try {
            if (m03.W(Config.w2())) {
                context.startActivity(context.getPackageManager().getLaunchIntentForPackage(Config.w2()));
            } else {
                q48.g(context, R.string.install_first, "WhatsApp");
            }
        } catch (Exception unused) {
        }
    }

    public static void e(Context context) {
        Intent intent = new Intent(context, ExploreActivity.class);
        intent.setPackage(PhoenixApplication.y().getPackageName());
        intent.setAction("snaptube.intent.action.ACTION_RESTART_ACTIVITY");
        intent.setFlags(335544320);
        q1(context, intent);
    }

    public static boolean e0(Context context, Uri uri, int i) {
        String[] strArr;
        if (context == null) {
            return false;
        }
        Intent intent = new Intent("android.intent.action.VIEW");
        intent.setData(uri);
        if (TextUtils.equals(uri.getHost() + uri.getPath(), "play.google.com/store/apps/details") && ho3.k(context, "com.android.vending") && je2.c()) {
            intent.setPackage("com.android.vending");
            if (q1(context, intent)) {
                return true;
            }
        }
        for (String str : a) {
            if (h27.k(context, str)) {
                intent.setPackage(str);
                if (q1(context, intent)) {
                    return true;
                }
            }
        }
        o1(intent, i);
        intent.setPackage(null);
        return q1(context, intent);
    }

    public static void e1(Context context, String str) {
        q1(context, v(context, str));
    }

    @Keep
    private static void exitForCrack(int i) {
        Context y = PhoenixApplication.y();
        Intent intent = new Intent(y, Config.k);
        intent.setAction("phoenix.intent.action.EXIT_FOR_CRACK");
        intent.setFlags(67108864);
        if (-1 != i) {
            intent.putExtra("crack_code", i);
        }
        q1(y, intent);
    }

    public static void f(Context context) {
        Intent intent = new Intent(context, ExploreActivity.class);
        intent.setAction("phoenix.intent.action.SEARCH_TAB_NAVIGATE");
        intent.setPackage(PhoenixApplication.y().getPackageName());
        if (ExploreActivity.G) {
            intent.setFlags(67108864);
        } else {
            intent.setFlags(268435456);
        }
        q1(context, intent);
    }

    public static boolean f0(Context context, String str, String str2) {
        Intent intent = new Intent(context, GPInstallTipActivity.class);
        intent.putExtra("extra_guide_tip_description", str);
        intent.putExtra("extra_guide_tip_cta", str2);
        intent.addFlags(268435456);
        return q1(context, intent);
    }

    public static void f1(Context context, Intent intent, String str, String str2) {
        g1(context, intent, str, str2, true, null);
    }

    public static void g(Context context) {
        Intent intent = new Intent(context, ExploreActivity.class);
        intent.setPackage(PhoenixApplication.y().getPackageName());
        if (ExploreActivity.G) {
            intent.setFlags(67108864);
        } else {
            intent.setFlags(268435456);
        }
        q1(context, intent);
    }

    public static void g0(Context context, ArrayList arrayList, String str, int i) {
        Intent intent = new Intent(context, GalleryActivity.class);
        intent.putExtra("key_position", i);
        intent.putExtra("position_source", str);
        intent.putExtra("key_list", arrayList);
        q1(context, intent);
    }

    public static void g1(Context context, Intent intent, String str, String str2, boolean z, String str3) {
        Intent intent2 = new Intent(context, YouTubeLoginActivity.class);
        intent2.putExtra("phoenix.intent.extra.ACTION", 0);
        intent2.putExtra("phoenix.intent.extra.INTENT_AFTER_LOGIN", intent);
        intent2.putExtra("from", str);
        intent2.putExtra("position_source", str2);
        intent2.putExtra("fromV2", str3);
        if (F(str)) {
            intent2.putExtra("phoenix.intent.extra.SHOW_LOGIN_LANDING_PAGE", z);
            q1(context, intent2);
            return;
        }
        D1(context, intent2);
    }

    public static void h(Context context) {
        Intent intent = new Intent(context, ExploreActivity.class);
        intent.setPackage(PhoenixApplication.y().getPackageName());
        intent.setFlags(335544320);
        q1(context, intent);
    }

    public static void h0(Context context) {
        STNavigator.a.a(context, "/play_home", null, LaunchFlag.SINGLE_TASK);
    }

    public static void h1(Context context, String str) {
        g1(context, null, str, null, true, null);
    }

    public static void i(Context context) {
        Intent makeMainActivity = Intent.makeMainActivity(new ComponentName(context, ExploreActivity.class));
        makeMainActivity.setFlags(268435456);
        context.startActivity(makeMainActivity);
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
    }

    public static void i0(Context context, SearchConst$SearchType searchConst$SearchType) {
        j0(context, searchConst$SearchType, null, null, false);
    }

    public static void i1(Context context, String str, String str2) {
        g1(context, null, str, str2, true, null);
    }

    public static Intent j(Context context, String str) {
        Intent intent = new Intent(context, CleanActivity.class);
        intent.putExtra("clean_from", str);
        intent.putExtra("fragment_name", "BatteryListOrEnd");
        return intent;
    }

    public static void j0(Context context, SearchConst$SearchType searchConst$SearchType, String str, String str2, boolean z) {
        Bundle bundle = new Bundle();
        bundle.putString("SearchKey", str);
        bundle.putString("phoenix.intent.extra.SEARCH_TYPE", searchConst$SearchType.getTypeKey());
        bundle.putString("phoenix.intent.extra.SEARCH_FROM", str2);
        if (!TextUtils.isEmpty(str)) {
            bundle.putString("phoenix.intent.extra.SEARCH_QUERY", str);
            bundle.putBoolean("phoenix.intent.extra.SEARCH_SHOW_SUGGESTION", z);
        }
        STNavigator.a.a(context, "/search_hot_query", bundle, LaunchFlag.SINGLE_TOP);
    }

    public static void j1(Context context, Intent intent, String str, String str2, String str3) {
        g1(context, intent, str, str2, false, str3);
    }

    public static Intent k(Context context, String str, String str2) {
        Intent intent = new Intent(context, CleanActivity.class);
        intent.putExtra("clean_from", str);
        intent.putExtra("fragment_name", str2);
        intent.putExtra("from_inside_app", SplashAdManager.d0().j0());
        return intent;
    }

    public static void k0(Context context, SearchConst$SearchType searchConst$SearchType, String str, boolean z) {
        j0(context, searchConst$SearchType, str, null, z);
    }

    public static void k1(Context context, String str) {
        g1(context, null, str, str, false, str);
    }

    public static String l(String str, String str2, String str3, String str4, String str5) {
        HashMap hashMap = new HashMap();
        hashMap.put("utm_campaign", str);
        hashMap.put("utm_source", str2);
        hashMap.put("utm_medium", str3);
        hashMap.put("utm_term", str4);
        hashMap.put("utm_content", str5);
        String str6 = "";
        for (Map.Entry entry : hashMap.entrySet()) {
            if (!TextUtils.isEmpty((CharSequence) entry.getKey()) && !TextUtils.isEmpty((CharSequence) entry.getValue())) {
                if (str6.length() > 0) {
                    str6 = str6 + "&";
                }
                str6 = str6 + Uri.encode((String) entry.getKey()) + "=" + Uri.encode((String) entry.getValue());
            }
        }
        return Uri.encode(str6);
    }

    public static boolean l0(Context context, String str, boolean z, String str2) {
        Intent intent = new Intent();
        intent.setClass(context, HybridWebViewActivity.class);
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.putExtra("arg_key_should_hide_toolbar", z);
        intent.putExtra(IntentUtil.POS, str2);
        String uri = intent.toUri(1);
        ProductionEnv.d(NotificationCompat.CATEGORY_NAVIGATION, "navigateToHybridWebsite: " + uri);
        return q1(context, intent);
    }

    public static void l1(Context context, String str) {
        Intent intent = new Intent(context, YouTubeLoginActivity.class);
        intent.putExtra("phoenix.intent.extra.ACTION", 0);
        intent.putExtra("from", str);
        intent.putExtra("position_source", str);
        intent.putExtra("fromV2", str);
        intent.putExtra("phoenix.intent.extra.SHOW_LOGIN_LANDING_PAGE", false);
        q1(context, intent);
    }

    public static Uri m(String... strArr) {
        Uri parse = Uri.parse("app://app/");
        for (String str : strArr) {
            parse = Uri.withAppendedPath(parse, str);
        }
        return parse;
    }

    public static void m0(Context context, String str, boolean z) {
        ImagePreviewActivity.r.a(context, str, z);
    }

    public static Intent m1(Context context, String str) {
        Intent parseUri = Intent.parseUri(str, 1);
        if ("_package.local".equals(parseUri.getPackage())) {
            parseUri.setPackage(context.getPackageName());
        }
        return parseUri;
    }

    public static Intent n(Context context, String str) {
        Intent intent = new Intent(context, CleanActivity.class);
        intent.putExtra("clean_from", str);
        intent.putExtra("fragment_name", CleanBaseActivity.k);
        return intent;
    }

    public static boolean n0(Context context, String str, String str2) {
        Intent intent = new Intent(context, InstallGuideOverlayActivity.class);
        intent.putExtra("extra_app_name", str);
        if (!TextUtils.isEmpty(str2)) {
            intent.putExtra("extra_media_name", str2);
        }
        intent.addFlags(268435456);
        return q1(context, intent);
    }

    public static void n1(Context context, String str, String str2, boolean z, String str3, String str4, boolean z2) {
        Intent intent = new Intent();
        intent.setPackage(context.getPackageName());
        intent.setClass(context, zc0.a.a());
        intent.setAction("android.intent.action.VIEW");
        intent.setData(Uri.parse(str));
        intent.putExtra("title", str2);
        intent.putExtra("auto_download", z);
        intent.putExtra(IntentUtil.POS, str3);
        if (str4 != null) {
            intent.putExtra("log_download_url", str4);
        }
        intent.putExtra("is_from_retry", z2);
        q1(context, intent);
    }

    public static Intent o(Context context, MyThingItem myThingItem, String str) {
        int i;
        Intent intent = new Intent();
        intent.setAction("phoenix.intent.action.MY_THINGS_NAVIGATE");
        intent.setData(new Uri.Builder().scheme(NotificationCompat.CATEGORY_NAVIGATION).authority("mything").path(myThingItem.name()).build());
        if (!(context instanceof Activity)) {
            i = 335544320;
        } else {
            i = 67108864;
        }
        intent.setFlags(i);
        intent.putExtra("from_tag", str);
        intent.putExtra("app_start_pos_new", A(str));
        intent.setPackage(PhoenixApplication.y().getPackageName());
        return intent;
    }

    public static void o0(Context context, String str, String str2, b bVar) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        try {
            Intent m1 = m1(context, str);
            if (bVar != null) {
                bVar.b(m1);
            }
            xy2.a(context, m1);
            if (q1(context, m1) && bVar != null) {
                bVar.c(m1.getPackage());
                return;
            }
            String stringExtra = m1.getStringExtra("browser_fallback_url");
            if (!TextUtils.isEmpty(stringExtra)) {
                W0(context, stringExtra, str2, false, "speeddial_activity");
                if (bVar != null) {
                    bVar.a(stringExtra);
                }
            }
        } catch (URISyntaxException e) {
            ProductionEnv.errorLog(NotificationCompat.CATEGORY_NAVIGATION, ProductionEnv.getStackTraceString(e));
        }
    }

    public static void o1(Intent intent, int i) {
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    intent.putExtra("adsense_supported", true);
                    intent.putExtra("is_show_browser_ad", false);
                    return;
                }
                return;
            }
            intent.putExtra("is_show_browser_ad", false);
            return;
        }
        intent.putExtra("is_show_browser_ad", true);
    }

    public static Intent p(Context context, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        return new Intent().setAction("android.intent.action.SEARCH").setPackage(context.getPackageName()).putExtra("query", str).putExtra("phoenix.intent.extra.SEARCH_QUERY", str).putExtra("phoenix.intent.extra.SEARCH_TYPE", str3).putExtra("search_type", str2).putExtra("phoenix.intent.extra.SEARCH_FROM", str4).putExtra(IntentUtil.POS, str4).putExtra("key_intent_from_hot_queries", false).putExtra("phoenix.intent.extra.EXTRA_SELECT_DEFAULT_TAB", str5).putExtra("phoenix.intent.extra.SEARCH_CLICK_FROM", str6).putExtra("phoenix.intent.extra.JUMP_TYPE", str7);
    }

    public static void p0(Context context, String str) {
        q1(context, n(context, str));
    }

    public static void p1(SpeeddialInfo speeddialInfo, String str, String str2, String str3, boolean z, String str4) {
        String str5;
        nf3 w = w(speeddialInfo, str);
        if (z) {
            str4 = "browser";
        }
        w.setProperty("jump_type", str2);
        w.setProperty("position_source", str4);
        if (!TextUtils.isEmpty(str3)) {
            if (MBridgeConstans.DYNAMIC_VIEW_WX_APP.equals(str2)) {
                str5 = "app_package";
            } else {
                str5 = SiteExtractLog.INFO_HOST;
            }
            if (!MBridgeConstans.DYNAMIC_VIEW_WX_APP.equals(str2)) {
                str3 = og8.g(str3);
            }
            w.setProperty(str5, str3);
        }
        bo6.K().g(w);
    }

    public static Intent q(Context context, String str) {
        Bundle bundle = new Bundle();
        bundle.putString("clean_from", str);
        Intent intent = new Intent(context, PhotoCleanDetailActivity.class);
        intent.putExtra("fragment_name_key", CleanDetailActivity.c.a());
        intent.putExtra("fragment_args_key", bundle);
        return intent;
    }

    public static void q0(Context context, Map map, boolean z) {
        Intent intent = new Intent(context, LocalMediaPreviewActivity.class);
        intent.setFlags(805306368);
        intent.setPackage(context.getPackageName());
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                String str = (String) entry.getKey();
                String str2 = (String) entry.getValue();
                if (str != null && str2 != null) {
                    intent.putExtra(str, str2);
                }
            }
        }
        intent.putExtra("extra_disable_app_guide", z);
        q1(context, intent);
    }

    public static boolean q1(Context context, Intent intent) {
        return r1(context, intent, null);
    }

    public static Intent r(Context context, String str, String str2) {
        return u(context, str, str2);
    }

    public static void r0(Context context, boolean z) {
        if (z) {
            Intent intent = new Intent(context, VaultLocalSearchActivity.class);
            intent.putExtra("is_lock", z);
            q1(context, intent);
            return;
        }
        Bundle bundle = new Bundle();
        bundle.putBoolean("is_lock", z);
        STNavigator.a.a(context, "/search_local", bundle, LaunchFlag.SINGLE_TOP);
    }

    public static boolean r1(Context context, Intent intent, Bundle bundle) {
        return s1(context, intent, bundle, true, false, false);
    }

    public static Intent s(Context context, String str) {
        Intent intent = new Intent(context, InsideScanActivity.class);
        intent.putExtra("clean_from", str);
        return intent;
    }

    public static void s0(Context context, UpgradeConfig upgradeConfig, String str) {
        NormalUpdateActivity.r.a(context, upgradeConfig, str);
    }

    public static boolean s1(Context context, Intent intent, Bundle bundle, boolean z, boolean z2, boolean z3) {
        if (intent != null && context != null) {
            ProductionEnv.debugLog(NotificationCompat.CATEGORY_NAVIGATION, "safeStartActivity for intent: " + dq3.a(intent));
            try {
                if (!(context instanceof Activity)) {
                    intent.addFlags(268435456);
                }
                if (z2) {
                    lr.c(intent, z3);
                }
                context.startActivity(intent, bundle);
                return true;
            } catch (Exception e) {
                ProductionEnv.logException("NavigationException", e);
                if (z2) {
                    lr.f();
                }
            }
        }
        return false;
    }

    public static Intent t(Context context, String str, String str2) {
        Uri.Builder appendQueryParameter = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("/watch").appendQueryParameter("url", str);
        Intent intent = new Intent();
        intent.setData(appendQueryParameter.build());
        intent.putExtra(IntentUtil.POS, str2);
        if (!TextUtils.isEmpty(gb9.a(str))) {
            intent.putExtra("playlistUrl", str);
        }
        intent.setClass(context, C());
        return intent;
    }

    public static void t0(Context context, String str) {
        if (!fa5.c(context)) {
            u0(context);
            return;
        }
        Intent intent = new Intent("android.settings.CHANNEL_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        intent.putExtra("android.provider.extra.CHANNEL_ID", str);
        q1(context, intent);
    }

    public static boolean t1(Activity activity, Intent intent, int i) {
        return u1(activity, intent, i, null);
    }

    public static Intent u(Context context, String str, String str2) {
        Uri.Builder encodedPath = Uri.parse("https://snaptubeapp.com").buildUpon().encodedPath("/watch");
        Intent intent = new Intent();
        intent.setData(encodedPath.build());
        intent.putExtra("playlistUrl", str);
        intent.putExtra(IntentUtil.POS, str2);
        intent.putExtra("isPlaylist", true);
        intent.setClass(context, C());
        intent.setData(Uri.parse(str));
        return intent;
    }

    public static void u0(Context context) {
        Intent intent = new Intent();
        try {
            intent.setAction("android.settings.APP_NOTIFICATION_SETTINGS");
            intent.putExtra("app_package", "com.snaptube.premium");
            intent.putExtra("app_uid", PhoenixApplication.y().getApplicationInfo().uid);
            intent.putExtra("android.provider.extra.APP_PACKAGE", "com.snaptube.premium");
            if (context.getPackageManager().resolveActivity(intent, 0) != null) {
                context.startActivity(intent);
            } else {
                intent.setAction("android.settings.APPLICATION_DETAILS_SETTINGS");
                intent.setData(Uri.fromParts("package", "com.snaptube.premium", null));
                intent.addFlags(268435456);
                q1(context, intent);
            }
        } catch (ActivityNotFoundException e) {
            e.printStackTrace();
        }
    }

    public static boolean u1(Activity activity, Intent intent, int i, Bundle bundle) {
        try {
            if (bundle != null) {
                activity.startActivityForResult(intent, i, bundle);
                return true;
            }
            activity.startActivityForResult(intent, i);
            return true;
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            return false;
        }
    }

    public static Intent v(Context context, String str) {
        Intent intent = new Intent(context, CleanActivity.class);
        intent.putExtra("clean_from", str);
        intent.putExtra("fragment_name", "WhatsAppListOrEnd");
        return intent;
    }

    public static void v0(Context context) {
        Intent intent = new Intent(context, PlayerGuideActivity.class);
        intent.addFlags(536870912);
        q1(context, intent);
    }

    public static boolean v1(Context context, String str) {
        return w1(context, str, null);
    }

    public static nf3 w(SpeeddialInfo speeddialInfo, String str) {
        return new ReportPropertyBuilder().setEventName("Click").setAction("speed_dial_click").setProperty("uri", str).setProperty("title", speeddialInfo.getTitle());
    }

    public static void w0(Context context, PlayerGuideAdPos playerGuideAdPos, boolean z, String str) {
        Intent intent = new Intent(context, PlayerGuideActivity.class);
        intent.putExtra("extra_track_exposure", z);
        intent.putExtra("extra_ad_pos_name", playerGuideAdPos.getName());
        if (!TextUtils.isEmpty(str)) {
            intent.putExtra("extra_media_file_name", str);
        }
        intent.setFlags(536870912);
        q1(context, intent);
    }

    public static boolean w1(Context context, String str, String str2) {
        return z1(context, str, str2, null, null, false);
    }

    public static void x() {
        exitForCrack(-1);
    }

    public static void x0(Context context, String str, String str2) {
        Intent r = r(context, str, str2);
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", r);
        STNavigator.a.a(context, "/search_video_play", bundle, LaunchFlag.SINGLE_TOP);
    }

    public static boolean x1(Context context, String str, String str2, String str3, String str4, String str5) {
        return y1(context, str, str2, str3, str4, str5, false);
    }

    public static Intent y(Context context, String str, String str2) {
        return z(context, str, str2, null, null);
    }

    public static void y0(Context context) {
        z0(context, Config.f1());
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x005a A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x005b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static boolean y1(android.content.Context r8, java.lang.String r9, java.lang.String r10, java.lang.String r11, java.lang.String r12, java.lang.String r13, boolean r14) {
        /*
            boolean r0 = android.text.TextUtils.isEmpty(r9)
            r1 = 0
            if (r0 != 0) goto L8d
            boolean r0 = o.ho3.k(r8, r9)
            if (r0 != 0) goto Lf
            goto L8d
        Lf:
            boolean r0 = android.text.TextUtils.isEmpty(r13)
            if (r0 != 0) goto L38
            r12 = 0
            java.lang.String r0 = "intent:"
            boolean r0 = r13.startsWith(r0)     // Catch: java.lang.Throwable -> L24
            if (r0 == 0) goto L25
            r0 = 1
            android.content.Intent r12 = android.content.Intent.parseUri(r13, r0)     // Catch: java.lang.Throwable -> L24
            goto L25
        L24:
        L25:
            if (r12 != 0) goto L36
            android.content.Intent r12 = new android.content.Intent
            r12.<init>()
            android.net.Uri r13 = android.net.Uri.parse(r13)
            r12.setData(r13)
            r12.setPackage(r9)
        L36:
            r3 = r12
            goto L58
        L38:
            boolean r13 = android.text.TextUtils.isEmpty(r12)
            if (r13 != 0) goto L4f
            android.content.Intent r13 = new android.content.Intent
            java.lang.String r0 = "android.intent.action.VIEW"
            r13.<init>(r0)
            android.content.ComponentName r0 = new android.content.ComponentName
            r0.<init>(r9, r12)
            r13.setComponent(r0)
            r3 = r13
            goto L58
        L4f:
            android.content.pm.PackageManager r12 = r8.getPackageManager()
            android.content.Intent r12 = r12.getLaunchIntentForPackage(r9)
            goto L36
        L58:
            if (r3 != 0) goto L5b
            return r1
        L5b:
            boolean r12 = android.text.TextUtils.isEmpty(r10)
            if (r12 != 0) goto L78
            java.lang.String r12 = "app_start_pos"
            r3.putExtra(r12, r10)
            java.lang.String r12 = "app_start_pos_new"
            r3.putExtra(r12, r10)
            java.lang.String r10 = "com.dywx.larkplayer"
            boolean r9 = android.text.TextUtils.equals(r9, r10)
            if (r9 == 0) goto L78
            o.az3$a r9 = o.az3.a
            r9.d(r3, r8)
        L78:
            boolean r9 = android.text.TextUtils.isEmpty(r11)
            if (r9 != 0) goto L83
            java.lang.String r9 = "app_start_param"
            r3.putExtra(r9, r11)
        L83:
            r5 = 0
            r6 = 1
            r4 = 0
            r2 = r8
            r7 = r14
            boolean r8 = s1(r2, r3, r4, r5, r6, r7)
            return r8
        L8d:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.NavigationManager.y1(android.content.Context, java.lang.String, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):boolean");
    }

    public static Intent z(Context context, String str, String str2, String str3, String str4) {
        if (TextUtils.isEmpty(str4)) {
            str4 = "market://details?id=";
        }
        String str5 = str4 + str;
        if (!TextUtils.isEmpty(str2)) {
            str5 = str5 + "&referrer=" + str2;
        }
        if (!TextUtils.isEmpty(str3)) {
            str5 = str5 + "&" + str3;
        }
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse(str5));
        ActivityInfo e = e7.e(context, intent, "com.android.vending");
        if (e == null) {
            return null;
        }
        intent.setComponent(new ComponentName(e.applicationInfo.packageName, e.name));
        intent.setFlags(270532608);
        return intent;
    }

    public static void z0(Context context, String str) {
        if (context == null) {
            return;
        }
        Intent intent = new Intent("snaptube.intent.action.OPEN_WEBVIEW");
        intent.setClass(context, HybridWebViewActivity.class);
        intent.setData(Uri.parse(str));
        intent.putExtra("arg_key_title", context.getString(R.string.policies_guidelines));
        q1(context, intent);
    }

    public static boolean z1(Context context, String str, String str2, String str3, String str4, boolean z) {
        return y1(context, str, str2, str3, str4, null, z);
    }
}
