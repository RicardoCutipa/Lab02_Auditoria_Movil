package com.bytedance.sdk.component.bTk.EW.Zd.EW;

import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements com.bytedance.sdk.component.bTk.EW.Zd.EW {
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

    public static com.bytedance.sdk.component.bTk.EW.Zd.EW lc(String str) {
        try {
            JSONObject jSONObject = new JSONObject(str);
            int optInt = jSONObject.optInt("type");
            int optInt2 = jSONObject.optInt("priority");
            EW ew = new EW();
            ew.EW((byte) optInt);
            ew.NP((byte) optInt2);
            ew.EW(jSONObject.optJSONObject(NotificationCompat.CATEGORY_EVENT));
            ew.EW(jSONObject.optString("localId"));
            ew.NP(jSONObject.optString("genTime"));
            ew.EW(jSONObject.optInt("channel"));
            return ew;
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public int AJB() {
        return this.ypP;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public NP EW() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public byte NP() {
        return this.AJB;
    }

    public String YB() {
        return this.YB;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public byte Zd() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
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

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public long dZO() {
        return this.oA;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public byte oA() {
        return this.Zd;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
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

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public long seu() {
        return this.bTk;
    }

    public String ypP() {
        return this.dZO;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void EW(JSONObject jSONObject) {
        this.EW = jSONObject;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void NP(String str) {
        this.dZO = str;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void EW(byte b) {
        this.lc = b;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void NP(long j) {
        this.bTk = j;
    }

    public EW(String str, NP np) {
        this.seu = str;
        this.NP = np;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void EW(String str) {
        this.seu = str;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void NP(byte b) {
        this.Zd = b;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void EW(long j) {
        this.oA = j;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void EW(int i) {
        this.ypP = i;
    }

    private EW() {
    }

    public void lc(byte b) {
        this.AJB = b;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public String lc() {
        return this.seu;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.Zd.EW
    public void lc(long j) {
        this.oIF = j;
    }
}
