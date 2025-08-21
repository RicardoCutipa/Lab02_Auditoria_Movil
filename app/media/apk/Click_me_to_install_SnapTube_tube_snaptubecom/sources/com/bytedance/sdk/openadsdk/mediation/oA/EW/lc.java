package com.bytedance.sdk.openadsdk.mediation.oA.EW;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.openadsdk.mediation.dZO.dZO;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements Zd {
    private byte AJB;
    protected JSONObject EW;
    private dZO NP;
    private String YB;
    private byte Zd;
    private long bTk;
    private String dZO;
    private byte lc;
    private long oA;
    private long oIF;
    private String seu;

    public lc(String str, dZO dzo) {
        this.seu = str;
        this.NP = dzo;
    }

    public String AJB() {
        return this.dZO;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public dZO EW() {
        return this.NP;
    }

    public String NP() {
        return this.YB;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public byte YB() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public boolean Zd() {
        dZO dzo;
        if (this.EW == null && (dzo = this.NP) != null) {
            return dzo.lc();
        }
        return false;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public String bTk() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public long dZO() {
        return this.oA;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public synchronized JSONObject lc() {
        dZO dzo;
        try {
            if (this.EW == null && (dzo = this.NP) != null) {
                this.EW = dzo.EW(NP());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.EW;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public byte oA() {
        return this.AJB;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public byte oIF() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public long seu() {
        return this.bTk;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public String ypP() {
        if (!TextUtils.isEmpty(this.seu)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("localId", this.seu);
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, lc());
                jSONObject.put("genTime", AJB());
                jSONObject.put("priority", (int) this.Zd);
                jSONObject.put("type", (int) this.lc);
                jSONObject.put("channel", 1);
            } catch (Throwable unused) {
            }
            return jSONObject.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void EW(JSONObject jSONObject) {
        this.EW = jSONObject;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void NP(String str) {
        this.dZO = str;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void EW(byte b) {
        this.lc = b;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void NP(long j) {
        this.bTk = j;
    }

    private lc() {
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void EW(String str) {
        this.seu = str;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void NP(byte b) {
        this.Zd = b;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void lc(long j) {
        this.oIF = j;
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.oA.EW.Zd
    public void EW(long j) {
        this.oA = j;
    }
}
