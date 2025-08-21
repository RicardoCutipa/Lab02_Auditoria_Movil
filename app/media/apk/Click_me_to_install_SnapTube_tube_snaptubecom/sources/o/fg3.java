package o;

import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public interface fg3 extends oa3 {
    @Override // o.oa3
    /* synthetic */ ExtractResult extract(PageContext pageContext, pd3 pd3Var) throws Exception;

    @Override // o.ku3
    /* synthetic */ JSONObject getInjectionCode(String str) throws Exception;

    @Override // o.oa3
    /* synthetic */ boolean hostMatches(String str);

    @Override // o.ku3
    /* synthetic */ boolean isJavaScriptControlled(String str);

    @Override // o.oa3
    /* synthetic */ boolean isUrlSupported(String str);

    @Override // o.oa3
    /* synthetic */ boolean test(String str);
}
