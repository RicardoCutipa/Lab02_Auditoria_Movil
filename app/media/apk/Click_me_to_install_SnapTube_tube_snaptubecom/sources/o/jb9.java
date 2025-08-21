package o;

import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.dataadapter.utils.YtbUtil;
import java.util.List;
import org.mozilla.javascript.ES6Iterator;
/* loaded from: classes3.dex */
public abstract class jb9 {
    public static String a(String str, String str2) {
        try {
            return Uri.parse(str).getQueryParameter(str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String b(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return h(Uri.parse(str));
    }

    public static boolean c(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(str2)) {
                if (str.endsWith("." + str2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean d(String str) {
        return !TextUtils.isEmpty(b(str));
    }

    public static boolean e(String str) {
        if (!c(str, YtbUtil.YOUTUBE_COM) && !c(str, YtbUtil.YOUTU_BE)) {
            return false;
        }
        return true;
    }

    public static boolean f(Uri uri) {
        if (uri != null && e(uri.getHost())) {
            return true;
        }
        return false;
    }

    public static boolean g(String str) {
        if (!TextUtils.isEmpty(str) && f(Uri.parse(str))) {
            return true;
        }
        return false;
    }

    public static String h(Uri uri) {
        if (c(uri.getHost(), YtbUtil.YOUTUBE_COM)) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() < 1) {
                String a = a(uri.getFragment(), "v");
                if (!TextUtils.isEmpty(a)) {
                    return a;
                }
                String a2 = a(uri.getFragment(), ES6Iterator.NEXT_METHOD);
                if (!TextUtils.isEmpty(a2)) {
                    String a3 = a(a2, "v");
                    if (!TextUtils.isEmpty(a3)) {
                        return a3;
                    }
                }
                return null;
            }
            String str = pathSegments.get(0);
            if ("watch".equals(str)) {
                return uri.getQueryParameter("v");
            }
            if (!"embed".equals(str) && !"shorts".equals(str)) {
                if ("verify_age".equals(str)) {
                    String queryParameter = uri.getQueryParameter(ES6Iterator.NEXT_METHOD);
                    if (!TextUtils.isEmpty(queryParameter)) {
                        String a4 = a(queryParameter, "v");
                        if (!TextUtils.isEmpty(a4)) {
                            return a4;
                        }
                    }
                }
                return null;
            } else if (pathSegments.size() < 2) {
                return null;
            } else {
                return pathSegments.get(1);
            }
        } else if (!c(uri.getHost(), YtbUtil.YOUTU_BE)) {
            return null;
        } else {
            List<String> pathSegments2 = uri.getPathSegments();
            if (pathSegments2.size() != 1) {
                return null;
            }
            return pathSegments2.get(0);
        }
    }
}
