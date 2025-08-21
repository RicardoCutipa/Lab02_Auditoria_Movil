package o;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.layer.Layer;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class yz7 extends com.airbnb.lottie.model.layer.a {
    public final StringBuilder D;
    public final RectF E;
    public final Matrix F;
    public final Paint G;
    public final Paint H;
    public final Map I;
    public final gc4 J;
    public final xz7 K;
    public final LottieDrawable L;
    public final pc4 M;
    public u40 N;
    public u40 O;
    public u40 P;
    public u40 Q;
    public u40 R;
    public u40 S;
    public u40 T;
    public u40 U;
    public u40 V;
    public u40 W;

    /* loaded from: classes.dex */
    public class a extends Paint {
        public a(int i) {
            super(i);
            setStyle(Paint.Style.FILL);
        }
    }

    /* loaded from: classes.dex */
    public class b extends Paint {
        public b(int i) {
            super(i);
            setStyle(Paint.Style.STROKE);
        }
    }

    /* loaded from: classes.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[DocumentData.Justification.values().length];
            a = iArr;
            try {
                iArr[DocumentData.Justification.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[DocumentData.Justification.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[DocumentData.Justification.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public yz7(LottieDrawable lottieDrawable, Layer layer) {
        super(lottieDrawable, layer);
        gi giVar;
        gi giVar2;
        fi fiVar;
        fi fiVar2;
        this.D = new StringBuilder(2);
        this.E = new RectF();
        this.F = new Matrix();
        this.G = new a(1);
        this.H = new b(1);
        this.I = new HashMap();
        this.J = new gc4();
        this.L = lottieDrawable;
        this.M = layer.b();
        xz7 a2 = layer.s().a();
        this.K = a2;
        a2.a(this);
        i(a2);
        qi t = layer.t();
        if (t != null && (fiVar2 = t.a) != null) {
            u40 a3 = fiVar2.a();
            this.N = a3;
            a3.a(this);
            i(this.N);
        }
        if (t != null && (fiVar = t.b) != null) {
            u40 a4 = fiVar.a();
            this.P = a4;
            a4.a(this);
            i(this.P);
        }
        if (t != null && (giVar2 = t.c) != null) {
            u40 a5 = giVar2.a();
            this.R = a5;
            a5.a(this);
            i(this.R);
        }
        if (t != null && (giVar = t.d) != null) {
            u40 a6 = giVar.a();
            this.T = a6;
            a6.a(this);
            i(this.T);
        }
    }

    public final void P(DocumentData.Justification justification, Canvas canvas, float f) {
        int i = c.a[justification.ordinal()];
        if (i != 2) {
            if (i == 3) {
                canvas.translate((-f) / 2.0f, 0.0f);
                return;
            }
            return;
        }
        canvas.translate(-f, 0.0f);
    }

    public final String Q(String str, int i) {
        int codePointAt = str.codePointAt(i);
        int charCount = Character.charCount(codePointAt) + i;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!d0(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j = codePointAt;
        if (this.J.e(j)) {
            return (String) this.J.g(j);
        }
        this.D.setLength(0);
        while (i < charCount) {
            int codePointAt3 = str.codePointAt(i);
            this.D.appendCodePoint(codePointAt3);
            i += Character.charCount(codePointAt3);
        }
        String sb = this.D.toString();
        this.J.l(j, sb);
        return sb;
    }

    public final void R(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    public final void S(bp2 bp2Var, Matrix matrix, float f, DocumentData documentData, Canvas canvas) {
        List Z = Z(bp2Var);
        for (int i = 0; i < Z.size(); i++) {
            Path z = ((q31) Z.get(i)).z();
            z.computeBounds(this.E, false);
            this.F.set(matrix);
            this.F.preTranslate(0.0f, (-documentData.g) * zi8.e());
            this.F.preScale(f, f);
            z.transform(this.F);
            if (documentData.k) {
                V(z, this.G, canvas);
                V(z, this.H, canvas);
            } else {
                V(z, this.H, canvas);
                V(z, this.G, canvas);
            }
        }
    }

    public final void T(String str, DocumentData documentData, Canvas canvas) {
        if (documentData.k) {
            R(str, this.G, canvas);
            R(str, this.H, canvas);
            return;
        }
        R(str, this.H, canvas);
        R(str, this.G, canvas);
    }

    public final void U(String str, DocumentData documentData, Canvas canvas, float f) {
        int i = 0;
        while (i < str.length()) {
            String Q = Q(str, i);
            i += Q.length();
            T(Q, documentData, canvas);
            canvas.translate(this.G.measureText(Q) + f, 0.0f);
        }
    }

    public final void V(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    public final void W(String str, DocumentData documentData, Matrix matrix, yo2 yo2Var, Canvas canvas, float f, float f2) {
        float floatValue;
        for (int i = 0; i < str.length(); i++) {
            bp2 bp2Var = (bp2) this.M.c().g(bp2.c(str.charAt(i), yo2Var.a(), yo2Var.c()));
            if (bp2Var != null) {
                S(bp2Var, matrix, f2, documentData, canvas);
                float b2 = ((float) bp2Var.b()) * f2 * zi8.e() * f;
                float f3 = documentData.e / 10.0f;
                u40 u40Var = this.U;
                if (u40Var != null) {
                    floatValue = ((Float) u40Var.h()).floatValue();
                } else {
                    u40 u40Var2 = this.T;
                    if (u40Var2 != null) {
                        floatValue = ((Float) u40Var2.h()).floatValue();
                    }
                    canvas.translate(b2 + (f3 * f), 0.0f);
                }
                f3 += floatValue;
                canvas.translate(b2 + (f3 * f), 0.0f);
            }
        }
    }

    public final void X(DocumentData documentData, Matrix matrix, yo2 yo2Var, Canvas canvas) {
        float f;
        u40 u40Var = this.V;
        if (u40Var != null) {
            f = ((Float) u40Var.h()).floatValue();
        } else {
            f = documentData.c;
        }
        float f2 = f / 100.0f;
        float g = zi8.g(matrix);
        String str = documentData.a;
        float e = documentData.f * zi8.e();
        List b0 = b0(str);
        int size = b0.size();
        for (int i = 0; i < size; i++) {
            String str2 = (String) b0.get(i);
            float a0 = a0(str2, yo2Var, f2, g);
            canvas.save();
            P(documentData.d, canvas, a0);
            canvas.translate(0.0f, (i * e) - (((size - 1) * e) / 2.0f));
            W(str2, documentData, matrix, yo2Var, canvas, g, f2);
            canvas.restore();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0093 A[LOOP:0: B:20:0x0091->B:21:0x0093, LOOP_END] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void Y(com.airbnb.lottie.model.DocumentData r8, o.yo2 r9, android.graphics.Canvas r10) {
        /*
            r7 = this;
            android.graphics.Typeface r9 = r7.c0(r9)
            if (r9 != 0) goto L7
            return
        L7:
            java.lang.String r0 = r8.a
            com.airbnb.lottie.LottieDrawable r1 = r7.L
            o.kz7 r1 = r1.Z()
            if (r1 == 0) goto L19
            java.lang.String r2 = r7.getName()
            java.lang.String r0 = r1.c(r2, r0)
        L19:
            android.graphics.Paint r1 = r7.G
            r1.setTypeface(r9)
            o.u40 r9 = r7.V
            if (r9 == 0) goto L2d
            java.lang.Object r9 = r9.h()
            java.lang.Float r9 = (java.lang.Float) r9
            float r9 = r9.floatValue()
            goto L2f
        L2d:
            float r9 = r8.c
        L2f:
            android.graphics.Paint r1 = r7.G
            float r2 = o.zi8.e()
            float r2 = r2 * r9
            r1.setTextSize(r2)
            android.graphics.Paint r1 = r7.H
            android.graphics.Paint r2 = r7.G
            android.graphics.Typeface r2 = r2.getTypeface()
            r1.setTypeface(r2)
            android.graphics.Paint r1 = r7.H
            android.graphics.Paint r2 = r7.G
            float r2 = r2.getTextSize()
            r1.setTextSize(r2)
            float r1 = r8.f
            float r2 = o.zi8.e()
            float r1 = r1 * r2
            int r2 = r8.e
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            o.u40 r3 = r7.U
            if (r3 == 0) goto L6e
            java.lang.Object r3 = r3.h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L6c:
            float r2 = r2 + r3
            goto L7d
        L6e:
            o.u40 r3 = r7.T
            if (r3 == 0) goto L7d
            java.lang.Object r3 = r3.h()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L6c
        L7d:
            float r3 = o.zi8.e()
            float r2 = r2 * r3
            float r2 = r2 * r9
            r9 = 1120403456(0x42c80000, float:100.0)
            float r2 = r2 / r9
            java.util.List r9 = r7.b0(r0)
            int r0 = r9.size()
            r3 = 0
        L91:
            if (r3 >= r0) goto Lca
            java.lang.Object r4 = r9.get(r3)
            java.lang.String r4 = (java.lang.String) r4
            android.graphics.Paint r5 = r7.H
            float r5 = r5.measureText(r4)
            int r6 = r4.length()
            int r6 = r6 + (-1)
            float r6 = (float) r6
            float r6 = r6 * r2
            float r5 = r5 + r6
            r10.save()
            com.airbnb.lottie.model.DocumentData$Justification r6 = r8.d
            r7.P(r6, r10, r5)
            int r5 = r0 + (-1)
            float r5 = (float) r5
            float r5 = r5 * r1
            r6 = 1073741824(0x40000000, float:2.0)
            float r5 = r5 / r6
            float r6 = (float) r3
            float r6 = r6 * r1
            float r6 = r6 - r5
            r5 = 0
            r10.translate(r5, r6)
            r7.U(r4, r8, r10, r2)
            r10.restore()
            int r3 = r3 + 1
            goto L91
        Lca:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.yz7.Y(com.airbnb.lottie.model.DocumentData, o.yo2, android.graphics.Canvas):void");
    }

    public final List Z(bp2 bp2Var) {
        if (this.I.containsKey(bp2Var)) {
            return (List) this.I.get(bp2Var);
        }
        List a2 = bp2Var.a();
        int size = a2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new q31(this.L, this, (k67) a2.get(i)));
        }
        this.I.put(bp2Var, arrayList);
        return arrayList;
    }

    public final float a0(String str, yo2 yo2Var, float f, float f2) {
        float f3 = 0.0f;
        for (int i = 0; i < str.length(); i++) {
            bp2 bp2Var = (bp2) this.M.c().g(bp2.c(str.charAt(i), yo2Var.a(), yo2Var.c()));
            if (bp2Var != null) {
                f3 = (float) (f3 + (bp2Var.b() * f * zi8.e() * f2));
            }
        }
        return f3;
    }

    public final List b0(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
    }

    public final Typeface c0(yo2 yo2Var) {
        Typeface typeface;
        u40 u40Var = this.W;
        if (u40Var != null && (typeface = (Typeface) u40Var.h()) != null) {
            return typeface;
        }
        Typeface a0 = this.L.a0(yo2Var.a(), yo2Var.c());
        if (a0 != null) {
            return a0;
        }
        return yo2Var.d();
    }

    @Override // com.airbnb.lottie.model.layer.a, o.hy3
    public void d(Object obj, be4 be4Var) {
        super.d(obj, be4Var);
        if (obj == wd4.a) {
            u40 u40Var = this.O;
            if (u40Var != null) {
                H(u40Var);
            }
            if (be4Var == null) {
                this.O = null;
                return;
            }
            xj8 xj8Var = new xj8(be4Var);
            this.O = xj8Var;
            xj8Var.a(this);
            i(this.O);
        } else if (obj == wd4.b) {
            u40 u40Var2 = this.Q;
            if (u40Var2 != null) {
                H(u40Var2);
            }
            if (be4Var == null) {
                this.Q = null;
                return;
            }
            xj8 xj8Var2 = new xj8(be4Var);
            this.Q = xj8Var2;
            xj8Var2.a(this);
            i(this.Q);
        } else if (obj == wd4.s) {
            u40 u40Var3 = this.S;
            if (u40Var3 != null) {
                H(u40Var3);
            }
            if (be4Var == null) {
                this.S = null;
                return;
            }
            xj8 xj8Var3 = new xj8(be4Var);
            this.S = xj8Var3;
            xj8Var3.a(this);
            i(this.S);
        } else if (obj == wd4.t) {
            u40 u40Var4 = this.U;
            if (u40Var4 != null) {
                H(u40Var4);
            }
            if (be4Var == null) {
                this.U = null;
                return;
            }
            xj8 xj8Var4 = new xj8(be4Var);
            this.U = xj8Var4;
            xj8Var4.a(this);
            i(this.U);
        } else if (obj == wd4.F) {
            u40 u40Var5 = this.V;
            if (u40Var5 != null) {
                H(u40Var5);
            }
            if (be4Var == null) {
                this.V = null;
                return;
            }
            xj8 xj8Var5 = new xj8(be4Var);
            this.V = xj8Var5;
            xj8Var5.a(this);
            i(this.V);
        } else if (obj == wd4.M) {
            u40 u40Var6 = this.W;
            if (u40Var6 != null) {
                H(u40Var6);
            }
            if (be4Var == null) {
                this.W = null;
                return;
            }
            xj8 xj8Var6 = new xj8(be4Var);
            this.W = xj8Var6;
            xj8Var6.a(this);
            i(this.W);
        } else if (obj == wd4.O) {
            this.K.q(be4Var);
        }
    }

    public final boolean d0(int i) {
        if (Character.getType(i) != 16 && Character.getType(i) != 27 && Character.getType(i) != 6 && Character.getType(i) != 28 && Character.getType(i) != 8 && Character.getType(i) != 19) {
            return false;
        }
        return true;
    }

    @Override // com.airbnb.lottie.model.layer.a, o.kx1
    public void f(RectF rectF, Matrix matrix, boolean z) {
        super.f(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.M.b().width(), this.M.b().height());
    }

    @Override // com.airbnb.lottie.model.layer.a
    public void t(Canvas canvas, Matrix matrix, int i) {
        int intValue;
        canvas.save();
        if (!this.L.e1()) {
            canvas.concat(matrix);
        }
        DocumentData documentData = (DocumentData) this.K.h();
        yo2 yo2Var = (yo2) this.M.g().get(documentData.b);
        if (yo2Var == null) {
            canvas.restore();
            return;
        }
        u40 u40Var = this.O;
        if (u40Var != null) {
            this.G.setColor(((Integer) u40Var.h()).intValue());
        } else {
            u40 u40Var2 = this.N;
            if (u40Var2 != null) {
                this.G.setColor(((Integer) u40Var2.h()).intValue());
            } else {
                this.G.setColor(documentData.h);
            }
        }
        u40 u40Var3 = this.Q;
        if (u40Var3 != null) {
            this.H.setColor(((Integer) u40Var3.h()).intValue());
        } else {
            u40 u40Var4 = this.P;
            if (u40Var4 != null) {
                this.H.setColor(((Integer) u40Var4.h()).intValue());
            } else {
                this.H.setColor(documentData.i);
            }
        }
        if (this.x.h() == null) {
            intValue = 100;
        } else {
            intValue = ((Integer) this.x.h().h()).intValue();
        }
        int i2 = (intValue * 255) / 100;
        this.G.setAlpha(i2);
        this.H.setAlpha(i2);
        u40 u40Var5 = this.S;
        if (u40Var5 != null) {
            this.H.setStrokeWidth(((Float) u40Var5.h()).floatValue());
        } else {
            u40 u40Var6 = this.R;
            if (u40Var6 != null) {
                this.H.setStrokeWidth(((Float) u40Var6.h()).floatValue());
            } else {
                this.H.setStrokeWidth(documentData.j * zi8.e() * zi8.g(matrix));
            }
        }
        if (this.L.e1()) {
            X(documentData, matrix, yo2Var, canvas);
        } else {
            Y(documentData, yo2Var, canvas);
        }
        canvas.restore();
    }
}
