package com.google.ads.interactivemedia.v3.internal;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.view.Choreographer;
import com.mbridge.msdk.playercommon.exoplayer2.C;
/* loaded from: classes2.dex */
final class vs implements Handler.Callback, Choreographer.FrameCallback {
    private static final vs b = new vs();
    public volatile long a = C.TIME_UNSET;
    private final Handler c;
    private final HandlerThread d;
    private Choreographer e;
    private int f;

    private vs() {
        HandlerThread handlerThread = new HandlerThread("ChoreographerOwner:Handler");
        this.d = handlerThread;
        handlerThread.start();
        Handler a = vf.a(handlerThread.getLooper(), (Handler.Callback) this);
        this.c = a;
        a.sendEmptyMessage(0);
    }

    public static vs a() {
        return b;
    }

    public final void b() {
        this.c.sendEmptyMessage(1);
    }

    public final void c() {
        this.c.sendEmptyMessage(2);
    }

    @Override // android.view.Choreographer.FrameCallback
    public final void doFrame(long j) {
        this.a = j;
        this.e.postFrameCallbackDelayed(this, 500L);
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        int i = message.what;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return false;
                }
                int i2 = this.f - 1;
                this.f = i2;
                if (i2 == 0) {
                    this.e.removeFrameCallback(this);
                    this.a = C.TIME_UNSET;
                }
                return true;
            }
            int i3 = this.f + 1;
            this.f = i3;
            if (i3 == 1) {
                this.e.postFrameCallback(this);
            }
            return true;
        }
        this.e = Choreographer.getInstance();
        return true;
    }
}
