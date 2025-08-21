package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.io.IOException;
/* loaded from: classes4.dex */
public class lb1 implements ba2 {
    public final String a(PageContext pageContext) {
        String g = pageContext.g();
        if (h08.b(g)) {
            g = pageContext.i();
        }
        return com.snaptube.video.videoextractor.impl.g.R(g);
    }

    @Override // o.ba2
    public VideoInfo d(PageContext pageContext) {
        String a = a(pageContext);
        if (!h08.b(a)) {
            try {
                com.snaptube.video.videoextractor.impl.facebook.c r = com.snaptube.video.videoextractor.impl.facebook.a.r(new dc2(gz8.C(String.format("https://www.facebook.com/video/playback/dash_mpd_debug.mpd?v=%s&dummy=.mpd", a), be2.a(null)), pageContext.i()), 0);
                if (r != null && r.k()) {
                    VideoInfo videoInfo = new VideoInfo();
                    videoInfo.setDownloadInfoList(r.h());
                    videoInfo.setTitle(hc2.c(a));
                    return videoInfo;
                }
                throw new ExtractException(6, "parse format fail");
            } catch (IOException e) {
                throw new ExtractException(14, e.getMessage(), e);
            }
        }
        throw new ExtractException(1, "parse video id fail");
    }

    @Override // o.ba2
    public String getType() {
        return "extract_dash_mpd";
    }
}
