package com.pgl.ssdk;

import android.os.HandlerThread;
import com.pgl.ssdk.a1;
import java.lang.ref.WeakReference;
/* loaded from: classes3.dex */
public class x0 extends a1 implements y0 {
    private final HandlerThread b;

    public x0(HandlerThread handlerThread, a1.a aVar) {
        super(handlerThread.getLooper(), aVar);
        this.b = handlerThread;
    }

    public void a(String str) {
    }

    public void a(a1.a aVar) {
        this.a = new WeakReference<>(aVar);
    }
}
