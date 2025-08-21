package com.snaptube.premium.push.fcm;

import android.app.Application;
import android.content.Context;
import com.google.android.gms.measurement.AppMeasurement;
import com.google.firebase.messaging.FirebaseMessagingService;
import com.google.firebase.messaging.RemoteMessage;
import com.phoenix.utils.ThreadPool;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.push.PushReporter;
import com.snaptube.premium.push.b;
import com.snaptube.premium.push.fcm.FcmService;
import com.snaptube.premium.push.fcm.model.PayloadDataType;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.livechat.LiveChatManager;
import java.util.Map;
import o.bo6;
import o.fo6;
import o.ha6;
import o.oe2;
import o.og8;
import o.p71;
import o.q48;
import o.qn5;
import o.u48;
import o.yl3;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class FcmService extends FirebaseMessagingService {

    /* loaded from: classes4.dex */
    public static class a implements Runnable {
        public RemoteMessage a;
        public Application b;

        public a(RemoteMessage remoteMessage, Application application) {
            this.a = remoteMessage;
            this.b = application;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                PushReporter.c(this.a);
                u48.a(this.b);
                if (yl3.a(this.b, this.a.getData())) {
                    new ReportPropertyBuilder().setEventName("Push").setProperty("action", "filter_by_infomobi").setProperty("arg1", this.a.getData().toString()).reportEvent();
                    return;
                }
                LiveChatManager liveChatManager = LiveChatManager.a;
                if (!liveChatManager.r(this.a)) {
                    FcmService.t(this.a);
                    FcmService.u(this.b.getApplicationContext(), this.a);
                    return;
                }
                String feedbackUrl = GlobalConfig.getFeedbackUrl();
                if (!GlobalConfig.ZENDESK.equalsIgnoreCase(feedbackUrl) && !og8.l(feedbackUrl)) {
                    liveChatManager.d(this.b, this.a);
                }
            } catch (Throwable th) {
                p71.b("process_fcm_message_crash", th);
                PushReporter.d("processRemoteMessage error", th, AppMeasurement.FCM_ORIGIN);
                ProductionEnv.throwExceptForDebugging(new RuntimeException("Processes remote message failed. RemoteMessage: " + FcmService.r(this.a), th));
            }
        }
    }

    public static String r(RemoteMessage remoteMessage) {
        StringBuilder sb = new StringBuilder();
        sb.append("From: ");
        sb.append(remoteMessage.getFrom());
        sb.append(", To: ");
        sb.append(remoteMessage.getTo());
        sb.append(", CollapseKey: ");
        sb.append(remoteMessage.getCollapseKey());
        sb.append(", MessageId: ");
        sb.append(remoteMessage.getMessageId());
        sb.append(", MessageType: ");
        sb.append(remoteMessage.getMessageType());
        sb.append(", SentTime: ");
        sb.append(remoteMessage.getSentTime());
        sb.append(", Ttl: ");
        sb.append(remoteMessage.getTtl());
        RemoteMessage.b a2 = remoteMessage.a();
        if (a2 != null) {
            sb.append(", Message Notification Title: ");
            sb.append(a2.c());
            sb.append(", Message Notification Body: ");
            sb.append(a2.a());
        }
        Map data = remoteMessage.getData();
        if (data != null) {
            sb.append(", Message data payload: ");
            sb.append(new JSONObject(data).toString());
        }
        return sb.toString();
    }

    public static /* synthetic */ void s(String str) {
        bo6.K().d(str);
        oe2.c().e();
    }

    public static void t(RemoteMessage remoteMessage) {
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.d("FcmService", r(remoteMessage));
        }
    }

    public static void u(Context context, RemoteMessage remoteMessage) {
        qn5 b = b.b(remoteMessage.getData(), AppMeasurement.FCM_ORIGIN, remoteMessage.getSentTime());
        if (b == null) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("RemoteMessage is invalid. RemoteMessage: " + r(remoteMessage)));
            return;
        }
        com.snaptube.premium.push.a.b(context, b);
    }

    public static void v(Context context, String str) {
        qn5 a2 = qn5.a(true, "123456", PayloadDataType.NOTIFICATION, str);
        if (a2 == null) {
            q48.m(context, "data error");
            return;
        }
        a2.f = AppMeasurement.FCM_ORIGIN;
        ha6.c(context, a2);
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onMessageReceived(RemoteMessage remoteMessage) {
        if (remoteMessage == null) {
            return;
        }
        ThreadPool.a(new a(remoteMessage, getApplication()));
    }

    @Override // com.google.firebase.messaging.FirebaseMessagingService
    public void onNewToken(final String str) {
        super.onNewToken(str);
        fo6.a(new Runnable() { // from class: o.me2
            @Override // java.lang.Runnable
            public final void run() {
                FcmService.s(str);
            }
        });
        LiveChatManager.a.f(getApplication(), str);
    }
}
