package com.bytedance.sdk.component.NP.EW.EW.EW;

import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.Wd;
import com.bytedance.sdk.component.NP.EW.YB;
import com.bytedance.sdk.component.NP.EW.dZO;
import com.bytedance.sdk.component.NP.EW.dms;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.snaptube.plugin.HostConfigType;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
/* loaded from: classes.dex */
public class NP implements com.bytedance.sdk.component.NP.EW.NP {
    dms EW;
    com.bytedance.sdk.component.NP.EW.Zd NP;
    private AtomicBoolean lc = new AtomicBoolean(false);

    public NP(dms dmsVar, com.bytedance.sdk.component.NP.EW.Zd zd) {
        this.EW = dmsVar;
        this.NP = zd;
    }

    private boolean oA() {
        if (this.EW.Zd() == null) {
            return false;
        }
        return this.EW.Zd().containsKey("Content-Type");
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP
    public dms EW() {
        return this.EW;
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP
    public Jjt NP() throws IOException {
        List<com.bytedance.sdk.component.NP.EW.dZO> list;
        com.bytedance.sdk.component.lc.EW.EW ew;
        dms dmsVar = this.EW;
        if (dmsVar != null && (ew = dmsVar.NP) != null) {
            if (ew.Wd() == 0) {
                this.EW.NP.Jjt();
            }
            this.EW.NP.EW();
        }
        this.NP.lc().remove(this);
        this.NP.Zd().add(this);
        com.bytedance.sdk.component.NP.EW.Zd zd = this.NP;
        if ((zd instanceof oA) && (zd.lc().size() + this.NP.Zd().size() > this.NP.EW() || this.lc.get())) {
            this.NP.Zd().remove(this);
            return new oIF(oIF.EW, "Maximum number of requests exceeded", this.EW);
        }
        try {
            YB yb = this.EW.EW;
            if (yb != null && (list = yb.EW) != null && list.size() > 0) {
                ArrayList arrayList = new ArrayList(this.EW.EW.EW);
                arrayList.add(new com.bytedance.sdk.component.NP.EW.dZO() { // from class: com.bytedance.sdk.component.NP.EW.EW.EW.NP.1
                    @Override // com.bytedance.sdk.component.NP.EW.dZO
                    public Jjt EW(dZO.EW ew2) throws IOException {
                        return NP.this.EW(ew2.EW());
                    }
                });
                return ((com.bytedance.sdk.component.NP.EW.dZO) arrayList.get(0)).EW(new lc(arrayList, this.EW));
            }
            return EW(this.EW);
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    /* renamed from: Zd */
    public com.bytedance.sdk.component.NP.EW.NP clone() {
        return new NP(this.EW, this.NP);
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP
    public void lc() {
        this.lc.set(true);
    }

    private boolean EW(Wd wd) {
        dms dmsVar;
        byte[] bArr;
        return wd != null && (dmsVar = this.EW) != null && FirebasePerformance.HttpMethod.POST.equalsIgnoreCase(dmsVar.lc()) && wd.bTk == Wd.EW.BYTE_ARRAY_TYPE && (bArr = wd.oA) != null && bArr.length > 0;
    }

    public Jjt EW(dms dmsVar) throws IOException {
        HttpURLConnection httpURLConnection;
        String obj;
        int i = oIF.EW;
        try {
            try {
                httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(dmsVar.NP().EW().toString()).openConnection()));
                try {
                    if (dmsVar.Zd() != null && dmsVar.Zd().size() > 0) {
                        for (Map.Entry<String, List<String>> entry : dmsVar.Zd().entrySet()) {
                            String key = entry.getKey();
                            for (String str : entry.getValue()) {
                                if ("_disable_retry".equals(key) && "1".equals(str)) {
                                    EW(httpURLConnection);
                                } else {
                                    httpURLConnection.addRequestProperty(key, str);
                                }
                            }
                        }
                    }
                    YB yb = dmsVar.EW;
                    if (yb != null) {
                        TimeUnit timeUnit = yb.lc;
                        if (timeUnit != null) {
                            httpURLConnection.setConnectTimeout((int) timeUnit.toMillis(yb.NP));
                        }
                        YB yb2 = dmsVar.EW;
                        if (yb2.lc != null) {
                            httpURLConnection.setReadTimeout((int) yb2.oA.toMillis(yb2.Zd));
                        }
                    }
                    if (dmsVar.dZO() == null) {
                        httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.GET);
                    } else {
                        if (!oA() && dmsVar.dZO().lc != null) {
                            httpURLConnection.addRequestProperty("Content-Type", dmsVar.dZO().lc.EW());
                        }
                        httpURLConnection.setRequestMethod(dmsVar.lc());
                        if (FirebasePerformance.HttpMethod.POST.equalsIgnoreCase(dmsVar.lc())) {
                            OutputStream outputStream = httpURLConnection.getOutputStream();
                            if (EW(dmsVar.dZO())) {
                                outputStream.write(dmsVar.dZO().oA);
                            } else if (NP(dmsVar.dZO())) {
                                outputStream.write(dmsVar.dZO().Zd.getBytes());
                            }
                            outputStream.flush();
                            outputStream.close();
                        }
                    }
                    com.bytedance.sdk.component.lc.EW.EW ew = dmsVar.NP;
                    if (ew != null) {
                        ew.NP();
                    }
                    httpURLConnection.connect();
                    com.bytedance.sdk.component.lc.EW.EW ew2 = dmsVar.NP;
                    if (ew2 != null) {
                        ew2.lc();
                    }
                    i = httpURLConnection.getResponseCode();
                    com.bytedance.sdk.component.lc.EW.EW ew3 = dmsVar.NP;
                    if (ew3 != null) {
                        ew3.oA();
                    }
                } catch (Exception e) {
                    obj = httpURLConnection.getErrorStream().toString();
                    this.NP.Zd().remove(this);
                    return new oIF(i, obj, dmsVar);
                }
            } catch (Exception e2) {
                httpURLConnection = null;
            }
            if (this.lc.get()) {
                httpURLConnection.disconnect();
                this.NP.Zd().remove(this);
                obj = "internal error";
                return new oIF(i, obj, dmsVar);
            }
            oIF oif = new oIF(httpURLConnection, dmsVar);
            this.NP.Zd().remove(this);
            return oif;
        } catch (Throwable th) {
            this.NP.Zd().remove(this);
            throw th;
        }
    }

    private boolean NP(Wd wd) {
        dms dmsVar;
        return (wd == null || (dmsVar = this.EW) == null || !FirebasePerformance.HttpMethod.POST.equalsIgnoreCase(dmsVar.lc()) || wd.bTk != Wd.EW.STRING_TYPE || TextUtils.isEmpty(wd.Zd)) ? false : true;
    }

    private static void EW(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField(HostConfigType.CLIENT);
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", Boolean.TYPE).invoke(obj2, Boolean.FALSE);
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.NP
    public void EW(final com.bytedance.sdk.component.NP.EW.lc lcVar) {
        com.bytedance.sdk.component.lc.EW.EW ew;
        dms dmsVar = this.EW;
        if (dmsVar != null && (ew = dmsVar.NP) != null) {
            ew.Jjt();
        }
        this.NP.NP().submit(new com.bytedance.sdk.component.dZO.lc.NP(this.EW.oIF(), this.EW.bTk()) { // from class: com.bytedance.sdk.component.NP.EW.EW.EW.NP.2
            @Override // java.lang.Runnable
            public void run() {
                try {
                    Jjt NP = NP.this.NP();
                    if (NP == null) {
                        lcVar.EW(NP.this, new IOException("response is null"));
                    } else {
                        lcVar.EW(NP.this, NP);
                    }
                } catch (IOException e) {
                    lcVar.EW(NP.this, e);
                }
            }
        });
    }
}
