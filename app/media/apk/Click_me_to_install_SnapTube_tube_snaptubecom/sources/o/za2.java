package o;

import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.premium.extractor.ExtractorException;
/* loaded from: classes4.dex */
public class za2 extends ExtractResult {
    public ExtractorException j = null;
    public String k = "unknow";

    public String w() {
        return this.k;
    }

    public void x(ExtractResult extractResult) {
        if (extractResult != null) {
            m(extractResult.b());
            n(extractResult.c());
            o(extractResult.d());
            q(extractResult.f());
            r(extractResult.g());
            u(extractResult.j());
        }
    }

    public void y(String str) {
        this.k = str;
    }
}
