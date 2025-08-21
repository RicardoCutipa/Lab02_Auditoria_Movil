package o;

import android.text.Layout;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import androidx.recyclerview.widget.k;
import com.google.android.exoplayer2.text.Cue;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.vungle.ads.internal.protos.Sdk;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.mozilla.javascript.Token;
/* loaded from: classes2.dex */
public final class jj0 extends nj0 {
    public final int h;
    public final int i;
    public final int j;
    public List m;
    public List n;

    /* renamed from: o  reason: collision with root package name */
    public int f585o;
    public int p;
    public boolean q;
    public boolean r;
    public byte s;
    public byte t;
    public boolean v;
    public static final int[] w = {11, 1, 3, 12, 14, 5, 7, 9};
    public static final int[] x = {0, 4, 8, 12, 16, 20, 24, 28};
    public static final int[] y = {-1, -16711936, -16776961, -16711681, -65536, -256, -65281};
    public static final int[] z = {32, 33, 34, 35, 36, 37, 38, 39, 40, 41, 225, 43, 44, 45, 46, 47, 48, 49, 50, 51, 52, 53, 54, 55, 56, 57, 58, 59, 60, 61, 62, 63, 64, 65, 66, 67, 68, 69, 70, 71, 72, 73, 74, 75, 76, 77, 78, 79, 80, 81, 82, 83, 84, 85, 86, 87, 88, 89, 90, 91, 233, 93, 237, 243, k.e.DEFAULT_SWIPE_ANIMATION_DURATION, 97, 98, 99, 100, 101, 102, 103, 104, 105, 106, 107, 108, 109, 110, 111, 112, 113, 114, 115, 116, 117, 118, 119, 120, 121, 122, 231, 247, Sdk.SDKError.Reason.INVALID_JSON_BID_PAYLOAD_VALUE, 241, 9632};
    public static final int[] A = {174, 176, PsExtractor.PRIVATE_STREAM_1, 191, 8482, Token.COMMENT, Token.GENEXPR, 9834, 224, 32, 232, 226, 234, 238, 244, 251};
    public static final int[] B = {193, 201, 211, Sdk.SDKError.Reason.MRAID_JS_DOES_NOT_EXIST_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_RETRY_AFTER_VALUE, 252, 8216, Token.DEBUGGER, 42, 39, 8212, 169, 8480, 8226, 8220, 8221, PsExtractor.AUDIO_STREAM, 194, ExtractException.ERR_LOGIN_REQUIRED_UPPER, 200, Sdk.SDKError.Reason.AD_CONSUMED_VALUE, Sdk.SDKError.Reason.AD_IS_LOADING_VALUE, 235, Sdk.SDKError.Reason.AD_ALREADY_FAILED_VALUE, Sdk.SDKError.Reason.PLACEMENT_AD_TYPE_MISMATCH_VALUE, 239, Sdk.SDKError.Reason.PLACEMENT_SLEEP_VALUE, Sdk.SDKError.Reason.AD_RESPONSE_TIMED_OUT_VALUE, 249, Sdk.SDKError.Reason.MRAID_JS_COPY_FAILED_VALUE, 171, 187};
    public static final int[] C = {195, 227, Sdk.SDKError.Reason.AD_IS_PLAYING_VALUE, Sdk.SDKError.Reason.AD_ALREADY_LOADED_VALUE, 236, Sdk.SDKError.Reason.AD_NOT_LOADED_VALUE, 242, Sdk.SDKError.Reason.INVALID_ADUNIT_BID_PAYLOAD_VALUE, 245, 123, 125, 92, 94, 95, 124, 126, 196, 228, Sdk.SDKError.Reason.INVALID_GZIP_BID_PAYLOAD_VALUE, 246, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Token.ARROW, Token.METHOD, 9474, 197, 229, Sdk.SDKError.Reason.AD_RESPONSE_INVALID_TEMPLATE_TYPE_VALUE, 248, 9484, 9488, 9492, 9496};
    public static final boolean[] D = {false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false, false, true, true, false, true, false, false, true, false, true, true, false, true, false, false, true, true, false, false, true, false, true, true, false};
    public final em5 g = new em5();
    public final ArrayList k = new ArrayList();
    public a l = new a(0, 4);
    public int u = 0;

    /* loaded from: classes2.dex */
    public static class a {
        public final List a = new ArrayList();
        public final List b = new ArrayList();
        public final StringBuilder c = new StringBuilder();
        public int d;
        public int e;
        public int f;
        public int g;
        public int h;

        /* renamed from: o.jj0$a$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static class C0534a {
            public final int a;
            public final boolean b;
            public int c;

            public C0534a(int i, boolean z, int i2) {
                this.a = i;
                this.b = z;
                this.c = i2;
            }
        }

        public a(int i, int i2) {
            j(i);
            m(i2);
        }

        public static void n(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3) {
            if (i3 == -1) {
                return;
            }
            spannableStringBuilder.setSpan(new ForegroundColorSpan(i3), i, i2, 33);
        }

        public static void o(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new StyleSpan(2), i, i2, 33);
        }

        public static void q(SpannableStringBuilder spannableStringBuilder, int i, int i2) {
            spannableStringBuilder.setSpan(new UnderlineSpan(), i, i2, 33);
        }

        public void e(char c) {
            this.c.append(c);
        }

        public void f() {
            int length = this.c.length();
            if (length > 0) {
                this.c.delete(length - 1, length);
                for (int size = this.a.size() - 1; size >= 0; size--) {
                    C0534a c0534a = (C0534a) this.a.get(size);
                    int i = c0534a.c;
                    if (i == length) {
                        c0534a.c = i - 1;
                    } else {
                        return;
                    }
                }
            }
        }

        public Cue g(int i) {
            float f;
            int i2;
            int i3;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            for (int i4 = 0; i4 < this.b.size(); i4++) {
                spannableStringBuilder.append((CharSequence) this.b.get(i4));
                spannableStringBuilder.append('\n');
            }
            spannableStringBuilder.append((CharSequence) h());
            if (spannableStringBuilder.length() == 0) {
                return null;
            }
            int i5 = this.e + this.f;
            int length = (32 - i5) - spannableStringBuilder.length();
            int i6 = i5 - length;
            if (i == Integer.MIN_VALUE) {
                if (this.g == 2 && (Math.abs(i6) < 3 || length < 0)) {
                    i = 1;
                } else if (this.g == 2 && i6 > 0) {
                    i = 2;
                } else {
                    i = 0;
                }
            }
            if (i != 1) {
                if (i == 2) {
                    i5 = 32 - length;
                }
                f = ((i5 / 32.0f) * 0.8f) + 0.1f;
            } else {
                f = 0.5f;
            }
            if (this.g != 1 && (i2 = this.d) <= 7) {
                i3 = 0;
            } else {
                i2 = this.d - 17;
                i3 = 2;
            }
            return new Cue(spannableStringBuilder, Layout.Alignment.ALIGN_NORMAL, i2, 1, i3, f, i, -3.4028235E38f);
        }

        public final SpannableString h() {
            int i;
            boolean z;
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(this.c);
            int length = spannableStringBuilder.length();
            int i2 = 0;
            int i3 = -1;
            int i4 = -1;
            int i5 = 0;
            int i6 = -1;
            int i7 = -1;
            boolean z2 = false;
            while (i2 < this.a.size()) {
                C0534a c0534a = (C0534a) this.a.get(i2);
                boolean z3 = c0534a.b;
                int i8 = c0534a.a;
                if (i8 != 8) {
                    if (i8 == 7) {
                        z = true;
                    } else {
                        z = false;
                    }
                    if (i8 != 7) {
                        i7 = jj0.y[i8];
                    }
                    z2 = z;
                }
                int i9 = c0534a.c;
                i2++;
                if (i2 < this.a.size()) {
                    i = ((C0534a) this.a.get(i2)).c;
                } else {
                    i = length;
                }
                if (i9 != i) {
                    if (i3 != -1 && !z3) {
                        q(spannableStringBuilder, i3, i9);
                        i3 = -1;
                    } else if (i3 == -1 && z3) {
                        i3 = i9;
                    }
                    if (i4 != -1 && !z2) {
                        o(spannableStringBuilder, i4, i9);
                        i4 = -1;
                    } else if (i4 == -1 && z2) {
                        i4 = i9;
                    }
                    if (i7 != i6) {
                        n(spannableStringBuilder, i5, i9, i6);
                        i6 = i7;
                        i5 = i9;
                    }
                }
            }
            if (i3 != -1 && i3 != length) {
                q(spannableStringBuilder, i3, length);
            }
            if (i4 != -1 && i4 != length) {
                o(spannableStringBuilder, i4, length);
            }
            if (i5 != length) {
                n(spannableStringBuilder, i5, length, i6);
            }
            return new SpannableString(spannableStringBuilder);
        }

        public boolean i() {
            if (this.a.isEmpty() && this.b.isEmpty() && this.c.length() == 0) {
                return true;
            }
            return false;
        }

        public void j(int i) {
            this.g = i;
            this.a.clear();
            this.b.clear();
            this.c.setLength(0);
            this.d = 15;
            this.e = 0;
            this.f = 0;
        }

        public void k() {
            this.b.add(h());
            this.c.setLength(0);
            this.a.clear();
            int min = Math.min(this.h, this.d);
            while (this.b.size() >= min) {
                this.b.remove(0);
            }
        }

        public void l(int i) {
            this.g = i;
        }

        public void m(int i) {
            this.h = i;
        }

        public void p(int i, boolean z) {
            this.a.add(new C0534a(i, z, this.c.length()));
        }
    }

    public jj0(String str, int i) {
        int i2;
        if (MimeTypes.APPLICATION_MP4CEA608.equals(str)) {
            i2 = 2;
        } else {
            i2 = 3;
        }
        this.h = i2;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        ga4.i("Cea608Decoder", "Invalid channel. Defaulting to CC1.");
                        this.j = 0;
                        this.i = 0;
                    } else {
                        this.j = 1;
                        this.i = 1;
                    }
                } else {
                    this.j = 0;
                    this.i = 1;
                }
            } else {
                this.j = 1;
                this.i = 0;
            }
        } else {
            this.j = 0;
            this.i = 0;
        }
        G(0);
        F();
        this.v = true;
    }

    public static boolean A(byte b) {
        if ((b & 247) == 20) {
            return true;
        }
        return false;
    }

    public static boolean B(byte b, byte b2) {
        if ((b & 247) == 17 && (b2 & 240) == 48) {
            return true;
        }
        return false;
    }

    public static boolean C(byte b, byte b2) {
        if ((b & 247) == 23 && b2 >= 33 && b2 <= 35) {
            return true;
        }
        return false;
    }

    public static boolean D(byte b) {
        if (1 <= b && b <= 15) {
            return true;
        }
        return false;
    }

    public static char j(byte b) {
        return (char) z[(b & Byte.MAX_VALUE) - 32];
    }

    public static int k(byte b) {
        return (b >> 3) & 1;
    }

    public static char m(byte b) {
        return (char) B[b & 31];
    }

    public static char n(byte b) {
        return (char) C[b & 31];
    }

    public static char o(byte b, byte b2) {
        if ((b & 1) == 0) {
            return m(b2);
        }
        return n(b2);
    }

    public static char p(byte b) {
        return (char) A[b & 15];
    }

    public static boolean t(byte b) {
        if ((b & 224) == 0) {
            return true;
        }
        return false;
    }

    public static boolean u(byte b, byte b2) {
        if ((b & 246) == 18 && (b2 & 224) == 32) {
            return true;
        }
        return false;
    }

    public static boolean v(byte b, byte b2) {
        if ((b & 247) == 17 && (b2 & 240) == 32) {
            return true;
        }
        return false;
    }

    public static boolean w(byte b, byte b2) {
        if ((b & 246) == 20 && (b2 & 240) == 32) {
            return true;
        }
        return false;
    }

    public static boolean x(byte b, byte b2) {
        if ((b & 240) == 16 && (b2 & 192) == 64) {
            return true;
        }
        return false;
    }

    public static boolean y(byte b) {
        if ((b & 240) == 16) {
            return true;
        }
        return false;
    }

    public final void E(byte b, byte b2) {
        if (D(b)) {
            this.v = false;
        } else if (A(b)) {
            if (b2 != 32 && b2 != 47) {
                switch (b2) {
                    case 37:
                    case 38:
                    case 39:
                        break;
                    default:
                        switch (b2) {
                            case 41:
                                break;
                            case 42:
                            case 43:
                                this.v = false;
                                return;
                            default:
                                return;
                        }
                }
            }
            this.v = true;
        }
    }

    public final void F() {
        this.l.j(this.f585o);
        this.k.clear();
        this.k.add(this.l);
    }

    public final void G(int i) {
        int i2 = this.f585o;
        if (i2 == i) {
            return;
        }
        this.f585o = i;
        if (i == 3) {
            for (int i3 = 0; i3 < this.k.size(); i3++) {
                ((a) this.k.get(i3)).l(i);
            }
            return;
        }
        F();
        if (i2 == 3 || i == 1 || i == 0) {
            this.m = Collections.emptyList();
        }
    }

    public final void H(int i) {
        this.p = i;
        this.l.m(i);
    }

    public final boolean I(byte b) {
        if (t(b)) {
            this.u = k(b);
        }
        if (this.u == this.j) {
            return true;
        }
        return false;
    }

    @Override // o.nj0
    public es7 a() {
        List list = this.m;
        this.n = list;
        return new oj0(list);
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x006a A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0013 A[SYNTHETIC] */
    @Override // o.nj0
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void b(o.ks7 r10) {
        /*
            Method dump skipped, instructions count: 258
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.jj0.b(o.ks7):void");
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
        if (this.m != this.n) {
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
        this.m = null;
        this.n = null;
        G(0);
        H(4);
        F();
        this.q = false;
        this.r = false;
        this.s = (byte) 0;
        this.t = (byte) 0;
        this.u = 0;
        this.v = true;
    }

    public final List l() {
        int size = this.k.size();
        ArrayList arrayList = new ArrayList(size);
        int i = 2;
        for (int i2 = 0; i2 < size; i2++) {
            Cue g = ((a) this.k.get(i2)).g(Integer.MIN_VALUE);
            arrayList.add(g);
            if (g != null) {
                i = Math.min(i, g.h);
            }
        }
        ArrayList arrayList2 = new ArrayList(size);
        for (int i3 = 0; i3 < size; i3++) {
            Cue cue = (Cue) arrayList.get(i3);
            if (cue != null) {
                if (cue.h != i) {
                    cue = ((a) this.k.get(i3)).g(i);
                }
                arrayList2.add(cue);
            }
        }
        return arrayList2;
    }

    public final void q(byte b) {
        boolean z2;
        this.l.e(' ');
        if ((b & 1) == 1) {
            z2 = true;
        } else {
            z2 = false;
        }
        this.l.p((b >> 1) & 7, z2);
    }

    public final void r(byte b) {
        if (b != 32) {
            if (b != 41) {
                switch (b) {
                    case 37:
                        G(1);
                        H(2);
                        return;
                    case 38:
                        G(1);
                        H(3);
                        return;
                    case 39:
                        G(1);
                        H(4);
                        return;
                    default:
                        int i = this.f585o;
                        if (i == 0) {
                            return;
                        }
                        if (b != 33) {
                            switch (b) {
                                case 44:
                                    this.m = Collections.emptyList();
                                    int i2 = this.f585o;
                                    if (i2 == 1 || i2 == 3) {
                                        F();
                                        return;
                                    }
                                    return;
                                case 45:
                                    if (i == 1 && !this.l.i()) {
                                        this.l.k();
                                        return;
                                    }
                                    return;
                                case 46:
                                    F();
                                    return;
                                case 47:
                                    this.m = l();
                                    F();
                                    return;
                                default:
                                    return;
                            }
                        }
                        this.l.f();
                        return;
                }
            }
            G(3);
            return;
        }
        G(2);
    }

    public final void s(byte b, byte b2) {
        boolean z2;
        int i;
        int i2 = w[b & 7];
        if ((b2 & 32) != 0) {
            i2++;
        }
        if (i2 != this.l.d) {
            if (this.f585o != 1 && !this.l.i()) {
                a aVar = new a(this.f585o, this.p);
                this.l = aVar;
                this.k.add(aVar);
            }
            this.l.d = i2;
        }
        boolean z3 = false;
        if ((b2 & 16) == 16) {
            z2 = true;
        } else {
            z2 = false;
        }
        if ((b2 & 1) == 1) {
            z3 = true;
        }
        int i3 = (b2 >> 1) & 7;
        a aVar2 = this.l;
        if (z2) {
            i = 8;
        } else {
            i = i3;
        }
        aVar2.p(i, z3);
        if (z2) {
            this.l.e = x[i3];
        }
    }

    @Override // o.nj0, o.hs7
    public /* bridge */ /* synthetic */ void setPositionUs(long j) {
        super.setPositionUs(j);
    }

    public final boolean z(boolean z2, byte b, byte b2) {
        if (z2 && y(b)) {
            if (this.r && this.s == b && this.t == b2) {
                this.r = false;
                return true;
            }
            this.r = true;
            this.s = b;
            this.t = b2;
        } else {
            this.r = false;
        }
        return false;
    }

    @Override // o.nj0, o.ke1
    public void release() {
    }
}
