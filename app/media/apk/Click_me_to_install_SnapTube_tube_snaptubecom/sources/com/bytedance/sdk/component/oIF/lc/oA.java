package com.bytedance.sdk.component.oIF.lc;

import android.content.Context;
import android.text.TextUtils;
import java.util.HashMap;
import java.util.Iterator;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class oA {
    private static final Object Zd = new Object();
    private Context EW;
    private Zd NP = new Zd();
    private boolean lc;
    private int oA;

    public oA(Context context, boolean z, int i) {
        this.EW = context;
        this.lc = z;
        this.oA = i;
    }

    /* JADX WARN: Removed duplicated region for block: B:35:0x00af A[Catch: all -> 0x0133, TryCatch #1 {all -> 0x0133, blocks: (B:6:0x0016, B:10:0x0021, B:14:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0063, B:20:0x006c, B:21:0x006f, B:23:0x0075, B:24:0x007e, B:26:0x0084, B:27:0x008e, B:29:0x0094, B:31:0x00a3, B:38:0x00c1, B:51:0x00fd, B:41:0x00c8, B:35:0x00af, B:37:0x00bc), top: B:80:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00c7  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c8 A[Catch: all -> 0x0133, TRY_LEAVE, TryCatch #1 {all -> 0x0133, blocks: (B:6:0x0016, B:10:0x0021, B:14:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0063, B:20:0x006c, B:21:0x006f, B:23:0x0075, B:24:0x007e, B:26:0x0084, B:27:0x008e, B:29:0x0094, B:31:0x00a3, B:38:0x00c1, B:51:0x00fd, B:41:0x00c8, B:35:0x00af, B:37:0x00bc), top: B:80:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00fd A[Catch: all -> 0x0133, TRY_ENTER, TRY_LEAVE, TryCatch #1 {all -> 0x0133, blocks: (B:6:0x0016, B:10:0x0021, B:14:0x003b, B:15:0x0041, B:17:0x0047, B:19:0x0063, B:20:0x006c, B:21:0x006f, B:23:0x0075, B:24:0x007e, B:26:0x0084, B:27:0x008e, B:29:0x0094, B:31:0x00a3, B:38:0x00c1, B:51:0x00fd, B:41:0x00c8, B:35:0x00af, B:37:0x00bc), top: B:80:0x0016 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void EW(org.json.JSONObject r10) {
        /*
            Method dump skipped, instructions count: 411
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oIF.lc.oA.EW(org.json.JSONObject):void");
    }

    public void NP() {
        try {
            String EW = com.bytedance.sdk.component.oIF.Zd.Zd.EW(this.EW, 1, this.oA);
            if (TextUtils.isEmpty(EW)) {
                return;
            }
            Zd NP = NP(new JSONObject(EW));
            if (NP != null) {
                NP.toString();
            }
            if (NP != null) {
                this.NP = NP;
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public Zd lc() {
        return this.NP;
    }

    private Zd NP(JSONObject jSONObject) {
        try {
            Zd zd = new Zd();
            if (jSONObject.has("local_enable")) {
                zd.EW = jSONObject.getInt("local_enable") != 0;
            }
            if (jSONObject.has("probe_enable")) {
                zd.NP = jSONObject.getInt("probe_enable") != 0;
            }
            if (jSONObject.has("local_host_filter")) {
                JSONArray jSONArray = jSONObject.getJSONArray("local_host_filter");
                HashMap hashMap = new HashMap();
                if (jSONArray.length() > 0) {
                    for (int i = 0; i < jSONArray.length(); i++) {
                        String string = jSONArray.getString(i);
                        if (!TextUtils.isEmpty(string)) {
                            hashMap.put(string, 0);
                        }
                    }
                }
                zd.lc = hashMap;
            } else {
                zd.lc = null;
            }
            if (jSONObject.has("host_replace_map")) {
                JSONObject jSONObject2 = jSONObject.getJSONObject("host_replace_map");
                HashMap hashMap2 = new HashMap();
                if (jSONObject2.length() > 0) {
                    Iterator<String> keys = jSONObject2.keys();
                    while (keys.hasNext()) {
                        String next = keys.next();
                        String string2 = jSONObject2.getString(next);
                        if (!TextUtils.isEmpty(next) && !TextUtils.isEmpty(string2)) {
                            hashMap2.put(next, string2);
                        }
                    }
                }
                zd.Zd = hashMap2;
            } else {
                zd.Zd = null;
            }
            zd.oA = jSONObject.optInt("req_to_cnt", zd.oA);
            zd.bTk = jSONObject.optInt("req_to_api_cnt", zd.bTk);
            zd.oIF = jSONObject.optInt("req_to_ip_cnt", zd.oIF);
            zd.dZO = jSONObject.optInt("req_err_cnt", zd.dZO);
            zd.seu = jSONObject.optInt("req_err_api_cnt", zd.seu);
            zd.AJB = jSONObject.optInt("req_err_ip_cnt", zd.AJB);
            zd.YB = jSONObject.optInt("update_interval", zd.YB);
            zd.ypP = jSONObject.optInt("update_random_range", zd.ypP);
            zd.dms = jSONObject.optString("http_code_black", zd.dms);
            return zd;
        } catch (Throwable unused) {
            return null;
        }
    }

    public void EW() {
        if (this.lc) {
            String string = this.EW.getSharedPreferences(dZO.EW().EW(this.oA).EW(), 0).getString("tnc_config_str", null);
            if (TextUtils.isEmpty(string)) {
                return;
            }
            try {
                Zd NP = NP(new JSONObject(string));
                if (NP != null) {
                    this.NP = NP;
                }
                if (NP == null) {
                    return;
                }
                NP.toString();
            } catch (Throwable th) {
                th.getMessage();
            }
        }
    }
}
