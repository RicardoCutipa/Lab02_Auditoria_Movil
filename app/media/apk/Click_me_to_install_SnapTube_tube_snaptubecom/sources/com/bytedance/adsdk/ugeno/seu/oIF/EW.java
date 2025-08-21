package com.bytedance.adsdk.ugeno.seu.oIF;

import android.content.Context;
/* loaded from: classes.dex */
public abstract class EW extends com.bytedance.adsdk.ugeno.NP.EW<com.bytedance.adsdk.ugeno.seu.NP.EW> {
    public EW(Context context) {
        super(context);
    }

    @Override // com.bytedance.adsdk.ugeno.NP.lc
    public void EW(String str, String str2) {
        super.EW(str, str2);
        str.hashCode();
        char c = 65535;
        switch (str.hashCode()) {
            case -411339735:
                if (str.equals("onVideoProgress")) {
                    c = 0;
                    break;
                }
                break;
            case 1139576207:
                if (str.equals("onVideoFinish")) {
                    c = 1;
                    break;
                }
                break;
            case 1302043440:
                if (str.equals("onVideoPlay")) {
                    c = 2;
                    break;
                }
                break;
            case 1479592233:
                if (str.equals("onVideoResume")) {
                    c = 3;
                    break;
                }
                break;
            case 1708332410:
                if (str.equals("onVideoPause")) {
                    c = 4;
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
            case 1:
            case 2:
            case 3:
            case 4:
                NP(str, str2);
                return;
            default:
                return;
        }
    }

    @Override // com.bytedance.adsdk.ugeno.NP.EW, com.bytedance.adsdk.ugeno.NP.lc
    public void NP() {
        super.NP();
    }
}
