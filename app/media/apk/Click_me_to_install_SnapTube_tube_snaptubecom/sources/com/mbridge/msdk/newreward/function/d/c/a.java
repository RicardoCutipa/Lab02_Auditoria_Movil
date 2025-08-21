package com.mbridge.msdk.newreward.function.d.c;

import android.text.TextUtils;
/* loaded from: classes3.dex */
public abstract class a<Resource> implements o {
    private final com.mbridge.msdk.newreward.function.d.a.b b;
    private final com.mbridge.msdk.newreward.function.d.a.a c;
    private int d = 0;
    private boolean e = false;
    private boolean f = false;
    protected boolean a = false;

    public a(com.mbridge.msdk.newreward.function.d.a.b bVar, com.mbridge.msdk.newreward.function.d.a.a aVar) {
        this.b = bVar;
        this.c = aVar;
    }

    public final com.mbridge.msdk.newreward.function.d.a.b a() {
        return this.b;
    }

    public final com.mbridge.msdk.newreward.function.d.a.a b() {
        return this.c;
    }

    public boolean c() {
        if (!TextUtils.isEmpty(j()) && !g() && !this.e) {
            return false;
        }
        return true;
    }

    public boolean d() {
        if (!TextUtils.isEmpty(j()) && !i() && !this.f) {
            return false;
        }
        return true;
    }

    public final int e() {
        return this.d;
    }

    public final void a(boolean z) {
        this.a = z;
    }

    public final void b(boolean z) {
        this.e = z;
    }

    public final void a(int i) {
        this.d = i;
    }
}
