package o;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.CookieManager;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfUrlConnection;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.search.HttpGetRequest;
import com.snaptube.search.http.HttpProfile;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Date;
import java.util.Formatter;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.zip.GZIPInputStream;
/* loaded from: classes4.dex */
public class q63 {
    public static final Pattern a = Pattern.compile("(?i)\\bcharset=\\s*\"?([^\\s;\"]*)");

    public static void a(HttpURLConnection httpURLConnection, String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        httpURLConnection.setRequestProperty("Content-Type", "application/json");
        httpURLConnection.setRequestProperty(HttpHeader.KEY_ACCEPT, "application/json");
        httpURLConnection.setDoOutput(true);
        try {
            OutputStream outputStream = httpURLConnection.getOutputStream();
            byte[] bytes = str.getBytes(StandardCharsets.UTF_8);
            outputStream.write(bytes, 0, bytes.length);
            outputStream.flush();
            outputStream.close();
        } catch (IOException e) {
            throw new IOException("Unexpected http add post body error: " + e.getMessage(), e);
        }
    }

    public static String b() {
        long time = new Date().getTime();
        return "SAPISIDHASH " + time + "_" + i(f(), time);
    }

    public static String c(byte[] bArr) {
        Formatter formatter = new Formatter();
        int length = bArr.length;
        for (int i = 0; i < length; i++) {
            formatter.format("%02x", Byte.valueOf(bArr[i]));
        }
        String formatter2 = formatter.toString();
        formatter.close();
        return formatter2;
    }

    public static HttpGetRequest d(nv3 nv3Var, Uri.Builder builder) {
        HttpProfile g = HttpProfile.g("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/81.0.4044.92 Safari/537.36");
        HttpGetRequest.a a2 = new HttpGetRequest.a().d(builder.toString()).a(Headers.USER_AGENT, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_4) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/81.0.4044.92 Safari/537.36").a("origin", "https://www.youtube.com");
        if (g.i()) {
            a2.a(SiteExtractLog.INFO_COOKIE, CookieManager.getInstance().getCookie("https://youtube.com"));
        }
        if (HttpProfile.c() != null) {
            a2.a("authorization", b());
        }
        a2.c(nv3Var.toString());
        HttpGetRequest b = a2.b();
        g.b(b);
        return b;
    }

    public static String e(String str) {
        if (str == null) {
            return null;
        }
        Matcher matcher = a.matcher(str);
        if (matcher.find()) {
            String trim = matcher.group(1).trim();
            if (Charset.isSupported(trim)) {
                return trim;
            }
            String upperCase = trim.toUpperCase(Locale.ENGLISH);
            if (Charset.isSupported(upperCase)) {
                return upperCase;
            }
        }
        return null;
    }

    public static String f() {
        return (String) HttpProfile.j(CookieManager.getInstance().getCookie("https://youtube.com")).get("SAPISID");
    }

    public static String g(HttpGetRequest httpGetRequest, int i) {
        return h(httpGetRequest, i, false);
    }

    public static String h(HttpGetRequest httpGetRequest, int i, boolean z) {
        HttpURLConnection httpURLConnection = (HttpURLConnection) ((URLConnection) FirebasePerfUrlConnection.instrument(new URL(httpGetRequest.getUrl()).openConnection()));
        httpURLConnection.setConnectTimeout(10000);
        httpURLConnection.setReadTimeout(10000);
        for (Map.Entry<String, List<String>> entry : httpGetRequest.getHeaders().entrySet()) {
            for (String str : entry.getValue()) {
                httpURLConnection.addRequestProperty(entry.getKey(), str);
            }
        }
        if (z) {
            httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.POST);
            a(httpURLConnection, httpGetRequest.getBody());
        } else {
            httpURLConnection.setRequestMethod(FirebasePerformance.HttpMethod.GET);
        }
        try {
            httpURLConnection.connect();
            int responseCode = httpURLConnection.getResponseCode();
            if (responseCode == 200) {
                return k(httpURLConnection, i);
            }
            throw new IOException("Unexpected http status code " + responseCode);
        } finally {
            httpURLConnection.disconnect();
        }
    }

    public static String i(String str, long j) {
        return j(j + " " + str + " https://www.youtube.com");
    }

    public static String j(String str) {
        try {
            MessageDigest messageDigest = MessageDigest.getInstance("SHA-1");
            messageDigest.reset();
            messageDigest.update(str.getBytes("UTF-8"));
            return c(messageDigest.digest());
        } catch (UnsupportedEncodingException | NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    public static String k(HttpURLConnection httpURLConnection, int i) {
        InputStream inputStream;
        BufferedInputStream bufferedInputStream;
        if (i == 0) {
            return "";
        }
        BufferedInputStream bufferedInputStream2 = null;
        try {
            if (httpURLConnection.getErrorStream() == null) {
                inputStream = httpURLConnection.getInputStream();
            } else {
                inputStream = httpURLConnection.getErrorStream();
            }
        } catch (Throwable th) {
            th = th;
            inputStream = null;
        }
        try {
            String contentEncoding = httpURLConnection.getContentEncoding();
            if (contentEncoding != null && contentEncoding.equalsIgnoreCase("gzip")) {
                bufferedInputStream = new BufferedInputStream(new GZIPInputStream(inputStream));
            } else {
                bufferedInputStream = new BufferedInputStream(inputStream);
            }
            bufferedInputStream2 = bufferedInputStream;
            String e = e(httpURLConnection.getHeaderField("Content-Type"));
            if (e == null) {
                e = "UTF-8";
            }
            StringBuilder sb = new StringBuilder();
            char[] cArr = new char[1024];
            InputStreamReader inputStreamReader = new InputStreamReader(bufferedInputStream2, e);
            while (i > 0) {
                int read = inputStreamReader.read(cArr);
                if (read == -1) {
                    break;
                }
                if (read > i) {
                    read = i;
                }
                i -= read;
                sb.append(cArr, 0, read);
            }
            String sb2 = sb.toString();
            bufferedInputStream2.close();
            if (inputStream != null) {
                inputStream.close();
            }
            return sb2;
        } catch (Throwable th2) {
            th = th2;
            if (bufferedInputStream2 != null) {
                bufferedInputStream2.close();
            }
            if (inputStream != null) {
                inputStream.close();
            }
            throw th;
        }
    }
}
