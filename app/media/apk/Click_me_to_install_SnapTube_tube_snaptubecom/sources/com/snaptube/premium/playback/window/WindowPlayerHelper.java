package com.snaptube.premium.playback.window;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.dialog.WindowPermissionActivity;
import com.snaptube.premium.utils.WindowPlayUtils;
import kotlin.Metadata;
import o.ai;
import o.cr3;
import o.i24;
import o.ic3;
import o.nf1;
import o.qs5;
import o.sa3;
import o.vc0;
import o.vp3;
import o.yn5;
/* loaded from: classes4.dex */
public final class WindowPlayerHelper {
    public static final WindowPlayerHelper a = new WindowPlayerHelper();
    public static int b;

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0003¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0003¢\u0006\u0004\b\u000b\u0010\nR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001e\u0010\u0014\u001a\u0004\u0018\u00010\u00108B@\u0002X\u0082\u000e¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\f\u0010\u0013R\u0016\u0010\u0018\u001a\u00020\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0019"}, d2 = {"Lcom/snaptube/premium/playback/window/WindowPlayerHelper$PlaybackLifecycleObserver;", "Lo/i24;", "Landroid/app/Activity;", "mActivity", "Lo/sa3;", "mPlaybackController", "<init>", "(Landroid/app/Activity;Lo/sa3;)V", "Lo/dd8;", "onResume", "()V", "onPause", "a", "Landroid/app/Activity;", "b", "Lo/sa3;", "Lcom/snaptube/premium/playback/window/WindowPlayerHelper$a;", com.snaptube.player_guide.c.a, "Lcom/snaptube/premium/playback/window/WindowPlayerHelper$a;", "()Lcom/snaptube/premium/playback/window/WindowPlayerHelper$a;", "mVirtualKeyReceiver", "", "d", "Z", "hasRegisteredReceiver", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class PlaybackLifecycleObserver implements i24 {
        public final Activity a;
        public final sa3 b;
        public a c;
        public boolean d;

        public PlaybackLifecycleObserver(Activity activity, sa3 sa3Var) {
            cr3.f(activity, "mActivity");
            cr3.f(sa3Var, "mPlaybackController");
            this.a = activity;
            this.b = sa3Var;
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
        private final void onPause() {
            if (a() != null && this.d) {
                this.a.unregisterReceiver(a());
                this.d = false;
            }
        }

        @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
        private final void onResume() {
            if (!ai.d() && a() != null) {
                IntentFilter intentFilter = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
                Activity activity = this.a;
                a a = a();
                cr3.c(a);
                vc0.a(activity, a, intentFilter, 2);
                this.d = true;
            }
        }

        public final a a() {
            a aVar = this.c;
            if (aVar != null) {
                return aVar;
            }
            if (!d.a.b()) {
                return null;
            }
            a aVar2 = new a(this.a, this.b);
            this.c = aVar2;
            return aVar2;
        }
    }

    /* loaded from: classes4.dex */
    public static final class a extends BroadcastReceiver {
        public static final C0426a c = new C0426a(null);
        public final Activity a;
        public final sa3 b;

        /* renamed from: com.snaptube.premium.playback.window.WindowPlayerHelper$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public static final class C0426a {
            public C0426a() {
            }

            public /* synthetic */ C0426a(nf1 nf1Var) {
                this();
            }
        }

        public a(Activity activity, sa3 sa3Var) {
            cr3.f(activity, "mActivity");
            cr3.f(sa3Var, "mPlaybackController");
            this.a = activity;
            this.b = sa3Var;
        }

        public final void a(Context context) {
            if (this.b.b()) {
                WindowPlayerHelper.a.d(this.a, this.b, true);
            }
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            cr3.f(context, "context");
            cr3.f(intent, "intent");
            String stringExtra = intent.getStringExtra("reason");
            if (!cr3.a(stringExtra, "recentapps") && cr3.a(stringExtra, "homekey")) {
                a(context);
            }
        }
    }

    public static final void b(Activity activity) {
        FragmentActivity fragmentActivity;
        sa3 e;
        cr3.f(activity, "activity");
        b--;
        d dVar = d.a;
        if (!dVar.b() || !(activity instanceof FragmentActivity) || (e = qs5.e((fragmentActivity = (FragmentActivity) activity))) == null) {
            return;
        }
        VideoDetailInfo H = e.H();
        if ((H != null && !H.G) || !e.b()) {
            return;
        }
        if (fragmentActivity.isFinishing() || (b == 0 && dVar.d())) {
            a.d(activity, e, false);
        }
    }

    public static final void c(Activity activity) {
        cr3.f(activity, "activity");
        b++;
    }

    public final void d(Activity activity, sa3 sa3Var, boolean z) {
        VideoDetailInfo H;
        ic3 D;
        if ((activity instanceof ExploreActivity) || (H = sa3Var.H()) == null || (D = sa3Var.D()) == null) {
            return;
        }
        Intent c = vp3.c(H);
        cr3.e(c, "buildVideoIntent(video)");
        if (z) {
            c.putExtra("move_stack_to_back", true);
            c.putExtra("key.from", "HomeKey");
        } else {
            c.putExtra("key.from", "BackPressed");
        }
        if (WindowPlayUtils.j()) {
            sa3Var.c0(D, c, true);
            c.setClass(activity, WindowPermissionActivity.class);
            yn5.e(activity, 0, c, 1073741824, true).send();
        } else if (!WindowPlayUtils.i()) {
        } else {
            sa3Var.c0(D, c, false);
            WindowPlaybackService.e.c(activity, c);
        }
    }
}
