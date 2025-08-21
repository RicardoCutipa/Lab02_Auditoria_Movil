package com.bytedance.sdk.component.adexpress.bTk;

import android.content.Context;
import android.graphics.Bitmap;
import android.text.TextUtils;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class AJB extends com.bytedance.adsdk.NP.bTk {
    private Map<String, Bitmap> EW;
    private String NP;

    /* loaded from: classes.dex */
    public static class EW implements com.bytedance.sdk.component.oA.Mw<Bitmap> {
        private final WeakReference<AJB> EW;
        private final com.bytedance.adsdk.NP.AJB NP;
        private final Map<String, Bitmap> Zd;
        private final String lc;

        public EW(AJB ajb, com.bytedance.adsdk.NP.AJB ajb2, String str, Map<String, Bitmap> map) {
            this.EW = new WeakReference<>(ajb);
            this.NP = ajb2;
            this.lc = str;
            this.Zd = map;
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(int i, String str, Throwable th) {
        }

        @Override // com.bytedance.sdk.component.oA.Mw
        public void EW(com.bytedance.sdk.component.oA.YB<Bitmap> yb) {
            Bitmap createScaledBitmap = Bitmap.createScaledBitmap(yb.NP(), this.NP.EW(), this.NP.NP(), false);
            this.Zd.put(this.lc, createScaledBitmap);
            AJB ajb = this.EW.get();
            if (ajb != null) {
                ajb.EW(this.NP.oIF(), createScaledBitmap);
            }
        }
    }

    public AJB(Context context) {
        super(context);
        this.EW = new HashMap();
    }

    public void dZO() {
        if (TextUtils.isEmpty(this.NP)) {
            return;
        }
        setProgress(0.0f);
        EW(true);
        setAnimationFromUrl(this.NP);
        setImageAssetDelegate(new com.bytedance.adsdk.NP.Zd() { // from class: com.bytedance.sdk.component.adexpress.bTk.AJB.1
            @Override // com.bytedance.adsdk.NP.Zd
            public Bitmap EW(final com.bytedance.adsdk.NP.AJB ajb) {
                final String oIF = ajb.oIF();
                String seu = ajb.seu();
                String dZO = ajb.dZO();
                if (TextUtils.equals(oIF, "image_0") && TextUtils.equals(dZO, "Lark20201123-180048_2.png")) {
                    dZO = "hand.png";
                }
                Bitmap bitmap = (Bitmap) AJB.this.EW.get(oIF);
                if (bitmap != null) {
                    return bitmap;
                }
                if (TextUtils.isEmpty(seu) || !TextUtils.isEmpty(dZO)) {
                    if (!TextUtils.isEmpty(dZO) && TextUtils.isEmpty(seu)) {
                        seu = dZO;
                    } else if (!TextUtils.isEmpty(dZO) && !TextUtils.isEmpty(seu)) {
                        seu = seu + dZO;
                    } else {
                        seu = "";
                    }
                }
                if (TextUtils.isEmpty(seu)) {
                    return null;
                }
                com.bytedance.sdk.component.oA.AJB EW2 = com.bytedance.sdk.component.adexpress.EW.EW.EW.EW().oA().EW(seu).EW(new com.bytedance.sdk.component.oA.dZO() { // from class: com.bytedance.sdk.component.adexpress.bTk.AJB.1.1
                    @Override // com.bytedance.sdk.component.oA.dZO
                    public Bitmap EW(Bitmap bitmap2) {
                        Bitmap createScaledBitmap = Bitmap.createScaledBitmap(bitmap2, ajb.EW(), ajb.NP(), false);
                        AJB.this.EW.put(oIF, createScaledBitmap);
                        return createScaledBitmap;
                    }
                });
                AJB ajb2 = AJB.this;
                EW2.EW(new EW(ajb2, ajb, oIF, ajb2.EW));
                return (Bitmap) AJB.this.EW.get(oIF);
            }
        });
        EW();
    }

    public void setAnimationsLoop(boolean z) {
    }

    public void setData(Map<String, String> map) {
    }

    public void setImageLottieTosPath(String str) {
        this.NP = str;
    }

    public void setLottieAdDescMaxLength(int i) {
    }

    public void setLottieAdTitleMaxLength(int i) {
    }

    public void setLottieAppNameMaxLength(int i) {
    }
}
