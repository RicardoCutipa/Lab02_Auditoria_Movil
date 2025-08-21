package com.bytedance.sdk.openadsdk.core.AJB;

import android.text.TextUtils;
import android.view.MotionEvent;
import androidx.annotation.NonNull;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class NP {
    private static com.bytedance.sdk.openadsdk.core.AJB.EW EW;
    private String NP;

    /* loaded from: classes.dex */
    public static class EW {
        private static final NP EW = new NP();
    }

    public void EW(String str) {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew;
        if (TextUtils.isEmpty(str) || (ew = EW) == null) {
            return;
        }
        ew.EW(str);
    }

    public void NP(String str) {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew;
        if (TextUtils.isEmpty(str) || (ew = EW) == null) {
            return;
        }
        ew.NP(str);
    }

    public String Zd() {
        String Zd;
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null && (Zd = ew.Zd()) != null) {
            return Zd;
        }
        return "";
    }

    public long bTk() {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null) {
            return ew.bTk();
        }
        return 0L;
    }

    public boolean lc() {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew == null) {
            return false;
        }
        return ew.NP();
    }

    public String oA() {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null) {
            return ew.oA();
        }
        return "";
    }

    public int oIF() {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null) {
            return ew.oIF();
        }
        return 1;
    }

    private NP() {
        this.NP = null;
        EW = new com.bytedance.sdk.openadsdk.core.AJB.EW();
    }

    public static NP NP() {
        return EW.EW;
    }

    public void EW() {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null) {
            ew.lc();
        }
    }

    public void EW(@NonNull String str, Map<String, Object> map) {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null) {
            ew.EW(str, map);
        }
    }

    public Map<String, String> EW(String str, byte[] bArr) {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null) {
            return ew.EW(str, bArr);
        }
        return new HashMap();
    }

    public void EW(MotionEvent motionEvent) {
        com.bytedance.sdk.openadsdk.core.AJB.EW ew = EW;
        if (ew != null) {
            ew.EW(motionEvent);
        }
    }
}
