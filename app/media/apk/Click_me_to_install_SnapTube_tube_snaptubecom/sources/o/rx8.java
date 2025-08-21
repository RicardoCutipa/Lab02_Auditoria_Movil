package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.ArrayList;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class rx8 extends ao8 {
    @Override // o.nd7
    public String a(String str) {
        return "https://t.tiktok.com/api/item/detail?itemId" + this.a;
    }

    @Override // o.nd7
    public String d() {
        return "extract_api_water_mark";
    }

    @Override // o.nd7
    public VideoInfo e(PageContext pageContext, String str, String str2) {
        try {
            return r28.f(new JSONObject(str).getJSONObject("itemInfo").getJSONObject("itemStruct"), str2);
        } catch (JSONException e) {
            throw new ExtractException(9, "WaterMarkExtractor parse itemStruct fail", e);
        }
    }

    @Override // o.nd7
    public j73 g(PageContext pageContext, String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new HttpHeader("Host", "t.tiktok.com"));
        arrayList.add(new HttpHeader("User-Agent", "Mozilla/5.0 (Linux; Android 10.0.0; Nexus 7P Build/OPP3.670518.006) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/104.0.5112.79 Mobile Safari/537.36"));
        arrayList.add(new HttpHeader(HttpHeader.KEY_REFERER, "https://www.tiktok.com/"));
        return gz8.y(str, arrayList);
    }
}
