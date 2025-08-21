package com.bytedance.sdk.component.oIF.lc;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.dms;
import java.net.InetAddress;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes.dex */
public class bTk {
    private boolean Zd;
    private oA dZO;
    private int du;
    private EW lc;
    private NP oA;
    private Context oIF;
    private long NP = 0;
    private boolean bTk = false;
    private int seu = 0;
    private long AJB = 19700101000L;
    private int YB = 0;
    private HashMap<String, Integer> ypP = new HashMap<>();
    private HashMap<String, Integer> dms = new HashMap<>();
    private int Wd = 0;
    private HashMap<String, Integer> Jjt = new HashMap<>();
    private HashMap<String, Integer> Mw = new HashMap<>();
    private boolean PS = true;
    private Map<String, Integer> UtC = new HashMap();
    Handler EW = new Handler(Looper.getMainLooper()) { // from class: com.bytedance.sdk.component.oIF.lc.bTk.1
        @Override // android.os.Handler
        public void handleMessage(Message message) {
            boolean z;
            if (message.what == 10000) {
                if (message.arg1 == 0) {
                    z = false;
                } else {
                    z = true;
                }
                bTk.this.NP(z);
            }
        }
    };

    private bTk() {
    }

    private void AJB() {
        this.YB = 0;
        this.ypP.clear();
        this.dms.clear();
        this.Wd = 0;
        this.Jjt.clear();
        this.Mw.clear();
    }

    private boolean EW(int i) {
        return i >= 200 && i < 400;
    }

    private void seu() {
        SharedPreferences sharedPreferences = this.oIF.getSharedPreferences(EW(), 0);
        this.seu = sharedPreferences.getInt("tnc_probe_cmd", 0);
        this.AJB = sharedPreferences.getLong("tnc_probe_version", 19700101000L);
    }

    public EW NP() {
        return this.lc;
    }

    public NP Zd() {
        return this.oA;
    }

    public Zd bTk() {
        oA oAVar = this.dZO;
        if (oAVar != null) {
            return oAVar.lc();
        }
        return null;
    }

    public oA dZO() {
        return this.dZO;
    }

    public boolean lc() {
        return this.Zd;
    }

    public void oA() {
        this.UtC.clear();
    }

    public Map<String, String> oIF() {
        Zd bTk = bTk();
        if (bTk != null) {
            return bTk.Zd;
        }
        return null;
    }

    private void NP(String str) {
        Map<String, String> oIF;
        if (TextUtils.isEmpty(str) || (oIF = oIF()) == null || !oIF.containsValue(str)) {
            return;
        }
        if (this.UtC.get(str) == null) {
            this.UtC.put(str, 1);
        } else {
            this.UtC.put(str, Integer.valueOf(this.UtC.get(str).intValue() + 1));
        }
    }

    private boolean Zd(String str) {
        Map<String, String> oIF = oIF();
        if (oIF == null) {
            return false;
        }
        String str2 = oIF.get(str);
        return (TextUtils.isEmpty(str2) || this.UtC.get(str2) == null || this.UtC.get(str2).intValue() < 3) ? false : true;
    }

    private void lc(String str) {
        if (!TextUtils.isEmpty(str) && this.UtC.containsKey(str)) {
            this.UtC.put(str, 0);
        }
    }

    public String EW() {
        return "ttnet_tnc_config" + this.du;
    }

    public void EW(boolean z) {
        this.Zd = z;
    }

    public void EW(NP np) {
        this.oA = np;
    }

    public synchronized void EW(Context context, boolean z) {
        try {
            if (!this.bTk) {
                this.oIF = context;
                this.PS = z;
                this.dZO = new oA(context, z, this.du);
                if (z) {
                    seu();
                }
                this.lc = dZO.EW().EW(this.du, this.oIF);
                this.bTk = true;
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void NP(boolean z) {
        Zd bTk = bTk();
        if (bTk == null) {
            return;
        }
        long elapsedRealtime = SystemClock.elapsedRealtime();
        if (z || this.NP + (bTk.YB * 1000) <= elapsedRealtime) {
            this.NP = elapsedRealtime;
            dZO.EW().EW(this.du, this.oIF).lc();
        }
    }

    private boolean NP(int i) {
        if (i < 100 || i >= 1000) {
            return true;
        }
        Zd bTk = bTk();
        return (bTk == null || TextUtils.isEmpty(bTk.dms) || !bTk.dms.contains(String.valueOf(i))) ? false : true;
    }

    public String EW(String str) {
        String str2;
        Map<String, String> oIF;
        if (TextUtils.isEmpty(str) || str.contains("/network/get_network") || str.contains("/get_domains/v4") || str.contains("/ies/speed")) {
            return str;
        }
        String str3 = null;
        try {
            URL url = new URL(str);
            str2 = url.getProtocol();
            try {
                str3 = url.getHost();
            } catch (Throwable unused) {
            }
        } catch (Throwable unused2) {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        if ((!"http".equals(str2) && !"https".equals(str2)) || TextUtils.isEmpty(str3) || Zd(str3) || (oIF = oIF()) == null || !oIF.containsKey(str3)) {
            return str;
        }
        String str4 = oIF.get(str3);
        if (TextUtils.isEmpty(str4)) {
            return str;
        }
        String str5 = str2 + "://" + str3;
        return str.startsWith(str5) ? str.replaceFirst(str5, str2 + "://" + str4) : str;
    }

    public bTk(int i) {
        this.du = i;
    }

    public synchronized void EW(dms dmsVar, Jjt jjt) {
        URL url;
        if (dmsVar == null || jjt == null) {
            return;
        }
        if (this.PS) {
            if (com.bytedance.sdk.component.oIF.Zd.oA.EW(this.oIF)) {
                try {
                    url = dmsVar.NP().EW();
                } catch (Exception unused) {
                    url = null;
                }
                if (url == null) {
                    return;
                }
                String protocol = url.getProtocol();
                String host = url.getHost();
                String path = url.getPath();
                String EW = EW(dmsVar);
                int lc = jjt.lc();
                if ("http".equals(protocol) || "https".equals(protocol)) {
                    if (TextUtils.isEmpty(EW)) {
                        return;
                    }
                    Zd bTk = bTk();
                    if (bTk != null && bTk.NP) {
                        EW(jjt, host);
                    }
                    if (bTk == null) {
                        return;
                    }
                    this.ypP.size();
                    this.dms.size();
                    this.Jjt.size();
                    this.Mw.size();
                    if (lc > 0) {
                        if (EW(lc)) {
                            if (this.YB > 0 || this.Wd > 0) {
                                AJB();
                            }
                            lc(host);
                        } else if (!NP(lc)) {
                            this.Wd++;
                            this.Jjt.put(path, 0);
                            this.Mw.put(EW, 0);
                            if (this.Wd >= bTk.dZO && this.Jjt.size() >= bTk.seu && this.Mw.size() >= bTk.AJB) {
                                EW(false, 0L);
                                AJB();
                            }
                            NP(host);
                        }
                    }
                }
            }
        }
    }

    private String EW(dms dmsVar) {
        if (dmsVar == null || dmsVar.NP() == null) {
            return "";
        }
        if (dmsVar.NP().EW() != null) {
            try {
            } catch (Exception unused) {
                return "";
            }
        }
        return InetAddress.getByName(dmsVar.NP().EW().getHost()).getHostAddress();
    }

    public synchronized void EW(dms dmsVar, Exception exc) {
        URL url;
        if (dmsVar != null) {
            if (dmsVar.NP() != null && exc != null) {
                if (this.PS) {
                    if (com.bytedance.sdk.component.oIF.Zd.oA.EW(this.oIF)) {
                        try {
                            url = dmsVar.NP().EW();
                        } catch (Exception unused) {
                            url = null;
                        }
                        if (url == null) {
                            return;
                        }
                        String protocol = url.getProtocol();
                        String host = url.getHost();
                        String path = url.getPath();
                        String EW = EW(dmsVar);
                        if ("http".equals(protocol) || "https".equals(protocol)) {
                            Zd bTk = bTk();
                            if (bTk == null) {
                                return;
                            }
                            this.ypP.size();
                            this.dms.size();
                            this.Jjt.size();
                            this.Mw.size();
                            this.YB++;
                            this.ypP.put(path, 0);
                            this.dms.put(EW, 0);
                            if (this.YB >= bTk.oA && this.ypP.size() >= bTk.bTk && this.dms.size() >= bTk.oIF) {
                                EW(false, 0L);
                                AJB();
                            }
                            NP(host);
                        }
                    }
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x003f A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0040  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private void EW(com.bytedance.sdk.component.NP.EW.Jjt r9, java.lang.String r10) {
        /*
            r8 = this;
            if (r9 != 0) goto L3
            return
        L3:
            boolean r10 = r8.PS
            if (r10 != 0) goto L8
            return
        L8:
            java.lang.String r10 = "tnc-cmd"
            r0 = 0
            java.lang.String r9 = r9.EW(r10, r0)
            boolean r10 = android.text.TextUtils.isEmpty(r9)
            if (r10 == 0) goto L16
            return
        L16:
            java.lang.String r10 = "@"
            java.lang.String[] r9 = r9.split(r10)
            if (r9 == 0) goto L87
            int r10 = r9.length
            r0 = 2
            if (r10 == r0) goto L23
            goto L87
        L23:
            r10 = 1
            r0 = 0
            r2 = 0
            r3 = r9[r2]     // Catch: java.lang.Throwable -> L36
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Throwable -> L36
            r9 = r9[r10]     // Catch: java.lang.Throwable -> L34
            long r4 = java.lang.Long.parseLong(r9)     // Catch: java.lang.Throwable -> L34
            goto L39
        L34:
            goto L38
        L36:
            r3 = 0
        L38:
            r4 = r0
        L39:
            long r6 = r8.AJB
            int r9 = (r4 > r6 ? 1 : (r4 == r6 ? 0 : -1))
            if (r9 > 0) goto L40
            return
        L40:
            r8.seu = r3
            r8.AJB = r4
            android.content.Context r9 = r8.oIF
            java.lang.String r6 = r8.EW()
            android.content.SharedPreferences r9 = r9.getSharedPreferences(r6, r2)
            android.content.SharedPreferences$Editor r9 = r9.edit()
            java.lang.String r2 = "tnc_probe_cmd"
            android.content.SharedPreferences$Editor r9 = r9.putInt(r2, r3)
            java.lang.String r2 = "tnc_probe_version"
            android.content.SharedPreferences$Editor r9 = r9.putLong(r2, r4)
            r9.apply()
            int r9 = r8.seu
            r2 = 10000(0x2710, float:1.4013E-41)
            if (r9 != r2) goto L87
            com.bytedance.sdk.component.oIF.lc.Zd r9 = r8.bTk()
            if (r9 != 0) goto L6e
            return
        L6e:
            java.util.Random r2 = new java.util.Random
            long r3 = java.lang.System.currentTimeMillis()
            r2.<init>(r3)
            int r9 = r9.ypP
            if (r9 <= 0) goto L84
            int r9 = r2.nextInt(r9)
            long r0 = (long) r9
            r2 = 1000(0x3e8, double:4.94E-321)
            long r0 = r0 * r2
        L84:
            r8.EW(r10, r0)
        L87:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.oIF.lc.bTk.EW(com.bytedance.sdk.component.NP.EW.Jjt, java.lang.String):void");
    }

    private void EW(boolean z, long j) {
        if (this.EW.hasMessages(10000)) {
            return;
        }
        Message obtainMessage = this.EW.obtainMessage();
        obtainMessage.what = 10000;
        obtainMessage.arg1 = z ? 1 : 0;
        if (j > 0) {
            this.EW.sendMessageDelayed(obtainMessage, j);
        } else {
            this.EW.sendMessage(obtainMessage);
        }
    }
}
