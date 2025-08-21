package com.snaptube.premium.push;

import android.app.AlarmManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.core.app.NotificationCompat;
import com.snaptube.base.BaseService;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.player_guide.f;
import com.snaptube.premium.log.NonFatalConsts;
import com.snaptube.premium.push.PushPreloadService;
import com.snaptube.util.ProductionEnv;
import java.io.Serializable;
import kotlin.Metadata;
import o.cr3;
import o.dd8;
import o.f36;
import o.nf1;
import o.vp3;
import o.vu2;
import o.w3;
import o.yn5;
import rx.c;
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ)\u0010\f\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ)\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010H\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, d2 = {"Lcom/snaptube/premium/push/PushPreloadService;", "Lcom/snaptube/base/BaseService;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "Lcom/snaptube/exoplayer/impl/VideoDetailInfo;", "video", "", "campaignId", "channel", "Lo/dd8;", f.c, "(Lcom/snaptube/exoplayer/impl/VideoDetailInfo;Ljava/lang/String;Ljava/lang/String;)V", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class PushPreloadService extends BaseService {
    public static final a a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final Intent a(Context context, VideoDetailInfo videoDetailInfo, String str, String str2) {
            Intent c = vp3.c(videoDetailInfo);
            cr3.e(c, "buildVideoIntent(video)");
            Bundle extras = c.getExtras();
            cr3.c(extras);
            for (String str3 : extras.keySet()) {
                Bundle extras2 = c.getExtras();
                cr3.c(extras2);
                Object obj = extras2.get(str3);
                if ((obj instanceof Parcelable) || (obj instanceof Serializable)) {
                    Bundle extras3 = c.getExtras();
                    cr3.c(extras3);
                    extras3.remove(str3);
                }
            }
            c.setAction("com.snaptube.premium.ACTION_RELOAD");
            c.setClass(context, PushPreloadService.class);
            c.putExtra("campaign_id", str);
            c.putExtra("content_source", str2);
            return c;
        }

        public final void b(Context context, VideoDetailInfo videoDetailInfo, String str, String str2) {
            PendingIntent h;
            cr3.f(context, "context");
            cr3.f(videoDetailInfo, "video");
            cr3.f(str, "campaignId");
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (alarmManager != null && (h = yn5.h(context, 0, a(context, videoDetailInfo, str, str2), 1073741824)) != null) {
                alarmManager.cancel(h);
            }
        }

        public final void c(Context context, VideoDetailInfo videoDetailInfo, String str, String str2) {
            PendingIntent h;
            cr3.f(context, "context");
            cr3.f(videoDetailInfo, "video");
            cr3.f(str, "campaignId");
            AlarmManager alarmManager = (AlarmManager) context.getSystemService(NotificationCompat.CATEGORY_ALARM);
            if (alarmManager != null && (h = yn5.h(context, 0, a(context, videoDetailInfo, str, str2), 1073741824)) != null) {
                alarmManager.set(2, SystemClock.elapsedRealtime() + 18000000, h);
            }
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public static final void e(Context context, VideoDetailInfo videoDetailInfo, String str, String str2) {
        a.b(context, videoDetailInfo, str, str2);
    }

    public static final void g(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public static final void h(Throwable th) {
        if (!NonFatalConsts.d(th)) {
            ProductionEnv.logException("PushPreLoadException", new RuntimeException("Reload overdue video.", th));
        }
    }

    public static final void i(Context context, VideoDetailInfo videoDetailInfo, String str, String str2) {
        a.c(context, videoDetailInfo, str, str2);
    }

    public final void f(final VideoDetailInfo videoDetailInfo, final String str, final String str2) {
        if (!f36.o()) {
            return;
        }
        String str3 = videoDetailInfo.n;
        ProductionEnv.debugLog("PushPreload", "Reload overdue video.\n    video url: " + str3 + "\n    campaignId: " + str);
        c f = com.snaptube.videoPlayer.preload.a.r().f(videoDetailInfo);
        final vu2 vu2Var = new vu2() { // from class: com.snaptube.premium.push.PushPreloadService$onReloadOverdueVideo$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Void) obj);
                return dd8.a;
            }

            public final void invoke(Void r3) {
                PushReporter.h(VideoDetailInfo.this, str, str2);
            }
        };
        f.s0(new w3() { // from class: o.ja6
            @Override // o.w3
            public final void call(Object obj) {
                PushPreloadService.g(vu2.this, obj);
            }
        }, new w3() { // from class: o.ka6
            @Override // o.w3
            public final void call(Object obj) {
                PushPreloadService.h((Throwable) obj);
            }
        });
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        return null;
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String action;
        if (intent == null) {
            return 2;
        }
        VideoDetailInfo a2 = IntentDecoder.a(intent);
        cr3.e(a2, "decodeVideo(intent)");
        String stringExtra = intent.getStringExtra("campaign_id");
        String stringExtra2 = intent.getStringExtra("content_source");
        String action2 = intent.getAction();
        String str = a2.n;
        ProductionEnv.debugLog("PushPreload", "PushPreloadService onStartCommand.\n    action: " + action2 + "\n    video url: " + str + "\n    campaignId: " + stringExtra);
        String str2 = a2.n;
        if (str2 != null && str2.length() != 0 && stringExtra != null && stringExtra.length() != 0 && (action = intent.getAction()) != null && action.hashCode() == -1304995368 && action.equals("com.snaptube.premium.ACTION_RELOAD")) {
            f(a2, stringExtra, stringExtra2);
        }
        return 2;
    }
}
