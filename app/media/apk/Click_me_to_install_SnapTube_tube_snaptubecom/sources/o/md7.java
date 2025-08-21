package o;

import com.snaptube.video.videoextractor.model.SiteSupportRules;
import java.net.URI;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class md7 {
    public static final Map a = new ConcurrentHashMap();

    public static boolean a(String str, SiteSupportRules siteSupportRules) {
        if (!h08.b(siteSupportRules.getBlackHostRegex()) && d(str, siteSupportRules.getBlackHostRegex(), true)) {
            return false;
        }
        return d(str, siteSupportRules.getHostSuffix(), true);
    }

    public static boolean b(String str, SiteSupportRules siteSupportRules) {
        if (str != null && siteSupportRules != null) {
            return a(str, siteSupportRules);
        }
        return false;
    }

    public static boolean c(URI uri, SiteSupportRules siteSupportRules) {
        if (uri == null || siteSupportRules == null || !b(uri.getHost(), siteSupportRules)) {
            return false;
        }
        List<String> videoPagePatternList = siteSupportRules.getVideoPagePatternList();
        if (su0.d(videoPagePatternList)) {
            return false;
        }
        String j = zb8.j(uri);
        for (String str : videoPagePatternList) {
            if (d(j, str, false)) {
                return true;
            }
        }
        return false;
    }

    public static boolean d(String str, String str2, boolean z) {
        try {
            Map map = a;
            Pattern pattern = (Pattern) map.get(str2);
            if (pattern == null) {
                pattern = Pattern.compile(str2);
                map.put(str2, pattern);
            }
            if (z) {
                return pattern.matcher(str).find();
            }
            return pattern.matcher(str).matches();
        } catch (Exception unused) {
            return false;
        }
    }
}
