package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
/* loaded from: classes2.dex */
final class af implements Runnable {
    @Override // java.lang.Runnable
    public final void run() {
        Handler handler;
        Handler handler2;
        Runnable runnable;
        Handler handler3;
        Runnable runnable2;
        handler = ac.c;
        if (handler != null) {
            handler2 = ac.c;
            runnable = ac.j;
            handler2.post(runnable);
            handler3 = ac.c;
            runnable2 = ac.k;
            handler3.postDelayed(runnable2, 200L);
        }
    }
}
