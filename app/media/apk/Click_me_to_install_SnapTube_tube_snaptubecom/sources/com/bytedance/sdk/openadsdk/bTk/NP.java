package com.bytedance.sdk.openadsdk.bTk;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.utils.ypP;
import com.bytedance.sdk.openadsdk.Wd.EW.Zd;
import com.bytedance.sdk.openadsdk.Wd.lc;
import com.bytedance.sdk.openadsdk.core.Wd;
import com.bytedance.sdk.openadsdk.core.model.UtC;
import com.bytedance.sdk.openadsdk.utils.KW;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class NP {
    private static volatile NP EW;
    private final ConcurrentHashMap<String, com.bytedance.sdk.openadsdk.Jjt.EW> NP = new ConcurrentHashMap<>();
    private com.bytedance.sdk.openadsdk.Jjt.EW lc = null;
    private volatile boolean Zd = false;
    private volatile HandlerThread oA = null;
    private volatile Handler bTk = null;
    private String oIF = "";
    private int dZO = 0;
    private volatile long seu = 0;
    private final Runnable AJB = new Runnable() { // from class: com.bytedance.sdk.openadsdk.bTk.NP.6
        @Override // java.lang.Runnable
        public void run() {
            try {
                JSONObject jSONObject = new JSONObject();
                JSONObject jSONObject2 = new JSONObject();
                if (EW.EW().oA()) {
                    Set<String> keySet = NP.this.NP.keySet();
                    if (keySet.size() > NP.this.dZO) {
                        NP.this.dZO = keySet.size();
                    }
                    HashSet hashSet = new HashSet(5);
                    ArrayList arrayList = new ArrayList(keySet.size());
                    arrayList.addAll(NP.this.NP.values());
                    Collections.sort(arrayList);
                    for (int i = 0; i < arrayList.size() && i < 5; i++) {
                        hashSet.add(((com.bytedance.sdk.openadsdk.Jjt.EW) arrayList.get(i)).NP());
                    }
                    try {
                        for (String str : keySet) {
                            com.bytedance.sdk.openadsdk.Jjt.EW ew = (com.bytedance.sdk.openadsdk.Jjt.EW) NP.this.NP.get(str);
                            if (ew != null) {
                                JSONObject EW2 = ew.EW(jSONObject2);
                                if (hashSet.contains(str)) {
                                    jSONObject.put(str, EW2);
                                }
                            }
                        }
                        jSONObject.put("common", jSONObject2);
                    } catch (JSONException e) {
                        ypP.NP(e.getMessage());
                    }
                } else {
                    try {
                        if (NP.this.lc != null) {
                            jSONObject.put("common", NP.this.lc.EW(jSONObject2));
                        }
                    } catch (JSONException e2) {
                        ypP.NP(e2.getMessage());
                    }
                }
                NP.this.oIF = jSONObject.toString();
                NP np = NP.this;
                np.EW(np.AJB, EW.EW().Zd());
            } catch (OutOfMemoryError e3) {
                ypP.NP(e3.getMessage());
            }
        }
    };

    private NP() {
    }

    private void oA() {
        if (!this.Zd) {
            this.Zd = true;
            EW(this.AJB, EW.EW().Zd());
        }
    }

    private void Zd() {
        final long elapsedRealtime = SystemClock.elapsedRealtime();
        if (elapsedRealtime - this.seu > 10000) {
            lc.EW("track_feature_result", false, new com.bytedance.sdk.openadsdk.Wd.NP() { // from class: com.bytedance.sdk.openadsdk.bTk.NP.1
                @Override // com.bytedance.sdk.openadsdk.Wd.NP
                @Nullable
                public com.bytedance.sdk.openadsdk.Wd.EW.lc getLogStats() throws Exception {
                    NP.this.seu = elapsedRealtime;
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("msg", String.valueOf(NP.this.dZO));
                    return Zd.NP().EW("track_feature_result").NP(jSONObject.toString());
                }
            });
        }
    }

    private Handler lc() {
        if (this.oA != null && this.oA.isAlive()) {
            if (this.bTk == null) {
                synchronized (Wd.class) {
                    try {
                        if (this.bTk == null) {
                            this.bTk = new Handler(this.oA.getLooper());
                        }
                    } finally {
                    }
                }
            }
        } else {
            synchronized (Wd.class) {
                try {
                    if (this.oA != null) {
                        if (!this.oA.isAlive()) {
                        }
                    }
                    this.oA = new HandlerThread("csj_feature", -1);
                    this.oA.start();
                    this.bTk = new Handler(this.oA.getLooper());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return this.bTk;
    }

    public void NP() {
        try {
            if (EW.EW().lc()) {
                EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bTk.NP.7
                    @Override // java.lang.Runnable
                    public void run() {
                        if (EW.EW().oA()) {
                            for (String str : NP.this.NP.keySet()) {
                                com.bytedance.sdk.openadsdk.Jjt.EW ew = (com.bytedance.sdk.openadsdk.Jjt.EW) NP.this.NP.get(str);
                                if (ew != null) {
                                    ew.EW();
                                }
                            }
                        } else if (NP.this.lc != null) {
                            NP.this.lc.EW();
                        }
                    }
                });
            }
        } catch (OutOfMemoryError e) {
            ypP.NP(e.getMessage());
        }
    }

    private void EW(Runnable runnable) {
        if (KW.EW || runnable == null) {
            return;
        }
        try {
            lc().post(runnable);
        } catch (Throwable unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(Runnable runnable, long j) {
        if (KW.EW || runnable == null) {
            return;
        }
        try {
            lc().postDelayed(runnable, j);
        } catch (Throwable unused) {
        }
    }

    public static NP EW() {
        if (EW == null) {
            synchronized (com.bytedance.sdk.openadsdk.core.lc.class) {
                try {
                    if (EW == null) {
                        EW = new NP();
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return EW;
    }

    public void EW(JSONObject jSONObject) {
        if (EW.EW().lc()) {
            try {
                jSONObject.put("feature_data", this.oIF);
                Zd();
            } catch (JSONException e) {
                ypP.NP(e.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(@NonNull String str, @NonNull String str2, String str3) {
        try {
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2) && EW.EW().lc()) {
                oA();
                if (EW.EW().oA()) {
                    com.bytedance.sdk.openadsdk.Jjt.EW ew = this.NP.get(str2);
                    if (ew == null) {
                        ew = new com.bytedance.sdk.openadsdk.Jjt.EW(str2);
                    }
                    ew.EW(str, str3);
                    this.NP.put(str2, ew);
                    return;
                }
                if (this.lc == null) {
                    this.lc = new com.bytedance.sdk.openadsdk.Jjt.EW(str2);
                }
                this.lc.EW(str, str3);
            }
        } catch (OutOfMemoryError e) {
            ypP.NP(e.getMessage());
        }
    }

    public void EW(@NonNull final String str, @NonNull final String str2, final String str3, String str4) {
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || !EW.EW().lc()) {
            return;
        }
        if (!"show".equals(str) && !"click".equals(str) && !"dislike".equals(str)) {
            if (EW.EW().UtC()) {
                if (TextUtils.isEmpty(str4)) {
                    return;
                }
                if (!"rewarded_video".equals(str4) && !"fullscreen_interstitial_ad".equals(str4) && !"open_ad".equals(str4)) {
                    return;
                }
            }
            if ("feed_play".equals(str) || "feed_pause".equals(str) || "feed_continue".equals(str) || "feed_over".equals(str) || "feed_break".equals(str) || "play_error".equals(str)) {
                EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bTk.NP.3
                    @Override // java.lang.Runnable
                    public void run() {
                        NP.this.EW(str, str2, str3);
                    }
                });
                return;
            }
            return;
        }
        EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bTk.NP.2
            @Override // java.lang.Runnable
            public void run() {
                NP.this.EW(str, str2, str3);
            }
        });
    }

    public void EW(@NonNull final String str, final UtC utC) {
        if (!TextUtils.isEmpty(str) && EW.EW().lc() && UtC.oA(utC)) {
            if (!EW.EW().UtC() || utC.Jr() == 8 || utC.Jr() == 7 || utC.Jr() == 3) {
                if ("videoPercent30".equals(str) || "videoForceBreak".equals(str)) {
                    EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bTk.NP.4
                        @Override // java.lang.Runnable
                        public void run() {
                            String VdK = utC.VdK();
                            String xU = utC.xU();
                            if (!TextUtils.isEmpty(VdK)) {
                                NP.this.EW(str, VdK, xU);
                            }
                        }
                    });
                }
            }
        }
    }

    public void EW(@NonNull final String str, final UtC utC, final String str2) {
        if (TextUtils.isEmpty(str) || !EW.EW().lc()) {
            return;
        }
        if ("landingStart".equals(str) || "landingFinish".equals(str) || "landingContinue".equals(str) || "landingPause".equals(str)) {
            EW(new Runnable() { // from class: com.bytedance.sdk.openadsdk.bTk.NP.5
                @Override // java.lang.Runnable
                public void run() {
                    UtC utC2 = utC;
                    if (utC2 != null && !TextUtils.isEmpty(utC2.VdK())) {
                        NP np = NP.this;
                        String str3 = str;
                        String VdK = utC.VdK();
                        np.EW(str3, VdK, utC.xU() + str2);
                    }
                }
            });
        }
    }
}
