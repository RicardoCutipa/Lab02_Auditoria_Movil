package com.bytedance.sdk.component.EW;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.bytedance.sdk.component.EW.oIF;
import com.snaptube.ads.mraid.SnapAdConstants;
import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class EW {
    protected Context EW;
    protected dms NP;
    protected Handler Zd = new Handler(Looper.getMainLooper());
    protected volatile boolean bTk = false;
    private final Map<String, oIF> dZO = new HashMap();
    protected dZO lc;
    protected String oA;
    oIF oIF;

    public abstract Context EW(AJB ajb);

    public abstract String EW();

    public abstract void EW(String str);

    public void NP() {
        this.oIF.EW();
        for (oIF oif : this.dZO.values()) {
            oif.EW();
        }
        this.Zd.removeCallbacksAndMessages(null);
        this.bTk = true;
    }

    public abstract void NP(AJB ajb);

    public void invokeMethod(final String str) {
        if (this.bTk) {
            return;
        }
        this.Zd.post(new Runnable() { // from class: com.bytedance.sdk.component.EW.EW.1
            @Override // java.lang.Runnable
            public void run() {
                Mw mw;
                if (!EW.this.bTk) {
                    try {
                        mw = EW.this.EW(new JSONObject(str));
                    } catch (Exception unused) {
                        mw = null;
                    }
                    if (Mw.EW(mw)) {
                        Objects.toString(mw);
                        if (mw != null) {
                            EW.this.NP(rkJ.EW(new UtC(mw.EW, "Failed to parse invocation.")), mw);
                            return;
                        }
                        return;
                    }
                    EW.this.EW(mw);
                }
            }
        });
    }

    public void EW(String str, Mw mw) {
        EW(str);
    }

    public final void EW(Mw mw) {
        String EW;
        if (this.bTk || (EW = EW()) == null) {
            return;
        }
        oIF NP = NP(mw.oIF);
        if (NP == null) {
            mw.toString();
            if (this.NP != null) {
                EW();
            }
            NP(rkJ.EW(new UtC(-4, "Namespace " + mw.oIF + " unknown.")), mw);
            return;
        }
        bTk btk = new bTk();
        btk.NP = EW;
        btk.EW = this.EW;
        btk.lc = NP;
        try {
            oIF.EW EW2 = NP.EW(mw, btk);
            if (EW2 == null) {
                mw.toString();
                if (this.NP != null) {
                    EW();
                }
                NP(rkJ.EW(new UtC(-2, "Function " + mw.Zd + " is not registered.")), mw);
                return;
            }
            if (EW2.EW) {
                NP(EW2.NP, mw);
            }
            if (this.NP != null) {
                EW();
            }
        } catch (Exception e) {
            mw.toString();
            NP(rkJ.EW(e), mw);
        }
    }

    public final void NP(String str, Mw mw) {
        JSONObject jSONObject;
        if (this.bTk || TextUtils.isEmpty(mw.bTk)) {
            return;
        }
        if (!str.startsWith("{") || !str.endsWith("}")) {
            seu.EW(new IllegalArgumentException("Illegal callback data: ".concat(str)));
        }
        try {
            jSONObject = new JSONObject(str);
        } catch (Exception unused) {
            jSONObject = new JSONObject();
        }
        EW(Jjt.EW().EW("__msg_type", "callback").EW("__callback_id", mw.bTk).EW("__params", jSONObject).NP(), mw);
    }

    private oIF NP(String str) {
        if (!TextUtils.equals(str, this.oA) && !TextUtils.isEmpty(str)) {
            return this.dZO.get(str);
        }
        return this.oIF;
    }

    public final void EW(AJB ajb, phC phc) {
        this.EW = EW(ajb);
        this.lc = ajb.Zd;
        this.NP = ajb.seu;
        this.oIF = new oIF(ajb, this, phc);
        this.oA = ajb.YB;
        NP(ajb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public Mw EW(JSONObject jSONObject) {
        String str;
        if (this.bTk) {
            return null;
        }
        String optString = jSONObject.optString("__callback_id");
        String optString2 = jSONObject.optString("func");
        if (EW() == null) {
            return null;
        }
        try {
            String string = jSONObject.getString("__msg_type");
            String str2 = "";
            Object opt = jSONObject.opt(SnapAdConstants.KEY_PARAMS);
            if (opt != null) {
                if (opt instanceof JSONObject) {
                    str = String.valueOf((JSONObject) opt);
                    String string2 = jSONObject.getString("JSSDK");
                    String optString3 = jSONObject.optString("namespace");
                    return Mw.EW().EW(string2).NP(string).lc(optString2).Zd(str).oA(optString).bTk(optString3).oIF(jSONObject.optString("__iframe_url")).EW();
                } else if (opt instanceof String) {
                    str2 = (String) opt;
                } else {
                    str2 = String.valueOf(opt);
                }
            }
            str = str2;
            String string22 = jSONObject.getString("JSSDK");
            String optString32 = jSONObject.optString("namespace");
            return Mw.EW().EW(string22).NP(string).lc(optString2).Zd(str).oA(optString).bTk(optString32).oIF(jSONObject.optString("__iframe_url")).EW();
        } catch (JSONException unused) {
            return Mw.EW(optString, -1);
        }
    }
}
