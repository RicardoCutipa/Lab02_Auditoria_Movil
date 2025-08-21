package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
/* loaded from: classes4.dex */
public class ic2 extends cc2 {
    private String r(PageContext pageContext) {
        String g = pageContext.g();
        if (h08.b(g)) {
            g = pageContext.i();
        }
        return com.snaptube.video.videoextractor.impl.g.R(g);
    }

    @Override // o.cc2
    public String a(PageContext pageContext) {
        String r = r(pageContext);
        if (!h08.b(r)) {
            return String.format("https://www.facebook.com/video/embed?video_id=%s", r);
        }
        throw new ExtractException(1, "parse video id fail");
    }

    @Override // o.ba2
    public String getType() {
        return "extract_video_embed2";
    }
}
