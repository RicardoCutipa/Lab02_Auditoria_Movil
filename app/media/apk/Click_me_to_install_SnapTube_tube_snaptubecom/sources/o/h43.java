package o;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.EOFException;
import java.math.BigInteger;
import java.util.List;
import java.util.concurrent.atomic.AtomicInteger;
import o.f43;
/* loaded from: classes2.dex */
public final class h43 extends uk4 {
    public static final y06 H = new y06();
    public static final AtomicInteger I = new AtomicInteger();
    public Extractor A;
    public boolean B;
    public p43 C;
    public int D;
    public boolean E;
    public volatile boolean F;
    public boolean G;
    public final int j;
    public final int k;
    public final Uri l;
    public final com.google.android.exoplayer2.upstream.a m;
    public final DataSpec n;

    /* renamed from: o  reason: collision with root package name */
    public final Extractor f570o;
    public final boolean p;
    public final boolean q;
    public final o38 r;
    public final boolean s;
    public final f43 t;
    public final List u;
    public final DrmInitData v;
    public final ei3 w;
    public final em5 x;
    public final boolean y;
    public final boolean z;

    public h43(f43 f43Var, com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, Format format, boolean z, com.google.android.exoplayer2.upstream.a aVar2, DataSpec dataSpec2, boolean z2, Uri uri, List list, int i, Object obj, long j, long j2, long j3, int i2, boolean z3, boolean z4, o38 o38Var, DrmInitData drmInitData, Extractor extractor, ei3 ei3Var, em5 em5Var, boolean z5) {
        super(aVar, dataSpec, format, i, obj, j, j2, j3);
        this.y = z;
        this.k = i2;
        this.n = dataSpec2;
        this.m = aVar2;
        this.E = dataSpec2 != null;
        this.z = z2;
        this.l = uri;
        this.p = z4;
        this.r = o38Var;
        this.q = z3;
        this.t = f43Var;
        this.u = list;
        this.v = drmInitData;
        this.f570o = extractor;
        this.w = ei3Var;
        this.x = em5Var;
        this.s = z5;
        this.j = I.getAndIncrement();
    }

    public static com.google.android.exoplayer2.upstream.a g(com.google.android.exoplayer2.upstream.a aVar, byte[] bArr, byte[] bArr2) {
        if (bArr != null) {
            ju.e(bArr2);
            return new Cif(aVar, bArr, bArr2);
        }
        return aVar;
    }

    public static h43 h(f43 f43Var, com.google.android.exoplayer2.upstream.a aVar, Format format, long j, HlsMediaPlaylist hlsMediaPlaylist, int i, Uri uri, List list, int i2, Object obj, boolean z, p38 p38Var, h43 h43Var, byte[] bArr, byte[] bArr2) {
        boolean z2;
        byte[] bArr3;
        DataSpec dataSpec;
        boolean z3;
        com.google.android.exoplayer2.upstream.a aVar2;
        ei3 ei3Var;
        em5 em5Var;
        Extractor extractor;
        boolean z4;
        boolean z5;
        Extractor extractor2;
        boolean z6;
        byte[] bArr4;
        HlsMediaPlaylist.a aVar3 = (HlsMediaPlaylist.a) hlsMediaPlaylist.f208o.get(i);
        DataSpec dataSpec2 = new DataSpec(nf8.d(hlsMediaPlaylist.a, aVar3.a), aVar3.j, aVar3.k, null);
        if (bArr != null) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            bArr3 = j((String) ju.e(aVar3.i));
        } else {
            bArr3 = null;
        }
        com.google.android.exoplayer2.upstream.a g = g(aVar, bArr, bArr3);
        HlsMediaPlaylist.a aVar4 = aVar3.b;
        if (aVar4 != null) {
            if (bArr2 != null) {
                z6 = true;
            } else {
                z6 = false;
            }
            if (z6) {
                bArr4 = j((String) ju.e(aVar4.i));
            } else {
                bArr4 = null;
            }
            DataSpec dataSpec3 = new DataSpec(nf8.d(hlsMediaPlaylist.a, aVar4.a), aVar4.j, aVar4.k, null);
            z3 = z6;
            aVar2 = g(aVar, bArr2, bArr4);
            dataSpec = dataSpec3;
        } else {
            dataSpec = null;
            z3 = false;
            aVar2 = null;
        }
        long j2 = j + aVar3.f;
        long j3 = j2 + aVar3.c;
        int i3 = hlsMediaPlaylist.h + aVar3.e;
        if (h43Var != null) {
            ei3 ei3Var2 = h43Var.w;
            em5 em5Var2 = h43Var.x;
            if (uri.equals(h43Var.l) && h43Var.G) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (h43Var.B && h43Var.k == i3 && !z5) {
                extractor2 = h43Var.A;
            } else {
                extractor2 = null;
            }
            ei3Var = ei3Var2;
            em5Var = em5Var2;
            extractor = extractor2;
            z4 = z5;
        } else {
            ei3Var = new ei3();
            em5Var = new em5(10);
            extractor = null;
            z4 = false;
        }
        return new h43(f43Var, g, dataSpec2, format, z2, aVar2, dataSpec, z3, uri, list, i2, obj, j2, j3, hlsMediaPlaylist.i + i, i3, aVar3.l, z, p38Var.a(i3), aVar3.g, extractor, ei3Var, em5Var, z4);
    }

    public static byte[] j(String str) {
        int i;
        if (ni8.Q0(str).startsWith("0x")) {
            str = str.substring(2);
        }
        byte[] byteArray = new BigInteger(str, 16).toByteArray();
        byte[] bArr = new byte[16];
        if (byteArray.length > 16) {
            i = byteArray.length - 16;
        } else {
            i = 0;
        }
        System.arraycopy(byteArray, i, bArr, (16 - byteArray.length) + i, byteArray.length - i);
        return bArr;
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void cancelLoad() {
        this.F = true;
    }

    @Override // o.uk4
    public boolean f() {
        return this.G;
    }

    public final void i(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec, boolean z) {
        DataSpec e;
        boolean z2;
        boolean z3;
        int i = 0;
        if (z) {
            if (this.D != 0) {
                z3 = true;
            } else {
                z3 = false;
            }
            z2 = z3;
            e = dataSpec;
        } else {
            e = dataSpec.e(this.D);
            z2 = false;
        }
        try {
            vf1 o2 = o(aVar, e);
            if (z2) {
                o2.skipFully(this.D);
            }
            while (i == 0 && !this.F) {
                i = this.A.d(o2, H);
            }
            this.D = (int) (o2.getPosition() - dataSpec.e);
        } finally {
            ni8.n(aVar);
        }
    }

    public void k(p43 p43Var) {
        this.C = p43Var;
        p43Var.z(this.j, this.s);
    }

    public final void l() {
        if (!this.p) {
            this.r.j();
        } else if (this.r.c() == Long.MAX_VALUE) {
            this.r.h(this.f);
        }
        i(this.h, this.a, this.y);
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.e
    public void load() {
        Extractor extractor;
        ju.e(this.C);
        if (this.A == null && (extractor = this.f570o) != null) {
            this.A = extractor;
            this.B = true;
            this.E = false;
        }
        m();
        if (!this.F) {
            if (!this.q) {
                l();
            }
            this.G = true;
        }
    }

    public final void m() {
        if (!this.E) {
            return;
        }
        ju.e(this.m);
        ju.e(this.n);
        i(this.m, this.n, this.z);
        this.D = 0;
        this.E = false;
    }

    public final long n(mb2 mb2Var) {
        mb2Var.resetPeekPosition();
        try {
            mb2Var.peekFully(this.x.a, 0, 10);
            this.x.I(10);
        } catch (EOFException unused) {
        }
        if (this.x.C() != 4801587) {
            return C.TIME_UNSET;
        }
        this.x.N(3);
        int y = this.x.y();
        int i = y + 10;
        if (i > this.x.b()) {
            em5 em5Var = this.x;
            byte[] bArr = em5Var.a;
            em5Var.I(i);
            System.arraycopy(bArr, 0, this.x.a, 0, 10);
        }
        mb2Var.peekFully(this.x.a, 10, y);
        Metadata d = this.w.d(this.x.a, y);
        if (d == null) {
            return C.TIME_UNSET;
        }
        int d2 = d.d();
        for (int i2 = 0; i2 < d2; i2++) {
            Metadata.Entry c = d.c(i2);
            if (c instanceof PrivFrame) {
                PrivFrame privFrame = (PrivFrame) c;
                if ("com.apple.streaming.transportStreamTimestamp".equals(privFrame.b)) {
                    System.arraycopy(privFrame.c, 0, this.x.a, 0, 8);
                    this.x.I(8);
                    return this.x.s() & 8589934591L;
                }
            }
        }
        return C.TIME_UNSET;
    }

    public final vf1 o(com.google.android.exoplayer2.upstream.a aVar, DataSpec dataSpec) {
        vf1 vf1Var;
        long j;
        vf1 vf1Var2 = new vf1(aVar, dataSpec.e, aVar.a(dataSpec));
        if (this.A == null) {
            long n = n(vf1Var2);
            vf1Var2.resetPeekPosition();
            vf1Var = vf1Var2;
            f43.a a = this.t.a(this.f570o, dataSpec.a, this.c, this.u, this.r, aVar.getResponseHeaders(), vf1Var2);
            this.A = a.a;
            this.B = a.c;
            if (a.b) {
                p43 p43Var = this.C;
                if (n != C.TIME_UNSET) {
                    j = this.r.b(n);
                } else {
                    j = this.f;
                }
                p43Var.X(j);
            } else {
                this.C.X(0L);
            }
            this.C.K();
            this.A.b(this.C);
        } else {
            vf1Var = vf1Var2;
        }
        this.C.U(this.v);
        return vf1Var;
    }
}
