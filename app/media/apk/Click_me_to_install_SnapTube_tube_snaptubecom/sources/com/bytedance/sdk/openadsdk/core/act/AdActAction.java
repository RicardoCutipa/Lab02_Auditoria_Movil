package com.bytedance.sdk.openadsdk.core.act;

import android.content.Context;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.browser.customtabs.CustomTabsCallback;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.core.model.AJB;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.core.model.rHn;
import com.bytedance.sdk.openadsdk.core.seu;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.WDI;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.HashMap;
import java.util.Map;
import o.p32;
import o.q91;
import o.w91;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class AdActAction {
    private Long Jjt;
    private BindCustomTabsServiceCallback Mw;
    private Context NP;
    private String Zd;
    private ActServiceConnection dZO;
    private UtC lc;
    private String oA;
    private w91 oIF;
    private q91 bTk = null;
    private boolean seu = false;
    private boolean AJB = false;
    private boolean YB = false;
    private boolean ypP = false;
    private boolean dms = false;
    private long Wd = 0;
    private NP PS = new NP() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1
        @Override // com.bytedance.sdk.openadsdk.core.act.NP
        public void EW(final q91 q91Var) {
            if (!MP.oA()) {
                MP.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.1.1
                    @Override // java.lang.Runnable
                    public void run() {
                        AdActAction.this.EW(q91Var);
                    }
                });
            } else {
                AdActAction.this.EW(q91Var);
            }
        }

        @Override // com.bytedance.sdk.openadsdk.core.act.NP
        public void EW() {
            AdActAction.this.bTk = null;
            AdActAction.this.dZO = null;
            AdActAction.this.oIF = null;
        }
    };
    public p32 EW = new PAGEngagementSignalsCallback();
    private CustomTabsCallback UtC = new PAGCustomTabsCallback();

    /* loaded from: classes.dex */
    public interface BindCustomTabsServiceCallback {
        void onBindFail(int i, String str);

        void onBindSuccess(w91 w91Var);
    }

    /* loaded from: classes.dex */
    public class PAGCustomTabsCallback extends CustomTabsCallback {
        public PAGCustomTabsCallback() {
        }

        @Override // androidx.browser.customtabs.CustomTabsCallback
        public void onNavigationEvent(int i, @Nullable Bundle bundle) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 6) {
                            AdActAction.this.EW();
                            if (!AdActAction.this.dms && AdActAction.this.lc != null && !AdActAction.this.YB && !AdActAction.this.AJB && AdActAction.this.Jjt != null) {
                                com.bytedance.sdk.openadsdk.Zd.lc.EW(AdActAction.this.lc, WDI.EW(AdActAction.this.lc), SystemClock.elapsedRealtime() - AdActAction.this.Jjt.longValue(), 0, 1);
                                return;
                            }
                            return;
                        }
                        return;
                    } else if (!AdActAction.this.YB && AdActAction.this.lc != null) {
                        try {
                            JSONObject jSONObject = new JSONObject();
                            jSONObject.putOpt("render_type", "h5");
                            jSONObject.putOpt("render_type_2", 0);
                            jSONObject.put("url", AdActAction.this.oA);
                            jSONObject.put("preload_h5_type", AdActAction.this.lc.MOF());
                            AdActAction.this.EW("load_fail", jSONObject, 0L);
                            AdActAction.this.YB = true;
                            return;
                        } catch (Throwable th) {
                            ypP.EW("AdActAction", th.getMessage());
                            return;
                        }
                    } else {
                        return;
                    }
                } else if (!AdActAction.this.AJB && AdActAction.this.Jjt != null && AdActAction.this.lc != null) {
                    long longValue = AdActAction.this.Jjt.longValue() - SystemClock.elapsedRealtime();
                    JSONObject jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("first_page", true);
                        jSONObject2.putOpt("render_type", "h5");
                        jSONObject2.putOpt("render_type_2", 0);
                        jSONObject2.put("url", AdActAction.this.oA);
                        jSONObject2.put("preload_h5_type", AdActAction.this.lc.MOF());
                        AdActAction.this.EW("load_finish", jSONObject2, longValue);
                        AdActAction.this.AJB = true;
                        return;
                    } catch (Throwable th2) {
                        ypP.EW("AdActAction", th2.getMessage());
                        return;
                    }
                } else {
                    return;
                }
            }
            AdActAction.this.Jjt = Long.valueOf(SystemClock.elapsedRealtime());
            if (!AdActAction.this.ypP && AdActAction.this.lc != null) {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    jSONObject3.putOpt("render_type", "h5");
                    jSONObject3.putOpt("render_type_2", 0);
                    AdActAction.this.EW("load_start", jSONObject3, 0L);
                    AdActAction.this.ypP = true;
                } catch (Throwable th3) {
                    ypP.EW("AdActAction", th3.getMessage());
                }
            }
        }
    }

    /* loaded from: classes.dex */
    public class PAGEngagementSignalsCallback implements p32 {
        public PAGEngagementSignalsCallback() {
        }

        @Override // o.p32
        public void onGreatestScrollPercentageIncreased(int i, @NonNull Bundle bundle) {
        }

        @Override // o.p32
        public void onSessionEnded(boolean z, @NonNull Bundle bundle) {
        }

        @Override // o.p32
        public void onVerticalScrollEvent(boolean z, @NonNull Bundle bundle) {
            int i;
            AdActAction.this.Wd = System.currentTimeMillis();
            if (AdActAction.this.lc != null && !AdActAction.this.seu) {
                try {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("url", AdActAction.this.oA);
                    jSONObject.put("down_time", AdActAction.this.Wd);
                    long currentTimeMillis = System.currentTimeMillis();
                    jSONObject.put("up_time", currentTimeMillis);
                    com.bytedance.sdk.openadsdk.Zd.lc.NP(AdActAction.this.lc, WDI.EW(AdActAction.this.lc), "in_web_click", jSONObject, currentTimeMillis - AdActAction.this.Wd);
                } catch (Throwable th) {
                    ypP.EW("AdActAction", th.getMessage());
                }
                if (!TextUtils.isEmpty(UtC.EW(AdActAction.this.NP, AdActAction.this.lc))) {
                    AJB.EW EW = new AJB.EW().NP(AdActAction.this.Wd).EW(System.currentTimeMillis());
                    if (seu.NP().EW()) {
                        i = 1;
                    } else {
                        i = 2;
                    }
                    com.bytedance.sdk.openadsdk.Zd.lc.EW("click", AdActAction.this.lc, EW.NP(i).lc(jio.oIF(AdActAction.this.NP)).EW(jio.oA(AdActAction.this.NP)).NP(jio.bTk(AdActAction.this.NP)).EW(), WDI.EW(AdActAction.this.lc), true, (Map<String, Object>) new HashMap(), 2);
                }
                AdActAction.this.seu = true;
            }
        }
    }

    public AdActAction(Context context, UtC utC, String str, String str2) {
        this.NP = context;
        this.lc = utC;
        this.Zd = str;
        this.oA = str2;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(q91 q91Var) {
        this.bTk = q91Var;
        this.oIF = q91Var.c(this.UtC);
        com.bytedance.sdk.openadsdk.Wd.EW.NP EW = EW(9);
        try {
            w91 w91Var = this.oIF;
            Bundle bundle = Bundle.EMPTY;
            if (w91Var.g(bundle)) {
                boolean h = this.oIF.h(this.EW, bundle);
                EW.lc(1);
                EW.EW(1);
                if (h) {
                    EW.Zd(1);
                    EW.NP(1);
                } else {
                    EW.NP(0);
                }
            } else {
                EW.lc(0);
                EW.EW(0);
            }
            com.bytedance.sdk.openadsdk.Zd.lc.EW(EW);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback = this.Mw;
            if (bindCustomTabsServiceCallback != null) {
                bindCustomTabsServiceCallback.onBindSuccess(this.oIF);
            }
        } catch (Throwable th) {
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.Mw;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(11, th.getMessage());
            }
        }
    }

    public void EW(BindCustomTabsServiceCallback bindCustomTabsServiceCallback) {
        this.Mw = bindCustomTabsServiceCallback;
        if (this.NP == null || this.lc == null) {
            return;
        }
        try {
            com.bytedance.sdk.openadsdk.Zd.lc.EW(EW(8));
            String EW = EW.EW(this.NP);
            if (EW == null) {
                return;
            }
            ActServiceConnection actServiceConnection = new ActServiceConnection(this.PS);
            this.dZO = actServiceConnection;
            q91.a(this.NP, EW, actServiceConnection);
        } catch (Throwable th) {
            String message = th.getMessage();
            ypP.EW("AdActAction", message);
            BindCustomTabsServiceCallback bindCustomTabsServiceCallback2 = this.Mw;
            if (bindCustomTabsServiceCallback2 != null) {
                bindCustomTabsServiceCallback2.onBindFail(10, message);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW() {
        try {
            ActServiceConnection actServiceConnection = this.dZO;
            if (actServiceConnection == null) {
                return;
            }
            this.NP.unbindService(actServiceConnection);
            this.bTk = null;
            this.oIF = null;
            this.dZO = null;
        } catch (Throwable th) {
            ypP.EW("AdActAction", th.getMessage());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, final JSONObject jSONObject, final long j) {
        if (this.lc == null || TextUtils.isEmpty(str)) {
            return;
        }
        long currentTimeMillis = System.currentTimeMillis();
        UtC utC = this.lc;
        com.bytedance.sdk.openadsdk.Zd.lc.EW(currentTimeMillis, utC, WDI.EW(utC), str, new com.bytedance.sdk.openadsdk.Wd.lc.EW() { // from class: com.bytedance.sdk.openadsdk.core.act.AdActAction.2
            @Override // com.bytedance.sdk.openadsdk.Wd.lc.EW
            public JSONObject EW() {
                JSONObject jSONObject2;
                Throwable th;
                try {
                    jSONObject.put("is_playable", rHn.NP(AdActAction.this.lc) ? 1 : 0);
                    jSONObject.put("usecache", com.bytedance.sdk.openadsdk.core.Wd.lc.EW.EW().EW(AdActAction.this.lc) ? 1 : 0);
                    jSONObject2 = new JSONObject();
                    try {
                        jSONObject2.put("ad_extra_data", jSONObject.toString());
                        long j2 = j;
                        if (j2 > 0) {
                            jSONObject2.put(IntentUtil.DURATION, j2);
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        ypP.EW("AdActAction", th.getMessage());
                        return jSONObject2;
                    }
                } catch (Throwable th3) {
                    jSONObject2 = null;
                    th = th3;
                }
                return jSONObject2;
            }
        });
    }

    private com.bytedance.sdk.openadsdk.Wd.EW.NP EW(int i) {
        com.bytedance.sdk.openadsdk.Wd.EW.NP np = new com.bytedance.sdk.openadsdk.Wd.EW.NP();
        np.EW(this.Zd);
        np.EW(this.lc);
        np.NP(WDI.EW(this.lc));
        np.EW(i);
        np.EW(false);
        np.NP(8);
        return np;
    }
}
