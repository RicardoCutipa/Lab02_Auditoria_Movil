package o;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.h;
import com.google.android.exoplayer2.source.m;
import com.google.android.exoplayer2.source.n;
import com.google.android.exoplayer2.upstream.Loader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import o.d43;
import o.p43;
import o.x68;
/* loaded from: classes2.dex */
public final class p43 implements Loader.b, Loader.f, com.google.android.exoplayer2.source.n, tb2, m.b {
    public static final Set V = Collections.unmodifiableSet(new HashSet(Arrays.asList(1, 2, 4)));
    public boolean A;
    public int B;
    public Format C;
    public Format D;
    public boolean E;
    public TrackGroupArray F;
    public Set G;
    public int[] H;
    public int I;
    public boolean J;
    public boolean[] K;
    public boolean[] L;
    public long M;
    public long N;
    public boolean O;
    public boolean P;
    public boolean Q;
    public boolean R;
    public long S;
    public DrmInitData T;
    public int U;
    public final int a;
    public final a b;
    public final d43 c;
    public final dg d;
    public final Format e;
    public final com.google.android.exoplayer2.drm.a f;
    public final t44 g;
    public final h.a i;
    public final int j;
    public final ArrayList l;
    public final List m;
    public final Runnable n;

    /* renamed from: o  reason: collision with root package name */
    public final Runnable f627o;
    public final Handler p;
    public final ArrayList q;
    public final Map r;
    public c[] s;
    public Set u;
    public SparseIntArray v;
    public x68 w;
    public int x;
    public int y;
    public boolean z;
    public final Loader h = new Loader("Loader:HlsSampleStreamWrapper");
    public final d43.b k = new d43.b();
    public int[] t = new int[0];

    /* loaded from: classes2.dex */
    public interface a extends n.a {
        void h(Uri uri);

        void onPrepared();
    }

    /* loaded from: classes2.dex */
    public static class b implements x68 {
        public static final Format g = Format.E(null, MimeTypes.APPLICATION_ID3, Long.MAX_VALUE);
        public static final Format h = Format.E(null, MimeTypes.APPLICATION_EMSG, Long.MAX_VALUE);
        public final h52 a = new h52();
        public final x68 b;
        public final Format c;
        public Format d;
        public byte[] e;
        public int f;

        public b(x68 x68Var, int i) {
            this.b = x68Var;
            if (i != 1) {
                if (i == 3) {
                    this.c = h;
                } else {
                    throw new IllegalArgumentException("Unknown metadataType: " + i);
                }
            } else {
                this.c = g;
            }
            this.e = new byte[0];
            this.f = 0;
        }

        @Override // o.x68
        public void a(long j, int i, int i2, int i3, x68.a aVar) {
            ju.e(this.d);
            em5 g2 = g(i2, i3);
            if (!ni8.e(this.d.i, this.c.i)) {
                if (MimeTypes.APPLICATION_EMSG.equals(this.d.i)) {
                    EventMessage b = this.a.b(g2);
                    if (!e(b)) {
                        ga4.i("EmsgUnwrappingTrackOutput", String.format("Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s", this.c.i, b.l()));
                        return;
                    }
                    g2 = new em5((byte[]) ju.e(b.x0()));
                } else {
                    ga4.i("EmsgUnwrappingTrackOutput", "Ignoring sample for unsupported format: " + this.d.i);
                    return;
                }
            }
            int a = g2.a();
            this.b.d(g2, a);
            this.b.a(j, i, a, i3, aVar);
        }

        @Override // o.x68
        public int b(mb2 mb2Var, int i, boolean z) {
            f(this.f + i);
            int read = mb2Var.read(this.e, this.f, i);
            if (read == -1) {
                if (z) {
                    return -1;
                }
                throw new EOFException();
            }
            this.f += read;
            return read;
        }

        @Override // o.x68
        public void c(Format format) {
            this.d = format;
            this.b.c(this.c);
        }

        @Override // o.x68
        public void d(em5 em5Var, int i) {
            f(this.f + i);
            em5Var.h(this.e, this.f, i);
            this.f += i;
        }

        public final boolean e(EventMessage eventMessage) {
            Format l = eventMessage.l();
            if (l != null && ni8.e(this.c.i, l.i)) {
                return true;
            }
            return false;
        }

        public final void f(int i) {
            byte[] bArr = this.e;
            if (bArr.length < i) {
                this.e = Arrays.copyOf(bArr, i + (i / 2));
            }
        }

        public final em5 g(int i, int i2) {
            int i3 = this.f - i2;
            em5 em5Var = new em5(Arrays.copyOfRange(this.e, i3 - i, i3));
            byte[] bArr = this.e;
            System.arraycopy(bArr, i3, bArr, 0, i2);
            this.f = i2;
            return em5Var;
        }
    }

    /* loaded from: classes2.dex */
    public static final class c extends com.google.android.exoplayer2.source.m {
        public final Map F;
        public DrmInitData G;

        public c(dg dgVar, Looper looper, com.google.android.exoplayer2.drm.a aVar, Map map) {
            super(dgVar, looper, aVar);
            this.F = map;
        }

        public final Metadata Y(Metadata metadata) {
            if (metadata == null) {
                return null;
            }
            int d = metadata.d();
            int i = 0;
            while (true) {
                if (i < d) {
                    Metadata.Entry c = metadata.c(i);
                    if ((c instanceof PrivFrame) && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame) c).b)) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i == -1) {
                return metadata;
            }
            if (d == 1) {
                return null;
            }
            Metadata.Entry[] entryArr = new Metadata.Entry[d - 1];
            for (int i2 = 0; i2 < d; i2++) {
                if (i2 != i) {
                    entryArr[i2 < i ? i2 : i2 - 1] = metadata.c(i2);
                }
            }
            return new Metadata(entryArr);
        }

        public void Z(DrmInitData drmInitData) {
            this.G = drmInitData;
            C();
        }

        @Override // com.google.android.exoplayer2.source.m
        public Format s(Format format) {
            DrmInitData drmInitData;
            DrmInitData drmInitData2 = this.G;
            if (drmInitData2 == null) {
                drmInitData2 = format.l;
            }
            if (drmInitData2 != null && (drmInitData = (DrmInitData) this.F.get(drmInitData2.c)) != null) {
                drmInitData2 = drmInitData;
            }
            return super.s(format.a(drmInitData2, Y(format.g)));
        }
    }

    public p43(int i, a aVar, d43 d43Var, Map map, dg dgVar, long j, Format format, com.google.android.exoplayer2.drm.a aVar2, t44 t44Var, h.a aVar3, int i2) {
        this.a = i;
        this.b = aVar;
        this.c = d43Var;
        this.r = map;
        this.d = dgVar;
        this.e = format;
        this.f = aVar2;
        this.g = t44Var;
        this.i = aVar3;
        this.j = i2;
        Set set = V;
        this.u = new HashSet(set.size());
        this.v = new SparseIntArray(set.size());
        this.s = new c[0];
        this.L = new boolean[0];
        this.K = new boolean[0];
        ArrayList arrayList = new ArrayList();
        this.l = arrayList;
        this.m = Collections.unmodifiableList(arrayList);
        this.q = new ArrayList();
        this.n = new Runnable() { // from class: o.m43
            @Override // java.lang.Runnable
            public final void run() {
                p43.this.E();
            }
        };
        this.f627o = new Runnable() { // from class: o.n43
            @Override // java.lang.Runnable
            public final void run() {
                p43.this.M();
            }
        };
        this.p = new Handler();
        this.M = j;
        this.N = j;
    }

    public static boolean A(go0 go0Var) {
        return go0Var instanceof h43;
    }

    private boolean B() {
        if (this.N != C.TIME_UNSET) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void E() {
        if (!this.E && this.H == null && this.z) {
            for (c cVar : this.s) {
                if (cVar.z() == null) {
                    return;
                }
            }
            if (this.F != null) {
                D();
                return;
            }
            n();
            V();
            this.b.onPrepared();
        }
    }

    public static xx1 p(int i, int i2) {
        ga4.i("HlsSampleStreamWrapper", "Unmapped track with id " + i + " of type " + i2);
        return new xx1();
    }

    public static Format s(Format format, Format format2, boolean z) {
        int i;
        if (format == null) {
            return format2;
        }
        if (z) {
            i = format.e;
        } else {
            i = -1;
        }
        int i2 = format.v;
        if (i2 == -1) {
            i2 = format2.v;
        }
        int i3 = i2;
        String F = ni8.F(format.f, ys4.h(format2.i));
        String e = ys4.e(F);
        if (e == null) {
            e = format2.i;
        }
        return format2.c(format.a, format.b, e, F, format.g, i, format.n, format.f178o, i3, format.c, format.A);
    }

    public static boolean u(Format format, Format format2) {
        String str = format.i;
        String str2 = format2.i;
        int h = ys4.h(str);
        if (h != 3) {
            if (h != ys4.h(str2)) {
                return false;
            }
            return true;
        } else if (!ni8.e(str, str2)) {
            return false;
        } else {
            if ((MimeTypes.APPLICATION_CEA608.equals(str) || MimeTypes.APPLICATION_CEA708.equals(str)) && format.B != format2.B) {
                return false;
            }
            return true;
        }
    }

    public static int y(int i) {
        if (i == 1) {
            return 2;
        }
        if (i == 2) {
            return 3;
        }
        if (i == 3) {
            return 1;
        }
        return 0;
    }

    public boolean C(int i) {
        if (!B() && this.s[i].E(this.Q)) {
            return true;
        }
        return false;
    }

    public final void D() {
        int i = this.F.a;
        int[] iArr = new int[i];
        this.H = iArr;
        Arrays.fill(iArr, -1);
        for (int i2 = 0; i2 < i; i2++) {
            int i3 = 0;
            while (true) {
                c[] cVarArr = this.s;
                if (i3 >= cVarArr.length) {
                    break;
                } else if (u(cVarArr[i3].z(), this.F.a(i2).a(0))) {
                    this.H[i2] = i3;
                    break;
                } else {
                    i3++;
                }
            }
        }
        Iterator it2 = this.q.iterator();
        while (it2.hasNext()) {
            ((l43) it2.next()).a();
        }
    }

    public void F() {
        this.h.maybeThrowError();
        this.c.i();
    }

    public void G(int i) {
        F();
        this.s[i].G();
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: H */
    public void b(go0 go0Var, long j, long j2, boolean z) {
        this.i.x(go0Var.a, go0Var.d(), go0Var.c(), go0Var.b, this.a, go0Var.c, go0Var.d, go0Var.e, go0Var.f, go0Var.g, j, j2, go0Var.a());
        if (!z) {
            Q();
            if (this.B > 0) {
                this.b.e(this);
            }
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: I */
    public void e(go0 go0Var, long j, long j2) {
        this.c.j(go0Var);
        this.i.A(go0Var.a, go0Var.d(), go0Var.c(), go0Var.b, this.a, go0Var.c, go0Var.d, go0Var.e, go0Var.f, go0Var.g, j, j2, go0Var.a());
        if (!this.A) {
            continueLoading(this.M);
        } else {
            this.b.e(this);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.b
    /* renamed from: J */
    public Loader.c i(go0 go0Var, long j, long j2, IOException iOException, int i) {
        boolean z;
        Loader.c cVar;
        long a2 = go0Var.a();
        boolean A = A(go0Var);
        long a3 = this.g.a(go0Var.b, j2, iOException, i);
        boolean z2 = false;
        if (a3 != C.TIME_UNSET) {
            z = this.c.g(go0Var, a3);
        } else {
            z = false;
        }
        if (z) {
            if (A && a2 == 0) {
                ArrayList arrayList = this.l;
                if (((h43) arrayList.remove(arrayList.size() - 1)) == go0Var) {
                    z2 = true;
                }
                ju.g(z2);
                if (this.l.isEmpty()) {
                    this.N = this.M;
                }
            }
            cVar = Loader.f;
        } else {
            long c2 = this.g.c(go0Var.b, j2, iOException, i);
            if (c2 != C.TIME_UNSET) {
                cVar = Loader.g(false, c2);
            } else {
                cVar = Loader.g;
            }
        }
        Loader.c cVar2 = cVar;
        this.i.D(go0Var.a, go0Var.d(), go0Var.c(), go0Var.b, this.a, go0Var.c, go0Var.d, go0Var.e, go0Var.f, go0Var.g, j, j2, a2, iOException, !cVar2.c());
        if (z) {
            if (!this.A) {
                continueLoading(this.M);
            } else {
                this.b.e(this);
            }
        }
        return cVar2;
    }

    public void K() {
        this.u.clear();
    }

    public boolean L(Uri uri, long j) {
        return this.c.k(uri, j);
    }

    public final void M() {
        this.z = true;
        E();
    }

    public void N(TrackGroup[] trackGroupArr, int i, int... iArr) {
        this.F = r(trackGroupArr);
        this.G = new HashSet();
        for (int i2 : iArr) {
            this.G.add(this.F.a(i2));
        }
        this.I = i;
        Handler handler = this.p;
        final a aVar = this.b;
        Objects.requireNonNull(aVar);
        handler.post(new Runnable() { // from class: o.o43
            @Override // java.lang.Runnable
            public final void run() {
                p43.a.this.onPrepared();
            }
        });
        V();
    }

    public int O(int i, yp2 yp2Var, DecoderInputBuffer decoderInputBuffer, boolean z) {
        Format format;
        if (B()) {
            return -3;
        }
        int i2 = 0;
        if (!this.l.isEmpty()) {
            int i3 = 0;
            while (i3 < this.l.size() - 1 && t((h43) this.l.get(i3))) {
                i3++;
            }
            ni8.C0(this.l, 0, i3);
            h43 h43Var = (h43) this.l.get(0);
            Format format2 = h43Var.c;
            if (!format2.equals(this.D)) {
                this.i.l(this.a, format2, h43Var.d, h43Var.e, h43Var.f);
            }
            this.D = format2;
        }
        int K = this.s[i].K(yp2Var, decoderInputBuffer, z, this.Q, this.M);
        if (K == -5) {
            Format format3 = (Format) ju.e(yp2Var.c);
            if (i == this.y) {
                int I = this.s[i].I();
                while (i2 < this.l.size() && ((h43) this.l.get(i2)).j != I) {
                    i2++;
                }
                if (i2 < this.l.size()) {
                    format = ((h43) this.l.get(i2)).c;
                } else {
                    format = (Format) ju.e(this.C);
                }
                format3 = format3.j(format);
            }
            yp2Var.c = format3;
        }
        return K;
    }

    public void P() {
        if (this.A) {
            for (c cVar : this.s) {
                cVar.J();
            }
        }
        this.h.l(this);
        this.p.removeCallbacksAndMessages(null);
        this.E = true;
        this.q.clear();
    }

    public final void Q() {
        for (c cVar : this.s) {
            cVar.P(this.O);
        }
        this.O = false;
    }

    public final boolean R(long j) {
        int length = this.s.length;
        for (int i = 0; i < length; i++) {
            if (!this.s[i].S(j, false) && (this.L[i] || !this.J)) {
                return false;
            }
        }
        return true;
    }

    public boolean S(long j, boolean z) {
        this.M = j;
        if (B()) {
            this.N = j;
            return true;
        } else if (this.z && !z && R(j)) {
            return false;
        } else {
            this.N = j;
            this.Q = false;
            this.l.clear();
            if (this.h.i()) {
                this.h.e();
            } else {
                this.h.f();
                Q();
            }
            return true;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:67:0x0119, code lost:
        if (r11.getSelectedIndexInTrackGroup() != r19.c.e().b(r1.c)) goto L75;
     */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0125  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean T(com.google.android.exoplayer2.trackselection.c[] r20, boolean[] r21, o.ar6[] r22, boolean[] r23, long r24, boolean r26) {
        /*
            Method dump skipped, instructions count: 314
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.p43.T(com.google.android.exoplayer2.trackselection.c[], boolean[], o.ar6[], boolean[], long, boolean):boolean");
    }

    public void U(DrmInitData drmInitData) {
        if (!ni8.e(this.T, drmInitData)) {
            this.T = drmInitData;
            int i = 0;
            while (true) {
                c[] cVarArr = this.s;
                if (i < cVarArr.length) {
                    if (this.L[i]) {
                        cVarArr[i].Z(drmInitData);
                    }
                    i++;
                } else {
                    return;
                }
            }
        }
    }

    public final void V() {
        this.A = true;
    }

    public void W(boolean z) {
        this.c.n(z);
    }

    public void X(long j) {
        if (this.S != j) {
            this.S = j;
            for (c cVar : this.s) {
                cVar.T(j);
            }
        }
    }

    public int Y(int i, long j) {
        if (B()) {
            return 0;
        }
        c cVar = this.s[i];
        if (this.Q && j > cVar.v()) {
            return cVar.f();
        }
        return cVar.e(j);
    }

    public void Z(int i) {
        l();
        ju.e(this.H);
        int i2 = this.H[i];
        ju.g(this.K[i2]);
        this.K[i2] = false;
    }

    public final void a0(ar6[] ar6VarArr) {
        this.q.clear();
        for (ar6 ar6Var : ar6VarArr) {
            if (ar6Var != null) {
                this.q.add((l43) ar6Var);
            }
        }
    }

    @Override // com.google.android.exoplayer2.source.m.b
    public void c(Format format) {
        this.p.post(this.n);
    }

    @Override // com.google.android.exoplayer2.source.n
    public boolean continueLoading(long j) {
        List list;
        long max;
        boolean z;
        if (this.Q || this.h.i() || this.h.h()) {
            return false;
        }
        if (B()) {
            list = Collections.emptyList();
            max = this.N;
        } else {
            list = this.m;
            h43 v = v();
            if (v.f()) {
                max = v.g;
            } else {
                max = Math.max(this.M, v.f);
            }
        }
        List list2 = list;
        long j2 = max;
        d43 d43Var = this.c;
        if (!this.A && list2.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        d43Var.d(j, j2, list2, z, this.k);
        d43.b bVar = this.k;
        boolean z2 = bVar.b;
        go0 go0Var = bVar.a;
        Uri uri = bVar.c;
        bVar.a();
        if (z2) {
            this.N = C.TIME_UNSET;
            this.Q = true;
            return true;
        } else if (go0Var == null) {
            if (uri != null) {
                this.b.h(uri);
            }
            return false;
        } else {
            if (A(go0Var)) {
                this.N = C.TIME_UNSET;
                h43 h43Var = (h43) go0Var;
                h43Var.k(this);
                this.l.add(h43Var);
                this.C = h43Var.c;
            }
            this.i.G(go0Var.a, go0Var.b, this.a, go0Var.c, go0Var.d, go0Var.e, go0Var.f, go0Var.g, this.h.m(go0Var, this, this.g.b(go0Var.b)));
            return true;
        }
    }

    public void discardBuffer(long j, boolean z) {
        if (this.z && !B()) {
            int length = this.s.length;
            for (int i = 0; i < length; i++) {
                this.s[i].m(j, z, this.K[i]);
            }
        }
    }

    @Override // o.tb2
    public void endTracks() {
        this.R = true;
        this.p.post(this.f627o);
    }

    @Override // com.google.android.exoplayer2.source.n
    public long getBufferedPositionUs() {
        ArrayList arrayList;
        if (this.Q) {
            return Long.MIN_VALUE;
        }
        if (B()) {
            return this.N;
        }
        long j = this.M;
        h43 v = v();
        if (!v.f()) {
            if (this.l.size() > 1) {
                v = (h43) this.l.get(arrayList.size() - 2);
            } else {
                v = null;
            }
        }
        if (v != null) {
            j = Math.max(j, v.g);
        }
        if (this.z) {
            for (c cVar : this.s) {
                j = Math.max(j, cVar.v());
            }
        }
        return j;
    }

    @Override // com.google.android.exoplayer2.source.n
    public long getNextLoadPositionUs() {
        if (B()) {
            return this.N;
        }
        if (this.Q) {
            return Long.MIN_VALUE;
        }
        return v().g;
    }

    public TrackGroupArray getTrackGroups() {
        l();
        return this.F;
    }

    @Override // com.google.android.exoplayer2.source.n
    public boolean isLoading() {
        return this.h.i();
    }

    public final void l() {
        ju.g(this.A);
        ju.e(this.F);
        ju.e(this.G);
    }

    public int m(int i) {
        l();
        ju.e(this.H);
        int i2 = this.H[i];
        if (i2 == -1) {
            if (!this.G.contains(this.F.a(i))) {
                return -2;
            }
            return -3;
        }
        boolean[] zArr = this.K;
        if (zArr[i2]) {
            return -2;
        }
        zArr[i2] = true;
        return i2;
    }

    public void maybeThrowPrepareError() {
        F();
        if (this.Q && !this.A) {
            throw new ParserException("Loading finished before preparation is complete.");
        }
    }

    public final void n() {
        Format format;
        boolean z = true;
        int length = this.s.length;
        int i = 0;
        int i2 = 6;
        int i3 = -1;
        while (true) {
            int i4 = 2;
            if (i >= length) {
                break;
            }
            String str = this.s[i].z().i;
            if (!ys4.n(str)) {
                if (ys4.l(str)) {
                    i4 = 1;
                } else if (ys4.m(str)) {
                    i4 = 3;
                } else {
                    i4 = 6;
                }
            }
            if (y(i4) > y(i2)) {
                i3 = i;
                i2 = i4;
            } else if (i4 == i2 && i3 != -1) {
                i3 = -1;
            }
            i++;
        }
        TrackGroup e = this.c.e();
        int i5 = e.a;
        this.I = -1;
        this.H = new int[length];
        for (int i6 = 0; i6 < length; i6++) {
            this.H[i6] = i6;
        }
        TrackGroup[] trackGroupArr = new TrackGroup[length];
        for (int i7 = 0; i7 < length; i7++) {
            Format z2 = this.s[i7].z();
            if (i7 == i3) {
                Format[] formatArr = new Format[i5];
                if (i5 == 1) {
                    formatArr[0] = z2.j(e.a(0));
                } else {
                    for (int i8 = 0; i8 < i5; i8++) {
                        formatArr[i8] = s(e.a(i8), z2, true);
                    }
                }
                trackGroupArr[i7] = new TrackGroup(formatArr);
                this.I = i7;
            } else {
                if (i2 == 2 && ys4.l(z2.i)) {
                    format = this.e;
                } else {
                    format = null;
                }
                trackGroupArr[i7] = new TrackGroup(s(format, z2, false));
            }
        }
        this.F = r(trackGroupArr);
        if (this.G != null) {
            z = false;
        }
        ju.g(z);
        this.G = Collections.emptySet();
    }

    public void o() {
        if (!this.A) {
            continueLoading(this.M);
        }
    }

    @Override // com.google.android.exoplayer2.upstream.Loader.f
    public void onLoaderReleased() {
        for (c cVar : this.s) {
            cVar.M();
        }
    }

    public final com.google.android.exoplayer2.source.m q(int i, int i2) {
        int length = this.s.length;
        boolean z = true;
        if (i2 != 1 && i2 != 2) {
            z = false;
        }
        c cVar = new c(this.d, this.p.getLooper(), this.f, this.r);
        if (z) {
            cVar.Z(this.T);
        }
        cVar.T(this.S);
        cVar.W(this.U);
        cVar.V(this);
        int i3 = length + 1;
        int[] copyOf = Arrays.copyOf(this.t, i3);
        this.t = copyOf;
        copyOf[length] = i;
        this.s = (c[]) ni8.v0(this.s, cVar);
        boolean[] copyOf2 = Arrays.copyOf(this.L, i3);
        this.L = copyOf2;
        copyOf2[length] = z;
        this.J |= z;
        this.u.add(Integer.valueOf(i2));
        this.v.append(i2, length);
        if (y(i2) > y(this.x)) {
            this.y = length;
            this.x = i2;
        }
        this.K = Arrays.copyOf(this.K, i3);
        return cVar;
    }

    public final TrackGroupArray r(TrackGroup[] trackGroupArr) {
        for (int i = 0; i < trackGroupArr.length; i++) {
            TrackGroup trackGroup = trackGroupArr[i];
            Format[] formatArr = new Format[trackGroup.a];
            for (int i2 = 0; i2 < trackGroup.a; i2++) {
                Format a2 = trackGroup.a(i2);
                DrmInitData drmInitData = a2.l;
                if (drmInitData != null) {
                    a2 = a2.e(this.f.b(drmInitData));
                }
                formatArr[i2] = a2;
            }
            trackGroupArr[i] = new TrackGroup(formatArr);
        }
        return new TrackGroupArray(trackGroupArr);
    }

    public final boolean t(h43 h43Var) {
        int i = h43Var.j;
        int length = this.s.length;
        for (int i2 = 0; i2 < length; i2++) {
            if (this.K[i2] && this.s[i2].I() == i) {
                return false;
            }
        }
        return true;
    }

    @Override // o.tb2
    public x68 track(int i, int i2) {
        x68 x68Var;
        if (V.contains(Integer.valueOf(i2))) {
            x68Var = w(i, i2);
        } else {
            int i3 = 0;
            while (true) {
                x68[] x68VarArr = this.s;
                if (i3 < x68VarArr.length) {
                    if (this.t[i3] == i) {
                        x68Var = x68VarArr[i3];
                        break;
                    }
                    i3++;
                } else {
                    x68Var = null;
                    break;
                }
            }
        }
        if (x68Var == null) {
            if (this.R) {
                return p(i, i2);
            }
            x68Var = q(i, i2);
        }
        if (i2 == 4) {
            if (this.w == null) {
                this.w = new b(x68Var, this.j);
            }
            return this.w;
        }
        return x68Var;
    }

    public final h43 v() {
        ArrayList arrayList = this.l;
        return (h43) arrayList.get(arrayList.size() - 1);
    }

    public final x68 w(int i, int i2) {
        ju.a(V.contains(Integer.valueOf(i2)));
        int i3 = this.v.get(i2, -1);
        if (i3 == -1) {
            return null;
        }
        if (this.u.add(Integer.valueOf(i2))) {
            this.t[i3] = i;
        }
        if (this.t[i3] == i) {
            return this.s[i3];
        }
        return p(i, i2);
    }

    public int x() {
        return this.I;
    }

    public void z(int i, boolean z) {
        this.U = i;
        for (c cVar : this.s) {
            cVar.W(i);
        }
        if (z) {
            for (c cVar2 : this.s) {
                cVar2.X();
            }
        }
    }

    @Override // o.tb2
    public void h(h17 h17Var) {
    }

    @Override // com.google.android.exoplayer2.source.n
    public void reevaluateBuffer(long j) {
    }
}
