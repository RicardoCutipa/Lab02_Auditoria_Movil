package com.bytedance.adsdk.ugeno.seu.lc;

import android.content.Context;
import android.text.TextUtils;
import android.widget.ImageView;
import androidx.core.view.ViewCompat;
import com.bytedance.adsdk.ugeno.seu.Zd.lc;
/* loaded from: classes.dex */
public abstract class EW extends lc {
    private int aKF;

    public EW(Context context) {
        super(context);
        this.aKF = ViewCompat.MEASURED_STATE_MASK;
    }

    private String seu(String str) {
        String oIF = oIF(str);
        if (TextUtils.isEmpty(oIF)) {
            return "";
        }
        return "local://".concat(String.valueOf(oIF));
    }

    @Override // com.bytedance.adsdk.ugeno.seu.Zd.lc, com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        super.EW(str, str2);
        str.hashCode();
        if (str.equals("textColor")) {
            this.aKF = com.bytedance.adsdk.ugeno.oIF.EW.EW(str2);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.seu.Zd.lc, com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        ((lc) this).EW = seu(((lc) this).EW);
        super.NP();
        ((com.bytedance.adsdk.ugeno.seu.Zd.EW) this.bTk).setColorFilter(this.aKF);
        ((com.bytedance.adsdk.ugeno.seu.Zd.EW) this.bTk).setScaleType(ImageView.ScaleType.FIT_CENTER);
    }

    public abstract String oIF(String str);
}
