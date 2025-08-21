package o;

import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.Collections;
import java.util.Map;
import org.jsoup.nodes.Document;
/* loaded from: classes4.dex */
public class f87 extends kc7 {
    public f87() {
        super("4shared.com", "/video/.*/.*\\.htm");
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setTitle(uw3.h(document, ".fileName").replace(".avi", ""));
        videoInfo.setDownloadInfoList(Collections.singletonList(tq1.g(uw3.c(document, "#html5Player video source", "src"), document.baseUri())));
        return videoInfo;
    }
}
