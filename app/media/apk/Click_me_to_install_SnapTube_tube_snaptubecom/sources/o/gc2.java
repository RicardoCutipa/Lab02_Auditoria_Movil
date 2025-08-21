package o;

import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.io.IOException;
/* loaded from: classes4.dex */
public class gc2 extends ec2 {
    public gc2() {
        super("video");
    }

    @Override // o.cc2, o.ba2
    public VideoInfo d(PageContext pageContext) {
        String str;
        String i = pageContext.i();
        String i2 = zb8.i(i);
        try {
            if (!h08.b(i2) && i2.contains("/posts/")) {
                try {
                    str = zb8.c(gz8.m(i, be2.b(zb8.g(i), null)));
                    try {
                        if (!h08.b(str)) {
                            pageContext.m(str);
                        }
                    } catch (IOException unused) {
                    }
                } catch (IOException unused2) {
                }
                pageContext.n(str);
                return super.d(pageContext);
            }
            pageContext.n(str);
            return super.d(pageContext);
        } finally {
            pageContext.n(i);
        }
        str = i;
    }

    @Override // o.ba2
    public String getType() {
        return "extract_video_embed";
    }
}
