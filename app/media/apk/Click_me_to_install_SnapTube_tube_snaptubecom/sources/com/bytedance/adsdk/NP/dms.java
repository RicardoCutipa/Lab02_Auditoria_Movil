package com.bytedance.adsdk.NP;

import android.os.Handler;
import android.os.Looper;
import com.bytedance.component.sdk.annotation.RestrictTo;
import java.util.ArrayList;
import java.util.LinkedHashSet;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.FutureTask;
/* loaded from: classes.dex */
public class dms<T> {
    public static Executor EW = Executors.newCachedThreadPool();
    private final Set<YB<T>> NP;
    private final Handler Zd;
    private final Set<YB<Throwable>> lc;
    private volatile ypP<T> oA;

    /* loaded from: classes.dex */
    public class EW extends FutureTask<ypP<T>> {
        public EW(Callable<ypP<T>> callable) {
            super(callable);
        }

        @Override // java.util.concurrent.FutureTask
        public void done() {
            if (!isCancelled()) {
                try {
                    dms.this.EW((ypP) get());
                } catch (InterruptedException | ExecutionException e) {
                    dms.this.EW(new ypP(e));
                }
            }
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public dms(Callable<ypP<T>> callable) {
        this(callable, false);
    }

    public synchronized dms<T> NP(YB<T> yb) {
        this.NP.remove(yb);
        return this;
    }

    public synchronized dms<T> Zd(YB<Throwable> yb) {
        this.lc.remove(yb);
        return this;
    }

    public synchronized dms<T> lc(YB<Throwable> yb) {
        try {
            ypP<T> ypp = this.oA;
            if (ypp != null && ypp.NP() != null) {
                yb.EW(ypp.NP());
            }
            this.lc.add(yb);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY})
    public dms(Callable<ypP<T>> callable, boolean z) {
        this.NP = new LinkedHashSet(1);
        this.lc = new LinkedHashSet(1);
        this.Zd = new Handler(Looper.getMainLooper());
        this.oA = null;
        if (z) {
            try {
                EW((ypP) callable.call());
                return;
            } catch (Throwable th) {
                EW((ypP) new ypP<>(th));
                return;
            }
        }
        EW.execute(new EW(callable));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(ypP<T> ypp) {
        if (this.oA == null) {
            this.oA = ypp;
            EW();
            return;
        }
        throw new IllegalStateException("A task may only be set once.");
    }

    public synchronized dms<T> EW(YB<T> yb) {
        try {
            ypP<T> ypp = this.oA;
            if (ypp != null && ypp.EW() != null) {
                yb.EW(ypp.EW());
            }
            this.NP.add(yb);
        } catch (Throwable th) {
            throw th;
        }
        return this;
    }

    private void EW() {
        this.Zd.post(new Runnable() { // from class: com.bytedance.adsdk.NP.dms.1
            @Override // java.lang.Runnable
            public void run() {
                ypP ypp = dms.this.oA;
                if (ypp == null) {
                    return;
                }
                if (ypp.EW() != null) {
                    dms.this.EW((dms) ypp.EW());
                } else {
                    dms.this.EW(ypp.NP());
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void EW(T t) {
        for (YB yb : new ArrayList(this.NP)) {
            yb.EW(t);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public synchronized void EW(Throwable th) {
        ArrayList<YB> arrayList = new ArrayList(this.lc);
        if (arrayList.isEmpty()) {
            return;
        }
        for (YB yb : arrayList) {
            yb.EW(th);
        }
    }
}
