package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.common.ExtractionException;
import com.snaptube.extractor.pluginlib.models.ExtractError;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.resources.SiteInjectCode;
/* loaded from: classes3.dex */
public class ef7 extends ad7 {
    public ef7() {
        super(SiteInjectCode.SNAPTUBE, new String[]{"(?:.*\\.)?snaptubeapp\\.com", "(?:.*\\.)?snaptubevideo\\.com", "(?:.*\\.)?snaptube\\.in", "(?:.*\\.)?getsnap\\.link", "(?:.*\\.)?snappea\\.com", "(?:.*\\.)?mobiuhome\\.com", "(?:.*\\.)?snapgoto\\.com", "(?:.*\\.)?enjoysapce\\.com", "(?:.*\\.)?funsapce\\.com", "(?:.*\\.)?oursitemap\\.com", "(?:.*\\.)?larkgame\\.com", "(?:.*\\.)?ilarkgame\\.com", "(?:.*\\.)?ularkgame\\.com", "(?:.*\\.)?lark2game\\.com", "(?:.*\\.)?lark4game\\.com", "100\\.64\\.5\\.\\d+"}, new String[]{".*"});
    }

    @Override // o.ad7, o.fg3, o.oa3
    public ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception {
        throw new ExtractionException(ExtractError.NOT_SUPPORTED);
    }

    @Override // o.ad7, o.fg3, o.oa3
    public boolean hostMatches(String str) {
        if (!super.hostMatches(str) && (TextUtils.isEmpty(str) || !str.contains("needSnaptubeJsBridge=true"))) {
            return false;
        }
        return true;
    }

    @Override // o.ad7, o.fg3, o.oa3
    public boolean isUrlSupported(String str) {
        return false;
    }
}
