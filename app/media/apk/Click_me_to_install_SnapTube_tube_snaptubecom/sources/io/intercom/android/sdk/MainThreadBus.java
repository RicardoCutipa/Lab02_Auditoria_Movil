package io.intercom.android.sdk;

import android.os.Handler;
import android.os.Looper;
import o.fe0;
import o.y08;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes5.dex */
public class MainThreadBus extends fe0 {
    private final Handler mainThread;

    public MainThreadBus(y08 y08Var) {
        super(y08Var);
        this.mainThread = new Handler(Looper.getMainLooper());
    }

    @Override // o.fe0
    public void post(final Object obj) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            super.post(obj);
        } else {
            this.mainThread.post(new Runnable() { // from class: io.intercom.android.sdk.MainThreadBus.1
                @Override // java.lang.Runnable
                public void run() {
                    MainThreadBus.super.post(obj);
                }
            });
        }
    }

    @Override // o.fe0
    public void register(Object obj) {
        try {
            super.register(obj);
        } catch (Exception unused) {
        }
    }

    @Override // o.fe0
    public void unregister(Object obj) {
        try {
            super.unregister(obj);
        } catch (Exception unused) {
        }
    }
}
