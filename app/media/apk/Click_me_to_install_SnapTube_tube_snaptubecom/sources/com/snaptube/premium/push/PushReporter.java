package com.snaptube.premium.push;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.messaging.RemoteMessage;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.push.fcm.model.PayloadExtraDataBase;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.livechat.LiveChatManager;
import java.util.Map;
import o.bo6;
import o.dq3;
import o.nf3;
import o.qn5;
import o.x18;
/* loaded from: classes4.dex */
public class PushReporter {

    /* loaded from: classes4.dex */
    public enum PushError {
        DATA_EMPTY,
        CAMPAIGN_ID_EMPTY,
        CAMPAIGN_ID_DUPLICATE,
        DATA_TYPE_EMPTY,
        EXTRA_JSON_EMPTY,
        JSON_EXCEPTION,
        EXTRA_INVALID,
        INTENT_EMPTY,
        TITLE_EMPTY,
        RECEIVE_SHORT_PUSH
    }

    public static nf3 a(Intent intent, String str, String str2, String str3) {
        nf3 property = new ReportPropertyBuilder().setEventName("Push").setProperty("action", str2).setProperty("content_source", str3).setProperty("push_campaign_id", str);
        Uri data = intent.getData();
        if (data == null) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("push intent has no data! CampaignId: " + str + ", Intent: " + dq3.a(intent)));
        } else {
            property.setProperty("content_url", data.getQueryParameter("url"));
            property.setProperty("position_source", data.getQueryParameter(IntentUtil.POS));
            property.setProperty("push_subtype", data.getQueryParameter("push_sub_type"));
            property.setProperty("title", data.getQueryParameter("title"));
            property.setProperty("creator_name", data.getQueryParameter("account"));
        }
        Bundle extras = intent.getExtras();
        if (extras != null && !extras.isEmpty()) {
            String[] strArr = {PushEntityV1.Intent.Extra.KEY_PUSH_TYPE, "creator_id", "snap_list_id", "content_id", "push_id", "title", "channel", "is_preload", "trigger_pos", "error", "creator_name"};
            for (int i = 0; i < 11; i++) {
                String str4 = strArr[i];
                Object obj = extras.get(str4);
                if (obj != null) {
                    property.setProperty(str4, obj.toString());
                }
            }
            Object obj2 = extras.get("report_meta");
            if (obj2 != null) {
                property.addAllProperties(obj2.toString());
            }
            long j = extras.getLong("show_time", 0L);
            if (j > 0) {
                property.setProperty("elapsed", Long.valueOf(System.currentTimeMillis() - j));
            }
        } else {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("push intent has no extra! CampaignId: " + str + ", Intent: " + dq3.a(intent)));
        }
        if (data != null && extras != null && TextUtils.equals(extras.getString(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE), "url")) {
            property.setProperty("content_url", data.toString());
        }
        if (data != null && TextUtils.equals("auto_launch", str2)) {
            property.setProperty("content_url", data.toString());
        }
        return property;
    }

    public static void b(String str, String str2, String str3) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("Push").setProperty("action", str2).setProperty("content_source", str3).setProperty("push_campaign_id", str));
    }

    public static void c(RemoteMessage remoteMessage) {
        bo6.K().g(new ReportPropertyBuilder().setEventName("Push").setProperty("action", "fcm_arrive").setProperty("arg3", remoteMessage.getData().toString()).setProperty("arg4", String.valueOf(LiveChatManager.a.r(remoteMessage))));
    }

    public static void d(String str, Throwable th, String str2) {
        e(str, th, null, str2);
    }

    public static void e(String str, Throwable th, String str2, String str3) {
        if (!bo6.K().isInitialized()) {
            return;
        }
        bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setProperty("action", "fcm_push").setProperty("error", str).setProperty("push_campaign_id", str2).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(x18.a(th))));
    }

    public static void f(PushError pushError, String str) {
        nf3 property = new ReportPropertyBuilder().setEventName("Push").setProperty("action", "error").setProperty("error", pushError.name());
        if (str != null) {
            property.setProperty("arg3", str);
        }
        bo6.K().g(property);
    }

    public static void g(PushError pushError, Map map) {
        String obj;
        if (map == null) {
            obj = "null";
        } else {
            obj = map.toString();
        }
        f(pushError, obj);
    }

    public static void h(VideoDetailInfo videoDetailInfo, String str, String str2) {
        ReportPropertyBuilder.e().setEventName("Push").setAction("video_reloaded").setProperty("push_campaign_id", str).setProperty("content_source", str2).setProperty("content_id", videoDetailInfo.b).setProperty("content_url", videoDetailInfo.n).reportEvent();
    }

    public static void i(Intent intent, String str, String str2, String str3) {
        bo6.K().g(a(intent, str, str2, str3));
    }

    public static void j(Intent intent, String str, String str2, String str3, boolean z, String str4, int i) {
        nf3 a = a(intent, str, str2, str3);
        a.setProperty("is_have_picture", Boolean.valueOf(z));
        a.setProperty("type", str4);
        a.setProperty(GuardianManager.COUNT, Integer.valueOf(i));
        bo6.K().g(a);
    }

    public static void k(qn5 qn5Var, String str) {
        boolean d;
        if (TextUtils.isEmpty(qn5Var.b)) {
            return;
        }
        PayloadExtraDataBase payloadExtraDataBase = qn5Var.d;
        if (payloadExtraDataBase != null && payloadExtraDataBase.getIntent() != null) {
            Intent intent = payloadExtraDataBase.getIntent();
            String body = payloadExtraDataBase.body();
            String title = payloadExtraDataBase.title();
            if (!TextUtils.isEmpty(body)) {
                intent.putExtra("title", body);
            }
            if (!TextUtils.isEmpty(title)) {
                intent.putExtra("creator_name", payloadExtraDataBase.title());
            }
            if (!"show".equals(str) && !"arrive".equals(str)) {
                i(intent, qn5Var.b, str, qn5Var.f);
                return;
            }
            String str2 = qn5Var.b;
            String str3 = qn5Var.f;
            if ("show".equals(str)) {
                d = qn5Var.e();
            } else {
                d = qn5Var.d();
            }
            j(intent, str2, str, str3, d, qn5Var.b(), qn5Var.c());
            return;
        }
        b(qn5Var.b, str, qn5Var.f);
    }
}
