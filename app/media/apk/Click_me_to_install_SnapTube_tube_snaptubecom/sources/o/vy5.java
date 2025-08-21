package o;

import com.snaptube.extractor.pluginlib.youtube.potoken.exception.BadWebViewException;
import com.snaptube.extractor.pluginlib.youtube.potoken.exception.PoTokenException;
import kotlin.text.StringsKt__StringsKt;
/* loaded from: classes3.dex */
public abstract class vy5 {
    public static final Exception a(String str) {
        cr3.f(str, "error");
        if (StringsKt__StringsKt.R(str, "SyntaxError", false, 2, null)) {
            return new BadWebViewException(str);
        }
        return new PoTokenException(str);
    }
}
