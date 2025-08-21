package com.bytedance.sdk.openadsdk.utils;

import android.graphics.BitmapFactory;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.bytedance.sdk.openadsdk.PS.EW.EW;
/* loaded from: classes2.dex */
public class Wd {

    /* loaded from: classes2.dex */
    public interface EW {
        void EW();

        void EW(com.bytedance.sdk.openadsdk.PS.EW.NP np);
    }

    public static void EW(com.bytedance.sdk.openadsdk.PS.EW ew, int i, int i2, EW ew2, String str) {
        EW(ew, i, i2, ew2, str, 0);
    }

    public static void EW(com.bytedance.sdk.openadsdk.PS.EW ew, int i, int i2, final EW ew2, String str, int i3) {
        com.bytedance.sdk.component.utils.ypP.EW("splashLoadAd", " getImageBytes url ".concat(String.valueOf(ew)));
        com.bytedance.sdk.openadsdk.PS.lc.EW().lc().EW(ew, new EW.InterfaceC0133EW() { // from class: com.bytedance.sdk.openadsdk.utils.Wd.1
            @Override // com.bytedance.sdk.openadsdk.PS.EW.EW.InterfaceC0133EW
            public void EW(String str2, com.bytedance.sdk.openadsdk.PS.EW.NP np) {
                EW ew3;
                if (np.Zd() && (ew3 = EW.this) != null) {
                    ew3.EW(np);
                    return;
                }
                EW ew4 = EW.this;
                if (ew4 != null) {
                    ew4.EW();
                }
            }

            @Override // com.bytedance.sdk.openadsdk.PS.EW.EW.InterfaceC0133EW
            public void EW(int i4, String str2, Throwable th) {
                EW ew3 = EW.this;
                if (ew3 != null) {
                    ew3.EW();
                }
            }
        }, i, i2, ImageView.ScaleType.CENTER_INSIDE, str, i3, null);
    }

    public static Drawable EW(byte[] bArr, int i) {
        if (bArr != null && bArr.length > 0) {
            try {
                return new BitmapDrawable(BitmapFactory.decodeByteArray(bArr, 0, bArr.length));
            } catch (Throwable unused) {
                return new ColorDrawable(0);
            }
        }
        return new ColorDrawable(0);
    }
}
