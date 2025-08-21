package com.bytedance.adsdk.ugeno.yoga.NP;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.bytedance.adsdk.ugeno.EW;
import com.bytedance.adsdk.ugeno.NP.EW;
import com.bytedance.adsdk.ugeno.Zd;
import com.bytedance.adsdk.ugeno.oIF.lc;
import com.bytedance.adsdk.ugeno.yoga.Jjt;
import com.bytedance.adsdk.ugeno.yoga.Mw;
import com.bytedance.adsdk.ugeno.yoga.NP;
import com.bytedance.adsdk.ugeno.yoga.bTk;
import com.bytedance.adsdk.ugeno.yoga.dZO;
import com.bytedance.adsdk.ugeno.yoga.oA;
import com.bytedance.adsdk.ugeno.yoga.oIF;
import com.bytedance.adsdk.ugeno.yoga.ypP;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
/* loaded from: classes.dex */
public class EW extends com.bytedance.adsdk.ugeno.NP.EW<dZO> {
    private Mw Do;
    private NP JWZ;
    private bTk NP;
    private NP TTc;
    private oIF aKF;
    private ypP xPu;

    /* renamed from: com.bytedance.adsdk.ugeno.yoga.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0100EW extends EW.C0088EW {
        public int DF;
        public int KW;
        public int MP;
        private boolean Uo;
        private boolean WDI;
        private boolean jio;
        public int nY;
        private boolean qcH;
        private boolean uZU;
        private boolean vWG;
        public float xW;
        public int rHn = 1;
        public float fH = 0.0f;
        public float rkJ = 1.0f;
        public int XiW = NP.AUTO.EW();
        public float PVN = -1.0f;
        public int MsH = Jjt.RELATIVE.EW();

        @Override // com.bytedance.adsdk.ugeno.NP.EW.C0088EW
        /* renamed from: NP */
        public dZO.EW EW() {
            float f;
            float f2;
            float f3;
            float f4;
            dZO.EW ew = new dZO.EW((int) this.EW, (int) this.NP);
            if (this.UtC) {
                f = this.Zd;
            } else {
                f = this.lc;
            }
            ew.ypP((int) f);
            if (this.du) {
                f2 = this.oA;
            } else {
                f2 = this.lc;
            }
            ew.Wd((int) f2);
            if (this.fg) {
                f3 = this.bTk;
            } else {
                f3 = this.lc;
            }
            ew.YB((int) f3);
            if (this.phC) {
                f4 = this.oIF;
            } else {
                f4 = this.lc;
            }
            ew.dms((int) f4);
            ew.EW(this.rHn);
            ew.oA(this.XiW);
            ew.NP(this.fH);
            ew.lc(this.rkJ);
            if (this.WDI) {
                ew.Zd(this.PVN);
            }
            ew.bTk(this.MsH);
            if (this.jio) {
                ew.oIF(this.KW);
            }
            if (this.Uo) {
                ew.seu(this.nY);
            }
            if (this.vWG) {
                ew.dZO(this.DF);
            }
            if (this.uZU) {
                ew.AJB(this.MP);
            }
            if (this.qcH && lc()) {
                float f5 = this.xW;
                if (f5 > 0.0f) {
                    ew.Jjt(f5);
                }
            }
            return ew;
        }

        public boolean lc() {
            float f = this.EW;
            if (f == -1.0f && this.NP == -1.0f) {
                return false;
            }
            if (f != -2.0f && this.NP != -2.0f) {
                return false;
            }
            return true;
        }

        @Override // com.bytedance.adsdk.ugeno.NP.EW.C0088EW
        public String toString() {
            return "LayoutParams{mOrder=" + this.rHn + ", mFlexGrow=" + this.fH + ", mFlexShrink=" + this.rkJ + ", mAlignSelf=" + this.XiW + ", mFlexBasis=" + this.PVN + ", mPosition=" + this.MsH + ", mTop=" + this.KW + ", mBottom=" + this.nY + ", mLeft=" + this.DF + ", mRight=" + this.MP + '}';
        }

        @Override // com.bytedance.adsdk.ugeno.NP.EW.C0088EW
        public void EW(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.EW(context, str, str2);
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1783760955:
                    if (str.equals("flexBasis")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1383228885:
                    if (str.equals(VerticalAlignment.BOTTOM)) {
                        c = 1;
                        break;
                    }
                    break;
                case 115029:
                    if (str.equals(VerticalAlignment.TOP)) {
                        c = 2;
                        break;
                    }
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c = 3;
                        break;
                    }
                    break;
                case 106006350:
                    if (str.equals("order")) {
                        c = 4;
                        break;
                    }
                    break;
                case 108285963:
                    if (str.equals("ratio")) {
                        c = 5;
                        break;
                    }
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 6;
                        break;
                    }
                    break;
                case 747804969:
                    if (str.equals("position")) {
                        c = 7;
                        break;
                    }
                    break;
                case 1031115618:
                    if (str.equals("flexShrink")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 1743739820:
                    if (str.equals("flexGrow")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 1767100401:
                    if (str.equals("alignSelf")) {
                        c = '\n';
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.WDI = true;
                    this.PVN = lc.EW(str2, -1.0f);
                    return;
                case 1:
                    this.Uo = true;
                    this.nY = (int) com.bytedance.adsdk.ugeno.oIF.dZO.EW(context, lc.EW(str2, 0));
                    return;
                case 2:
                    this.jio = true;
                    this.KW = (int) com.bytedance.adsdk.ugeno.oIF.dZO.EW(context, lc.EW(str2, 0));
                    return;
                case 3:
                    this.vWG = true;
                    this.DF = (int) com.bytedance.adsdk.ugeno.oIF.dZO.EW(context, lc.EW(str2, 0));
                    return;
                case 4:
                    this.rHn = lc.EW(str2, 1);
                    return;
                case 5:
                    this.qcH = true;
                    this.xW = lc.EW(str2, 0.0f);
                    return;
                case 6:
                    this.uZU = true;
                    this.MP = (int) com.bytedance.adsdk.ugeno.oIF.dZO.EW(context, lc.EW(str2, 0));
                    return;
                case 7:
                    this.MsH = Jjt.EW(str2).EW();
                    return;
                case '\b':
                    this.rkJ = lc.EW(str2, 1.0f);
                    return;
                case '\t':
                    this.fH = lc.EW(str2, 0.0f);
                    return;
                case '\n':
                    this.XiW = NP.EW(str2).EW();
                    return;
                default:
                    return;
            }
        }
    }

    public EW(Context context) {
        super(context);
        this.NP = bTk.ROW;
        this.Do = Mw.NO_WRAP;
        this.aKF = oIF.FLEX_START;
        NP np = NP.STRETCH;
        this.TTc = np;
        this.JWZ = np;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void YB() {
        if (this.nY) {
            this.xPu.NP(oA.ALL, this.rkJ);
        }
        if (this.DF) {
            this.xPu.NP(oA.LEFT, this.XiW);
        }
        if (this.MP) {
            this.xPu.NP(oA.RIGHT, this.PVN);
        }
        if (this.xW) {
            this.xPu.NP(oA.TOP, this.MsH);
        }
        if (this.WDI) {
            this.xPu.NP(oA.BOTTOM, this.KW);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: Yx */
    public dZO Zd() {
        dZO dzo = new dZO(this.lc);
        dzo.EW(this);
        this.xPu = dzo.getYogaNode();
        return dzo;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void fH() {
        ImageView.ScaleType scaleType;
        if (this.qcH) {
            Zd.EW().NP().EW(this.AJB, this.Uo, new EW.InterfaceC0086EW() { // from class: com.bytedance.adsdk.ugeno.yoga.NP.EW.1
                @Override // com.bytedance.adsdk.ugeno.EW.InterfaceC0086EW
                public void EW(Bitmap bitmap) {
                    final Bitmap EW;
                    if (bitmap != null && (EW = com.bytedance.adsdk.ugeno.oIF.dZO.EW(((com.bytedance.adsdk.ugeno.NP.lc) EW.this).lc, bitmap, (int) ((com.bytedance.adsdk.ugeno.NP.lc) EW.this).uZU)) != null) {
                        com.bytedance.adsdk.ugeno.oIF.dZO.EW(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.NP.EW.1.1
                            @Override // java.lang.Runnable
                            public void run() {
                                EW.this.EW(new BitmapDrawable(EW));
                            }
                        });
                    }
                }
            });
            return;
        }
        ImageView imageView = new ImageView(this.lc);
        Zd.EW().NP().EW(this.AJB, this.Uo, imageView, this.bTk.getWidth(), this.bTk.getHeight());
        if (this.kso && (scaleType = this.vWG) != ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        dZO.EW ew = new dZO.EW(-1, -1);
        ew.bTk(Jjt.ABSOLUTE.EW());
        T t = this.bTk;
        if (t instanceof dZO) {
            ((dZO) t).addView(imageView, 0, ew);
            EW(imageView);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW
    /* renamed from: oKp */
    public C0100EW lc() {
        return new C0100EW();
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(Drawable drawable) {
        ImageView.ScaleType scaleType;
        ImageView imageView = new ImageView(this.lc);
        imageView.setImageDrawable(drawable);
        if (this.kso && (scaleType = this.vWG) != ImageView.ScaleType.FIT_XY) {
            imageView.setScaleType(scaleType);
        } else {
            imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        }
        dZO.EW ew = new dZO.EW(-1, -1);
        ew.bTk(Jjt.ABSOLUTE.EW());
        T t = this.bTk;
        if (t instanceof dZO) {
            ((dZO) t).addView(imageView, 0, ew);
            EW(imageView);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW, com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        this.xPu.EW(this.NP);
        this.xPu.EW(this.Do);
        this.xPu.EW(this.aKF);
        this.xPu.EW(this.TTc);
        this.xPu.lc(this.JWZ);
    }

    private void EW(final ImageView imageView) {
        this.bTk.post(new Runnable() { // from class: com.bytedance.adsdk.ugeno.yoga.NP.EW.2
            @Override // java.lang.Runnable
            public void run() {
                ypP EW;
                if (((com.bytedance.adsdk.ugeno.NP.lc) EW.this).bTk == null || (EW = ((dZO) ((com.bytedance.adsdk.ugeno.NP.lc) EW.this).bTk).EW(imageView)) == null) {
                    return;
                }
                EW.Zd(((com.bytedance.adsdk.ugeno.NP.lc) EW.this).bTk.getWidth());
                EW.bTk(((com.bytedance.adsdk.ugeno.NP.lc) EW.this).bTk.getHeight());
                ((com.bytedance.adsdk.ugeno.NP.lc) EW.this).bTk.requestLayout();
            }
        });
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW
    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        super.EW(lcVar);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW
    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar, ViewGroup.LayoutParams layoutParams) {
        if (lcVar == null) {
            return;
        }
        ((com.bytedance.adsdk.ugeno.NP.EW) this).EW.add(lcVar);
        View seu = lcVar.seu();
        if (seu != null) {
            ((dZO) this.bTk).addView(seu, layoutParams);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        super.EW(str, str2);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1063257157:
                if (str.equals("alignItems")) {
                    c = 0;
                    break;
                }
                break;
            case -975171706:
                if (str.equals("flexDirection")) {
                    c = 1;
                    break;
                }
                break;
            case -752601676:
                if (str.equals("alignContent")) {
                    c = 2;
                    break;
                }
                break;
            case 1744216035:
                if (str.equals("flexWrap")) {
                    c = 3;
                    break;
                }
                break;
            case 1860657097:
                if (str.equals("justifyContent")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                this.TTc = NP.EW(str2);
                return;
            case 1:
                this.NP = bTk.EW(str2);
                return;
            case 2:
                this.JWZ = NP.EW(str2);
                return;
            case 3:
                this.Do = Mw.EW(str2);
                return;
            case 4:
                this.aKF = oIF.EW(str2);
                return;
            default:
                return;
        }
    }
}
