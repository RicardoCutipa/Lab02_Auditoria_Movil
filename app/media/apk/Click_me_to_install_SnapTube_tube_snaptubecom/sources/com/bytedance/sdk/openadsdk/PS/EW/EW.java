package com.bytedance.sdk.openadsdk.PS.EW;

import android.graphics.Bitmap;
import android.text.TextUtils;
import android.widget.ImageView;
import com.bytedance.sdk.component.oA.Mw;
import com.bytedance.sdk.component.oA.YB;
import com.bytedance.sdk.component.oA.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.seu.Zd;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.Map;
/* loaded from: classes.dex */
public class EW {

    /* renamed from: com.bytedance.sdk.openadsdk.PS.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0133EW {
        void EW(int i, String str, Throwable th);

        void EW(String str, NP np);
    }

    public void EW(com.bytedance.sdk.openadsdk.PS.EW ew, final InterfaceC0133EW interfaceC0133EW, int i, int i2, ImageView.ScaleType scaleType, String str, final int i3, UtC utC) {
        Zd.EW(ew.EW).EW(ew.NP).EW(i).NP(i2).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())).NP(str).EW(Bitmap.Config.RGB_565).EW(scaleType).EW(!TextUtils.isEmpty(str)).EW(new dZO() { // from class: com.bytedance.sdk.openadsdk.PS.EW.EW.2
            @Override // com.bytedance.sdk.component.oA.dZO
            public Bitmap EW(Bitmap bitmap) {
                if (i3 <= 0) {
                    return bitmap;
                }
                return com.bytedance.sdk.component.adexpress.Zd.EW.EW(PS.EW(), bitmap, i3);
            }
        }).EW(new com.bytedance.sdk.openadsdk.seu.NP(utC, ew.EW, new Mw() { // from class: com.bytedance.sdk.openadsdk.PS.EW.EW.1
            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(YB yb) {
                EW.this.EW(yb, interfaceC0133EW);
            }

            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(int i4, String str2, Throwable th) {
                EW.this.EW(i4, str2, th, interfaceC0133EW);
            }
        }));
    }

    public void EW(YB yb, InterfaceC0133EW interfaceC0133EW) {
        if (interfaceC0133EW != null) {
            Object NP = yb.NP();
            int EW = EW(yb);
            if (NP instanceof byte[]) {
                interfaceC0133EW.EW(yb.EW(), new NP((byte[]) NP, EW));
                return;
            }
            if (NP instanceof Bitmap) {
                interfaceC0133EW.EW(yb.EW(), new NP((Bitmap) NP, yb.lc() instanceof Bitmap ? (Bitmap) yb.lc() : null, EW));
            } else {
                interfaceC0133EW.EW(0, "not bitmap or gif result!", null);
            }
        }
    }

    private int EW(YB yb) {
        String str;
        Map<String, String> Zd = yb.Zd();
        if (Zd == null || (str = Zd.get(CampaignEx.JSON_KEY_IMAGE_SIZE)) == null || !(str instanceof Integer)) {
            return 0;
        }
        return ((Integer) str).intValue();
    }

    public void EW(int i, String str, Throwable th, InterfaceC0133EW interfaceC0133EW) {
        if (interfaceC0133EW != null) {
            interfaceC0133EW.EW(i, str, th);
        }
    }
}
