package com.bytedance.sdk.openadsdk.du.NP;

import android.text.TextUtils;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private String EW;
    private List<C0172EW> NP;
    private List<C0172EW> lc;

    /* renamed from: com.bytedance.sdk.openadsdk.du.NP.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0172EW {
        private String EW;
        private String NP;
        private int lc;

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof C0172EW) {
                String str2 = this.EW;
                if (str2 != null) {
                    C0172EW c0172ew = (C0172EW) obj;
                    if (str2.equals(c0172ew.EW) && (str = this.NP) != null && str.equals(c0172ew.NP)) {
                        return true;
                    }
                }
                return false;
            }
            return super.equals(obj);
        }

        public static C0172EW EW(JSONObject jSONObject) {
            if (jSONObject == null) {
                return null;
            }
            C0172EW c0172ew = new C0172EW();
            c0172ew.EW = jSONObject.optString("url");
            c0172ew.NP = jSONObject.optString("md5");
            c0172ew.lc = jSONObject.optInt("type");
            return c0172ew;
        }

        public String EW() {
            return this.EW;
        }
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(List<C0172EW> list) {
        this.lc = list;
    }

    public List<C0172EW> lc() {
        return this.lc;
    }

    public void EW(List<C0172EW> list) {
        this.NP = list;
    }

    public List<C0172EW> NP() {
        return this.NP;
    }

    public static EW NP(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            JSONObject jSONObject = new JSONObject(str);
            EW ew = new EW();
            ew.EW(jSONObject.optString("version"));
            JSONArray optJSONArray = jSONObject.optJSONArray("resources");
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (optJSONArray != null && optJSONArray.length() > 0) {
                for (int i = 0; i < optJSONArray.length(); i++) {
                    C0172EW EW = C0172EW.EW(optJSONArray.optJSONObject(i));
                    if (EW != null) {
                        if (EW.lc != 1) {
                            if (EW.lc == 2 && arrayList2.size() < 10) {
                                arrayList2.add(EW);
                            }
                        } else {
                            arrayList.add(EW);
                        }
                    }
                }
            }
            ew.EW(arrayList);
            ew.NP(arrayList2);
            return ew;
        } catch (JSONException unused) {
            return null;
        }
    }

    public String EW() {
        return this.EW;
    }
}
