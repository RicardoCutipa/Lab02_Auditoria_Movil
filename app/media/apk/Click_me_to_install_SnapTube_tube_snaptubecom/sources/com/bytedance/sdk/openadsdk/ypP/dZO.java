package com.bytedance.sdk.openadsdk.ypP;

import android.content.Context;
import android.media.AudioManager;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
/* loaded from: classes2.dex */
public class dZO {
    private final AudioManager EW;
    private int NP = -1;
    private boolean lc = false;

    public dZO(Context context) {
        this.EW = (AudioManager) context.getApplicationContext().getSystemService(MimeTypes.BASE_TYPE_AUDIO);
    }

    public int EW() {
        return this.NP;
    }

    public boolean NP() {
        if (!this.lc) {
            return false;
        }
        this.lc = false;
        return true;
    }

    public void EW(int i) {
        this.NP = i;
    }

    public void EW(boolean z) {
        EW(z, false);
    }

    public void EW(boolean z, boolean z2) {
        if (this.EW == null) {
            return;
        }
        int i = 0;
        if (z) {
            int oIF = DeviceUtils.oIF();
            if (oIF != 0) {
                this.NP = oIF;
            } else if (!z2) {
                return;
            }
            EW(3, 0, 0);
            this.lc = true;
            return;
        }
        int i2 = this.NP;
        if (i2 == 0) {
            i2 = DeviceUtils.seu() / 15;
        } else {
            if (i2 == -1) {
                if (!z2) {
                    return;
                }
                i2 = DeviceUtils.seu() / 15;
            }
            this.NP = -1;
            EW(3, i2, i);
            this.lc = true;
        }
        i = 1;
        this.NP = -1;
        EW(3, i2, i);
        this.lc = true;
    }

    private void EW(int i, int i2, int i3) {
        try {
            this.EW.setStreamVolume(i, i2, i3);
        } catch (Throwable unused) {
        }
    }
}
