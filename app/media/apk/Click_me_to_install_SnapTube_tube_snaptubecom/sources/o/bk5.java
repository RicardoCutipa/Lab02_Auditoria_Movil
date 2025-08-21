package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.PageContext;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class bk5 implements ba2 {
    public static final Pattern a = Pattern.compile("^(?:/l.php|/flx/warn)/?\\?u=(http[^&]+).*");

    @Override // o.ba2
    public VideoInfo d(PageContext pageContext) {
        String i = zb8.i(pageContext.i());
        if (!h08.b(i)) {
            Matcher matcher = a.matcher(i);
            if (matcher.find()) {
                try {
                    return kn8.j().b(zb8.n(matcher.group(1)), pageContext.d());
                } catch (Exception e) {
                    if (e instanceof ExtractException) {
                        throw ((ExtractException) e);
                    }
                    throw new ExtractException(0, "outside link extract fail", e);
                }
            }
            throw new ExtractException(15, "url not match");
        }
        throw new ExtractException(15, "path is empty");
    }

    @Override // o.ba2
    public String getType() {
        return "outside_link";
    }
}
