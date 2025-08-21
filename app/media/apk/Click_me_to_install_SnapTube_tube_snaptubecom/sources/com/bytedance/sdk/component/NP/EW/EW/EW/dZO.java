package com.bytedance.sdk.component.NP.EW.EW.EW;

import com.bytedance.sdk.component.NP.EW.Mw;
import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
/* loaded from: classes.dex */
public class dZO extends Mw {
    HttpURLConnection EW;
    InputStream NP;

    public dZO(HttpURLConnection httpURLConnection) throws IOException {
        this.EW = httpURLConnection;
        this.NP = new bTk(httpURLConnection.getInputStream(), httpURLConnection);
    }

    @Override // com.bytedance.sdk.component.NP.EW.Mw
    public long EW() {
        try {
            return this.EW.getContentLength();
        } catch (Exception unused) {
            return 0L;
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.Mw
    public String NP() {
        try {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.NP));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    stringBuffer.append(readLine + "\n");
                } else {
                    String stringBuffer2 = stringBuffer.toString();
                    close();
                    return stringBuffer2;
                }
            }
        } catch (Exception unused) {
            return "";
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.Mw
    public byte[] Zd() {
        try {
            byte[] bArr = new byte[1024];
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            while (true) {
                int read = this.NP.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    return byteArrayOutputStream.toByteArray();
                }
            }
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.Mw, java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        try {
            this.NP.close();
            this.EW.disconnect();
        } catch (Exception unused) {
        }
    }

    @Override // com.bytedance.sdk.component.NP.EW.Mw
    public InputStream lc() {
        return this.NP;
    }

    @Override // com.bytedance.sdk.component.NP.EW.Mw
    public com.bytedance.sdk.component.NP.EW.seu oA() {
        if (this.EW.getContentType() != null) {
            return com.bytedance.sdk.component.NP.EW.seu.EW(this.EW.getContentType());
        }
        return null;
    }

    public dZO(HttpURLConnection httpURLConnection, InputStream inputStream) {
        this.EW = httpURLConnection;
        this.NP = new bTk(inputStream, httpURLConnection);
    }
}
