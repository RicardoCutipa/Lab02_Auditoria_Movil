package com.snaptube.premium.playback;

import android.content.ComponentName;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.IBinder;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.g;
import com.snaptube.exoplayer.impl.VideoPlayInfo;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.service.PlayerService;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import kotlin.Metadata;
import o.cr3;
import o.j24;
import o.qf7;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bÆ\u0002\u0018\u00002\u00020\u0001:\u0001!B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0010\u0010\u0003J\u000f\u0010\u0011\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0011\u0010\u0003R\u001e\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001c\u0010\u001a\u001a\b\u0018\u00010\u0016R\u00020\u00178\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R\u0018\u0010\u001d\u001a\u0004\u0018\u00010\u001b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001cR\u0014\u0010 \u001a\u00020\u001e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u001f¨\u0006\""}, d2 = {"Lcom/snaptube/premium/playback/OnlineVideoPlaybackHelper;", "Landroidx/lifecycle/g;", "<init>", "()V", "Lo/j24;", "owner", "Lcom/snaptube/premium/playback/detail/VideoPlaybackController;", "controller", "Lo/dd8;", "d", "(Lo/j24;Lcom/snaptube/premium/playback/detail/VideoPlaybackController;)V", "source", "Landroidx/lifecycle/Lifecycle$Event;", NotificationCompat.CATEGORY_EVENT, "onStateChanged", "(Lo/j24;Landroidx/lifecycle/Lifecycle$Event;)V", "e", f.c, "Ljava/lang/ref/WeakReference;", "b", "Ljava/lang/ref/WeakReference;", "controllerRef", "Lcom/snaptube/premium/service/PlayerService$b;", "Lcom/snaptube/premium/service/PlayerService;", c.a, "Lcom/snaptube/premium/service/PlayerService$b;", "localBinder", "", "Ljava/lang/Integer;", "bindKey", "Landroid/content/ServiceConnection;", "Landroid/content/ServiceConnection;", "serviceConn", "OnlineVideoPlayMediator", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class OnlineVideoPlaybackHelper implements g {
    public static WeakReference b;
    public static PlayerService.b c;
    public static Integer d;
    public static final OnlineVideoPlaybackHelper a = new OnlineVideoPlaybackHelper();
    public static final ServiceConnection e = new a();

    @Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0011\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u000f\u0010\u0010\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u000fJ\u000f\u0010\u0011\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u000fJ\u000f\u0010\u0012\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0012\u0010\u000fJ\u000f\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0013\u0010\u000fJ\u000f\u0010\u0014\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0014\u0010\u000fJ\u000f\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0017R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c¨\u0006\u001d"}, d2 = {"Lcom/snaptube/premium/playback/OnlineVideoPlaybackHelper$OnlineVideoPlayMediator;", "Lcom/snaptube/premium/playback/FullMediaSessionMediator;", "Ljava/lang/ref/WeakReference;", "Lcom/snaptube/premium/playback/detail/VideoPlaybackController;", "ref", "<init>", "(Ljava/lang/ref/WeakReference;)V", "Lo/qf7;", "z", "()Lo/qf7;", "Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "q", "()Lcom/snaptube/exoplayer/impl/VideoPlayInfo;", "Lo/dd8;", "onPlay", "()V", "onPause", "U", "onSkipToNext", "onSkipToPrevious", "onStop", "", "Q", "()Z", "A", "a", "Ljava/lang/ref/WeakReference;", "getRef", "()Ljava/lang/ref/WeakReference;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class OnlineVideoPlayMediator extends FullMediaSessionMediator {
        public final WeakReference a;

        public OnlineVideoPlayMediator(WeakReference weakReference) {
            cr3.f(weakReference, "ref");
            this.a = weakReference;
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.ho4
        public boolean A() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                return videoPlaybackController.d1();
            }
            return false;
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.ho4
        public boolean Q() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                return videoPlaybackController.j1();
            }
            return false;
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.pc3
        public void U() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                videoPlaybackController.H1();
            }
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.pc3
        public void onPause() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                videoPlaybackController.A1();
            }
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.pc3
        public void onPlay() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                videoPlaybackController.H1();
            }
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.pc3
        public void onSkipToNext() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                videoPlaybackController.G1();
            }
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.pc3
        public void onSkipToPrevious() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                videoPlaybackController.I1();
            }
        }

        @Override // com.snaptube.premium.playback.FullMediaSessionMediator, o.pc3
        public void onStop() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                videoPlaybackController.t2(true);
            }
        }

        @Override // o.ho4
        public VideoPlayInfo q() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                return videoPlaybackController.M0();
            }
            return null;
        }

        @Override // o.ho4
        public qf7 z() {
            VideoPlaybackController videoPlaybackController = (VideoPlaybackController) this.a.get();
            if (videoPlaybackController != null) {
                return videoPlaybackController.K0();
            }
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public static final class a implements ServiceConnection {
        @Override // android.content.ServiceConnection
        public void onServiceConnected(ComponentName componentName, IBinder iBinder) {
            cr3.f(componentName, "name");
            cr3.f(iBinder, "binder");
            if (!(iBinder instanceof PlayerService.b)) {
                return;
            }
            ProductionEnv.d("ONLINE_VIDEO", "onServiceConnected");
            PlayerService.b bVar = (PlayerService.b) iBinder;
            OnlineVideoPlaybackHelper.c = bVar;
            WeakReference weakReference = OnlineVideoPlaybackHelper.b;
            if (weakReference != null) {
                bVar.a().k().o(new OnlineVideoPlayMediator(weakReference));
            }
        }

        @Override // android.content.ServiceConnection
        public void onServiceDisconnected(ComponentName componentName) {
            cr3.f(componentName, "name");
            ProductionEnv.d("ONLINE_VIDEO", "onServiceDisconnected");
            OnlineVideoPlaybackHelper.c = null;
        }
    }

    private OnlineVideoPlaybackHelper() {
    }

    public final void d(j24 j24Var, VideoPlaybackController videoPlaybackController) {
        cr3.f(j24Var, "owner");
        cr3.f(videoPlaybackController, "controller");
        Integer num = d;
        int hashCode = j24Var.hashCode();
        if (num != null && num.intValue() == hashCode) {
            return;
        }
        ProductionEnv.d("ONLINE_VIDEO", "bindPlaybackController");
        d = Integer.valueOf(j24Var.hashCode());
        j24Var.getLifecycle().a(this);
        b = new WeakReference(videoPlaybackController);
        e();
    }

    public final void e() {
        PlayerService a2;
        OnlineVideoPlaybackAdapter k;
        PlayerService.b bVar = c;
        if (bVar == null) {
            ProductionEnv.d("ONLINE_VIDEO", "bindService");
            PhoenixApplication.y().bindService(new Intent(PhoenixApplication.y(), PlayerService.class), e, 1);
            return;
        }
        WeakReference weakReference = b;
        if (weakReference != null && bVar != null && (a2 = bVar.a()) != null && (k = a2.k()) != null) {
            k.o(new OnlineVideoPlayMediator(weakReference));
        }
    }

    public final void f() {
        if (c != null) {
            ProductionEnv.d("ONLINE_VIDEO", "unbindService");
            PhoenixApplication.y().unbindService(e);
            c = null;
        }
    }

    @Override // androidx.lifecycle.g
    public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
        cr3.f(j24Var, "source");
        cr3.f(event, NotificationCompat.CATEGORY_EVENT);
        if (event == Lifecycle.Event.ON_DESTROY && VideoPlaybackFragment.C0.a().size() == 1) {
            WeakReference weakReference = b;
            if (weakReference != null) {
                weakReference.clear();
            }
            f();
        }
    }
}
