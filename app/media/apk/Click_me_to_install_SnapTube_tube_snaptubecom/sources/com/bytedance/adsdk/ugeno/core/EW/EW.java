package com.bytedance.adsdk.ugeno.core.EW;

import android.util.Log;
import com.bytedance.adsdk.ugeno.NP.lc;
import com.bytedance.adsdk.ugeno.Zd.NP;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.sdk.component.uchain.action.EventChainAction;
import com.bytedance.sdk.component.uchain.listener.ICustomRouter;
import com.bytedance.sdk.component.uchain.listener.IEventChainLifeCycleListener;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements ypP {
    private ypP EW;
    private String NP;
    private JSONObject Zd;
    private volatile C0093EW oA;
    private boolean lc = true;
    private boolean bTk = false;

    /* renamed from: com.bytedance.adsdk.ugeno.core.EW.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0093EW implements ICustomRouter {
        ypP.EW EW;
        private ypP.NP Zd;
        private AJB lc;

        public C0093EW() {
        }

        public void EW(AJB ajb) {
            this.lc = ajb;
        }

        public void EW(ypP.NP np) {
            this.Zd = np;
        }

        public void EW(ypP.EW ew) {
            this.EW = ew;
        }
    }

    public EW(ypP ypp) {
        this.EW = ypp;
    }

    private void lc(AJB ajb, ypP.NP np, ypP.EW ew) {
        if (this.oA == null) {
            this.oA = NP();
        }
        this.oA.EW(ajb);
        this.oA.EW(np);
        this.oA.EW(ew);
        JSONObject lc = ajb.lc();
        if (lc == null) {
            return;
        }
        new EventChainAction.Builder(lc.optString("type")).setChainData(this.Zd).setEventChainLifeCycleListener(new IEventChainLifeCycleListener() { // from class: com.bytedance.adsdk.ugeno.core.EW.EW.1
        }).build().run();
    }

    public void EW(JSONObject jSONObject) {
        this.Zd = jSONObject;
    }

    public void NP(boolean z) {
        this.bTk = z;
    }

    private void NP(AJB ajb, ypP.NP np, ypP.EW ew) {
        ypP ypp = this.EW;
        if (ypp == null) {
            return;
        }
        ypp.EW(ajb, np, ew);
    }

    public void EW(String str) {
        this.NP = str;
    }

    public void EW(boolean z) {
        this.lc = z;
    }

    private C0093EW NP() {
        if (this.oA != null) {
            return this.oA;
        }
        synchronized (C0093EW.class) {
            try {
                if (this.oA != null) {
                    return this.oA;
                }
                this.oA = new C0093EW();
                return this.oA;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public boolean EW() {
        String str;
        return this.lc && (str = this.NP) != null && "3".compareTo(str) <= 0 && this.Zd != null;
    }

    @Override // com.bytedance.adsdk.ugeno.core.ypP
    public void EW(AJB ajb, ypP.NP np, ypP.EW ew) {
        if (EW()) {
            lc(ajb, np, ew);
        } else {
            NP(ajb, np, ew);
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ypP
    public void EW(lc lcVar, String str, NP.EW ew) {
        ypP ypp = this.EW;
        if (ypp == null) {
            return;
        }
        ypp.EW(lcVar, str, ew);
        Log.d("UGenEvent", "onUGenEvent: ");
    }
}
