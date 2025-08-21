package com.bytedance.sdk.openadsdk.Zd.EW;

import android.text.TextUtils;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.Wd.lc.lc;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.du;
import com.bytedance.sdk.openadsdk.utils.MP;
import com.bytedance.sdk.openadsdk.utils.rHn;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class ypP implements com.bytedance.sdk.component.bTk.EW.NP.lc {
    public du<com.bytedance.sdk.openadsdk.Zd.EW> EW;
    private final lc NP = lc.EW();

    /* JADX INFO: Access modifiers changed from: private */
    public HashMap<String, List<com.bytedance.sdk.component.bTk.EW.Zd.EW>> Zd(List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list) {
        HashMap<String, List<com.bytedance.sdk.component.bTk.EW.Zd.EW>> hashMap = new HashMap<>();
        new ArrayList();
        for (int i = 0; i < list.size(); i++) {
            com.bytedance.sdk.component.bTk.EW.Zd.EW ew = list.get(i);
            JSONObject oIF = ew.oIF();
            if (oIF != null) {
                String optString = oIF.optString("app_log_url");
                List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list2 = hashMap.get(optString);
                if (list2 == null) {
                    list2 = new ArrayList<>();
                    hashMap.put(optString, list2);
                }
                list2.add(ew);
            }
        }
        return hashMap;
    }

    private boolean lc(List<com.bytedance.sdk.openadsdk.Zd.EW> list) {
        JSONObject lc;
        if (list == null || list.size() == 0 || (lc = list.get(0).lc()) == null) {
            return true;
        }
        return TextUtils.isEmpty(lc.optString("app_log_url"));
    }

    public com.bytedance.sdk.openadsdk.Zd.oA NP(List<lc.EW> list) {
        if (this.EW == null) {
            this.EW = PS.lc();
        }
        if (list != null && list.size() != 0 && com.bytedance.sdk.openadsdk.core.settings.seu.EW()) {
            JSONObject jSONObject = new JSONObject();
            try {
                JSONArray jSONArray = new JSONArray();
                for (lc.EW ew : list) {
                    jSONArray.put(ew.NP);
                }
                jSONObject.put("stats_list", jSONArray);
                long currentTimeMillis = System.currentTimeMillis();
                long j = currentTimeMillis / 1000;
                jSONObject.put(CampaignEx.JSON_KEY_ST_TS, j);
                jSONObject.put("ts_ms", currentTimeMillis);
                String Zd = com.bytedance.sdk.openadsdk.core.seu.NP().Zd();
                if (Zd == null) {
                    Zd = "";
                }
                String EW = rHn.EW();
                StringBuilder sb = new StringBuilder(EW);
                sb.append("-");
                sb.append(currentTimeMillis);
                jSONObject.put("req_sign", com.bytedance.sdk.component.utils.oA.EW(Zd + j + BuildConfig.VERSION_NAME));
                jSONObject.put("req_uniq", com.bytedance.sdk.component.utils.oA.EW(sb.toString()));
                return this.EW.NP(jSONObject);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.NP.lc
    public void EW(final List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list, @Nullable final com.bytedance.sdk.component.bTk.EW.NP.NP np) {
        com.bytedance.sdk.component.bTk.EW.Zd.EW ew;
        if (list == null || list.isEmpty() || (ew = list.get(0)) == null) {
            return;
        }
        byte Zd = ew.Zd();
        final ArrayList arrayList = new ArrayList();
        if (Zd == 0) {
            com.bytedance.sdk.openadsdk.Mw.lc.EW(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.1
                @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew2 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                    ew2.NP("applog");
                    return ew2;
                }
            });
            MP.EW(new com.bytedance.sdk.component.dZO.lc.NP(7, "upload_ad_event") { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.2
                @Override // java.lang.Runnable
                public void run() {
                    Iterator it2;
                    try {
                        it2 = ypP.this.Zd(list).entrySet().iterator();
                    } catch (Throwable th) {
                        com.bytedance.sdk.component.utils.ypP.EW("OverSeaEventUploadImp", th.getMessage());
                        it2 = null;
                    }
                    if (it2 == null) {
                        com.bytedance.sdk.component.bTk.EW.NP.NP np2 = np;
                        if (np2 != null) {
                            np2.EW(arrayList);
                            return;
                        }
                        return;
                    }
                    while (it2.hasNext()) {
                        try {
                            EW.EW(EW.Zd);
                            List<com.bytedance.sdk.component.bTk.EW.Zd.EW> list2 = (List) ((Map.Entry) it2.next()).getValue();
                            ArrayList arrayList2 = new ArrayList();
                            for (com.bytedance.sdk.component.bTk.EW.Zd.EW ew2 : list2) {
                                arrayList2.add(new com.bytedance.sdk.openadsdk.Zd.EW(ew2.lc(), ew2.oIF()));
                            }
                            com.bytedance.sdk.openadsdk.Zd.oA EW = ypP.this.EW(arrayList2);
                            if (np != null && EW != null) {
                                boolean z = EW.Zd;
                                if (ypP.this.EW(arrayList2, EW)) {
                                    z = true;
                                }
                                arrayList.add(new com.bytedance.sdk.component.bTk.EW.NP.lc.EW(new com.bytedance.sdk.component.bTk.EW.NP.lc.NP(EW.EW, EW.NP, EW.lc, z, ""), list2));
                                if (EW.NP == 200) {
                                    EW.EW(EW.Zd, true);
                                    com.bytedance.sdk.openadsdk.Mw.lc.NP(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.2.1
                                        @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                        public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                            com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                            ew3.NP("applog");
                                            return ew3;
                                        }
                                    });
                                } else if (z) {
                                    EW.EW(EW.Zd, false);
                                    com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.2.2
                                        @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                        public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                            com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                            ew3.NP("applog");
                                            return ew3;
                                        }
                                    });
                                } else {
                                    com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.2.3
                                        @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                        public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                            com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                            ew3.NP("applog");
                                            return ew3;
                                        }
                                    });
                                }
                            }
                            if (np != null && EW == null) {
                                com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.2.4
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew3.NP("applog");
                                        return ew3;
                                    }
                                });
                            }
                        } catch (Throwable th2) {
                            com.bytedance.sdk.component.utils.ypP.EW("OverSeaEventUploadImp", th2.getMessage());
                        }
                    }
                    com.bytedance.sdk.component.bTk.EW.NP.NP np3 = np;
                    if (np3 != null) {
                        np3.EW(arrayList);
                    }
                }
            });
        } else if (Zd == 1) {
            final ArrayList arrayList2 = new ArrayList();
            for (com.bytedance.sdk.component.bTk.EW.Zd.EW ew2 : list) {
                arrayList2.add(new lc.EW(ew2.lc(), ew2.oIF()));
            }
            EW.EW(EW.oA);
            if (arrayList2.size() > 0) {
                com.bytedance.sdk.openadsdk.Mw.lc.EW(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.3
                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                        ew3.NP("stats");
                        return ew3;
                    }
                });
                MP.EW(new com.bytedance.sdk.component.dZO.lc.NP(6, "upload_stats_event") { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.4
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.Zd.oA NP = ypP.this.NP(arrayList2);
                        if (np != null && NP != null) {
                            arrayList.add(new com.bytedance.sdk.component.bTk.EW.NP.lc.EW(new com.bytedance.sdk.component.bTk.EW.NP.lc.NP(NP.EW, NP.NP, NP.lc, NP.Zd, ""), list));
                            np.EW(arrayList);
                            if (NP.NP == 200) {
                                EW.EW(EW.oA, true);
                                com.bytedance.sdk.openadsdk.Mw.lc.NP(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.4.1
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew3.NP("stats");
                                        return ew3;
                                    }
                                });
                            } else if (NP.Zd) {
                                EW.EW(EW.oA, false);
                                com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.4.2
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew3.NP("stats");
                                        return ew3;
                                    }
                                });
                            } else {
                                com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.4.3
                                    @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                    public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                        com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                        ew3.NP("stats");
                                        return ew3;
                                    }
                                });
                            }
                        }
                        if (np != null && NP == null) {
                            com.bytedance.sdk.openadsdk.Mw.lc.lc(new com.bytedance.sdk.openadsdk.Mw.Zd() { // from class: com.bytedance.sdk.openadsdk.Zd.EW.ypP.4.4
                                @Override // com.bytedance.sdk.openadsdk.Mw.Zd
                                public com.bytedance.sdk.openadsdk.Mw.NP.EW generatorModel() {
                                    com.bytedance.sdk.openadsdk.Mw.NP.EW ew3 = new com.bytedance.sdk.openadsdk.Mw.NP.EW();
                                    ew3.NP("stats");
                                    return ew3;
                                }
                            });
                        }
                    }
                });
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(List<com.bytedance.sdk.openadsdk.Zd.EW> list, com.bytedance.sdk.openadsdk.Zd.oA oAVar) {
        int i;
        return !lc(list) && (i = oAVar.NP) >= 400 && i < 500;
    }

    public com.bytedance.sdk.openadsdk.Zd.oA EW(List<com.bytedance.sdk.openadsdk.Zd.EW> list) {
        if (this.EW == null) {
            this.EW = PS.lc();
        }
        if (this.EW == null) {
            return null;
        }
        int sq = com.bytedance.sdk.openadsdk.core.settings.dms.YeO().sq();
        if (3 == sq) {
            return this.EW.EW(this.NP.EW(this.NP.EW(list, false), System.currentTimeMillis(), this.NP.NP(), true), this.NP.EW(list), true);
        } else if (2 == sq) {
            long currentTimeMillis = System.currentTimeMillis();
            JSONObject NP = this.NP.NP();
            this.EW.EW(this.NP.EW(this.NP.EW(list, true), currentTimeMillis, NP, true), this.NP.EW(list), true);
            return this.EW.EW(this.NP.EW(this.NP.NP(list), currentTimeMillis, NP, false), this.NP.EW(list), false);
        } else {
            return this.EW.EW(this.NP.EW(list, System.currentTimeMillis(), this.NP.NP(), false), this.NP.EW(list), false);
        }
    }
}
