package com.google.ads.interactivemedia.v3.internal;

import android.net.Uri;
import java.util.List;
/* loaded from: classes2.dex */
public final class pa extends oy {
    private final String e;
    private final ox f;
    private final ph g;

    public pa(long j, bs bsVar, String str, pg pgVar, List<ou> list, String str2, long j2) {
        super(j, bsVar, str, pgVar, list, (byte) 0);
        ox oxVar;
        Uri.parse(str);
        long j3 = pgVar.e;
        if (j3 <= 0) {
            oxVar = null;
        } else {
            oxVar = new ox(null, pgVar.d, j3);
        }
        this.f = oxVar;
        this.e = str2;
        this.g = oxVar == null ? new ph(new ox(null, 0L, -1L)) : null;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.oy
    public final ox d() {
        return this.f;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.oy
    public final ok e() {
        return this.g;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.oy
    public final String f() {
        return this.e;
    }
}
