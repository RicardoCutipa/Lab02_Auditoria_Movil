package o;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.net.Uri;
import java.util.regex.Pattern;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes4.dex */
public final class zo8 {
    public static final zo8 a = new zo8();

    public static final String d(String str) {
        if (ws4.h(str)) {
            return "hungry_wolf";
        }
        return "normal";
    }

    public static final boolean h(Context context) {
        cr3.f(context, "context");
        if (a.e(context, "com.dywx.larkplayer") != null) {
            return true;
        }
        return false;
    }

    public final String a(String str, String str2) {
        cr3.f(str2, "add");
        if (cr3.a("youtube_home_channels_top_music", str)) {
            return "youtube_music";
        }
        if (str == null) {
            return null;
        }
        if (wq7.w(str, "/watch", false, 2, null)) {
            str = str.substring(0, str.length() - 6);
            cr3.e(str, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        if (Pattern.compile(".+/[-_A-Za-z0-9]+$").matcher(str).matches()) {
            str = str.substring(0, StringsKt__StringsKt.h0(str, "/", 0, false, 6, null));
            cr3.e(str, "this as java.lang.String…ing(startIndex, endIndex)");
        }
        if (wq7.M(str2, "/", false, 2, null)) {
            str2 = str2.substring(1);
            cr3.e(str2, "this as java.lang.String).substring(startIndex)");
        }
        return str + "/" + str2;
    }

    public final String b(String str) {
        if (str != null && StringsKt__StringsKt.R(str, "youtube_home_channels_top_music", false, 2, null)) {
            return wq7.G(str, "youtube_home_channels_top_music", "youtube_music", false, 4, null);
        }
        return str;
    }

    public final String c(String str) {
        if (str == null || !wq7.w(str, "/watch", false, 2, null)) {
            return str + "/watch";
        }
        return str;
    }

    public final PackageInfo e(Context context, String str) {
        try {
            return context.getPackageManager().getPackageInfo(str, 0);
        } catch (PackageManager.NameNotFoundException unused) {
            return null;
        }
    }

    public final String f(String str) {
        if (str != null && str.length() != 0) {
            try {
                Uri parse = Uri.parse(str);
                String path = parse.getPath();
                if (path != null && StringsKt__StringsKt.R(path, "watch", false, 2, null) && parse.getQueryParameterNames().contains("list")) {
                    return "mix";
                }
                String path2 = parse.getPath();
                if (path2 != null && StringsKt__StringsKt.R(path2, "playlist", false, 2, null)) {
                    if (parse.getQueryParameterNames().contains("list")) {
                        return "playlist";
                    }
                }
            } catch (Exception unused) {
            }
        }
        return "single";
    }

    public final String g(String str) {
        if (str != null && str.length() != 0) {
            try {
                Uri parse = Uri.parse(str);
                String path = parse.getPath();
                if (path != null && StringsKt__StringsKt.R(path, "playlist", false, 2, null) && parse.getQueryParameterNames().contains("list")) {
                    return parse.getQueryParameter("list");
                }
            } catch (Exception unused) {
            }
        }
        return null;
    }
}
