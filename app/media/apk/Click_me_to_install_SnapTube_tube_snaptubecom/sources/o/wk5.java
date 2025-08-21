package o;

import android.app.Activity;
import android.app.PendingIntent;
import android.app.PictureInPictureParams;
import android.app.RemoteAction;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.graphics.drawable.Icon;
import android.util.Rational;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VideoPlaybackActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.utils.WindowPlayUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public class wk5 {
    public static boolean i = false;
    public Activity a;
    public he3 b;
    public BroadcastReceiver c;
    public final PictureInPictureParams.Builder d = pk5.a();
    public boolean e = false;
    public boolean f = false;
    public boolean g = v45.b(PhoenixApplication.y());
    public ee3 h = new a();

    /* loaded from: classes4.dex */
    public class b extends BroadcastReceiver {
        public b() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (intent != null && intent.getAction() != null && vv7.U(wk5.this.a)) {
                String action = intent.getAction();
                if ("pip_play_pause".equals(action)) {
                    wk5.this.i().I2();
                } else if ("pip_play_previous".equals(action)) {
                    VideoPlaybackController i = wk5.this.i();
                    if (i.k1() && !i.f1()) {
                        i.J1();
                    }
                } else if ("pip_play_next".equals(action)) {
                    VideoPlaybackController i2 = wk5.this.i();
                    if (i2.d1() && !i2.f1()) {
                        i2.E1();
                    }
                }
            }
        }
    }

    public wk5(he3 he3Var) {
        this.a = he3Var.getActivity();
        this.b = he3Var;
    }

    public final boolean e() {
        boolean isInPictureInPictureMode;
        if (WindowPlayUtils.h() && WindowPlayUtils.d() && this.f) {
            isInPictureInPictureMode = this.a.isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                return false;
            }
            return true;
        }
        return false;
    }

    public boolean f(int i2, int i3) {
        PictureInPictureParams build;
        boolean enterPictureInPictureMode;
        try {
            this.d.setAspectRatio(g(i2, i3));
            Activity activity = this.a;
            build = this.d.build();
            enterPictureInPictureMode = activity.enterPictureInPictureMode(build);
            return enterPictureInPictureMode;
        } catch (Exception e) {
            e.printStackTrace();
            ProductionEnv.throwExceptForDebugging("EnterPipModeException", e);
            return false;
        }
    }

    public final Rational g(int i2, int i3) {
        double d = i2 / i3;
        if (d > 2.38d) {
            return new Rational(238, 100);
        }
        if (d < 0.42d) {
            return new Rational(100, 238);
        }
        return new Rational(i2, i3);
    }

    public ee3 h() {
        return this.h;
    }

    public final VideoPlaybackController i() {
        return this.b.k();
    }

    public boolean j() {
        return WindowPlayUtils.f(this.a);
    }

    public void k() {
        RxBus.d().f(1238);
        i = false;
        r();
    }

    public void l() {
        boolean isInPictureInPictureMode;
        if (WindowPlayUtils.h()) {
            isInPictureInPictureMode = this.a.isInPictureInPictureMode();
            this.e = isInPictureInPictureMode;
        }
    }

    public void m(boolean z, Configuration configuration) {
        boolean b2;
        if (z) {
            s();
            p();
            i = true;
        } else {
            r();
            i = false;
        }
        this.f = z;
        if (!z && (b2 = v45.b(PhoenixApplication.y())) != this.g) {
            this.g = b2;
            this.b.A();
        }
    }

    public void n() {
        if (e()) {
            m(false, this.a.getResources().getConfiguration());
        }
    }

    public void o() {
        boolean isInPictureInPictureMode;
        if (WindowPlayUtils.h() && this.e) {
            isInPictureInPictureMode = this.a.isInPictureInPictureMode();
            if (!isInPictureInPictureMode && !this.a.isFinishing()) {
                this.a.finish();
            }
        }
    }

    public final void p() {
        r();
        this.c = new b();
        IntentFilter intentFilter = new IntentFilter();
        intentFilter.addAction("pip_play_pause");
        intentFilter.addAction("pip_play_previous");
        intentFilter.addAction("pip_play_next");
        vc0.a(this.a, this.c, intentFilter, 2);
    }

    public final void q() {
        PictureInPictureParams build;
        if ((vv7.U(this.a) || (this.a instanceof VideoPlaybackActivity)) && ((FragmentActivity) this.a).getLifecycle().b().isAtLeast(Lifecycle.State.STARTED)) {
            try {
                Activity activity = this.a;
                build = this.d.build();
                activity.setPictureInPictureParams(build);
            } catch (Exception e) {
                WindowPlayUtils.o(false);
                this.a.finish();
                ProductionEnv.throwExceptForDebugging("IllegalArgumentException", new RuntimeException("setPictureInPictureParams failed", e));
            }
        }
    }

    public final void r() {
        BroadcastReceiver broadcastReceiver = this.c;
        if (broadcastReceiver != null) {
            this.a.unregisterReceiver(broadcastReceiver);
            this.c = null;
        }
    }

    public void s() {
        int i2;
        Icon createWithResource;
        int i3;
        Icon createWithResource2;
        CharSequence charSequence;
        int i4;
        Icon createWithResource3;
        if (!vv7.U(this.a) && !(this.a instanceof VideoPlaybackActivity)) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        boolean N = i().N();
        if (!N) {
            N = i().K0().p();
        }
        boolean k1 = i().k1();
        Intent putExtra = new Intent("pip_play_previous").putExtra("btn_enable", k1);
        putExtra.setPackage(this.a.getPackageName());
        PendingIntent f = yn5.f(this.a, 1, putExtra, 134217728);
        if (k1) {
            i2 = R.drawable.ic_playlast_filled;
        } else {
            i2 = R.drawable.ic_playlast_disabled;
        }
        createWithResource = Icon.createWithResource(this.a, i2);
        RemoteAction a2 = nk5.a(createWithResource, "pip_play_previous", "pip_play_previous", f);
        a2.setEnabled(k1);
        arrayList.add(a2);
        String str = "pip_play_pause";
        Intent intent = new Intent("pip_play_pause");
        intent.setPackage(this.a.getPackageName());
        PendingIntent f2 = yn5.f(this.a, 2, intent, 134217728);
        Activity activity = this.a;
        if (N) {
            i3 = R.drawable.ic_pause_filled;
        } else {
            i3 = R.drawable.ic_play_filled;
        }
        createWithResource2 = Icon.createWithResource(activity, i3);
        if (i().g1()) {
            createWithResource2 = Icon.createWithResource(this.a, (int) R.drawable.ic_refresh);
        }
        ok5.a();
        if (N) {
            charSequence = "pip_play_pause";
        } else {
            charSequence = "pip_play_play";
        }
        if (!N) {
            str = "pip_play_play";
        }
        arrayList.add(nk5.a(createWithResource2, charSequence, str, f2));
        boolean d1 = i().d1();
        Intent putExtra2 = new Intent("pip_play_next").putExtra("btn_enable", d1);
        putExtra2.setPackage(this.a.getPackageName());
        PendingIntent f3 = yn5.f(this.a, 3, putExtra2, 134217728);
        if (d1) {
            i4 = R.drawable.ic_playnext_filled;
        } else {
            i4 = R.drawable.ic_playnext_disabled;
        }
        createWithResource3 = Icon.createWithResource(this.a, i4);
        RemoteAction a3 = nk5.a(createWithResource3, "pip_play_next", "pip_play_next", f3);
        a3.setEnabled(d1);
        arrayList.add(a3);
        this.d.setActions(arrayList);
        q();
    }

    public final void t(int i2, int i3) {
        this.d.setAspectRatio(g(i2, i3));
        q();
    }

    /* loaded from: classes4.dex */
    public class a implements ee3 {
        public a() {
        }

        @Override // o.ee3
        public void a(int i, int i2) {
            boolean isInPictureInPictureMode;
            isInPictureInPictureMode = wk5.this.a.isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                wk5.this.t(i, i2);
                wk5.this.b.z2(i, i2);
            }
        }

        @Override // o.ee3
        public void i(boolean z, int i) {
            boolean isInPictureInPictureMode;
            isInPictureInPictureMode = wk5.this.a.isInPictureInPictureMode();
            if (isInPictureInPictureMode) {
                wk5.this.s();
            }
        }

        @Override // o.ee3
        public /* synthetic */ void j(int i, long j) {
            de3.a(this, i, j);
        }

        @Override // o.ee3
        public /* synthetic */ void onRenderedFirstFrame() {
            de3.b(this);
        }

        @Override // o.ee3
        public void b() {
        }

        @Override // o.ee3
        public void e(ExoPlaybackException exoPlaybackException) {
        }
    }
}
