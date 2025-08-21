package com.bytedance.sdk.openadsdk.mediation.dZO.lc;

import android.content.Context;
import androidx.fragment.app.FragmentTransaction;
import com.bytedance.sdk.component.embedapplog.PangleEncryptManager;
import com.bytedance.sdk.openadsdk.api.PAGUserInfoForSegment;
import com.bytedance.sdk.openadsdk.mediation.YB.fg;
import com.bytedance.sdk.openadsdk.mediation.YB.seu;
import com.bytedance.sdk.openadsdk.mediation.Zd.lc;
import com.bytedance.sdk.openadsdk.mediation.dZO.oA;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes.dex */
public class NP implements EW<com.bytedance.sdk.openadsdk.mediation.dZO.EW> {
    private Context EW;
    private int NP = 0;
    private int lc = 0;

    public NP(Context context) {
        this.EW = context;
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x009f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.sdk.openadsdk.mediation.dZO.oA EW(java.lang.String r3, byte[] r4, java.util.Map<java.lang.String, java.lang.String> r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            r2 = this;
            com.bytedance.sdk.openadsdk.mediation.bTk.EW r5 = com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW()
            com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd r5 = r5.lc()
            com.bytedance.sdk.openadsdk.mediation.oA.NP.oA r5 = r5.NP()
            r5.EW(r3)
            com.bytedance.sdk.openadsdk.mediation.Zd.NP r3 = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA()
            java.lang.String r3 = r3.lc()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L29
            java.lang.String r0 = "X-Tt-Env"
            r5.EW(r0, r3)
            java.lang.String r3 = "x-use-ppe"
            java.lang.String r0 = "1"
            r5.EW(r3, r0)
        L29:
            java.lang.String r3 = "User-Agent"
            java.lang.String r0 = com.bytedance.sdk.openadsdk.mediation.lc.NP.EW
            r5.EW(r3, r0)
            r5.EW(r6, r4)
            com.bytedance.sdk.openadsdk.mediation.oA.NP.lc r3 = r5.EW()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L85
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L4c
            java.lang.String r0 = r3.EW()     // Catch: org.json.JSONException -> L4c
            r6.<init>(r0)     // Catch: org.json.JSONException -> L4c
            boolean r6 = r2.EW(r6)     // Catch: org.json.JSONException -> L4c
            if (r6 == 0) goto L85
            r6 = 1
            goto L86
        L4c:
            r6 = move-exception
            int r0 = r2.lc
            int r1 = r0 + 1
            r2.lc = r1
            r1 = 20
            if (r0 >= r1) goto L6e
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "exception: "
            r0.<init>(r1)
            java.lang.String r1 = r6.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "doUploadAdEvent"
            EW(r1, r0)
        L6e:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ignore:"
            r0.<init>(r1)
            java.lang.String r6 = r6.toString()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "uploadEvent"
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(r0, r6)
        L85:
            r6 = 0
        L86:
            if (r3 == 0) goto L8d
            int r0 = r3.NP()
            goto L8e
        L8d:
            r0 = 0
        L8e:
            if (r6 != 0) goto L97
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L97
            java.lang.String r3 = "server say not success"
            goto La2
        L97:
            if (r3 == 0) goto L9f
            java.lang.String r3 = r3.lc()
        L9d:
            r4 = 0
            goto La2
        L9f:
            java.lang.String r3 = "error unknown"
            goto L9d
        La2:
            com.bytedance.sdk.openadsdk.mediation.dZO.oA r5 = new com.bytedance.sdk.openadsdk.mediation.dZO.oA
            r5.<init>(r6, r0, r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.dZO.lc.NP.EW(java.lang.String, byte[], java.util.Map, java.lang.String):com.bytedance.sdk.openadsdk.mediation.dZO.oA");
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x0094  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x00a6  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.sdk.openadsdk.mediation.dZO.oA NP(java.lang.String r3, byte[] r4, java.util.Map<java.lang.String, java.lang.String> r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            r2 = this;
            com.bytedance.sdk.openadsdk.mediation.bTk.EW r5 = com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW()
            com.bytedance.sdk.openadsdk.mediation.oA.NP.Zd r5 = r5.lc()
            com.bytedance.sdk.openadsdk.mediation.oA.NP.oA r5 = r5.NP()
            r5.EW(r3)
            com.bytedance.sdk.openadsdk.mediation.Zd.NP r3 = com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA()
            java.lang.String r3 = r3.lc()
            boolean r0 = android.text.TextUtils.isEmpty(r3)
            if (r0 != 0) goto L29
            java.lang.String r0 = "X-Tt-Env"
            r5.EW(r0, r3)
            java.lang.String r3 = "x-use-ppe"
            java.lang.String r0 = "1"
            r5.EW(r3, r0)
        L29:
            java.lang.String r3 = "User-Agent"
            java.lang.String r0 = com.bytedance.sdk.openadsdk.mediation.lc.NP.EW
            r5.EW(r3, r0)
            java.lang.String r3 = "Content-Encoding"
            java.lang.String r0 = "union_sdk_encode"
            r5.EW(r3, r0)
            r5.EW(r6, r4)
            com.bytedance.sdk.openadsdk.mediation.oA.NP.lc r3 = r5.EW()
            r4 = 1
            r5 = 0
            if (r3 == 0) goto L8c
            org.json.JSONObject r6 = new org.json.JSONObject     // Catch: org.json.JSONException -> L53
            java.lang.String r0 = r3.EW()     // Catch: org.json.JSONException -> L53
            r6.<init>(r0)     // Catch: org.json.JSONException -> L53
            boolean r6 = r2.EW(r6)     // Catch: org.json.JSONException -> L53
            if (r6 == 0) goto L8c
            r6 = 1
            goto L8d
        L53:
            r6 = move-exception
            int r0 = r2.lc
            int r1 = r0 + 1
            r2.lc = r1
            r1 = 20
            if (r0 >= r1) goto L75
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "exception: "
            r0.<init>(r1)
            java.lang.String r1 = r6.toString()
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "doUploadAdEvent"
            EW(r1, r0)
        L75:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ignore:"
            r0.<init>(r1)
            java.lang.String r6 = r6.toString()
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "uploadEvent"
            com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.Zd(r0, r6)
        L8c:
            r6 = 0
        L8d:
            if (r3 == 0) goto L94
            int r0 = r3.NP()
            goto L95
        L94:
            r0 = 0
        L95:
            if (r6 != 0) goto L9e
            r1 = 200(0xc8, float:2.8E-43)
            if (r0 != r1) goto L9e
            java.lang.String r3 = "server say not success"
            goto La9
        L9e:
            if (r3 == 0) goto La6
            java.lang.String r3 = r3.lc()
        La4:
            r4 = 0
            goto La9
        La6:
            java.lang.String r3 = "error unknown"
            goto La4
        La9:
            com.bytedance.sdk.openadsdk.mediation.dZO.oA r5 = new com.bytedance.sdk.openadsdk.mediation.dZO.oA
            r5.<init>(r6, r0, r3, r4)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.openadsdk.mediation.dZO.lc.NP.NP(java.lang.String, byte[], java.util.Map, java.lang.String):com.bytedance.sdk.openadsdk.mediation.dZO.oA");
    }

    private byte[] Zd(List<com.bytedance.sdk.openadsdk.mediation.dZO.EW> list) {
        byte[] NP = NP(list);
        if (NP == null) {
            EW("buildAdEventV3Body", "zipData is null");
        } else if (NP.length <= 0) {
            EW("buildAdEventV3Body", "zipData len 0");
        }
        byte[] EW = EW(NP, NP.length);
        if (EW == null) {
            EW("buildAdEventV3Body", "data is null");
        } else if (EW.length <= 0) {
            EW("buildAdEventV3Body", "data len 0");
        }
        return EW;
    }

    private JSONObject lc(List<com.bytedance.sdk.openadsdk.mediation.dZO.EW> list) {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("http_user_agent", seu.NP());
            jSONObject.put("client_ip", seu.EW());
            jSONObject.put("header", seu.bTk());
            JSONArray jSONArray = new JSONArray();
            for (com.bytedance.sdk.openadsdk.mediation.dZO.EW ew : list) {
                jSONArray.put(ew.NP);
            }
            jSONObject.put("event_v3", jSONArray);
            jSONObject.put("magic_tag", "ss_app_log");
            jSONObject.put("_gen_time", System.currentTimeMillis());
        } catch (JSONException e) {
            EW("getAdEventV3Json", "exception: " + e.toString());
        }
        return jSONObject;
    }

    private byte[] oA(List<com.bytedance.sdk.openadsdk.mediation.dZO.EW> list) {
        try {
            return EW(com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(lc(list)).toString());
        } catch (Throwable th) {
            EW("buildAdEventV3Body2", "exception: " + th.toString());
            return null;
        }
    }

    @Override // com.bytedance.sdk.openadsdk.mediation.dZO.lc.EW
    public oA EW(List<com.bytedance.sdk.openadsdk.mediation.dZO.EW> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    ArrayList<com.bytedance.sdk.openadsdk.mediation.dZO.EW> arrayList = new ArrayList<>();
                    for (com.bytedance.sdk.openadsdk.mediation.dZO.EW ew : list) {
                        arrayList.add(ew);
                    }
                    if (arrayList.isEmpty()) {
                        return null;
                    }
                    com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.EW(PAGUserInfoForSegment.TAG, "--==-- v3: " + arrayList.size());
                    EW(arrayList);
                    byte[] Zd = Zd(arrayList);
                    if (Zd != null && Zd.length > 0) {
                        return EW(lc.NP(), Zd, EW(), "application/octet-stream;tt-data=a");
                    }
                    return NP(lc.NP(), oA(arrayList), EW(), "application/json; charset=utf-8");
                }
            } catch (Throwable th) {
                int i = this.NP;
                this.NP = i + 1;
                if (i < 20) {
                    EW("uploadEvent", "exception: " + th.toString());
                }
                com.bytedance.sdk.openadsdk.mediation.EW.lc.EW.oA("ReportNetApiImpl", "uploadEvent error", th);
                return new oA(false, 509, "service_busy", false);
            }
        }
        return null;
    }

    private byte[] NP(List<com.bytedance.sdk.openadsdk.mediation.dZO.EW> list) {
        GZIPOutputStream gZIPOutputStream;
        GZIPOutputStream gZIPOutputStream2 = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        JSONObject lc = lc(list);
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(FragmentTransaction.TRANSIT_EXIT_MASK);
        try {
            try {
                try {
                    gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
                } catch (IOException unused) {
                }
            } catch (Exception e) {
                e = e;
            }
        } catch (Throwable th) {
            th = th;
        }
        try {
            gZIPOutputStream.write(lc.toString().getBytes());
            gZIPOutputStream.close();
        } catch (Exception e2) {
            e = e2;
            gZIPOutputStream2 = gZIPOutputStream;
            EW("buildAdEventV3BodyRaw", "exception: " + e.toString());
            if (gZIPOutputStream2 != null) {
                gZIPOutputStream2.close();
            }
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th2) {
            th = th2;
            gZIPOutputStream2 = gZIPOutputStream;
            if (gZIPOutputStream2 != null) {
                try {
                    gZIPOutputStream2.close();
                } catch (IOException unused2) {
                }
            }
            throw th;
        }
        return byteArrayOutputStream.toByteArray();
    }

    private void EW(ArrayList<com.bytedance.sdk.openadsdk.mediation.dZO.EW> arrayList) {
        if (com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().AJB() || com.bytedance.sdk.openadsdk.mediation.Zd.NP.oA().YB()) {
            JSONObject lc = lc(arrayList);
            try {
                lc.getJSONObject("header").put("aid", "428708");
            } catch (Exception unused) {
            }
            JSONObject EW = com.bytedance.sdk.openadsdk.mediation.YB.NP.EW(lc);
            com.bytedance.sdk.openadsdk.mediation.oA.NP.oA NP = com.bytedance.sdk.openadsdk.mediation.bTk.EW.EW().lc().NP();
            NP.EW("https://log.byteoversea.com/service/2/app_log_test/");
            NP.EW("Content-Type", "application/json; charset=utf-8");
            NP.EW(HttpConnection.CONTENT_ENCODING, "union_sdk_encode");
            NP.NP(EW.toString());
            NP.EW();
        }
    }

    private Map<String, String> EW() {
        HashMap hashMap = new HashMap();
        hashMap.put("Content-Type", "application/octet-stream;tt-data=a");
        return hashMap;
    }

    public byte[] EW(String str) {
        try {
            return str == null ? new byte[0] : str.getBytes("utf-8");
        } catch (UnsupportedEncodingException unused) {
            return new byte[0];
        }
    }

    public static byte[] EW(byte[] bArr, int i) {
        if (bArr != null && i > 0) {
            try {
                if (bArr.length == i) {
                    return PangleEncryptManager.encryptV3(bArr);
                }
            } catch (Throwable th) {
                EW("encrypt", "exception: " + th.toString());
                return null;
            }
        }
        StringBuilder sb = new StringBuilder("inputData is ");
        sb.append(bArr == null ? "null" : MBridgeConstans.ENDCARD_URL_TYPE_PL);
        EW("encrypt", sb.toString());
        return null;
    }

    public static void EW(String str, String str2) {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt(CampaignEx.JSON_KEY_ST_TS, Long.valueOf(System.currentTimeMillis()));
            jSONObject.putOpt("v3_Id", str);
            jSONObject.putOpt("v3_err_msg", str2);
            fg.EW(jSONObject);
        } catch (Throwable unused) {
        }
    }

    private boolean EW(JSONObject jSONObject) {
        if (jSONObject != null) {
            try {
                if (jSONObject.optInt("code") != 20000) {
                    return "success".equals(jSONObject.optString("message"));
                }
                return true;
            } catch (Throwable unused) {
            }
        }
        return false;
    }
}
