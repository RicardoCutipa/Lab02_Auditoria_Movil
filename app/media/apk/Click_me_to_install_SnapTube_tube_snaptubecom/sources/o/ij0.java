package o;

import com.snaptube.video.videoextractor.impl.instagram.InstagramCodec;
import com.snaptube.video.videoextractor.model.DownloadInfo;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.util.Collections;
import java.util.Map;
/* loaded from: classes4.dex */
public class ij0 extends com.snaptube.video.videoextractor.impl.a {
    public ij0() {
        super("cdninstagram.com", ".*");
    }

    @Override // o.in8
    public VideoInfo b(URI uri, Map map) {
        try {
            VideoInfo a = ju3.a(map);
            if (do8.f(a)) {
                return a;
            }
        } catch (Exception unused) {
        }
        String uri2 = uri.toString();
        DownloadInfo g = tq1.g(uri2, uri2);
        g.setTag(InstagramCodec.CLASSIC_REEL_VIDEO.getTag());
        VideoInfo videoInfo = new VideoInfo();
        videoInfo.setDownloadInfoList(Collections.singletonList(g));
        videoInfo.setTitle("Instagram_" + System.currentTimeMillis());
        return videoInfo;
    }
}
