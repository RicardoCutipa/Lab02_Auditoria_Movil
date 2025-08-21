package com.snaptube.premium.push.parser;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.SystemClock;
import android.text.TextUtils;
import com.snaptube.ads_log_v2.AdLogAttributionCache;
import com.snaptube.ads_log_v2.AdLogV2Event;
import com.snaptube.base.BaseService;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.push.PushPreloadService;
import com.snaptube.premium.push.PushReporter;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
import com.snaptube.videoPlayer.preload.a;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.util.Map;
import o.ab2;
import o.d03;
import o.ga6;
import o.ib2;
import o.l04;
import o.qh1;
import o.wt;
import o.x6;
import o.xy2;
import o.z26;
import o.ze6;
/* loaded from: classes4.dex */
public class PushEntityParseService extends BaseService {
    public static void c(Context context, Intent intent, String str, String str2) {
        if (TextUtils.equals(intent.getStringExtra(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE), "video")) {
            PushPreloadService.e(context, IntentDecoder.a(intent), str, str2);
        }
    }

    public static Intent d(Context context, Bundle bundle, Class cls) {
        Intent intent = new Intent(context, PushEntityParseService.class);
        intent.setAction("redirect_custom");
        intent.putExtra("redirect_custom_bundle", bundle);
        intent.putExtra("redirect_custom_handler", cls.getName());
        return intent;
    }

    public static Intent e(Context context, Intent intent, String str, String str2) {
        Intent intent2 = new Intent(context, PushEntityParseService.class);
        intent2.setAction("delete_notification");
        intent2.putExtra("intent", intent.toUri(1));
        intent2.putExtra("campaignId", str);
        intent2.putExtra("channel", str2);
        return intent2;
    }

    public static Intent f(Context context, Intent intent, String str, String str2, boolean z, String str3) {
        Intent intent2 = new Intent(context, PushEntityParseService.class);
        intent2.setAction("redirect_fcm");
        intent2.putExtra("intent", intent.toUri(1));
        intent2.putExtra("campaignId", str);
        intent2.putExtra("channel", str2);
        intent2.putExtra("isHavePicture", z);
        intent2.putExtra("pictureType", str3);
        return intent2;
    }

    private static String g() {
        if (x6.a().isEmpty()) {
            return "warm_start";
        }
        return "hot_start";
    }

    public static boolean h(VideoDetailInfo videoDetailInfo) {
        z26 a = a.r().a(videoDetailInfo);
        if (a.g() && a.f()) {
            return true;
        }
        return false;
    }

    public static void j(Context context, String str, String str2, String str3, boolean z, String str4) {
        Map<String, Object> extras;
        if (TextUtils.isEmpty(str)) {
            return;
        }
        if (wt.c(str2)) {
            NavigationManager.g(context);
            return;
        }
        try {
            Intent parseUri = Intent.parseUri(str, 1);
            xy2.a(context, parseUri);
            if (!parseUri.hasExtra("referer_scene")) {
                parseUri.putExtra("referer_scene", MetricTracker.Place.PUSH);
            }
            parseUri.putExtra("is_back_2_home_page", !ExploreActivity.G);
            if (TextUtils.equals(parseUri.getStringExtra(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE), "video")) {
                parseUri.putExtra("is_preload", h(IntentDecoder.a(parseUri)));
                parseUri.putExtra("trigger_pos", g());
            }
            PushReporter.j(parseUri, str2, "click", str3, z, str4, parseUri.getIntExtra("zendesk_push_count", 0));
            m(context, parseUri);
            c(context, parseUri, str2, str3);
            parseUri.addFlags(268435456);
            String str5 = parseUri.getPackage();
            if (!TextUtils.isEmpty(str5) && !TextUtils.equals(str5, context.getApplicationContext().getPackageName())) {
                AdLogV2Event l = AdLogAttributionCache.j().l(str5);
                Context applicationContext = context.getApplicationContext();
                if (l == null) {
                    extras = null;
                } else {
                    extras = l.getExtras();
                }
                l04.c(applicationContext, "internal_deep_link_start", str5, "activation_push", extras);
            }
            qh1.e(context, parseUri);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Intent parse failed. intent: " + str, th));
        }
    }

    public static void k(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                Intent parseUri = Intent.parseUri(str, 1);
                PushReporter.i(parseUri, str2, "deleted", str3);
                c(context, parseUri, str2, str3);
            } catch (Throwable th) {
                ProductionEnv.throwExceptForDebugging(new RuntimeException("Intent parse failed. intent: " + str, th));
            }
        }
    }

    public static void m(Context context, Intent intent) {
        boolean z;
        if (TextUtils.equals(intent.getStringExtra(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE), "video")) {
            VideoDetailInfo a = IntentDecoder.a(intent);
            intent.putExtra("push_click_time", SystemClock.elapsedRealtime());
            if (ib2.b.b(ab2.a(a.n, context)) != null) {
                z = true;
            } else {
                z = false;
            }
            intent.putExtra("is_preload", z);
        }
    }

    public final void i(String str, Bundle bundle) {
        try {
            ze6.c(str, "handleRedirect", new Class[]{Context.class, Bundle.class}, new Object[]{this, bundle});
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("ReflectionException", e);
        }
    }

    public final void l(String str, String str2) {
        int a = new ga6(this, str2).a((PushEntityV1.Redirect) d03.b(str, PushEntityV1.Redirect.class));
        ProductionEnv.d("PushEntityParseService", "Redirect push, " + a);
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        if (intent == null) {
            return 2;
        }
        ProductionEnv.d("PushEntityParseService", "Got push action. action: " + intent.getAction() + ", intent: " + intent.toString());
        if ("redirect".equals(intent.getAction()) || "redirect_fcm".equals(intent.getAction())) {
            Config.V5(System.currentTimeMillis());
        }
        if ("redirect".equals(intent.getAction())) {
            l(intent.getStringExtra("redirect"), intent.getStringExtra("channel"));
        } else if ("redirect_fcm".equals(intent.getAction())) {
            j(this, intent.getStringExtra("intent"), intent.getStringExtra("campaignId"), intent.getStringExtra("channel"), intent.getBooleanExtra("isHavePicture", false), intent.getStringExtra("pictureType"));
        } else if ("delete_notification".equals(intent.getAction())) {
            k(this, intent.getStringExtra("intent"), intent.getStringExtra("campaignId"), intent.getStringExtra("channel"));
        } else if ("redirect_custom".equals(intent.getAction())) {
            i(intent.getStringExtra("redirect_custom_handler"), intent.getBundleExtra("redirect_custom_bundle"));
        }
        return 2;
    }
}
