package com.bytedance.sdk.component.adexpress.EW.lc;

import android.text.TextUtils;
import android.util.Pair;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private String EW;
    private String NP;
    private List<C0105EW> Zd;
    private Map<String, EW> bTk = new ConcurrentHashMap();
    private String lc;
    private NP oA;

    /* renamed from: com.bytedance.sdk.component.adexpress.EW.lc.EW$EW  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0105EW {
        private String EW;
        private String NP;
        private int lc;

        public String EW() {
            return this.EW;
        }

        public String NP() {
            return this.NP;
        }

        public boolean equals(Object obj) {
            String str;
            if (obj instanceof C0105EW) {
                String str2 = this.EW;
                if (str2 != null) {
                    C0105EW c0105ew = (C0105EW) obj;
                    if (str2.equals(c0105ew.EW()) && (str = this.NP) != null && str.equals(c0105ew.NP())) {
                        return true;
                    }
                }
                return false;
            }
            return super.equals(obj);
        }

        public int lc() {
            return this.lc;
        }

        public void EW(String str) {
            this.EW = str;
        }

        public void NP(String str) {
            this.NP = str;
        }

        public void EW(int i) {
            this.lc = i;
        }
    }

    /* loaded from: classes.dex */
    public static class NP {
        private String EW;
        private String NP;
        private List<Pair<String, String>> lc;

        public String EW() {
            return this.EW;
        }

        public void NP(String str) {
            this.NP = str;
        }

        public void EW(String str) {
            this.EW = str;
        }

        public List<Pair<String, String>> NP() {
            return this.lc;
        }

        public void EW(List<Pair<String, String>> list) {
            this.lc = list;
        }
    }

    public Map<String, EW> EW() {
        return this.bTk;
    }

    public String NP() {
        return this.EW;
    }

    public String Zd() {
        return this.lc;
    }

    public List<C0105EW> bTk() {
        if (this.Zd == null) {
            this.Zd = new ArrayList();
        }
        return this.Zd;
    }

    public JSONObject dZO() {
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.putOpt("name", NP());
            jSONObject.putOpt("version", lc());
            jSONObject.putOpt("main", Zd());
            JSONArray jSONArray = new JSONArray();
            if (bTk() != null) {
                for (C0105EW c0105ew : bTk()) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.putOpt("url", c0105ew.EW());
                    jSONObject2.putOpt("md5", c0105ew.NP());
                    jSONObject2.putOpt("level", Integer.valueOf(c0105ew.lc()));
                    jSONArray.put(jSONObject2);
                }
            }
            jSONObject.putOpt("resources", jSONArray);
            if (!this.bTk.isEmpty()) {
                JSONObject jSONObject3 = new JSONObject();
                boolean z = false;
                for (String str : this.bTk.keySet()) {
                    EW ew = this.bTk.get(str);
                    if (ew != null) {
                        jSONObject3.put(str, ew.dZO());
                        z = true;
                    }
                }
                if (z) {
                    jSONObject.put("engines", jSONObject3);
                }
            }
            NP oA = oA();
            if (oA != null) {
                JSONObject jSONObject4 = new JSONObject();
                jSONObject4.put("url", oA.EW);
                jSONObject4.put("md5", oA.NP);
                JSONObject jSONObject5 = new JSONObject();
                List<Pair<String, String>> NP2 = oA.NP();
                if (NP2 != null) {
                    for (Pair<String, String> pair : NP2) {
                        jSONObject5.put((String) pair.first, pair.second);
                    }
                }
                jSONObject4.put("map", jSONObject5);
                jSONObject.putOpt("resources_archive", jSONObject4);
            }
            return jSONObject;
        } catch (Throwable unused) {
            return null;
        }
    }

    public String lc() {
        return this.NP;
    }

    public NP oA() {
        return this.oA;
    }

    public boolean oIF() {
        if (!TextUtils.isEmpty(Zd()) && !TextUtils.isEmpty(lc()) && !TextUtils.isEmpty(NP())) {
            return true;
        }
        return false;
    }

    public String seu() {
        JSONObject dZO;
        if (oIF() && (dZO = dZO()) != null) {
            return dZO.toString();
        }
        return null;
    }

    public static EW Zd(String str) {
        if (str == null) {
            return null;
        }
        try {
            return EW(new JSONObject(str));
        } catch (Exception unused) {
            return null;
        }
    }

    public void EW(String str) {
        this.EW = str;
    }

    public void NP(String str) {
        this.NP = str;
    }

    public void lc(String str) {
        this.lc = str;
    }

    public void EW(NP np) {
        this.oA = np;
    }

    public void EW(List<C0105EW> list) {
        if (list == null) {
            list = new ArrayList<>();
        }
        this.Zd = list;
    }

    public static EW EW(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null) {
            return null;
        }
        EW ew = new EW();
        ew.EW(jSONObject.optString("name"));
        ew.NP(jSONObject.optString("version"));
        ew.lc(jSONObject.optString("main"));
        JSONArray optJSONArray = jSONObject.optJSONArray("resources");
        ArrayList arrayList = new ArrayList();
        if (optJSONArray != null && optJSONArray.length() > 0) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject2 = optJSONArray.optJSONObject(i);
                C0105EW c0105ew = new C0105EW();
                c0105ew.EW(optJSONObject2.optString("url"));
                c0105ew.NP(optJSONObject2.optString("md5"));
                c0105ew.EW(optJSONObject2.optInt("level"));
                arrayList.add(c0105ew);
            }
        }
        ew.EW(arrayList);
        try {
            JSONObject optJSONObject3 = jSONObject.optJSONObject("engines");
            if (optJSONObject3 != null) {
                Iterator<String> keys = optJSONObject3.keys();
                while (keys.hasNext()) {
                    String next = keys.next();
                    EW EW = EW(optJSONObject3.optJSONObject(next));
                    if (EW != null) {
                        ew.EW().put(next, EW);
                    }
                }
            }
        } catch (Exception e) {
            e.getMessage();
        }
        if (jSONObject.has("resources_archive") && (optJSONObject = jSONObject.optJSONObject("resources_archive")) != null) {
            NP np = new NP();
            np.EW(optJSONObject.optString("url"));
            np.NP(optJSONObject.optString("md5"));
            JSONObject optJSONObject4 = optJSONObject.optJSONObject("map");
            if (optJSONObject4 != null) {
                Iterator<String> keys2 = optJSONObject4.keys();
                ArrayList arrayList2 = new ArrayList();
                while (keys2.hasNext()) {
                    String next2 = keys2.next();
                    arrayList2.add(new Pair<>(next2, optJSONObject4.optString(next2)));
                }
                np.EW(arrayList2);
            }
            ew.EW(np);
        }
        if (ew.oIF()) {
            return ew;
        }
        return null;
    }
}
