package o;

import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.Youtube;
import com.snaptube.video.videoextractor.ExtractException;
import org.jsoup.Jsoup;
import org.jsoup.select.Elements;
/* loaded from: classes3.dex */
public class aa8 extends ad7 {
    public static final String[] j = {"(?:.*\\.)?tubetamil\\.com"};
    public static final String[] k = {"/[\\w-]+/[\\w-]+/[\\w-]+.html", "/[\\w-]+/[\\w-]+\\.html"};
    public final Youtube h;
    public final hb1 i;

    public aa8(Youtube youtube, hb1 hb1Var) {
        super(null, j, k);
        this.h = youtube;
        this.i = hb1Var;
    }

    public final String b(String str) {
        Elements select = Jsoup.parse(p73.h(str, "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1")).select("#content > div.post > div.entry > p > iframe");
        if (!select.isEmpty()) {
            return select.get(0).attr("src");
        }
        throw new ExtractException("not find iframe element. " + str);
    }

    @Override // o.ad7, o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        String b = b(pageContext.j());
        pageContext.r(b);
        if (pageContext.j().contains("youtube")) {
            return this.h.extract(pageContext, pd3Var);
        }
        if (pageContext.j().contains("dailymotion")) {
            return this.i.extract(pageContext, pd3Var);
        }
        throw new ExtractException("site not support. " + b);
    }
}
