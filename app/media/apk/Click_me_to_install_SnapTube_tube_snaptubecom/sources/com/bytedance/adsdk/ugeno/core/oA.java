package com.bytedance.adsdk.ugeno.core;

import android.text.TextUtils;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA {
    private JSONObject EW;
    private JSONObject NP;
    private JSONObject Zd;
    private JSONObject bTk;
    private String lc;
    private String oA;
    private boolean oIF;

    /* loaded from: classes.dex */
    public static class EW {
        private String EW;
        private String NP;
        private JSONObject Zd;
        private EW bTk;
        private String dZO;
        private JSONObject lc;
        private List<EW> oA;
        private String oIF;

        public JSONObject bTk() {
            return this.Zd;
        }

        public List<EW> oA() {
            return this.oA;
        }

        public String toString() {
            return "UGNode{id='" + this.EW + "', name='" + this.NP + "'}";
        }

        public JSONObject Zd() {
            return this.lc;
        }

        public String lc() {
            return this.NP;
        }

        public String EW() {
            return this.EW;
        }

        public String NP() {
            return this.oIF;
        }

        public void EW(EW ew) {
            if (this.oA == null) {
                this.oA = new ArrayList();
            }
            this.oA.add(ew);
        }
    }

    public oA(JSONObject jSONObject, JSONObject jSONObject2) {
        this(jSONObject, jSONObject2, null);
    }

    public EW EW() {
        return EW(this.EW, (EW) null);
    }

    public String NP() {
        return this.lc;
    }

    public boolean Zd() {
        return this.oIF;
    }

    public List<EW> lc() {
        if (this.NP == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> keys = this.NP.keys();
        while (keys.hasNext()) {
            EW EW2 = EW(this.NP.optJSONObject(keys.next()), (EW) null);
            if (EW2 != null) {
                arrayList.add(EW2);
            }
        }
        return arrayList;
    }

    public oA(JSONObject jSONObject, JSONObject jSONObject2, JSONObject jSONObject3) {
        JSONObject optJSONObject;
        if (jSONObject != null) {
            if (jSONObject.has("body")) {
                this.EW = jSONObject.optJSONObject("body");
            } else {
                this.EW = jSONObject.optJSONObject("main_template");
            }
            this.NP = jSONObject.optJSONObject("sub_templates");
            if (jSONObject.has("meta")) {
                optJSONObject = jSONObject.optJSONObject("meta");
            } else {
                optJSONObject = jSONObject.optJSONObject("template_info");
            }
            if (optJSONObject != null) {
                if (jSONObject.has("body")) {
                    this.oIF = true;
                    String optString = optJSONObject.optString("version");
                    this.lc = optString;
                    if (TextUtils.isEmpty(optString)) {
                        this.lc = "3.0";
                    }
                } else {
                    this.lc = optJSONObject.optString("sdk_version");
                }
                if (optJSONObject.has("adType")) {
                    this.oA = optJSONObject.optString("adType");
                }
            } else if (jSONObject.has("body")) {
                this.lc = "3.0";
                this.oIF = true;
            }
            this.Zd = jSONObject2;
            this.bTk = jSONObject3;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x00e8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00eb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.bytedance.adsdk.ugeno.core.oA.EW EW(org.json.JSONObject r11, com.bytedance.adsdk.ugeno.core.oA.EW r12) {
        /*
            r10 = this;
            r0 = 0
            if (r11 != 0) goto L4
            return r0
        L4:
            java.lang.String r1 = "type"
            boolean r2 = r11.has(r1)
            java.lang.String r3 = "name"
            if (r2 == 0) goto L13
            java.lang.String r2 = r11.optString(r1)
            goto L17
        L13:
            java.lang.String r2 = r11.optString(r3)
        L17:
            java.lang.String r4 = "id"
            java.lang.String r5 = r11.optString(r4)
            org.json.JSONObject r6 = new org.json.JSONObject
            r6.<init>()
            java.util.Iterator r7 = r11.keys()
        L26:
            boolean r8 = r7.hasNext()
            java.lang.String r9 = "children"
            if (r8 == 0) goto L44
            java.lang.Object r8 = r7.next()
            java.lang.String r8 = (java.lang.String) r8
            boolean r9 = android.text.TextUtils.equals(r8, r9)
            if (r9 != 0) goto L26
            java.lang.Object r9 = r11.opt(r8)     // Catch: org.json.JSONException -> L42
            r6.put(r8, r9)     // Catch: org.json.JSONException -> L42
            goto L26
        L42:
            goto L26
        L44:
            com.bytedance.adsdk.ugeno.core.oA$EW r7 = new com.bytedance.adsdk.ugeno.core.oA$EW
            r7.<init>()
            com.bytedance.adsdk.ugeno.core.oA.EW.EW(r7, r5)
            boolean r5 = r10.oIF
            if (r5 == 0) goto L6d
            java.lang.String r5 = "Video"
            boolean r5 = android.text.TextUtils.equals(r5, r2)
            if (r5 == 0) goto L6d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            r5.append(r2)
            java.lang.String r8 = "V3"
            r5.append(r8)
            java.lang.String r5 = r5.toString()
            com.bytedance.adsdk.ugeno.core.oA.EW.NP(r7, r5)
            goto L70
        L6d:
            com.bytedance.adsdk.ugeno.core.oA.EW.NP(r7, r2)
        L70:
            com.bytedance.adsdk.ugeno.core.oA.EW.EW(r7, r6)
            com.bytedance.adsdk.ugeno.core.oA.EW.EW(r7, r12)
            java.lang.String r12 = r10.lc
            com.bytedance.adsdk.ugeno.core.oA.EW.lc(r7, r12)
            java.lang.String r12 = r10.oA
            com.bytedance.adsdk.ugeno.core.oA.EW.Zd(r7, r12)
            java.lang.String r12 = "i18n"
            boolean r5 = r6.has(r12)
            if (r5 == 0) goto L8f
            org.json.JSONObject r12 = r6.optJSONObject(r12)
            com.bytedance.adsdk.ugeno.core.oA.EW.NP(r7, r12)
        L8f:
            java.lang.String r12 = "CustomComponent"
            boolean r12 = android.text.TextUtils.equals(r2, r12)
            if (r12 == 0) goto L9e
            org.json.JSONObject r12 = com.bytedance.adsdk.ugeno.core.oA.EW.NP(r7)
            r10.EW(r11, r12)
        L9e:
            org.json.JSONArray r12 = r11.optJSONArray(r9)
            if (r12 == 0) goto Lee
            int r2 = r12.length()
            if (r2 > 0) goto Lab
            goto Lee
        Lab:
            r2 = 0
        Lac:
            int r5 = r12.length()
            if (r2 >= r5) goto Lee
            org.json.JSONObject r5 = r12.optJSONObject(r2)
            boolean r6 = r11.has(r1)
            if (r6 == 0) goto Lc1
            java.lang.String r6 = r11.optString(r1)
            goto Lc5
        Lc1:
            java.lang.String r6 = r11.optString(r3)
        Lc5:
            java.lang.String r8 = r5.optString(r4)
            org.json.JSONObject r9 = r10.Zd
            java.lang.String r8 = com.bytedance.adsdk.ugeno.lc.NP.EW(r8, r9)
            java.lang.String r9 = "Template"
            boolean r6 = android.text.TextUtils.equals(r6, r9)
            if (r6 == 0) goto Le2
            org.json.JSONObject r5 = r10.NP
            if (r5 == 0) goto Le0
            org.json.JSONObject r5 = r5.optJSONObject(r8)
            goto Le2
        Le0:
            r5 = r0
            goto Le6
        Le2:
            com.bytedance.adsdk.ugeno.core.oA$EW r5 = r10.EW(r5, r7)
        Le6:
            if (r5 == 0) goto Leb
            r7.EW(r5)
        Leb:
            int r2 = r2 + 1
            goto Lac
        Lee:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.adsdk.ugeno.core.oA.EW(org.json.JSONObject, com.bytedance.adsdk.ugeno.core.oA$EW):com.bytedance.adsdk.ugeno.core.oA$EW");
    }

    private void EW(JSONObject jSONObject, JSONObject jSONObject2) {
        if (this.bTk == null || jSONObject2 == null) {
            return;
        }
        try {
            String optString = this.bTk.optString(jSONObject2.optString("targetId"));
            if (TextUtils.isEmpty(optString)) {
                return;
            }
            JSONObject jSONObject3 = new JSONObject(optString);
            JSONObject optJSONObject = jSONObject2.optJSONObject("targetProps");
            if (optJSONObject != null) {
                Iterator<String> keys = optJSONObject.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    Object opt = optJSONObject.opt(next);
                    if (TextUtils.equals(next, DbParams.TABLE_EVENTS) && jSONObject3.has(DbParams.TABLE_EVENTS)) {
                        if (opt instanceof JSONArray) {
                            com.bytedance.adsdk.ugeno.oIF.NP.EW(jSONObject3.optJSONArray(DbParams.TABLE_EVENTS), (JSONArray) opt);
                        }
                    } else {
                        jSONObject3.put(next, opt);
                    }
                }
                JSONArray optJSONArray = jSONObject.optJSONArray("children");
                if (optJSONArray == null) {
                    optJSONArray = new JSONArray();
                }
                optJSONArray.put(jSONObject3);
                if (jSONObject.has("children")) {
                    return;
                }
                jSONObject.put("children", optJSONArray);
            }
        } catch (JSONException unused) {
        }
    }

    public static boolean EW(EW ew) {
        return (ew == null || ew.lc == null) ? false : true;
    }
}
