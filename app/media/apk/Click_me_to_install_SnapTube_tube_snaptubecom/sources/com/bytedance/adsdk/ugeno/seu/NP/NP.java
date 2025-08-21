package com.bytedance.adsdk.ugeno.seu.NP;

import android.content.Context;
import android.text.TextUtils;
import android.widget.FrameLayout;
import com.bytedance.adsdk.ugeno.NP.EW;
import io.intercom.android.sdk.models.carousel.VerticalAlignment;
/* loaded from: classes.dex */
public class NP extends com.bytedance.adsdk.ugeno.NP.EW<com.bytedance.adsdk.ugeno.seu.NP.EW> {
    private com.bytedance.adsdk.ugeno.seu.NP.EW NP;

    /* loaded from: classes.dex */
    public static class EW extends EW.C0088EW {
        protected int rHn = -1;

        /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
        private int NP(String str) {
            char c;
            str.hashCode();
            switch (str.hashCode()) {
                case -1383228885:
                    if (str.equals(VerticalAlignment.BOTTOM)) {
                        c = 0;
                        break;
                    }
                    c = 65535;
                    break;
                case -1364013995:
                    if (str.equals("center")) {
                        c = 1;
                        break;
                    }
                    c = 65535;
                    break;
                case -348726240:
                    if (str.equals("center_vertical")) {
                        c = 2;
                        break;
                    }
                    c = 65535;
                    break;
                case 115029:
                    if (str.equals(VerticalAlignment.TOP)) {
                        c = 3;
                        break;
                    }
                    c = 65535;
                    break;
                case 3317767:
                    if (str.equals("left")) {
                        c = 4;
                        break;
                    }
                    c = 65535;
                    break;
                case 108511772:
                    if (str.equals("right")) {
                        c = 5;
                        break;
                    }
                    c = 65535;
                    break;
                case 1063616078:
                    if (str.equals("center_horizontal")) {
                        c = 6;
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
                    return 80;
                case 1:
                    return 17;
                case 2:
                    return 16;
                case 3:
                    return 48;
                case 4:
                    return 3;
                case 5:
                    return 5;
                case 6:
                    return 1;
                default:
                    return -1;
            }
        }

        @Override // com.bytedance.adsdk.ugeno.NP.EW.C0088EW
        public void EW(Context context, String str, String str2) {
            if (TextUtils.isEmpty(str)) {
                return;
            }
            super.EW(context, str, str2);
            if (TextUtils.equals(str, "layoutGravity")) {
                this.rHn = EW(str2);
            }
        }

        @Override // com.bytedance.adsdk.ugeno.NP.EW.C0088EW
        /* renamed from: NP */
        public FrameLayout.LayoutParams EW() {
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams((int) this.EW, (int) this.NP);
            layoutParams.leftMargin = (int) this.Zd;
            layoutParams.rightMargin = (int) this.oA;
            layoutParams.topMargin = (int) this.bTk;
            layoutParams.bottomMargin = (int) this.oIF;
            layoutParams.gravity = this.rHn;
            return layoutParams;
        }

        private int EW(String str) {
            String[] split;
            if (TextUtils.isEmpty(str) || (split = str.split("\\|")) == null || split.length <= 0) {
                return -1;
            }
            int i = 0;
            for (String str2 : split) {
                i |= NP(str2);
            }
            return i;
        }
    }

    public NP(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW, com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        this.NP.setEventMap(this.VS);
        super.NP();
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    /* renamed from: Yx */
    public com.bytedance.adsdk.ugeno.seu.NP.EW Zd() {
        com.bytedance.adsdk.ugeno.seu.NP.EW ew = new com.bytedance.adsdk.ugeno.seu.NP.EW(this.lc);
        this.NP = ew;
        ew.EW(this);
        return this.NP;
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW
    public EW.C0088EW lc() {
        return new EW();
    }
}
