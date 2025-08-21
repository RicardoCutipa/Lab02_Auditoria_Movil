package o;

import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public class r79 implements kk1 {
    public static final Pattern c = Pattern.compile("b=(?:a\\.split\\(|String\\.prototype\\.split\\.call\\(a,)\\n?(?:\"\"|\\(\"\",\"\"\\)|a\\.slice\\(0,0\\))\\).*?\\}return (?:b\\.join\\(|Array\\.prototype\\.join\\.call\\(b,)\\n?(?:\"\"|\\(\"\",\"\"\\))\\)\\}", 32);
    public String a;
    public ParsingException b;

    public static String b(String str) {
        Matcher matcher = c.matcher(str);
        if (matcher.find()) {
            String group = matcher.group();
            return "descramble_nsig=function(a){var " + group + ";";
        }
        throw new ParsingException("Failed to extract n-token decipher algorithm");
    }

    @Override // o.kk1
    public String a(String str, String str2) {
        ParsingException parsingException = this.b;
        if (parsingException == null) {
            if (this.a == null) {
                try {
                    this.a = b(str);
                } catch (ParsingException e) {
                    this.b = e;
                    throw e;
                } catch (Exception e2) {
                    this.b = new ParsingException("Could not get throttling parameter deobfuscation JavaScript function", e2);
                    throw e2;
                }
            }
            try {
                return at3.b(this.a, "descramble_nsig", str2);
            } catch (Exception e3) {
                throw new ParsingException("Could not run throttling parameter deobfuscation JavaScript function", e3);
            }
        }
        throw parsingException;
    }

    @Override // o.kk1
    public String getType() {
        return "youtube_js";
    }
}
