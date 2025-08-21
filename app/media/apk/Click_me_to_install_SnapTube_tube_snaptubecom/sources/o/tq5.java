package o;

import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.VideoInfo;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes4.dex */
public class tq5 extends com.snaptube.video.videoextractor.impl.o {
    public tq5() {
        super("pin.it", "/[a-zA-Z0-9]+");
    }

    public final String Y(String str) {
        try {
            Matcher matcher = Pattern.compile("https://www.pinterest.com/pin/(\\d*)/sent/(.*)").matcher(str);
            if (matcher.find()) {
                return "https://www.pinterest.com/pin/" + matcher.group(1);
            }
        } catch (Exception unused) {
        }
        return null;
    }

    @Override // com.snaptube.video.videoextractor.impl.o, o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        String Y = Y(gz8.q(uri.toString()));
        if (Y != null) {
            try {
                return super.b(new URI(Y), map);
            } catch (URISyntaxException e) {
                throw new ExtractException("URISyntaxException ", e);
            }
        }
        throw new ExtractException("cannot get redirect url");
    }
}
