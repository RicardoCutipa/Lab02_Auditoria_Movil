package o;

import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class lu3 implements ba2 {
    @Override // o.ba2
    public VideoInfo d(PageContext pageContext) {
        try {
            JSONObject jSONObject = (JSONObject) pageContext.b("videoInfo");
            if (jSONObject != null) {
                return do8.d(jSONObject);
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }

    @Override // o.ba2
    public String getType() {
        return "extract_extra";
    }
}
