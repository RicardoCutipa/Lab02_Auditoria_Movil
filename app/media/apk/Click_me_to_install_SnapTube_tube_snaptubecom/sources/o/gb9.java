package o;

import android.net.Uri;
import android.text.TextUtils;
import android.webkit.URLUtil;
import com.snaptube.dataadapter.utils.YtbUtil;
import com.snaptube.dataadapter.youtube.Constants;
import java.util.List;
import org.mozilla.javascript.ES6Iterator;
/* loaded from: classes4.dex */
public class gb9 {
    public static String a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Uri.parse(str).getQueryParameter("list");
    }

    public static String b(String str) {
        return c(str, "/playlist");
    }

    public static String c(String str, String str2) {
        if (!URLUtil.isNetworkUrl(str) || !p(str)) {
            return null;
        }
        if (!TextUtils.equals(str, "https://m.youtube.com/feed/history") && !TextUtils.equals(str, "https://m.youtube.com/my_videos")) {
            Uri parse = Uri.parse(str);
            if (TextUtils.equals(parse.getPath(), str2)) {
                String queryParameter = parse.getQueryParameter("list");
                if (!TextUtils.isEmpty(queryParameter)) {
                    return queryParameter;
                }
            }
            String fragment = parse.getFragment();
            if (!TextUtils.isEmpty(fragment)) {
                Uri parse2 = Uri.parse(fragment);
                if (TextUtils.equals(parse2.getPath(), str2)) {
                    String queryParameter2 = parse2.getQueryParameter("list");
                    if (!TextUtils.isEmpty(queryParameter2)) {
                        return queryParameter2;
                    }
                }
            }
            return null;
        }
        return str;
    }

    public static String d(String str, String str2) {
        try {
            return Uri.parse(str).getQueryParameter(str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String e(String str) {
        return c(str, "/watch");
    }

    public static String f(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return r(Uri.parse(str));
    }

    public static boolean g(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(str2)) {
                if (str.endsWith("." + str2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean h(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return g(q(str), Constants.MUSIC_HOST);
    }

    public static boolean i(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        if (g(parse.getHost(), YtbUtil.YOUTUBE_COM)) {
            List<String> pathSegments = parse.getPathSegments();
            if (pathSegments.size() > 0) {
                return "shorts".equals(pathSegments.get(0));
            }
        }
        return false;
    }

    public static boolean j(String str) {
        if (b(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean k(String str) {
        return !TextUtils.isEmpty(f(str));
    }

    public static boolean l(String str) {
        String b = b(str);
        if (b != null && !URLUtil.isNetworkUrl(b)) {
            return true;
        }
        return false;
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(c(str, "/channel"))) {
            return true;
        }
        String path = Uri.parse(str).getPath();
        if (TextUtils.isEmpty(path)) {
            return false;
        }
        if (!path.contains("/channel") && !path.startsWith("/user")) {
            return false;
        }
        return true;
    }

    public static boolean n(String str) {
        if (!g(str, YtbUtil.YOUTUBE_COM) && !g(str, YtbUtil.YOUTU_BE)) {
            return false;
        }
        return true;
    }

    public static boolean o(Uri uri) {
        if (uri != null && n(uri.getHost())) {
            return true;
        }
        return false;
    }

    public static boolean p(String str) {
        if (!TextUtils.isEmpty(str) && o(Uri.parse(str))) {
            return true;
        }
        return false;
    }

    public static String q(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        try {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                return parse.getHost();
            }
        } catch (Throwable unused) {
        }
        return null;
    }

    public static String r(Uri uri) {
        if (g(uri.getHost(), YtbUtil.YOUTUBE_COM)) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() < 1) {
                String d = d(uri.getFragment(), "v");
                if (!TextUtils.isEmpty(d)) {
                    return d;
                }
                String d2 = d(uri.getFragment(), ES6Iterator.NEXT_METHOD);
                if (!TextUtils.isEmpty(d2)) {
                    String d3 = d(d2, "v");
                    if (!TextUtils.isEmpty(d3)) {
                        return d3;
                    }
                }
                return null;
            }
            String str = pathSegments.get(0);
            if ("watch".equals(str)) {
                return uri.getQueryParameter("v");
            }
            if (!"embed".equals(str) && !"shorts".equals(str) && !"live".equals(str)) {
                if ("verify_age".equals(str)) {
                    String queryParameter = uri.getQueryParameter(ES6Iterator.NEXT_METHOD);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        String d4 = d(queryParameter, "v");
                        if (!TextUtils.isEmpty(d4)) {
                            return d4;
                        }
                    }
                }
                return null;
            } else if (pathSegments.size() < 2) {
                return null;
            } else {
                return pathSegments.get(1);
            }
        } else if (!g(uri.getHost(), YtbUtil.YOUTU_BE)) {
            return null;
        } else {
            List<String> pathSegments2 = uri.getPathSegments();
            if (pathSegments2.size() != 1) {
                return null;
            }
            return pathSegments2.get(0);
        }
    }

    public static String s(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return r(Uri.parse(str));
    }
}
