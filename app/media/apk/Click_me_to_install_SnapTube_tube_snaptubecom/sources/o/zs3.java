package o;

import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import com.snaptube.extractor.pluginlib.sites.youtube.jsextractor.Token;
import o.u14;
/* loaded from: classes3.dex */
public abstract class zs3 {
    public static String a(String str, String str2) {
        int indexOf = str.indexOf(str2);
        if (indexOf >= 0) {
            String substring = str.substring(indexOf + str2.length());
            u14 u14Var = new u14(substring);
            boolean z = false;
            while (true) {
                u14.h b = u14Var.b();
                Token token = b.a;
                if (token == Token.LC) {
                    z = true;
                } else if (z && u14Var.g()) {
                    return substring.substring(0, b.c);
                } else {
                    if (token == Token.EOF) {
                        throw new ParsingException("Could not find matching braces");
                    }
                }
            }
        } else {
            throw new ParsingException("Start not found");
        }
    }
}
