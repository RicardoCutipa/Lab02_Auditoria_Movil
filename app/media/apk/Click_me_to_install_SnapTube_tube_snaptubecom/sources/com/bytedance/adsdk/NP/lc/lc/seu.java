package com.bytedance.adsdk.NP.lc.lc;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.util.LongSparseArray;
import com.bytedance.adsdk.NP.EW.NP.Jjt;
import com.bytedance.adsdk.NP.lc.EW.YB;
import com.bytedance.adsdk.NP.lc.NP;
import com.bytedance.adsdk.NP.lc.NP.Mw;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class seu extends com.bytedance.adsdk.NP.lc.lc.EW {
    private final Paint AJB;
    private final Jjt Jjt;
    private final com.bytedance.adsdk.NP.seu Mw;
    private final com.bytedance.adsdk.NP.oIF PS;
    private com.bytedance.adsdk.NP.EW.NP.EW<Typeface, Typeface> PVN;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> Ps;
    private com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> UtC;
    private final List<EW> Wd;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> XiW;
    private final Paint YB;
    private final RectF dZO;
    private final LongSparseArray<String> dms;
    private com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> du;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> fH;
    private com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> fg;
    private final StringBuilder oIF;
    private com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> phC;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> rHn;
    private com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> rkJ;
    private final Matrix seu;
    private final Map<com.bytedance.adsdk.NP.lc.Zd, List<com.bytedance.adsdk.NP.EW.EW.Zd>> ypP;

    /* renamed from: com.bytedance.adsdk.NP.lc.lc.seu$3  reason: invalid class name */
    /* loaded from: classes.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] EW;

        static {
            int[] iArr = new int[NP.EW.values().length];
            EW = iArr;
            try {
                iArr[NP.EW.LEFT_ALIGN.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                EW[NP.EW.RIGHT_ALIGN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                EW[NP.EW.CENTER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    /* loaded from: classes.dex */
    public static class EW {
        private String EW;
        private float NP;

        private EW() {
            this.EW = "";
            this.NP = 0.0f;
        }

        public void EW(String str, float f) {
            this.EW = str;
            this.NP = f;
        }
    }

    public seu(com.bytedance.adsdk.NP.seu seuVar, oA oAVar) {
        super(seuVar, oAVar);
        com.bytedance.adsdk.NP.lc.EW.NP np;
        com.bytedance.adsdk.NP.lc.EW.NP np2;
        com.bytedance.adsdk.NP.lc.EW.EW ew;
        com.bytedance.adsdk.NP.lc.EW.EW ew2;
        this.oIF = new StringBuilder(2);
        this.dZO = new RectF();
        this.seu = new Matrix();
        this.AJB = new Paint(1) { // from class: com.bytedance.adsdk.NP.lc.lc.seu.1
            {
                setStyle(Paint.Style.FILL);
            }
        };
        this.YB = new Paint(1) { // from class: com.bytedance.adsdk.NP.lc.lc.seu.2
            {
                setStyle(Paint.Style.STROKE);
            }
        };
        this.ypP = new HashMap();
        this.dms = new LongSparseArray<>();
        this.Wd = new ArrayList();
        this.Mw = seuVar;
        this.PS = oAVar.EW();
        Jjt EW2 = oAVar.du().EW();
        this.Jjt = EW2;
        EW2.EW(this);
        EW(EW2);
        YB fg = oAVar.fg();
        if (fg != null && (ew2 = fg.EW) != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> EW3 = ew2.EW();
            this.UtC = EW3;
            EW3.EW(this);
            EW(this.UtC);
        }
        if (fg != null && (ew = fg.NP) != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> EW4 = ew.EW();
            this.fg = EW4;
            EW4.EW(this);
            EW(this.fg);
        }
        if (fg != null && (np2 = fg.lc) != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW5 = np2.EW();
            this.Ps = EW5;
            EW5.EW(this);
            EW(this.Ps);
        }
        if (fg != null && (np = fg.Zd) != null) {
            com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> EW6 = np.EW();
            this.fH = EW6;
            EW6.EW(this);
            EW(this.fH);
        }
    }

    private boolean lc(int i) {
        if (Character.getType(i) != 16 && Character.getType(i) != 27 && Character.getType(i) != 6 && Character.getType(i) != 28 && Character.getType(i) != 8 && Character.getType(i) != 19) {
            return false;
        }
        return true;
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW, com.bytedance.adsdk.NP.EW.EW.oA
    public void EW(RectF rectF, Matrix matrix, boolean z) {
        super.EW(rectF, matrix, z);
        rectF.set(0.0f, 0.0f, this.PS.Zd().width(), this.PS.Zd().height());
    }

    @Override // com.bytedance.adsdk.NP.lc.lc.EW
    public void NP(Canvas canvas, Matrix matrix, int i) {
        super.NP(canvas, matrix, i);
        com.bytedance.adsdk.NP.lc.NP oIF = this.Jjt.oIF();
        com.bytedance.adsdk.NP.lc.lc lcVar = this.PS.Jjt().get(oIF.NP);
        if (lcVar == null) {
            return;
        }
        canvas.save();
        canvas.concat(matrix);
        EW(oIF, matrix);
        if (this.Mw.rHn()) {
            EW(oIF, matrix, lcVar, canvas);
        } else {
            EW(oIF, lcVar, canvas);
        }
        canvas.restore();
    }

    private void EW(com.bytedance.adsdk.NP.lc.NP np, Matrix matrix) {
        com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew = this.du;
        if (ew != null) {
            this.AJB.setColor(ew.oIF().intValue());
        } else {
            com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew2 = this.UtC;
            if (ew2 != null) {
                this.AJB.setColor(ew2.oIF().intValue());
            } else {
                this.AJB.setColor(np.dZO);
            }
        }
        com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew3 = this.phC;
        if (ew3 != null) {
            this.YB.setColor(ew3.oIF().intValue());
        } else {
            com.bytedance.adsdk.NP.EW.NP.EW<Integer, Integer> ew4 = this.fg;
            if (ew4 != null) {
                this.YB.setColor(ew4.oIF().intValue());
            } else {
                this.YB.setColor(np.seu);
            }
        }
        int intValue = ((this.Zd.EW() == null ? 100 : this.Zd.EW().oIF().intValue()) * 255) / 100;
        this.AJB.setAlpha(intValue);
        this.YB.setAlpha(intValue);
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> ew5 = this.rHn;
        if (ew5 != null) {
            this.YB.setStrokeWidth(ew5.oIF().floatValue());
            return;
        }
        com.bytedance.adsdk.NP.EW.NP.EW<Float, Float> ew6 = this.Ps;
        if (ew6 != null) {
            this.YB.setStrokeWidth(ew6.oIF().floatValue());
        } else {
            this.YB.setStrokeWidth(np.AJB * com.bytedance.adsdk.NP.bTk.bTk.EW());
        }
    }

    private EW NP(int i) {
        for (int size = this.Wd.size(); size < i; size++) {
            this.Wd.add(new EW());
        }
        return this.Wd.get(i - 1);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0053  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(com.bytedance.adsdk.NP.lc.NP r21, android.graphics.Matrix r22, com.bytedance.adsdk.NP.lc.lc r23, android.graphics.Canvas r24) {
        /*
            r20 = this;
            r8 = r20
            r9 = r21
            com.bytedance.adsdk.NP.EW.NP.EW<java.lang.Float, java.lang.Float> r0 = r8.XiW
            if (r0 == 0) goto L13
            java.lang.Object r0 = r0.oIF()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L15
        L13:
            float r0 = r9.lc
        L15:
            r1 = 1120403456(0x42c80000, float:100.0)
            float r10 = r0 / r1
            float r11 = com.bytedance.adsdk.NP.bTk.bTk.EW(r22)
            java.lang.String r0 = r9.EW
            java.util.List r12 = r8.EW(r0)
            int r13 = r12.size()
            int r0 = r9.oA
            float r0 = (float) r0
            r1 = 1092616192(0x41200000, float:10.0)
            float r0 = r0 / r1
            com.bytedance.adsdk.NP.EW.NP.EW<java.lang.Float, java.lang.Float> r1 = r8.rkJ
            if (r1 == 0) goto L3e
            java.lang.Object r1 = r1.oIF()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
        L3b:
            float r0 = r0 + r1
        L3c:
            r14 = r0
            goto L4d
        L3e:
            com.bytedance.adsdk.NP.EW.NP.EW<java.lang.Float, java.lang.Float> r1 = r8.fH
            if (r1 == 0) goto L3c
            java.lang.Object r1 = r1.oIF()
            java.lang.Float r1 = (java.lang.Float) r1
            float r1 = r1.floatValue()
            goto L3b
        L4d:
            r15 = 0
            r0 = -1
            r6 = 0
            r7 = -1
        L51:
            if (r6 >= r13) goto Lb2
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r9.dms
            if (r0 != 0) goto L61
            r0 = 0
            r2 = 0
            goto L64
        L61:
            float r0 = r0.x
            r2 = r0
        L64:
            r16 = 1
            r0 = r20
            r3 = r23
            r4 = r10
            r5 = r14
            r17 = r6
            r6 = r16
            java.util.List r6 = r0.EW(r1, r2, r3, r4, r5, r6)
            r5 = 0
        L75:
            int r0 = r6.size()
            if (r5 >= r0) goto Laf
            java.lang.Object r0 = r6.get(r5)
            com.bytedance.adsdk.NP.lc.lc.seu$EW r0 = (com.bytedance.adsdk.NP.lc.lc.seu.EW) r0
            int r7 = r7 + 1
            r24.save()
            float r1 = com.bytedance.adsdk.NP.lc.lc.seu.EW.EW(r0)
            r4 = r24
            r8.EW(r4, r9, r7, r1)
            java.lang.String r1 = com.bytedance.adsdk.NP.lc.lc.seu.EW.NP(r0)
            r0 = r20
            r2 = r21
            r3 = r23
            r16 = r5
            r5 = r11
            r18 = r6
            r6 = r10
            r19 = r7
            r7 = r14
            r0.EW(r1, r2, r3, r4, r5, r6, r7)
            r24.restore()
            int r5 = r16 + 1
            r6 = r18
            r7 = r19
            goto L75
        Laf:
            int r6 = r17 + 1
            goto L51
        Lb2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.lc.lc.seu.EW(com.bytedance.adsdk.NP.lc.NP, android.graphics.Matrix, com.bytedance.adsdk.NP.lc.lc, android.graphics.Canvas):void");
    }

    private void EW(String str, com.bytedance.adsdk.NP.lc.NP np, com.bytedance.adsdk.NP.lc.lc lcVar, Canvas canvas, float f, float f2, float f3) {
        for (int i = 0; i < str.length(); i++) {
            com.bytedance.adsdk.NP.lc.Zd zd = this.PS.Wd().get(com.bytedance.adsdk.NP.lc.Zd.EW(str.charAt(i), lcVar.EW(), lcVar.lc()));
            if (zd != null) {
                EW(zd, f2, np, canvas);
                canvas.translate((((float) zd.NP()) * f2 * com.bytedance.adsdk.NP.bTk.bTk.EW()) + f3, 0.0f);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x0097  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(com.bytedance.adsdk.NP.lc.NP r19, com.bytedance.adsdk.NP.lc.lc r20, android.graphics.Canvas r21) {
        /*
            r18 = this;
            r7 = r18
            r8 = r19
            r9 = r20
            r10 = r21
            android.graphics.Typeface r0 = r7.EW(r9)
            if (r0 != 0) goto Lf
            return
        Lf:
            java.lang.String r1 = r8.EW
            com.bytedance.adsdk.NP.seu r2 = r7.Mw
            com.bytedance.adsdk.NP.fg r2 = r2.Ps()
            if (r2 == 0) goto L21
            java.lang.String r3 = r18.seu()
            java.lang.String r1 = r2.NP(r3, r1)
        L21:
            android.graphics.Paint r2 = r7.AJB
            r2.setTypeface(r0)
            com.bytedance.adsdk.NP.EW.NP.EW<java.lang.Float, java.lang.Float> r0 = r7.XiW
            if (r0 == 0) goto L35
            java.lang.Object r0 = r0.oIF()
            java.lang.Float r0 = (java.lang.Float) r0
            float r0 = r0.floatValue()
            goto L37
        L35:
            float r0 = r8.lc
        L37:
            android.graphics.Paint r2 = r7.AJB
            float r3 = com.bytedance.adsdk.NP.bTk.bTk.EW()
            float r3 = r3 * r0
            r2.setTextSize(r3)
            android.graphics.Paint r2 = r7.YB
            android.graphics.Paint r3 = r7.AJB
            android.graphics.Typeface r3 = r3.getTypeface()
            r2.setTypeface(r3)
            android.graphics.Paint r2 = r7.YB
            android.graphics.Paint r3 = r7.AJB
            float r3 = r3.getTextSize()
            r2.setTextSize(r3)
            int r2 = r8.oA
            float r2 = (float) r2
            r3 = 1092616192(0x41200000, float:10.0)
            float r2 = r2 / r3
            com.bytedance.adsdk.NP.EW.NP.EW<java.lang.Float, java.lang.Float> r3 = r7.rkJ
            if (r3 == 0) goto L6e
            java.lang.Object r3 = r3.oIF()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
        L6c:
            float r2 = r2 + r3
            goto L7d
        L6e:
            com.bytedance.adsdk.NP.EW.NP.EW<java.lang.Float, java.lang.Float> r3 = r7.fH
            if (r3 == 0) goto L7d
            java.lang.Object r3 = r3.oIF()
            java.lang.Float r3 = (java.lang.Float) r3
            float r3 = r3.floatValue()
            goto L6c
        L7d:
            float r3 = com.bytedance.adsdk.NP.bTk.bTk.EW()
            float r2 = r2 * r3
            float r2 = r2 * r0
            r0 = 1120403456(0x42c80000, float:100.0)
            float r11 = r2 / r0
            java.util.List r12 = r7.EW(r1)
            int r13 = r12.size()
            r14 = 0
            r0 = -1
            r6 = 0
            r15 = -1
        L95:
            if (r6 >= r13) goto Le1
            java.lang.Object r0 = r12.get(r6)
            r1 = r0
            java.lang.String r1 = (java.lang.String) r1
            android.graphics.PointF r0 = r8.dms
            if (r0 != 0) goto La5
            r0 = 0
            r2 = 0
            goto La8
        La5:
            float r0 = r0.x
            r2 = r0
        La8:
            r4 = 0
            r16 = 0
            r0 = r18
            r3 = r20
            r5 = r11
            r17 = r6
            r6 = r16
            java.util.List r0 = r0.EW(r1, r2, r3, r4, r5, r6)
            r1 = 0
        Lb9:
            int r2 = r0.size()
            if (r1 >= r2) goto Lde
            java.lang.Object r2 = r0.get(r1)
            com.bytedance.adsdk.NP.lc.lc.seu$EW r2 = (com.bytedance.adsdk.NP.lc.lc.seu.EW) r2
            int r15 = r15 + 1
            r21.save()
            float r3 = com.bytedance.adsdk.NP.lc.lc.seu.EW.EW(r2)
            r7.EW(r10, r8, r15, r3)
            java.lang.String r2 = com.bytedance.adsdk.NP.lc.lc.seu.EW.NP(r2)
            r7.EW(r2, r8, r10, r11)
            r21.restore()
            int r1 = r1 + 1
            goto Lb9
        Lde:
            int r6 = r17 + 1
            goto L95
        Le1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.NP.lc.lc.seu.EW(com.bytedance.adsdk.NP.lc.NP, com.bytedance.adsdk.NP.lc.lc, android.graphics.Canvas):void");
    }

    private void EW(Canvas canvas, com.bytedance.adsdk.NP.lc.NP np, int i, float f) {
        PointF pointF = np.ypP;
        PointF pointF2 = np.dms;
        float EW2 = com.bytedance.adsdk.NP.bTk.bTk.EW();
        float f2 = (i * np.bTk * EW2) + (pointF == null ? 0.0f : (np.bTk * 0.6f * EW2) + pointF.y);
        float f3 = pointF == null ? 0.0f : pointF.x;
        float f4 = pointF2 != null ? pointF2.x : 0.0f;
        int i2 = AnonymousClass3.EW[np.Zd.ordinal()];
        if (i2 == 1) {
            canvas.translate(f3, f2);
        } else if (i2 == 2) {
            canvas.translate((f3 + f4) - f, f2);
        } else if (i2 != 3) {
        } else {
            canvas.translate((f3 + (f4 / 2.0f)) - (f / 2.0f), f2);
        }
    }

    private Typeface EW(com.bytedance.adsdk.NP.lc.lc lcVar) {
        Typeface oIF;
        com.bytedance.adsdk.NP.EW.NP.EW<Typeface, Typeface> ew = this.PVN;
        if (ew == null || (oIF = ew.oIF()) == null) {
            Typeface EW2 = this.Mw.EW(lcVar);
            return EW2 != null ? EW2 : lcVar.Zd();
        }
        return oIF;
    }

    private List<String> EW(String str) {
        return Arrays.asList(str.replaceAll("\r\n", "\r").replaceAll("\u0003", "\r").replaceAll("\n", "\r").split("\r"));
    }

    private void EW(String str, com.bytedance.adsdk.NP.lc.NP np, Canvas canvas, float f) {
        int i = 0;
        while (i < str.length()) {
            String EW2 = EW(str, i);
            i += EW2.length();
            EW(EW2, np, canvas);
            canvas.translate(this.AJB.measureText(EW2) + f, 0.0f);
        }
    }

    private List<EW> EW(String str, float f, com.bytedance.adsdk.NP.lc.lc lcVar, float f2, float f3, boolean z) {
        float measureText;
        float f4 = 0.0f;
        int i = 0;
        int i2 = 0;
        boolean z2 = false;
        float f5 = 0.0f;
        int i3 = 0;
        float f6 = 0.0f;
        for (int i4 = 0; i4 < str.length(); i4++) {
            char charAt = str.charAt(i4);
            if (z) {
                com.bytedance.adsdk.NP.lc.Zd zd = this.PS.Wd().get(com.bytedance.adsdk.NP.lc.Zd.EW(charAt, lcVar.EW(), lcVar.lc()));
                if (zd != null) {
                    measureText = ((float) zd.NP()) * f2 * com.bytedance.adsdk.NP.bTk.bTk.EW();
                }
            } else {
                measureText = this.AJB.measureText(str.substring(i4, i4 + 1));
            }
            float f7 = measureText + f3;
            if (charAt == ' ') {
                z2 = true;
                f6 = f7;
            } else if (z2) {
                i3 = i4;
                f5 = f7;
                z2 = false;
            } else {
                f5 += f7;
            }
            f4 += f7;
            if (f > 0.0f && f4 >= f && charAt != ' ') {
                i++;
                EW NP = NP(i);
                if (i3 == i2) {
                    String substring = str.substring(i2, i4);
                    String trim = substring.trim();
                    NP.EW(trim, (f4 - f7) - ((trim.length() - substring.length()) * f6));
                    i2 = i4;
                    i3 = i2;
                    f4 = f7;
                    f5 = f4;
                } else {
                    String substring2 = str.substring(i2, i3 - 1);
                    String trim2 = substring2.trim();
                    NP.EW(trim2, ((f4 - f5) - ((substring2.length() - trim2.length()) * f6)) - f6);
                    f4 = f5;
                    i2 = i3;
                }
            }
        }
        if (f4 > 0.0f) {
            i++;
            NP(i).EW(str.substring(i2), f4);
        }
        return this.Wd.subList(0, i);
    }

    private void EW(com.bytedance.adsdk.NP.lc.Zd zd, float f, com.bytedance.adsdk.NP.lc.NP np, Canvas canvas) {
        List<com.bytedance.adsdk.NP.EW.EW.Zd> EW2 = EW(zd);
        for (int i = 0; i < EW2.size(); i++) {
            Path Zd = EW2.get(i).Zd();
            Zd.computeBounds(this.dZO, false);
            this.seu.reset();
            this.seu.preTranslate(0.0f, (-np.oIF) * com.bytedance.adsdk.NP.bTk.bTk.EW());
            this.seu.preScale(f, f);
            Zd.transform(this.seu);
            if (np.YB) {
                EW(Zd, this.AJB, canvas);
                EW(Zd, this.YB, canvas);
            } else {
                EW(Zd, this.YB, canvas);
                EW(Zd, this.AJB, canvas);
            }
        }
    }

    private void EW(Path path, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawPath(path, paint);
    }

    private void EW(String str, com.bytedance.adsdk.NP.lc.NP np, Canvas canvas) {
        if (np.YB) {
            EW(str, this.AJB, canvas);
            EW(str, this.YB, canvas);
            return;
        }
        EW(str, this.YB, canvas);
        EW(str, this.AJB, canvas);
    }

    private void EW(String str, Paint paint, Canvas canvas) {
        if (paint.getColor() == 0) {
            return;
        }
        if (paint.getStyle() == Paint.Style.STROKE && paint.getStrokeWidth() == 0.0f) {
            return;
        }
        canvas.drawText(str, 0, str.length(), 0.0f, 0.0f, paint);
    }

    private List<com.bytedance.adsdk.NP.EW.EW.Zd> EW(com.bytedance.adsdk.NP.lc.Zd zd) {
        if (this.ypP.containsKey(zd)) {
            return this.ypP.get(zd);
        }
        List<Mw> EW2 = zd.EW();
        int size = EW2.size();
        ArrayList arrayList = new ArrayList(size);
        for (int i = 0; i < size; i++) {
            arrayList.add(new com.bytedance.adsdk.NP.EW.EW.Zd(this.Mw, this, EW2.get(i), this.PS));
        }
        this.ypP.put(zd, arrayList);
        return arrayList;
    }

    private String EW(String str, int i) {
        int codePointAt = str.codePointAt(i);
        int charCount = Character.charCount(codePointAt) + i;
        while (charCount < str.length()) {
            int codePointAt2 = str.codePointAt(charCount);
            if (!lc(codePointAt2)) {
                break;
            }
            charCount += Character.charCount(codePointAt2);
            codePointAt = (codePointAt * 31) + codePointAt2;
        }
        long j = codePointAt;
        if (this.dms.indexOfKey(j) >= 0) {
            return this.dms.get(j);
        }
        this.oIF.setLength(0);
        while (i < charCount) {
            int codePointAt3 = str.codePointAt(i);
            this.oIF.appendCodePoint(codePointAt3);
            i += Character.charCount(codePointAt3);
        }
        String sb = this.oIF.toString();
        this.dms.put(j, sb);
        return sb;
    }
}
