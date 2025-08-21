package com.bytedance.sdk.openadsdk.core.dms;

import android.text.TextUtils;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.HashSet;
import java.util.Objects;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AJB {
    private final String EW;
    private final URL NP;
    private final String Zd;
    private final String lc;

    private AJB(String str, String str2, String str3, String str4) throws MalformedURLException {
        this.EW = str2;
        this.NP = new URL(str);
        this.lc = str3;
        this.Zd = str4;
    }

    public String EW() {
        return this.EW;
    }

    public String NP() {
        return this.lc;
    }

    public JSONObject Zd() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("apiFramework", CampaignEx.KEY_OMID);
            jSONObject.put("javascriptResourceUrl", this.NP.toString());
            if (!TextUtils.isEmpty(this.EW)) {
                jSONObject.put("vendorKey", this.EW);
            }
            if (!TextUtils.isEmpty(this.lc)) {
                jSONObject.put("verificationParameters", this.lc);
            }
            if (!TextUtils.isEmpty(this.Zd)) {
                jSONObject.put("verificationNotExecuted", this.Zd);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AJB)) {
            return false;
        }
        AJB ajb = (AJB) obj;
        if (!EW(this.EW, ajb.EW) || !EW(this.NP, ajb.NP) || !EW(this.lc, ajb.lc)) {
            return false;
        }
        return EW(this.Zd, ajb.Zd);
    }

    public int hashCode() {
        int i;
        int i2;
        String str = this.EW;
        int i3 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int hashCode = ((i * 31) + this.NP.hashCode()) * 31;
        String str2 = this.lc;
        if (str2 != null) {
            i2 = str2.hashCode();
        } else {
            i2 = 0;
        }
        int i4 = (hashCode + i2) * 31;
        String str3 = this.Zd;
        if (str3 != null) {
            i3 = str3.hashCode();
        }
        return i4 + i3;
    }

    public URL lc() {
        return this.NP;
    }

    private boolean EW(Object obj, Object obj2) {
        return Objects.equals(obj, obj2);
    }

    public static AJB EW(String str, String str2, String str3, String str4, String str5) {
        if (CampaignEx.KEY_OMID.equalsIgnoreCase(str) && !TextUtils.isEmpty(str2)) {
            try {
                return new AJB(str2, str3, str4, str5);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    public static AJB EW(JSONObject jSONObject) {
        try {
            String optString = jSONObject.optString("apiFramework");
            String optString2 = jSONObject.optString("javascriptResourceUrl");
            if (CampaignEx.KEY_OMID.equalsIgnoreCase(optString) && !TextUtils.isEmpty(optString2)) {
                return new AJB(optString2, jSONObject.optString("vendorKey"), jSONObject.optString("verificationParameters"), jSONObject.optString("verificationNotExecuted"));
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static Set<AJB> EW(JSONArray jSONArray) {
        HashSet hashSet = new HashSet();
        if (jSONArray == null) {
            return hashSet;
        }
        for (int i = 0; i < jSONArray.length(); i++) {
            try {
                hashSet.add(EW(jSONArray.getJSONObject(i)));
            } catch (Throwable unused) {
            }
        }
        return hashSet;
    }
}
