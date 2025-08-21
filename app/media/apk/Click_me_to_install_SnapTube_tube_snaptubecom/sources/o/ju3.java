package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.Map;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class ju3 {
    public static VideoInfo a(Map map) {
        if (map == null) {
            return null;
        }
        try {
            JSONObject jSONObject = (JSONObject) map.get("videoInfo");
            if (jSONObject == null) {
                return null;
            }
            return do8.d(jSONObject);
        } catch (Exception e) {
            throw new ExtractException(6, "parse videoInfo fail", e);
        }
    }
}
