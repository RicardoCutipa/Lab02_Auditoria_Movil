package o;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public final class lj0 extends nj0 {
    public final em5 g = new em5();
    public final dm5 h = new dm5();
    public final int i;
    public final a[] j;
    public a k;
    public List l;
    public List m;
    public b n;

    /* renamed from: o  reason: collision with root package name */
    public int f601o;

    /* loaded from: classes2.dex */
    public static final class a {
        public static final int[] A;
        public static final int[] B;
        public static final boolean[] C;
        public static final int[] D;
        public static final int[] E;
        public static final int[] F;
        public static final int[] G;
        public static final int w = h(2, 2, 2, 0);
        public static final int x;
        public static final int y;
        public static final int[] z;
        public final List a = new ArrayList();
        public final SpannableStringBuilder b = new SpannableStringBuilder();
        public boolean c;
        public boolean d;
        public int e;
        public boolean f;
        public int g;
        public int h;
        public int i;
        public int j;
        public boolean k;
        public int l;
        public int m;
        public int n;

        /* renamed from: o  reason: collision with root package name */
        public int f602o;
        public int p;
        public int q;
        public int r;
        public int s;
        public int t;
        public int u;
        public int v;

        static {
            int h = h(0, 0, 0, 0);
            x = h;
            int h2 = h(0, 0, 0, 3);
            y = h2;
            z = new int[]{0, 0, 0, 0, 0, 2, 0};
            A = new int[]{0, 0, 0, 0, 0, 0, 2};
            B = new int[]{3, 3, 3, 3, 3, 3, 1};
            C = new boolean[]{false, false, false, true, true, true, false};
            D = new int[]{h, h2, h, h, h2, h, h};
            E = new int[]{0, 1, 2, 3, 4, 3, 4};
            F = new int[]{0, 0, 0, 0, 0, 3, 3};
            G = new int[]{h, h, h, h, h, h2, h2};
        }

        public a() {
            l();
        }

        public static int g(int i, int i2, int i3) {
            return h(i, i2, i3, 0);
        }

        /* JADX WARN: Removed duplicated region for block: B:13:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0027  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x002a  */
        /* JADX WARN: Removed duplicated region for block: B:17:0x002d  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0030  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public static int h(int r4, int r5, int r6, int r7) {
            /*
                r0 = 0
                r1 = 4
                o.ju.c(r4, r0, r1)
                o.ju.c(r5, r0, r1)
                o.ju.c(r6, r0, r1)
                o.ju.c(r7, r0, r1)
                r1 = 1
                r2 = 255(0xff, float:3.57E-43)
                if (r7 == 0) goto L1b
                if (r7 == r1) goto L1b
                r3 = 2
                if (r7 == r3) goto L20
                r3 = 3
                if (r7 == r3) goto L1e
            L1b:
                r7 = 255(0xff, float:3.57E-43)
                goto L22
            L1e:
                r7 = 0
                goto L22
            L20:
                r7 = 127(0x7f, float:1.78E-43)
            L22:
                if (r4 <= r1) goto L27
                r4 = 255(0xff, float:3.57E-43)
                goto L28
            L27:
                r4 = 0
            L28:
                if (r5 <= r1) goto L2d
                r5 = 255(0xff, float:3.57E-43)
                goto L2e
            L2d:
                r5 = 0
            L2e:
                if (r6 <= r1) goto L32
                r0 = 255(0xff, float:3.57E-43)
            L32:
                int r4 = android.graphics.Color.argb(r7, r4, r5, r0)
                return r4
            */
            throw new UnsupportedOperationException("Method not decompiled: o.lj0.a.h(int, int, int, int):int");
        }

        public void a(char c) {
            if (c == '\n') {
                this.a.add(d());
                this.b.clear();
                if (this.p != -1) {
                    this.p = 0;
                }
                if (this.q != -1) {
                    this.q = 0;
                }
                if (this.r != -1) {
                    this.r = 0;
                }
                if (this.t != -1) {
                    this.t = 0;
                }
                while (true) {
                    if ((this.k && this.a.size() >= this.j) || this.a.size() >= 15) {
                        this.a.remove(0);
                    } else {
                        return;
                    }
                }
            } else {
                this.b.append(c);
            }
        }

        public void b() {
            int length = this.b.length();
            if (length > 0) {
                this.b.delete(length - 1, length);
            }
        }

        /* JADX WARN: Removed duplicated region for block: B:24:0x0066  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x0071  */
        /* JADX WARN: Removed duplicated region for block: B:28:0x0092  */
        /* JADX WARN: Removed duplicated region for block: B:29:0x0094  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:36:0x00a1  */
        /* JADX WARN: Removed duplicated region for block: B:42:0x00ad  */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public o.kj0 c() {
            /*
                Method dump skipped, instructions count: 196
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: o.lj0.a.c():o.kj0");
        }

        public SpannableString d() {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.b);
            int length = spannableStringBuilder.length();
            if (length > 0) {
                if (this.p != -1) {
                    spannableStringBuilder.setSpan(new StyleSpan(2), this.p, length, 33);
                }
                if (this.q != -1) {
                    spannableStringBuilder.setSpan(new UnderlineSpan(), this.q, length, 33);
                }
                if (this.r != -1) {
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(this.s), this.r, length, 33);
                }
                if (this.t != -1) {
                    spannableStringBuilder.setSpan(new BackgroundColorSpan(this.u), this.t, length, 33);
                }
            }
            return new SpannableString(spannableStringBuilder);
        }

        public void e() {
            this.a.clear();
            this.b.clear();
            this.p = -1;
            this.q = -1;
            this.r = -1;
            this.t = -1;
            this.v = 0;
        }

        public void f(boolean z2, boolean z3, boolean z4, int i, boolean z5, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.c = true;
            this.d = z2;
            this.k = z3;
            this.e = i;
            this.f = z5;
            this.g = i2;
            this.h = i3;
            this.i = i6;
            int i9 = i4 + 1;
            if (this.j != i9) {
                this.j = i9;
                while (true) {
                    if ((!z3 || this.a.size() < this.j) && this.a.size() < 15) {
                        break;
                    }
                    this.a.remove(0);
                }
            }
            if (i7 != 0 && this.m != i7) {
                this.m = i7;
                int i10 = i7 - 1;
                q(D[i10], y, C[i10], 0, A[i10], B[i10], z[i10]);
            }
            if (i8 != 0 && this.n != i8) {
                this.n = i8;
                int i11 = i8 - 1;
                m(0, 1, 1, false, false, F[i11], E[i11]);
                n(w, G[i11], x);
            }
        }

        public boolean i() {
            return this.c;
        }

        public boolean j() {
            if (i() && (!this.a.isEmpty() || this.b.length() != 0)) {
                return false;
            }
            return true;
        }

        public boolean k() {
            return this.d;
        }

        public void l() {
            e();
            this.c = false;
            this.d = false;
            this.e = 4;
            this.f = false;
            this.g = 0;
            this.h = 0;
            this.i = 0;
            this.j = 15;
            this.k = true;
            this.l = 0;
            this.m = 0;
            this.n = 0;
            int i = x;
            this.f602o = i;
            this.s = w;
            this.u = i;
        }

        public void m(int i, int i2, int i3, boolean z2, boolean z3, int i4, int i5) {
            if (this.p != -1) {
                if (!z2) {
                    this.b.setSpan(new StyleSpan(2), this.p, this.b.length(), 33);
                    this.p = -1;
                }
            } else if (z2) {
                this.p = this.b.length();
            }
            if (this.q != -1) {
                if (!z3) {
                    this.b.setSpan(new UnderlineSpan(), this.q, this.b.length(), 33);
                    this.q = -1;
                }
            } else if (z3) {
                this.q = this.b.length();
            }
        }

        public void n(int i, int i2, int i3) {
            if (this.r != -1 && this.s != i) {
                this.b.setSpan(new ForegroundColorSpan(this.s), this.r, this.b.length(), 33);
            }
            if (i != w) {
                this.r = this.b.length();
                this.s = i;
            }
            if (this.t != -1 && this.u != i2) {
                this.b.setSpan(new BackgroundColorSpan(this.u), this.t, this.b.length(), 33);
            }
            if (i2 != x) {
                this.t = this.b.length();
                this.u = i2;
            }
        }

        public void o(int i, int i2) {
            if (this.v != i) {
                a('\n');
            }
            this.v = i;
        }

        public void p(boolean z2) {
            this.d = z2;
        }

        public void q(int i, int i2, boolean z2, int i3, int i4, int i5, int i6) {
            this.f602o = i;
            this.l = i6;
        }
    }

    /* loaded from: classes2.dex */
    public static final class b {
        public final int a;
        public final int b;
        public final byte[] c;
        public int d = 0;

        public b(int i, int i2) {
            this.a = i;
            this.b = i2;
            this.c = new byte[(i2 * 2) - 1];
        }
    }

    public lj0(int i, List list) {
        this.i = i == -1 ? 1 : i;
        this.j = new a[8];
        for (int i2 = 0; i2 < 8; i2++) {
            this.j[i2] = new a();
        }
        this.k = this.j[0];
        y();
    }

    private List j() {
        ArrayList arrayList = new ArrayList();
        for (int i = 0; i < 8; i++) {
            if (!this.j[i].j() && this.j[i].k()) {
                arrayList.add(this.j[i].c());
            }
        }
        Collections.sort(arrayList);
        return Collections.unmodifiableList(arrayList);
    }

    private void y() {
        for (int i = 0; i < 8; i++) {
            this.j[i].l();
        }
    }

    @Override // o.nj0
    public es7 a() {
        List list = this.l;
        this.m = list;
        return new oj0(list);
    }

    @Override // o.nj0
    public void b(ks7 ks7Var) {
        boolean z;
        this.g.K(ks7Var.c.array(), ks7Var.c.limit());
        while (this.g.a() >= 3) {
            int z2 = this.g.z();
            int i = z2 & 3;
            boolean z3 = false;
            if ((z2 & 4) == 4) {
                z = true;
            } else {
                z = false;
            }
            byte z4 = (byte) this.g.z();
            byte z5 = (byte) this.g.z();
            if (i == 2 || i == 3) {
                if (z) {
                    if (i == 3) {
                        i();
                        int i2 = (z4 & 192) >> 6;
                        int i3 = z4 & 63;
                        if (i3 == 0) {
                            i3 = 64;
                        }
                        b bVar = new b(i2, i3);
                        this.n = bVar;
                        byte[] bArr = bVar.c;
                        int i4 = bVar.d;
                        bVar.d = i4 + 1;
                        bArr[i4] = z5;
                    } else {
                        if (i == 2) {
                            z3 = true;
                        }
                        ju.a(z3);
                        b bVar2 = this.n;
                        if (bVar2 == null) {
                            ga4.c("Cea708Decoder", "Encountered DTVCC_PACKET_DATA before DTVCC_PACKET_START");
                        } else {
                            byte[] bArr2 = bVar2.c;
                            int i5 = bVar2.d;
                            int i6 = i5 + 1;
                            bVar2.d = i6;
                            bArr2[i5] = z4;
                            bVar2.d = i5 + 2;
                            bArr2[i6] = z5;
                        }
                    }
                    b bVar3 = this.n;
                    if (bVar3.d == (bVar3.b * 2) - 1) {
                        i();
                    }
                }
            }
        }
    }

    @Override // o.nj0
    public /* bridge */ /* synthetic */ ks7 c() {
        return super.dequeueInputBuffer();
    }

    @Override // o.nj0
    public /* bridge */ /* synthetic */ ms7 d() {
        return super.dequeueOutputBuffer();
    }

    @Override // o.nj0
    public boolean e() {
        if (this.l != this.m) {
            return true;
        }
        return false;
    }

    @Override // o.nj0
    public /* bridge */ /* synthetic */ void f(ks7 ks7Var) {
        super.queueInputBuffer(ks7Var);
    }

    @Override // o.nj0, o.ke1
    public void flush() {
        super.flush();
        this.l = null;
        this.m = null;
        this.f601o = 0;
        this.k = this.j[0];
        y();
        this.n = null;
    }

    public final void i() {
        if (this.n == null) {
            return;
        }
        x();
        this.n = null;
    }

    public final void k(int i) {
        if (i != 0) {
            if (i != 3) {
                if (i != 8) {
                    switch (i) {
                        case 12:
                            y();
                            return;
                        case 13:
                            this.k.a('\n');
                            return;
                        case 14:
                            return;
                        default:
                            if (i >= 17 && i <= 23) {
                                ga4.i("Cea708Decoder", "Currently unsupported COMMAND_EXT1 Command: " + i);
                                this.h.q(8);
                                return;
                            } else if (i >= 24 && i <= 31) {
                                ga4.i("Cea708Decoder", "Currently unsupported COMMAND_P16 Command: " + i);
                                this.h.q(16);
                                return;
                            } else {
                                ga4.i("Cea708Decoder", "Invalid C0 command: " + i);
                                return;
                            }
                    }
                }
                this.k.b();
                return;
            }
            this.l = j();
        }
    }

    public final void l(int i) {
        a aVar;
        int i2 = 1;
        switch (i) {
            case 128:
            case 129:
            case 130:
            case 131:
            case 132:
            case 133:
            case 134:
            case 135:
                int i3 = i - 128;
                if (this.f601o != i3) {
                    this.f601o = i3;
                    this.k = this.j[i3];
                    return;
                }
                return;
            case 136:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.j[8 - i2].e();
                    }
                    i2++;
                }
                return;
            case 137:
                for (int i4 = 1; i4 <= 8; i4++) {
                    if (this.h.g()) {
                        this.j[8 - i4].p(true);
                    }
                }
                return;
            case 138:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.j[8 - i2].p(false);
                    }
                    i2++;
                }
                return;
            case Token.USE_STACK /* 139 */:
                for (int i5 = 1; i5 <= 8; i5++) {
                    if (this.h.g()) {
                        this.j[8 - i5].p(!aVar.k());
                    }
                }
                return;
            case 140:
                while (i2 <= 8) {
                    if (this.h.g()) {
                        this.j[8 - i2].l();
                    }
                    i2++;
                }
                return;
            case Token.SETELEM_OP /* 141 */:
                this.h.q(8);
                return;
            case Token.LOCAL_BLOCK /* 142 */:
                return;
            case Token.SET_REF_OP /* 143 */:
                y();
                return;
            case Token.DOTDOT /* 144 */:
                if (!this.k.i()) {
                    this.h.q(16);
                    return;
                } else {
                    t();
                    return;
                }
            case Token.COLONCOLON /* 145 */:
                if (!this.k.i()) {
                    this.h.q(24);
                    return;
                } else {
                    u();
                    return;
                }
            case Token.XML /* 146 */:
                if (!this.k.i()) {
                    this.h.q(16);
                    return;
                } else {
                    v();
                    return;
                }
            case Token.DOTQUERY /* 147 */:
            case Token.XMLATTR /* 148 */:
            case Token.XMLEND /* 149 */:
            case 150:
            default:
                ga4.i("Cea708Decoder", "Invalid C1 command: " + i);
                return;
            case Token.TO_DOUBLE /* 151 */:
                if (!this.k.i()) {
                    this.h.q(32);
                    return;
                } else {
                    w();
                    return;
                }
            case Token.GET /* 152 */:
            case Token.SET /* 153 */:
            case Token.LET /* 154 */:
            case Token.CONST /* 155 */:
            case Token.SETCONST /* 156 */:
            case Token.SETCONSTVAR /* 157 */:
            case Token.ARRAYCOMP /* 158 */:
            case Token.LETEXPR /* 159 */:
                int i6 = i - 152;
                o(i6);
                if (this.f601o != i6) {
                    this.f601o = i6;
                    this.k = this.j[i6];
                    return;
                }
                return;
        }
    }

    public final void m(int i) {
        if (i > 7) {
            if (i <= 15) {
                this.h.q(8);
            } else if (i <= 23) {
                this.h.q(16);
            } else if (i <= 31) {
                this.h.q(24);
            }
        }
    }

    public final void n(int i) {
        if (i <= 135) {
            this.h.q(32);
        } else if (i <= 143) {
            this.h.q(40);
        } else if (i <= 159) {
            this.h.q(2);
            this.h.q(this.h.h(6) * 8);
        }
    }

    public final void o(int i) {
        a aVar = this.j[i];
        this.h.q(2);
        boolean g = this.h.g();
        boolean g2 = this.h.g();
        boolean g3 = this.h.g();
        int h = this.h.h(3);
        boolean g4 = this.h.g();
        int h2 = this.h.h(7);
        int h3 = this.h.h(8);
        int h4 = this.h.h(4);
        int h5 = this.h.h(4);
        this.h.q(2);
        int h6 = this.h.h(6);
        this.h.q(2);
        aVar.f(g, g2, g3, h, g4, h2, h3, h5, h6, h4, this.h.h(3), this.h.h(3));
    }

    public final void p(int i) {
        if (i == 127) {
            this.k.a((char) 9835);
        } else {
            this.k.a((char) (i & 255));
        }
    }

    public final void q(int i) {
        this.k.a((char) (i & 255));
    }

    public final void r(int i) {
        if (i != 32) {
            if (i != 33) {
                if (i != 37) {
                    if (i != 42) {
                        if (i != 44) {
                            if (i != 63) {
                                if (i != 57) {
                                    if (i != 58) {
                                        if (i != 60) {
                                            if (i != 61) {
                                                switch (i) {
                                                    case 48:
                                                        this.k.a((char) 9608);
                                                        return;
                                                    case 49:
                                                        this.k.a((char) 8216);
                                                        return;
                                                    case 50:
                                                        this.k.a((char) 8217);
                                                        return;
                                                    case 51:
                                                        this.k.a((char) 8220);
                                                        return;
                                                    case 52:
                                                        this.k.a((char) 8221);
                                                        return;
                                                    case 53:
                                                        this.k.a((char) 8226);
                                                        return;
                                                    default:
                                                        switch (i) {
                                                            case 118:
                                                                this.k.a((char) 8539);
                                                                return;
                                                            case 119:
                                                                this.k.a((char) 8540);
                                                                return;
                                                            case 120:
                                                                this.k.a((char) 8541);
                                                                return;
                                                            case 121:
                                                                this.k.a((char) 8542);
                                                                return;
                                                            case 122:
                                                                this.k.a((char) 9474);
                                                                return;
                                                            case 123:
                                                                this.k.a((char) 9488);
                                                                return;
                                                            case 124:
                                                                this.k.a((char) 9492);
                                                                return;
                                                            case 125:
                                                                this.k.a((char) 9472);
                                                                return;
                                                            case 126:
                                                                this.k.a((char) 9496);
                                                                return;
                                                            case 127:
                                                                this.k.a((char) 9484);
                                                                return;
                                                            default:
                                                                ga4.i("Cea708Decoder", "Invalid G2 character: " + i);
                                                                return;
                                                        }
                                                }
                                            }
                                            this.k.a((char) 8480);
                                            return;
                                        }
                                        this.k.a((char) 339);
                                        return;
                                    }
                                    this.k.a((char) 353);
                                    return;
                                }
                                this.k.a((char) 8482);
                                return;
                            }
                            this.k.a((char) 376);
                            return;
                        }
                        this.k.a((char) 338);
                        return;
                    }
                    this.k.a((char) 352);
                    return;
                }
                this.k.a((char) 8230);
                return;
            }
            this.k.a((char) 160);
            return;
        }
        this.k.a(' ');
    }

    @Override // o.nj0, o.ke1
    public /* bridge */ /* synthetic */ void release() {
        super.release();
    }

    public final void s(int i) {
        if (i == 160) {
            this.k.a((char) 13252);
            return;
        }
        ga4.i("Cea708Decoder", "Invalid G3 character: " + i);
        this.k.a('_');
    }

    @Override // o.nj0, o.hs7
    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }

    public final void t() {
        this.k.m(this.h.h(4), this.h.h(2), this.h.h(2), this.h.g(), this.h.g(), this.h.h(3), this.h.h(3));
    }

    public final void u() {
        int h = a.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        int h2 = a.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        this.h.q(2);
        this.k.n(h, h2, a.g(this.h.h(2), this.h.h(2), this.h.h(2)));
    }

    public final void v() {
        this.h.q(4);
        int h = this.h.h(4);
        this.h.q(2);
        this.k.o(h, this.h.h(6));
    }

    public final void w() {
        int h = a.h(this.h.h(2), this.h.h(2), this.h.h(2), this.h.h(2));
        int h2 = this.h.h(2);
        int g = a.g(this.h.h(2), this.h.h(2), this.h.h(2));
        if (this.h.g()) {
            h2 |= 4;
        }
        boolean g2 = this.h.g();
        int h3 = this.h.h(2);
        int h4 = this.h.h(2);
        int h5 = this.h.h(2);
        this.h.q(8);
        this.k.q(h, g, g2, h2, h3, h4, h5);
    }

    public final void x() {
        b bVar = this.n;
        int i = bVar.d;
        if (i != (bVar.b * 2) - 1) {
            ga4.i("Cea708Decoder", "DtvCcPacket ended prematurely; size is " + ((this.n.b * 2) - 1) + ", but current index is " + this.n.d + " (sequence number " + this.n.a + "); ignoring packet");
            return;
        }
        this.h.n(bVar.c, i);
        int h = this.h.h(3);
        int h2 = this.h.h(5);
        if (h == 7) {
            this.h.q(2);
            h = this.h.h(6);
            if (h < 7) {
                ga4.i("Cea708Decoder", "Invalid extended service number: " + h);
            }
        }
        if (h2 == 0) {
            if (h != 0) {
                ga4.i("Cea708Decoder", "serviceNumber is non-zero (" + h + ") when blockSize is 0");
            }
        } else if (h != this.i) {
        } else {
            boolean z = false;
            while (this.h.b() > 0) {
                int h3 = this.h.h(8);
                if (h3 != 16) {
                    if (h3 <= 31) {
                        k(h3);
                    } else {
                        if (h3 <= 127) {
                            p(h3);
                        } else if (h3 <= 159) {
                            l(h3);
                        } else if (h3 <= 255) {
                            q(h3);
                        } else {
                            ga4.i("Cea708Decoder", "Invalid base command: " + h3);
                        }
                        z = true;
                    }
                } else {
                    int h4 = this.h.h(8);
                    if (h4 <= 31) {
                        m(h4);
                    } else {
                        if (h4 <= 127) {
                            r(h4);
                        } else if (h4 <= 159) {
                            n(h4);
                        } else if (h4 <= 255) {
                            s(h4);
                        } else {
                            ga4.i("Cea708Decoder", "Invalid extended command: " + h4);
                        }
                        z = true;
                    }
                }
            }
            if (z) {
                this.l = j();
            }
        }
    }
}
