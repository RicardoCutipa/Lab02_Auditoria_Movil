package com.bytedance.adsdk.NP.Zd;

import com.bytedance.component.sdk.annotation.RestrictTo;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
@RestrictTo({RestrictTo.Scope.LIBRARY})
/* loaded from: classes.dex */
public class EW implements Zd {
    private final HttpURLConnection EW;

    public EW(HttpURLConnection httpURLConnection) {
        this.EW = httpURLConnection;
    }

    @Override // com.bytedance.adsdk.NP.Zd.Zd
    public boolean EW() {
        try {
            return this.EW.getResponseCode() / 100 == 2;
        } catch (IOException unused) {
            return false;
        }
    }

    @Override // com.bytedance.adsdk.NP.Zd.Zd
    public InputStream NP() throws IOException {
        return this.EW.getInputStream();
    }

    @Override // com.bytedance.adsdk.NP.Zd.Zd
    public String Zd() {
        try {
            if (EW()) {
                return null;
            }
            return "Unable to fetch " + this.EW.getURL() + ". Failed with " + this.EW.getResponseCode() + "\n" + EW(this.EW);
        } catch (IOException e) {
            return e.getMessage();
        }
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.EW.disconnect();
    }

    @Override // com.bytedance.adsdk.NP.Zd.Zd
    public String lc() {
        return this.EW.getContentType();
    }

    private String EW(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb = new StringBuilder();
        while (true) {
            try {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    sb.append(readLine);
                    sb.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } catch (Throwable th) {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
                throw th;
            }
        }
        bufferedReader.close();
        return sb.toString();
    }
}
