package o;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.snaptube.util.ProductionEnv;
import java.net.MalformedURLException;
import java.net.URL;
import java.util.Set;
/* loaded from: classes4.dex */
public class og8 {
    public static final String[] a = {"mobiuspace"};

    public static String a(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3)) {
            if (!TextUtils.isEmpty(i(str, str2))) {
                return str;
            }
            Uri.Builder buildUpon = Uri.parse(str).buildUpon();
            buildUpon.appendQueryParameter(str2, str3);
            return buildUpon.build().toString();
        }
        return str;
    }

    public static boolean b(Uri uri, Uri uri2) {
        if ((uri == null && uri2 == null) || (uri != null && uri.equals(uri2))) {
            return true;
        }
        return false;
    }

    public static String c(String str, String str2, String str3) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        if (!TextUtils.isEmpty(str2) && str.contains(str2)) {
            try {
                Uri parse = Uri.parse(str);
                Set<String> queryParameterNames = parse.getQueryParameterNames();
                Uri.Builder clearQuery = parse.buildUpon().clearQuery();
                for (String str4 : queryParameterNames) {
                    if (str2.equals(str4)) {
                        if (!TextUtils.isEmpty(str3)) {
                            clearQuery.appendQueryParameter(str4, str3);
                        }
                    } else {
                        clearQuery.appendQueryParameter(str4, parse.getQueryParameter(str4));
                    }
                }
                return clearQuery.build().toString();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        }
        return str;
    }

    public static String d(String str) {
        String lowerCase = str.toLowerCase();
        if (!lowerCase.equals("youtube") && !lowerCase.equals("youtu")) {
            if (lowerCase.equals("vimeo")) {
                return "Vimeo";
            }
            if (lowerCase.equals("funnymp4")) {
                return "Funnymp4";
            }
            if (lowerCase.equals("instagram")) {
                return "Instagram";
            }
            if (lowerCase.equals("wapking")) {
                return "Wapking";
            }
            if (lowerCase.equals("metacafe")) {
                return "Metacafe";
            }
            if (lowerCase.equals("pagalworlds")) {
                return "Pagal Worlds";
            }
            if (lowerCase.equals("songslelo")) {
                return "Songs Lelo";
            }
            if (lowerCase.equals("funnyordie")) {
                return "Funny or Die";
            }
            if (!lowerCase.equals("facebook") && !lowerCase.equals("fb")) {
                if (lowerCase.equals("metatube")) {
                    return "Metatube";
                }
                if (lowerCase.equals("liveleak")) {
                    return "LiveLeak";
                }
                if (lowerCase.equals("vine")) {
                    return "Vine";
                }
                if (lowerCase.equals("xvideos")) {
                    return "Xvideos";
                }
                if (lowerCase.equals("xnxx")) {
                    return "XNXX";
                }
                if (lowerCase.equals("redtube")) {
                    return "RedTube";
                }
                if (lowerCase.equals("tube8")) {
                    return "Tube8";
                }
                if (lowerCase.equals("beeg")) {
                    return "Beeg";
                }
                if (lowerCase.equals("voglioporno")) {
                    return "Voglioporno";
                }
                if (lowerCase.equals("youku")) {
                    return "优酷";
                }
                if (lowerCase.equals("tudou")) {
                    return "土豆";
                }
                if (lowerCase.equals("iqiyi")) {
                    return "爱奇艺";
                }
                return str;
            }
            return "Facebook";
        }
        return "YouTube";
    }

    public static long e(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String queryParameter = Uri.parse(str).getQueryParameter("Expires");
                if (!TextUtils.isEmpty(queryParameter) && queryParameter.length() == 10) {
                    return lc5.f(queryParameter, 0L);
                }
            } catch (Exception unused) {
            }
        }
        return 0L;
    }

    public static String f(String str) {
        String j = j(str);
        for (String str2 : a) {
            if (str2.equalsIgnoreCase(j)) {
                return "";
            }
        }
        return j;
    }

    public static String g(String str) {
        return h(str, null);
    }

    public static String h(String str, String str2) {
        try {
            return new URL(str).getHost();
        } catch (MalformedURLException unused) {
            return str2;
        }
    }

    public static String i(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            try {
                return Uri.parse(str).getQueryParameter(str2);
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
            }
        }
        return "";
    }

    public static String j(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String host = Uri.parse(str).getHost();
            if (TextUtils.isEmpty(host)) {
                return "";
            }
            String[] split = host.split("\\.");
            if (split.length < 2) {
                return "";
            }
            return d(split[split.length - 2]);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            return "";
        }
    }

    public static boolean k(String str) {
        if (!TextUtils.isEmpty(str) && str.endsWith("gif")) {
            return true;
        }
        return false;
    }

    public static boolean l(String str) {
        return URLUtil.isNetworkUrl(str);
    }

    public static boolean m(int i) {
        if (i >= 200 && i <= 299) {
            return true;
        }
        return false;
    }

    public static Uri n(Uri uri, String str) {
        if (!TextUtils.isEmpty(uri.toString()) && !TextUtils.isEmpty(str)) {
            Uri.Builder clearQuery = uri.buildUpon().clearQuery();
            for (String str2 : uri.getQueryParameterNames()) {
                if (!str2.equals(str)) {
                    clearQuery.appendQueryParameter(str2, uri.getQueryParameter(str2));
                }
            }
            return clearQuery.build();
        }
        return uri;
    }

    public static String o(String str, String str2) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return n(Uri.parse(str), str2).toString();
        }
        return str;
    }

    public static String p(String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
            return a(o(str, str2), str2, str3);
        }
        return str;
    }

    public static String q(String str) {
        try {
            return Uri.parse(str).getPath();
        } catch (Exception unused) {
            return "";
        }
    }
}
