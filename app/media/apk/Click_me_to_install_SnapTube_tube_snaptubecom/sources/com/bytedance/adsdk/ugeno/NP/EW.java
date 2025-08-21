package com.bytedance.adsdk.ugeno.NP;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.adsdk.ugeno.oIF.dZO;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes.dex */
public class EW<E extends ViewGroup> extends lc {
    protected List<lc<View>> EW;

    public EW(Context context) {
        this(context, null);
    }

    public void EW(lc lcVar) {
        if (lcVar == null) {
            return;
        }
        this.EW.add(lcVar);
        View seu = lcVar.seu();
        if (seu != null) {
            ((ViewGroup) this.bTk).addView(seu);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
    }

    public C0088EW lc() {
        return new C0088EW();
    }

    public EW(Context context, EW ew) {
        super(context, ew);
        this.EW = new ArrayList();
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public lc NP(String str) {
        lc<View> Zd;
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, this.dms)) {
            for (lc<View> lcVar : this.EW) {
                if (lcVar != null && (Zd = lcVar.Zd(str)) != null) {
                    return Zd;
                }
            }
            return null;
        }
        return this;
    }

    public void EW(lc lcVar, ViewGroup.LayoutParams layoutParams) {
        if (lcVar == null) {
            return;
        }
        this.EW.add(lcVar);
        View seu = lcVar.seu();
        if (seu != null) {
            ((ViewGroup) this.bTk).addView(seu, layoutParams);
        }
    }

    public List<lc<View>> EW() {
        return this.EW;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public lc EW(String str) {
        lc<View> lc;
        if (TextUtils.isEmpty(str) || !TextUtils.equals(str, this.ypP)) {
            for (lc<View> lcVar : this.EW) {
                if (lcVar != null && (lc = lcVar.lc(str)) != null) {
                    return lc;
                }
            }
            return null;
        }
        return this;
    }

    /* renamed from: com.bytedance.adsdk.ugeno.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0088EW {
        protected float AJB;
        protected boolean Jjt;
        protected boolean Mw;
        protected boolean PS;
        protected ViewGroup.LayoutParams Ps;
        protected boolean UtC;
        protected boolean Wd;
        protected float YB;
        protected float Zd;
        protected float bTk;
        protected float dZO;
        protected boolean dms;
        protected boolean du;
        protected boolean fg;
        protected float lc;
        protected float oA;
        protected float oIF;
        protected boolean phC;
        protected float seu;
        protected float ypP;
        protected float EW = -2.0f;
        protected float NP = -2.0f;

        public void EW(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            str.hashCode();
            char c = 65535;
            switch (str.hashCode()) {
                case -1501175880:
                    if (str.equals("paddingLeft")) {
                        c = 0;
                        break;
                    }
                    break;
                case -1221029593:
                    if (str.equals("height")) {
                        c = 1;
                        break;
                    }
                    break;
                case -1081309778:
                    if (str.equals("margin")) {
                        c = 2;
                        break;
                    }
                    break;
                case -1044792121:
                    if (str.equals("marginTop")) {
                        c = 3;
                        break;
                    }
                    break;
                case -806339567:
                    if (str.equals("padding")) {
                        c = 4;
                        break;
                    }
                    break;
                case -289173127:
                    if (str.equals("marginBottom")) {
                        c = 5;
                        break;
                    }
                    break;
                case 90130308:
                    if (str.equals("paddingTop")) {
                        c = 6;
                        break;
                    }
                    break;
                case 113126854:
                    if (str.equals("width")) {
                        c = 7;
                        break;
                    }
                    break;
                case 202355100:
                    if (str.equals("paddingBottom")) {
                        c = '\b';
                        break;
                    }
                    break;
                case 713848971:
                    if (str.equals("paddingRight")) {
                        c = '\t';
                        break;
                    }
                    break;
                case 975087886:
                    if (str.equals("marginRight")) {
                        c = '\n';
                        break;
                    }
                    break;
                case 1970934485:
                    if (str.equals("marginLeft")) {
                        c = 11;
                        break;
                    }
                    break;
            }
            switch (c) {
                case 0:
                    this.seu = dZO.EW(context, str2);
                    this.Wd = true;
                    return;
                case 1:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.NP = -1.0f;
                        return;
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.NP = -2.0f;
                        return;
                    } else {
                        this.NP = dZO.EW(context, str2);
                        return;
                    }
                case 2:
                    this.lc = dZO.EW(context, str2);
                    return;
                case 3:
                    this.bTk = dZO.EW(context, str2);
                    this.fg = true;
                    return;
                case 4:
                    this.dZO = dZO.EW(context, str2);
                    this.dms = true;
                    return;
                case 5:
                    this.oIF = dZO.EW(context, str2);
                    this.phC = true;
                    return;
                case 6:
                    this.AJB = dZO.EW(context, str2);
                    this.Mw = true;
                    return;
                case 7:
                    if (TextUtils.equals(str2, "match_parent")) {
                        this.EW = -1.0f;
                        return;
                    } else if (TextUtils.equals(str2, "wrap_content")) {
                        this.EW = -2.0f;
                        return;
                    } else {
                        this.EW = dZO.EW(context, str2);
                        return;
                    }
                case '\b':
                    this.ypP = dZO.EW(context, str2);
                    this.PS = true;
                    return;
                case '\t':
                    this.YB = dZO.EW(context, str2);
                    this.Jjt = true;
                    return;
                case '\n':
                    this.oA = dZO.EW(context, str2);
                    this.du = true;
                    return;
                case 11:
                    this.Zd = dZO.EW(context, str2);
                    this.UtC = true;
                    return;
                default:
                    return;
            }
        }

        public String toString() {
            return "LayoutParams{mWidth=" + this.EW + ", mHeight=" + this.NP + ", mMargin=" + this.lc + ", mMarginLeft=" + this.Zd + ", mMarginRight=" + this.oA + ", mMarginTop=" + this.bTk + ", mMarginBottom=" + this.oIF + ", mParams=" + this.Ps + '}';
        }

        public ViewGroup.LayoutParams EW() {
            ViewGroup.MarginLayoutParams marginLayoutParams = new ViewGroup.MarginLayoutParams((int) this.EW, (int) this.NP);
            marginLayoutParams.leftMargin = (int) (this.UtC ? this.Zd : this.lc);
            marginLayoutParams.rightMargin = (int) (this.du ? this.oA : this.lc);
            marginLayoutParams.topMargin = (int) (this.fg ? this.bTk : this.lc);
            marginLayoutParams.bottomMargin = (int) (this.phC ? this.oIF : this.lc);
            return marginLayoutParams;
        }
    }
}
