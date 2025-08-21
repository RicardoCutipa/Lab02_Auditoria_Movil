package o;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import android.util.Pair;
import android.webkit.URLUtil;
import com.snaptube.ad.guardian.GuardianManager;
import com.snaptube.dataadapter.utils.YtbUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONException;
import org.json.JSONObject;
import org.mozilla.javascript.ES6Iterator;
/* loaded from: classes3.dex */
public class hb9 {
    public static final Pattern a = Pattern.compile("/source/([\\w-]+)/shorts/?");
    public static final Pattern b = Pattern.compile("/clip/([\\w-]+)/?");
    public static final Pattern c = Pattern.compile("/post/([\\w-]+)/?.*");

    public static boolean A(Uri uri) {
        if (uri != null && w(uri.getHost())) {
            return true;
        }
        return false;
    }

    public static boolean B(String str) {
        if (!TextUtils.isEmpty(str) && A(Uri.parse(str))) {
            return true;
        }
        return false;
    }

    public static Map C(JSONObject jSONObject) {
        if (jSONObject == null) {
            return null;
        }
        HashMap hashMap = new HashMap();
        Iterator<String> keys = jSONObject.keys();
        while (keys.hasNext()) {
            String next = keys.next();
            try {
                hashMap.put(next, jSONObject.getString(next));
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
        return hashMap;
    }

    public static long D(String str) {
        try {
            return Long.parseLong(str);
        } catch (NumberFormatException unused) {
            return -1L;
        }
    }

    public static Map E(String str) {
        HashMap hashMap = new HashMap();
        for (String str2 : str.split("&")) {
            String[] split = str2.split("=", 2);
            if (split.length == 2) {
                try {
                    hashMap.put(split[0], URLDecoder.decode(split[1], "UTF-8"));
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
        return hashMap;
    }

    public static Pair F(String str) {
        String b2 = yb8.b(str, "xtags");
        if (TextUtils.isEmpty(b2)) {
            return null;
        }
        String str2 = null;
        String str3 = null;
        for (String str4 : b2.split(":")) {
            String[] split = str4.split("=", 2);
            if (split.length > 1) {
                if (split[0].equals("acont")) {
                    str2 = split[1];
                } else if (split[0].equals(GuardianManager.LANG)) {
                    str3 = split[1];
                }
            }
        }
        if (TextUtils.isEmpty(str2) && TextUtils.isEmpty(str3)) {
            return null;
        }
        return new Pair(str2, str3);
    }

    public static String G(Uri uri) {
        if (l(uri.getHost(), YtbUtil.YOUTUBE_COM)) {
            List<String> pathSegments = uri.getPathSegments();
            if (pathSegments.size() < 1) {
                String i = i(uri.getFragment(), "v");
                if (!TextUtils.isEmpty(i)) {
                    return i;
                }
                String i2 = i(uri.getFragment(), ES6Iterator.NEXT_METHOD);
                if (!TextUtils.isEmpty(i2)) {
                    String i3 = i(i2, "v");
                    if (!TextUtils.isEmpty(i3)) {
                        return i3;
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
                        String i4 = i(queryParameter, "v");
                        if (!TextUtils.isEmpty(i4)) {
                            return i4;
                        }
                    }
                }
                return null;
            } else if (pathSegments.size() < 2) {
                return null;
            } else {
                return pathSegments.get(1);
            }
        } else if (!l(uri.getHost(), YtbUtil.YOUTU_BE)) {
            return null;
        } else {
            List<String> pathSegments2 = uri.getPathSegments();
            if (pathSegments2.size() != 1) {
                return null;
            }
            return pathSegments2.get(0);
        }
    }

    public static String H(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return G(Uri.parse(str));
    }

    public static Format a(YoutubeCodec youtubeCodec, Format format) {
        format.setTag(youtubeCodec.getTag());
        format.setOriginTag(youtubeCodec.getOriginTag());
        format.setAlias(youtubeCodec.getAlias());
        format.setMime(youtubeCodec.getMime());
        format.setQuality(youtubeCodec.getQualityId());
        format.setCodec(youtubeCodec.getCodecId());
        return format;
    }

    public static Format b(om4 om4Var) {
        Format format = new Format();
        format.setDownloadUrl(om4Var.c);
        format.setSize(om4Var.f());
        format.setLastModified(om4Var.g);
        a(om4Var.a, format);
        try {
            format.setWidth(Integer.valueOf(om4Var.h).intValue());
            format.setHeight(Integer.valueOf(om4Var.i).intValue());
        } catch (Throwable unused) {
        }
        return format;
    }

    public static String c(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            String path = Uri.parse(str).getPath();
            if (path != null) {
                Matcher matcher = Pattern.compile("/expire/(\\d+)").matcher(path);
                if (matcher.find()) {
                    return matcher.group(1);
                }
            }
        } catch (Exception unused) {
        }
        return "";
    }

    public static long d(String str) {
        String b2 = yb8.b(str, "expire");
        if (TextUtils.isEmpty(b2)) {
            b2 = c(str);
        }
        if (TextUtils.isEmpty(b2)) {
            return -1L;
        }
        return D(b2);
    }

    public static String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Uri.parse(str).getQueryParameter("list");
    }

    public static final String f(String str) {
        return "https://m.youtube.com/watch?v=" + str + "&has_verified=1&bpctr=9999999999";
    }

    public static String g(String str) {
        return h(str, "/playlist");
    }

    public static String h(String str, String str2) {
        if (!URLUtil.isNetworkUrl(str) || !B(str)) {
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

    public static String i(String str, String str2) {
        try {
            return Uri.parse(str).getQueryParameter(str2);
        } catch (Exception unused) {
            return null;
        }
    }

    public static String j(String str) {
        return h(str, "/watch");
    }

    public static String k(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return G(Uri.parse(str));
    }

    public static boolean l(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            if (!str.equals(str2)) {
                if (str.endsWith("." + str2)) {
                }
            }
            return true;
        }
        return false;
    }

    public static boolean m(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        long d = d(str);
        if (d > 0 && d <= TimeUnit.MILLISECONDS.toSeconds(System.currentTimeMillis())) {
            return false;
        }
        return true;
    }

    public static boolean n(String str) {
        try {
            Uri parse = Uri.parse(str);
            if (parse == null) {
                return false;
            }
            return TextUtils.equals(parse.getQueryParameter("source"), "yt_live_broadcast");
        } catch (Exception unused) {
            return false;
        }
    }

    public static boolean o(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        Uri parse = Uri.parse(str);
        if (l(parse.getHost(), YtbUtil.YOUTUBE_COM)) {
            List<String> pathSegments = parse.getPathSegments();
            if (pathSegments.size() > 0) {
                return "shorts".equals(pathSegments.get(0));
            }
        }
        return false;
    }

    public static boolean p(Context context) {
        return gm3.d().a().isAvailable(!n69.c(context));
    }

    public static boolean q(String str) {
        if (g(str) == null && j(str) == null) {
            return false;
        }
        return true;
    }

    public static boolean r(String str) {
        if (g(str) != null) {
            return true;
        }
        return false;
    }

    public static boolean s(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        return str.contains("ytimg.com");
    }

    public static boolean t(String str) {
        return !TextUtils.isEmpty(k(str));
    }

    public static boolean u(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (!TextUtils.isEmpty(h(str, "/channel"))) {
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

    public static boolean v(String str) {
        return z(b, str);
    }

    public static boolean w(String str) {
        if (!l(str, YtbUtil.YOUTUBE_COM) && !l(str, YtbUtil.YOUTU_BE)) {
            return false;
        }
        return true;
    }

    public static boolean x(String str) {
        return z(c, str);
    }

    public static boolean y(String str) {
        return z(a, str);
    }

    public static boolean z(Pattern pattern, String str) {
        if (!B(str)) {
            return false;
        }
        String h = zb8.h(str);
        if (TextUtils.isEmpty(h)) {
            return false;
        }
        return pattern.matcher(h).matches();
    }
}
