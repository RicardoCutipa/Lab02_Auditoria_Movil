package com.google.ads.interactivemedia.v3.internal;

import android.text.TextUtils;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes2.dex */
public final class qh implements fq {
    private static final Pattern a = Pattern.compile("LOCAL:([^,]+)");
    private static final Pattern b = Pattern.compile("MPEGTS:(\\d+)");
    private final String c;
    private final ve d;
    private fs f;
    private int h;
    private final ut e = new ut();
    private byte[] g = new byte[1024];

    public qh(String str, ve veVar) {
        this.c = str;
        this.d = veVar;
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final boolean a(fr frVar) throws IOException, InterruptedException {
        frVar.b(this.g, 0, 6, false);
        this.e.a(this.g, 6);
        if (rd.b(this.e)) {
            return true;
        }
        frVar.b(this.g, 6, 3, false);
        this.e.a(this.g, 9);
        return rd.b(this.e);
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void c() {
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(fs fsVar) {
        this.f = fsVar;
        fsVar.a(new ga(C.TIME_UNSET));
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final void a(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // com.google.ads.interactivemedia.v3.internal.fq
    public final int a(fr frVar, fx fxVar) throws IOException, InterruptedException {
        int d = (int) frVar.d();
        int i = this.h;
        byte[] bArr = this.g;
        if (i == bArr.length) {
            this.g = Arrays.copyOf(bArr, ((d != -1 ? d : bArr.length) * 3) / 2);
        }
        byte[] bArr2 = this.g;
        int i2 = this.h;
        int a2 = frVar.a(bArr2, i2, bArr2.length - i2);
        if (a2 != -1) {
            int i3 = this.h + a2;
            this.h = i3;
            if (d == -1 || i3 != d) {
                return 0;
            }
        }
        ut utVar = new ut(this.g);
        rd.a(utVar);
        long j = 0;
        long j2 = 0;
        while (true) {
            String s = utVar.s();
            if (!TextUtils.isEmpty(s)) {
                if (s.startsWith("X-TIMESTAMP-MAP")) {
                    Matcher matcher = a.matcher(s);
                    if (!matcher.find()) {
                        throw new ca(s.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(s) : new String("X-TIMESTAMP-MAP doesn't contain local timestamp: "));
                    }
                    Matcher matcher2 = b.matcher(s);
                    if (!matcher2.find()) {
                        throw new ca(s.length() != 0 ? "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(s) : new String("X-TIMESTAMP-MAP doesn't contain media timestamp: "));
                    }
                    j2 = rd.a(matcher.group(1));
                    j = ve.d(Long.parseLong(matcher2.group(1)));
                }
            } else {
                Matcher c = rd.c(utVar);
                if (c == null) {
                    a(0L);
                } else {
                    long a3 = rd.a(c.group(1));
                    long b2 = this.d.b(ve.e((j + a3) - j2));
                    gc a4 = a(b2 - a3);
                    this.e.a(this.g, this.h);
                    a4.a(this.e, this.h);
                    a4.a(b2, 1, this.h, 0, null);
                }
                return -1;
            }
        }
    }

    private final gc a(long j) {
        gc a2 = this.f.a(0, 3);
        a2.a(bs.a((String) null, MimeTypes.TEXT_VTT, (String) null, -1, 0, this.c, (fa) null, j));
        this.f.a();
        return a2;
    }
}
