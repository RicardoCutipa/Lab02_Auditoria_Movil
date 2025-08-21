package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
/* loaded from: classes2.dex */
public final class mm extends ln implements mi {
    private final Uri a;
    private final so b;
    private final ft c;
    private final ti d;
    private final String e;
    private final int f;
    private final Object g;
    private long h = C.TIME_UNSET;
    private boolean i;
    private tz j;

    public mm(Uri uri, so soVar, ft ftVar, ti tiVar, String str, int i, Object obj) {
        this.a = uri;
        this.b = soVar;
        this.c = ftVar;
        this.d = tiVar;
        this.e = str;
        this.f = i;
        this.g = obj;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a() throws IOException {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void b() {
    }

    private final void b(long j, boolean z) {
        this.h = j;
        this.i = z;
        a(new mw(this.h, this.i, false, this.g), (Object) null);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a(tz tzVar) {
        this.j = tzVar;
        b(this.h, this.i);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final ll a(lo loVar, sf sfVar) {
        sn a = this.b.a();
        tz tzVar = this.j;
        if (tzVar != null) {
            a.a(tzVar);
        }
        return new me(this.a, a, this.c.a(), this.d, a(loVar), this, sfVar, this.e, this.f);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.ln
    public final void a(ll llVar) {
        ((me) llVar).f();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.mi
    public final void a(long j, boolean z) {
        if (j == C.TIME_UNSET) {
            j = this.h;
        }
        if (this.h == j && this.i == z) {
            return;
        }
        b(j, z);
    }
}
