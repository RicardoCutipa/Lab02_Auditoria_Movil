package o;

import android.text.TextUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.youtube.netwrok.HttpException;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.Map;
import java.util.zip.GZIPInputStream;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes4.dex */
public class s73 {
    public static InputStream a(String str, Map map, byte[] bArr) {
        try {
            HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(str).openConnection()));
            httpURLConnection.setConnectTimeout(10000);
            httpURLConnection.setReadTimeout(10000);
            httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.POST);
            httpURLConnection.setUseCaches(false);
            httpURLConnection.setDoInput(true);
            httpURLConnection.setDoOutput(true);
            if (map != null) {
                for (Map.Entry entry : map.entrySet()) {
                    httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
                }
            }
            if (bArr != null) {
                BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
                bufferedOutputStream.write(bArr);
                bufferedOutputStream.flush();
            }
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (200 == responseCode) {
                String headerField = httpURLConnection.getHeaderField(HttpConnection.CONTENT_ENCODING);
                InputStream inputStream = httpURLConnection.getInputStream();
                if (TextUtils.equals("gzip", headerField)) {
                    return new GZIPInputStream(inputStream);
                }
                return inputStream;
            }
            throw new HttpException(String.format("post failed: responseCode = %s, api = %s, url = %s, message = %s", Integer.valueOf(responseCode), "1.2", str, b(httpURLConnection)), responseCode);
        } catch (Exception e) {
            ab4.c("HttpUtils", e, "post failed: %s", str);
            throw e;
        }
    }

    public static String b(HttpURLConnection httpURLConnection) {
        InputStream inputStream = null;
        try {
            try {
                inputStream = httpURLConnection.getErrorStream();
                if (TextUtils.equals("gzip", httpURLConnection.getHeaderField(HttpConnection.CONTENT_ENCODING))) {
                    inputStream = new GZIPInputStream(inputStream);
                }
                String c = c(inputStream);
                kd3.a(inputStream);
                return c;
            } catch (Exception e) {
                ab4.b("HttpUtils", e, "read message failed");
                kd3.a(inputStream);
                return "no message";
            }
        } catch (Throwable th) {
            kd3.a(inputStream);
            throw th;
        }
    }

    public static String c(InputStream inputStream) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(inputStream, "UTF-8"));
        StringBuilder sb = new StringBuilder();
        for (String readLine = bufferedReader.readLine(); !TextUtils.isEmpty(readLine); readLine = bufferedReader.readLine()) {
            sb.append(readLine);
        }
        return sb.toString();
    }

    public static String d(String str, Map map, byte[] bArr) {
        InputStream a = a(str, map, bArr);
        try {
            try {
                return c(a);
            } catch (IOException e) {
                ab4.c("HttpUtils", e, "request failed: %s", str);
                throw e;
            }
        } finally {
            kd3.a(a);
        }
    }
}
