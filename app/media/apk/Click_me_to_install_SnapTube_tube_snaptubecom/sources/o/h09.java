package o;

import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.h17;
/* loaded from: classes2.dex */
public final class h09 implements Extractor {
    public static final Pattern g = Pattern.compile("LOCAL:([^,]+)");
    public static final Pattern h = Pattern.compile("MPEGTS:(-?\\d+)");
    public final String a;
    public final o38 b;
    public tb2 d;
    public int f;
    public final em5 c = new em5();
    public byte[] e = new byte[1024];

    public h09(String str, o38 o38Var) {
        this.a = str;
        this.b = o38Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public boolean a(mb2 mb2Var) {
        mb2Var.peekFully(this.e, 0, 6, false);
        this.c.K(this.e, 6);
        if (i09.b(this.c)) {
            return true;
        }
        mb2Var.peekFully(this.e, 6, 3, false);
        this.c.K(this.e, 9);
        return i09.b(this.c);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.d = tb2Var;
        tb2Var.h(new h17.b(C.TIME_UNSET));
    }

    public final x68 c(long j) {
        x68 track = this.d.track(0, 3);
        track.c(Format.L(null, MimeTypes.TEXT_VTT, null, -1, 0, this.a, null, j));
        this.d.endTracks();
        return track;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        int length;
        ju.e(this.d);
        int length2 = (int) mb2Var.getLength();
        int i = this.f;
        byte[] bArr = this.e;
        if (i == bArr.length) {
            if (length2 != -1) {
                length = length2;
            } else {
                length = bArr.length;
            }
            this.e = Arrays.copyOf(bArr, (length * 3) / 2);
        }
        byte[] bArr2 = this.e;
        int i2 = this.f;
        int read = mb2Var.read(bArr2, i2, bArr2.length - i2);
        if (read != -1) {
            int i3 = this.f + read;
            this.f = i3;
            if (length2 == -1 || i3 != length2) {
                return 0;
            }
        }
        e();
        return -1;
    }

    public final void e() {
        em5 em5Var = new em5(this.e);
        i09.e(em5Var);
        long j = 0;
        long j2 = 0;
        for (String m = em5Var.m(); !TextUtils.isEmpty(m); m = em5Var.m()) {
            if (m.startsWith("X-TIMESTAMP-MAP")) {
                Matcher matcher = g.matcher(m);
                if (matcher.find()) {
                    Matcher matcher2 = h.matcher(m);
                    if (matcher2.find()) {
                        j2 = i09.d(matcher.group(1));
                        j = o38.f(Long.parseLong(matcher2.group(1)));
                    } else {
                        throw new ParserException("X-TIMESTAMP-MAP doesn't contain media timestamp: " + m);
                    }
                } else {
                    throw new ParserException("X-TIMESTAMP-MAP doesn't contain local timestamp: " + m);
                }
            }
        }
        Matcher a = i09.a(em5Var);
        if (a == null) {
            c(0L);
            return;
        }
        long d = i09.d(a.group(1));
        long b = this.b.b(o38.i((j + d) - j2));
        x68 c = c(b - d);
        this.c.K(this.e, this.f);
        c.d(this.c, this.f);
        c.a(b, 1, this.f, 0, null);
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        throw new IllegalStateException();
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }
}
