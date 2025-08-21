package o;

import android.content.Context;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
/* loaded from: classes4.dex */
public class fr8 extends er8 {
    public fr8(Context context, String str) {
        super(context, str);
    }

    @Override // com.snaptube.premium.extractor.BaseVideoUrlExtractor
    public VideoInfo w(com.snaptube.premium.extractor.a aVar, pd3 pd3Var) {
        PluginId.SITE_EXTRACTOR.tryFirstLoad();
        qa2.a.c(YtbLoginStatusHelper.a);
        return super.w(aVar, pd3Var);
    }
}
