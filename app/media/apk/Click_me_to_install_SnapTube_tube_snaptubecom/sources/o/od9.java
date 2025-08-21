package o;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.net.Uri;
import android.os.Build;
import androidx.core.app.NotificationCompat;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.LandingActivity;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.feedback.model.FeedbackUnReadResponse;
import com.wandoujia.zendesk.FeedbackUnReadHelper;
import java.util.List;
import java.util.Random;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class od9 {
    public static final od9 a = new od9();

    public final PendingIntent a(Context context, FeedbackUnReadResponse.Data data, int i) {
        long j;
        Uri.Builder buildUpon = Uri.parse("https://snaptubeapp.com/zendesk/feedback").buildUpon();
        Long ticketId = data.getTicketId();
        long j2 = 0;
        if (ticketId != null) {
            j = ticketId.longValue();
        } else {
            j = 0;
        }
        Uri.Builder appendQueryParameter = buildUpon.appendQueryParameter("ticket_id", String.valueOf(j));
        Long authorID = data.getAuthorID();
        if (authorID != null) {
            j2 = authorID.longValue();
        }
        Uri build = appendQueryParameter.appendQueryParameter("author_id", String.valueOf(j2)).appendQueryParameter("email", data.getEmail()).appendQueryParameter(IntentUtil.POS, "feedback_push_local").appendQueryParameter(GuardianManager.COUNT, String.valueOf(i)).build();
        Intent intent = new Intent(context, LandingActivity.class);
        intent.setData(build);
        intent.setPackage(context.getPackageName());
        intent.putExtra("show_time", System.currentTimeMillis());
        intent.putExtra("app_start_pos", "Push");
        intent.putExtra("app_start_pos_new", "push_local");
        intent.addFlags(67108864);
        intent.setPackage(context.getPackageName());
        return yn5.d(context, new Random().nextInt(), intent, 134217728);
    }

    public final int b(Integer num) {
        Integer m;
        if (num == null) {
            return 0;
        }
        String zendeskPushShowCountStr = GlobalConfig.getZendeskPushShowCountStr();
        cr3.e(zendeskPushShowCountStr, "it");
        if (wq7.A(zendeskPushShowCountStr)) {
            zendeskPushShowCountStr = null;
        }
        String str = zendeskPushShowCountStr;
        if (str == null) {
            return 0;
        }
        List C0 = StringsKt__StringsKt.C0(str, new String[]{"_"}, false, 0, 6, null);
        if (C0.size() != 2 || !cr3.a(vq7.m((String) C0.get(0)), num) || (m = vq7.m((String) C0.get(1))) == null) {
            return 0;
        }
        return m.intValue();
    }

    public final void c(FeedbackUnReadResponse.Data data) {
        int i;
        String channelId;
        cr3.f(data, "data");
        if (!FeedbackUnReadHelper.a.i()) {
            ProductionEnv.d("ZendeskLocalPush", "is not zendesk config");
            return;
        }
        Integer unReadCount = data.getUnReadCount();
        int i2 = 0;
        if (unReadCount != null) {
            i = unReadCount.intValue();
        } else {
            i = 0;
        }
        if (i <= 0) {
            ProductionEnv.d("ZendeskLocalPush", "unReadCount <= 0");
            return;
        }
        int b = b(data.getCommentId());
        if (b > 3) {
            ProductionEnv.d("ZendeskLocalPush", "total count > 3");
            return;
        }
        long zendeskPushShowTime = GlobalConfig.getZendeskPushShowTime();
        if (zendeskPushShowTime != -1 && pd1.a(zendeskPushShowTime) == 0) {
            ProductionEnv.d("ZendeskLocalPush", "has showed zendesk ai push");
        } else if (data.getCreatedAt() != null) {
            Long createdAt = data.getCreatedAt();
            cr3.c(createdAt);
            if (Math.abs(pd1.a(createdAt.longValue())) > 3) {
                ProductionEnv.d("ZendeskLocalPush", "unread feedback time over 3 days");
                return;
            }
            Context appContext = GlobalConfig.getAppContext();
            if (appContext == null) {
                return;
            }
            int i3 = b + 1;
            Integer commentId = data.getCommentId();
            if (commentId != null) {
                i2 = commentId.intValue();
            }
            f(i2, i3);
            NotificationCompat.e p = ea5.p(appContext, STNotification.PUSH);
            p.n(a(appContext, data, i3));
            String string = appContext.getString(R.string.your_feedback_have_new_reply);
            cr3.e(string, "context.getString(com.wa…_feedback_have_new_reply)");
            p.p(string);
            p.o(data.getBody());
            p.x(BitmapFactory.decodeResource(appContext.getResources(), R.drawable.pic_reply));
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
            e(i);
        }
    }

    public final void d(Uri uri) {
        cr3.f(uri, "uri");
        new ReportPropertyBuilder().setEventName("Push").setAction("click").setProperty("position_source", "feedback_push_local").setProperty(GuardianManager.COUNT, uri.getQueryParameter(GuardianManager.COUNT)).reportEvent();
    }

    public final void e(int i) {
        new ReportPropertyBuilder().setEventName("Push").setAction("show").setProperty("position_source", "feedback_push_local").setProperty(GuardianManager.COUNT, String.valueOf(i)).reportEvent();
    }

    public final void f(int i, int i2) {
        GlobalConfig.updateZendeskPushShowCountStr(i + "_" + i2);
    }
}
