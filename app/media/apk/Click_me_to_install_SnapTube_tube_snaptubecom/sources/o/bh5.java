package o;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import com.mbridge.msdk.newreward.function.common.MBridgeCommon;
import com.snaptube.util.ProductionEnv;
import java.util.Random;
import java.util.Timer;
import java.util.TimerTask;
/* loaded from: classes4.dex */
public class bh5 {
    public static bh5 k;
    public int a;
    public b i;
    public int b = 0;
    public long c = -1;
    public int d = 0;
    public boolean e = false;
    public long f = -1;
    public boolean g = false;
    public Timer h = new Timer();
    public Application.ActivityLifecycleCallbacks j = new a();

    /* loaded from: classes4.dex */
    public class b extends TimerTask {
        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            try {
                bh5.this.r();
            } catch (Exception e) {
                ProductionEnv.w("OnlineConfigTrigger", e.getMessage());
            }
        }

        public b() {
        }
    }

    public static bh5 i() {
        synchronized (bh5.class) {
            try {
                if (k == null) {
                    k = new bh5();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return k;
    }

    public final int h() {
        return ((new Random().nextInt(10) + 1) * MBridgeCommon.DEFAULT_LOAD_TIMEOUT) + 3600000;
    }

    public void j(Context context) {
        ((Application) context.getApplicationContext()).registerActivityLifecycleCallbacks(this.j);
        p();
    }

    public final void k() {
        n("onAppBackground");
        q();
    }

    public final void l() {
        n("onAppForeground");
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.f > 1800000) {
            o();
            this.f = currentTimeMillis;
        }
        p();
    }

    public final void m(long j) {
        n("onTrigger");
        pf7.b().d("OnlineConfigRequestTrigger");
        this.b++;
        this.c = j;
    }

    public final void n(String str) {
        ProductionEnv.d("OnlineConfigTrigger", str);
    }

    public final void o() {
        n("resetTriggerCondition");
        this.b = 0;
        this.c = -1L;
    }

    public final void p() {
        n("startTriggerTimer");
        if (!this.g) {
            this.a = h();
            n("startTimer mTimeTaskInterval：" + this.a);
            b bVar = new b();
            this.i = bVar;
            Timer timer = this.h;
            int i = this.a;
            timer.schedule(bVar, i, i);
        }
    }

    public final void q() {
        n("stopTriggerTimer");
        if (this.g) {
            this.i.cancel();
            this.g = false;
        }
    }

    public final void r() {
        boolean z;
        boolean z2 = false;
        if (this.b < 5) {
            z = true;
        } else {
            z = false;
        }
        long currentTimeMillis = System.currentTimeMillis();
        long j = this.c;
        z2 = (j == -1 || currentTimeMillis - j >= 1800000) ? true : true;
        n("triggerIfNeed isTriggerNumOK：" + z + " isTriggerTimeOK：" + z2);
        if (z && z2) {
            m(currentTimeMillis);
        }
    }

    /* loaded from: classes4.dex */
    public class a implements Application.ActivityLifecycleCallbacks {
        public a() {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            bh5.this.r();
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            bh5.this.d++;
            if (bh5.this.d == 1 && bh5.this.e) {
                bh5.this.l();
            }
            bh5.this.e = false;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (bh5.this.d >= 1) {
                bh5.this.d--;
            }
            if (bh5.this.d == 0) {
                bh5.this.e = true;
                bh5.this.k();
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }
}
