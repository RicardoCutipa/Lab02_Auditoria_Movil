package com.bytedance.sdk.openadsdk.Zd.EW;

import android.content.Context;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.multipro.aidl.BinderPoolService;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class dms implements com.bytedance.sdk.component.bTk.EW.oA {
    private final String EW = "[6469]";

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public com.bytedance.sdk.component.bTk.EW.oA.lc AJB() {
        return new oIF();
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public com.bytedance.sdk.component.bTk.EW.Zd.EW EW(JSONObject jSONObject) {
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public long Jjt() {
        long EW = com.bytedance.sdk.openadsdk.fg.EW.EW("log_queue_timeout", 40000);
        if (EW < 30000 || EW > 120000) {
            return 40000L;
        }
        return EW;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public boolean NP() {
        return false;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public boolean Wd() {
        return BinderPoolService.EW;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public com.bytedance.sdk.component.bTk.EW.bTk YB() {
        com.bytedance.sdk.component.bTk.EW.bTk EW;
        synchronized (this) {
            EW = com.bytedance.sdk.openadsdk.multipro.EW.EW.EW(PS.EW());
        }
        return EW;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public Executor Zd() {
        return MP.lc();
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public int bTk() {
        return 1;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public boolean dZO() {
        return true;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public void dms() {
        EW.EW(EW.bTk);
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public boolean lc() {
        return true;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public Executor oA() {
        return MP.oIF();
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public boolean oIF() {
        return false;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public String seu() {
        return WDI.lc();
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public com.bytedance.sdk.component.bTk.EW.oIF ypP() {
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public boolean EW() {
        return false;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public String NP(String str) {
        return com.bytedance.sdk.component.Zd.EW.EW(str, com.bytedance.sdk.openadsdk.core.EW.EW());
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public int lc(String str) {
        return com.bytedance.sdk.openadsdk.core.settings.dms.YeO().sZ().EW(str);
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public boolean EW(Context context) {
        return com.bytedance.sdk.component.utils.Jjt.EW(context);
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public String EW(String str) {
        return com.bytedance.sdk.component.Zd.EW.NP(str, com.bytedance.sdk.openadsdk.core.EW.EW());
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public void EW(boolean z, int i, long j, com.bytedance.sdk.component.bTk.EW.bTk.Zd zd) {
        Runnable EW;
        if (zd == null) {
            return;
        }
        EW.EW(EW.lc, z, i, j);
        if (z) {
            com.bytedance.sdk.openadsdk.Wd.lc.EW("track_link_result", false, (com.bytedance.sdk.openadsdk.Wd.NP) new Jjt(true, new com.bytedance.sdk.openadsdk.Zd.EW.EW.NP(zd)));
            return;
        }
        Mw sZ = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().sZ();
        if (sZ == null || zd.Zd() >= sZ.EW(zd.bTk())) {
            com.bytedance.sdk.openadsdk.Wd.lc.EW("track_link_result", false, (com.bytedance.sdk.openadsdk.Wd.NP) new Jjt(false, new com.bytedance.sdk.openadsdk.Zd.EW.EW.NP(zd)));
        } else if (!sZ.EW() || (EW = zd.EW(com.bytedance.sdk.openadsdk.core.ypP.EW(PS.EW()), null)) == null) {
        } else {
            MP.EW().schedule(EW, sZ.NP(zd.bTk()), TimeUnit.SECONDS);
        }
    }

    @Override // com.bytedance.sdk.component.bTk.EW.oA
    public void EW(boolean z) {
        EW.EW(EW.bTk, z);
    }
}
