package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
/* loaded from: classes4.dex */
public class as4 extends kc7 {
    public as4() {
        super("metatube.com", "/[a-z]{2}/videos/\\d+/.+");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        do8.c(document, videoInfo);
        Element first = document.select("script#playerParamsJSON").first();
        if (first != null) {
            try {
                JSONArray jSONArray = new JSONObject(first.html()).getJSONArray("sources");
                ArrayList arrayList = new ArrayList();
                for (int i = 0; i < jSONArray.length(); i++) {
                    arrayList.add(tq1.g(jSONArray.getString(i), document.baseUri()));
                }
                videoInfo.setDownloadInfoList(arrayList);
                if (!su0.d(videoInfo.getDownloadInfoList())) {
                    return videoInfo;
                }
                throw new ExtractException("download info is empty");
            } catch (JSONException e) {
                throw new ExtractException("parse download info failed", e);
            }
        }
        ya4.a("cannot find script", new Object[0]);
        throw new ExtractException("cannot find script");
    }
}
