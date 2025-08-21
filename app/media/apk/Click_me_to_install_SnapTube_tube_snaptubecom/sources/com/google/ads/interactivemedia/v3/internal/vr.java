package com.google.ads.interactivemedia.v3.internal;

import android.annotation.TargetApi;
import android.hardware.display.DisplayManager;
/* JADX INFO: Access modifiers changed from: package-private */
@TargetApi(17)
/* loaded from: classes2.dex */
public final class vr implements DisplayManager.DisplayListener {
    private final DisplayManager a;
    private final /* synthetic */ vq b;

    public vr(vq vqVar, DisplayManager displayManager) {
        this.b = vqVar;
        this.a = displayManager;
    }

    public final void a() {
        this.a.registerDisplayListener(this, null);
    }

    public final void b() {
        this.a.unregisterDisplayListener(this);
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayAdded(int i) {
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayChanged(int i) {
        if (i != 0) {
            return;
        }
        this.b.c();
    }

    @Override // android.hardware.display.DisplayManager.DisplayListener
    public final void onDisplayRemoved(int i) {
    }
}
