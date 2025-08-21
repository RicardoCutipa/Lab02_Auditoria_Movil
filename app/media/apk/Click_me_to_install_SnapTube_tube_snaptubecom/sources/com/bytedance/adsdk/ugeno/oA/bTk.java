package com.bytedance.adsdk.ugeno.oA;

import android.content.Context;
import android.text.TextUtils;
import android.view.ViewGroup;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.NP.EW;
import com.bytedance.adsdk.ugeno.oA.oA;
/* loaded from: classes.dex */
public class bTk extends com.bytedance.adsdk.ugeno.NP.EW<oA> {
    private int Do;
    private int JWZ;
    private int NP;
    private int TTc;
    private int aKF;

    /* loaded from: classes.dex */
    public static class EW extends EW.C0088EW {
        public int rHn = 1;
        public float fH = 0.0f;
        public float rkJ = 0.0f;
        public int XiW = -1;
        public float PVN = -1.0f;
        public int MsH = -1;
        public int KW = -1;
        public int nY = ViewCompat.MEASURED_SIZE_MASK;
        public int DF = ViewCompat.MEASURED_SIZE_MASK;

        private float NP(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        private float Zd(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return -1.0f;
            }
        }

        private float lc(String str) {
            try {
                return Float.parseFloat(str);
            } catch (Exception unused) {
                return 0.0f;
            }
        }

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int oA(String str) {
            char c;
            str.hashCode();
            switch (str.hashCode()) {
                case -1881872635:
                    if (str.equals("stretch")) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1720785339:
                    if (str.equals("baseline")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 1384876188:
                    if (str.equals("flex_start")) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 1744442261:
                    if (str.equals("flex_end")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                default:
                    c = 65535;
                    break;
            }
            switch (c) {
                case 0:
                    return 4;
                case 1:
                    return 3;
                case 2:
                    return 2;
                case 3:
                    return 0;
                case 4:
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.NP.EW.C0088EW
        public String toString() {
            return "LayoutParams{mWidth=" + this.EW + ", mHeight=" + this.NP + ", mMargin=" + this.lc + ", mMarginLeft=" + this.Zd + ", mMarginRight=" + this.oA + ", mMarginTop=" + this.bTk + ", mMarginBottom=" + this.oIF + ", mParams=" + this.Ps + ", mOrder=" + this.rHn + ", mFlexGrow=" + this.fH + ", mFlexShrink=" + this.rkJ + ", mAlignSelf=" + this.XiW + ", mFlexBasisPercent=" + this.PVN + ", mMinWidth=" + this.MsH + ", mMinHeight=" + this.KW + ", mMaxWidth=" + this.nY + ", mMaxHeight=" + this.DF + "} " + super.toString();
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
                case -1962496832:
                    if (str.equals("flexBasisPercent")) {
                        c = 0;
                        break;
                    }
                    break;
                case 106006350:
                    if (str.equals("order")) {
                        c = 1;
                        break;
                    }
                    break;
                case 1031115618:
                    if (str.equals("flexShrink")) {
                        c = 2;
                        break;
                    }
                    break;
                case 1743739820:
                    if (str.equals("flexGrow")) {
                        c = 3;
                        break;
                    }
                    break;
                case 1767100401:
                    if (str.equals("alignSelf")) {
                        c = 4;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.PVN = Zd(str2);
                    return;
                case 1:
                    this.rHn = EW(str2);
                    return;
                case 2:
                    this.rkJ = lc(str2);
                    return;
                case 3:
                    this.fH = NP(str2);
                    return;
                case 4:
                    this.XiW = oA(str2);
                    return;
                default:
                    return;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.NP.EW.C0088EW
        /* renamed from: NP */
        public oA.EW EW() {
            oA.EW ew = new oA.EW((int) this.EW, (int) this.NP);
            ((ViewGroup.MarginLayoutParams) ew).leftMargin = (int) this.Zd;
            ((ViewGroup.MarginLayoutParams) ew).rightMargin = (int) this.oA;
            ((ViewGroup.MarginLayoutParams) ew).topMargin = (int) this.bTk;
            ((ViewGroup.MarginLayoutParams) ew).bottomMargin = (int) this.oIF;
            ew.lc(this.rHn);
            ew.Zd(this.XiW);
            ew.EW(this.fH);
            ew.NP(this.rkJ);
            ew.lc(this.PVN);
            return ew;
        }

        private int EW(String str) {
            try {
                return Integer.parseInt(str);
            } catch (NumberFormatException unused) {
                return 1;
            }
        }
    }

    public bTk(Context context) {
        super(context);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int AJB(String str) {
        char c;
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case -1720785339:
                if (str.equals("baseline")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1) {
            return 1;
        }
        if (c == 2) {
            return 2;
        }
        if (c != 3) {
            return 4;
        }
        return 3;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    private int YB(String str) {
        char c;
        switch (str.hashCode()) {
            case -1881872635:
                if (str.equals("stretch")) {
                    c = 5;
                    break;
                }
                c = 65535;
                break;
            case -1364013995:
                if (str.equals("center")) {
                    c = 2;
                    break;
                }
                c = 65535;
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    c = 3;
                    break;
                }
                c = 65535;
                break;
            case 1384876188:
                if (str.equals("flex_start")) {
                    c = 0;
                    break;
                }
                c = 65535;
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    c = 4;
                    break;
                }
                c = 65535;
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c = 1;
                    break;
                }
                c = 65535;
                break;
            default:
                c = 65535;
                break;
        }
        if (c == 0) {
            return 0;
        }
        if (c == 1) {
            return 1;
        }
        if (c == 2) {
            return 2;
        }
        if (c == 3) {
            return 4;
        }
        if (c != 4) {
            return 5;
        }
        return 3;
    }

    private int dZO(String str) {
        str.hashCode();
        if (!str.equals("wrap")) {
            return 0;
        }
        return 1;
    }

    private int seu(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case -932331738:
                if (str.equals("space_around")) {
                    c = 1;
                    break;
                }
                break;
            case 1682480591:
                if (str.equals("space_between")) {
                    c = 2;
                    break;
                }
                break;
            case 1744442261:
                if (str.equals("flex_end")) {
                    c = 3;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 2;
            case 1:
                return 4;
            case 2:
                return 3;
            case 3:
                return 1;
            default:
                return 0;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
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
                this.TTc = AJB(str2);
                return;
            case 1:
                this.NP = oIF(str2);
                return;
            case 2:
                this.JWZ = YB(str2);
                return;
            case 3:
                this.Do = dZO(str2);
                return;
            case 4:
                this.aKF = seu(str2);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW, com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        ((oA) this.bTk).setFlexDirection(this.NP);
        ((oA) this.bTk).setFlexWrap(this.Do);
        ((oA) this.bTk).setJustifyContent(this.aKF);
        ((oA) this.bTk).setAlignItems(this.TTc);
        ((oA) this.bTk).setAlignContent(this.JWZ);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: Yx */
    public oA Zd() {
        oA oAVar = new oA(this.lc);
        oAVar.EW(this);
        return oAVar;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW
    public EW.C0088EW lc() {
        return new EW();
    }

    public int oIF(String str) {
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1781065991:
                if (str.equals("column_reverse")) {
                    c = 0;
                    break;
                }
                break;
            case -1354837162:
                if (str.equals("column")) {
                    c = 1;
                    break;
                }
                break;
            case -207799939:
                if (str.equals("row_reverse")) {
                    c = 2;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return 3;
            case 1:
                return 2;
            case 2:
                return 1;
            default:
                return 0;
        }
    }
}
