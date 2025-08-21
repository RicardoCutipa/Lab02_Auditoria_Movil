package com.bytedance.sdk.openadsdk.Zd;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class PS implements com.bytedance.sdk.openadsdk.Zd.Zd.oA {
    private String EW;
    private UtC NP;
    private Boolean Zd;
    private JSONObject bTk;
    private JSONArray dZO;
    private Boolean lc;
    private Boolean oA;
    private JSONArray oIF;

    public PS(int i, String str, UtC utC) {
        Boolean bool = Boolean.FALSE;
        this.lc = bool;
        this.Zd = bool;
        this.oA = bool;
        this.EW = str;
        this.NP = utC;
        this.bTk = new JSONObject();
        this.oIF = new JSONArray();
        this.dZO = new JSONArray();
        EW(this.bTk, "webview_source", Integer.valueOf(i));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean PS() {
        if (!this.oA.booleanValue()) {
            if (!this.Zd.booleanValue() || !this.lc.booleanValue()) {
                return false;
            }
            return true;
        }
        return true;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.lc
    public void AJB() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.4
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS.this.EW(jSONObject, "type", "native_enterForeground");
                PS ps = PS.this;
                ps.EW(ps.oIF, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.Zd
    public void Jjt() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.16
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "render_failed", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.Zd
    public void Mw() {
        try {
            com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.17
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                    PS ps = PS.this;
                    ps.EW(ps.bTk, "render_did_finish", jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.NP
    public void Wd() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.15
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "no_native_render", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.oA
    public void YB() {
        this.lc = Boolean.TRUE;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.lc
    public void dZO() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.2
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "native_endcard_close", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.NP
    public void dms() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.14
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "native_render_end", jSONObject);
                long currentTimeMillis2 = System.currentTimeMillis();
                JSONObject jSONObject2 = new JSONObject();
                PS.this.EW(jSONObject2, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis2));
                PS ps2 = PS.this;
                ps2.EW(ps2.bTk, "render_success", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.lc
    public void oIF() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.30
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "native_endcard_show", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.lc
    public void seu() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.3
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS.this.EW(jSONObject, "type", "native_enterBackground");
                PS ps = PS.this;
                ps.EW(ps.oIF, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.oA
    public void ypP() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.10
            @Override // java.lang.Runnable
            public void run() {
                if (!PS.this.PS()) {
                    return;
                }
                if (PS.this.oIF != null && PS.this.oIF.length() != 0) {
                    try {
                        PS.this.bTk.put("native_switchBackgroundAndForeground", PS.this.oIF);
                    } catch (Exception unused) {
                    }
                }
                if (PS.this.dZO != null && PS.this.dZO.length() != 0) {
                    try {
                        PS.this.bTk.put("intercept_source", PS.this.dZO);
                    } catch (Exception unused2) {
                    }
                }
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("webview_time_track", PS.this.bTk);
                } catch (JSONException e) {
                    com.bytedance.sdk.component.utils.ypP.EW("WebviewTimeTrack", "trySendTrackInfo json error", e);
                }
                if (com.bytedance.sdk.openadsdk.core.seu.NP().PS() && PS.this.bTk != null) {
                    JSONObject unused3 = PS.this.bTk;
                }
                lc.NP(PS.this.NP, PS.this.EW, "webview_time_track", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.Zd
    public void NP() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.12
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "render_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.lc
    public void Zd() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.26
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "native_render_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void bTk() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.28
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "webview_load_success", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.NP
    public void lc() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.25
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "native_render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void oA() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.27
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, "webview_load_start", (Object) jSONObject, false);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.EW
    public void oIF(final String str) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.22
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void NP(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.6
            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.isEmpty(str) && j2 >= j) {
                    JSONObject jSONObject = new JSONObject();
                    PS.this.EW(jSONObject, "start_ts", Long.valueOf(j));
                    PS.this.EW(jSONObject, "end_ts", Long.valueOf(j2));
                    PS.this.EW(jSONObject, "intercept_type", Integer.valueOf(i));
                    PS.this.EW(jSONObject, "type", "intercept_js");
                    PS.this.EW(jSONObject, "url", str);
                    PS.this.EW(jSONObject, IntentUtil.DURATION, Long.valueOf(j2 - j));
                    PS ps = PS.this;
                    ps.EW(ps.dZO, jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.EW
    public void Zd(final String str) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.18
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.EW
    public void bTk(final String str) {
        try {
            com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.20
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                    PS ps = PS.this;
                    ps.EW(ps.bTk, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.EW
    public void lc(final String str) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.11
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(ps.bTk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.EW
    public void oA(final String str) {
        try {
            com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.19
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                    PS ps = PS.this;
                    ps.EW(ps.bTk, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void NP(final String str) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.8
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS.this.EW(jSONObject, "jsb", str);
                PS ps = PS.this;
                ps.EW(ps.bTk, "webview_jsb_end", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.EW
    public void lc(final int i, final String str) {
        try {
            com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.21
                @Override // java.lang.Runnable
                public void run() {
                    long currentTimeMillis = System.currentTimeMillis();
                    JSONObject jSONObject = new JSONObject();
                    PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                    PS.this.EW(jSONObject, "code", Integer.valueOf(i));
                    PS ps = PS.this;
                    ps.EW(ps.bTk, str, jSONObject);
                }
            });
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void NP(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.9
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2;
                if (PS.this.bTk != null && (jSONObject2 = jSONObject) != null) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        PS ps = PS.this;
                        ps.EW(ps.bTk, next, jSONObject.opt(next));
                    }
                    PS.this.Zd = Boolean.TRUE;
                    PS.this.ypP();
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.Zd
    public void EW() {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.1
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS ps = PS.this;
                ps.EW(jSONObject, "render_sequence", Integer.valueOf(ps.NP.rkJ()));
                if (PS.this.NP != null) {
                    if (PS.this.NP.Uo() != null) {
                        if (PS.this.NP.Uo().Wd()) {
                            PS.this.EW(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.oA.oA.EW().Zd()));
                            PS.this.EW(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.oA.oA.EW().Zd()));
                        } else {
                            PS.this.EW(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.oA.oA.EW().lc()));
                            PS.this.EW(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.oA.oA.EW().lc()));
                        }
                    } else if (PS.this.NP.uZU() != null) {
                        PS.this.EW(jSONObject, "webview_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.oA.oA.EW().Zd()));
                        PS.this.EW(jSONObject, "available_cache_count", Integer.valueOf(com.bytedance.sdk.component.adexpress.oA.oA.EW().Zd()));
                    }
                }
                PS ps2 = PS.this;
                ps2.EW(ps2.bTk, "render_start", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.EW
    public void NP(final int i, final String str) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.13
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS.this.EW(jSONObject, "code", Integer.valueOf(i));
                PS ps = PS.this;
                ps.EW(ps.bTk, str, jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.Zd
    public void EW(final int i, final String str) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.23
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS.this.EW(jSONObject, "code", Integer.valueOf(i));
                String str2 = str;
                if (str2 != null) {
                    PS.this.EW(jSONObject, "reason", str2);
                }
                PS ps = PS.this;
                ps.EW(ps.bTk, "render_error", jSONObject);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void EW(final JSONObject jSONObject) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.29
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject2 = jSONObject;
                if (jSONObject2 == null) {
                    jSONObject2 = new JSONObject();
                }
                PS.this.EW(jSONObject2, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(System.currentTimeMillis()));
                PS ps = PS.this;
                ps.EW(ps.bTk, "webview_load_error", jSONObject2);
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void EW(final String str, final long j, final long j2, final int i) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.5
            @Override // java.lang.Runnable
            public void run() {
                if (!TextUtils.isEmpty(str) && j2 >= j) {
                    JSONObject jSONObject = new JSONObject();
                    PS.this.EW(jSONObject, "start_ts", Long.valueOf(j));
                    PS.this.EW(jSONObject, "end_ts", Long.valueOf(j2));
                    PS.this.EW(jSONObject, "intercept_type", Integer.valueOf(i));
                    PS.this.EW(jSONObject, "type", "intercept_html");
                    PS.this.EW(jSONObject, "url", str);
                    PS.this.EW(jSONObject, IntentUtil.DURATION, Long.valueOf(j2 - j));
                    PS ps = PS.this;
                    ps.EW(ps.dZO, jSONObject);
                }
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void EW(final String str) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.7
            @Override // java.lang.Runnable
            public void run() {
                if (TextUtils.isEmpty(str)) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS.this.EW(jSONObject, "jsb", str);
                PS ps = PS.this;
                ps.EW(ps.bTk, "webview_jsb_start", jSONObject);
            }
        });
    }

    public PS() {
        this.EW = "embeded_ad";
        Boolean bool = Boolean.FALSE;
        this.lc = bool;
        this.Zd = bool;
        this.oA = bool;
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.oA
    public void EW(boolean z) {
        this.oA = Boolean.valueOf(z);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(JSONObject jSONObject, String str, Object obj, boolean z) {
        if (jSONObject == null || TextUtils.isEmpty(str)) {
            return;
        }
        if (!z) {
            try {
                if (jSONObject.has(str)) {
                    return;
                }
            } catch (Exception unused) {
                return;
            }
        }
        jSONObject.put(str, obj);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(JSONObject jSONObject, String str, Object obj) {
        EW(jSONObject, str, obj, true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(JSONArray jSONArray, Object obj) {
        if (jSONArray != null && jSONArray.length() < 10) {
            try {
                jSONArray.put(obj);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.Zd.Zd.bTk
    public void EW(final int i) {
        com.bytedance.sdk.component.utils.oIF.EW().post(new Runnable() { // from class: com.bytedance.sdk.openadsdk.Zd.PS.24
            @Override // java.lang.Runnable
            public void run() {
                long currentTimeMillis = System.currentTimeMillis();
                JSONObject jSONObject = new JSONObject();
                PS.this.EW(jSONObject, CampaignEx.JSON_KEY_ST_TS, Long.valueOf(currentTimeMillis));
                PS.this.EW(jSONObject, "isWebViewCache", Integer.valueOf(i));
                if (PS.this.NP != null) {
                    if (PS.this.NP.vWG()) {
                        PS.this.EW(jSONObject, "engine_version", "v3");
                    } else {
                        PS.this.EW(jSONObject, "engine_version", "v1");
                    }
                }
                PS ps = PS.this;
                ps.EW(ps.bTk, "before_webview_request", jSONObject);
            }
        });
    }
}
