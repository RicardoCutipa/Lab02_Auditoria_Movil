package com.bytedance.sdk.component.oIF.lc;

import android.content.Context;
import android.content.SharedPreferences;
import android.location.Address;
import android.net.Uri;
import android.os.Build;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import com.bytedance.sdk.component.oIF.EW;
import com.bytedance.sdk.component.utils.PS;
import com.bytedance.sdk.component.utils.rkJ;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.IOException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class EW implements rkJ.EW {
    private static ThreadPoolExecutor AJB;
    private static boolean dZO;
    private static lc seu;
    private int Jjt;
    private final boolean NP;
    private com.bytedance.sdk.component.oIF.EW Wd;
    private final Context ypP;
    private volatile boolean lc = false;
    private boolean Zd = true;
    private boolean oA = false;
    private long bTk = 0;
    private long oIF = 0;
    private AtomicBoolean YB = new AtomicBoolean(false);
    private volatile boolean dms = false;
    final rkJ EW = com.bytedance.sdk.component.dZO.EW.EW.EW().EW(this, "tt-net");

    public EW(Context context, int i) {
        this.ypP = context;
        this.NP = PS.EW(context);
        this.Jjt = i;
    }

    private void Zd(boolean z) {
        if (this.oA) {
            return;
        }
        if (this.Zd) {
            this.Zd = false;
            this.bTk = 0L;
            this.oIF = 0L;
        }
        long j = z ? 360000L : 43200000L;
        long currentTimeMillis = System.currentTimeMillis();
        if (currentTimeMillis - this.bTk > j) {
            if (currentTimeMillis - this.oIF > 120000 || !this.dms) {
                lc();
            }
        }
    }

    private boolean dZO() {
        String[] bTk = bTk();
        if (bTk != null && bTk.length != 0) {
            EW(0);
        }
        return false;
    }

    public static ExecutorService oIF() {
        ExecutorService executorService;
        lc lcVar = seu;
        if (lcVar != null) {
            executorService = lcVar.getThreadPool();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            return executorService;
        }
        if (AJB == null) {
            synchronized (EW.class) {
                try {
                    if (AJB == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        AJB = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return AJB;
    }

    private com.bytedance.sdk.component.oIF.EW seu() {
        if (this.Wd == null) {
            EW.C0122EW c0122ew = new EW.C0122EW();
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.Wd = c0122ew.EW(10L, timeUnit).NP(10L, timeUnit).lc(10L, timeUnit).EW();
        }
        return this.Wd;
    }

    public String[] bTk() {
        String[] strArr;
        if (dZO.EW().EW(this.Jjt).Zd() != null) {
            strArr = dZO.EW().EW(this.Jjt).Zd().bTk();
        } else {
            strArr = null;
        }
        if (strArr == null || strArr.length <= 0) {
            return new String[0];
        }
        return strArr;
    }

    public boolean lc() {
        this.YB.get();
        oIF().execute(new Runnable() { // from class: com.bytedance.sdk.component.oIF.lc.EW.2
            @Override // java.lang.Runnable
            public void run() {
                boolean EW = com.bytedance.sdk.component.oIF.Zd.oA.EW(EW.this.ypP);
                if (EW) {
                    EW.this.oIF = System.currentTimeMillis();
                    if (!EW.this.YB.compareAndSet(false, true)) {
                        return;
                    }
                    EW.this.lc(EW);
                }
            }
        });
        return true;
    }

    public void oA() {
        if (Looper.myLooper() == Looper.getMainLooper()) {
            return;
        }
        try {
            if (this.NP) {
                Zd();
            } else {
                NP();
            }
        } catch (Throwable unused) {
        }
    }

    public static void NP(boolean z) {
        dZO = z;
    }

    public void lc(boolean z) {
        Zd();
        this.oA = true;
        if (!z) {
            this.EW.sendEmptyMessage(102);
            return;
        }
        try {
            dZO();
        } catch (Exception unused) {
            this.YB.set(false);
        }
    }

    public synchronized void NP() {
        if (System.currentTimeMillis() - this.bTk > 3600000) {
            this.bTk = System.currentTimeMillis();
            try {
                if (dZO.EW().EW(this.Jjt).dZO() != null) {
                    dZO.EW().EW(this.Jjt).dZO().NP();
                }
            } catch (Exception unused) {
            }
        }
    }

    public void EW() {
        EW(false);
    }

    public synchronized void EW(boolean z) {
        if (this.NP) {
            Zd(z);
            return;
        }
        if (this.bTk <= 0) {
            try {
                oIF().execute(new Runnable() { // from class: com.bytedance.sdk.component.oIF.lc.EW.1
                    @Override // java.lang.Runnable
                    public void run() {
                        EW.this.NP();
                    }
                });
            } catch (Throwable unused) {
            }
        }
    }

    public synchronized void Zd() {
        if (this.dms) {
            return;
        }
        this.dms = true;
        long j = this.ypP.getSharedPreferences("ss_app_config", 0).getLong("last_refresh_time", 0L);
        long currentTimeMillis = System.currentTimeMillis();
        if (j > currentTimeMillis) {
            j = currentTimeMillis;
        }
        this.bTk = j;
        try {
            if (dZO.EW().EW(this.Jjt).dZO() != null) {
                dZO.EW().EW(this.Jjt).dZO().EW();
            }
        } catch (Exception unused) {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(int i) {
        rkJ rkj = this.EW;
        if (rkj != null) {
            rkj.sendEmptyMessage(i);
        }
    }

    @Override // com.bytedance.sdk.component.utils.rkJ.EW
    public void EW(Message message) {
        int i = message.what;
        if (i == 101) {
            this.oA = false;
            this.bTk = System.currentTimeMillis();
            if (this.Zd) {
                EW();
            }
            this.YB.set(false);
        } else if (i != 102) {
        } else {
            this.oA = false;
            if (this.Zd) {
                EW();
            }
            this.YB.set(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean EW(Object obj) throws Exception {
        JSONObject jSONObject;
        if (obj instanceof String) {
            String str = (String) obj;
            if (TextUtils.isEmpty(str)) {
                return false;
            }
            jSONObject = new JSONObject(str);
            if (!"success".equals(jSONObject.getString("message"))) {
                return false;
            }
        } else {
            jSONObject = obj instanceof JSONObject ? (JSONObject) obj : null;
        }
        if (jSONObject == null) {
            return false;
        }
        JSONObject jSONObject2 = jSONObject.getJSONObject("data");
        synchronized (this) {
            SharedPreferences.Editor edit = this.ypP.getSharedPreferences("ss_app_config", 0).edit();
            edit.putLong("last_refresh_time", System.currentTimeMillis());
            edit.apply();
        }
        if (dZO.EW().EW(this.Jjt).dZO() != null) {
            dZO.EW().EW(this.Jjt).dZO().EW(jSONObject2);
            return true;
        }
        return true;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void EW(final int i) {
        String[] bTk = bTk();
        if (bTk != null && bTk.length > i) {
            String str = bTk[i];
            if (TextUtils.isEmpty(str)) {
                NP(102);
                return;
            }
            try {
                String EW = EW(str);
                if (TextUtils.isEmpty(EW)) {
                    NP(102);
                    return;
                }
                com.bytedance.sdk.component.oIF.NP.NP lc = seu().lc();
                lc.NP(EW);
                EW(lc);
                lc.EW(new com.bytedance.sdk.component.oIF.EW.EW() { // from class: com.bytedance.sdk.component.oIF.lc.EW.3
                    @Override // com.bytedance.sdk.component.oIF.EW.EW
                    public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, com.bytedance.sdk.component.oIF.NP np) {
                        JSONObject jSONObject;
                        if (np != null && np.bTk()) {
                            String str2 = null;
                            try {
                                jSONObject = new JSONObject(np.Zd());
                            } catch (Exception unused) {
                                jSONObject = null;
                            }
                            if (jSONObject == null) {
                                EW.this.EW(i + 1);
                                return;
                            }
                            try {
                                str2 = jSONObject.getString("message");
                            } catch (Exception unused2) {
                            }
                            if (!"success".equals(str2)) {
                                EW.this.EW(i + 1);
                                return;
                            }
                            try {
                                if (EW.this.EW(jSONObject)) {
                                    EW.this.NP(101);
                                    return;
                                } else {
                                    EW.this.EW(i + 1);
                                    return;
                                }
                            } catch (Exception unused3) {
                                return;
                            }
                        }
                        EW.this.EW(i + 1);
                    }

                    @Override // com.bytedance.sdk.component.oIF.EW.EW
                    public void EW(com.bytedance.sdk.component.oIF.NP.lc lcVar, IOException iOException) {
                        EW.this.EW(i + 1);
                    }
                });
                return;
            } catch (Throwable th) {
                th.toString();
                return;
            }
        }
        NP(102);
    }

    private String EW(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Format.DOWNLOAD_HTTPS + str + "/get_domains/v4/";
    }

    private void EW(com.bytedance.sdk.component.oIF.NP.NP np) {
        if (np == null) {
            return;
        }
        Address EW = dZO.EW().EW(this.Jjt).Zd() != null ? dZO.EW().EW(this.Jjt).Zd().EW(this.ypP) : null;
        if (EW != null && EW.hasLatitude() && EW.hasLongitude()) {
            StringBuilder sb = new StringBuilder();
            sb.append(EW.getLatitude());
            np.EW("latitude", sb.toString());
            StringBuilder sb2 = new StringBuilder();
            sb2.append(EW.getLongitude());
            np.EW("longitude", sb2.toString());
            String locality = EW.getLocality();
            if (!TextUtils.isEmpty(locality)) {
                np.EW("city", Uri.encode(locality));
            }
        }
        if (this.lc) {
            np.EW("force", "1");
        }
        try {
            np.EW("abi", Build.SUPPORTED_ABIS[0]);
        } catch (Throwable unused) {
        }
        if (dZO.EW().EW(this.Jjt).Zd() != null) {
            StringBuilder sb3 = new StringBuilder();
            sb3.append(dZO.EW().EW(this.Jjt).Zd().EW());
            np.EW("aid", sb3.toString());
            np.EW("device_platform", dZO.EW().EW(this.Jjt).Zd().lc());
            np.EW("channel", dZO.EW().EW(this.Jjt).Zd().NP());
            StringBuilder sb4 = new StringBuilder();
            sb4.append(dZO.EW().EW(this.Jjt).Zd().Zd());
            np.EW("version_code", sb4.toString());
            np.EW("custom_info_1", dZO.EW().EW(this.Jjt).Zd().oA());
        }
    }

    public static void EW(lc lcVar) {
        seu = lcVar;
    }
}
