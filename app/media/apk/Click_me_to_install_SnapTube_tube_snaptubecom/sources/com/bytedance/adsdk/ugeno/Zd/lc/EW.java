package com.bytedance.adsdk.ugeno.Zd.lc;

import android.content.Context;
import android.text.TextUtils;
import com.bytedance.adsdk.ugeno.Zd.NP;
import com.bytedance.adsdk.ugeno.Zd.bTk;
import com.bytedance.adsdk.ugeno.Zd.oIF;
import io.reactivex.annotations.SchedulerSupport;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public abstract class EW {
    protected oIF EW;
    protected com.bytedance.adsdk.ugeno.NP.lc NP;
    protected NP.EW Zd;
    protected String bTk;
    protected Context dZO;
    protected com.bytedance.adsdk.ugeno.Zd.NP lc;
    protected Map<String, String> oA;
    protected String oIF;

    /* renamed from: com.bytedance.adsdk.ugeno.Zd.lc.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0090EW {
        public static EW EW(Context context, com.bytedance.adsdk.ugeno.NP.lc lcVar, JSONObject jSONObject, JSONObject jSONObject2) {
            com.bytedance.adsdk.ugeno.Zd.NP EW;
            NP.EW EW2;
            if (lcVar == null || jSONObject == null || (EW = com.bytedance.adsdk.ugeno.Zd.NP.EW(jSONObject, jSONObject2)) == null || (EW2 = EW.EW()) == null) {
                return null;
            }
            if (TextUtils.equals(EW2.EW(), SchedulerSupport.CUSTOM)) {
                NP np = new NP(context);
                np.EW(lcVar);
                np.EW(EW);
                np.EW();
                return np;
            }
            com.bytedance.adsdk.ugeno.Zd.lc EW3 = bTk.EW(EW2.NP());
            if (EW3 == null) {
                return null;
            }
            EW EW4 = EW3.EW(context);
            EW4.EW(lcVar);
            EW4.EW(EW);
            EW4.EW();
            return EW4;
        }
    }

    public EW(Context context) {
        this.dZO = context;
    }

    public void EW() {
        this.Zd = this.lc.EW();
        com.bytedance.adsdk.ugeno.Zd.NP np = this.lc;
        if (np == null) {
            return;
        }
        NP.EW EW = np.EW();
        this.Zd = EW;
        if (EW == null) {
            return;
        }
        this.oA = EW.lc();
        this.bTk = this.Zd.NP();
        this.oIF = this.Zd.EW();
    }

    public abstract boolean EW(Object... objArr);

    public String NP() {
        return this.bTk;
    }

    public void EW(com.bytedance.adsdk.ugeno.NP.lc lcVar) {
        this.NP = lcVar;
    }

    public void EW(com.bytedance.adsdk.ugeno.Zd.NP np) {
        this.lc = np;
    }

    public void EW(oIF oif) {
        this.EW = oif;
    }
}
