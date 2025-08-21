package com.bytedance.sdk.openadsdk.core.AJB;

import android.content.Context;
import android.text.TextUtils;
import android.view.MotionEvent;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.core.ypP;
import com.bytedance.sdk.openadsdk.utils.fg;
import com.pgl.ssdk.ces.out.PglSSConfig;
import com.pgl.ssdk.ces.out.PglSSManager;
import java.util.HashMap;
import java.util.Map;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class EW {
    private PglSSManager EW;
    private volatile boolean NP;
    private volatile boolean lc = true;
    private volatile boolean Zd = false;

    public EW() {
        EW();
    }

    private Class AJB() {
        Class<PglSSManager> cls;
        try {
            cls = PglSSManager.class;
            String str = PglSSManager.REPORT_SCENE_ADSHOW;
        } catch (Throwable unused) {
            cls = null;
        }
        try {
            this.lc = true;
        } catch (Throwable unused2) {
            this.lc = false;
            return cls;
        }
        return cls;
    }

    private boolean dZO() {
        if (!this.NP && this.lc) {
            EW();
        }
        return this.NP;
    }

    private void seu() {
        if (this.EW == null) {
            this.EW = PglSSManager.getInstance();
        }
    }

    public boolean NP() {
        return this.NP;
    }

    public String Zd() {
        if (!dZO()) {
            return "";
        }
        seu();
        PglSSManager pglSSManager = this.EW;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getToken();
    }

    public long bTk() {
        if (!dZO()) {
            return 0L;
        }
        seu();
        PglSSManager pglSSManager = this.EW;
        if (pglSSManager == null) {
            return 0L;
        }
        return pglSSManager.getECForBidding();
    }

    public void lc() {
        if (dZO()) {
            seu();
            if (this.EW != null) {
                Wd.NP().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.AJB.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        try {
                            HashMap hashMap = new HashMap();
                            hashMap.put(PglSSConfig.CUSTOMINFO_KEY_CHECKCLAZZ, PS.Zd().JWZ());
                            EW.this.EW.setCustomInfo(hashMap);
                        } catch (Throwable th) {
                            fg.NP("MSSdkImpl", "setCustomInfo", th.getMessage());
                        }
                    }
                });
            }
        }
    }

    public String oA() {
        if (!dZO()) {
            return "";
        }
        seu();
        PglSSManager pglSSManager = this.EW;
        if (pglSSManager == null) {
            return "";
        }
        return pglSSManager.getSofChara();
    }

    public int oIF() {
        if (this.lc) {
            return PglSSManager.getInitStatus();
        }
        return 5;
    }

    public synchronized void EW() {
        if (this.NP) {
            return;
        }
        Context EW = PS.EW();
        String Zd = seu.NP().Zd();
        if (TextUtils.isEmpty(Zd)) {
            Zd = seu.EW("app_id", Long.MAX_VALUE);
        }
        if (TextUtils.isEmpty(Zd)) {
            return;
        }
        PglSSManager.init(EW, PglSSConfig.builder().setAppId(Zd).setOVRegionType(0).setAdsdkVersion(BuildConfig.VERSION_NAME).build(), null, null, ypP.EW(EW), com.bytedance.sdk.openadsdk.UtC.EW.NP.EW.EW().NP());
        seu();
        this.NP = true;
        if (this.lc) {
            lc(PglSSManager.getLoadError());
        }
    }

    public void NP(String str) {
        if (dZO()) {
            seu();
            PglSSManager pglSSManager = this.EW;
            if (pglSSManager != null) {
                pglSSManager.setDeviceId(str);
            }
        }
    }

    private void lc(final String str) {
        if (this.Zd || TextUtils.isEmpty(str)) {
            return;
        }
        PS.oA().EW(new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.AJB.EW.2
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                return Zd.NP().EW("secsdk_init_error").NP(str);
            }
        }, false);
        this.Zd = true;
    }

    public void EW(String str) {
        if (dZO()) {
            seu();
            PglSSManager pglSSManager = this.EW;
            if (pglSSManager != null) {
                pglSSManager.setGaid(str);
            }
        }
    }

    public void EW(String str, Map<String, Object> map) {
        if (dZO()) {
            seu();
            PglSSManager pglSSManager = this.EW;
            if (pglSSManager != null) {
                pglSSManager.reportNow(str, map);
            }
        }
    }

    public void EW(MotionEvent motionEvent) {
        if (NP()) {
            seu();
            PglSSManager pglSSManager = this.EW;
            if (pglSSManager != null) {
                pglSSManager.checkEventVirtual(motionEvent);
            }
        }
    }

    public Map<String, String> EW(String str, byte[] bArr) {
        Map<String, String> featureHash;
        return (!dZO() || (featureHash = this.EW.getFeatureHash(str, bArr)) == null) ? new HashMap() : featureHash;
    }
}
