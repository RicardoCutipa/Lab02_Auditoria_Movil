package com.bytedance.sdk.component.bTk.NP.EW.Zd.EW;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.component.bTk.NP.EW.Zd.EW {
    private byte AJB;
    protected JSONObject EW;
    private NP NP;
    private String YB;
    private byte Zd;
    private long bTk;
    private String dZO;
    private byte lc;
    private long oA;
    private long oIF;
    private String seu;
    private int ypP;

    public EW(String str, JSONObject jSONObject) {
        this.seu = str;
        this.EW = jSONObject;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public int AJB() {
        return this.ypP;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public NP EW() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public byte NP() {
        return this.AJB;
    }

    public String YB() {
        return this.YB;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public byte Zd() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public String bTk() {
        if (!TextUtils.isEmpty(this.seu)) {
            JSONObject jSONObject = new JSONObject();
            try {
                jSONObject.put("localId", this.seu);
                jSONObject.put(NotificationCompat.CATEGORY_EVENT, oIF());
                jSONObject.put("genTime", ypP());
                jSONObject.put("priority", (int) this.Zd);
                jSONObject.put("type", (int) this.lc);
                jSONObject.put("channel", this.ypP);
            } catch (Throwable unused) {
            }
            return jSONObject.toString();
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public long dZO() {
        return this.oA;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public String lc() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public byte oA() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public synchronized JSONObject oIF() {
        NP np;
        try {
            if (this.EW == null && (np = this.NP) != null) {
                this.EW = np.EW(YB());
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public long seu() {
        return this.bTk;
    }

    public String ypP() {
        return this.dZO;
    }

    public void EW(byte b) {
        this.lc = b;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public void NP(long j) {
        this.bTk = j;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public void lc(long j) {
        this.oIF = j;
    }

    @Override // com.bytedance.sdk.component.bTk.NP.EW.Zd.EW
    public void EW(long j) {
        this.oA = j;
    }

    public void NP(byte b) {
        this.Zd = b;
    }

    private EW() {
    }

    public void EW(int i) {
        this.ypP = i;
    }
}
