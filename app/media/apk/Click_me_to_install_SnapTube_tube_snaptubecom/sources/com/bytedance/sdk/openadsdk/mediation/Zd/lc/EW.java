package com.bytedance.sdk.openadsdk.mediation.Zd.lc;

import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.NP.bTk;
import com.bytedance.sdk.openadsdk.mediation.NP.lc;
import com.bytedance.sdk.openadsdk.mediation.Zd.lc.NP.oA;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMBaseAd;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;
/* loaded from: classes.dex */
public class EW {
    private final Map<String, Integer> EW = new HashMap();
    private final Map<String, Integer> NP = new HashMap();

    public void EW(String str, String str2, int i) {
        Map<String, Integer> map = this.EW;
        map.put(str + "_" + str2, Integer.valueOf(i));
    }

    public void NP(String str, String str2, int i) {
        Map<String, Integer> map = this.NP;
        map.put(str + "_" + str2, Integer.valueOf(i));
    }

    public int EW(String str, String str2) {
        Map<String, Integer> map = this.EW;
        Integer num = map.get(str + "_" + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1800000;
    }

    public int NP(String str, String str2) {
        Map<String, Integer> map = this.NP;
        Integer num = map.get(str + "_" + str2);
        if (num != null) {
            return num.intValue();
        }
        return 1;
    }

    public int EW(oA oAVar, lc lcVar, lc lcVar2, String str) {
        if (oAVar == null || oAVar.EW == null) {
            return 4;
        }
        String Jjt = lcVar2 != null ? lcVar2.Jjt() : "";
        String du = oAVar.EW.du();
        String rkJ = oAVar.EW.rkJ();
        PAGMBaseAd.AdIsReadyStatus ltG = oAVar.EW.ltG();
        if (ltG == PAGMBaseAd.AdIsReadyStatus.ADN_NO_READY_API) {
            if (oAVar.EW.Jjt()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": The advertisement has been show ---:" + du + ", adslotid:" + rkJ);
                return 7;
            } else if (EW(Jjt, oAVar.EW)) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": The advertisement has expired (M configuration) ---:" + du + ", adslotid:" + rkJ);
                return 2;
            } else if (!EW(lcVar, lcVar2, oAVar.EW)) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": adslot does not meet ---:" + du + ", adslotid:" + rkJ);
                return 6;
            } else {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": successful reuse: ---" + du + ", adslotid:" + rkJ);
                return -1;
            }
        } else if (oAVar.EW.Jjt()) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": The advertisement has been show ---:" + du + ", adslotid:" + rkJ);
            return 7;
        } else if (ltG == PAGMBaseAd.AdIsReadyStatus.AD_IS_NOT_READY) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": isready is false ---:" + du + ", adslotid:" + rkJ);
            return 5;
        } else if (!EW(lcVar, lcVar2, oAVar.EW)) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": adslot does not meet ---:" + du + ", adslotid:" + rkJ);
            return 6;
        } else {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-" + str + ": successful reuse: ---" + du + ", adslotid:" + rkJ);
            return -1;
        }
    }

    public final boolean EW(String str, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar) {
        if (lcVar == null) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Advertising has been Destroy, deemed to expire ------");
            return true;
        }
        boolean z = SystemClock.elapsedRealtime() > lcVar.Mw() + ((long) EW(str, lcVar.rkJ()));
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-Use the expiration time of the configuration to judge ----------");
        return z;
    }

    public static boolean EW(lc lcVar, lc lcVar2, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar3) {
        if (lcVar != null && lcVar2 != null) {
            if (lcVar.PVN() != lcVar2.PVN()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- orientation, a1: " + lcVar.PVN() + ", a2: " + lcVar2.PVN());
                return false;
            }
            bTk ypP = lcVar.ypP();
            bTk ypP2 = lcVar2.ypP();
            if (ypP != null || ypP2 != null) {
                if (ypP != null && ypP2 != null) {
                    if (ypP.NP() != ypP2.NP()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- isMuted, a1: " + ypP.NP() + ", a2: " + ypP2.NP());
                        return false;
                    }
                } else {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- options=null, a1: " + ypP + ", a2: " + ypP2);
                    return false;
                }
            }
            if (lcVar.YB() != lcVar2.YB()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- bannerSize, a1: " + lcVar.YB() + ", a2: " + lcVar2.YB());
                return false;
            } else if (lcVar.UtC() != lcVar2.UtC()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- ImgWidth, a1: " + lcVar.UtC() + ", a2: " + lcVar2.UtC());
                return false;
            } else if (lcVar.du() != lcVar2.du()) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- ImgHeight, a1: " + lcVar.du() + ", a2: " + lcVar2.du());
                return false;
            } else {
                if (lcVar3 != null && "pangle".equals(lcVar3.du())) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-pangle compliance judgment enter");
                    if (lcVar3.eZ() == 3 && lcVar.dZO() != lcVar2.dZO()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- pangle splashButtonType, a1: " + lcVar.dZO() + ", a2: " + lcVar2.dZO());
                        return false;
                    } else if (lcVar.seu() != lcVar2.seu()) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- pangle downloadDialogType, a1: " + lcVar.seu() + ", a2: " + lcVar2.seu());
                        return false;
                    } else {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "-==-pangle compatible judgment OK, adslot compatibility");
                    }
                }
                if (lcVar.Ps() != null && lcVar2.Ps() != null) {
                    if (!lcVar.Ps().equals(lcVar2.Ps())) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- rewardName, a1: " + lcVar.Ps() + ", a2: " + lcVar2.Ps());
                        return false;
                    }
                } else if (lcVar.Ps() != null || lcVar2.Ps() != null) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- rewardName=null, a1: " + lcVar.Ps() + ", a2: " + lcVar2.Ps());
                    return false;
                }
                if (lcVar.rHn() != lcVar2.rHn()) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- rewardAmount, a1: " + lcVar.rHn() + ", a2: " + lcVar2.rHn());
                    return false;
                }
                if (lcVar.XiW() != null && lcVar2.XiW() != null) {
                    if (!lcVar.XiW().equals(lcVar2.XiW())) {
                        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- reward, userId, a1: " + lcVar.XiW() + ", a2: " + lcVar2.XiW());
                        return false;
                    }
                } else if (lcVar.XiW() != null || lcVar2.XiW() != null) {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- reward, userId=null, a1: " + lcVar.XiW() + ", a2: " + lcVar2.XiW());
                    return false;
                }
                if (lcVar.rkJ() != null && lcVar2.rkJ() != null) {
                    if (EW(lcVar.rkJ(), lcVar2.rkJ())) {
                        return true;
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- customData, a1: " + lcVar.rkJ().toString() + ", a2: " + lcVar2.rkJ().toString());
                    return false;
                } else if (lcVar.rkJ() == null && lcVar2.rkJ() == null) {
                    return true;
                } else {
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- customData=null, a1: " + lcVar.rkJ() + ", a2: " + lcVar2.rkJ());
                    return false;
                }
            }
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- adSlot = null, a1: " + lcVar + ", a2: " + lcVar2);
        return false;
    }

    public static boolean EW(Map<String, String> map, Map<String, String> map2) {
        if (map == null && map2 == null) {
            return true;
        }
        if (map == null || map2 == null || map.size() != map2.size()) {
            return false;
        }
        Set<String> keySet = map.keySet();
        if (keySet != null) {
            for (String str : keySet) {
                if (str != null) {
                    String str2 = map.get(str);
                    String str3 = map2.get(str);
                    if (str2 != null || str3 != null) {
                        if (!TextUtils.equals(str2, str3)) {
                            return false;
                        }
                    }
                }
            }
        }
        return true;
    }
}
