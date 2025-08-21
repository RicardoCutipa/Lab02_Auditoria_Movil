package o;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfHttpClient;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.DownloadConstants;
import java.net.URI;
import java.net.URISyntaxException;
import org.apache.http.Header;
import org.apache.http.HttpResponse;
import org.apache.http.client.methods.HttpGet;
/* loaded from: classes4.dex */
public abstract class r73 {
    public static String a(String str) {
        Context appContext = GlobalConfig.getAppContext();
        Uri.Builder buildUpon = Uri.parse(str).buildUpon();
        buildUpon.appendQueryParameter("v", vv7.Q(appContext));
        buildUpon.appendQueryParameter("vc", String.valueOf(vv7.P(appContext)));
        return buildUpon.toString();
    }

    public static HttpResponse b(ih ihVar, String str) {
        if (!TextUtils.isEmpty(str)) {
            HttpResponse execute = FirebasePerfHttpClient.execute(ihVar, new HttpGet(a(str)));
            if (execute == null) {
                return null;
            }
            int statusCode = execute.getStatusLine().getStatusCode();
            while (true) {
                if (statusCode != 301 && statusCode != 302 && statusCode != 303 && statusCode != 307) {
                    if (statusCode == 200) {
                        return execute;
                    }
                    throw new IllegalStateException("Get unexpect response code:" + statusCode);
                }
                String f = f(execute, str);
                if (!TextUtils.isEmpty(f)) {
                    execute = FirebasePerfHttpClient.execute(ihVar, new HttpGet(f));
                    if (execute == null) {
                        return null;
                    }
                    statusCode = execute.getStatusLine().getStatusCode();
                }
            }
        } else {
            throw new IllegalStateException("url can't be null");
        }
    }

    public static String c(String str) {
        ih f = ih.f(DownloadConstants.b, GlobalConfig.getAppContext());
        try {
            return jd3.i(b(f, str).getEntity().getContent(), "utf-8");
        } finally {
            f.e();
        }
    }

    public static HttpResponse d(String str) {
        ih f = ih.f(DownloadConstants.b, GlobalConfig.getAppContext());
        try {
            return b(f, str);
        } finally {
            f.e();
        }
    }

    public static String e() {
        return "Mozilla/5.0 (Linux; Android " + Build.VERSION.RELEASE + "; " + Build.MODEL + "; Wandoujia " + vv7.y() + ") AppleWebKit/535.19 (KHTML, like Gecko) Chrome/18.0.1025.133 Mobile Safari/535.19";
    }

    public static String f(HttpResponse httpResponse, String str) {
        Header firstHeader = httpResponse.getFirstHeader("Location");
        if (firstHeader == null) {
            return null;
        }
        try {
            return new URI(str).resolve(new URI(firstHeader.getValue())).toString();
        } catch (URISyntaxException e) {
            e.printStackTrace();
            return null;
        }
    }
}
