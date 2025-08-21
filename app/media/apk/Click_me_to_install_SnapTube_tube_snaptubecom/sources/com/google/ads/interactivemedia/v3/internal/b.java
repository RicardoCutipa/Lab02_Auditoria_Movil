package com.google.ads.interactivemedia.v3.internal;

import android.content.Context;
/* loaded from: classes2.dex */
public final class b {
    private boolean a;

    public final boolean a() {
        return this.a;
    }

    public final void a(Context context) {
        ho.a(context, "Application Context cannot be null");
        if (this.a) {
            return;
        }
        this.a = true;
        g.a().a(context);
        k.a().a(context);
        z.a(context);
        n.a().a(context);
    }
}
