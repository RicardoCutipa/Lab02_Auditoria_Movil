package com.bytedance.sdk.openadsdk.core;

import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Pair;
import android.view.WindowManager;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.embedapplog.PangleEncryptConstant;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.utils.DeviceUtils;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.pgl.ssdk.ces.out.DungeonFlag;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.views.holder.AttributeType;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.GZIPOutputStream;
import net.pubnative.library.request.PubnativeRequest;
import o.g05;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes.dex */
public class fg implements du<com.bytedance.sdk.openadsdk.Zd.EW> {
    private final Context EW;

    /* loaded from: classes.dex */
    public static class NP {
        public final int EW;
        public final boolean NP;
        public final com.bytedance.sdk.openadsdk.core.model.PVN lc;

        private NP(int i, boolean z, com.bytedance.sdk.openadsdk.core.model.PVN pvn) {
            this.EW = i;
            this.NP = z;
            this.lc = pvn;
        }

        public static NP EW(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            int optInt = jSONObject.optInt("code");
            boolean optBoolean = jSONObject.optBoolean("verify");
            JSONObject optJSONObject = jSONObject.optJSONObject("data");
            com.bytedance.sdk.openadsdk.core.model.PVN pvn = new com.bytedance.sdk.openadsdk.core.model.PVN();
            if (optJSONObject != null) {
                try {
                    pvn.EW(optJSONObject.optInt("reason"));
                    pvn.NP(optJSONObject.optInt("corp_type"));
                    pvn.lc(optJSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT));
                    pvn.EW(optJSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME));
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", th.getMessage());
                }
            }
            return new NP(optInt, optBoolean, pvn);
        }
    }

    public fg(Context context) {
        this.EW = context;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.fg fgVar, final int i, final du.EW ew) {
        String str;
        Wd.bTk();
        final com.bytedance.sdk.openadsdk.core.model.NP np = new com.bytedance.sdk.openadsdk.core.model.NP();
        np.EW(adSlot);
        if (!com.bytedance.sdk.openadsdk.core.settings.seu.EW()) {
            if (ew != null) {
                ew.EW(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
                np.EW(1000);
                com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
            }
        } else if (!PS.Zd().qcH()) {
            if (ew != null) {
                ew.EW(-16, dZO.EW(-16));
                np.EW(1001);
                com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
            }
        } else if (ew != null) {
            if (!TextUtils.isEmpty(adSlot.getBidAdm()) && !fgVar.bTk) {
                np.NP(2);
                np.EW(adSlot.getBidAdm());
                if (com.bytedance.sdk.component.utils.ypP.Zd()) {
                    g05.a(adSlot.getBidAdm());
                }
                if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
                    com.bytedance.sdk.openadsdk.utils.WDI.EW("Pangle_Debug_Mode", adSlot.getBidAdm(), this.EW);
                }
                try {
                    JSONObject EW2 = EW(new JSONObject(adSlot.getBidAdm()));
                    if (EW2 == null) {
                        EW(ew, np);
                        return;
                    }
                    EW EW3 = EW.EW(EW2, adSlot, fgVar, np);
                    np.EW(EW3.AJB);
                    ypP.EW(this.EW, EW3.seu);
                    int i2 = EW3.Zd;
                    if (i2 != 20000) {
                        ew.EW(i2, EW3.oA);
                        np.EW(EW3.Zd);
                        com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                        return;
                    }
                    com.bytedance.sdk.openadsdk.core.model.EW ew2 = EW3.dZO;
                    if (ew2 == null) {
                        EW(ew, np);
                        return;
                    }
                    if (ew2.lc() != null && EW3.dZO.lc().size() > 0) {
                        com.bytedance.sdk.openadsdk.Wd.lc.EW(EW3.dZO.lc().get(0));
                    }
                    EW3.dZO.lc(EW2.toString());
                    ew.EW(EW3.dZO, np);
                    Map<String, com.bytedance.sdk.openadsdk.core.model.UtC> EW4 = com.bytedance.sdk.openadsdk.core.model.EW.EW(EW3.dZO);
                    if (EW4 != null) {
                        com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(EW4);
                    }
                    EW(EW3.dZO);
                    com.bytedance.sdk.openadsdk.core.Zd.EW.EW().EW(EW3.dZO);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "get ad error: ", th);
                    EW(ew, np);
                }
            } else if (Zd(adSlot.getCodeId())) {
                ew.EW(-8, dZO.EW(-8));
            } else {
                JSONObject EW5 = EW(adSlot, fgVar, i);
                if (EW5 == null) {
                    ew.EW(-9, dZO.EW(-9));
                    np.EW(-9);
                    com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                    return;
                }
                if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
                    com.bytedance.sdk.openadsdk.utils.WDI.EW("Pangle_Debug_Mode", EW5.toString(), this.EW);
                }
                if (adSlot.getBiddingTokens() != null) {
                    str = "/api/ad/union/mediation/get_ads/";
                } else {
                    str = "/api/ad/union/sdk/get_ads/";
                }
                String EW6 = com.bytedance.sdk.openadsdk.utils.WDI.EW(str, true);
                com.bytedance.sdk.component.oIF.NP.Zd NP2 = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
                final com.bytedance.sdk.openadsdk.Wd.EW.oA oAVar = new com.bytedance.sdk.openadsdk.Wd.EW.oA(2);
                try {
                    String EW7 = com.bytedance.sdk.openadsdk.dZO.Zd.EW(NP2, EW6);
                    NP2.NP(EW7);
                    oAVar.EW(EW7);
                } catch (Exception unused) {
                }
                NP2.EW(EW5.toString(), PS.Zd().PS());
                oAVar.EW(NP2.Zd()).EW();
                Map<String, String> EW8 = com.bytedance.sdk.openadsdk.core.AJB.lc.EW(EW6, EW5.toString());
                if (EW8 != null && EW8.size() > 0) {
                    for (String str2 : EW8.keySet()) {
                        try {
                            NP2.NP(str2, EW8.get(str2));
                        } catch (Exception e) {
                            com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e.getMessage());
                        }
                    }
                }
                try {
                    NP2.NP("User-Agent", com.bytedance.sdk.openadsdk.utils.WDI.lc());
                    EW(NP2, EW5);
                } catch (Exception unused2) {
                }
                final com.bytedance.sdk.openadsdk.utils.xW EW9 = com.bytedance.sdk.openadsdk.utils.xW.EW();
                final Map<String, Object> requestExtraMap = adSlot.getRequestExtraMap();
                boolean z = seu.NP().PS() && requestExtraMap != 0;
                if (z) {
                    requestExtraMap.put("pgad_start", EW9);
                }
                if (adSlot.getBiddingTokens() != null) {
                    EW(adSlot, fgVar, NP2, requestExtraMap, z, EW9, ew);
                    return;
                }
                NP2.EW(10);
                NP2.EW("get_ad");
                com.bytedance.sdk.openadsdk.Mw.lc.EW(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.fg.3
                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                        ew3.NP("get_ad");
                        ew3.lc(adSlot.getCodeId());
                        ew3.Zd(com.bytedance.sdk.openadsdk.utils.WDI.lc(adSlot.getDurationSlotType()));
                        return ew3;
                    }
                });
                final boolean z2 = z;
                NP2.EW(new com.bytedance.sdk.component.oIF.EW.NP() { // from class: com.bytedance.sdk.openadsdk.core.fg.4
                    @Override // com.bytedance.sdk.component.oIF.EW.EW
                    public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np2) {
                        com.bytedance.sdk.openadsdk.core.model.rkJ rkj;
                        oAVar.NP();
                        if (z2) {
                            requestExtraMap.put("pgad_end", EW9);
                        }
                        if (np2 != null) {
                            if (np2.bTk()) {
                                com.bytedance.sdk.openadsdk.Mw.lc.NP(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.fg.4.1
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew3.NP("get_ad");
                                        ew3.lc(adSlot.getCodeId());
                                        ew3.Zd(com.bytedance.sdk.openadsdk.utils.WDI.lc(adSlot.getDurationSlotType()));
                                        ew3.EW(BuildConfig.VERSION_NAME);
                                        return ew3;
                                    }
                                });
                                com.bytedance.sdk.openadsdk.Zd.EW.bTk.NP.incrementAndGet();
                                com.bytedance.sdk.openadsdk.Zd.EW.bTk.EW.incrementAndGet();
                                try {
                                    com.bytedance.sdk.openadsdk.utils.xW EW10 = com.bytedance.sdk.openadsdk.utils.xW.EW();
                                    String Zd = np2.Zd();
                                    JSONObject jSONObject = new JSONObject(Zd);
                                    if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
                                        com.bytedance.sdk.openadsdk.utils.WDI.EW("Pangle_Debug_Mode", jSONObject.toString(), fg.this.EW);
                                    }
                                    np.EW(Zd);
                                    JSONObject EW11 = fg.this.EW(jSONObject);
                                    if (EW11 == null) {
                                        fg.this.EW(ew, np);
                                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.bTk.incrementAndGet();
                                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc();
                                        oAVar.EW(true).EW(np2.EW()).lc(Zd);
                                        return;
                                    }
                                    EW EW12 = EW.EW(EW11, adSlot, fgVar, np);
                                    np.EW(EW12.AJB);
                                    ypP.EW(fg.this.EW, EW12.seu);
                                    int i3 = EW12.Zd;
                                    if (i3 != 20000) {
                                        np.EW(i3);
                                        if (!PS.Zd().KW() && EW12.Zd == 40029) {
                                            ew.EW(-100, dZO.EW(-100));
                                        } else {
                                            ew.EW(EW12.Zd, EW12.oA);
                                        }
                                        com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.bTk.incrementAndGet();
                                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc();
                                        oAVar.EW(true).EW(np2.EW()).lc(Zd);
                                        return;
                                    }
                                    com.bytedance.sdk.openadsdk.core.model.EW ew3 = EW12.dZO;
                                    if (ew3 == null) {
                                        fg.this.EW(ew, np);
                                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.oA.incrementAndGet();
                                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc();
                                        oAVar.EW(true).EW(np2.EW()).lc(Zd);
                                        return;
                                    }
                                    ew3.lc(EW11.toString());
                                    EW12.dZO.Zd(Zd);
                                    com.bytedance.sdk.openadsdk.utils.xW EW13 = com.bytedance.sdk.openadsdk.utils.xW.EW();
                                    com.bytedance.sdk.openadsdk.core.model.fg fgVar2 = fgVar;
                                    if (fgVar2 != null && (rkj = fgVar2.AJB) != null) {
                                        rkj.EW(EW9, EW10, EW12.EW, EW13);
                                    }
                                    ew.EW(EW12.dZO, np);
                                    fg.this.EW(EW12.dZO);
                                    com.bytedance.sdk.openadsdk.core.Zd.EW.EW().EW(EW12.dZO);
                                    Map<String, com.bytedance.sdk.openadsdk.core.model.UtC> EW14 = com.bytedance.sdk.openadsdk.core.model.EW.EW(EW12.dZO);
                                    if (EW14 != null) {
                                        com.bytedance.sdk.openadsdk.oIF.NP.EW().EW(EW14);
                                    }
                                    if (EW12.dZO.lc() != null && !EW12.dZO.lc().isEmpty()) {
                                        fg.this.EW(np2.oIF(), fgVar, EW9, EW10, EW12.EW, EW13, EW12.dZO.lc().get(0), com.bytedance.sdk.openadsdk.utils.WDI.lc(i), EW12.dZO.oIF());
                                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.Zd.incrementAndGet();
                                    }
                                    com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc();
                                    oAVar.EW(true).EW(np2.EW()).lc(Zd);
                                    return;
                                } catch (Throwable th2) {
                                    com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "get ad error: ", th2);
                                    fg.this.EW(ew, np);
                                    com.bytedance.sdk.openadsdk.Zd.EW.bTk.oA.incrementAndGet();
                                    com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc();
                                    oAVar.EW(np2.bTk()).EW(np2.EW()).lc(np2.Zd()).Zd(th2.getMessage());
                                    return;
                                }
                            }
                            com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.fg.4.2
                                @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew4 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                    ew4.NP("get_ad");
                                    ew4.lc(adSlot.getCodeId());
                                    ew4.Zd(com.bytedance.sdk.openadsdk.utils.WDI.lc(adSlot.getDurationSlotType()));
                                    ew4.EW(BuildConfig.VERSION_NAME);
                                    return ew4;
                                }
                            });
                            int EW15 = np2.EW();
                            String NP3 = np2.NP();
                            ew.EW(EW15, NP3);
                            np.EW(EW15);
                            com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                            com.bytedance.sdk.openadsdk.Zd.EW.bTk.dZO.incrementAndGet();
                            com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc.incrementAndGet();
                            com.bytedance.sdk.openadsdk.Zd.EW.bTk.EW.incrementAndGet();
                            com.bytedance.sdk.openadsdk.Zd.EW.bTk.oA();
                            com.bytedance.sdk.openadsdk.Zd.EW.bTk.EW(EW15, NP3);
                            com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc();
                            oAVar.EW(false).EW(EW15).Zd(NP3).lc(np2.Zd());
                        }
                    }

                    @Override // com.bytedance.sdk.component.oIF.EW.NP
                    public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException, com.bytedance.sdk.component.oIF.NP np2) {
                        String str3;
                        int i3;
                        com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.core.fg.4.3
                            @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                            public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                ew3.NP("get_ad");
                                ew3.lc(adSlot.getCodeId());
                                ew3.Zd(com.bytedance.sdk.openadsdk.utils.WDI.lc(adSlot.getDurationSlotType()));
                                ew3.EW(BuildConfig.VERSION_NAME);
                                return ew3;
                            }
                        });
                        oAVar.NP();
                        if (np2 != null) {
                            str3 = np2.NP();
                        } else if (iOException != null) {
                            str3 = iOException.getMessage();
                        } else {
                            str3 = "";
                        }
                        com.bytedance.sdk.openadsdk.utils.xW EW10 = com.bytedance.sdk.openadsdk.utils.xW.EW();
                        if (z2) {
                            requestExtraMap.put("pgad_end", Long.valueOf(EW10.EW));
                        }
                        if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
                            com.bytedance.sdk.openadsdk.utils.WDI.EW("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, fg.this.EW);
                        }
                        if (np2 != null) {
                            i3 = np2.EW();
                        } else {
                            i3 = (iOException == null || !(iOException instanceof SocketTimeoutException)) ? 601 : 602;
                        }
                        du.EW ew3 = ew;
                        if (ew3 != null) {
                            ew3.EW(i3, str3);
                        }
                        np.EW(i3);
                        com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc.incrementAndGet();
                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.EW.incrementAndGet();
                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.oIF.incrementAndGet();
                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.oA();
                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.EW(i3, str3);
                        com.bytedance.sdk.openadsdk.Zd.EW.bTk.lc();
                        oAVar.Zd(str3).EW(false);
                    }
                });
            }
        }
    }

    private boolean Zd(String str) {
        if (com.bytedance.sdk.openadsdk.core.oIF.NP.EW()) {
            return true;
        }
        if (com.bytedance.sdk.openadsdk.core.oIF.NP.EW(str)) {
            String NP2 = com.bytedance.sdk.openadsdk.core.oIF.NP.NP();
            if (!TextUtils.isEmpty(NP2)) {
                com.bytedance.sdk.openadsdk.Zd.lc.EW(NP2, System.currentTimeMillis());
            }
            return true;
        }
        return false;
    }

    @DungeonFlag
    private void bTk(JSONObject jSONObject) {
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, com.bytedance.sdk.openadsdk.utils.WDI.oA());
            jSONObject.put("version_code", com.bytedance.sdk.openadsdk.utils.WDI.bTk());
            jSONObject.put("version", com.bytedance.sdk.openadsdk.utils.WDI.oIF());
        } catch (Exception unused) {
        }
    }

    private boolean lc(JSONObject jSONObject) {
        return jSONObject != null && jSONObject.length() > 0;
    }

    private boolean oA(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                return jSONObject.optString("message").equalsIgnoreCase("success");
            } catch (Throwable unused) {
                return false;
            }
        }
        return false;
    }

    @DungeonFlag
    private JSONObject lc() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", seu.NP().Zd());
            jSONObject.put("name", seu.NP().bTk());
            bTk(jSONObject);
            Context EW2 = PS.EW();
            String str = "";
            if (EW2 != null) {
                str = EW2.getPackageResourcePath();
            }
            jSONObject.put("package_install_path", str);
            jSONObject.put("is_paid_app", seu.NP().YB());
            jSONObject.put("apk_sign", com.bytedance.sdk.openadsdk.common.NP.oIF());
            jSONObject.put("app_running_time", (System.currentTimeMillis() - Wd.EW()) / 1000);
            jSONObject.put("fmwname", DeviceUtils.seu(this.EW));
            int i = 0;
            jSONObject.put("is_init", Wd.oA() ? 1 : 0);
            if (EW2 != null) {
                int rotation = ((WindowManager) EW2.getSystemService("window")).getDefaultDisplay().getRotation();
                if (rotation == 0) {
                    i = 1;
                } else if (rotation == 1) {
                    i = 3;
                } else if (rotation == 2) {
                    i = 2;
                } else if (rotation == 3) {
                    i = 4;
                }
                jSONObject.put("orientation_support", new JSONArray().put(i));
            }
        } catch (JSONException unused) {
        }
        return jSONObject;
    }

    private byte[] oA(String str) {
        ByteArrayOutputStream byteArrayOutputStream;
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (str == null || str.length() == 0) {
            return null;
        }
        byte[] bArr = new byte[0];
        try {
            try {
                byteArrayOutputStream = new ByteArrayOutputStream();
                try {
                    try {
                        gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                    } catch (IOException e) {
                        e = e;
                    }
                } catch (Throwable th) {
                    th = th;
                }
            } catch (IOException e2) {
                com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e2.toString());
            }
            try {
                gZIPOutputStream.write(str.getBytes("utf-8"));
                try {
                    gZIPOutputStream.close();
                } catch (IOException e3) {
                    com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e3.toString());
                }
                bArr = byteArrayOutputStream.toByteArray();
                byteArrayOutputStream.close();
            } catch (IOException e4) {
                e = e4;
                gZIPOutputStream2 = gZIPOutputStream;
                com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e.toString());
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e5) {
                        com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e5.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    bArr = byteArrayOutputStream.toByteArray();
                    byteArrayOutputStream.close();
                }
                return bArr;
            } catch (Throwable th2) {
                th = th2;
                gZIPOutputStream2 = gZIPOutputStream;
                if (gZIPOutputStream2 != null) {
                    try {
                        gZIPOutputStream2.close();
                    } catch (IOException e6) {
                        com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e6.toString());
                    }
                }
                if (byteArrayOutputStream != null) {
                    byteArrayOutputStream.toByteArray();
                    try {
                        byteArrayOutputStream.close();
                    } catch (IOException e7) {
                        com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e7.toString());
                    }
                }
                throw th;
            }
        } catch (IOException e8) {
            e = e8;
            byteArrayOutputStream = null;
        } catch (Throwable th3) {
            th = th3;
            byteArrayOutputStream = null;
        }
        return bArr;
    }

    @NonNull
    private Map<String, String> Zd(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/json; charset=utf-8");
        if (lc(jSONObject)) {
            hashMap.put(HttpConnection.CONTENT_ENCODING, "union_sdk_encode");
        }
        return hashMap;
    }

    /* JADX WARN: Can't wrap try/catch for region: R(22:1|2|3|(17:8|9|(1:(1:14))(2:51|(1:(1:56))(2:57|(1:62)))|15|16|(1:19)|21|(1:49)(1:25)|26|(1:29)|30|(1:32)|33|(3:35|(3:37|(2:40|38)|41)|42)|43|(1:45)|47)|63|9|(0)(0)|15|16|(1:19)|21|(1:23)|49|26|(1:29)|30|(0)|33|(0)|43|(0)|47) */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x015f A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0013, B:5:0x001a, B:8:0x0023, B:15:0x0034, B:17:0x0038, B:38:0x0088, B:40:0x008e, B:42:0x00b9, B:45:0x0140, B:46:0x0150, B:48:0x015f, B:49:0x016c, B:51:0x0172, B:53:0x01b6, B:54:0x01bf, B:56:0x01c5, B:57:0x01d3, B:58:0x01d8, B:60:0x01e7, B:21:0x0042, B:23:0x0046, B:27:0x004f, B:29:0x0053, B:11:0x0029), top: B:64:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0172 A[Catch: all -> 0x0026, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0013, B:5:0x001a, B:8:0x0023, B:15:0x0034, B:17:0x0038, B:38:0x0088, B:40:0x008e, B:42:0x00b9, B:45:0x0140, B:46:0x0150, B:48:0x015f, B:49:0x016c, B:51:0x0172, B:53:0x01b6, B:54:0x01bf, B:56:0x01c5, B:57:0x01d3, B:58:0x01d8, B:60:0x01e7, B:21:0x0042, B:23:0x0046, B:27:0x004f, B:29:0x0053, B:11:0x0029), top: B:64:0x0013 }] */
    /* JADX WARN: Removed duplicated region for block: B:60:0x01e7 A[Catch: all -> 0x0026, TRY_LEAVE, TryCatch #0 {all -> 0x0026, blocks: (B:3:0x0013, B:5:0x001a, B:8:0x0023, B:15:0x0034, B:17:0x0038, B:38:0x0088, B:40:0x008e, B:42:0x00b9, B:45:0x0140, B:46:0x0150, B:48:0x015f, B:49:0x016c, B:51:0x0172, B:53:0x01b6, B:54:0x01bf, B:56:0x01c5, B:57:0x01d3, B:58:0x01d8, B:60:0x01e7, B:21:0x0042, B:23:0x0046, B:27:0x004f, B:29:0x0053, B:11:0x0029), top: B:64:0x0013 }] */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private org.json.JSONObject EW(com.bytedance.sdk.openadsdk.AdSlot r18, com.bytedance.sdk.openadsdk.core.model.fg r19, int r20) {
        /*
            Method dump skipped, instructions count: 509
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.fg.EW(com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.fg, int):org.json.JSONObject");
    }

    /* loaded from: classes.dex */
    public static class EW {
        final ArrayList<Integer> AJB;
        final int EW;
        final long NP;
        final int Zd;
        final int bTk;
        @Nullable
        public final com.bytedance.sdk.openadsdk.core.model.EW dZO;
        final long lc;
        final String oA;
        final String oIF;
        final String seu;

        private EW(String str, int i, int i2, String str2, int i3, String str3, @Nullable com.bytedance.sdk.openadsdk.core.model.EW ew, long j, long j2, ArrayList<Integer> arrayList) {
            this.EW = i;
            this.Zd = i2;
            this.oA = str2;
            this.oIF = str3;
            this.dZO = ew;
            this.seu = str;
            this.bTk = i3;
            this.NP = j;
            this.lc = j2;
            this.AJB = arrayList;
        }

        public static EW EW(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fg fgVar, com.bytedance.sdk.openadsdk.core.model.NP np) {
            Object obj;
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String optString3 = jSONObject.optString("request_id");
            int optInt3 = jSONObject.optInt("reason");
            Pair<com.bytedance.sdk.openadsdk.core.model.EW, ArrayList<Integer>> EW = com.bytedance.sdk.openadsdk.core.NP.EW(jSONObject, adSlot, fgVar, np);
            if (EW != null && (obj = EW.first) != null) {
                ((com.bytedance.sdk.openadsdk.core.model.EW) obj).EW(jSONObject.optLong("request_after"));
            }
            if (EW == null) {
                return new EW(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
            }
            return new EW(optString, optInt, optInt2, optString2, optInt3, optString3, (com.bytedance.sdk.openadsdk.core.model.EW) EW.first, optLong, optLong2, (ArrayList) EW.second);
        }

        public static EW EW(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fg fgVar) {
            JSONArray jSONArray;
            int i;
            String str;
            long j;
            long j2;
            String optString = jSONObject.optString("did");
            int optInt = jSONObject.optInt("processing_time_ms");
            long optLong = jSONObject.optLong("s_receive_ts");
            long optLong2 = jSONObject.optLong("s_send_ts");
            int optInt2 = jSONObject.optInt("status_code");
            String optString2 = jSONObject.optString(CampaignEx.JSON_KEY_DESC);
            String optString3 = jSONObject.optString("request_id");
            int optInt3 = jSONObject.optInt("reason");
            if (adSlot != null && adSlot.getBiddingTokens() != null) {
                JSONArray optJSONArray = jSONObject.optJSONArray("adn_bid_result");
                com.bytedance.sdk.openadsdk.core.model.EW ew = new com.bytedance.sdk.openadsdk.core.model.EW();
                if (optJSONArray != null) {
                    int i2 = 0;
                    while (i2 < optJSONArray.length()) {
                        JSONObject optJSONObject = optJSONArray.optJSONObject(i2);
                        if (optJSONObject != null) {
                            String optString4 = optJSONObject.optString("name");
                            String optString5 = optJSONObject.optString("render_data");
                            jSONArray = optJSONArray;
                            String optString6 = optJSONObject.optString(BidResponsed.KEY_PRICE);
                            j2 = optLong2;
                            JSONArray optJSONArray2 = optJSONObject.optJSONArray("win_notice");
                            JSONArray optJSONArray3 = optJSONObject.optJSONArray("loss_notice");
                            j = optLong;
                            String optString7 = optJSONObject.optString(BidResponsedEx.KEY_CID);
                            String optString8 = optJSONObject.optString("crid");
                            str = optString3;
                            JSONArray optJSONArray4 = optJSONObject.optJSONArray("adomain");
                            i = optInt3;
                            String optString9 = optJSONObject.optString("adn_response_id");
                            com.bytedance.sdk.openadsdk.core.model.dZO dzo = new com.bytedance.sdk.openadsdk.core.model.dZO();
                            dzo.EW(optString4);
                            dzo.NP(optString5);
                            dzo.lc(optString6);
                            dzo.Zd(optString7);
                            dzo.oA(optString8);
                            dzo.bTk(optString9);
                            if (optJSONArray4 != null) {
                                ArrayList arrayList = new ArrayList();
                                for (int i3 = 0; i3 < optJSONArray4.length(); i3++) {
                                    arrayList.add(optJSONArray4.optString(i3));
                                }
                                dzo.lc(arrayList);
                            }
                            if (optJSONArray2 != null) {
                                ArrayList arrayList2 = new ArrayList();
                                for (int i4 = 0; i4 < optJSONArray2.length(); i4++) {
                                    arrayList2.add(optJSONArray2.optString(i4));
                                }
                                dzo.EW(arrayList2);
                            }
                            if (optJSONArray3 != null) {
                                ArrayList arrayList3 = new ArrayList();
                                for (int i5 = 0; i5 < optJSONArray3.length(); i5++) {
                                    arrayList3.add(optJSONArray3.optString(i5));
                                }
                                dzo.NP(arrayList3);
                            }
                            ew.EW(dzo);
                        } else {
                            jSONArray = optJSONArray;
                            i = optInt3;
                            str = optString3;
                            j = optLong;
                            j2 = optLong2;
                        }
                        i2++;
                        optJSONArray = jSONArray;
                        optString3 = str;
                        optLong2 = j2;
                        optLong = j;
                        optInt3 = i;
                    }
                }
                return new EW(optString, optInt, optInt2, optString2, optInt3, optString3, ew, optLong, optLong2, null);
            }
            return new EW(optString, optInt, optInt2, optString2, optInt3, optString3, null, optLong, optLong2, null);
        }
    }

    public static JSONArray lc(String str) {
        try {
            Set<com.bytedance.sdk.openadsdk.core.ypP.EW.EW> EW2 = com.bytedance.sdk.openadsdk.core.ypP.EW.NP.EW().EW(str);
            if (EW2 != null && EW2.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (com.bytedance.sdk.openadsdk.core.ypP.EW.EW ew : EW2) {
                    if (ew != null && !TextUtils.isEmpty(ew.oA())) {
                        JSONObject jSONObject = new JSONObject();
                        String[] split = ew.EW().split("_");
                        if (split.length == 2) {
                            jSONObject.put("id", split[1]);
                            jSONObject.put("md5", ew.NP());
                            jSONArray.put(jSONObject);
                        }
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "getUgenParentTplIds: ", e);
            return null;
        }
    }

    private void EW(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.fg fgVar) {
        JSONArray jSONArray;
        if (fgVar != null && (jSONArray = fgVar.oA) != null) {
            try {
                jSONObject.put("source_temai_product_ids", jSONArray);
            } catch (Exception unused) {
            }
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.du
    public void EW(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.fg fgVar, final int i, du.EW ew) {
        final com.bytedance.sdk.openadsdk.core.EW.EW ew2 = new com.bytedance.sdk.openadsdk.core.EW.EW(ew, adSlot);
        if (fgVar != null && (fgVar.NP == 2 || fgVar.lc == 2 || fgVar.Zd == 2)) {
            adSlot.setPreload(true);
        }
        if (Looper.myLooper() == Looper.getMainLooper()) {
            Wd.NP().post(new com.bytedance.sdk.component.dZO.dZO("getAd") { // from class: com.bytedance.sdk.openadsdk.core.fg.1
                @Override // java.lang.Runnable
                public void run() {
                    fg.this.NP(adSlot, fgVar, i, ew2);
                }
            });
        } else {
            NP(adSlot, fgVar, i, ew2);
        }
    }

    @DungeonFlag
    private JSONObject NP(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject jSONObject = new JSONObject();
        try {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put(CampaignEx.JSON_KEY_TIMESTAMP, System.currentTimeMillis());
            jSONObject2.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject2.put("extra", str);
            jSONObject2.put("filter_words", EW(list));
            jSONObject2.put("dislike_source", str4);
            if (com.bytedance.sdk.openadsdk.core.settings.dms.YeO().Yx() && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
                jSONObject2.put("creative_info", com.bytedance.sdk.component.utils.EW.EW(new JSONObject(str2)).toString());
                jSONObject2.put("feedback_type", 1);
                jSONObject2.put("user_description", str3);
            }
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(jSONObject2);
            jSONObject.put("actions", jSONArray);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void EW(final AdSlot adSlot, final com.bytedance.sdk.openadsdk.core.model.fg fgVar, com.bytedance.sdk.component.oIF.NP.Zd zd, final Map<String, Object> map, final boolean z, final com.bytedance.sdk.openadsdk.utils.xW xWVar, final du.EW ew) {
        zd.EW(new com.bytedance.sdk.component.oIF.EW.NP() { // from class: com.bytedance.sdk.openadsdk.core.fg.5
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                if (z) {
                    map.put("pgad_end", xWVar);
                }
                if (np == null || !np.bTk()) {
                    return;
                }
                try {
                    JSONObject jSONObject = new JSONObject(np.Zd());
                    if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
                        com.bytedance.sdk.openadsdk.utils.WDI.EW("Pangle_Debug_Mode", jSONObject.toString(), fg.this.EW);
                    }
                    JSONObject EW2 = fg.this.EW(jSONObject);
                    if (EW2 == null) {
                        ew.EW(-1, dZO.EW(-1));
                        return;
                    }
                    EW EW3 = EW.EW(EW2, adSlot, fgVar);
                    if (EW3.Zd != 20000) {
                        if (!PS.Zd().KW() && EW3.Zd == 40029) {
                            ew.EW(-100, dZO.EW(-100));
                            return;
                        } else {
                            ew.EW(EW3.Zd, EW3.oA);
                            return;
                        }
                    }
                    com.bytedance.sdk.openadsdk.core.model.EW ew2 = EW3.dZO;
                    if (ew2 == null) {
                        ew.EW(-1, dZO.EW(-1));
                        return;
                    }
                    ew2.lc(EW2.toString());
                    ew.EW(EW3.dZO, new com.bytedance.sdk.openadsdk.core.model.NP());
                    fg.this.EW(EW3.dZO);
                    com.bytedance.sdk.openadsdk.core.Zd.EW.EW().EW(EW3.dZO);
                } catch (Throwable th) {
                    com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "get ad error: ", th);
                    ew.EW(-1, dZO.EW(-1));
                }
            }

            @Override // com.bytedance.sdk.component.oIF.EW.NP
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException, com.bytedance.sdk.component.oIF.NP np) {
                String str;
                com.bytedance.sdk.openadsdk.utils.xW EW2 = com.bytedance.sdk.openadsdk.utils.xW.EW();
                if (z) {
                    map.put("pgad_end", Long.valueOf(EW2.EW));
                }
                if (PS.Zd().oKp() && KW.EW().oIF() == 1) {
                    com.bytedance.sdk.openadsdk.utils.WDI.EW("Pangle_Debug_Mode", iOException != null ? iOException.getMessage() : null, fg.this.EW);
                }
                if (np != null) {
                    ew.EW(np.EW(), np.NP());
                    return;
                }
                if (iOException != null) {
                    str = iOException.getMessage();
                } else {
                    str = "";
                }
                ew.EW(601, str);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.core.model.EW ew) {
        List<com.bytedance.sdk.openadsdk.core.model.UtC> lc = ew.lc();
        if (lc == null || lc.size() == 0) {
            return;
        }
        for (int i = 0; i < lc.size(); i++) {
            com.bytedance.sdk.openadsdk.core.model.UtC utC = lc.get(i);
            if (utC != null && utC.YB() == null) {
                EW("", 0, 0, utC.vx(), utC);
                EW("", 0, 0, utC.Zw(), utC);
                List<com.bytedance.sdk.openadsdk.core.model.Jjt> FEW = utC.FEW();
                if (FEW != null && FEW.size() > 0) {
                    for (int i2 = 0; i2 < FEW.size(); i2++) {
                        EW(utC, FEW.get(i2));
                    }
                }
                if (utC.kso() != null) {
                    EW(utC.kso().a(), utC.kso().C(), utC.kso().j(), (com.bytedance.sdk.openadsdk.core.model.Jjt) null, utC);
                }
            }
        }
    }

    @NonNull
    private Map<String, String> NP() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
        return hashMap;
    }

    private void EW(String str, int i, int i2, com.bytedance.sdk.openadsdk.core.model.Jjt jjt, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        if (!TextUtils.isEmpty(str)) {
            com.bytedance.sdk.openadsdk.seu.Zd.EW(str).EW(i).NP(i2).oA(jio.Zd(PS.EW())).Zd(jio.lc(PS.EW())).lc(2).EW(new com.bytedance.sdk.openadsdk.seu.NP(utC, str, null), 4);
        } else if (jjt == null) {
        } else {
            com.bytedance.sdk.openadsdk.seu.Zd.EW(jjt).lc(2).EW(new com.bytedance.sdk.openadsdk.seu.NP(utC, jjt.EW(), null), 4);
        }
    }

    private static String NP(AdSlot adSlot) {
        String dms = seu.NP().dms();
        if (adSlot == null) {
            return TextUtils.isEmpty(dms) ? "" : dms;
        }
        String userData = adSlot.getUserData();
        if (TextUtils.isEmpty(dms)) {
            return userData;
        }
        if (TextUtils.isEmpty(userData)) {
            return dms;
        }
        HashSet hashSet = new HashSet();
        try {
            JSONArray jSONArray = new JSONArray(userData);
            int length = jSONArray.length();
            for (int i = 0; i < length; i++) {
                JSONObject jSONObject = jSONArray.getJSONObject(i);
                if (jSONObject != null) {
                    hashSet.add(jSONObject.optString("name", null));
                }
            }
            try {
                JSONArray jSONArray2 = new JSONArray(dms);
                int length2 = jSONArray2.length();
                for (int i2 = 0; i2 < length2; i2++) {
                    JSONObject jSONObject2 = jSONArray2.getJSONObject(i2);
                    if (jSONObject2 != null && !hashSet.contains(jSONObject2.optString("name", null))) {
                        jSONArray.put(jSONObject2);
                    }
                }
                return jSONArray.toString();
            } catch (Throwable unused) {
                return userData;
            }
        } catch (Throwable unused2) {
            return dms;
        }
    }

    private void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, com.bytedance.sdk.openadsdk.core.model.Jjt jjt) {
        if (jjt == null) {
            return;
        }
        com.bytedance.sdk.openadsdk.seu.Zd.EW(jjt).lc(2).EW(new com.bytedance.sdk.openadsdk.seu.NP(utC, jjt.EW(), new com.bytedance.sdk.component.oA.Mw() { // from class: com.bytedance.sdk.openadsdk.core.fg.6
            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(int i, String str, @Nullable Throwable th) {
            }

            @Override // com.bytedance.sdk.component.oA.Mw
            public void EW(com.bytedance.sdk.component.oA.YB yb) {
            }
        }), 4);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0050 A[Catch: Exception -> 0x00a4, TryCatch #0 {Exception -> 0x00a4, blocks: (B:7:0x001b, B:9:0x0023, B:11:0x0034, B:13:0x0050, B:14:0x0055, B:16:0x005f, B:17:0x0068, B:19:0x006e, B:20:0x0096), top: B:23:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:16:0x005f A[Catch: Exception -> 0x00a4, TryCatch #0 {Exception -> 0x00a4, blocks: (B:7:0x001b, B:9:0x0023, B:11:0x0034, B:13:0x0050, B:14:0x0055, B:16:0x005f, B:17:0x0068, B:19:0x006e, B:20:0x0096), top: B:23:0x001b }] */
    /* JADX WARN: Removed duplicated region for block: B:19:0x006e A[Catch: Exception -> 0x00a4, TryCatch #0 {Exception -> 0x00a4, blocks: (B:7:0x001b, B:9:0x0023, B:11:0x0034, B:13:0x0050, B:14:0x0055, B:16:0x005f, B:17:0x0068, B:19:0x006e, B:20:0x0096), top: B:23:0x001b }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(com.bytedance.sdk.component.NP.EW.AJB r13, com.bytedance.sdk.openadsdk.core.model.fg r14, com.bytedance.sdk.openadsdk.utils.xW r15, com.bytedance.sdk.openadsdk.utils.xW r16, int r17, com.bytedance.sdk.openadsdk.utils.xW r18, com.bytedance.sdk.openadsdk.core.model.UtC r19, java.lang.String r20, boolean r21) {
        /*
            r12 = this;
            r0 = r13
            r1 = r14
            r2 = r15
            r3 = r16
            r4 = r18
            com.bytedance.sdk.openadsdk.core.settings.bTk r5 = com.bytedance.sdk.openadsdk.core.PS.Zd()
            boolean r5 = r5.vx()
            if (r5 != 0) goto L12
            return
        L12:
            org.json.JSONObject r5 = new org.json.JSONObject
            r5.<init>()
            r6 = 0
            if (r1 == 0) goto L33
            com.bytedance.sdk.openadsdk.utils.xW r8 = r1.seu     // Catch: java.lang.Exception -> La4
            long r9 = r8.EW     // Catch: java.lang.Exception -> La4
            int r11 = (r9 > r6 ? 1 : (r9 == r6 ? 0 : -1))
            if (r11 <= 0) goto L33
            java.lang.String r9 = "client_start_time"
            long r10 = r15.EW(r8)     // Catch: java.lang.Exception -> La4
            r5.put(r9, r10)     // Catch: java.lang.Exception -> La4
            com.bytedance.sdk.openadsdk.utils.xW r1 = r1.seu     // Catch: java.lang.Exception -> La4
            long r8 = r4.EW(r1)     // Catch: java.lang.Exception -> La4
            goto L34
        L33:
            r8 = r6
        L34:
            java.lang.String r1 = "network_time"
            long r10 = r3.EW(r15)     // Catch: java.lang.Exception -> La4
            r5.put(r1, r10)     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "sever_time"
            r2 = r17
            r5.put(r1, r2)     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "client_end_time"
            long r2 = r4.EW(r3)     // Catch: java.lang.Exception -> La4
            r5.put(r1, r2)     // Catch: java.lang.Exception -> La4
            r1 = 1
            if (r21 == 0) goto L55
            java.lang.String r2 = "is_choose_ad"
            r5.put(r2, r1)     // Catch: java.lang.Exception -> La4
        L55:
            java.lang.String r1 = "open_ad"
            r2 = r20
            boolean r1 = r2.equals(r1)     // Catch: java.lang.Exception -> La4
            if (r1 == 0) goto L68
            java.lang.String r1 = "is_icon_only"
            boolean r3 = r19.nt()     // Catch: java.lang.Exception -> La4
            r5.put(r1, r3)     // Catch: java.lang.Exception -> La4
        L68:
            long r3 = r0.NP     // Catch: java.lang.Exception -> La4
            int r1 = (r3 > r6 ? 1 : (r3 == r6 ? 0 : -1))
            if (r1 <= 0) goto L96
            java.lang.String r1 = "enqueue_2_run_ts"
            long r6 = r0.lc     // Catch: java.lang.Exception -> La4
            long r6 = r6 - r3
            r5.put(r1, r6)     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "run_2_connect_end_ts"
            long r3 = r0.oA     // Catch: java.lang.Exception -> La4
            long r6 = r0.NP     // Catch: java.lang.Exception -> La4
            long r3 = r3 - r6
            r5.put(r1, r3)     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "connect_end_2_response_end_ts"
            long r3 = r0.bTk     // Catch: java.lang.Exception -> La4
            long r6 = r0.oA     // Catch: java.lang.Exception -> La4
            long r3 = r3 - r6
            r5.put(r1, r3)     // Catch: java.lang.Exception -> La4
            java.lang.String r1 = "response_end_2_callback_end_ts"
            long r3 = android.os.SystemClock.elapsedRealtime()     // Catch: java.lang.Exception -> La4
            long r6 = r0.bTk     // Catch: java.lang.Exception -> La4
            long r3 = r3 - r6
            r5.put(r1, r3)     // Catch: java.lang.Exception -> La4
        L96:
            java.lang.String r0 = "load_ad_time"
            r13 = r19
            r14 = r20
            r15 = r0
            r16 = r8
            r18 = r5
            com.bytedance.sdk.openadsdk.Zd.lc.EW(r13, r14, r15, r16, r18)     // Catch: java.lang.Exception -> La4
        La4:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.fg.EW(com.bytedance.sdk.component.NP.EW.AJB, com.bytedance.sdk.openadsdk.core.model.fg, com.bytedance.sdk.openadsdk.utils.xW, com.bytedance.sdk.openadsdk.utils.xW, int, com.bytedance.sdk.openadsdk.utils.xW, com.bytedance.sdk.openadsdk.core.model.UtC, java.lang.String, boolean):void");
    }

    /* JADX INFO: Access modifiers changed from: private */
    @Nullable
    public static String NP(int i, String str) {
        Object obj;
        if (i == 3) {
            return com.bytedance.sdk.component.utils.EW.lc(str);
        }
        if (i == 4) {
            Pair<Integer, String> decryptType4 = PangleEncryptManager.decryptType4(str);
            if (decryptType4 != null && (obj = decryptType4.second) != null) {
                String str2 = (String) obj;
                rHn.EW(true);
                return str2;
            }
            rHn.EW(false);
            rHn.EW(2, PangleEncryptConstant.CryptDataScene.GET_ADS, decryptType4 != null ? ((Integer) decryptType4.first).intValue() : 0);
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x007d A[Catch: all -> 0x0036, TRY_ENTER, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0009, B:6:0x0015, B:8:0x002e, B:13:0x003c, B:15:0x0050, B:17:0x0056, B:19:0x005a, B:21:0x0060, B:29:0x007d, B:37:0x00a9, B:38:0x00ad, B:41:0x00b5, B:45:0x00de, B:47:0x00f9, B:49:0x00ff, B:51:0x0109, B:55:0x011c, B:70:0x0140, B:74:0x0148, B:78:0x0154, B:80:0x015a, B:82:0x015e, B:86:0x0169, B:85:0x0165, B:77:0x0150, B:62:0x012e, B:64:0x0134, B:43:0x00cd, B:30:0x008f, B:32:0x0095, B:33:0x00a0, B:23:0x0068, B:25:0x0072), top: B:90:0x0009, inners: #1 }] */
    /* JADX WARN: Removed duplicated region for block: B:30:0x008f A[Catch: all -> 0x0036, TryCatch #0 {all -> 0x0036, blocks: (B:3:0x0009, B:6:0x0015, B:8:0x002e, B:13:0x003c, B:15:0x0050, B:17:0x0056, B:19:0x005a, B:21:0x0060, B:29:0x007d, B:37:0x00a9, B:38:0x00ad, B:41:0x00b5, B:45:0x00de, B:47:0x00f9, B:49:0x00ff, B:51:0x0109, B:55:0x011c, B:70:0x0140, B:74:0x0148, B:78:0x0154, B:80:0x015a, B:82:0x015e, B:86:0x0169, B:85:0x0165, B:77:0x0150, B:62:0x012e, B:64:0x0134, B:43:0x00cd, B:30:0x008f, B:32:0x0095, B:33:0x00a0, B:23:0x0068, B:25:0x0072), top: B:90:0x0009, inners: #1 }] */
    @Override // com.bytedance.sdk.openadsdk.core.du
    @androidx.annotation.WorkerThread
    @com.pgl.ssdk.ces.out.DungeonFlag
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.Zd.oA EW(org.json.JSONObject r17, java.lang.String r18, boolean r19) {
        /*
            Method dump skipped, instructions count: 400
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.fg.EW(org.json.JSONObject, java.lang.String, boolean):com.bytedance.sdk.openadsdk.Zd.oA");
    }

    /* JADX WARN: Can't wrap try/catch for region: R(18:19|(1:63)(5:23|24|(1:26)(1:62)|27|(16:29|30|31|32|33|(1:35)|(1:38)(1:56)|(1:42)|43|(1:45)(1:55)|46|(1:48)(1:54)|49|(1:51)|52|53))|61|30|31|32|33|(0)|(0)(0)|(2:40|42)|43|(0)(0)|46|(0)(0)|49|(0)|52|53) */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x00d0, code lost:
        r9 = 0;
     */
    /* JADX WARN: Removed duplicated region for block: B:35:0x00c8 A[Catch: all -> 0x00cd, TRY_LEAVE, TryCatch #2 {all -> 0x00cd, blocks: (B:33:0x00c2, B:35:0x00c8), top: B:68:0x00c2 }] */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0100  */
    @Override // com.bytedance.sdk.openadsdk.core.du
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.bytedance.sdk.openadsdk.Zd.oA NP(org.json.JSONObject r13) {
        /*
            Method dump skipped, instructions count: 296
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.fg.NP(org.json.JSONObject):com.bytedance.sdk.openadsdk.Zd.oA");
    }

    public static JSONArray NP(String str) {
        try {
            Set<String> NP2 = com.bytedance.sdk.component.adexpress.EW.NP.NP.NP(str);
            if (NP2 != null && NP2.size() != 0) {
                JSONArray jSONArray = new JSONArray();
                for (String str2 : NP2) {
                    com.bytedance.sdk.component.adexpress.EW.lc.NP EW2 = com.bytedance.sdk.component.adexpress.EW.NP.NP.EW(str2);
                    if (EW2 != null) {
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("id", EW2.NP());
                        jSONObject.put("md5", EW2.lc());
                        jSONArray.put(jSONObject);
                    }
                }
                return jSONArray;
            }
            return null;
        } catch (Exception e) {
            com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "getParentTplIds: ", e);
            return null;
        }
    }

    private void EW(Map<String, String> map, com.bytedance.sdk.component.oIF.NP.Zd zd) {
        if (map != null) {
            for (Map.Entry<String, String> entry : map.entrySet()) {
                try {
                    zd.NP(entry.getKey(), entry.getValue());
                } catch (Exception e) {
                    com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "ADD header exceptopn", e.getMessage());
                }
            }
        }
        try {
            zd.NP("User-Agent", com.bytedance.sdk.openadsdk.utils.WDI.lc());
        } catch (Exception e2) {
            com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "ADD header exceptopn", e2.getMessage());
        }
    }

    private void EW(JSONObject jSONObject, boolean z) {
        Object obj;
        if (seu.NP().PS()) {
            try {
                jSONObject.getJSONObject("header").put("aid", "4562");
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "reportETEvent error", e.getMessage());
            }
            com.bytedance.sdk.component.oIF.NP.Zd NP2 = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
            NP2.NP(com.bytedance.sdk.openadsdk.utils.WDI.dms());
            byte[] bArr = null;
            if (z) {
                com.bytedance.sdk.openadsdk.core.settings.bTk YeO = com.bytedance.sdk.openadsdk.core.settings.dms.YeO();
                PangleEncryptConstant.CryptDataScene cryptDataScene = PangleEncryptConstant.CryptDataScene.APP_LOG;
                boolean EW2 = YeO.EW(cryptDataScene);
                byte[] oA = oA(jSONObject.toString());
                if (EW2) {
                    Pair<Integer, byte[]> encryptType4WithoutBase64 = PangleEncryptManager.encryptType4WithoutBase64(oA);
                    if (encryptType4WithoutBase64 != null && (obj = encryptType4WithoutBase64.second) != null && ((byte[]) obj).length > 0) {
                        bArr = (byte[]) obj;
                        rHn.NP(true);
                    } else {
                        int intValue = encryptType4WithoutBase64 != null ? ((Integer) encryptType4WithoutBase64.first).intValue() : 0;
                        rHn.NP(false);
                        rHn.EW(1, cryptDataScene, intValue);
                    }
                }
                if (bArr != null) {
                    NP2.NP(HttpConnection.CONTENT_ENCODING, "union_sdk_encode");
                    NP2.NP("x-pgli18n", "4");
                    NP2.EW("application/octet-stream;tt-data=a", bArr);
                } else {
                    bArr = PangleEncryptManager.encryptV3(oA);
                    if (bArr == null) {
                        com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", "V3 encrypt failed");
                    } else {
                        EW(NP(), NP2);
                        NP2.EW("application/octet-stream;tt-data=a", bArr);
                    }
                }
            }
            if (bArr == null) {
                JSONObject EW3 = com.bytedance.sdk.component.utils.EW.EW(jSONObject);
                if (lc(EW3)) {
                    jSONObject = EW3;
                }
                EW(Zd(jSONObject), NP2);
                NP2.EW(jSONObject.toString(), PS.Zd().PS());
            }
            NP2.EW(7);
            NP2.EW("et_applog");
            NP2.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.fg.7
                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                    if (np == null || !np.bTk()) {
                        return;
                    }
                    np.Zd();
                }

                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                    iOException.getMessage();
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.du
    public void EW(@NonNull String str, List<FilterWord> list, String str2, String str3, String str4) {
        JSONObject NP2;
        if (com.bytedance.sdk.openadsdk.core.settings.seu.EW() && (NP2 = NP(str, list, str2, str3, str4)) != null) {
            com.bytedance.sdk.component.oIF.NP.Zd NP3 = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
            String Zd = com.bytedance.sdk.openadsdk.utils.WDI.Zd("/api/ad/union/dislike_event/");
            JSONObject EW2 = EW(PangleEncryptConstant.CryptDataScene.DISLIKE, NP2);
            String jSONObject = EW2 != null ? EW2.toString() : null;
            EW(NP3, EW2);
            NP3.NP(Zd);
            NP3.Zd(jSONObject);
            final com.bytedance.sdk.openadsdk.Wd.EW.oA oAVar = new com.bytedance.sdk.openadsdk.Wd.EW.oA(6);
            oAVar.EW(Zd).NP(jSONObject).EW();
            NP3.EW(7);
            NP3.EW("dislike");
            NP3.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.fg.8
                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                    if (np != null) {
                        oAVar.EW(np.bTk()).EW(np.EW()).Zd(np.NP()).lc(np.Zd());
                        return;
                    }
                    oAVar.EW(false).EW(com.bytedance.sdk.openadsdk.Wd.EW.oA.EW);
                }

                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                    oAVar.EW(false).Zd(iOException != null ? iOException.getMessage() : null);
                }
            });
            try {
                String optString = new JSONObject(str).optString(BidResponsedEx.KEY_CID, "");
                if (TextUtils.isEmpty(optString)) {
                    return;
                }
                com.bytedance.sdk.openadsdk.bTk.NP.EW().EW("dislike", optString, (String) null, (String) null);
            } catch (JSONException e) {
                com.bytedance.sdk.component.utils.ypP.NP(e.getMessage());
            }
        }
    }

    private static JSONObject EW(PangleEncryptConstant.CryptDataScene cryptDataScene, JSONObject jSONObject) {
        if (com.bytedance.sdk.openadsdk.core.settings.dms.YeO().EW(cryptDataScene)) {
            JSONObject encryptType4 = PangleEncryptManager.encryptType4(jSONObject, new phC(cryptDataScene));
            rHn.EW(encryptType4);
            return encryptType4;
        }
        return com.bytedance.sdk.component.utils.EW.EW(jSONObject);
    }

    private JSONArray EW(List<FilterWord> list) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONArray jSONArray = new JSONArray();
        for (FilterWord filterWord : list) {
            jSONArray.put(filterWord.getId());
        }
        return jSONArray;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(du.EW ew, com.bytedance.sdk.openadsdk.core.model.NP np) {
        ew.EW(-1, dZO.EW(-1));
        np.EW(-1);
        com.bytedance.sdk.openadsdk.core.model.NP.EW(np);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(du.NP np) {
        np.EW(-1, dZO.EW(-1));
    }

    public static JSONObject EW(AdSlot adSlot) {
        fH fHVar;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("personalized_ad", PS.Zd().kso());
            jSONObject.put("lmt", DeviceUtils.lc());
            jSONObject.put("coppa", seu.NP().AJB());
            jSONObject.put("gdpr", seu.NP().seu());
            jSONObject.put("is_gdpr_user", PS.Zd().vWG());
            jSONObject.put("ccpa", seu.NP().fg());
            if (adSlot != null && fH.EW.containsKey(Integer.valueOf(adSlot.getCodeId())) && (fHVar = fH.EW.get(Integer.valueOf(adSlot.getCodeId()))) != null) {
                jSONObject.put("lastadomain", fHVar.NP());
                jSONObject.put("lastbundle", fHVar.lc());
                jSONObject.put("lastclick", fHVar.Zd());
                jSONObject.put("lastskip", fHVar.oA());
            }
            EW(jSONObject, PubnativeRequest.Parameters.KEYWORDS, seu.NP().ypP());
            EW(jSONObject, "data", NP(adSlot));
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private static void EW(JSONObject jSONObject, String str, String str2) throws JSONException {
        if (TextUtils.isEmpty(str2)) {
            return;
        }
        jSONObject.put(str, str2);
    }

    private JSONObject EW(AdSlot adSlot, int i, com.bytedance.sdk.openadsdk.core.model.fg fgVar) {
        Object obj;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("id", adSlot.getCodeId());
            jSONObject.put("adtype", i);
            if (!TextUtils.isEmpty(adSlot.getAdId()) || !TextUtils.isEmpty(adSlot.getCreativeId()) || !TextUtils.isEmpty(adSlot.getExt())) {
                JSONObject jSONObject2 = new JSONObject();
                if (!TextUtils.isEmpty(adSlot.getAdId())) {
                    jSONObject2.put("ad_id", adSlot.getAdId());
                }
                if (!TextUtils.isEmpty(adSlot.getCreativeId())) {
                    jSONObject2.put(CampaignEx.JSON_KEY_CREATIVE_ID, adSlot.getCreativeId());
                }
                if (adSlot.getExt() != null) {
                    jSONObject2.put(Format.Fields.EXT, adSlot.getExt());
                }
                jSONObject.put("preview_ads", jSONObject2);
            }
            if (fgVar != null) {
                jSONObject.put("render_method", fgVar.dZO);
                int i2 = fgVar.dZO;
                if (i2 == 1) {
                    EW(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
                } else if (i2 == 2) {
                    EW(jSONObject, "accepted_size", adSlot.getExpressViewAcceptedWidth(), adSlot.getExpressViewAcceptedHeight());
                }
            } else {
                jSONObject.put("render_method", 1);
                EW(jSONObject, "accepted_size", adSlot.getImgAcceptedWidth(), adSlot.getImgAcceptedHeight());
            }
            jSONObject.put("ptpl_ids", NP(adSlot.getCodeId()));
            jSONObject.put("ugen_ptpl_ids", lc(adSlot.getCodeId()));
            jSONObject.put("ptpl_ids_v3", lc(adSlot.getCodeId() + "_v3"));
            jSONObject.put(IntentUtil.POS, AdSlot.getPosition(i));
            jSONObject.put("is_support_dpl", adSlot.isSupportDeepLink());
            if (adSlot.getNativeAdType() > 0 || i == 5) {
                jSONObject.put("is_origin_ad", true);
            }
            if (fgVar != null && (obj = fgVar.oIF) != null) {
                jSONObject.put("session_params", obj);
            }
            int adCount = adSlot.getAdCount();
            if (adCount <= 0) {
                adCount = 1;
            }
            if (adCount > 3) {
                adCount = 3;
            }
            adCount = (i == 7 || i == 8) ? 1 : 1;
            if (fgVar != null && fgVar.oA != null) {
                adCount = adSlot.getAdCount();
            }
            jSONObject.put("ad_count", adCount);
            if (i == 1) {
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.put("is_rotate_banner", adSlot.getIsRotateBanner());
                jSONObject3.put("rotate_time", adSlot.getRotateTime());
                jSONObject3.put("rotate_order", adSlot.getRotateOrder());
                jSONObject.put("banner", jSONObject3);
            }
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void EW(JSONObject jSONObject, String str, int i, int i2) {
        if (i <= 0 || i2 <= 0) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", i);
            jSONObject2.put("height", i2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    private void EW(JSONObject jSONObject, String str, float f, float f2) {
        if (f < 0.0f || f2 < 0.0f) {
            return;
        }
        JSONObject jSONObject2 = new JSONObject();
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject2.put("width", (int) f);
            jSONObject2.put("height", (int) f2);
            jSONArray.put(jSONObject2);
            jSONObject.put(str, jSONArray);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.du
    public void EW(JSONObject jSONObject, final du.NP np) {
        if (!com.bytedance.sdk.openadsdk.core.settings.seu.EW()) {
            if (np != null) {
                np.EW(1000, "Ad request is temporarily paused, Please contact your Pangle AM");
            }
        } else if (jSONObject == null || np == null) {
        } else {
            JSONObject EW2 = EW(PangleEncryptConstant.CryptDataScene.REWARD_VERIFY, jSONObject);
            final com.bytedance.sdk.openadsdk.Wd.EW.oA oAVar = new com.bytedance.sdk.openadsdk.Wd.EW.oA(5);
            com.bytedance.sdk.component.oIF.NP.Zd NP2 = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
            try {
                String EW3 = com.bytedance.sdk.openadsdk.dZO.Zd.EW(NP2, com.bytedance.sdk.openadsdk.utils.WDI.Zd("/api/ad/union/sdk/reward_video/reward/"));
                NP2.NP(EW3);
                oAVar.EW(EW3);
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e.getMessage());
            }
            EW(NP2, EW2);
            NP2.Zd(EW2 != null ? EW2.toString() : "");
            oAVar.EW(NP2.Zd()).EW();
            NP2.EW(10);
            NP2.EW("reward");
            NP2.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.fg.9
                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np2) {
                    if (np2 != null) {
                        if (np2.bTk() && !TextUtils.isEmpty(np2.Zd())) {
                            oAVar.EW(true).EW(np2.EW()).lc(np2.Zd());
                            try {
                                JSONObject jSONObject2 = new JSONObject(np2.Zd());
                                String NP3 = fg.NP(jSONObject2.optInt("cypher", -1), jSONObject2.optString("message"));
                                if (!TextUtils.isEmpty(NP3)) {
                                    try {
                                        jSONObject2 = new JSONObject(NP3);
                                    } catch (Throwable unused) {
                                    }
                                }
                                NP EW4 = NP.EW(jSONObject2);
                                int i = EW4.EW;
                                if (i != 20000) {
                                    np.EW(i, dZO.EW(i));
                                    return;
                                } else if (EW4.lc == null) {
                                    fg.this.EW(np);
                                    return;
                                } else {
                                    np.EW(EW4);
                                    return;
                                }
                            } catch (JSONException e2) {
                                com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e2.getMessage());
                                fg.this.EW(np);
                                return;
                            }
                        }
                        oAVar.EW(np2.bTk()).lc(np2.Zd()).EW(np2.EW()).Zd(np2.NP());
                        String EW5 = dZO.EW(-2);
                        int EW6 = np2.EW();
                        if (!np2.bTk() && !TextUtils.isEmpty(np2.NP())) {
                            EW5 = np2.NP();
                        }
                        np.EW(EW6, EW5);
                        return;
                    }
                    oAVar.EW(false).EW(com.bytedance.sdk.openadsdk.Wd.EW.oA.EW);
                    fg.this.EW(np);
                }

                @Override // com.bytedance.sdk.component.oIF.EW.EW
                public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                    String str;
                    if (iOException != null) {
                        str = iOException.getMessage();
                    } else {
                        str = "";
                    }
                    oAVar.EW(false).Zd(str);
                    np.EW(-2, str);
                }
            });
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.du
    public JSONObject EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return jSONObject;
        }
        try {
            int optInt = jSONObject.optInt("cypher", -1);
            String optString = jSONObject.optString("message");
            String optString2 = jSONObject.optString("auction_price", "");
            String NP2 = NP(optInt, optString);
            if (TextUtils.isEmpty(NP2)) {
                return jSONObject;
            }
            JSONObject jSONObject2 = new JSONObject(NP2);
            try {
                jSONObject2.put("auction_price", optString2);
            } catch (Throwable unused) {
            }
            return jSONObject2;
        } catch (Throwable unused2) {
            return jSONObject;
        }
    }

    private void EW(com.bytedance.sdk.component.oIF.NP.Zd zd, JSONObject jSONObject) {
        try {
            if (lc(jSONObject) && jSONObject.optInt("cypher") == 4) {
                zd.NP("x-pgli18n", "4");
                zd.NP("Content-Type", "application/json; charset=utf-8");
            }
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.openadsdk.core.du
    public com.bytedance.sdk.component.adexpress.EW.lc.EW EW() {
        com.bytedance.sdk.component.adexpress.EW.lc.EW ew = null;
        if (com.bytedance.sdk.openadsdk.core.settings.seu.EW()) {
            long currentTimeMillis = (System.currentTimeMillis() / 1000) - com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tpl_fetch_model", AttributeType.DATE, 0L);
            String jio = PS.Zd().jio();
            String NP2 = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("tpl_fetch_model", "last_url", "");
            if (currentTimeMillis <= PS.Zd().PVN() && currentTimeMillis >= 0 && TextUtils.equals(jio, NP2)) {
                String NP3 = com.bytedance.sdk.openadsdk.multipro.Zd.Zd.NP("tpl_fetch_model", GuardianManager.MODEL, "");
                try {
                    if (!TextUtils.isEmpty(NP3)) {
                        return com.bytedance.sdk.component.adexpress.EW.lc.EW.Zd(NP3);
                    }
                } catch (Exception unused) {
                }
            }
            com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
            try {
                lc.NP(com.bytedance.sdk.openadsdk.dZO.Zd.EW(lc, jio));
            } catch (Exception e) {
                com.bytedance.sdk.component.utils.ypP.EW("NetApiImpl", e.getMessage());
            }
            com.bytedance.sdk.component.oIF.NP EW2 = lc.EW();
            if (EW2 != null) {
                try {
                    if (EW2.bTk()) {
                        String Zd = EW2.Zd();
                        ew = com.bytedance.sdk.component.adexpress.EW.lc.EW.Zd(Zd);
                        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tpl_fetch_model", AttributeType.DATE, Long.valueOf(System.currentTimeMillis() / 1000));
                        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tpl_fetch_model", GuardianManager.MODEL, Zd);
                        com.bytedance.sdk.openadsdk.multipro.Zd.Zd.EW("tpl_fetch_model", "last_url", jio);
                        return ew;
                    }
                    return null;
                } catch (Exception unused2) {
                    return ew;
                }
            }
            return null;
        }
        return null;
    }

    @Override // com.bytedance.sdk.openadsdk.core.du
    public void EW(String str) {
        com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
        lc.NP(str);
        lc.EW("upload_bidding");
        lc.EW(7);
        lc.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.fg.10
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                np.Zd();
            }
        });
    }

    @Override // com.bytedance.sdk.openadsdk.core.du
    public void EW(JSONObject jSONObject, String str) {
        com.bytedance.sdk.component.oIF.NP.Zd NP2 = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().NP();
        NP2.NP(str);
        NP2.EW(jSONObject);
        NP2.EW(5);
        NP2.EW("apm_pv");
        NP2.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.fg.2
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
            }

            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                np.Zd();
            }
        });
    }
}
