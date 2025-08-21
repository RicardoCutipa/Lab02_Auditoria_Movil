package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.upstream.HttpDataSource;
import o.ju;
import o.r78;
/* loaded from: classes2.dex */
public final class e extends HttpDataSource.a {
    public final String b;
    public final r78 c;
    public final int d;
    public final int e;
    public final boolean f;

    public e(String str) {
        this(str, null);
    }

    @Override // com.google.android.exoplayer2.upstream.HttpDataSource.a
    /* renamed from: b */
    public d a(HttpDataSource.c cVar) {
        d dVar = new d(this.b, this.d, this.e, this.f, cVar);
        r78 r78Var = this.c;
        if (r78Var != null) {
            dVar.b(r78Var);
        }
        return dVar;
    }

    public e(String str, r78 r78Var) {
        this(str, r78Var, 8000, 8000, false);
    }

    public e(String str, r78 r78Var, int i, int i2, boolean z) {
        this.b = ju.d(str);
        this.c = r78Var;
        this.d = i;
        this.e = i2;
        this.f = z;
    }
}
