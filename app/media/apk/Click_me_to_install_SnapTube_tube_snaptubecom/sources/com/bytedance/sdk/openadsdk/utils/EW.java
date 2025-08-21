package com.bytedance.sdk.openadsdk.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.View;
import android.view.Window;
import androidx.annotation.NonNull;
import com.bytedance.sdk.openadsdk.ApmHelper;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes2.dex */
public class EW implements Application.ActivityLifecycleCallbacks {
    public static boolean EW = false;
    public static long NP;
    public static long lc;
    private volatile WeakReference<Activity> dms;
    private final AtomicBoolean Zd = new AtomicBoolean(false);
    private final RunnableC0190EW oA = new RunnableC0190EW();
    private final Zd bTk = new Zd();
    private final lc oIF = new lc();
    private final NP dZO = new NP();
    private int seu = 0;
    private volatile CopyOnWriteArrayList<WeakReference<com.bytedance.sdk.component.adexpress.EW>> AJB = new CopyOnWriteArrayList<>();
    private HandlerThread YB = null;
    private Handler ypP = null;
    private final LinkedList<Activity> Wd = new LinkedList<>();

    /* renamed from: com.bytedance.sdk.openadsdk.utils.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class RunnableC0190EW implements Runnable {
        @Override // java.lang.Runnable
        public void run() {
            MP.lc(new com.bytedance.sdk.component.dZO.dZO("reportPvFromBackGround") { // from class: com.bytedance.sdk.openadsdk.utils.EW.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    ApmHelper.reportPvFromBackGround();
                }
            });
        }
    }

    /* loaded from: classes2.dex */
    public static class NP implements Runnable {
        private NP() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.bTk.NP.EW().NP();
            com.bytedance.sdk.openadsdk.Zd.EW.Mw sZ = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().sZ();
            if (sZ != null && !sZ.EW() && com.bytedance.sdk.component.utils.Jjt.dZO(com.bytedance.sdk.openadsdk.core.PS.EW())) {
                com.bytedance.sdk.openadsdk.Zd.EW.Zd.EW(com.bytedance.sdk.openadsdk.core.ypP.EW(com.bytedance.sdk.openadsdk.core.PS.EW()));
            }
        }
    }

    /* loaded from: classes2.dex */
    public class Zd implements Runnable {
        public Zd() {
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.openadsdk.core.Wd.NP().removeMessages(1001);
            if (com.bytedance.sdk.openadsdk.core.PS.EW() == null) {
                return;
            }
            com.bytedance.sdk.openadsdk.core.YB.EW.NP();
        }
    }

    /* loaded from: classes2.dex */
    public class lc implements Runnable {
        public lc() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (ApmHelper.isIsInit()) {
                Handler NP = com.bytedance.sdk.openadsdk.core.Wd.NP();
                Message obtain = Message.obtain(NP, EW.this.oA);
                obtain.what = 1001;
                NP.sendMessageDelayed(obtain, 30000L);
            }
        }
    }

    /* loaded from: classes2.dex */
    public class oA implements Runnable {
        private long NP;
        private boolean Zd;
        private long lc;

        public oA(long j, long j2, boolean z) {
            this.NP = j;
            this.lc = j2;
            this.Zd = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.Zd) {
                com.bytedance.sdk.openadsdk.Wd.lc.EW().EW(this.NP / 1000, this.lc / 1000);
            }
            EW.this.Zd();
        }
    }

    public EW() {
        lc();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void Zd() {
        com.bytedance.sdk.openadsdk.Zd.EW.EW.EW();
    }

    private void lc() {
        HandlerThread handlerThread = new HandlerThread("lifecycle", 10);
        this.YB = handlerThread;
        handlerThread.start();
        this.ypP = new Handler(this.YB.getLooper());
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        this.Wd.addFirst(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        if (this.AJB != null && this.AJB.size() > 0) {
            Iterator<WeakReference<com.bytedance.sdk.component.adexpress.EW>> it2 = this.AJB.iterator();
            while (it2.hasNext()) {
                WeakReference<com.bytedance.sdk.component.adexpress.EW> next = it2.next();
                if (next != null && next.get() != null) {
                    try {
                        next.get().EW(activity);
                    } catch (Throwable unused) {
                    }
                }
            }
        }
        if (this.dms != null && this.dms.get() == activity) {
            this.dms = null;
        }
        this.Wd.remove(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        int i = this.seu - 1;
        this.seu = i;
        if (i < 0) {
            this.seu = 0;
        }
        if (ApmHelper.isIsInit()) {
            EW(this.oIF);
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        EW(this.bTk);
        if (!EW) {
            NP = System.currentTimeMillis();
            EW = true;
        }
        this.dms = new WeakReference<>(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(final Activity activity) {
        Window window;
        if (jio.NP() && (window = activity.getWindow()) != null) {
            final View decorView = window.getDecorView();
            decorView.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.bytedance.sdk.openadsdk.utils.EW.1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(@NonNull View view) {
                    decorView.removeOnAttachStateChangeListener(this);
                    if (jio.Zd(activity)) {
                        jio.EW(true);
                    }
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(@NonNull View view) {
                    decorView.removeOnAttachStateChangeListener(this);
                }
            });
        }
        this.seu++;
        this.ypP.removeCallbacks(this.dZO);
        if (this.Zd.get()) {
            EW(this.dZO);
        }
        this.Zd.set(false);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        if (this.seu <= 0) {
            this.Zd.set(true);
        }
        if (EW()) {
            EW = false;
            com.bytedance.sdk.openadsdk.core.Wd.NP.set(false);
            lc = System.currentTimeMillis();
            EW(this.dZO);
        }
        EW(new oA(NP, lc, EW()));
    }

    private void EW(Runnable runnable) {
        if (!this.YB.isAlive()) {
            lc();
        }
        this.ypP.postDelayed(runnable, 1000L);
    }

    public boolean NP(com.bytedance.sdk.component.adexpress.EW ew) {
        return this.AJB.remove(new WeakReference(ew));
    }

    public Activity NP() {
        if (this.Wd.isEmpty()) {
            return null;
        }
        return this.Wd.getFirst();
    }

    public void EW(com.bytedance.sdk.component.adexpress.EW ew) {
        this.AJB.add(new WeakReference<>(ew));
    }

    public boolean EW() {
        return this.Zd.get();
    }

    public boolean EW(boolean z) {
        Activity activity;
        Window window;
        return (this.dms == null || (activity = this.dms.get()) == null || (window = activity.getWindow()) == null) ? z : window.getDecorView().hasWindowFocus();
    }
}
