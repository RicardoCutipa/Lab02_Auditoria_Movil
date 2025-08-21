package com.bytedance.sdk.openadsdk.du.EW;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.widget.FrameLayout;
import androidx.annotation.MainThread;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.du.EW.EW;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.ypP.oA;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class Zd {
    private static volatile Zd NP;
    private final Handler EW;
    private int lc = 0;
    private int Zd = 2;
    private int oA = 3600000;
    private final ArrayList<NP> bTk = new ArrayList<>();

    private Zd() {
        MP.NP(new dZO("pag_pre_render_init") { // from class: com.bytedance.sdk.openadsdk.du.EW.Zd.1
            @Override // java.lang.Runnable
            public void run() {
                Zd.this.lc = com.bytedance.sdk.openadsdk.fg.EW.EW("plb_pre_render_enable", 0);
                Zd.this.Zd = com.bytedance.sdk.openadsdk.fg.EW.EW("plb_pre_render_max_count", 2);
                if (Zd.this.Zd <= 0 || Zd.this.Zd > 4) {
                    Zd.this.Zd = 2;
                }
                Zd.this.oA = com.bytedance.sdk.openadsdk.fg.EW.EW("plb_pre_render_alive_time", 3600000);
                if (Zd.this.oA <= 0 || Zd.this.oA > 3600000) {
                    Zd.this.oA = 3600000;
                }
            }
        });
        this.EW = new Handler(Looper.getMainLooper(), new Handler.Callback() { // from class: com.bytedance.sdk.openadsdk.du.EW.Zd.2
            @Override // android.os.Handler.Callback
            public boolean handleMessage(@NonNull Message message) {
                if (message.obj instanceof NP) {
                    Zd.this.bTk.remove(message.obj);
                    ((NP) message.obj).Zd();
                    return true;
                }
                return false;
            }
        });
    }

    public static Zd EW() {
        if (NP == null) {
            synchronized (Zd.class) {
                try {
                    if (NP == null) {
                        NP = new Zd();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return NP;
    }

    public boolean NP() {
        return this.lc == 1;
    }

    @MainThread
    public void EW(@Nullable final UtC utC) {
        if (NP() && utC != null && rHn.bTk(utC)) {
            final String xU = utC.xU();
            if (TextUtils.isEmpty(xU)) {
                return;
            }
            MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.du.EW.Zd.3
                @Override // java.lang.Runnable
                public void run() {
                    try {
                        if (Zd.this.bTk.size() >= Zd.this.Zd) {
                            Zd.this.bTk.size();
                            NP np = (NP) Zd.this.bTk.remove(0);
                            if (np != null) {
                                Zd.this.EW.removeMessages(np.dZO().hashCode());
                                np.Zd();
                            }
                        }
                        utC.AJB(true);
                        Context EW = PS.EW();
                        UtC utC2 = utC;
                        final NP np2 = new NP(EW, utC2, utC2.Prr(), true, new FrameLayout(PS.EW()), xU);
                        Zd.this.bTk.add(np2);
                        np2.oIF();
                        Message obtain = Message.obtain();
                        obtain.what = xU.hashCode();
                        obtain.obj = np2;
                        Zd.this.EW.sendMessageDelayed(obtain, Zd.this.oA);
                        np2.EW(new EW.InterfaceC0171EW() { // from class: com.bytedance.sdk.openadsdk.du.EW.Zd.3.1
                            @Override // com.bytedance.sdk.openadsdk.du.EW.EW.InterfaceC0171EW
                            public void EW() {
                                Zd.this.EW.removeMessages(xU.hashCode());
                                Zd.this.bTk.remove(np2);
                                np2.Zd();
                            }
                        });
                        UtC utC3 = utC;
                        com.bytedance.sdk.openadsdk.Zd.lc.EW(utC3, WDI.lc(utC3.DF().getDurationSlotType()), "PL_start_pre_render", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.du.EW.Zd.3.2
                            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                            public JSONObject EW() {
                                JSONObject jSONObject = new JSONObject();
                                try {
                                    jSONObject.put("is_pre_render", 1);
                                } catch (JSONException unused) {
                                }
                                return jSONObject;
                            }
                        });
                    } catch (Throwable th) {
                        th.getMessage();
                    }
                }
            });
        }
    }

    @MainThread
    public NP EW(@NonNull UtC utC, FrameLayout frameLayout, oA oAVar) {
        NP np;
        if (NP() && utC.DF() != null && !TextUtils.isEmpty(utC.DF().getBidAdm()) && rHn.bTk(utC) && frameLayout != null) {
            String xU = utC.xU();
            if (TextUtils.isEmpty(xU)) {
                return null;
            }
            int i = 0;
            while (true) {
                if (i >= this.bTk.size()) {
                    i = -1;
                    np = null;
                    break;
                }
                np = this.bTk.get(i);
                if (xU.equals(np.dZO())) {
                    break;
                }
                i++;
            }
            if (np != null) {
                this.EW.removeMessages(xU.hashCode());
                this.bTk.remove(i);
                this.bTk.size();
                utC.AJB(true);
                np.EW(frameLayout, oAVar);
                com.bytedance.sdk.openadsdk.Zd.lc.EW(utC, WDI.lc(utC.DF().getDurationSlotType()), "PL_use_pre_render", new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.du.EW.Zd.4
                    @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
                    public JSONObject EW() {
                        JSONObject jSONObject = new JSONObject();
                        try {
                            jSONObject.put("is_pre_render", 1);
                        } catch (JSONException unused) {
                        }
                        return jSONObject;
                    }
                });
                return np;
            }
        }
        return null;
    }
}
