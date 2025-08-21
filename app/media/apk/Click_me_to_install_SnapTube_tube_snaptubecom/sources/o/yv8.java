package o;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.util.ArrayList;
import o.qp7;
import o.zv8;
/* loaded from: classes2.dex */
public final class yv8 extends qp7 {
    public a n;

    /* renamed from: o  reason: collision with root package name */
    public int f689o;
    public boolean p;
    public zv8.d q;
    public zv8.b r;

    /* loaded from: classes2.dex */
    public static final class a {
        public final zv8.d a;
        public final zv8.b b;
        public final byte[] c;
        public final zv8.c[] d;
        public final int e;

        public a(zv8.d dVar, zv8.b bVar, byte[] bArr, zv8.c[] cVarArr, int i) {
            this.a = dVar;
            this.b = bVar;
            this.c = bArr;
            this.d = cVarArr;
            this.e = i;
        }
    }

    public static void l(em5 em5Var, long j) {
        em5Var.L(em5Var.d() + 4);
        em5Var.a[em5Var.d() - 4] = (byte) (j & 255);
        em5Var.a[em5Var.d() - 3] = (byte) ((j >>> 8) & 255);
        em5Var.a[em5Var.d() - 2] = (byte) ((j >>> 16) & 255);
        em5Var.a[em5Var.d() - 1] = (byte) ((j >>> 24) & 255);
    }

    public static int m(byte b, a aVar) {
        if (!aVar.d[n(b, aVar.e, 1)].a) {
            return aVar.a.g;
        }
        return aVar.a.h;
    }

    public static int n(byte b, int i, int i2) {
        return (b >> i2) & (255 >>> (8 - i));
    }

    public static boolean p(em5 em5Var) {
        try {
            return zv8.l(1, em5Var, true);
        } catch (ParserException unused) {
            return false;
        }
    }

    @Override // o.qp7
    public void d(long j) {
        boolean z;
        super.d(j);
        int i = 0;
        if (j != 0) {
            z = true;
        } else {
            z = false;
        }
        this.p = z;
        zv8.d dVar = this.q;
        if (dVar != null) {
            i = dVar.g;
        }
        this.f689o = i;
    }

    @Override // o.qp7
    public long e(em5 em5Var) {
        int i = 0;
        byte b = em5Var.a[0];
        if ((b & 1) == 1) {
            return -1L;
        }
        int m = m(b, this.n);
        if (this.p) {
            i = (this.f689o + m) / 4;
        }
        long j = i;
        l(em5Var, j);
        this.p = true;
        this.f689o = m;
        return j;
    }

    @Override // o.qp7
    public boolean h(em5 em5Var, long j, qp7.b bVar) {
        if (this.n != null) {
            return false;
        }
        a o2 = o(em5Var);
        this.n = o2;
        if (o2 == null) {
            return true;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(this.n.a.j);
        arrayList.add(this.n.c);
        zv8.d dVar = this.n.a;
        bVar.a = Format.B(null, MimeTypes.AUDIO_VORBIS, null, dVar.e, -1, dVar.b, (int) dVar.c, arrayList, null, 0, null);
        return true;
    }

    @Override // o.qp7
    public void j(boolean z) {
        super.j(z);
        if (z) {
            this.n = null;
            this.q = null;
            this.r = null;
        }
        this.f689o = 0;
        this.p = false;
    }

    public a o(em5 em5Var) {
        if (this.q == null) {
            this.q = zv8.j(em5Var);
            return null;
        } else if (this.r == null) {
            this.r = zv8.h(em5Var);
            return null;
        } else {
            byte[] bArr = new byte[em5Var.d()];
            System.arraycopy(em5Var.a, 0, bArr, 0, em5Var.d());
            zv8.c[] k = zv8.k(em5Var, this.q.b);
            return new a(this.q, this.r, bArr, k, zv8.a(k.length - 1));
        }
    }
}
