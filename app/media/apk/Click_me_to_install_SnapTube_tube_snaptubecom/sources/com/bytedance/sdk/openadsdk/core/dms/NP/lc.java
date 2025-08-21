package com.bytedance.sdk.openadsdk.core.dms.NP;

import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.core.app.NotificationCompat;
import com.bytedance.sdk.component.dZO.dZO;
import com.bytedance.sdk.component.utils.rHn;
import com.bytedance.sdk.openadsdk.core.PS;
import com.bytedance.sdk.openadsdk.core.dms.NP.EW;
import com.bytedance.sdk.openadsdk.core.dms.NP.NP;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.WDI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import net.pubnative.library.request.PubnativeAsset;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private final String EW;
    private EnumC0158lc NP;
    private boolean Zd;
    private boolean lc;
    private static final Map<String, NP> oA = new ConcurrentHashMap();
    private static final AtomicBoolean bTk = new AtomicBoolean(false);

    /* loaded from: classes.dex */
    public static class EW {
        private final String EW;
        private EnumC0158lc NP = EnumC0158lc.TRACKING_URL;
        private boolean lc = false;

        public EW(String str) {
            this.EW = str;
        }

        public EW EW(boolean z) {
            this.lc = z;
            return this;
        }

        public lc EW() {
            return new lc(this.EW, this.NP, Boolean.valueOf(this.lc));
        }
    }

    /* loaded from: classes.dex */
    public static class NP {
        String EW;
        UtC NP;
        float lc;

        public NP(String str, UtC utC) {
            this(str, utC, -1.0f);
        }

        public NP(String str, UtC utC, float f) {
            this.EW = str;
            this.NP = utC;
            this.lc = f;
        }
    }

    /* renamed from: com.bytedance.sdk.openadsdk.core.dms.NP.lc$lc  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public enum EnumC0158lc {
        TRACKING_URL,
        QUARTILE_EVENT
    }

    static {
        rHn.EW(new rHn.EW() { // from class: com.bytedance.sdk.openadsdk.core.dms.NP.lc.1
            @Override // com.bytedance.sdk.component.utils.rHn.EW
            public void EW(Context context, Intent intent, boolean z, int i) {
                if (i != 0 && lc.oA.size() > 0) {
                    lc.NP();
                }
            }
        }, PS.EW());
    }

    public lc(String str, EnumC0158lc enumC0158lc, Boolean bool) {
        this.EW = str;
        this.NP = enumC0158lc;
        this.lc = bool.booleanValue();
    }

    public static void NP(@NonNull List<lc> list, @Nullable com.bytedance.sdk.openadsdk.core.dms.EW.EW ew, @Nullable long j, @Nullable String str) {
        EW(list, ew, j, str, null);
    }

    public boolean Zd() {
        return this.lc;
    }

    public void j_() {
        this.Zd = true;
    }

    public String lc() {
        return this.EW;
    }

    public boolean oA() {
        return this.Zd;
    }

    public static List<String> EW(@NonNull List<lc> list, @Nullable com.bytedance.sdk.openadsdk.core.dms.EW.EW ew, @Nullable long j, @Nullable String str) {
        if (list == null) {
            return new ArrayList();
        }
        ArrayList arrayList = new ArrayList(list.size());
        for (lc lcVar : list) {
            if (lcVar != null && (!lcVar.oA() || lcVar.Zd())) {
                arrayList.add(lcVar.lc());
                lcVar.j_();
            }
        }
        return new com.bytedance.sdk.openadsdk.core.dms.lc.lc(arrayList).EW(ew).EW(j).EW(str).EW();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP() {
        if (bTk.compareAndSet(false, true)) {
            Map<String, NP> map = oA;
            HashSet<Map.Entry> hashSet = new HashSet(map.entrySet());
            map.clear();
            for (Map.Entry entry : hashSet) {
                if (entry != null) {
                    EW((String) entry.getKey(), (NP) entry.getValue(), true);
                }
            }
            bTk.set(false);
        }
    }

    public static List<com.bytedance.sdk.openadsdk.core.dms.NP.EW> lc(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new EW.C0157EW(optJSONObject.optString("content"), optJSONObject.optLong("trackingMilliseconds", 0L)).EW());
                }
            }
        }
        return arrayList;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static void NP(final boolean z, final String str, final String str2, final NP np, final String str3, final boolean z2) {
        com.bytedance.sdk.openadsdk.Zd.lc.EW(new dZO("dsp_track_link_result") { // from class: com.bytedance.sdk.openadsdk.core.dms.NP.lc.3
            @Override // java.lang.Runnable
            public void run() {
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("type", np.EW);
                    jSONObject.put("success", z);
                    if (!TextUtils.isEmpty(str)) {
                        jSONObject.put(PubnativeAsset.DESCRIPTION, str);
                    }
                    jSONObject.put("url", str3);
                    float f = np.lc;
                    if (f >= 0.0f) {
                        jSONObject.put(NotificationCompat.CATEGORY_PROGRESS, Math.round(f * 100.0f) / 100.0d);
                    }
                    if (z2) {
                        jSONObject.put("retry", true);
                    }
                } catch (Throwable unused) {
                }
                com.bytedance.sdk.openadsdk.Zd.lc.NP(np.NP, str2, "dsp_track_link_result", jSONObject);
            }
        });
    }

    public static List<com.bytedance.sdk.openadsdk.core.dms.NP.NP> NP(JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject optJSONObject = jSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    arrayList.add(new NP.EW(optJSONObject.optString("content"), (float) optJSONObject.optDouble("trackingFraction", 0.0d)).EW());
                }
            }
        }
        return arrayList;
    }

    public static void EW(@NonNull List<lc> list, @Nullable com.bytedance.sdk.openadsdk.core.dms.EW.EW ew, @Nullable long j, @Nullable String str, NP np) {
        EW(EW(list, ew, j, str), np);
    }

    public static void EW(List<String> list, NP np) {
        for (int i = 0; i < list.size(); i++) {
            String str = list.get(i);
            if (!TextUtils.isEmpty(str)) {
                EW(str, np, false);
            }
        }
    }

    private static void EW(final String str, final NP np, final boolean z) {
        com.bytedance.sdk.component.oIF.NP.NP lc = com.bytedance.sdk.openadsdk.PS.lc.EW().NP().lc();
        if (lc == null) {
            return;
        }
        lc.EW(true);
        lc.NP(str);
        lc.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.openadsdk.core.dms.NP.lc.2
            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np2) {
                String str2;
                boolean z2;
                NP np3 = NP.this;
                if (np3 == null || np3.NP == null) {
                    return;
                }
                String str3 = null;
                if (np2 == null || !np2.bTk()) {
                    if (np2 != null) {
                        str3 = np2.EW() + ":" + np2.NP();
                        if (!z && (np2.EW() <= 300 || np2.EW() >= 400)) {
                            lc.oA.put(str, NP.this);
                        }
                    }
                    str2 = str3;
                    z2 = false;
                } else {
                    str2 = null;
                    z2 = true;
                }
                lc.NP(z2, str2, WDI.lc(NP.this.NP.Kps()), NP.this, str, z);
                if (np2 == null || np2.EW() != 200 || lc.oA.size() <= 0) {
                    return;
                }
                lc.NP();
            }

            @Override // com.bytedance.sdk.component.oIF.EW.EW
            public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                UtC utC;
                NP np2 = NP.this;
                if (np2 != null && (utC = np2.NP) != null) {
                    lc.NP(false, iOException != null ? iOException.getMessage() : null, WDI.lc(utC.Kps()), NP.this, str, z);
                }
                if (z || NP.this == null) {
                    return;
                }
                lc.oA.put(str, NP.this);
            }
        });
    }

    public static JSONArray EW(List<lc> list) {
        JSONArray jSONArray = new JSONArray();
        for (int i = 0; i < list.size(); i++) {
            jSONArray.put(list.get(i).lc());
        }
        return jSONArray;
    }

    public static List<lc> EW(JSONArray jSONArray) {
        return EW(jSONArray, false);
    }

    public static List<lc> EW(JSONArray jSONArray, boolean z) {
        ArrayList arrayList = new ArrayList();
        if (jSONArray != null) {
            for (int i = 0; i < jSONArray.length(); i++) {
                String optString = jSONArray.optString(i);
                if (!TextUtils.isEmpty(optString)) {
                    arrayList.add(new EW(optString).EW(z).EW());
                }
            }
        }
        return arrayList;
    }
}
