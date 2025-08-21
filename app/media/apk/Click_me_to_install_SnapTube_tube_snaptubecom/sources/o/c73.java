package o;

import android.text.TextUtils;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public class c73 {
    public static int a(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                return Integer.parseInt(str.replace("max-age=", ""));
            } catch (Exception unused) {
                return 0;
            }
        }
        return 0;
    }

    public static int b(List list) {
        String str;
        if (list == null) {
            return 0;
        }
        Iterator it2 = list.iterator();
        while (true) {
            if (it2.hasNext()) {
                HttpHeader httpHeader = (HttpHeader) it2.next();
                if ("Cache-Control".equalsIgnoreCase(httpHeader.getName())) {
                    str = httpHeader.getValue();
                    break;
                }
            } else {
                str = null;
                break;
            }
        }
        if (TextUtils.isEmpty(str)) {
            return 0;
        }
        return a(str);
    }

    public static int c(j73 j73Var) {
        return a(j73Var.d("Cache-Control"));
    }
}
