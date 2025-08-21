package com.bytedance.sdk.openadsdk.core.ypP.lc;

import android.content.Context;
import android.os.Looper;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.adsdk.ugeno.NP.lc;
import com.bytedance.adsdk.ugeno.Zd.NP;
import com.bytedance.adsdk.ugeno.core.AJB;
import com.bytedance.adsdk.ugeno.core.dms;
import com.bytedance.adsdk.ugeno.core.seu;
import com.bytedance.adsdk.ugeno.core.ypP;
import com.bytedance.sdk.openadsdk.core.ypP.oA.Zd;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements dms, ypP {
    private final Context EW;
    private lc<View> NP;
    private dms Zd;
    private InterfaceC0170EW lc;

    /* renamed from: com.bytedance.sdk.openadsdk.core.ypP.lc.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0170EW {
        void EW(AJB ajb);
    }

    public EW(Context context) {
        this.EW = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(JSONObject jSONObject, JSONObject jSONObject2, Zd zd) {
        try {
            seu seuVar = new seu(this.EW);
            lc<View> EW = seuVar.EW(jSONObject);
            this.NP = EW;
            if (EW == null) {
                if (zd != null) {
                    zd.EW(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, "ugen render fail");
                    return;
                }
                return;
            }
            View seu = EW.seu();
            if (seu != null) {
                seu.setOnClickListener(new View.OnClickListener() { // from class: com.bytedance.sdk.openadsdk.core.ypP.lc.EW.2
                    @Override // android.view.View.OnClickListener
                    public void onClick(View view) {
                    }
                });
            }
            seuVar.EW((ypP) this);
            seuVar.EW((dms) this);
            if (jSONObject2 != null) {
                try {
                    jSONObject2.put("language", com.bytedance.sdk.openadsdk.core.ypP.NP());
                    jSONObject2.put("os", "Android");
                } catch (JSONException unused) {
                }
            }
            seuVar.NP(jSONObject2);
            if (zd != null) {
                zd.EW(this.NP);
            }
        } catch (Exception e) {
            if (zd != null) {
                zd.EW(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, "ugen render fail exception is" + e.getMessage());
            }
        }
    }

    @Override // com.bytedance.adsdk.ugeno.core.ypP
    public void EW(lc lcVar, String str, NP.EW ew) {
    }

    public void EW(final JSONObject jSONObject, final JSONObject jSONObject2, final Zd zd) {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            NP(jSONObject, jSONObject2, zd);
        } else {
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.ypP.lc.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    EW.this.NP(jSONObject, jSONObject2, zd);
                }
            });
        }
    }

    public void EW(InterfaceC0170EW interfaceC0170EW) {
        this.lc = interfaceC0170EW;
    }

    public void EW(dms dmsVar) {
        this.Zd = dmsVar;
    }

    @Override // com.bytedance.adsdk.ugeno.core.ypP
    public void EW(AJB ajb, ypP.NP np, ypP.EW ew) {
        InterfaceC0170EW interfaceC0170EW;
        if (ajb == null) {
            return;
        }
        if ((ajb.NP() == 1 || ajb.NP() == 4) && (interfaceC0170EW = this.lc) != null) {
            interfaceC0170EW.EW(ajb);
        }
        if (np == null || ajb.Zd() == null) {
            return;
        }
        np.EW(ajb.Zd());
    }

    @Override // com.bytedance.adsdk.ugeno.core.dms
    public void EW(lc lcVar, MotionEvent motionEvent) {
        dms dmsVar = this.Zd;
        if (dmsVar != null) {
            dmsVar.EW(lcVar, motionEvent);
        }
    }
}
