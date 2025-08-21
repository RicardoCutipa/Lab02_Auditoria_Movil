package com.bytedance.sdk.openadsdk.core;

import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.Nullable;
import com.bytedance.sdk.openadsdk.AdSlot;
import com.bytedance.sdk.openadsdk.FilterWord;
import com.bytedance.sdk.openadsdk.TTAdConstant;
import com.bytedance.sdk.openadsdk.core.dms.EW.NP;
import com.bytedance.sdk.openadsdk.utils.jio;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.common.BidResponsedEx;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import net.pubnative.library.request.PubnativeAsset;
import o.e05;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {

    /* loaded from: classes.dex */
    public static class EW {
        public String EW;
        public int NP;

        public EW(String str, int i) {
            this.EW = str;
            this.NP = i;
        }
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.YB AJB(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.YB yb = new com.bytedance.sdk.openadsdk.core.model.YB();
        yb.EW(jSONObject.optString("deeplink_url"));
        yb.NP(jSONObject.optString("fallback_url"));
        yb.EW(jSONObject.optInt("fallback_type"));
        return yb;
    }

    private static boolean EW(int i) {
        return i == 2 || i == 3 || i == 8;
    }

    public static AdSlot NP(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        String optString = jSONObject.optString("mCodeId", "");
        int optInt = jSONObject.optInt("mImgAcceptedWidth", 0);
        int optInt2 = jSONObject.optInt("mImgAcceptedHeight", 0);
        int optInt3 = jSONObject.optInt("mAdCount", 6);
        boolean optBoolean = jSONObject.optBoolean("mSupportDeepLink", true);
        String optString2 = jSONObject.optString("mRewardName", "");
        int optInt4 = jSONObject.optInt("mRewardAmount", 0);
        String optString3 = jSONObject.optString("mMediaExtra", "");
        String optString4 = jSONObject.optString("mUserID", "");
        jSONObject.optInt("mOrientation", 2);
        int optInt5 = jSONObject.optInt("mNativeAdType", 0);
        boolean optBoolean2 = jSONObject.optBoolean("mIsAutoPlay", false);
        boolean optBoolean3 = jSONObject.optBoolean("mIsExpressAd", false);
        String optString5 = jSONObject.optString("mBidAdm", "");
        return new AdSlot.Builder().setCodeId(optString).setImageAcceptedSize(optInt, optInt2).setExpressViewAcceptedSize((float) jSONObject.optDouble("mExpressViewAcceptedWidth", 0.0d), (float) jSONObject.optDouble("mExpressViewAcceptedHeight", 0.0d)).setAdCount(optInt3).setSupportDeepLink(optBoolean).setRewardName(optString2).setRewardAmount(optInt4).setMediaExtra(optString3).setUserID(optString4).setNativeAdType(optInt5).setIsAutoPlay(optBoolean2).isExpressAd(optBoolean3).withBid(optString5).setDurationSlotType(jSONObject.optInt("mDurationSlotType", 0)).build();
    }

    private static Map<String, Object> YB(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            if (!TextUtils.isEmpty(next)) {
                hashMap.put(next, jSONObject.opt(next));
            }
        }
        return hashMap;
    }

    private static com.bytedance.sdk.openadsdk.core.model.Zd Zd(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        int optInt = jSONObject.optInt("splash_clickarea", 2);
        int optInt2 = jSONObject.optInt("splash_layout_id", 1);
        long optLong = jSONObject.optLong("load_wait_time", 0L);
        long j = optLong >= 0 ? optLong : 0L;
        com.bytedance.sdk.openadsdk.core.model.Zd zd = new com.bytedance.sdk.openadsdk.core.model.Zd();
        zd.EW(optInt);
        zd.NP(optInt2);
        zd.EW(j);
        return zd;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.lc bTk(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.lc lcVar = new com.bytedance.sdk.openadsdk.core.model.lc();
        lcVar.NP(jSONObject.optString("app_name"));
        lcVar.lc(jSONObject.optString(CampaignEx.JSON_KEY_PACKAGE_NAME));
        lcVar.EW(jSONObject.optString(DownloadModel.DOWNLOAD_URL));
        lcVar.EW(jSONObject.optDouble("score", -1.0d));
        lcVar.EW(jSONObject.optInt("comment_num", -1));
        lcVar.NP(jSONObject.optInt(CampaignEx.JSON_KEY_APP_SIZE, 0));
        lcVar.Zd(jSONObject.optString("app_category"));
        return lcVar;
    }

    private static com.bytedance.sdk.openadsdk.core.model.oA dZO(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.oA oAVar = new com.bytedance.sdk.openadsdk.core.model.oA();
        if (jSONObject == null) {
            oAVar.lc(0);
            oAVar.Zd(0);
            oAVar.NP(new ArrayList());
            oAVar.oA(0);
            oAVar.EW(new ArrayList());
            oAVar.NP(0);
            oAVar.EW(0);
            return oAVar;
        }
        oAVar.lc(jSONObject.optInt("interceptor_x", 0));
        oAVar.Zd(jSONObject.optInt("interceptor_y", 0));
        JSONArray optJSONArray = jSONObject.optJSONArray("interceptor_page");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                arrayList.add(Integer.valueOf(optJSONArray.optInt(i)));
            }
        }
        oAVar.NP(arrayList);
        oAVar.oA(jSONObject.optInt("interceptor_interval_time", 0));
        JSONArray optJSONArray2 = jSONObject.optJSONArray("url_regular");
        ArrayList arrayList2 = new ArrayList();
        if (optJSONArray2 != null) {
            for (int i2 = 0; i2 < optJSONArray2.length(); i2++) {
                arrayList2.add(optJSONArray2.optString(i2));
            }
        }
        oAVar.EW(arrayList2);
        oAVar.NP(jSONObject.optInt("boc_index", 0));
        oAVar.EW(jSONObject.optInt("is_act", 0));
        return oAVar;
    }

    private static com.bytedance.sdk.openadsdk.core.ypP.bTk.EW lc(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.ypP.bTk.EW ew = new com.bytedance.sdk.openadsdk.core.ypP.bTk.EW();
        ew.EW(jSONObject.optString("id"));
        ew.NP(jSONObject.optString("md5"));
        ew.lc(jSONObject.optString("url"));
        return ew;
    }

    private static FilterWord oA(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        try {
            FilterWord filterWord = new FilterWord();
            filterWord.setId(jSONObject.optString("id"));
            filterWord.setName(jSONObject.optString("name"));
            filterWord.setIsSelected(jSONObject.optBoolean("is_selected"));
            JSONArray optJSONArray = jSONObject.optJSONArray("options");
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    FilterWord oA = oA(optJSONArray.optJSONObject(i));
                    if (oA != null && oA.isValid()) {
                        filterWord.addOption(oA);
                    }
                }
            }
            return filterWord;
        } catch (Throwable unused) {
            return null;
        }
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.PS oIF(JSONObject jSONObject) {
        com.bytedance.sdk.openadsdk.core.model.PS ps = new com.bytedance.sdk.openadsdk.core.model.PS();
        if (jSONObject == null) {
            ps.EW(10L);
            ps.NP(20L);
            ps.lc(10L);
            ps.Zd(20L);
            ps.EW("");
            return ps;
        }
        ps.EW(jSONObject.optLong("onlylp_loading_maxtime", 10L));
        ps.NP(jSONObject.optLong("straight_lp_showtime", 20L));
        ps.lc(jSONObject.optLong("onlyagg_loading_maxtime", 10L));
        ps.Zd(jSONObject.optLong("straight_agg_showtime", 20L));
        ps.EW(jSONObject.optString("loading_text", ""));
        return ps;
    }

    @Nullable
    private static com.bytedance.sdk.openadsdk.core.model.ypP seu(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        com.bytedance.sdk.openadsdk.core.model.ypP ypp = new com.bytedance.sdk.openadsdk.core.model.ypP();
        ypp.EW(jSONObject.optInt("if_send_click", 0));
        return ypp;
    }

    @Nullable
    public static Pair<com.bytedance.sdk.openadsdk.core.model.EW, ArrayList<Integer>> EW(JSONObject jSONObject, AdSlot adSlot, com.bytedance.sdk.openadsdk.core.model.fg fgVar, com.bytedance.sdk.openadsdk.core.model.NP np) {
        com.bytedance.sdk.openadsdk.core.model.NP np2;
        if (jSONObject == null) {
            return null;
        }
        try {
            com.bytedance.sdk.openadsdk.core.model.EW ew = new com.bytedance.sdk.openadsdk.core.model.EW();
            ew.EW(jSONObject.optString("request_id"));
            ew.EW(jSONObject.optInt("ret"));
            int i = 0;
            ew.NP(jSONObject.optInt("multi_ad_style", 0));
            ew.NP(jSONObject.optString("message"));
            String optString = jSONObject.optString("gdid_encrypted");
            if (jSONObject.has("choose_ui_data")) {
                ew.EW(jSONObject.optJSONObject("choose_ui_data"));
                ew.EW(true);
            }
            String optString2 = jSONObject.optString("auction_price");
            if (ew.NP() != 0) {
                return null;
            }
            JSONArray optJSONArray = jSONObject.optJSONArray("creatives");
            ArrayList arrayList = new ArrayList();
            if (optJSONArray != null) {
                int length = optJSONArray.length();
                ArrayList arrayList2 = ew.YB() ? new ArrayList() : null;
                for (int i2 = 0; i2 < optJSONArray.length(); i2++) {
                    com.bytedance.sdk.openadsdk.core.model.UtC EW2 = EW(optJSONArray.optJSONObject(i2), adSlot, fgVar);
                    if (EW2 != null && ew.YB()) {
                        if (EW2.Mw() == 30) {
                            EW2.seu(true);
                        } else {
                            ew.NP(0);
                            arrayList2 = null;
                        }
                    }
                    int EW3 = EW(EW2);
                    if (EW3 != 200) {
                        if (EW2 != null) {
                            com.bytedance.sdk.openadsdk.Zd.lc.NP(EW2, com.bytedance.sdk.openadsdk.utils.WDI.lc(EW2.Jr()), EW3);
                        } else {
                            com.bytedance.sdk.openadsdk.Zd.lc.NP((com.bytedance.sdk.openadsdk.core.model.UtC) null, "", EW3);
                        }
                        arrayList.add(Integer.valueOf(EW3));
                        if (arrayList2 != null && EW2 != null) {
                            arrayList2.add(new EW(EW2.VdK(), EW3));
                        }
                    } else {
                        EW2.seu(optString2);
                        if (!TextUtils.isEmpty(optString)) {
                            EW2.rkJ(optString);
                        }
                        ew.EW(EW2);
                    }
                }
                if (arrayList2 != null && !arrayList2.isEmpty()) {
                    EW((ArrayList<EW>) arrayList2);
                }
                np2 = np;
                i = length;
            } else {
                np2 = np;
            }
            EW(i, ew, arrayList, np2);
            return new Pair<>(ew, arrayList);
        } catch (Throwable th) {
            com.bytedance.sdk.component.utils.ypP.EW("TTAD.AdInfoFactory", th.getMessage());
            return null;
        }
    }

    private static int lc(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        int i;
        String lc = com.bytedance.sdk.openadsdk.utils.WDI.lc(utC.Jr());
        if (utC.bv() == 0) {
            i = EW(utC.XS());
            if (i != 200) {
                com.bytedance.sdk.openadsdk.Zd.lc.lc(utC, lc, i);
                return i;
            }
        } else {
            i = 200;
        }
        int ktR = utC.ktR();
        if (ktR != 2 && ktR != 3) {
            if (ktR == 4) {
                int EW2 = EW(utC.XN());
                if (EW2 != 200) {
                    com.bytedance.sdk.openadsdk.Zd.lc.lc(utC, lc, EW2);
                    return EW2;
                }
                return EW2;
            } else if (ktR != 8) {
                return i;
            }
        }
        if (Zd(utC) && TextUtils.isEmpty(utC.eZ())) {
            com.bytedance.sdk.openadsdk.Zd.lc.lc(utC, lc, 406);
            return 406;
        }
        return i;
    }

    private static boolean Zd(com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        return (utC.ZdT() || utC.TgP()) ? false : true;
    }

    /* JADX WARN: Code restructure failed: missing block: B:13:0x0033, code lost:
        if (r3 != 8) goto L12;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int NP(com.bytedance.sdk.openadsdk.core.model.UtC r8) {
        /*
            int r0 = r8.Jr()
            java.lang.String r0 = com.bytedance.sdk.openadsdk.utils.WDI.lc(r0)
            int r1 = r8.bv()
            r2 = 200(0xc8, float:2.8E-43)
            if (r1 != 0) goto L1c
            com.bytedance.sdk.openadsdk.core.model.YB r1 = r8.XS()
            int r1 = EW(r1)
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r8, r0, r1)
            goto L1e
        L1c:
            r1 = 200(0xc8, float:2.8E-43)
        L1e:
            int r3 = r8.ktR()
            r4 = 2
            r5 = 406(0x196, float:5.69E-43)
            r6 = 417(0x1a1, float:5.84E-43)
            r7 = 407(0x197, float:5.7E-43)
            if (r3 == r4) goto L7c
            r4 = 3
            if (r3 == r4) goto L7c
            r4 = 4
            if (r3 == r4) goto L36
            r4 = 8
            if (r3 == r4) goto L7c
            goto L91
        L36:
            com.bytedance.sdk.openadsdk.core.model.lc r3 = r8.XN()
            if (r3 != 0) goto L42
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r8, r0, r7)
            r1 = 407(0x197, float:5.7E-43)
            goto L91
        L42:
            java.lang.String r4 = r3.lc()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L5c
            java.lang.String r4 = r3.EW()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L5c
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r8, r0, r6)
            r1 = 417(0x1a1, float:5.84E-43)
            goto L91
        L5c:
            java.lang.String r4 = r3.lc()
            boolean r4 = android.text.TextUtils.isEmpty(r4)
            if (r4 == 0) goto L6c
            r1 = 416(0x1a0, float:5.83E-43)
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r8, r0, r1)
            goto L91
        L6c:
            java.lang.String r3 = r3.EW()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L91
            r1 = 408(0x198, float:5.72E-43)
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r8, r0, r1)
            goto L91
        L7c:
            boolean r3 = Zd(r8)
            if (r3 == 0) goto L91
            java.lang.String r3 = r8.eZ()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L91
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r8, r0, r5)
            r1 = 406(0x196, float:5.69E-43)
        L91:
            if (r1 == r6) goto L9e
            if (r1 == r7) goto L9e
            if (r1 != r5) goto L98
            goto L9e
        L98:
            if (r1 == r2) goto L9d
            com.bytedance.sdk.openadsdk.Zd.lc.NP(r8, r0, r1)
        L9d:
            return r2
        L9e:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.NP.NP(com.bytedance.sdk.openadsdk.core.model.UtC):int");
    }

    private static void EW(int i, final com.bytedance.sdk.openadsdk.core.model.EW ew, final ArrayList<Integer> arrayList, final com.bytedance.sdk.openadsdk.core.model.NP np) {
        if (ew == null || i < 2 || !ew.oIF()) {
            return;
        }
        final int size = i - (ew.lc() != null ? ew.lc().size() : 0);
        final boolean z = ew.dZO() == null;
        if (size > 0 || z) {
            com.bytedance.sdk.openadsdk.Wd.lc.EW();
            com.bytedance.sdk.openadsdk.Wd.lc.EW("choose_ad_parsing_error", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.NP.1
                @Override // com.bytedance.sdk.openadsdk.Wd.NP
                public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("req_id", com.bytedance.sdk.openadsdk.core.model.EW.this.EW());
                    jSONObject.put("material_error", size);
                    jSONObject.put("choose_ui_error", z ? 1 : 0);
                    ArrayList arrayList2 = arrayList;
                    if (arrayList2 != null && !arrayList2.isEmpty()) {
                        jSONObject.put("mate_unavailable_code_list", new JSONArray((Collection) arrayList).toString());
                    }
                    com.bytedance.sdk.openadsdk.core.model.NP np2 = np;
                    if (np2 != null) {
                        jSONObject.put("server_res_str", np2.EW());
                    }
                    return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("choose_ad_parsing_error").NP(jSONObject.toString());
                }
            });
        }
    }

    @Nullable
    public static com.bytedance.sdk.openadsdk.core.model.UtC EW(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        return EW(jSONObject, (AdSlot) null, (com.bytedance.sdk.openadsdk.core.model.fg) null);
    }

    /* JADX WARN: Code restructure failed: missing block: B:139:0x05bb, code lost:
        if (r13.optBoolean("is_html", false) != false) goto L141;
     */
    @androidx.annotation.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static com.bytedance.sdk.openadsdk.core.model.UtC EW(org.json.JSONObject r13, com.bytedance.sdk.openadsdk.AdSlot r14, com.bytedance.sdk.openadsdk.core.model.fg r15) {
        /*
            Method dump skipped, instructions count: 1742
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.NP.EW(org.json.JSONObject, com.bytedance.sdk.openadsdk.AdSlot, com.bytedance.sdk.openadsdk.core.model.fg):com.bytedance.sdk.openadsdk.core.model.UtC");
    }

    private static void EW(com.bytedance.sdk.openadsdk.core.model.UtC utC, String str) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("reason_code", -1);
            jSONObject.put("error_code", -1);
            com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, str, "load_vast_fail", jSONObject);
        } catch (Exception unused) {
        }
    }

    private static void EW(final com.bytedance.sdk.openadsdk.core.model.UtC utC, final String str, final com.bytedance.sdk.openadsdk.core.dms.EW ew, final long j, final NP.EW ew2) {
        com.bytedance.sdk.openadsdk.Zd.lc.EW(new com.bytedance.sdk.component.dZO.dZO("vast_parser") { // from class: com.bytedance.sdk.openadsdk.core.NP.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    JSONObject jSONObject = new JSONObject();
                    com.bytedance.sdk.openadsdk.core.dms.EW ew3 = ew;
                    String str2 = "load_vast_fail";
                    if (ew3 != null) {
                        if (!TextUtils.isEmpty(ew3.seu()) && !TextUtils.isEmpty(ew.bTk()) && ew.dZO() > 0.0d) {
                            jSONObject.put(IntentUtil.DURATION, System.currentTimeMillis() - j);
                            NP.EW ew4 = ew2;
                            if (ew4 != null) {
                                jSONObject.put("wrapper_count", ew4.NP);
                                jSONObject.put("impression_links_null", ew2.lc);
                            }
                            str2 = "load_vast_success";
                        }
                        jSONObject.put("reason_code", -3);
                        jSONObject.put("error_code", -3);
                    } else {
                        jSONObject.put("reason_code", -2);
                        NP.EW ew5 = ew2;
                        if (ew5 != null) {
                            jSONObject.put("error_code", ew5.EW);
                        }
                    }
                    com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, str, str2, jSONObject);
                    com.bytedance.sdk.openadsdk.core.dms.EW ew6 = ew;
                    if (ew6 != null && ew6.NP() != null && TextUtils.isEmpty(ew.NP().bTk())) {
                        JSONObject jSONObject2 = new JSONObject();
                        try {
                            jSONObject2.put("error_code", 1000);
                            jSONObject2.put(PubnativeAsset.DESCRIPTION, "1000:Image url is null");
                        } catch (Throwable unused) {
                        }
                        com.bytedance.sdk.openadsdk.Zd.lc.NP(utC, str, "load_vast_icon_fail", jSONObject2);
                        ew.EW((com.bytedance.sdk.openadsdk.core.dms.NP) null);
                    }
                } catch (Exception unused2) {
                }
            }
        });
    }

    private static Pair<com.bytedance.sdk.openadsdk.core.dms.EW, NP.EW> EW(String str, int i, int i2) {
        int i3;
        int i4;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        if (i2 == 1 || i2 == 5) {
            i3 = 0;
            i4 = 0;
        } else {
            i3 = jio.lc(PS.EW());
            i4 = jio.Zd(PS.EW());
            if (i == 2) {
                i4 = i3;
                i3 = i4;
            }
        }
        com.bytedance.sdk.openadsdk.core.dms.EW.EW.oA oAVar = new com.bytedance.sdk.openadsdk.core.dms.EW.EW.oA(PS.EW(), i3, i4);
        return new Pair<>(oAVar.EW(str, new ArrayList()), oAVar.bTk);
    }

    private static void EW(com.bytedance.sdk.openadsdk.core.dms.EW ew, com.bytedance.sdk.openadsdk.core.model.UtC utC) {
        ew.EW(utC);
        if (!EW(utC.ktR())) {
            utC.du(2);
        }
        utC.Zd(1);
        utC.EW(ew);
        if (!TextUtils.isEmpty(ew.Zd())) {
            utC.Jjt(ew.Zd());
        }
        if (!TextUtils.isEmpty(ew.oA())) {
            utC.Mw(ew.oA());
        }
        utC.dms(ew.bTk());
        utC.EW((com.bytedance.sdk.openadsdk.core.model.lc) null);
        e05 kso = utC.kso();
        if (kso == null) {
            kso = new e05();
        }
        kso.E(ew.oIF());
        kso.d(ew.dZO());
        kso.w(null);
        kso.l(null);
        kso.t(null);
        utC.EW(kso);
        if (ew.NP() != null && !TextUtils.isEmpty(ew.NP().oA())) {
            com.bytedance.sdk.openadsdk.core.model.Jjt jjt = new com.bytedance.sdk.openadsdk.core.model.Jjt();
            jjt.EW(ew.NP().oA());
            jjt.EW(ew.NP().NP());
            jjt.NP(ew.NP().lc());
            utC.EW(jjt);
        } else if (utC.vx() == null) {
            com.bytedance.sdk.openadsdk.core.model.Jjt jjt2 = new com.bytedance.sdk.openadsdk.core.model.Jjt();
            jjt2.EW("https://sf16-fe-tos-sg.i18n-pglstatp.com/obj/ad-pattern-sg/static/images/2023620white.jpeg");
            jjt2.EW(98);
            jjt2.NP(98);
            utC.EW(jjt2);
        }
    }

    @Nullable
    private static e05 EW(JSONObject jSONObject, com.bytedance.sdk.openadsdk.core.model.UtC utC, boolean z) {
        int optInt;
        if (jSONObject == null) {
            return null;
        }
        e05 e05Var = new e05();
        e05Var.k(jSONObject.optInt("cover_height"));
        e05Var.D(jSONObject.optInt("cover_width"));
        e05Var.g(jSONObject.optString("resolution"));
        e05Var.f(jSONObject.optLong(Format.Fields.SIZE));
        double optDouble = jSONObject.optDouble("video_duration", 0.0d);
        e05Var.d(optDouble);
        int i = 1;
        int optInt2 = jSONObject.optInt("replay_time", 1);
        if (optDouble <= 15.0d && utC.Ps() != 1 && com.bytedance.sdk.openadsdk.core.model.UtC.oA(utC)) {
            i = optInt2;
        }
        e05Var.b(i);
        e05Var.l(jSONObject.optString(IntentUtil.COVER_URL));
        e05Var.E(jSONObject.optString(CampaignEx.JSON_KEY_VIDEO_URL));
        e05Var.t(jSONObject.optString(CampaignEx.JSON_NATIVE_VIDEO_ENDCARD));
        e05Var.H(jSONObject.optString("playable_download_url"));
        e05Var.w(jSONObject.optString("file_hash"));
        e05Var.y(jSONObject.optInt("if_playable_loading_show", 0));
        e05Var.M(jSONObject.optInt("remove_loading_page_type", 0));
        e05Var.e(jSONObject.optInt("fallback_endcard_judge", 0));
        e05Var.G(jSONObject.optInt("video_preload_size", 307200));
        e05Var.v(jSONObject.optInt("reward_video_cached_type", 0));
        e05Var.J(jSONObject.optInt("execute_cached_type", 0));
        if (z) {
            optInt = jSONObject.optInt("endcard_render", 0);
        } else {
            optInt = jSONObject.optInt("endcard_render", -1);
        }
        e05Var.s(optInt);
        return e05Var;
    }

    /* JADX WARN: Code restructure failed: missing block: B:42:0x0086, code lost:
        if (r0 != 50) goto L50;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private static int EW(com.bytedance.sdk.openadsdk.core.model.UtC r5) {
        /*
            r0 = 401(0x191, float:5.62E-43)
            r1 = 0
            if (r5 != 0) goto Lb
            java.lang.String r5 = ""
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r1, r5, r0)
            return r0
        Lb:
            int r2 = r5.Jr()
            java.lang.String r2 = com.bytedance.sdk.openadsdk.utils.WDI.lc(r2)
            java.lang.String r3 = r5.QK()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Lbd
            java.lang.String r3 = r5.QK()
            int r3 = r3.length()
            r4 = 1
            if (r3 > r4) goto L2a
            goto Lbd
        L2a:
            boolean r3 = r5.TgP()
            if (r3 == 0) goto L64
            int r3 = r5.Jr()
            if (r3 >= 0) goto L47
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.DF()
            if (r3 == 0) goto L44
            com.bytedance.sdk.openadsdk.AdSlot r3 = r5.DF()
            r3.getDurationSlotType()
            goto L47
        L44:
            r5.Kps()
        L47:
            boolean r3 = r5.PKB()
            if (r3 == 0) goto L4f
            java.lang.String r2 = "fullscreen_interstitial_ad"
        L4f:
            java.lang.String r3 = r5.tKy()
            boolean r3 = android.text.TextUtils.isEmpty(r3)
            if (r3 == 0) goto L5f
            java.lang.String r3 = "load_html_fail"
            com.bytedance.sdk.openadsdk.Zd.lc.NP(r5, r2, r3, r1)
            return r0
        L5f:
            java.lang.String r0 = "load_html_success"
            com.bytedance.sdk.openadsdk.Zd.lc.NP(r5, r2, r0, r1)
        L64:
            int r0 = r5.bv()
            if (r0 != 0) goto La9
            int r0 = r5.Gx()
            r1 = 2
            r3 = 200(0xc8, float:2.8E-43)
            if (r0 == r1) goto L9b
            r1 = 3
            if (r0 == r1) goto L9b
            r1 = 4
            if (r0 == r1) goto L9b
            r1 = 5
            if (r0 == r1) goto L89
            r1 = 15
            if (r0 == r1) goto L89
            r1 = 16
            if (r0 == r1) goto L9b
            r1 = 50
            if (r0 == r1) goto L89
            goto La9
        L89:
            o.e05 r0 = r5.kso()
            boolean r1 = r5.ZdT()
            int r0 = EW(r0, r1)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r5, r2, r0)
            return r0
        L9b:
            java.util.List r0 = r5.FEW()
            int r0 = EW(r0)
            if (r0 == r3) goto La9
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r5, r2, r0)
            return r0
        La9:
            com.bytedance.sdk.openadsdk.core.settings.bTk r0 = com.bytedance.sdk.openadsdk.core.settings.dms.YeO()
            boolean r0 = r0.xPu()
            if (r0 == 0) goto Lb8
            int r5 = lc(r5)
            goto Lbc
        Lb8:
            int r5 = NP(r5)
        Lbc:
            return r5
        Lbd:
            r0 = 402(0x192, float:5.63E-43)
            com.bytedance.sdk.openadsdk.Zd.lc.lc(r5, r2, r0)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.core.NP.EW(com.bytedance.sdk.openadsdk.core.model.UtC):int");
    }

    private static int EW(com.bytedance.sdk.openadsdk.core.model.YB yb) {
        if (yb == null) {
            return 200;
        }
        if (TextUtils.isEmpty(yb.EW())) {
            return 403;
        }
        if (TextUtils.isEmpty(yb.NP())) {
            return 404;
        }
        return (yb.lc() == 1 || yb.lc() == 2) ? 200 : 405;
    }

    private static int EW(e05 e05Var, boolean z) {
        if (e05Var == null) {
            return TTAdConstant.VIDEO_INFO_CODE;
        }
        if (TextUtils.isEmpty(e05Var.q())) {
            return TTAdConstant.VIDEO_URL_CODE;
        }
        if (z || !TextUtils.isEmpty(e05Var.a())) {
            return 200;
        }
        return TTAdConstant.VIDEO_COVER_URL_CODE;
    }

    private static int EW(com.bytedance.sdk.openadsdk.core.model.lc lcVar) {
        if (lcVar == null) {
            return TTAdConstant.DOWNLOAD_APP_INFO_CODE;
        }
        if (TextUtils.isEmpty(lcVar.EW())) {
            return TTAdConstant.DOWNLOAD_URL_CODE;
        }
        if (TextUtils.isEmpty(lcVar.lc())) {
            return TTAdConstant.PACKAGE_NAME_CODE;
        }
        return 200;
    }

    private static int EW(List<com.bytedance.sdk.openadsdk.core.model.Jjt> list) {
        if (list == null) {
            return TTAdConstant.IMAGE_LIST_CODE;
        }
        if (list.size() <= 0) {
            return TTAdConstant.IMAGE_LIST_SIZE_CODE;
        }
        for (com.bytedance.sdk.openadsdk.core.model.Jjt jjt : list) {
            if (jjt == null) {
                return TTAdConstant.IMAGE_CODE;
            }
            if (TextUtils.isEmpty(jjt.EW())) {
                return TTAdConstant.IMAGE_URL_CODE;
            }
        }
        return 200;
    }

    private static void EW(final ArrayList<EW> arrayList) {
        com.bytedance.sdk.openadsdk.Wd.lc.EW("multiple_ads_parsing_error", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.core.NP.3
            @Override // com.bytedance.sdk.openadsdk.Wd.NP
            @Nullable
            public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("material_error", arrayList.size());
                JSONArray jSONArray = new JSONArray();
                Iterator it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    EW ew = (EW) it2.next();
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put(BidResponsedEx.KEY_CID, ew.EW);
                    jSONObject2.put("error_msg", ew.NP);
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("error_cid_list", jSONArray);
                return com.bytedance.sdk.openadsdk.Wd.EW.Zd.NP().EW("multiple_ads_parsing_error").NP(jSONObject.toString());
            }
        });
    }
}
