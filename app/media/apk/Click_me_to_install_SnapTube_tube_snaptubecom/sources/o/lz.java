package o;

import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import org.jsoup.helper.HttpConnection;
/* loaded from: classes4.dex */
public class lz extends re2 {
    @Override // o.re2, o.nd7
    public String a(String str) {
        return "https://api22-normal-c-alisg.tiktokv.com/aweme/v1/multi/aweme/detail/?os_version=14&device_type=Pixel%208%20Pro&device_platform=android&version_name=musical_ly&version_code=350103&app_name=musical_ly&aid=1233&channel=7379690547022071302&iid=7379691220551141126&device_id=" + k();
    }

    @Override // o.re2, o.nd7
    public String d() {
        return "aweme_detail_api";
    }

    @Override // o.re2, o.nd7
    public j73 g(PageContext pageContext, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("User-Agent", "com.zhiliaoapp.musically/2023501030 (Linux; U; Android 9; en_US; SM-ASUS_Z01QD; Build/TD1A.220804.031; Cronet/58.0.2991.0)"));
        arrayList.add(new HttpHeader("x-argus", ""));
        arrayList.add(new HttpHeader("Content-Type", HttpConnection.FORM_URL_ENCODED));
        StringBuilder sb = new StringBuilder();
        sb.append("aweme_ids=");
        sb.append(zb8.o("[" + this.a + "]"));
        String sb2 = sb.toString();
        gz8.a(arrayList, pageContext);
        return gz8.F(str, arrayList, sb2);
    }

    @Override // o.re2
    public String j() {
        return "aweme_details";
    }
}
