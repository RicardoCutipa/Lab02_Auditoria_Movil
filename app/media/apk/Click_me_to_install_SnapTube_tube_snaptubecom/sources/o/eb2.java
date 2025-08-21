package o;

import com.snaptube.video.videoextractor.ExtractException;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public class eb2 {
    public static Long a(Map map) {
        if (map != null && !map.isEmpty()) {
            Object obj = map.get("extract_timeout_in_millis");
            if (obj instanceof Integer) {
                return Long.valueOf(((Integer) obj).longValue());
            }
            if (obj instanceof Long) {
                return (Long) obj;
            }
        }
        return null;
    }

    public static boolean b(Map map, String str) {
        if (map == null || map.isEmpty() || h08.b(str)) {
            return false;
        }
        Object obj = map.get(str);
        if (!(obj instanceof Boolean) || !((Boolean) obj).booleanValue()) {
            return false;
        }
        return true;
    }

    public static List c(Map map) {
        if (map != null && !map.isEmpty()) {
            Object obj = map.get("extractor");
            if (obj instanceof List) {
                return (List) obj;
            }
        }
        return Collections.EMPTY_LIST;
    }

    public static String d(Map map, String str) {
        if (map == null || map.isEmpty() || h08.b(str)) {
            return null;
        }
        Object obj = map.get(str);
        if (!(obj instanceof String)) {
            return null;
        }
        return (String) obj;
    }

    public static boolean e(Map map) {
        return b(map, "server_extract");
    }

    public static ExtractException f(Exception exc, int i, String str) {
        if (exc instanceof ExtractException) {
            return (ExtractException) exc;
        }
        if (exc == null) {
            return new ExtractException(str);
        }
        return new ExtractException(str, exc, null, i);
    }
}
