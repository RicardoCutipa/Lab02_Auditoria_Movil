package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import android.util.SparseBooleanArray;
import android.util.SparseIntArray;
import androidx.fragment.app.FragmentTransaction;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ts.TsExtractor;
import com.google.android.exoplayer2.extractor.ts.TsPayloadReader;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.lang.annotation.Documented;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import o.ac2;
import o.dm5;
import o.em5;
import o.h17;
import o.ju;
import o.mb2;
import o.ni8;
import o.o38;
import o.r98;
import o.s98;
import o.tb2;
import o.u98;
import o.y06;
/* loaded from: classes2.dex */
public final class TsExtractor implements Extractor {
    public static final ac2 s = new ac2() { // from class: o.t98
        @Override // o.ac2
        public final Extractor[] createExtractors() {
            Extractor[] v;
            v = TsExtractor.v();
            return v;
        }
    };
    public final int a;
    public final List b;
    public final em5 c;
    public final SparseIntArray d;
    public final TsPayloadReader.c e;
    public final SparseArray f;
    public final SparseBooleanArray g;
    public final SparseBooleanArray h;
    public final s98 i;
    public r98 j;
    public tb2 k;
    public int l;
    public boolean m;
    public boolean n;

    /* renamed from: o  reason: collision with root package name */
    public boolean f193o;
    public TsPayloadReader p;
    public int q;
    public int r;

    @Documented
    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface Mode {
    }

    public TsExtractor() {
        this(0);
    }

    public static /* synthetic */ int j(TsExtractor tsExtractor) {
        int i = tsExtractor.l;
        tsExtractor.l = i + 1;
        return i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static /* synthetic */ Extractor[] v() {
        return new Extractor[]{new TsExtractor()};
    }

    private void w(long j) {
        if (!this.n) {
            this.n = true;
            if (this.i.b() != C.TIME_UNSET) {
                r98 r98Var = new r98(this.i.c(), this.i.b(), j, this.r);
                this.j = r98Var;
                this.k.h(r98Var.b());
                return;
            }
            this.k.h(new h17.b(this.i.b()));
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x001c, code lost:
        r1 = r1 + 1;
     */
    @Override // com.google.android.exoplayer2.extractor.Extractor
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean a(o.mb2 r7) {
        /*
            r6 = this;
            o.em5 r0 = r6.c
            byte[] r0 = r0.a
            r1 = 940(0x3ac, float:1.317E-42)
            r2 = 0
            r7.peekFully(r0, r2, r1)
            r1 = 0
        Lb:
            r3 = 188(0xbc, float:2.63E-43)
            if (r1 >= r3) goto L27
            r3 = 0
        L10:
            r4 = 5
            if (r3 >= r4) goto L22
            int r4 = r3 * 188
            int r4 = r4 + r1
            r4 = r0[r4]
            r5 = 71
            if (r4 == r5) goto L1f
            int r1 = r1 + 1
            goto Lb
        L1f:
            int r3 = r3 + 1
            goto L10
        L22:
            r7.skipFully(r1)
            r7 = 1
            return r7
        L27:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.exoplayer2.extractor.ts.TsExtractor.a(o.mb2):boolean");
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void b(tb2 tb2Var) {
        this.k = tb2Var;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public int d(mb2 mb2Var, y06 y06Var) {
        int i;
        boolean z;
        TsPayloadReader tsPayloadReader;
        int i2;
        long length = mb2Var.getLength();
        if (this.m) {
            if (length != -1 && this.a != 2 && !this.i.d()) {
                return this.i.e(mb2Var, y06Var, this.r);
            }
            w(length);
            if (this.f193o) {
                this.f193o = false;
                seek(0L, 0L);
                if (mb2Var.getPosition() != 0) {
                    y06Var.a = 0L;
                    return 1;
                }
            }
            r98 r98Var = this.j;
            if (r98Var != null && r98Var.d()) {
                return this.j.c(mb2Var, y06Var);
            }
        }
        if (!t(mb2Var)) {
            return -1;
        }
        int u = u();
        int d = this.c.d();
        if (u > d) {
            return 0;
        }
        int k = this.c.k();
        if ((8388608 & k) != 0) {
            this.c.M(u);
            return 0;
        }
        if ((4194304 & k) != 0) {
            i = 1;
        } else {
            i = 0;
        }
        int i3 = (2096896 & k) >> 8;
        if ((k & 32) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((k & 16) != 0) {
            tsPayloadReader = (TsPayloadReader) this.f.get(i3);
        } else {
            tsPayloadReader = null;
        }
        if (tsPayloadReader == null) {
            this.c.M(u);
            return 0;
        }
        if (this.a != 2) {
            int i4 = k & 15;
            int i5 = this.d.get(i3, i4 - 1);
            this.d.put(i3, i4);
            if (i5 == i4) {
                this.c.M(u);
                return 0;
            } else if (i4 != ((i5 + 1) & 15)) {
                tsPayloadReader.seek();
            }
        }
        if (z) {
            int z2 = this.c.z();
            if ((this.c.z() & 64) != 0) {
                i2 = 2;
            } else {
                i2 = 0;
            }
            i |= i2;
            this.c.N(z2 - 1);
        }
        boolean z3 = this.m;
        if (y(i3)) {
            this.c.L(u);
            tsPayloadReader.b(this.c, i);
            this.c.L(d);
        }
        if (this.a != 2 && !z3 && this.m && length != -1) {
            this.f193o = true;
        }
        this.c.M(u);
        return 0;
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void release() {
    }

    @Override // com.google.android.exoplayer2.extractor.Extractor
    public void seek(long j, long j2) {
        boolean z;
        r98 r98Var;
        if (this.a != 2) {
            z = true;
        } else {
            z = false;
        }
        ju.g(z);
        int size = this.b.size();
        for (int i = 0; i < size; i++) {
            o38 o38Var = (o38) this.b.get(i);
            if (o38Var.e() == C.TIME_UNSET || (o38Var.e() != 0 && o38Var.c() != j2)) {
                o38Var.g();
                o38Var.h(j2);
            }
        }
        if (j2 != 0 && (r98Var = this.j) != null) {
            r98Var.h(j2);
        }
        this.c.H();
        this.d.clear();
        for (int i2 = 0; i2 < this.f.size(); i2++) {
            ((TsPayloadReader) this.f.valueAt(i2)).seek();
        }
        this.q = 0;
    }

    public final boolean t(mb2 mb2Var) {
        em5 em5Var = this.c;
        byte[] bArr = em5Var.a;
        if (9400 - em5Var.c() < 188) {
            int a2 = this.c.a();
            if (a2 > 0) {
                System.arraycopy(bArr, this.c.c(), bArr, 0, a2);
            }
            this.c.K(bArr, a2);
        }
        while (this.c.a() < 188) {
            int d = this.c.d();
            int read = mb2Var.read(bArr, d, 9400 - d);
            if (read == -1) {
                return false;
            }
            this.c.L(d + read);
        }
        return true;
    }

    public final int u() {
        int c = this.c.c();
        int d = this.c.d();
        int a2 = u98.a(this.c.a, c, d);
        this.c.M(a2);
        int i = a2 + 188;
        if (i > d) {
            int i2 = this.q + (a2 - c);
            this.q = i2;
            if (this.a == 2 && i2 > 376) {
                throw new ParserException("Cannot find sync byte. Most likely not a Transport Stream.");
            }
        } else {
            this.q = 0;
        }
        return i;
    }

    public final void x() {
        this.g.clear();
        this.f.clear();
        SparseArray createInitialPayloadReaders = this.e.createInitialPayloadReaders();
        int size = createInitialPayloadReaders.size();
        for (int i = 0; i < size; i++) {
            this.f.put(createInitialPayloadReaders.keyAt(i), (TsPayloadReader) createInitialPayloadReaders.valueAt(i));
        }
        this.f.put(0, new r(new a()));
        this.p = null;
    }

    public final boolean y(int i) {
        if (this.a != 2 && !this.m && this.h.get(i, false)) {
            return false;
        }
        return true;
    }

    public TsExtractor(int i) {
        this(1, i);
    }

    public TsExtractor(int i, int i2) {
        this(i, new o38(0L), new DefaultTsPayloadReaderFactory(i2));
    }

    public TsExtractor(int i, o38 o38Var, TsPayloadReader.c cVar) {
        this.e = (TsPayloadReader.c) ju.e(cVar);
        this.a = i;
        if (i != 1 && i != 2) {
            ArrayList arrayList = new ArrayList();
            this.b = arrayList;
            arrayList.add(o38Var);
        } else {
            this.b = Collections.singletonList(o38Var);
        }
        this.c = new em5(new byte[9400], 0);
        this.g = new SparseBooleanArray();
        this.h = new SparseBooleanArray();
        this.f = new SparseArray();
        this.d = new SparseIntArray();
        this.i = new s98();
        this.r = -1;
        x();
    }

    /* loaded from: classes2.dex */
    public class a implements q {
        public final dm5 a = new dm5(new byte[4]);

        public a() {
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void b(em5 em5Var) {
            if (em5Var.z() != 0 || (em5Var.z() & 128) == 0) {
                return;
            }
            em5Var.N(6);
            int a = em5Var.a() / 4;
            for (int i = 0; i < a; i++) {
                em5Var.g(this.a, 4);
                int h = this.a.h(16);
                this.a.q(3);
                if (h == 0) {
                    this.a.q(13);
                } else {
                    int h2 = this.a.h(13);
                    TsExtractor.this.f.put(h2, new r(new b(h2)));
                    TsExtractor.j(TsExtractor.this);
                }
            }
            if (TsExtractor.this.a != 2) {
                TsExtractor.this.f.remove(0);
            }
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void a(o38 o38Var, tb2 tb2Var, TsPayloadReader.d dVar) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements q {
        public final dm5 a = new dm5(new byte[5]);
        public final SparseArray b = new SparseArray();
        public final SparseIntArray c = new SparseIntArray();
        public final int d;

        public b(int i) {
            this.d = i;
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void b(em5 em5Var) {
            o38 o38Var;
            int i;
            TsPayloadReader a;
            if (em5Var.z() != 2) {
                return;
            }
            if (TsExtractor.this.a != 1 && TsExtractor.this.a != 2 && TsExtractor.this.l != 1) {
                o38Var = new o38(((o38) TsExtractor.this.b.get(0)).c());
                TsExtractor.this.b.add(o38Var);
            } else {
                o38Var = (o38) TsExtractor.this.b.get(0);
            }
            if ((em5Var.z() & 128) == 0) {
                return;
            }
            em5Var.N(1);
            int F = em5Var.F();
            int i2 = 3;
            em5Var.N(3);
            em5Var.g(this.a, 2);
            this.a.q(3);
            int i3 = 13;
            TsExtractor.this.r = this.a.h(13);
            em5Var.g(this.a, 2);
            int i4 = 4;
            this.a.q(4);
            em5Var.N(this.a.h(12));
            if (TsExtractor.this.a == 2 && TsExtractor.this.p == null) {
                TsPayloadReader.b bVar = new TsPayloadReader.b(21, null, null, ni8.f);
                TsExtractor tsExtractor = TsExtractor.this;
                tsExtractor.p = tsExtractor.e.a(21, bVar);
                TsExtractor.this.p.a(o38Var, TsExtractor.this.k, new TsPayloadReader.d(F, 21, FragmentTransaction.TRANSIT_EXIT_MASK));
            }
            this.b.clear();
            this.c.clear();
            int a2 = em5Var.a();
            while (a2 > 0) {
                em5Var.g(this.a, 5);
                int h = this.a.h(8);
                this.a.q(i2);
                int h2 = this.a.h(i3);
                this.a.q(i4);
                int h3 = this.a.h(12);
                TsPayloadReader.b c = c(em5Var, h3);
                if (h == 6) {
                    h = c.a;
                }
                a2 -= h3 + 5;
                if (TsExtractor.this.a == 2) {
                    i = h;
                } else {
                    i = h2;
                }
                if (!TsExtractor.this.g.get(i)) {
                    if (TsExtractor.this.a == 2 && h == 21) {
                        a = TsExtractor.this.p;
                    } else {
                        a = TsExtractor.this.e.a(h, c);
                    }
                    if (TsExtractor.this.a != 2 || h2 < this.c.get(i, FragmentTransaction.TRANSIT_EXIT_MASK)) {
                        this.c.put(i, h2);
                        this.b.put(i, a);
                    }
                }
                i2 = 3;
                i4 = 4;
                i3 = 13;
            }
            int size = this.c.size();
            for (int i5 = 0; i5 < size; i5++) {
                int keyAt = this.c.keyAt(i5);
                int valueAt = this.c.valueAt(i5);
                TsExtractor.this.g.put(keyAt, true);
                TsExtractor.this.h.put(valueAt, true);
                TsPayloadReader tsPayloadReader = (TsPayloadReader) this.b.valueAt(i5);
                if (tsPayloadReader != null) {
                    if (tsPayloadReader != TsExtractor.this.p) {
                        tsPayloadReader.a(o38Var, TsExtractor.this.k, new TsPayloadReader.d(F, keyAt, FragmentTransaction.TRANSIT_EXIT_MASK));
                    }
                    TsExtractor.this.f.put(valueAt, tsPayloadReader);
                }
            }
            if (TsExtractor.this.a == 2) {
                if (!TsExtractor.this.m) {
                    TsExtractor.this.k.endTracks();
                    TsExtractor.this.l = 0;
                    TsExtractor.this.m = true;
                    return;
                }
                return;
            }
            TsExtractor.this.f.remove(this.d);
            TsExtractor tsExtractor2 = TsExtractor.this;
            tsExtractor2.l = tsExtractor2.a != 1 ? TsExtractor.this.l - 1 : 0;
            if (TsExtractor.this.l == 0) {
                TsExtractor.this.k.endTracks();
                TsExtractor.this.m = true;
            }
        }

        public final TsPayloadReader.b c(em5 em5Var, int i) {
            int c = em5Var.c();
            int i2 = i + c;
            int i3 = -1;
            String str = null;
            ArrayList arrayList = null;
            while (em5Var.c() < i2) {
                int z = em5Var.z();
                int c2 = em5Var.c() + em5Var.z();
                if (c2 > i2) {
                    break;
                }
                if (z == 5) {
                    long B = em5Var.B();
                    if (B != 1094921523) {
                        if (B != 1161904947) {
                            if (B != 1094921524) {
                                if (B == 1212503619) {
                                    i3 = 36;
                                }
                            }
                            i3 = 172;
                        }
                        i3 = 135;
                    }
                    i3 = 129;
                } else {
                    if (z != 106) {
                        if (z != 122) {
                            if (z == 127) {
                                if (em5Var.z() != 21) {
                                }
                                i3 = 172;
                            } else if (z == 123) {
                                i3 = 138;
                            } else if (z == 10) {
                                str = em5Var.w(3).trim();
                            } else if (z == 89) {
                                ArrayList arrayList2 = new ArrayList();
                                while (em5Var.c() < c2) {
                                    String trim = em5Var.w(3).trim();
                                    int z2 = em5Var.z();
                                    byte[] bArr = new byte[4];
                                    em5Var.h(bArr, 0, 4);
                                    arrayList2.add(new TsPayloadReader.a(trim, z2, bArr));
                                }
                                arrayList = arrayList2;
                                i3 = 89;
                            }
                        }
                        i3 = 135;
                    }
                    i3 = 129;
                }
                em5Var.N(c2 - em5Var.c());
            }
            em5Var.M(i2);
            return new TsPayloadReader.b(i3, str, arrayList, Arrays.copyOfRange(em5Var.a, c, i2));
        }

        @Override // com.google.android.exoplayer2.extractor.ts.q
        public void a(o38 o38Var, tb2 tb2Var, TsPayloadReader.d dVar) {
        }
    }
}
