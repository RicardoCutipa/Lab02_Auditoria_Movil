package o;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import android.provider.Settings;
import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import java.net.URI;
import org.apache.http.HttpHost;
/* loaded from: classes4.dex */
public final class c76 {
    public static HttpHost a;

    public static final String a() {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getMethod(QuickDownloadConfigProvider.METHOD_GET, String.class).invoke(cls, "net.gprs.http-proxy");
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (str == null) {
            return null;
        }
        return Uri.parse(str).getHost();
    }

    public static final int b() {
        String str;
        try {
            Class<?> cls = Class.forName("android.os.SystemProperties");
            str = (String) cls.getMethod(QuickDownloadConfigProvider.METHOD_GET, String.class).invoke(cls, "net.gprs.http-proxy");
        } catch (Exception e) {
            e.printStackTrace();
            str = null;
        }
        if (str != null) {
            return Uri.parse(str).getPort();
        }
        return -1;
    }

    public static final String c(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "http_proxy");
        if (string != null) {
            int indexOf = string.indexOf(58);
            if (indexOf == -1) {
                return null;
            }
            return string.substring(0, indexOf);
        }
        return a();
    }

    public static final int d(Context context) {
        String string = Settings.Secure.getString(context.getContentResolver(), "http_proxy");
        if (string != null) {
            int indexOf = string.indexOf(58);
            if (indexOf == -1) {
                return -1;
            }
            return lc5.c(string.substring(indexOf + 1));
        }
        return b();
    }

    public static final HttpHost e(Context context, String str) {
        String c;
        HttpHost httpHost = a;
        if (httpHost != null) {
            return httpHost;
        }
        if (!f(str) && !g(context) && (c = c(context)) != null) {
            return new HttpHost(c, d(context), "http");
        }
        return null;
    }

    public static final boolean f(String str) {
        if (str == null) {
            return false;
        }
        try {
            String host = URI.create(str).getHost();
            if (host != null) {
                if (!host.equalsIgnoreCase("localhost") && !host.equals("127.0.0.1")) {
                    if (host.equals("[::1]")) {
                        return true;
                    }
                } else {
                    return true;
                }
            }
        } catch (IllegalArgumentException unused) {
        }
        return false;
    }

    public static final boolean g(Context context) {
        ConnectivityManager connectivityManager;
        NetworkInfo activeNetworkInfo;
        if (context == null || (connectivityManager = (ConnectivityManager) context.getApplicationContext().getSystemService("connectivity")) == null || (activeNetworkInfo = connectivityManager.getActiveNetworkInfo()) == null || activeNetworkInfo.getType() != 1) {
            return false;
        }
        return true;
    }
}
