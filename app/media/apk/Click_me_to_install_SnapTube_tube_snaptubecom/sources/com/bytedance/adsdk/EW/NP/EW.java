package com.bytedance.adsdk.EW.NP;

import com.bytedance.adsdk.EW.NP.lc.EW.AJB;
import com.bytedance.adsdk.EW.NP.lc.EW.NP;
import com.bytedance.adsdk.EW.NP.lc.EW.Zd;
import com.bytedance.adsdk.EW.NP.lc.EW.bTk;
import com.bytedance.adsdk.EW.NP.lc.EW.dZO;
import com.bytedance.adsdk.EW.NP.lc.EW.lc;
import com.bytedance.adsdk.EW.NP.lc.EW.oA;
import com.bytedance.adsdk.EW.NP.lc.EW.oIF;
import com.bytedance.adsdk.EW.NP.lc.EW.seu;
import java.util.ArrayList;
import java.util.Deque;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW {
    private static final com.bytedance.adsdk.EW.NP.lc.EW EW;
    private final com.bytedance.adsdk.EW.NP.lc.EW NP;
    private Deque<com.bytedance.adsdk.EW.NP.NP.EW> Zd = new LinkedList();
    private com.bytedance.adsdk.EW.NP.NP.EW lc;
    private String oA;

    static {
        int i = 8;
        bTk[] btkArr = {new AJB(), new Zd(), new seu(), new NP(), new oA(), new com.bytedance.adsdk.EW.NP.lc.EW.EW(), new oIF(), new lc(), new dZO()};
        final com.bytedance.adsdk.EW.NP.lc.EW ew = new com.bytedance.adsdk.EW.NP.lc.EW() { // from class: com.bytedance.adsdk.EW.NP.EW.1
            @Override // com.bytedance.adsdk.EW.NP.lc.EW
            public int EW(String str, int i2, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque) {
                return i2;
            }
        };
        while (i >= 0) {
            final bTk btk = btkArr[i];
            i--;
            ew = new com.bytedance.adsdk.EW.NP.lc.EW() { // from class: com.bytedance.adsdk.EW.NP.EW.2
                @Override // com.bytedance.adsdk.EW.NP.lc.EW
                public int EW(String str, int i2, Deque<com.bytedance.adsdk.EW.NP.NP.EW> deque) {
                    return bTk.this.EW(str, i2, deque, ew);
                }
            };
        }
        EW = ew;
    }

    private EW(String str, com.bytedance.adsdk.EW.NP.lc.EW ew) {
        this.NP = ew;
        this.oA = str;
        try {
            EW();
        } catch (Exception e) {
            throw new com.bytedance.adsdk.EW.EW.NP(str, e);
        }
    }

    public static EW EW(String str) {
        return new EW(str, EW);
    }

    private void EW() {
        int length = this.oA.length();
        int i = 0;
        while (i < length) {
            int EW2 = this.NP.EW(this.oA, i, this.Zd);
            if (EW2 == i) {
                throw new IllegalArgumentException("Unrecognized expression, unrecognized characters encountered during parsing:" + this.oA.substring(0, i));
            }
            i = EW2;
        }
        ArrayList arrayList = new ArrayList();
        while (true) {
            com.bytedance.adsdk.EW.NP.NP.EW pollFirst = this.Zd.pollFirst();
            if (pollFirst != null) {
                arrayList.add(0, pollFirst);
            } else {
                this.lc = com.bytedance.adsdk.EW.NP.oA.NP.EW(arrayList, this.oA, i);
                this.Zd = null;
                return;
            }
        }
    }

    public <T> T EW(JSONObject jSONObject) {
        HashMap hashMap = new HashMap();
        hashMap.put("default_key", jSONObject);
        return (T) EW(hashMap);
    }

    public <T> T EW(Map<String, JSONObject> map) {
        return (T) this.lc.EW(map);
    }
}
