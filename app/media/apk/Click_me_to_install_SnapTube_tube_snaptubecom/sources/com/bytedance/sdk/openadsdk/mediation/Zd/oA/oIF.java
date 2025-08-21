package com.bytedance.sdk.openadsdk.mediation.Zd.oA;

import android.text.TextUtils;
import com.bytedance.sdk.openadsdk.mediation.YB.XiW;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.mbridge.msdk.MBridgeConstans;
import java.util.Calendar;
import java.util.Comparator;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes.dex */
public class oIF {
    private static Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc> EW = null;
    private static String NP = "KEY_LOAD_SEQ";
    private static String lc = "KEY_LOAD_SEQ_TIME";

    public static Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc> EW() {
        Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc> comparator = EW;
        return comparator != null ? comparator : NP();
    }

    public static Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc> NP() {
        Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc> comparator = new Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc>() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.oA.oIF.1
            @Override // java.util.Comparator
            /* renamed from: EW */
            public int compare(com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar, com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2) {
                if (lcVar.MsH() > lcVar2.MsH()) {
                    return -1;
                }
                if (lcVar.MsH() < lcVar2.MsH()) {
                    return 1;
                }
                if (lcVar.MsH() == lcVar2.MsH()) {
                    if (lcVar.fH() == 1 || lcVar.oKp() < lcVar2.oKp()) {
                        return -1;
                    }
                    if (lcVar.oKp() > lcVar2.oKp()) {
                        return 1;
                    }
                    return 0;
                }
                return 0;
            }
        };
        EW = comparator;
        return comparator;
    }

    public static int Zd() {
        long NP2 = fg.EW((String) null, com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).NP(lc, 0L);
        long currentTimeMillis = System.currentTimeMillis();
        boolean EW2 = EW(new Date(NP2), new Date(currentTimeMillis));
        fg.EW((String) null, com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).EW(lc, currentTimeMillis);
        int i = 0;
        int NP3 = fg.EW((String) null, com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).NP(NP, 0);
        if (EW2) {
            i = NP3;
        }
        int i2 = i + 1;
        fg.EW((String) null, com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW()).EW(NP, i2);
        return i2;
    }

    public static String lc() {
        return UUID.randomUUID().toString();
    }

    public static void EW(List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list, Comparator<com.bytedance.sdk.openadsdk.mediation.lc.lc> comparator) {
        if (comparator == null) {
            XiW.EW(list);
        } else {
            XiW.EW(list, comparator);
        }
    }

    public static com.bytedance.sdk.openadsdk.mediation.EW.oA EW(String str, Jjt jjt) {
        if (jjt != null) {
            switch (jjt.ypP()) {
                case 1:
                    return new com.bytedance.sdk.openadsdk.mediation.EW.EW.EW();
                case 2:
                    return new com.bytedance.sdk.openadsdk.mediation.EW.EW.Zd();
                case 3:
                case 4:
                    return new com.bytedance.sdk.openadsdk.mediation.EW.EW.oIF();
                case 5:
                    return new com.bytedance.sdk.openadsdk.mediation.EW.EW.oA();
                case 6:
                default:
                    return null;
                case 7:
                    return new com.bytedance.sdk.openadsdk.mediation.EW.EW.bTk();
                case 8:
                    return new com.bytedance.sdk.openadsdk.mediation.EW.EW.lc();
                case 9:
                    return new com.bytedance.sdk.openadsdk.mediation.EW.EW.NP();
                case 10:
                    if (jjt.oA() == 1) {
                        return new com.bytedance.sdk.openadsdk.mediation.EW.EW.Zd();
                    }
                    if (jjt.oA() == 2) {
                        return new com.bytedance.sdk.openadsdk.mediation.EW.EW.lc();
                    }
                    return null;
            }
        }
        return null;
    }

    public static Map<String, Object> EW(Jjt jjt, com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, Map<String, Object> map, com.bytedance.sdk.openadsdk.mediation.NP.Zd.bTk btk, int i, int i2, boolean z, long j) {
        HashMap hashMap = new HashMap();
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW lc2 = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().lc(jjt.Wd());
        if (lc2 != null) {
            hashMap.put("tt_ad_network_config_appid", lc2.EW());
            hashMap.put("tt_ad_network_config_appKey", lc2.NP());
        } else {
            String Wd = jjt.Wd();
            if (btk == null) {
                if (btk != null && jjt.Ps() == -4 && !TextUtils.isEmpty(Wd) && Wd.equals(null)) {
                    throw null;
                }
            } else {
                throw null;
            }
        }
        hashMap.put("tt_ad_origin_type", Integer.valueOf(jjt.seu()));
        hashMap.put("tt_ad_sub_type", Integer.valueOf(jjt.oA()));
        if (lcVar != null) {
            com.bytedance.sdk.openadsdk.mediation.NP.oA dms = lcVar.dms();
            if (dms != null) {
                hashMap.putAll(dms.EW());
            }
            int UtC = lcVar.UtC();
            int du = lcVar.du();
            if (UtC < 0) {
                UtC = 0;
            }
            if (du < 0) {
                du = 0;
            }
            hashMap.put("ad_height", Integer.valueOf(du));
            hashMap.put("ad_width", Integer.valueOf(UtC));
            hashMap.put("ad_type", Integer.valueOf(lcVar.MsH()));
        }
        hashMap.put("key_mediation_rit_req_type", Integer.valueOf(i));
        hashMap.put("key_mediation_rit_req_type_src", Integer.valueOf(i2));
        hashMap.put("key_is_from_developer_req", Boolean.valueOf(z));
        hashMap.put("key_requestwfb_ms", Long.valueOf(j));
        if (lcVar != null) {
            hashMap.put(PAGMConst.KEY_MEDIATION_LINK_ID, lcVar.qcH());
            hashMap.put(PAGMConst.KEY_MEDIATION_PRIME_RIT, lcVar.Jjt());
            com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA EW2 = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().EW(lcVar.Jjt());
            if (EW2 != null) {
                hashMap.put(PAGMConst.KEY_MEDIATION_WATERFALL_ID, Long.valueOf(EW2.UtC()));
                hashMap.put(PAGMConst.KEY_MEDIATION_WATERFALL_VERSION, EW2.rHn());
            }
        }
        String EW3 = EW(lcVar, jjt);
        if (!TextUtils.isEmpty(EW3)) {
            hashMap.put(PAGMConst.KEY_MEDIATION_REQ_ID, EW3);
        }
        if (map != null && map.size() > 0) {
            hashMap.putAll(map);
        }
        return hashMap;
    }

    public static String EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, Jjt jjt) {
        String qcH = lcVar != null ? lcVar.qcH() : null;
        if (jjt != null) {
            return (qcH + "_") + jjt.Mw();
        }
        return qcH;
    }

    public static Jjt EW(com.bytedance.sdk.openadsdk.mediation.NP.lc lcVar, int i, int i2) {
        Jjt jjt = new Jjt();
        jjt.lc("pangle");
        jjt.oA(lcVar.Jjt());
        jjt.seu(0);
        jjt.bTk(MBridgeConstans.ENDCARD_URL_TYPE_PL);
        jjt.NP("1");
        jjt.AJB(i);
        jjt.YB(i2);
        jjt.dZO(lcVar.MsH());
        jjt.EW("%1$s%2$sAdapter");
        return jjt;
    }

    private static boolean EW(Date date, Date date2) {
        Calendar calendar = Calendar.getInstance();
        calendar.setTime(date);
        Calendar calendar2 = Calendar.getInstance();
        calendar2.setTime(date2);
        return calendar.get(1) == calendar2.get(1) && calendar.get(2) == calendar2.get(2) && calendar.get(5) == calendar2.get(5);
    }
}
