package o;

import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.Collections;
import java.util.Map;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class e87 extends kc7 {
    public e87() {
        super("4shared.com", "/mp3/.*/.*\\.html?");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setTitle(uw3.h(document, "#d1_trackNameLabel"));
        videoInfo.setThumbnail(uw3.d(document, "#d1_smallCoverImg", "data-default-bg"));
        videoInfo.setDuration(Integer.valueOf(document.select(".jsD1Duration").val()).intValue() / 1000);
        videoInfo.setDownloadInfoList(Collections.singletonList(tq1.g(document.select(".jsD1PreviewUrl").val(), document.baseUri())));
        return videoInfo;
    }
}
