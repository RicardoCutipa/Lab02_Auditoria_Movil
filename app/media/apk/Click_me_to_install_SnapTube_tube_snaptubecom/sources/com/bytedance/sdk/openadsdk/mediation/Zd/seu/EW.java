package com.bytedance.sdk.openadsdk.mediation.Zd.seu;

import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import androidx.annotation.NonNull;
import com.bytedance.JProtect;
import com.bytedance.sdk.openadsdk.BuildConfig;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.EW.oA;
import com.bytedance.sdk.openadsdk.mediation.NP.lc;
import com.bytedance.sdk.openadsdk.mediation.YB.MsH;
import com.bytedance.sdk.openadsdk.mediation.YB.dms;
import com.bytedance.sdk.openadsdk.mediation.YB.rHn;
import com.bytedance.sdk.openadsdk.mediation.Zd.NP;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.YB;
import com.bytedance.sdk.openadsdk.mediation.Zd.bTk.ypP;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.AJB;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.Jjt;
import com.bytedance.sdk.openadsdk.mediation.Zd.oIF.seu;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMAdapter;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMConst;
import com.bytedance.sdk.openadsdk.mediation.adapter.PAGMErrorModel;
import com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback;
import com.bytedance.sdk.openadsdk.mediation.dZO.bTk;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import java.io.IOException;
import java.net.SocketTimeoutException;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
@JProtect
/* loaded from: classes.dex */
public class EW {
    private static volatile EW EW;

    /* renamed from: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public interface InterfaceC0184EW {
        void EW(com.bytedance.sdk.openadsdk.mediation.NP.EW ew);

        void EW(AJB ajb);
    }

    public static int EW(int i) {
        if (i != 1) {
            if (i != 2) {
                return (i == 3 || i == 4 || i == 7 || i == 8) ? 5 : 3;
            }
            return 4;
        }
        return 2;
    }

    private JSONObject NP() {
        if (TextUtils.isEmpty(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Mw())) {
            return null;
        }
        try {
            return new JSONObject(com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Mw());
        } catch (Exception unused) {
            return null;
        }
    }

    private JSONObject lc() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("appid", NP.oA().bTk());
            jSONObject.put("name", NP.oA().dZO());
            EW(jSONObject);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private JSONObject NP(lc lcVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            int MsH = lcVar.MsH();
            jSONObject.put("id", lcVar.Jjt());
            jSONObject.put("adtype", MsH);
            jSONObject.put(IntentUtil.POS, EW(MsH));
            EW(jSONObject, "accepted_size", lcVar.UtC(), lcVar.du());
            jSONObject.put("is_support_dpl", lcVar.fg());
            int phC = lcVar.phC();
            int i = 1;
            if (phC <= 0) {
                phC = 1;
            }
            if (phC > 3) {
                phC = 3;
            }
            if (MsH != 7 && MsH != 8) {
                i = phC;
            }
            jSONObject.put("ad_count", i);
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(Context context, lc lcVar, Jjt jjt, Map<String, Object> map, PAGMRtbCallback pAGMRtbCallback) {
        if (lcVar != null && jjt != null) {
            com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().EW(context, jjt, map, pAGMRtbCallback);
            return;
        }
        com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("serverBiddingRequest", "adSlot is null or waterFallConfig is null can not get server bidding token");
        pAGMRtbCallback.onFailure(new PAGMErrorModel(70004, "adSlot is null or waterFallConfig is null can not get server bidding token"));
    }

    public static EW EW() {
        if (EW == null) {
            synchronized (EW.class) {
                try {
                    if (EW == null) {
                        EW = new EW();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            PAGMAdapter EW2 = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().EW(str);
            if (EW2 == null) {
                return null;
            }
            return EW2.getSDKVersionInfo();
        } catch (Throwable th) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("PAGMediationSDK_SDK_Init", "GDT SDK initialization failed ... e =" + th.toString());
            return null;
        }
    }

    public void EW(Map<String, oA> map, Context context, final lc lcVar, List<Jjt> list, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar, int i, boolean z, final seu seuVar, final InterfaceC0184EW interfaceC0184EW) {
        if (list != null && list.size() != 0) {
            String EW2 = EW(map, context, lcVar, list, list2, oAVar, i, z);
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("serverBiddingRequest", "serverBiddingRequest-encryptBody=".concat(String.valueOf(EW2)));
            com.bytedance.sdk.openadsdk.mediation.oA.NP.oA NP = com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().Zd().NP();
            NP.EW(com.bytedance.sdk.openadsdk.mediation.Zd.lc.lc());
            String lc = NP.oA().lc();
            if (!TextUtils.isEmpty(lc)) {
                NP.EW("X-Tt-Env", lc);
                NP.EW("x-use-ppe", "1");
            }
            NP.EW("User-Agent", com.bytedance.sdk.openadsdk.mediation.lc.NP.EW);
            NP.NP(EW2);
            seuVar.EW();
            final AtomicInteger atomicInteger = new AtomicInteger(0);
            final long nY = oAVar != null ? oAVar.nY() : 10000L;
            final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.1
                @Override // java.lang.Runnable
                public void run() {
                    if (atomicInteger.compareAndSet(0, 1)) {
                        seuVar.NP();
                        EW.this.EW(interfaceC0184EW, new com.bytedance.sdk.openadsdk.mediation.NP.EW(44407, "server bidding business timeout"), seuVar);
                    }
                }
            };
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.Zd().postDelayed(runnable, nY);
            NP.EW(new com.bytedance.sdk.openadsdk.mediation.oA.NP.EW() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.2
                /* JADX WARN: Multi-variable type inference failed */
                /* JADX WARN: Removed duplicated region for block: B:103:0x0327  */
                /* JADX WARN: Removed duplicated region for block: B:104:0x032d  */
                /* JADX WARN: Removed duplicated region for block: B:64:0x01f3 A[Catch: all -> 0x01d4, TryCatch #6 {all -> 0x01d4, blocks: (B:55:0x01c8, B:54:0x01c5, B:60:0x01dd, B:62:0x01e9, B:64:0x01f3, B:66:0x020e, B:69:0x0215, B:75:0x0250, B:76:0x0253, B:77:0x0259, B:79:0x0266, B:82:0x026d, B:88:0x02c6, B:89:0x02c9, B:84:0x0273, B:71:0x021b), top: B:115:0x01c5 }] */
                /* JADX WARN: Removed duplicated region for block: B:84:0x0273 A[Catch: all -> 0x02b0, TRY_ENTER, TRY_LEAVE, TryCatch #6 {all -> 0x01d4, blocks: (B:55:0x01c8, B:54:0x01c5, B:60:0x01dd, B:62:0x01e9, B:64:0x01f3, B:66:0x020e, B:69:0x0215, B:75:0x0250, B:76:0x0253, B:77:0x0259, B:79:0x0266, B:82:0x026d, B:88:0x02c6, B:89:0x02c9, B:84:0x0273, B:71:0x021b), top: B:115:0x01c5 }] */
                /* JADX WARN: Type inference failed for: r2v10 */
                /* JADX WARN: Type inference failed for: r2v2 */
                /* JADX WARN: Type inference failed for: r2v4 */
                /* JADX WARN: Type inference failed for: r2v9 */
                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.EW
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public void EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.NP r20, com.bytedance.sdk.openadsdk.mediation.oA.NP.lc r21) {
                    /*
                        Method dump skipped, instructions count: 854
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.AnonymousClass2.EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.NP, com.bytedance.sdk.openadsdk.mediation.oA.NP.lc):void");
                }

                @Override // com.bytedance.sdk.openadsdk.mediation.oA.NP.EW
                public void EW(com.bytedance.sdk.openadsdk.mediation.oA.NP.NP np, IOException iOException) {
                    String str;
                    String str2;
                    int i2;
                    atomicInteger.compareAndSet(0, 2);
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.Zd().removeCallbacks(runnable);
                    seuVar.NP();
                    if (iOException instanceof SocketTimeoutException) {
                        str2 = iOException.toString();
                        i2 = 44405;
                    } else {
                        if (iOException != null) {
                            str = iOException.toString();
                        } else {
                            str = "No network";
                        }
                        str2 = str;
                        i2 = 44404;
                    }
                    long elapsedRealtime = SystemClock.elapsedRealtime() - seuVar.lc();
                    if (atomicInteger.get() == 1) {
                        bTk.EW(lcVar, elapsedRealtime, new com.bytedance.sdk.openadsdk.mediation.NP.EW(i2, str2), false, true, nY);
                        return;
                    }
                    bTk.EW(lcVar, elapsedRealtime, new com.bytedance.sdk.openadsdk.mediation.NP.EW(i2, str2), false, false, nY);
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("ServerBiddingHelper", "Server Bidding Request onError...errorCode=".concat(String.valueOf(i2)));
                    InterfaceC0184EW interfaceC0184EW2 = interfaceC0184EW;
                    if (interfaceC0184EW2 != null) {
                        EW.this.EW(interfaceC0184EW2, new com.bytedance.sdk.openadsdk.mediation.NP.EW(i2, str2), seuVar);
                    }
                }
            });
            return;
        }
        EW(interfaceC0184EW, new com.bytedance.sdk.openadsdk.mediation.NP.EW(-1, "list is zero"), seuVar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final InterfaceC0184EW interfaceC0184EW, final com.bytedance.sdk.openadsdk.mediation.NP.EW ew, seu seuVar) {
        seuVar.Zd();
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.3
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0184EW interfaceC0184EW2 = interfaceC0184EW;
                if (interfaceC0184EW2 != null) {
                    interfaceC0184EW2.EW(ew);
                }
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final InterfaceC0184EW interfaceC0184EW, seu seuVar, final AJB ajb) {
        seuVar.Zd();
        com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.4
            @Override // java.lang.Runnable
            public void run() {
                InterfaceC0184EW interfaceC0184EW2 = interfaceC0184EW;
                if (interfaceC0184EW2 != null) {
                    interfaceC0184EW2.EW(ajb);
                }
            }
        });
    }

    private JSONObject EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            return new JSONObject(str);
        } catch (Exception unused) {
            return null;
        }
    }

    private String EW(Map<String, oA> map, Context context, lc lcVar, List<Jjt> list, List<com.bytedance.sdk.openadsdk.mediation.lc.lc> list2, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.oA oAVar, int i, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW lc;
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.putOpt("msdk_session_id", com.bytedance.sdk.openadsdk.mediation.dZO.EW.lc);
            jSONObject.putOpt("request_id", lcVar.qcH());
            jSONObject.putOpt("sdk_version", com.bytedance.sdk.openadsdk.mediation.NP.Zd.oA.EW());
            jSONObject.putOpt("waterfall_id", Long.valueOf(oAVar.UtC()));
            jSONObject.putOpt("waterfall_version", oAVar.rHn());
            jSONObject.putOpt("req_bidding_type", 2);
            jSONObject.putOpt("segment_id", Integer.valueOf(oAVar.du()));
            jSONObject.putOpt("segment_version", oAVar.fg());
            jSONObject.putOpt("transparent_params", lcVar.jio());
            jSONObject.putOpt("muid", com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().fH());
            jSONObject.putOpt("union_uuid", com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().rkJ());
            jSONObject.putOpt("union_uuid_source", com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().XiW());
            if (lcVar.EW() != null) {
                jSONObject.putOpt("scenario_id", lcVar.EW());
            }
            Object NP = NP();
            if (NP != null) {
                jSONObject.putOpt("app_abtest", NP);
            }
            Object EW2 = EW(oAVar.jio());
            if (EW2 != null) {
                jSONObject.putOpt("waterfall_abtest", EW2);
            }
            jSONObject.putOpt("grouping_params", com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.lc());
            Object Zd = com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.Zd();
            if (Zd != null) {
                jSONObject.putOpt("user_defined_grouping_params", Zd);
            }
            JSONArray jSONArray = new JSONArray();
            Map<String, Object> hashMap = new HashMap<>();
            hashMap.put(com.bytedance.sdk.openadsdk.mediation.EW.EW.EW, lcVar);
            hashMap.put(com.bytedance.sdk.openadsdk.mediation.EW.EW.Zd, oAVar.jio());
            CountDownLatch countDownLatch = new CountDownLatch(list.size());
            EW(context, list, lcVar, hashMap, z, jSONArray, countDownLatch);
            try {
                countDownLatch.await();
            } catch (InterruptedException e) {
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd("ServerBiddingHelper", "Server Bidding, errorMessage: " + e.getMessage());
            }
            jSONObject.putOpt("bidders", jSONArray);
            jSONObject.putOpt("bid_request", EW(lcVar));
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("primerit_req_type", i);
            jSONObject2.put("req_type", lcVar.pi());
            jSONObject2.put("ad_type", lcVar.MsH());
            jSONObject2.putOpt("waterfall_extra", lcVar.WDI());
            if (lcVar.Uo() == 2 && list.size() > 0) {
                jSONObject2.put("if_test", lcVar.Uo());
                jSONObject2.put("expect_winner", list.get(0).Wd());
            }
            Map<String, Object> EW3 = lcVar.dms().EW();
            int[] iArr = null;
            if (EW3 != null) {
                try {
                    iArr = (int[]) EW3.get("pangle_vid");
                } catch (Throwable unused) {
                }
            }
            if (iArr != null && iArr.length > 0) {
                String EW4 = dms.EW(iArr);
                if (!TextUtils.isEmpty(EW4)) {
                    jSONObject2.put("external_vid", EW4);
                }
            }
            jSONObject.putOpt("bid_request_ext", jSONObject2);
            JSONArray jSONArray2 = new JSONArray();
            if (!rHn.EW(list2)) {
                for (com.bytedance.sdk.openadsdk.mediation.lc.lc lcVar2 : list2) {
                    if (lcVar2 != null) {
                        JSONObject jSONObject3 = new JSONObject();
                        String du = lcVar2.du();
                        jSONObject3.put("name", du);
                        if (lcVar2.XS()) {
                            lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Zd(du);
                        } else {
                            lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().lc(du);
                        }
                        if (lc != null) {
                            jSONObject3.putOpt("app_id", lc.EW());
                        }
                        jSONObject3.put("slot_id", lcVar2.rkJ());
                        jSONObject3.put("req_bidding_type", lcVar2.Yx());
                        jSONObject3.put("level_tag", lcVar2.Wd());
                        jSONObject3.put("load_sort", lcVar2.XDO());
                        jSONObject3.put("show_sort", lcVar2.oKp());
                        jSONObject3.put("exchange_rate", lcVar2.UtC());
                        if (!TextUtils.isEmpty(lcVar2.OfG())) {
                            jSONObject3.put("req_id", lcVar2.OfG());
                        }
                        jSONObject3.put("cpm", String.valueOf(lcVar2.MsH()));
                        jSONArray2.put(jSONObject3);
                    }
                }
                jSONObject.putOpt("non_server_bidding_results", jSONArray2);
            }
        } catch (Exception e2) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("tt_server_bidding", "ServerBiddingHelper#serverBiddingRequest getParam() error:" + e2.toString());
        }
        return EW(jSONObject, false);
    }

    private void EW(final Context context, final List<Jjt> list, final lc lcVar, final Map<String, Object> map, final boolean z, final JSONArray jSONArray, final CountDownLatch countDownLatch) {
        for (int i = 0; i < list.size(); i++) {
            final int i2 = i;
            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.oIF().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.5
                @Override // java.lang.Runnable
                public void run() {
                    int i3;
                    String str = null;
                    try {
                        final AtomicBoolean atomicBoolean = new AtomicBoolean(false);
                        final Jjt jjt = (Jjt) list.get(i2);
                        if (!jjt.MsH()) {
                            countDownLatch.countDown();
                            return;
                        }
                        final JSONObject jSONObject = new JSONObject();
                        final String Wd = jjt.Wd();
                        try {
                            if (lcVar.MsH() == 1) {
                                JSONArray EW2 = com.bytedance.sdk.openadsdk.mediation.EW.EW.EW().EW(lcVar, context, jjt);
                                if (EW2.getJSONObject(0).optInt("width", -1) != -1) {
                                    jSONObject.put("accepted_size", EW2);
                                }
                            }
                            map.put(com.bytedance.sdk.openadsdk.mediation.EW.EW.NP, Integer.valueOf(jjt.seu()));
                            map.put(com.bytedance.sdk.openadsdk.mediation.EW.EW.lc, Integer.valueOf(jjt.oA()));
                            map.put(com.bytedance.sdk.openadsdk.mediation.EW.EW.bTk, EW.this.EW(lcVar, jjt));
                            map.put("slot_id", jjt.Mw());
                            final com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW lc = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().lc(Wd);
                            if (lc != null) {
                                i3 = lc.bTk();
                            } else {
                                i3 = 2000;
                            }
                            final Runnable runnable = new Runnable() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.5.1
                                @Override // java.lang.Runnable
                                public void run() {
                                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                    EW.this.EW("", atomicBoolean, Wd, jSONArray, jSONObject, lcVar, jjt, lc, z, countDownLatch);
                                }
                            };
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.Zd().postDelayed(runnable, i3);
                            final long elapsedRealtime = SystemClock.elapsedRealtime();
                            EW.this.EW(context, lcVar, jjt, map, new PAGMRtbCallback() { // from class: com.bytedance.sdk.openadsdk.mediation.Zd.seu.EW.5.2
                                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback
                                public void onFailure(@NonNull PAGMErrorModel pAGMErrorModel) {
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.Zd().removeCallbacks(runnable);
                                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                    EW.this.EW("", atomicBoolean, Wd, jSONArray, jSONObject, lcVar, jjt, lc, z, countDownLatch);
                                    bTk.EW(lcVar, jjt, SystemClock.elapsedRealtime() - elapsedRealtime, 1, pAGMErrorModel.getErrorCode(), pAGMErrorModel.getErrorMessage(), EW.this.NP(Wd));
                                }

                                @Override // com.bytedance.sdk.openadsdk.mediation.adapter.rtb.PAGMRtbCallback
                                public void onSuccess(String str2) {
                                    com.bytedance.sdk.openadsdk.mediation.EW.lc.lc.Zd().removeCallbacks(runnable);
                                    AnonymousClass5 anonymousClass5 = AnonymousClass5.this;
                                    EW.this.EW(str2, atomicBoolean, Wd, jSONArray, jSONObject, lcVar, jjt, lc, z, countDownLatch);
                                    bTk.EW(lcVar, jjt, SystemClock.elapsedRealtime() - elapsedRealtime, 0, 0, "", EW.this.NP(Wd));
                                }
                            });
                        } catch (Throwable th) {
                            th = th;
                            str = Wd;
                            countDownLatch.countDown();
                            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(PAGUserInfoForSegment.TAG, "serverBiddingRequest-buildBiddingRequestBody:[adnName=" + str + "]-error:" + th.toString());
                        }
                    } catch (Throwable th2) {
                        th = th2;
                    }
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(String str, AtomicBoolean atomicBoolean, String str2, JSONArray jSONArray, JSONObject jSONObject, lc lcVar, Jjt jjt, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW ew, boolean z, CountDownLatch countDownLatch) {
        if (atomicBoolean.compareAndSet(false, true)) {
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.NP("tt_server_bidding", "adnName:" + str2 + "token=" + str);
            EW(str, jSONArray, jSONObject, lcVar, str2, jjt, ew, z);
            countDownLatch.countDown();
        }
    }

    private void EW(String str, JSONArray jSONArray, JSONObject jSONObject, lc lcVar, String str2, Jjt jjt, com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW ew, boolean z) {
        com.bytedance.sdk.openadsdk.mediation.Zd.bTk.seu oA;
        Object NP = NP(str2);
        try {
            jSONObject.putOpt(BidResponsed.KEY_TOKEN, str);
            jSONObject.putOpt("name", str2);
            jSONObject.putOpt("show_sort", Integer.valueOf(jjt.rHn()));
            jSONObject.putOpt("load_sort", Integer.valueOf(jjt.Ps()));
            jSONObject.putOpt("exchange_rate", jjt.dms());
            jSONObject.putOpt("slot_id", jjt.Mw());
            jSONObject.putOpt("sub_adType", Integer.valueOf(jjt.oA()));
            jSONObject.putOpt("sdk_version", NP);
            if (jjt.MP()) {
                com.bytedance.sdk.openadsdk.mediation.Zd.oIF.EW Zd = com.bytedance.sdk.openadsdk.mediation.Zd.EW.lc().Zd(str2);
                if (Zd != null) {
                    jSONObject.putOpt("app_id", Zd.EW());
                }
            } else if (ew != null) {
                jSONObject.putOpt("app_id", ew.EW());
            }
            jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(!z ? 1 : 0));
            if (!YB.EW().lc(lcVar.Jjt(), jjt.Mw())) {
                Pair<String, String> EW2 = YB.EW().EW(lcVar.Jjt(), jjt.Mw());
                if (EW2 != null) {
                    jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(z ? 2 : 3));
                    jSONObject.putOpt("media_req_type", 2);
                    com.bytedance.sdk.openadsdk.mediation.NP.NP.NP np = new com.bytedance.sdk.openadsdk.mediation.NP.NP.NP(41041, com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41041), (String) EW2.second, (String) EW2.first);
                    jSONObject.putOpt("error_code", Integer.valueOf(np.EW));
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("error_code", Integer.valueOf(np.EW));
                    jSONObject2.putOpt("error_msg", np.NP);
                    jSONObject2.putOpt("block_show_count", np.EW());
                    jSONObject2.putOpt("adn_rit_show_rule_id", np.NP());
                    jSONObject.putOpt("log_extra", jSONObject2);
                }
            } else if (!ypP.EW().lc(lcVar.Jjt(), jjt.Mw()) && (oA = ypP.EW().oA(lcVar.Jjt(), jjt.Mw())) != null) {
                jSONObject.putOpt(PAGMConst.KEY_MEDIATION_REQ_TYPE, Integer.valueOf(z ? 2 : 3));
                jSONObject.putOpt("media_req_type", 2);
                String EW3 = com.bytedance.sdk.openadsdk.mediation.NP.EW.EW(41042);
                StringBuilder sb = new StringBuilder();
                sb.append(ypP.EW().EW(lcVar.Jjt(), jjt.Mw()));
                com.bytedance.sdk.openadsdk.mediation.NP.NP.lc lcVar2 = new com.bytedance.sdk.openadsdk.mediation.NP.NP.lc(41042, EW3, sb.toString(), oA.ypP());
                jSONObject.putOpt("error_code", Integer.valueOf(lcVar2.EW));
                JSONObject jSONObject3 = new JSONObject();
                jSONObject3.putOpt("error_code", Integer.valueOf(lcVar2.EW));
                jSONObject3.putOpt("error_msg", lcVar2.NP);
                jSONObject3.putOpt("block_pacing", lcVar2.EW());
                jSONObject3.putOpt("adn_rit_show_rule_id", lcVar2.NP());
                jSONObject.putOpt("log_extra", jSONObject3);
            }
            jSONArray.put(jSONObject);
        } catch (JSONException unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String EW(lc lcVar, Jjt jjt) {
        String qcH = lcVar != null ? lcVar.qcH() : null;
        if (jjt != null) {
            return (qcH + "_") + jjt.Mw();
        }
        return qcH;
    }

    private String EW(JSONObject jSONObject, boolean z) {
        JSONObject EW2 = com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(jSONObject);
        if (EW2 != null) {
            try {
                EW2.putOpt("token_type", Integer.valueOf(z ? 1 : 0));
            } catch (Exception unused) {
            }
            return EW2.toString();
        }
        return null;
    }

    private JSONObject EW(lc lcVar) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("request_id", lcVar.qcH());
            jSONObject.put("ad_sdk_version", BuildConfig.VERSION_NAME);
            jSONObject.put("source_type", MBridgeConstans.DYNAMIC_VIEW_WX_APP);
            jSONObject.put(MBridgeConstans.DYNAMIC_VIEW_WX_APP, lc());
            JSONObject Zd = com.bytedance.sdk.openadsdk.mediation.YB.seu.Zd(com.bytedance.sdk.openadsdk.mediation.Zd.EW.EW());
            if (Zd != null && lcVar.PVN() > 0) {
                Zd.put("orientation", lcVar.PVN());
            }
            jSONObject.put("device", Zd);
            jSONObject.put("ua", com.bytedance.sdk.openadsdk.mediation.lc.NP.EW);
            jSONObject.put("ip", com.bytedance.sdk.openadsdk.mediation.YB.seu.EW());
            JSONArray jSONArray = new JSONArray();
            jSONArray.put(NP(lcVar));
            jSONObject.put("adslots", jSONArray);
            long currentTimeMillis = System.currentTimeMillis() / 1000;
            jSONObject.put(CampaignEx.JSON_KEY_ST_TS, currentTimeMillis);
            String str = "";
            if (lcVar.Jjt() != null && lcVar.qcH() != null) {
                str = String.valueOf(currentTimeMillis).concat(lcVar.Jjt()).concat(lcVar.qcH());
            }
            jSONObject.put("req_sign", com.bytedance.sdk.openadsdk.mediation.YB.AJB.EW(str));
            jSONObject.put("user", com.bytedance.sdk.openadsdk.mediation.Zd.AJB.lc.NP());
        } catch (Exception unused) {
        }
        return jSONObject;
    }

    private void EW(JSONObject jSONObject, String str, int i, int i2) {
        if (i > 0 || i2 > 0) {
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
    }

    private void EW(JSONObject jSONObject) {
        try {
            jSONObject.put(CampaignEx.JSON_KEY_PACKAGE_NAME, MsH.EW());
            jSONObject.put("version_code", MsH.NP());
            jSONObject.put("version", MsH.lc());
        } catch (Exception unused) {
        }
    }
}
