package com.bytedance.sdk.component.NP.EW.EW.EW;

import android.text.TextUtils;
import com.bytedance.sdk.component.NP.EW.AJB;
import com.bytedance.sdk.component.NP.EW.Jjt;
import com.bytedance.sdk.component.NP.EW.Mw;
import com.bytedance.sdk.component.NP.EW.dms;
import com.bytedance.sdk.component.utils.ypP;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
/* loaded from: classes.dex */
public class oIF extends Jjt {
    public static int EW = -1;
    HttpURLConnection NP;
    int Zd;
    dms lc;
    String oA;

    public oIF(HttpURLConnection httpURLConnection, dms dmsVar) {
        this.Zd = EW;
        this.NP = httpURLConnection;
        this.lc = dmsVar;
    }

    public dms AJB() {
        return this.lc;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public long EW() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public long NP() {
        return 0L;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public boolean Zd() {
        if (lc() >= 200 && lc() < 300) {
            return true;
        }
        return false;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public Mw bTk() {
        dZO dzo;
        com.bytedance.sdk.component.lc.EW.EW ew;
        com.bytedance.sdk.component.lc.EW.EW ew2;
        dms dmsVar = this.lc;
        if (dmsVar != null && (ew2 = dmsVar.NP) != null) {
            ew2.YB();
        }
        try {
            try {
                dzo = new dZO(this.NP);
            } catch (Exception unused) {
                HttpURLConnection httpURLConnection = this.NP;
                dzo = new dZO(httpURLConnection, httpURLConnection.getErrorStream());
            }
        } catch (Throwable th) {
            ypP.NP(th.getMessage());
            dzo = null;
        }
        dms dmsVar2 = this.lc;
        if (dmsVar2 != null && (ew = dmsVar2.NP) != null) {
            ew.dms();
        }
        return dzo;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            bTk().close();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public com.bytedance.sdk.component.NP.EW.ypP dZO() {
        return com.bytedance.sdk.component.NP.EW.ypP.HTTP_1_1;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public int lc() {
        try {
            return this.NP.getResponseCode();
        } catch (Exception unused) {
            return this.Zd;
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public String oA() throws IOException {
        if (!TextUtils.isEmpty(this.oA)) {
            return this.oA;
        }
        return this.NP.getResponseMessage();
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public com.bytedance.sdk.component.NP.EW.bTk oIF() {
        if (this.NP == null) {
            return new com.bytedance.sdk.component.NP.EW.bTk(new String[0]);
        }
        ArrayList arrayList = new ArrayList();
        for (Map.Entry<String, List<String>> entry : this.NP.getHeaderFields().entrySet()) {
            for (String str : entry.getValue()) {
                if (!"Content-Range".equalsIgnoreCase(entry.getKey()) || lc() != 206) {
                    arrayList.add(entry.getKey());
                    arrayList.add(str);
                }
            }
        }
        return new com.bytedance.sdk.component.NP.EW.bTk((String[]) arrayList.toArray(new String[arrayList.size()]));
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public AJB seu() {
        if (AJB() != null && AJB().NP != null) {
            return new AJB(AJB().NP);
        }
        return null;
    }

    public String toString() {
        return "";
    }

    public String EW(String str) {
        HttpURLConnection httpURLConnection = this.NP;
        if (httpURLConnection == null) {
            return "";
        }
        return httpURLConnection.getHeaderField(str);
    }

    public oIF(int i, String str, dms dmsVar) {
        this.oA = str;
        this.lc = dmsVar;
        this.Zd = i;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Jjt
    public String EW(String str, String str2) {
        return !TextUtils.isEmpty(EW(str)) ? EW(str) : str2;
    }
}
