package com.bytedance.sdk.component.bTk.EW.bTk;

import android.annotation.SuppressLint;
import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.bytedance.sdk.component.bTk.EW.dZO;
import com.snaptube.extractor.pluginlib.models.Format;
import java.security.SecureRandom;
import java.util.List;
import java.util.Map;
import java.util.Random;
import java.util.UUID;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc implements NP {
    private final Context EW;
    private final oA NP;

    @SuppressLint({"StaticFieldLeak"})
    /* loaded from: classes.dex */
    public class EW extends com.bytedance.sdk.component.bTk.EW.oA.oA {
        private final Zd NP;
        private final Map<String, String> Zd;
        private final String lc;

        private String lc(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.contains("{TS}") || str.contains("__TS__")) {
                    long currentTimeMillis = System.currentTimeMillis();
                    str = str.replace("{TS}", String.valueOf(currentTimeMillis)).replace("__TS__", String.valueOf(currentTimeMillis));
                }
                if ((str.contains("{UID}") || str.contains("__UID__")) && !TextUtils.isEmpty(this.lc)) {
                    return str.replace("{UID}", this.lc).replace("__UID__", this.lc);
                }
                return str;
            }
            return str;
        }

        public boolean EW(String str) {
            if (!TextUtils.isEmpty(str)) {
                if (str.startsWith(Format.DOWNLOAD_HTTP) || str.startsWith(Format.DOWNLOAD_HTTPS)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public String NP(String str) {
            if (!TextUtils.isEmpty(str)) {
                try {
                    return str.replace("[ss_random]", String.valueOf(lc.NP().nextLong())).replace("[ss_timestamp]", String.valueOf(System.currentTimeMillis()));
                } catch (Exception unused) {
                    return str;
                }
            }
            return str;
        }

        @Override // java.lang.Runnable
        public void run() {
            com.bytedance.sdk.component.bTk.EW.oA.Zd zd;
            com.bytedance.sdk.component.bTk.EW.oA PS = dZO.oIF().PS();
            if (PS == null || dZO.oIF().bTk() == null || !PS.lc() || !EW(this.NP.NP())) {
                return;
            }
            if (this.NP.Zd() >= PS.lc(this.NP.bTk())) {
                lc.this.NP.lc(this.NP);
                return;
            }
            try {
                PS.dms();
                if (this.NP.YB()) {
                    lc.this.NP.EW(this.NP);
                }
                if (!PS.EW(lc.this.EW())) {
                    return;
                }
                long currentTimeMillis = System.currentTimeMillis();
                String NP = this.NP.NP();
                if (PS.bTk() == 0) {
                    NP = lc(this.NP.NP());
                    if (this.NP.lc()) {
                        NP = NP(NP);
                    }
                }
                com.bytedance.sdk.component.bTk.EW.oA.lc AJB = PS.AJB();
                if (AJB == null) {
                    return;
                }
                AJB.EW("User-Agent", PS.seu());
                AJB.EW("csj_client_source_from", "1");
                if (this.Zd != null) {
                    JSONObject jSONObject = new JSONObject();
                    for (Map.Entry<String, String> entry : this.Zd.entrySet()) {
                        jSONObject.put(entry.getKey(), entry.getValue());
                    }
                    AJB.EW("csj_extra_info", jSONObject.toString());
                }
                AJB.EW(NP);
                try {
                    zd = AJB.EW();
                    try {
                        PS.EW(zd.EW());
                    } catch (Throwable unused) {
                    }
                } catch (Throwable unused2) {
                    zd = null;
                }
                Zd zd2 = this.NP;
                zd2.EW(zd2.Zd() + 1);
                if (zd != null && zd.EW()) {
                    lc.this.NP.lc(this.NP);
                    this.NP.NP();
                    PS.EW(true, 200, System.currentTimeMillis() - currentTimeMillis, this.NP);
                    return;
                }
                if (zd != null) {
                    this.NP.NP(zd.NP());
                    this.NP.lc(zd.lc());
                }
                if (zd != null && zd.NP() == 8848) {
                    zd.lc();
                    lc.this.NP.lc(this.NP);
                } else {
                    this.NP.NP();
                    if (this.NP.Zd() >= PS.lc(this.NP.bTk())) {
                        lc.this.NP.lc(this.NP);
                        this.NP.NP();
                    } else {
                        lc.this.NP.NP(this.NP);
                    }
                }
                PS.EW(false, this.NP.dZO(), System.currentTimeMillis() - currentTimeMillis, this.NP);
            } catch (Throwable unused3) {
            }
        }

        private EW(Zd zd, String str, Map<String, String> map) {
            super("AdsStats");
            this.NP = zd;
            this.lc = str;
            this.Zd = map;
        }
    }

    public lc(Context context, oA oAVar) {
        this.EW = context;
        this.NP = oAVar;
    }

    public static /* synthetic */ Random NP() {
        return lc();
    }

    private static Random lc() {
        SecureRandom instanceStrong;
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                instanceStrong = SecureRandom.getInstanceStrong();
                return instanceStrong;
            } catch (Throwable unused) {
                return new SecureRandom();
            }
        }
        return new SecureRandom();
    }

    public Context EW() {
        Context context = this.EW;
        return context == null ? dZO.oIF().bTk() : context;
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.NP
    public void EW(String str, List<String> list, boolean z, Map<String, String> map, int i, String str2) {
        com.bytedance.sdk.component.bTk.EW.oA PS = dZO.oIF().PS();
        if (PS == null || dZO.oIF().bTk() == null || PS.Zd() == null || !PS.lc() || list == null || list.size() == 0) {
            return;
        }
        for (String str3 : list) {
            PS.Zd().execute(new EW(new Zd(UUID.randomUUID().toString() + "_" + System.currentTimeMillis(), str3, z, i, str2), str, map));
        }
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.NP
    public Runnable EW(final Zd zd, final String str, final Map<String, String> map) {
        if (zd == null || TextUtils.isEmpty(zd.EW())) {
            return null;
        }
        return new Runnable() { // from class: com.bytedance.sdk.component.bTk.EW.bTk.lc.1
            @Override // java.lang.Runnable
            public void run() {
                if (lc.this.NP.EW(zd.EW()) != null) {
                    new EW(zd, str, map).run();
                }
            }
        };
    }

    @Override // com.bytedance.sdk.component.bTk.EW.bTk.NP
    public void EW(final String str, final boolean z) {
        com.bytedance.sdk.component.bTk.EW.oA PS = dZO.oIF().PS();
        if (PS == null || dZO.oIF().bTk() == null || !PS.lc()) {
            return;
        }
        com.bytedance.sdk.component.bTk.EW.oA.oA oAVar = new com.bytedance.sdk.component.bTk.EW.oA.oA("trackFailedUrls") { // from class: com.bytedance.sdk.component.bTk.EW.bTk.lc.2
            @Override // java.lang.Runnable
            public void run() {
                lc.this.EW(lc.this.NP.EW(), str, z);
            }
        };
        oAVar.EW(1);
        if (PS.Zd() != null) {
            PS.Zd().execute(oAVar);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(List<Zd> list, String str, boolean z) {
        if (list == null || list.size() == 0) {
            return;
        }
        com.bytedance.sdk.component.bTk.EW.oA PS = dZO.oIF().PS();
        for (Zd zd : list) {
            if (PS != null && PS.Zd() != null) {
                zd.EW(z);
                PS.Zd().execute(new EW(zd, str, null));
            }
        }
    }
}
