package o;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.text.TextUtils;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ServiceDeliverActivity;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.premium.push.PushPreloadService;
import com.snaptube.premium.push.PushReporter;
import com.snaptube.premium.push.fcm.model.NotificationData;
import com.snaptube.premium.push.fcm.model.PayloadDataType;
import com.snaptube.premium.push.parser.PushEntityParseService;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Random;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import o.ea5;
import rx.c;
/* loaded from: classes4.dex */
public class ea5 {

    /* loaded from: classes4.dex */
    public class a implements pu2 {

        /* renamed from: o.ea5$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0512a implements pu2 {
            public C0512a() {
            }

            @Override // o.pu2
            /* renamed from: a */
            public Integer call(Void r1) {
                return 0;
            }
        }

        public static /* synthetic */ rx.c c(VideoDetailInfo videoDetailInfo, Throwable th) {
            ProductionEnv.errorLog("PreLoadPushException", new RuntimeException("Preload video failed. video: " + videoDetailInfo, th));
            if (gb9.p(videoDetailInfo.n) && GlobalConfig.isYoutubeNotShowPushWhenExtractFail() && th != null && th.getMessage() != null && th.getMessage().contains("VideoInfo is null")) {
                return rx.c.O(1);
            }
            return rx.c.O(5);
        }

        @Override // o.pu2
        /* renamed from: b */
        public rx.c call(final VideoDetailInfo videoDetailInfo) {
            return com.snaptube.videoPlayer.preload.a.r().f(videoDetailInfo).p(null).I0(GlobalConfig.getMaxPushPreloadTime(), TimeUnit.SECONDS).S(new C0512a()).c0(new pu2() { // from class: o.da5
                @Override // o.pu2
                public final Object call(Object obj) {
                    rx.c c;
                    c = ea5.a.c(VideoDetailInfo.this, (Throwable) obj);
                    return c;
                }
            });
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Callable {
        public final /* synthetic */ Intent a;

        public b(Intent intent) {
            this.a = intent;
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public VideoDetailInfo call() {
            return IntentDecoder.a(this.a);
        }
    }

    public static /* synthetic */ void A(qn5 qn5Var, int i, Context context, u26 u26Var) {
        if (!u26Var.c) {
            PushReporter.k(qn5Var, "family_safe");
        } else {
            J(i, context, u26Var.b, qn5Var);
        }
    }

    public static /* synthetic */ void B(int i, Context context, NotificationCompat.e eVar, qn5 qn5Var, Throwable th) {
        ProductionEnv.errorLog("NotificationHelper", new Exception("Load images occurred error", th));
        J(i, context, eVar, qn5Var);
    }

    public static /* synthetic */ void C(NotificationCompat.e eVar, int i) {
        String channelId;
        Notification c = eVar.c();
        if (Build.VERSION.SDK_INT >= 26) {
            channelId = c.getChannelId();
            if (channelId == null) {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Channel id must not be null"));
            }
        }
        com.snaptube.premium.notification.a.a.d(i, c);
    }

    public static /* synthetic */ void D(qn5 qn5Var, Context context) {
        Intent intent = qn5Var.d.getIntent();
        if (intent != null && I(intent)) {
            PushPreloadService.i(context, IntentDecoder.a(intent), qn5Var.b, qn5Var.f);
        }
    }

    public static rx.c E(final NotificationCompat.e eVar, final qn5 qn5Var, final NotificationData notificationData) {
        final String str = notificationData.icon;
        final String str2 = notificationData.coverUrl;
        if (TextUtils.isEmpty(str) && TextUtils.isEmpty(str2)) {
            return rx.c.O(eVar);
        }
        return rx.c.m(new c.a() { // from class: o.aa5
            @Override // o.w3
            public final void call(Object obj) {
                ea5.u(str, eVar, qn5Var, str2, notificationData, (nr7) obj);
            }
        }).x0(q18.c).e0(new pu2() { // from class: o.ba5
            @Override // o.pu2
            public final Object call(Object obj) {
                NotificationCompat.e v;
                v = ea5.v(qn5.this, eVar, (Throwable) obj);
                return v;
            }
        });
    }

    public static Bitmap F(NotificationCompat.e eVar, String str, qn5 qn5Var) {
        Bitmap bitmap;
        try {
            bitmap = (Bitmap) com.bumptech.glide.a.v(GlobalConfig.getAppContext()).c().Q0(str).a(xi6.B0(128, 128).c()).V0().get();
        } catch (Exception e) {
            PushReporter.e("Load large icon failed. url: " + str, e, qn5Var.b, qn5Var.f);
            bitmap = null;
        }
        if (bitmap != null) {
            eVar.x(bitmap);
        }
        return bitmap;
    }

    public static rx.c G(qn5 qn5Var) {
        if (!f36.o()) {
            return rx.c.O(2);
        }
        Intent intent = qn5Var.d.getIntent();
        if (intent == null) {
            return rx.c.O(3);
        }
        if (!TextUtils.equals(intent.getStringExtra(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE), "video")) {
            return rx.c.O(4);
        }
        PushReporter.i(intent, qn5Var.b, "preload", qn5Var.f);
        return rx.c.K(new b(intent)).F(new a()).x0(q18.c);
    }

    public static void H(NotificationCompat.e eVar, NotificationData notificationData, Bitmap bitmap, Bitmap bitmap2) {
        if (!s(notificationData)) {
            return;
        }
        if (bitmap == null && bitmap2 == null) {
            eVar.d().setViewVisibility(R.id.iv_cover, 8);
            return;
        }
        eVar.d().setViewVisibility(R.id.iv_cover, 0);
        RemoteViews d = eVar.d();
        if (bitmap == null) {
            bitmap = bitmap2;
        }
        d.setImageViewBitmap(R.id.iv_cover, bitmap);
    }

    public static boolean I(Intent intent) {
        if (!GlobalConfig.shouldReloadOverduePushVideo()) {
            return false;
        }
        return TextUtils.equals(intent.getStringExtra(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE), "video");
    }

    public static void J(int i, Context context, NotificationCompat.e eVar, qn5 qn5Var) {
        TimeUnit timeUnit = TimeUnit.MINUTES;
        ac5.o(context, eVar, i, timeUnit.toMillis(Config.W0()));
        if (!ProductionEnv.isLoggable() && t77.b("_push_show", 0) >= Config.v1()) {
            PushReporter.k(qn5Var, "times_limited");
            return;
        }
        long currentTimeMillis = System.currentTimeMillis() - Config.c0().getLong("last_notification_push_show_time", 0L);
        if (!ProductionEnv.isLoggable() && currentTimeMillis > 0 && currentTimeMillis < timeUnit.toMillis(Config.w1())) {
            PushReporter.k(qn5Var, "times_internal_limited");
            return;
        }
        L(i, eVar);
        PushReporter.k(qn5Var, "show");
        t77.g("_push_show");
        N(qn5Var);
        M(context, qn5Var);
    }

    public static void K(final int i, final Context context, final NotificationCompat.e eVar, final qn5 qn5Var, NotificationData notificationData) {
        if (GlobalConfig.shouldShowPushAfterVideoPreloaded()) {
            rx.c.T0(E(eVar, qn5Var, notificationData), G(qn5Var), l(qn5Var), new ru2() { // from class: o.t95
                @Override // o.ru2
                public final Object a(Object obj, Object obj2, Object obj3) {
                    u26 w;
                    w = ea5.w((NotificationCompat.e) obj, (Integer) obj2, (Boolean) obj3);
                    return w;
                }
            }).W(yh.c()).s0(new w3() { // from class: o.u95
                @Override // o.w3
                public final void call(Object obj) {
                    ea5.x(qn5.this, eVar, i, context, (u26) obj);
                }
            }, new w3() { // from class: o.v95
                @Override // o.w3
                public final void call(Object obj) {
                    ea5.y(qn5.this, i, context, eVar, (Throwable) obj);
                }
            });
            return;
        }
        ObservableKt.h(G(qn5Var));
        rx.c.S0(E(eVar, qn5Var, notificationData), l(qn5Var), new qu2() { // from class: o.w95
            @Override // o.qu2
            public final Object a(Object obj, Object obj2) {
                u26 z;
                z = ea5.z((NotificationCompat.e) obj, (Boolean) obj2);
                return z;
            }
        }).W(yh.c()).s0(new w3() { // from class: o.x95
            @Override // o.w3
            public final void call(Object obj) {
                ea5.A(qn5.this, i, context, (u26) obj);
            }
        }, new w3() { // from class: o.y95
            @Override // o.w3
            public final void call(Object obj) {
                ea5.B(i, context, eVar, qn5Var, (Throwable) obj);
            }
        });
    }

    public static void L(final int i, final NotificationCompat.e eVar) {
        o18.i(new Runnable() { // from class: o.z95
            @Override // java.lang.Runnable
            public final void run() {
                ea5.C(NotificationCompat.e.this, i);
            }
        });
    }

    public static void M(final Context context, final qn5 qn5Var) {
        o18.i(new Runnable() { // from class: o.ca5
            @Override // java.lang.Runnable
            public final void run() {
                ea5.D(qn5.this, context);
            }
        });
    }

    public static void N(qn5 qn5Var) {
        if (qn5Var != null && qn5Var.c == PayloadDataType.NOTIFICATION) {
            Config.c0().edit().putLong("last_notification_push_show_time", System.currentTimeMillis()).apply();
        }
    }

    public static Bitmap k(NotificationCompat.e eVar, String str, qn5 qn5Var) {
        Bitmap bitmap;
        try {
            bitmap = (Bitmap) com.bumptech.glide.a.v(GlobalConfig.getAppContext()).c().Q0(str).a(xi6.B0(400, 225).c()).V0().get();
        } catch (Exception e) {
            PushReporter.e("Load big picture failed. url" + str, e, qn5Var.b, qn5Var.f);
            bitmap = null;
        }
        if (bitmap != null && !bitmap.isRecycled() && !s((NotificationData) qn5Var.d)) {
            eVar.I(new NotificationCompat.b().i(bitmap).h(null));
        }
        return bitmap;
    }

    public static rx.c l(qn5 qn5Var) {
        VideoDetailInfo videoDetailInfo;
        if (!Config.f()) {
            return rx.c.O(Boolean.TRUE);
        }
        Intent intent = qn5Var.d.getIntent();
        if (intent == null) {
            return rx.c.O(Boolean.TRUE);
        }
        try {
            videoDetailInfo = IntentDecoder.a(intent);
        } catch (Throwable unused) {
            videoDetailInfo = null;
        }
        if (videoDetailInfo != null && videoDetailInfo.n != null) {
            return ma6.g().h(videoDetailInfo.n);
        }
        return rx.c.O(Boolean.TRUE);
    }

    public static boolean m() {
        return !pl6.o();
    }

    public static int n() {
        return o(System.currentTimeMillis());
    }

    public static int o(long j) {
        return ((int) (j & 4095)) + 100081;
    }

    public static NotificationCompat.e p(Context context, STNotification sTNotification) {
        return sTNotification.builderWithIcon().l(true).h(true).M(1).D(0).s(1);
    }

    public static PendingIntent q(Context context, Intent intent, qn5 qn5Var) {
        intent.putExtra("show_time", System.currentTimeMillis());
        intent.putExtra("app_start_pos", "Push");
        intent.putExtra("app_start_pos_new", "push_ai");
        intent.addFlags(67108864);
        intent.setPackage(context.getPackageName());
        return yn5.h(context, new Random().nextInt(), PushEntityParseService.e(context, intent, qn5Var.b, qn5Var.f), 1073741824);
    }

    public static PendingIntent r(Context context, Intent intent, qn5 qn5Var) {
        intent.putExtra("show_time", System.currentTimeMillis());
        intent.putExtra("app_start_pos", "Push");
        intent.putExtra("app_start_pos_new", "push_ai");
        intent.addFlags(67108864);
        intent.setPackage(context.getPackageName());
        if (ai.d()) {
            return ServiceDeliverActivity.p0(context, PushEntityParseService.f(context, intent, qn5Var.b, qn5Var.f, qn5Var.e(), qn5Var.b()), new Random().nextInt());
        }
        return yn5.h(context, new Random().nextInt(), PushEntityParseService.f(context, intent, qn5Var.b, qn5Var.f, qn5Var.e(), qn5Var.b()), 1073741824);
    }

    public static boolean s(NotificationData notificationData) {
        if (m() && (NotificationData.STYLE_MEDIUM_PICTURE.equals(notificationData.style) || NotificationData.STYLE_BIG_PICTURE.equals(notificationData.style))) {
            return true;
        }
        return false;
    }

    public static boolean t(Integer num) {
        if (num.intValue() == 0) {
            return true;
        }
        return false;
    }

    public static /* synthetic */ void u(String str, NotificationCompat.e eVar, qn5 qn5Var, String str2, NotificationData notificationData, nr7 nr7Var) {
        Bitmap bitmap;
        boolean z;
        Bitmap bitmap2 = null;
        if (!TextUtils.isEmpty(str)) {
            bitmap = F(eVar, str, qn5Var);
        } else {
            bitmap = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            bitmap2 = k(eVar, str2, qn5Var);
        }
        if (bitmap == null && bitmap2 == null) {
            z = false;
        } else {
            z = true;
        }
        qn5Var.f(z);
        H(eVar, notificationData, bitmap, bitmap2);
        nr7Var.onNext(eVar);
        nr7Var.onCompleted();
    }

    public static /* synthetic */ NotificationCompat.e v(qn5 qn5Var, NotificationCompat.e eVar, Throwable th) {
        ProductionEnv.logException("LoadImageException", new RuntimeException("Load images failed. payload: " + qn5Var));
        return eVar;
    }

    public static /* synthetic */ u26 w(NotificationCompat.e eVar, Integer num, Boolean bool) {
        return new u26(num, eVar, bool.booleanValue());
    }

    public static /* synthetic */ void x(qn5 qn5Var, NotificationCompat.e eVar, int i, Context context, u26 u26Var) {
        if (u26Var.a.intValue() == 1) {
            return;
        }
        if (!u26Var.c) {
            PushReporter.k(qn5Var, "family_safe");
            return;
        }
        Intent intent = qn5Var.d.getIntent();
        if (intent != null) {
            boolean t = t(u26Var.a);
            if (!t) {
                intent.putExtra("error", u26Var.a.toString());
            }
            intent.putExtra("is_preload", t);
            eVar.n(r(GlobalConfig.getAppContext(), intent, qn5Var));
        }
        J(i, context, u26Var.b, qn5Var);
    }

    public static /* synthetic */ void y(qn5 qn5Var, int i, Context context, NotificationCompat.e eVar, Throwable th) {
        ProductionEnv.errorLog("PreLoadPushException", th);
        Intent intent = qn5Var.d.getIntent();
        if (intent != null) {
            intent.putExtra("is_preload", false);
            intent.putExtra("error", th.getMessage());
        }
        J(i, context, eVar, qn5Var);
    }

    public static /* synthetic */ u26 z(NotificationCompat.e eVar, Boolean bool) {
        return new u26(null, eVar, bool.booleanValue());
    }
}
