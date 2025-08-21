package o;

import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.Youtube;
import com.snaptube.extractor.pluginlib.youtube.Parser;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class cb9 extends w {
    public final Youtube c;

    public cb9(Parser parser, Youtube youtube) {
        super(parser);
        this.c = youtube;
    }

    @Override // o.w, o.kd7
    public /* bridge */ /* synthetic */ ExtractResult a(PageContext pageContext) {
        return super.a(pageContext);
    }

    @Override // o.w
    public ExtractResult b(PageContext pageContext, String str) {
        try {
            pageContext.r(Parser.buildVideoUrl(e(str)));
            return this.c.extract(pageContext, null);
        } catch (Exception e) {
            throw ka2.d(e);
        }
    }

    public final String e(String str) {
        return ts3.a(new JSONObject(str).getJSONObject("header").getJSONObject("pageHeaderRenderer").getJSONObject("content").getJSONObject("pageHeaderViewModel").getJSONObject("title").getJSONObject("dynamicTextViewModel").getJSONObject("rendererContext").getJSONObject("commandContext").getJSONObject("onTap").getJSONObject("innertubeCommand"), "reelWatchEndpoint", "watchEndpoint").getString(IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
    }

    @Override // o.kd7
    public boolean isUrlSupported(String str) {
        return hb9.y(str);
    }
}
