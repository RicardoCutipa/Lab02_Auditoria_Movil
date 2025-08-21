package o;

import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.Map;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public abstract class fn3 {
    public final Pattern[] a;
    public final Map b;
    public String c;

    public fn3(Map map, Pattern... patternArr) {
        this.a = patternArr;
        this.b = map;
        if (map != null && map.containsKey(SiteExtractLog.INFO_COOKIE)) {
            this.c = (String) map.get(SiteExtractLog.INFO_COOKIE);
        }
    }

    public abstract VideoInfo a(String str);

    public boolean b(String str) {
        for (Pattern pattern : this.a) {
            if (pattern.matcher(str).matches()) {
                return true;
            }
        }
        return false;
    }
}
