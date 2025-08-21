package o;

import android.text.SpannableStringBuilder;
import android.text.style.ForegroundColorSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.nio.charset.Charset;
import java.util.List;
/* loaded from: classes2.dex */
public final class ga8 extends sb7 {

    /* renamed from: o  reason: collision with root package name */
    public final em5 f564o;
    public boolean p;
    public int q;
    public int r;
    public String s;
    public float t;
    public int u;

    public ga8(List list) {
        super("Tx3gDecoder");
        this.f564o = new em5();
        String str = C.SANS_SERIF_NAME;
        if (list != null && list.size() == 1 && (((byte[]) list.get(0)).length == 48 || ((byte[]) list.get(0)).length == 53)) {
            byte[] bArr = (byte[]) list.get(0);
            this.q = bArr[24];
            this.r = ((bArr[26] & 255) << 24) | ((bArr[27] & 255) << 16) | ((bArr[28] & 255) << 8) | (bArr[29] & 255);
            this.s = "Serif".equals(ni8.C(bArr, 43, bArr.length - 43)) ? C.SERIF_NAME : str;
            int i = bArr[25] * 20;
            this.u = i;
            boolean z = (bArr[0] & 32) != 0;
            this.p = z;
            if (z) {
                float f = ((bArr[11] & 255) | ((bArr[10] & 255) << 8)) / i;
                this.t = f;
                this.t = ni8.q(f, 0.0f, 0.95f);
                return;
            }
            this.t = 0.85f;
            return;
        }
        this.q = 0;
        this.r = -1;
        this.s = C.SANS_SERIF_NAME;
        this.p = false;
        this.t = 0.85f;
    }

    public static void A(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        boolean z;
        boolean z2;
        if (i != i2) {
            int i6 = i5 | 33;
            boolean z3 = true;
            if ((i & 1) != 0) {
                z = true;
            } else {
                z = false;
            }
            if ((i & 2) != 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (z) {
                if (z2) {
                    spannableStringBuilder.setSpan(new StyleSpan(3), i3, i4, i6);
                } else {
                    spannableStringBuilder.setSpan(new StyleSpan(1), i3, i4, i6);
                }
            } else if (z2) {
                spannableStringBuilder.setSpan(new StyleSpan(2), i3, i4, i6);
            }
            if ((i & 4) == 0) {
                z3 = false;
            }
            if (z3) {
                spannableStringBuilder.setSpan(new UnderlineSpan(), i3, i4, i6);
            }
            if (!z3 && !z && !z2) {
                spannableStringBuilder.setSpan(new StyleSpan(0), i3, i4, i6);
            }
        }
    }

    public static void B(SpannableStringBuilder spannableStringBuilder, String str, String str2, int i, int i2, int i3) {
        if (str != str2) {
            spannableStringBuilder.setSpan(new TypefaceSpan(str), i, i2, i3 | 33);
        }
    }

    public static String C(em5 em5Var) {
        boolean z;
        char e;
        if (em5Var.a() >= 2) {
            z = true;
        } else {
            z = false;
        }
        y(z);
        int F = em5Var.F();
        if (F == 0) {
            return "";
        }
        if (em5Var.a() >= 2 && ((e = em5Var.e()) == 65279 || e == 65534)) {
            return em5Var.x(F, Charset.forName(C.UTF16_NAME));
        }
        return em5Var.x(F, Charset.forName("UTF-8"));
    }

    public static void y(boolean z) {
        if (z) {
            return;
        }
        throw new SubtitleDecoderException("Unexpected subtitle format.");
    }

    public static void z(SpannableStringBuilder spannableStringBuilder, int i, int i2, int i3, int i4, int i5) {
        if (i != i2) {
            spannableStringBuilder.setSpan(new ForegroundColorSpan((i >>> 8) | ((i & 255) << 24)), i3, i4, i5 | 33);
        }
    }

    @Override // o.sb7
    public es7 v(byte[] bArr, int i, boolean z) {
        this.f564o.K(bArr, i);
        String C = C(this.f564o);
        if (C.isEmpty()) {
            return ha8.b;
        }
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(C);
        A(spannableStringBuilder, this.q, 0, 0, spannableStringBuilder.length(), 16711680);
        z(spannableStringBuilder, this.r, -1, 0, spannableStringBuilder.length(), 16711680);
        B(spannableStringBuilder, this.s, C.SANS_SERIF_NAME, 0, spannableStringBuilder.length(), 16711680);
        float f = this.t;
        while (this.f564o.a() >= 8) {
            int c = this.f564o.c();
            int k = this.f564o.k();
            int k2 = this.f564o.k();
            boolean z2 = false;
            boolean z3 = true;
            if (k2 == 1937013100) {
                if (this.f564o.a() < 2) {
                    z3 = false;
                }
                y(z3);
                int F = this.f564o.F();
                for (int i2 = 0; i2 < F; i2++) {
                    x(this.f564o, spannableStringBuilder);
                }
            } else if (k2 == 1952608120 && this.p) {
                if (this.f564o.a() >= 2) {
                    z2 = true;
                }
                y(z2);
                f = ni8.q(this.f564o.F() / this.u, 0.0f, 0.95f);
            }
            this.f564o.M(c + k);
        }
        return new ha8(new Cue(spannableStringBuilder, null, f, 0, 0, -3.4028235E38f, Integer.MIN_VALUE, -3.4028235E38f));
    }

    public final void x(em5 em5Var, SpannableStringBuilder spannableStringBuilder) {
        boolean z;
        if (em5Var.a() >= 12) {
            z = true;
        } else {
            z = false;
        }
        y(z);
        int F = em5Var.F();
        int F2 = em5Var.F();
        em5Var.N(2);
        int z2 = em5Var.z();
        em5Var.N(1);
        int k = em5Var.k();
        A(spannableStringBuilder, z2, this.q, F, F2, 0);
        z(spannableStringBuilder, k, this.r, F, F2, 0);
    }
}
