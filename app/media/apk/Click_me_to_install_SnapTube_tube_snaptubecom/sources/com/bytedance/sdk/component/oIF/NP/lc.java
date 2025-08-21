package com.bytedance.sdk.component.oIF.NP;

import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dms;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes.dex */
public abstract class lc {
    int bTk;
    protected YB lc;
    String oA;
    protected String Zd = null;
    protected final Map<String, String> oIF = new HashMap();
    protected String dZO = null;
    protected boolean seu = false;

    public lc(YB yb) {
        this.lc = yb;
        try {
            lc(UUID.randomUUID().toString());
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void EW(String str) {
        this.oA = str;
    }

    public void NP(String str) {
        this.dZO = str;
    }

    public void Zd(Map<String, String> map) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                this.oIF.put(entry.getKey(), entry.getValue());
            }
        }
    }

    public void lc(String str) {
        this.Zd = str;
    }

    public void EW(int i) {
        this.bTk = i;
    }

    public void NP(String str, String str2) {
        this.oIF.put(str, str2);
    }

    public String lc() {
        return this.Zd;
    }

    public void EW(dms.EW ew) {
        if (ew != null && this.oIF.size() > 0) {
            for (Map.Entry<String, String> entry : this.oIF.entrySet()) {
                String key = entry.getKey();
                if (!TextUtils.isEmpty(key)) {
                    String value = entry.getValue();
                    if (value == null) {
                        value = "";
                    }
                    ew.NP(key, value);
                }
            }
        }
    }

    public void NP() {
        YB yb;
        if (this.Zd == null || (yb = this.lc) == null) {
            return;
        }
        com.bytedance.sdk.component.NP.EW.Zd EW = yb.EW();
        synchronized (EW) {
            try {
                for (com.bytedance.sdk.component.NP.EW.NP np : EW.lc()) {
                    if (this.Zd.equals(np.EW().EW())) {
                        np.lc();
                    }
                }
                for (com.bytedance.sdk.component.NP.EW.NP np2 : EW.Zd()) {
                    if (this.Zd.equals(np2.EW().EW())) {
                        np2.lc();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }
}
