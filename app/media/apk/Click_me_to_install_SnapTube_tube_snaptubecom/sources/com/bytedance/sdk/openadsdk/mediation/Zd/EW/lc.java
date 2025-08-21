package com.bytedance.sdk.openadsdk.mediation.Zd.EW;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.playercommon.exoplayer2.DefaultLoadControl;
import com.mbridge.msdk.playercommon.exoplayer2.trackselection.AdaptiveTrackSelection;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private int EW;
    private String Jjt;
    private NP Mw;
    private int NP;
    private long Wd;
    private com.bytedance.sdk.openadsdk.mediation.NP.lc.EW bTk;
    private com.bytedance.sdk.openadsdk.mediation.lc.lc dms;
    private com.bytedance.sdk.openadsdk.mediation.NP.lc ypP;
    private boolean lc = false;
    private boolean Zd = false;
    private long oA = -1;
    private boolean oIF = false;
    private boolean dZO = false;
    private boolean seu = true;
    private int AJB = -1;
    private String YB = "";

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public class AnonymousClass2 implements Runnable {
        public AnonymousClass2() {
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!lc.this.lc) {
                lc.this.oIF = true;
                if (lc.this.bTk != null) {
                    if (lc.this.Mw != null && !lc.this.dZO) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify back-in, there are already results, and directly call back to developers");
                        lc.this.dZO = true;
                        lc.this.Mw.EW(lc.this.bTk);
                        return;
                    }
                    return;
                }
                if (lc.this.oA == -1) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify back in, come in to initiate a request");
                    lc.this.oA = SystemClock.elapsedRealtime();
                    if (lc.this.seu) {
                        lc.this.oA();
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify recovery in and prepare for the request, but you can't try");
                    }
                } else if (SystemClock.elapsedRealtime() - lc.this.oA > AdaptiveTrackSelection.DEFAULT_MIN_TIME_BETWEEN_BUFFER_REEVALUTATION_MS) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify back in, and then come in but greater than 2s, initiate a request");
                    if (lc.this.seu) {
                        lc.this.oA();
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify recovery in and prepare for the request, but you can't try");
                    }
                }
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.2.1
                    @Override // java.lang.Runnable
                    public void run() {
                        if (lc.this.lc) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify's backwide pockets, have been destroy, directly return");
                        } else if (lc.this.Mw != null && !lc.this.dZO) {
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify call back to the bottom, giving the developer Verify call back");
                            lc.this.dZO = true;
                            com.bytedance.sdk.openadsdk.mediation.NP.lc.EW ew = new com.bytedance.sdk.openadsdk.mediation.NP.lc.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.2.1.1
                                @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                                public boolean EW() {
                                    return false;
                                }

                                @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                                public float NP() {
                                    if (lc.this.ypP != null) {
                                        return lc.this.ypP.rHn();
                                    }
                                    return 0.0f;
                                }

                                @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                                public Map<String, Object> Zd() {
                                    HashMap hashMap = new HashMap();
                                    hashMap.put("isGroMoreServerSideVerify", Boolean.TRUE);
                                    hashMap.put("transId", lc.this.Jjt);
                                    hashMap.put("reason", 0);
                                    String str = "";
                                    if (lc.this.ypP != null && lc.this.ypP.rkJ() != null) {
                                        str = lc.this.ypP.rkJ().get("media_extra");
                                    }
                                    hashMap.put("media_extra", str);
                                    hashMap.put("errorCode", Integer.valueOf(lc.this.AJB));
                                    hashMap.put("errorMsg", lc.this.YB);
                                    return hashMap;
                                }

                                @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                                public String lc() {
                                    if (lc.this.ypP != null) {
                                        return lc.this.ypP.Ps();
                                    }
                                    return "";
                                }
                            };
                            NP np = lc.this.Mw;
                            if (lc.this.bTk != null) {
                                ew = lc.this.bTk;
                            }
                            np.EW(ew);
                        }
                    }
                }, 3000L);
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify back in, has been destroy, directly return");
        }
    }

    /* loaded from: classes.dex */
    public class EW implements Runnable {
        private final int NP;

        public EW(int i) {
            this.NP = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (lc.this.bTk == null && !lc.this.dZO && lc.this.seu && !lc.this.lc && !lc.this.Zd) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "--==-- ServerSide reward verify for the " + this.NP + "th retry request");
                lc.this.oA();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface NP {
        void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc.EW ew);
    }

    public lc(String str) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA EW2;
        com.bytedance.sdk.openadsdk.mediation.Zd.AJB.Zd lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc();
        if (lc != null && (EW2 = lc.EW(str)) != null) {
            this.EW = EW2.MP();
            this.NP = EW2.xW();
        }
        if (this.EW < 0) {
            this.EW = DefaultLoadControl.DEFAULT_MIN_BUFFER_MS;
        }
    }

    private void Zd() {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Showlisten to come in, start timing");
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.4
            @Override // java.lang.Runnable
            public void run() {
                if (lc.this.oA == -1 && !lc.this.lc && !lc.this.Zd) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Showlisten timing to time, initiate a request");
                    lc.this.oA();
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new EW(1), 3000L);
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new EW(2), 6000L);
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new EW(3), 9000L);
                    return;
                }
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "--==-- showListen has timed out, has been destroyed, or skipped, or is later than complete/verify callback, return directly");
            }
        }, this.EW);
    }

    private String bTk() {
        String str;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("os", "android");
            jSONObject.put("sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("app_id", com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().bTk());
            jSONObject.put("play_start_ts", this.Wd);
            jSONObject.put("play_end_ts", System.currentTimeMillis());
            if (TextUtils.isEmpty(this.Jjt)) {
                str = UUID.randomUUID().toString();
                this.Jjt = str;
            } else {
                str = this.Jjt;
            }
            jSONObject.put("trans_id", str);
            com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar = this.ypP;
            String str2 = "";
            jSONObject.put("prime_rit", lcVar != null ? lcVar.Jjt() : "");
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 = this.dms;
            jSONObject.put("adn_rit", lcVar2 != null ? lcVar2.rkJ() : "");
            com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3 = this.dms;
            jSONObject.put("adn_name", lcVar3 != null ? lcVar3.du() : "");
            com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar4 = this.ypP;
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_NAME, lcVar4 != null ? lcVar4.Ps() : "");
            com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar5 = this.ypP;
            jSONObject.put(CampaignEx.JSON_KEY_REWARD_AMOUNT, lcVar5 != null ? lcVar5.rHn() : 0);
            com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar6 = this.ypP;
            if (lcVar6 != null && lcVar6.rkJ() != null) {
                str2 = this.ypP.rkJ().get("media_extra");
            }
            jSONObject.put("media_extra", str2);
        } catch (JSONException unused) {
        }
        return com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(jSONObject).toString();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void oA() {
        com.bytedance.sdk.openadsdk.mediation.oA.NP.oA NP2 = com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().NP().NP();
        NP2.EW(com.bytedance.sdk.openadsdk.mediation.Zd.lc.Zd());
        String lc = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().lc();
        if (!TextUtils.isEmpty(lc)) {
            NP2.EW("X-Tt-Env", lc);
            NP2.EW("x-use-ppe", "1");
        }
        NP2.EW("User-Agent", com.bytedance.sdk.openadsdk.mediation.lc.NP.EW);
        NP2.NP(bTk());
        NP2.EW(new com.bytedance.sdk.openadsdk.mediation.oA.NP.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.5
            @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.EW
            public void EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.NP np, final com.bytedance.sdk.openadsdk.mediation.oA.NP.lc lcVar) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.5.1
                    @Override // java.lang.Runnable
                    public void run() {
                        lc.this.EW(lcVar);
                    }
                });
            }

            @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.EW
            public void EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.NP np, final IOException iOException) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.5.2
                    @Override // java.lang.Runnable
                    public void run() {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "--==-- ServerSide verify http error: " + iOException.toString());
                    }
                });
            }
        });
    }

    public void NP() {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.1
            @Override // java.lang.Runnable
            public void run() {
                lc.this.lc = true;
            }
        });
    }

    public void lc() {
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new AnonymousClass2());
    }

    public boolean EW() {
        boolean z = this.NP == 1;
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Judging whether the M server-side incentive verification is opened:".concat(String.valueOf(z)));
        return z;
    }

    public void EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2) {
        this.Wd = System.currentTimeMillis();
        this.ypP = lcVar;
        this.dms = lcVar2;
        Zd();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.lc lcVar) {
        if (this.lc) {
            return;
        }
        if (lcVar == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "--==-- ServerSide verify netResponse is null");
            return;
        }
        try {
            JSONObject NP2 = com.bytedance.sdk.openadsdk.mediation.YB.NP.NP(new JSONObject(lcVar.EW()));
            if (NP2 != null) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "--==-- responseBodyData: ".concat(String.valueOf(NP2)));
                final boolean optBoolean = NP2.optBoolean("verify");
                this.AJB = NP2.optInt("code");
                this.YB = NP2.optString("err_msg", "");
                JSONObject jSONObject = NP2.getJSONObject("data");
                final int i = jSONObject.getInt("reason");
                final String optString = jSONObject.optString(CampaignEx.JSON_KEY_REWARD_NAME);
                final int optInt = jSONObject.optInt(CampaignEx.JSON_KEY_REWARD_AMOUNT);
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "isVerify=" + optBoolean + ", errorCode=" + this.AJB + ", reason=" + i + ", rewardName=" + optString + ", rewardAmount=" + optInt);
                this.bTk = new com.bytedance.sdk.openadsdk.mediation.NP.lc.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc.3
                    @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                    public boolean EW() {
                        return optBoolean;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                    public float NP() {
                        return optInt;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                    public Map<String, Object> Zd() {
                        HashMap hashMap = new HashMap();
                        hashMap.put("isGroMoreServerSideVerify", Boolean.TRUE);
                        hashMap.put("transId", lc.this.Jjt);
                        hashMap.put("reason", Integer.valueOf(i));
                        String str = "";
                        if (lc.this.ypP != null && lc.this.ypP.rkJ() != null) {
                            str = lc.this.ypP.rkJ().get("media_extra");
                        }
                        hashMap.put("media_extra", str);
                        hashMap.put("errorCode", Integer.valueOf(lc.this.AJB));
                        hashMap.put("errorMsg", lc.this.YB);
                        return hashMap;
                    }

                    @Override // com.bytedance.sdk.openadsdk.mediation.NP.lc.EW
                    public String lc() {
                        return optString;
                    }
                };
                this.seu = false;
                int i2 = this.AJB;
                if ((i2 == 0 || i2 == 20000) && this.oIF && this.Mw != null && !this.dZO) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "-==-Verify interface requests back, call back to developer verFy");
                    this.dZO = true;
                    this.Mw.EW(this.bTk);
                    return;
                }
                return;
            }
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW("SS_REWARD_VERIFY", "--==-- ServerSide verify responseBodyData is null");
        } catch (JSONException unused) {
        }
    }

    public void EW(NP np) {
        this.Mw = np;
    }
}
