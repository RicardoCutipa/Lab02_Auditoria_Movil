package com.snaptube.premium.playback.window;

import android.app.Notification;
import android.app.NotificationManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.IBinder;
import android.os.Parcelable;
import android.widget.RemoteViews;
import com.snaptube.base.BaseService;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.player_guide.f;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.notification.STNotification;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.at5;
import o.cr3;
import o.i14;
import o.l47;
import o.lf3;
import o.nf1;
import o.nf3;
import o.tu2;
import o.yn5;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00182\u00020\u00012\u00020\u0002:\u0001\u0011B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0019\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0017¢\u0006\u0004\b\u000b\u0010\u0004J)\u0010\u000f\u001a\u00020\f2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0016\u0010\u0004J\u000f\u0010\u0017\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0017\u0010\u0004J\u000f\u0010\u0018\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u0018\u0010!\u001a\u0004\u0018\u00010\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010 R\u0018\u0010#\u001a\u0004\u0018\u00010\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\"R\u001b\u0010(\u001a\u00020$8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001e\u0010%\u001a\u0004\b&\u0010'R\u001d\u0010,\u001a\u0004\u0018\u00010)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010%\u001a\u0004\b*\u0010+¨\u0006-"}, d2 = {"Lcom/snaptube/premium/playback/window/WindowPlaybackService;", "Lcom/snaptube/base/BaseService;", "Lo/lf3;", "<init>", "()V", "Landroid/content/Intent;", "intent", "Landroid/os/IBinder;", "onBind", "(Landroid/content/Intent;)Landroid/os/IBinder;", "Lo/dd8;", "onCreate", "", "flags", "startId", "onStartCommand", "(Landroid/content/Intent;II)I", "a", "Landroid/content/res/Configuration;", "newConfig", "onConfigurationChanged", "(Landroid/content/res/Configuration;)V", "b", "onDestroy", "e", "()Landroid/content/Intent;", "Landroid/widget/RemoteViews;", "d", "()Landroid/widget/RemoteViews;", "Landroid/app/Notification;", com.snaptube.player_guide.c.a, "()Landroid/app/Notification;", "Landroid/app/Notification;", "mNotification", "Landroid/widget/RemoteViews;", "mRemoteView", "Lcom/snaptube/premium/playback/window/c;", "Lo/i14;", f.c, "()Lcom/snaptube/premium/playback/window/c;", "mPlaybackController", "Landroid/app/NotificationManager;", "getMNotificationManager", "()Landroid/app/NotificationManager;", "mNotificationManager", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nWindowPlaybackService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WindowPlaybackService.kt\ncom/snaptube/premium/playback/window/WindowPlaybackService\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,175:1\n1#2:176\n*E\n"})
/* loaded from: classes4.dex */
public final class WindowPlaybackService extends BaseService implements lf3 {
    public static final a e = new a(null);
    public Notification a;
    public RemoteViews b;
    public final i14 c = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.window.WindowPlaybackService$mPlaybackController$2
        {
            super(0);
        }

        @Override // o.tu2
        @NotNull
        public final c invoke() {
            WindowPlaybackService windowPlaybackService = WindowPlaybackService.this;
            return new c(windowPlaybackService, windowPlaybackService);
        }
    });
    public final i14 d = kotlin.b.b(new tu2() { // from class: com.snaptube.premium.playback.window.WindowPlaybackService$mNotificationManager$2
        {
            super(0);
        }

        @Override // o.tu2
        @Nullable
        public final NotificationManager invoke() {
            Object systemService = WindowPlaybackService.this.getSystemService("notification");
            if (systemService instanceof NotificationManager) {
                return (NotificationManager) systemService;
            }
            return null;
        }
    });

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(Context context) {
            cr3.f(context, "context");
            Intent intent = new Intent(context, WindowPlaybackService.class);
            intent.setAction("com.snaptube.premium.WINDOW_HIDE");
            NavigationManager.B1(context, intent);
        }

        public final void b(Context context) {
            cr3.f(context, "context");
            Intent intent = new Intent(context, WindowPlaybackService.class);
            intent.setAction("com.snaptube.premium.WINDOW_INIT");
            NavigationManager.B1(context, intent);
        }

        public final void c(Context context, Intent intent) {
            cr3.f(context, "context");
            cr3.f(intent, "intent");
            intent.setAction("com.snaptube.premium.WINDOW_PLAY");
            intent.setComponent(new ComponentName(context, WindowPlaybackService.class));
            NavigationManager.A1(context, intent);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Override // o.lf3
    public void a() {
        try {
            Notification notification = this.a;
            if (notification != null) {
                com.snaptube.premium.notification.a.a.d(101, notification);
            }
        } catch (Exception unused) {
            b();
            this.b = d();
            f().y0(this.b);
        }
    }

    @Override // o.lf3
    public void b() {
        stopForeground(true);
    }

    public final Notification c() {
        RemoteViews remoteViews = this.b;
        if (remoteViews == null) {
            remoteViews = d();
        }
        Notification c = STNotification.DOWNLOAD_AND_PLAY.builderWithIcon().m(remoteViews).M(1).h(false).c();
        cr3.e(c, "DOWNLOAD_AND_PLAY.builde…l(false)\n        .build()");
        return c;
    }

    public final RemoteViews d() {
        return new RemoteViews(getPackageName(), (int) R.layout.notification_big);
    }

    public final Intent e() {
        return new Intent("com.snaptube.premium.WINDOW_CLOSE", null, this, WindowPlaybackService.class);
    }

    public final c f() {
        return (c) this.c.getValue();
    }

    @Override // android.app.Service
    public IBinder onBind(Intent intent) {
        cr3.f(intent, "intent");
        return null;
    }

    @Override // android.app.Service, android.content.ComponentCallbacks
    public void onConfigurationChanged(Configuration configuration) {
        cr3.f(configuration, "newConfig");
        super.onConfigurationChanged(configuration);
        f().u0();
    }

    @Override // android.app.Service
    public void onCreate() {
        super.onCreate();
        this.b = d();
    }

    @Override // android.app.Service
    public void onDestroy() {
        super.onDestroy();
        f().onDestroy();
    }

    @Override // android.app.Service
    public int onStartCommand(Intent intent, int i, int i2) {
        String action;
        VideoPlayInfo videoPlayInfo;
        if (intent != null && intent.getAction() != null && (action = intent.getAction()) != null) {
            switch (action.hashCode()) {
                case 507946995:
                    if (action.equals("com.snaptube.premium.WINDOW_CLOSE")) {
                        f().e0(true);
                        break;
                    }
                    break;
                case 1402004423:
                    if (action.equals("com.snaptube.premium.WINDOW_HIDE")) {
                        f().e0(false);
                        break;
                    }
                    break;
                case 1402039189:
                    if (action.equals("com.snaptube.premium.WINDOW_INIT")) {
                        f().h0();
                        break;
                    }
                    break;
                case 1402245561:
                    if (action.equals("com.snaptube.premium.WINDOW_PLAY")) {
                        RemoteViews remoteViews = this.b;
                        if (remoteViews != null) {
                            Context applicationContext = getApplicationContext();
                            cr3.e(applicationContext, "this.applicationContext");
                            remoteViews.setOnClickPendingIntent(R.id.stop_service, yn5.h(applicationContext, 0, e(), 0));
                        }
                        f().y0(this.b);
                        Notification c = c();
                        this.a = c;
                        l47.a.b(this, 101, c);
                        f().t0(intent);
                        nf3 action2 = new ReportPropertyBuilder().setEventName("VideoPlay").setAction("window_play.start");
                        cr3.e(action2, "ReportPropertyBuilder()\n…ACTION_WINDOW_PLAY_START)");
                        Parcelable parcelableExtra = intent.getParcelableExtra("video_play_info");
                        VideoDetailInfo videoDetailInfo = null;
                        if (parcelableExtra instanceof VideoPlayInfo) {
                            videoPlayInfo = (VideoPlayInfo) parcelableExtra;
                        } else {
                            videoPlayInfo = null;
                        }
                        if (videoPlayInfo != null) {
                            videoDetailInfo = videoPlayInfo.videoDetailInfo;
                        }
                        at5.d(at5.c(action2, videoDetailInfo), "from", intent.getStringExtra("key.from")).reportEvent();
                        break;
                    }
                    break;
            }
        }
        return 2;
    }
}
