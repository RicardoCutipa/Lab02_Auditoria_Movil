package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.mkv.MatroskaExtractor;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.dash.a;
import com.google.android.exoplayer2.source.dash.d;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.HttpDataSource;
import com.google.android.exoplayer2.upstream.a;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import o.am3;
import o.bc1;
import o.bi6;
import o.go0;
import o.h17;
import o.h54;
import o.ho0;
import o.i17;
import o.io0;
import o.jo0;
import o.l50;
import o.mb1;
import o.ni8;
import o.o31;
import o.oc7;
import o.r78;
import o.rb6;
import o.uk4;
import o.vk4;
import o.x68;
import o.xb6;
import o.ys4;
import o.zb1;
import o.zc;
/* loaded from: classes2.dex */
public class c implements com.google.android.exoplayer2.source.dash.a {
    public final h54 a;
    public final int[] b;
    public final int c;
    public final com.google.android.exoplayer2.upstream.a d;
    public final long e;
    public final int f;
    public final d.c g;
    public final b[] h;
    public com.google.android.exoplayer2.trackselection.c i;
    public mb1 j;
    public int k;
    public IOException l;
    public boolean m;
    public long n;

    /* loaded from: classes2.dex */
    public static final class a implements a.InterfaceC0216a {
        public final a.InterfaceC0227a a;
        public final int b;

        public a(a.InterfaceC0227a interfaceC0227a) {
            this(interfaceC0227a, 1);
        }

        @Override // com.google.android.exoplayer2.source.dash.a.InterfaceC0216a
        public com.google.android.exoplayer2.source.dash.a a(h54 h54Var, mb1 mb1Var, int i, int[] iArr, com.google.android.exoplayer2.trackselection.c cVar, int i2, long j, boolean z, List list, d.c cVar2, r78 r78Var) {
            com.google.android.exoplayer2.upstream.a createDataSource = this.a.createDataSource();
            if (r78Var != null) {
                createDataSource.b(r78Var);
            }
            return new c(h54Var, mb1Var, i, iArr, cVar, i2, createDataSource, j, this.b, z, list, cVar2);
        }

        public a(a.InterfaceC0227a interfaceC0227a, int i) {
            this.a = interfaceC0227a;
            this.b = i;
        }
    }

    /* renamed from: com.google.android.exoplayer2.source.dash.c$c  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0218c extends l50 {
        public final b e;

        public C0218c(b bVar, long j, long j2) {
            super(j, j2);
            this.e = bVar;
        }
    }

    public c(h54 h54Var, mb1 mb1Var, int i, int[] iArr, com.google.android.exoplayer2.trackselection.c cVar, int i2, com.google.android.exoplayer2.upstream.a aVar, long j, int i3, boolean z, List list, d.c cVar2) {
        this.a = h54Var;
        this.j = mb1Var;
        this.b = iArr;
        this.i = cVar;
        this.c = i2;
        this.d = aVar;
        this.k = i;
        this.e = j;
        this.f = i3;
        this.g = cVar2;
        long f = mb1Var.f(i);
        this.n = C.TIME_UNSET;
        ArrayList i4 = i();
        this.h = new b[cVar.length()];
        for (int i5 = 0; i5 < this.h.length; i5++) {
            this.h[i5] = new b(f, i2, (bi6) i4.get(cVar.getIndexInTrackGroup(i5)), z, list, cVar2);
        }
    }

    @Override // o.lo0
    public long a(long j, i17 i17Var) {
        b[] bVarArr;
        long j2;
        for (b bVar : this.h) {
            if (bVar.c != null) {
                long j3 = bVar.j(j);
                long k = bVar.k(j3);
                if (k < j && j3 < bVar.h() - 1) {
                    j2 = bVar.k(j3 + 1);
                } else {
                    j2 = k;
                }
                return ni8.D0(j, i17Var, k, j2);
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void b(com.google.android.exoplayer2.trackselection.c cVar) {
        this.i = cVar;
    }

    @Override // o.lo0
    public void d(go0 go0Var) {
        h17 b2;
        if (go0Var instanceof am3) {
            int c = this.i.c(((am3) go0Var).c);
            b bVar = this.h[c];
            if (bVar.c == null && (b2 = bVar.a.b()) != null) {
                this.h[c] = bVar.c(new bc1((jo0) b2, bVar.b.d));
            }
        }
        d.c cVar = this.g;
        if (cVar != null) {
            cVar.h(go0Var);
        }
    }

    @Override // o.lo0
    public void e(long j, long j2, List list, io0 io0Var) {
        uk4 uk4Var;
        boolean z;
        rb6 rb6Var;
        rb6 rb6Var2;
        int i;
        int i2;
        vk4[] vk4VarArr;
        long j3;
        if (this.l != null) {
            return;
        }
        long j4 = j2 - j;
        long m = m(j);
        long a2 = com.google.android.exoplayer2.C.a(this.j.a) + com.google.android.exoplayer2.C.a(this.j.c(this.k).b) + j2;
        d.c cVar = this.g;
        if (cVar != null && cVar.f(a2)) {
            return;
        }
        long h = h();
        if (list.isEmpty()) {
            uk4Var = null;
        } else {
            uk4Var = (uk4) list.get(list.size() - 1);
        }
        int length = this.i.length();
        vk4[] vk4VarArr2 = new vk4[length];
        int i3 = 0;
        while (i3 < length) {
            b bVar = this.h[i3];
            if (bVar.c == null) {
                vk4VarArr2[i3] = vk4.a;
                i = i3;
                i2 = length;
                vk4VarArr = vk4VarArr2;
                j3 = h;
            } else {
                long e = bVar.e(this.j, this.k, h);
                long g = bVar.g(this.j, this.k, h);
                i = i3;
                i2 = length;
                vk4VarArr = vk4VarArr2;
                j3 = h;
                long j5 = j(bVar, uk4Var, j2, e, g);
                if (j5 < e) {
                    vk4VarArr[i] = vk4.a;
                } else {
                    vk4VarArr[i] = new C0218c(bVar, j5, g);
                }
            }
            i3 = i + 1;
            length = i2;
            vk4VarArr2 = vk4VarArr;
            h = j3;
        }
        long j6 = h;
        this.i.b(j, j4, m, list, vk4VarArr2);
        b bVar2 = this.h[this.i.getSelectedIndex()];
        ho0 ho0Var = bVar2.a;
        if (ho0Var != null) {
            bi6 bi6Var = bVar2.b;
            if (ho0Var.a() == null) {
                rb6Var = bi6Var.j();
            } else {
                rb6Var = null;
            }
            if (bVar2.c == null) {
                rb6Var2 = bi6Var.i();
            } else {
                rb6Var2 = null;
            }
            if (rb6Var != null || rb6Var2 != null) {
                io0Var.a = k(bVar2, this.d, this.i.getSelectedFormat(), this.i.getSelectionReason(), this.i.getSelectionData(), rb6Var, rb6Var2);
                return;
            }
        }
        long j7 = bVar2.d;
        long j8 = C.TIME_UNSET;
        int i4 = (j7 > C.TIME_UNSET ? 1 : (j7 == C.TIME_UNSET ? 0 : -1));
        if (i4 != 0) {
            z = true;
        } else {
            z = false;
        }
        if (bVar2.h() == 0) {
            io0Var.b = z;
            return;
        }
        long e2 = bVar2.e(this.j, this.k, j6);
        long g2 = bVar2.g(this.j, this.k, j6);
        n(bVar2, g2);
        boolean z2 = z;
        long j9 = j(bVar2, uk4Var, j2, e2, g2);
        if (j9 < e2) {
            this.l = new BehindLiveWindowException();
            return;
        }
        int i5 = (j9 > g2 ? 1 : (j9 == g2 ? 0 : -1));
        if (i5 <= 0 && (!this.m || i5 < 0)) {
            if (z2 && bVar2.k(j9) >= j7) {
                io0Var.b = true;
                return;
            }
            int min = (int) Math.min(this.f, (g2 - j9) + 1);
            if (i4 != 0) {
                while (min > 1 && bVar2.k((min + j9) - 1) >= j7) {
                    min--;
                }
            }
            int i6 = min;
            if (list.isEmpty()) {
                j8 = j2;
            }
            io0Var.a = l(bVar2, this.d, this.c, this.i.getSelectedFormat(), this.i.getSelectionReason(), this.i.getSelectionData(), j9, i6, j8);
            return;
        }
        io0Var.b = z2;
    }

    @Override // com.google.android.exoplayer2.source.dash.a
    public void f(mb1 mb1Var, int i) {
        try {
            this.j = mb1Var;
            this.k = i;
            long f = mb1Var.f(i);
            ArrayList i2 = i();
            for (int i3 = 0; i3 < this.h.length; i3++) {
                b[] bVarArr = this.h;
                bVarArr[i3] = bVarArr[i3].b(f, (bi6) i2.get(this.i.getIndexInTrackGroup(i3)));
            }
        } catch (BehindLiveWindowException e) {
            this.l = e;
        }
    }

    @Override // o.lo0
    public boolean g(go0 go0Var, boolean z, Exception exc, long j) {
        b bVar;
        int h;
        if (!z) {
            return false;
        }
        d.c cVar = this.g;
        if (cVar != null && cVar.g(go0Var)) {
            return true;
        }
        if (!this.j.d && (go0Var instanceof uk4) && (exc instanceof HttpDataSource.InvalidResponseCodeException) && ((HttpDataSource.InvalidResponseCodeException) exc).responseCode == 404 && (h = (bVar = this.h[this.i.c(go0Var.c)]).h()) != -1 && h != 0) {
            if (((uk4) go0Var).e() > (bVar.f() + h) - 1) {
                this.m = true;
                return true;
            }
        }
        if (j == C.TIME_UNSET) {
            return false;
        }
        com.google.android.exoplayer2.trackselection.c cVar2 = this.i;
        if (!cVar2.blacklist(cVar2.c(go0Var.c), j)) {
            return false;
        }
        return true;
    }

    @Override // o.lo0
    public int getPreferredQueueSize(long j, List list) {
        if (this.l == null && this.i.length() >= 2) {
            return this.i.evaluateQueueSize(j, list);
        }
        return list.size();
    }

    public final long h() {
        long currentTimeMillis;
        if (this.e != 0) {
            currentTimeMillis = SystemClock.elapsedRealtime() + this.e;
        } else {
            currentTimeMillis = System.currentTimeMillis();
        }
        return currentTimeMillis * 1000;
    }

    public final ArrayList i() {
        List list = this.j.c(this.k).c;
        ArrayList arrayList = new ArrayList();
        for (int i : this.b) {
            arrayList.addAll(((zc) list.get(i)).c);
        }
        return arrayList;
    }

    public final long j(b bVar, uk4 uk4Var, long j, long j2, long j3) {
        if (uk4Var != null) {
            return uk4Var.e();
        }
        return ni8.s(bVar.j(j), j2, j3);
    }

    public go0 k(b bVar, com.google.android.exoplayer2.upstream.a aVar, Format format, int i, Object obj, rb6 rb6Var, rb6 rb6Var2) {
        String str = bVar.b.c;
        if (rb6Var == null || (rb6Var2 = rb6Var.a(rb6Var2, str)) != null) {
            rb6Var = rb6Var2;
        }
        return new am3(aVar, new DataSpec(rb6Var.b(str), rb6Var.a, rb6Var.b, bVar.b.g()), format, i, obj, bVar.a);
    }

    public go0 l(b bVar, com.google.android.exoplayer2.upstream.a aVar, int i, Format format, int i2, Object obj, long j, int i3, long j2) {
        long j3;
        bi6 bi6Var = bVar.b;
        long k = bVar.k(j);
        rb6 l = bVar.l(j);
        String str = bi6Var.c;
        if (bVar.a == null) {
            return new oc7(aVar, new DataSpec(l.b(str), l.a, l.b, bi6Var.g()), format, i2, obj, k, bVar.i(j), j, i, format);
        }
        int i4 = 1;
        int i5 = 1;
        while (i4 < i3) {
            rb6 a2 = l.a(bVar.l(i4 + j), str);
            if (a2 == null) {
                break;
            }
            i5++;
            i4++;
            l = a2;
        }
        long i6 = bVar.i((i5 + j) - 1);
        long j4 = bVar.d;
        if (j4 != C.TIME_UNSET && j4 <= i6) {
            j3 = j4;
        } else {
            j3 = -9223372036854775807L;
        }
        return new o31(aVar, new DataSpec(l.b(str), l.a, l.b, bi6Var.g()), format, i2, obj, k, i6, j2, j3, j, i5, -bi6Var.d, bVar.a);
    }

    public final long m(long j) {
        if (!this.j.d) {
            return C.TIME_UNSET;
        }
        long j2 = this.n;
        if (j2 == C.TIME_UNSET) {
            return C.TIME_UNSET;
        }
        return j2 - j;
    }

    @Override // o.lo0
    public void maybeThrowError() {
        IOException iOException = this.l;
        if (iOException == null) {
            this.a.maybeThrowError();
            return;
        }
        throw iOException;
    }

    public final void n(b bVar, long j) {
        long j2;
        if (this.j.d) {
            j2 = bVar.i(j);
        } else {
            j2 = C.TIME_UNSET;
        }
        this.n = j2;
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final ho0 a;
        public final bi6 b;
        public final zb1 c;
        public final long d;
        public final long e;

        public b(long j, int i, bi6 bi6Var, boolean z, List list, x68 x68Var) {
            this(j, bi6Var, d(i, bi6Var, z, list, x68Var), 0L, bi6Var.h());
        }

        public static ho0 d(int i, bi6 bi6Var, boolean z, List list, x68 x68Var) {
            int i2;
            Extractor fragmentedMp4Extractor;
            String str = bi6Var.b.h;
            if (m(str)) {
                return null;
            }
            if (MimeTypes.APPLICATION_RAWCC.equals(str)) {
                fragmentedMp4Extractor = new xb6(bi6Var.b);
            } else if (n(str)) {
                fragmentedMp4Extractor = new MatroskaExtractor(1);
            } else {
                if (z) {
                    i2 = 4;
                } else {
                    i2 = 0;
                }
                fragmentedMp4Extractor = new FragmentedMp4Extractor(i2, null, null, list, x68Var);
            }
            return new ho0(fragmentedMp4Extractor, i, bi6Var.b);
        }

        public static boolean m(String str) {
            if (!ys4.m(str) && !MimeTypes.APPLICATION_TTML.equals(str)) {
                return false;
            }
            return true;
        }

        public static boolean n(String str) {
            if (!str.startsWith(MimeTypes.VIDEO_WEBM) && !str.startsWith(MimeTypes.AUDIO_WEBM) && !str.startsWith(MimeTypes.APPLICATION_WEBM)) {
                return false;
            }
            return true;
        }

        public b b(long j, bi6 bi6Var) {
            long c;
            long j2;
            zb1 h = this.b.h();
            zb1 h2 = bi6Var.h();
            if (h == null) {
                return new b(j, bi6Var, this.a, this.e, h);
            }
            if (!h.e()) {
                return new b(j, bi6Var, this.a, this.e, h2);
            }
            int d = h.d(j);
            if (d == 0) {
                return new b(j, bi6Var, this.a, this.e, h2);
            }
            long f = h.f();
            long timeUs = h.getTimeUs(f);
            long j3 = d + f;
            long j4 = j3 - 1;
            long timeUs2 = h.getTimeUs(j4) + h.a(j4, j);
            long f2 = h2.f();
            long timeUs3 = h2.getTimeUs(f2);
            long j5 = this.e;
            int i = (timeUs2 > timeUs3 ? 1 : (timeUs2 == timeUs3 ? 0 : -1));
            if (i == 0) {
                j2 = j5 + (j3 - f2);
            } else if (i >= 0) {
                if (timeUs3 < timeUs) {
                    c = j5 - (h2.c(timeUs, j) - f);
                } else {
                    c = (h.c(timeUs3, j) - f2) + j5;
                }
                j2 = c;
            } else {
                throw new BehindLiveWindowException();
            }
            return new b(j, bi6Var, this.a, j2, h2);
        }

        public b c(zb1 zb1Var) {
            return new b(this.d, this.b, this.a, this.e, zb1Var);
        }

        public long e(mb1 mb1Var, int i, long j) {
            if (h() == -1 && mb1Var.f != C.TIME_UNSET) {
                return Math.max(f(), j(((j - com.google.android.exoplayer2.C.a(mb1Var.a)) - com.google.android.exoplayer2.C.a(mb1Var.c(i).b)) - com.google.android.exoplayer2.C.a(mb1Var.f)));
            }
            return f();
        }

        public long f() {
            return this.c.f() + this.e;
        }

        public long g(mb1 mb1Var, int i, long j) {
            long f;
            int h = h();
            if (h == -1) {
                f = j((j - com.google.android.exoplayer2.C.a(mb1Var.a)) - com.google.android.exoplayer2.C.a(mb1Var.c(i).b));
            } else {
                f = f() + h;
            }
            return f - 1;
        }

        public int h() {
            return this.c.d(this.d);
        }

        public long i(long j) {
            return k(j) + this.c.a(j - this.e, this.d);
        }

        public long j(long j) {
            return this.c.c(j, this.d) + this.e;
        }

        public long k(long j) {
            return this.c.getTimeUs(j - this.e);
        }

        public rb6 l(long j) {
            return this.c.b(j - this.e);
        }

        public b(long j, bi6 bi6Var, ho0 ho0Var, long j2, zb1 zb1Var) {
            this.d = j;
            this.b = bi6Var;
            this.e = j2;
            this.a = ho0Var;
            this.c = zb1Var;
        }
    }
}
