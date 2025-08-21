package com.bytedance.sdk.openadsdk.core.dms.EW;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.core.dms.NP.lc;
import com.bytedance.sdk.openadsdk.utils.jio;
import java.util.List;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class NP {
    public int EW;
    protected final Context NP;
    protected double Zd;
    public EW bTk;
    protected int lc;
    public int oA;

    /* loaded from: classes.dex */
    public static class EW {
        public int EW;
        public int NP;
        public boolean lc;
    }

    public NP(Context context, int i, int i2) {
        this.lc = 0;
        this.Zd = 0.0d;
        if (i2 > 0 && i > 0) {
            this.Zd = i / i2;
        }
        float oA = jio.oA(context);
        if (oA != 0.0f && i > 0) {
            this.lc = (int) (i / oA);
        }
        this.NP = context.getApplicationContext();
    }

    public abstract com.bytedance.sdk.openadsdk.core.dms.EW EW(String str, List<lc> list);

    public void EW(Exception exc, int i) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("exception", exc.getMessage());
            jSONObject.put("error_code", i);
            com.bytedance.sdk.openadsdk.Wd.lc.EW().EW("load_vast", jSONObject);
        } catch (Exception unused) {
        }
    }

    public String NP(String str, List<lc> list) {
        String str2;
        com.bytedance.sdk.component.oIF.NP EW2;
        int i = this.EW;
        if (i >= 5) {
            return null;
        }
        this.EW = i + 1;
        if (str == null) {
            return null;
        }
        try {
            com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
            lc.NP(str);
            EW2 = lc.EW();
            str2 = EW2.Zd();
        } catch (Exception e) {
            e = e;
            str2 = null;
        }
        try {
            EW2.EW();
        } catch (Exception e2) {
            e = e2;
            EW(e, 0);
            if (!list.isEmpty()) {
                lc.NP(list, com.bytedance.sdk.openadsdk.core.dms.EW.EW.WRAPPER_TIMEOUT, -1L, null);
            }
            return str2;
        }
        return str2;
    }

    public boolean EW(@Nullable String str) {
        if (TextUtils.isEmpty(str)) {
            return true;
        }
        try {
            return Integer.parseInt(str) < 2;
        } catch (NumberFormatException unused) {
            return true;
        }
    }
}
