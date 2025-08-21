package o;

import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public class fq6 {
    public static String a(String str, String str2, String str3) {
        String str4 = "http://api.snaptube.app/sm-video/c/story/" + System.currentTimeMillis() + "/" + str2 + "?url=" + zb8.o(str);
        if (!h08.b(str3)) {
            str4 = str4 + "&webUserId=" + str3;
        }
        String a = kn8.j().d().a();
        if (!h08.b(a)) {
            str4 = str4 + "&deviceId=" + a;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader(HttpHeader.KEY_REFERER, "api.snaptube.app"));
        return gz8.C(str4, arrayList);
    }
}
