package o;

import android.text.TextUtils;
import com.google.firebase.perf.FirebasePerformance;
import com.mbridge.msdk.foundation.download.Command;
import com.snaptube.video.videoextractor.net.HttpHeader;
import com.snaptube.video.videoextractor.net.HttpRequest;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class lg8 {
    public static final Pattern a = Pattern.compile("bytes 1-\\d+/(\\d+)");

    public static long a(j73 j73Var) {
        if (j73Var != null) {
            if (j73Var.h() == 200) {
                return b(j73Var);
            }
            if (j73Var.h() == 206) {
                return d(j73Var);
            }
            if (j73Var.b()) {
                return 0L;
            }
            return -1L;
        }
        return -1L;
    }

    public static long b(j73 j73Var) {
        String d = j73Var.d("Content-Length");
        if (TextUtils.isEmpty(d)) {
            return 0L;
        }
        return c(d);
    }

    public static long c(String str) {
        try {
            return Long.valueOf(str).longValue();
        } catch (NumberFormatException unused) {
            throw new RuntimeException("invalid content-length: " + str);
        }
    }

    public static long d(j73 j73Var) {
        String d = j73Var.d("Content-Range");
        if (!TextUtils.isEmpty(d)) {
            Matcher matcher = a.matcher(d);
            if (matcher.find()) {
                return c(matcher.group(1));
            }
        }
        return 0L;
    }

    public static j73 e(String str, Map map) {
        LinkedList linkedList = new LinkedList();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                if (entry.getValue() != null) {
                    for (String str2 : (List) entry.getValue()) {
                        linkedList.add(new HttpHeader((String) entry.getKey(), str2));
                    }
                }
            }
        }
        linkedList.add(new HttpHeader(Command.HTTP_HEADER_RANGE, "bytes=1-1"));
        linkedList.add(new HttpHeader("User-Agent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36"));
        linkedList.add(new HttpHeader(HttpHeader.KEY_ACCEPT_ENCODING, "identity"));
        HttpRequest httpRequest = new HttpRequest();
        httpRequest.addAllHeaders(linkedList);
        httpRequest.setMethod(FirebasePerformance.HttpMethod.HEAD);
        httpRequest.setUrl(str);
        return new kh().a(httpRequest);
    }
}
