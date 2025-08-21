package o;

import com.snaptube.video.videoextractor.ExtractException;
import java.util.LinkedHashMap;
import java.util.List;
/* loaded from: classes4.dex */
public class ja2 {
    public static String a(String str, int i, String str2) {
        if (i != 0) {
            str = str + ",status code:" + i;
        }
        if (!h08.b(str2)) {
            return str + ",status msg:" + str2;
        }
        return str;
    }

    public static Exception b(List list) {
        if (list != null && !list.isEmpty()) {
            return (Exception) list.get((int) (System.currentTimeMillis() % list.size()));
        }
        return new ExtractException(0, "extract failed with no error");
    }

    public static ExtractException c(Exception exc, int i, String str, String str2) {
        ExtractException extractException;
        if (exc instanceof ExtractException) {
            extractException = (ExtractException) exc;
        } else {
            extractException = new ExtractException(i, exc.getClass().getSimpleName(), exc);
        }
        la2 extractInfo = extractException.getExtractInfo();
        if (extractInfo == null) {
            extractInfo = new la2();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("url", str);
        linkedHashMap.put("body", str2);
        extractInfo.c(linkedHashMap);
        extractException.setExtractInfo(extractInfo);
        return extractException;
    }
}
