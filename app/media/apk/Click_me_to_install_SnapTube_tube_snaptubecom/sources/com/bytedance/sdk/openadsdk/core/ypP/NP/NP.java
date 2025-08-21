package com.bytedance.sdk.openadsdk.core.ypP.NP;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
/* loaded from: classes.dex */
public class NP extends com.bytedance.adsdk.ugeno.NP.lc<com.bytedance.sdk.openadsdk.core.widget.oA> {
    protected String EW;
    protected ImageView.ScaleType NP;

    public NP(Context context) {
        super(context);
        this.NP = ImageView.ScaleType.FIT_CENTER;
    }

    private void lc() {
        if (TextUtils.isEmpty(this.EW)) {
            return;
        }
        if (this.EW.startsWith("local://")) {
            ((com.bytedance.sdk.openadsdk.core.widget.oA) this.bTk).EW(com.bytedance.adsdk.ugeno.oIF.Zd.EW(this.lc, this.EW.replace("local://", "")), false);
            return;
        }
        com.bytedance.adsdk.ugeno.Zd.EW().NP().EW(this.AJB, this.EW, (ImageView) this.bTk);
    }

    private ImageView.ScaleType oIF(String str) {
        ImageView.ScaleType scaleType = ImageView.ScaleType.FIT_XY;
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -1364013995:
                if (str.equals("center")) {
                    c = 0;
                    break;
                }
                break;
            case -1274298614:
                if (str.equals("fitEnd")) {
                    c = 1;
                    break;
                }
                break;
            case -522179887:
                if (str.equals("fitStart")) {
                    c = 2;
                    break;
                }
                break;
            case -340708175:
                if (str.equals("centerInside")) {
                    c = 3;
                    break;
                }
                break;
            case 97441490:
                if (str.equals("fitXY")) {
                    c = 4;
                    break;
                }
                break;
            case 520762310:
                if (str.equals("fitCenter")) {
                    c = 5;
                    break;
                }
                break;
            case 1161480325:
                if (str.equals("centerCrop")) {
                    c = 6;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                return ImageView.ScaleType.CENTER;
            case 1:
                return ImageView.ScaleType.FIT_END;
            case 2:
                return ImageView.ScaleType.FIT_START;
            case 3:
                return ImageView.ScaleType.CENTER_INSIDE;
            case 4:
            default:
                return scaleType;
            case 5:
                return ImageView.ScaleType.FIT_CENTER;
            case 6:
                return ImageView.ScaleType.CENTER_CROP;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: EW */
    public com.bytedance.sdk.openadsdk.core.widget.oA Zd() {
        com.bytedance.sdk.openadsdk.core.widget.oA oAVar = new com.bytedance.sdk.openadsdk.core.widget.oA(this.lc);
        this.bTk = oAVar;
        return oAVar;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
        lc();
        ((com.bytedance.sdk.openadsdk.core.widget.oA) this.bTk).setScaleType(this.NP);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        super.EW(str, str2);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        str.hashCode();
        if (str.equals("scaleType")) {
            this.NP = oIF(str2);
        } else if (str.equals("src")) {
            this.EW = str2;
        }
    }
}
