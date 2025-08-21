package o;

import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.wandoujia.base.config.GlobalConfig;
import o.ma2;
/* loaded from: classes4.dex */
public class rn3 implements ma2 {
    @Override // o.ma2
    public ExtractResult a(ma2.a aVar) {
        xa2 request = aVar.request();
        PageContext a = request.a();
        if (dy4.e(a.j())) {
            a.n("INSTAGRAM_MULTI_SELECT_ENABLED", Boolean.TRUE);
        }
        a.n("enable_story_api", Boolean.valueOf(GlobalConfig.isSTStoryApiExtractEnabled()));
        a.n("custom_arg", GlobalConfig.getSTStoryApiOp());
        return aVar.a(request);
    }
}
