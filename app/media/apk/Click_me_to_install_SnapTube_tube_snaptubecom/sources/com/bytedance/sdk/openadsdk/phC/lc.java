package com.bytedance.sdk.openadsdk.phC;

import android.text.TextUtils;
import android.util.Log;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class lc {
    private NP NP;
    private EW Zd;
    private Zd lc;
    private final String EW = "StrategyCenter";
    private int oA = 0;
    private Runnable bTk = new Runnable() { // from class: com.bytedance.sdk.openadsdk.phC.lc.2
        @Override // java.lang.Runnable
        public void run() {
            lc.this.NP();
        }
    };

    public lc(Zd zd) {
        this.NP = null;
        oA oAVar = new oA(zd);
        this.lc = oAVar;
        String lc = oAVar.lc();
        if (!TextUtils.isEmpty(lc) && !lc.startsWith("pag")) {
            lc = "pag_".concat(lc);
        }
        this.NP = new NP(this.lc.NP(), lc);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP() {
        Zd zd = this.lc;
        if (zd == null || zd.oA() == null || this.lc.bTk() == null) {
            return;
        }
        this.lc.EW().execute(new Runnable() { // from class: com.bytedance.sdk.openadsdk.phC.lc.1
            @Override // java.lang.Runnable
            public void run() {
                String message;
                OutputStream outputStream;
                lc.this.oA++;
                try {
                    if (lc.this.Zd != null) {
                        lc.this.Zd.EW();
                    }
                    HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(lc.this.lc.oA()).openConnection()));
                    if (lc.this.lc.oIF() != null && lc.this.lc.oIF().size() > 0) {
                        for (Map.Entry<String, String> entry : lc.this.lc.oIF().entrySet()) {
                            httpURLConnection.addRequestProperty(entry.getKey(), entry.getValue());
                        }
                    }
                    httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.POST);
                    httpURLConnection.setRequestProperty("Content-Type", "application/json");
                    try {
                        outputStream = httpURLConnection.getOutputStream();
                        try {
                            outputStream.write(lc.this.lc.bTk().toString().getBytes());
                            outputStream.close();
                            int responseCode = httpURLConnection.getResponseCode();
                            Log.i("StrategyCenter", "executing strategy fetch");
                            if (responseCode == 200) {
                                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getInputStream()));
                                StringBuffer stringBuffer = new StringBuffer();
                                while (true) {
                                    String readLine = bufferedReader.readLine();
                                    if (readLine == null) {
                                        break;
                                    }
                                    stringBuffer.append(readLine);
                                }
                                bufferedReader.close();
                                JSONObject EW = lc.this.lc.EW(new JSONObject(stringBuffer.toString()));
                                lc.this.NP.EW();
                                lc.this.NP.EW(EW);
                                if (lc.this.Zd != null) {
                                    lc.this.Zd.NP();
                                }
                            } else if (lc.this.Zd != null) {
                                lc.this.Zd.EW(responseCode, httpURLConnection.getResponseMessage());
                            }
                        } catch (Throwable th) {
                            th = th;
                            if (outputStream != null) {
                                outputStream.close();
                            }
                            throw th;
                        }
                    } catch (Throwable th2) {
                        th = th2;
                        outputStream = null;
                    }
                } catch (Throwable th3) {
                    if (th3.getMessage() == null) {
                        message = "error ";
                    } else {
                        message = th3.getMessage();
                    }
                    Log.e("StrategyCenter", message);
                    if (lc.this.Zd != null) {
                        lc.this.Zd.EW(-1, th3.getMessage());
                    }
                }
                lc.this.NP.EW("local_last_update_time", System.currentTimeMillis());
                lc.this.EW();
            }
        });
    }

    public void EW(EW ew) {
        this.Zd = ew;
    }

    public void EW() {
        if (this.lc != null) {
            int i = 3600000;
            int EW = this.NP.EW("req_interval", 3600000);
            long j = 0;
            long NP = this.NP.NP("local_last_update_time", 0L);
            if (EW >= 600000 && EW <= 86400000) {
                i = EW;
            }
            long currentTimeMillis = System.currentTimeMillis() - NP;
            Log.i("StrategyCenter", "before  realInterval=".concat(String.valueOf(currentTimeMillis)));
            if (currentTimeMillis >= 0) {
                long j2 = i;
                if (currentTimeMillis <= j2) {
                    j = j2 - currentTimeMillis;
                }
            }
            Log.i("StrategyCenter", "after  realInterval=".concat(String.valueOf(j)));
            this.lc.Zd().removeCallbacks(this.bTk);
            if (this.oA > 24) {
                return;
            }
            this.lc.Zd().postDelayed(this.bTk, j);
        }
    }

    public int EW(String str, int i) {
        NP np = this.NP;
        return np == null ? i : np.EW(str, i);
    }

    public String EW(String str, String str2) {
        NP np = this.NP;
        return np == null ? str2 : np.EW(str, str2);
    }

    public boolean EW(String str, boolean z) {
        NP np = this.NP;
        return np == null ? z : np.EW(str, z);
    }
}
