package com.mbridge.msdk.mbnative.controller;

import android.os.Handler;
/* loaded from: classes3.dex */
public abstract class a {
    public Handler a;

    public abstract void a(int i, long j, int i2, String str);

    public final synchronized void a(long j, int i, boolean z, String str, String str2) {
        a(1, j, i, str2);
    }
}
