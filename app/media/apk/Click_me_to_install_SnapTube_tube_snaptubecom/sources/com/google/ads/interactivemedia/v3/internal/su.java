package com.google.ads.interactivemedia.v3.internal;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Handler;
import android.os.Looper;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes2.dex */
public final class su extends BroadcastReceiver {
    private static su a;
    private final Handler b = new Handler(Looper.getMainLooper());
    private final ArrayList<WeakReference<ss>> c = new ArrayList<>();

    private su() {
    }

    public static synchronized su a(Context context) {
        su suVar;
        synchronized (su.class) {
            try {
                if (a == null) {
                    a = new su();
                    IntentFilter intentFilter = new IntentFilter();
                    intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
                    context.registerReceiver(a, intentFilter);
                }
                suVar = a;
            } catch (Throwable th) {
                throw th;
            }
        }
        return suVar;
    }

    public final /* synthetic */ void b(ss ssVar) {
        ssVar.d();
    }

    @Override // android.content.BroadcastReceiver
    public final synchronized void onReceive(Context context, Intent intent) {
        if (isInitialStickyBroadcast()) {
            return;
        }
        a();
        for (int i = 0; i < this.c.size(); i++) {
            ss ssVar = this.c.get(i).get();
            if (ssVar != null) {
                ssVar.d();
            }
        }
    }

    public final synchronized void a(final ss ssVar) {
        a();
        this.c.add(new WeakReference<>(ssVar));
        this.b.post(new Runnable(this, ssVar) { // from class: com.google.ads.interactivemedia.v3.internal.sv
            private final su a;
            private final ss b;

            {
                this.a = this;
                this.b = ssVar;
            }

            @Override // java.lang.Runnable
            public final void run() {
                this.a.b(this.b);
            }
        });
    }

    private final void a() {
        for (int size = this.c.size() - 1; size >= 0; size--) {
            if (this.c.get(size).get() == null) {
                this.c.remove(size);
            }
        }
    }
}
