package com.google.ads.interactivemedia.v3.internal;

import android.annotation.SuppressLint;
import android.content.Context;
/* loaded from: classes2.dex */
public final class n {
    @SuppressLint({"StaticFieldLeak"})
    private static n a = new n();
    private Context b;

    private n() {
    }

    public static n a() {
        return a;
    }

    public final Context b() {
        return this.b;
    }

    public final void a(Context context) {
        this.b = context != null ? context.getApplicationContext() : null;
    }
}
