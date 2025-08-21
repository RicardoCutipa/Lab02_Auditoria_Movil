package o;

import android.app.Notification;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.push.PushReporter;
import com.snaptube.premium.push.fcm.model.NotificationData;
import com.snaptube.premium.push.fcm.model.PayloadExtraDataBase;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.zendesk.FeedbackUnReadHelper;
import java.util.Arrays;
import java.util.concurrent.TimeUnit;
import kotlin.text.StringsKt__StringsKt;
import o.jf2;
/* loaded from: classes4.dex */
public final class ib5 extends rh1 {
    public static final a d = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ib5(Context context, boolean z, qn5 qn5Var) {
        super(context, z, qn5Var);
        cr3.f(context, "context");
        cr3.f(qn5Var, "payloadData");
    }

    @Override // o.ef3
    public boolean d() {
        String str;
        int i;
        String queryParameter;
        String a2;
        if (o()) {
            return p();
        }
        if (!ProductionEnv.isLoggable() && t77.b("_push_show", 0) >= Config.v1()) {
            PushReporter.k(l(), "times_limited");
            return false;
        }
        long currentTimeMillis = System.currentTimeMillis() - n();
        if (!ProductionEnv.isLoggable() && currentTimeMillis > 0 && currentTimeMillis < TimeUnit.MINUTES.toMillis(Config.w1())) {
            PushReporter.k(l(), "times_internal_limited");
            return false;
        }
        PayloadExtraDataBase payloadExtraDataBase = l().d;
        cr3.d(payloadExtraDataBase, "null cannot be cast to non-null type com.snaptube.premium.push.fcm.model.NotificationData");
        NotificationData notificationData = (NotificationData) payloadExtraDataBase;
        Intent intent = notificationData.getIntent();
        if (intent == null) {
            PushReporter.f(PushReporter.PushError.INTENT_EMPTY, l().toString());
            return false;
        }
        String str2 = notificationData.title;
        if (str2 != null && !wq7.A(str2)) {
            Uri data = intent.getData();
            if (data != null) {
                str = data.getPath();
            } else {
                str = null;
            }
            if (cr3.a(str, "/detail") && !i56.f()) {
                PushReporter.f(PushReporter.PushError.RECEIVE_SHORT_PUSH, l().toString());
                return false;
            }
            String stringExtra = intent.getStringExtra("title_prefix");
            if (stringExtra != null && !wq7.A(stringExtra) && (a2 = com.snaptube.premium.push.b.a()) != null && !wq7.A(a2)) {
                try {
                    zp7 zp7Var = zp7.a;
                    String format = String.format(stringExtra, Arrays.copyOf(new Object[]{a2}, 1));
                    cr3.e(format, "format(...)");
                    String str3 = notificationData.title;
                    notificationData.title = format + str3;
                } catch (Throwable unused) {
                }
            }
            intent.putExtra("push_title", notificationData.title);
            intent.putExtra("push_campaign_id", l().b);
            intent.putExtra("referer_scene", "push.content");
            try {
                Uri data2 = intent.getData();
                if (data2 != null && (queryParameter = data2.getQueryParameter("push_sub_type")) != null) {
                    intent.putExtra("push_subtype", queryParameter);
                }
            } catch (Throwable th) {
                ProductionEnv.throwExceptForDebugging("TmpDebugException", th);
            }
            notificationData.clickIntent = yp3.a(intent);
            NotificationCompat.e p = ea5.p(k(), STNotification.PUSH);
            p.n(ea5.r(k(), intent, l()));
            p.t(ea5.q(k(), intent, l()));
            p.p(notificationData.title);
            p.o(notificationData.body);
            p.D(1);
            if (cr3.a(notificationData.style, NotificationData.STYLE_BIG_TEXT)) {
                p.I(new NotificationCompat.c().h(notificationData.body).i(notificationData.title));
            } else if (ea5.s(notificationData)) {
                if (cr3.a(NotificationData.STYLE_MEDIUM_PICTURE, notificationData.style)) {
                    i = R.layout.notification_push_custom_medium;
                } else {
                    i = R.layout.notification_push_custom_big;
                }
                RemoteViews remoteViews = new RemoteViews(PhoenixApplication.y().getPackageName(), i);
                remoteViews.setTextViewText(R.id.tv_push_time, PhoenixApplication.y().getString(R.string.notification_time, pd1.c("HH:mm")));
                remoteViews.setTextViewText(R.id.tv_title, notificationData.title);
                remoteViews.setTextViewText(R.id.tv_subtitle, notificationData.body);
                p.r(remoteViews);
            }
            ea5.K(ea5.n(), k(), p, l(), notificationData);
            return true;
        }
        PushReporter.f(PushReporter.PushError.TITLE_EMPTY, l().toString());
        return false;
    }

    @Override // o.rh1, o.ef3
    public boolean i() {
        return STNotification.PUSH.isChannelEnabled();
    }

    @Override // o.rh1, o.ef3
    public boolean j() {
        return ac5.j();
    }

    public final void m() {
        if (!md9.g()) {
            ee5 E = PhoenixApplication.B().E();
            cr3.e(E, "getInstance().okHttpClient");
            jf2.a w0 = PhoenixApplication.B().b().w0();
            cr3.e(w0, "getInstance().getUserCom…edbackActivityComponent()");
            Context y = PhoenixApplication.y();
            cr3.e(y, "getAppContext()");
            md9.f(E, w0, new nf2(y));
        }
        GlobalConfig.updateFeedbackTime();
        FeedbackUnReadHelper.a.c();
    }

    public final long n() {
        return Config.c0().getLong("last_notification_push_show_time", 0L);
    }

    public final boolean o() {
        String str = l().b;
        cr3.e(str, "payloadData.campaignId");
        return StringsKt__StringsKt.R(str, "feedback", false, 2, null);
    }

    public final boolean p() {
        String channelId;
        String queryParameter;
        Integer m;
        int i = 0;
        if (!FeedbackUnReadHelper.a.i()) {
            return false;
        }
        PayloadExtraDataBase payloadExtraDataBase = l().d;
        cr3.d(payloadExtraDataBase, "null cannot be cast to non-null type com.snaptube.premium.push.fcm.model.NotificationData");
        NotificationData notificationData = (NotificationData) payloadExtraDataBase;
        Intent intent = notificationData.getIntent();
        if (intent == null) {
            return false;
        }
        Uri data = intent.getData();
        if (data != null && (queryParameter = data.getQueryParameter("comment_id")) != null && (m = vq7.m(queryParameter)) != null) {
            i = m.intValue();
        }
        od9 od9Var = od9.a;
        int b = od9Var.b(Integer.valueOf(i)) + 1;
        l().g(b);
        od9Var.f(i, b);
        intent.putExtra("zendesk_push_count", b);
        NotificationCompat.e p = ea5.p(k(), STNotification.PUSH);
        p.x(BitmapFactory.decodeResource(k().getResources(), R.drawable.pic_reply));
        p.n(ea5.r(k(), intent, l()));
        p.t(ea5.q(k(), intent, l()));
        p.p(k().getString(R.string.your_feedback_have_new_reply));
        p.o(notificationData.body);
        p.D(1);
        Notification c = p.c();
        cr3.e(c, "builder.build()");
        if (Build.VERSION.SDK_INT >= 26) {
            channelId = c.getChannelId();
            if (channelId == null) {
                ProductionEnv.throwExceptForDebugging("ShowNotificationException", new IllegalArgumentException("Channel id must not be null"));
            }
        }
        com.snaptube.premium.notification.a.a.d(1222, c);
        GlobalConfig.updateZendeskPushShowTime();
        PushReporter.k(l(), "show");
        m();
        return true;
    }

    @Override // o.ef3
    public String tag() {
        return "NotificationPushHandler";
    }
}
