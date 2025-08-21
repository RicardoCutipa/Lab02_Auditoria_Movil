package o;

import android.text.TextUtils;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.youtube.Parser;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public abstract class w implements kd7 {
    public static final Pattern b = Pattern.compile("(?:ytInitialPlayerResponse|ytInitialData)\\s*=\\s*(\\{.+?\\});");
    public final Parser a;

    public w(Parser parser) {
        this.a = parser;
    }

    @Override // o.kd7
    public ExtractResult a(PageContext pageContext) {
        ExtractResult b2 = b(pageContext.a(), d(c(pageContext.j())));
        b2.j().setSource(pageContext.j());
        return b2;
    }

    public abstract ExtractResult b(PageContext pageContext, String str);

    public String c(String str) {
        return this.a.getVideoPage(str);
    }

    public String d(String str) {
        String str2;
        Matcher matcher = b.matcher(str);
        if (matcher.find()) {
            str2 = matcher.group(1);
        } else {
            str2 = null;
        }
        if (!TextUtils.isEmpty(str2)) {
            return str2;
        }
        throw new ExtractException(6, "findTargetJson: match initData fail");
    }
}
