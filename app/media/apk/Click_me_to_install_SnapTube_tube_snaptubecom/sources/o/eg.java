package o;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class eg extends kc7 {
    public eg() {
        super("alxnxxsex.com", "/videos/\\d+-.*");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        Elements select = document.select("video");
        if (select != null && !select.isEmpty()) {
            Elements select2 = select.select("source");
            if (select2 != null && !select2.isEmpty()) {
                ArrayList arrayList = new ArrayList();
                Iterator<Element> it2 = select2.iterator();
                while (it2.hasNext()) {
                    Element next = it2.next();
                    String attr = next.attr("title");
                    if (!h08.b(attr)) {
                        String attr2 = next.attr("src");
                        if (!h08.b(attr2)) {
                            String l = gz8.l(attr2);
                            if (!h08.b(l) && bg4.d(l)) {
                                arrayList.add(tq1.c(attr, CampaignEx.JSON_KEY_ST_TS, document.baseUri(), l, 0L));
                            }
                        }
                    }
                }
                if (!arrayList.isEmpty()) {
                    VideoInfo videoInfo = new VideoInfo();
                    videoInfo.setDownloadInfoList(arrayList);
                    videoInfo.setThumbnail(select.attr("poster"));
                    videoInfo.setTitle(document.title());
                    return videoInfo;
                }
                throw new ExtractException(6, "video info not found");
            }
            throw new ExtractException(6, "source not found");
        }
        throw new ExtractException(6, "video not found");
    }
}
