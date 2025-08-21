package o;

import com.snaptube.video.videoextractor.model.PageContext;
/* loaded from: classes4.dex */
public class ex0 extends dx0 {
    @Override // o.dx0, o.nd7
    public String d() {
        return "extract_web_ua";
    }

    @Override // o.dx0, o.nd7
    public j73 g(PageContext pageContext, String str) {
        j73 v = gz8.v(pageContext, "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36");
        if (v != null) {
            ia2.b(pageContext.i(), v.g());
        }
        return v;
    }

    @Override // o.dx0
    public boolean i() {
        return false;
    }
}
