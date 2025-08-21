package o;

import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import com.snaptube.extractor.pluginlib.utils.RegexParser;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
/* loaded from: classes3.dex */
public abstract class eb9 {
    public static final Pattern a = Pattern.compile("[&?]n=([^&]+)");
    public static final Pattern[] b = {Pattern.compile("null\\)&&\\([a-zA-Z]=([_a-zA-Z0-9$]+)\\[(\\d+)]\\([a-zA-Z0-9]\\)"), Pattern.compile("(?x)&&\\(b=\"n+\"\\[[a-zA-Z0-9.+$]+\\],c=a\\.get\\(b\\)\\)&&\\(c=([a-zA-Z0-9$]+)(?:\\[(\\d+)\\])?\\([a-zA-Z0-9]\\)"), Pattern.compile("[a-zA-Z0-9$_]+\\([a-zA-Z0-9$_]+\\),[a-zA-Z0-9$_]+=[a-zA-Z0-9$_]+\\.[a-zA-Z0-9$_]+\\[[a-zA-Z0-9$_]+]\\|\\|null\\)&&\\([a-zA-Z0-9$_]+=([a-zA-Z0-9$_]+)\\[(\\d+)]\\("), Pattern.compile("[a-zA-Z0-9$_]=\"nn\"\\[\\+[a-zA-Z0-9$_]+\\.[a-zA-Z0-9$_]+],[a-zA-Z0-9$_]+\\([a-zA-Z0-9$_]+\\),[a-zA-Z0-9$_]+=[a-zA-Z0-9$_]+\\.[a-zA-Z0-9$_]+\\[[a-zA-Z0-9$_]+]\\|\\|null\\)&&\\([a-zA-Z0-9$_]+=([a-zA-Z0-9$_]+)\\[(\\d+)]"), Pattern.compile("[a-zA-Z0-9$_]=\"nn\"\\[\\+[a-zA-Z0-9$_]+\\.[a-zA-Z0-9$_]+],[a-zA-Z0-9$_]+=[a-zA-Z0-9$_]+\\.get\\([a-zA-Z0-9$_]+\\)\\).+\\|\\|([a-zA-Z0-9$_]+)\\(\"\"\\)"), Pattern.compile("[a-zA-Z0-9$_]=\"nn\"\\[\\+[a-zA-Z0-9$_]+\\.[a-zA-Z0-9$_]+],[a-zA-Z0-9$_]+=[a-zA-Z0-9$_]+\\.get\\([a-zA-Z0-9$_]+\\)\\)&&\\([a-zA-Z0-9$_]+=([a-zA-Z0-9$_]+)\\[(\\d+)]"), Pattern.compile("\\([a-zA-Z0-9$_]=String\\.fromCharCode\\(110\\),[a-zA-Z0-9$_]=[a-zA-Z0-9$_]\\.get\\([a-zA-Z0-9$_]\\)\\)&&\\([a-zA-Z0-9$_]=([a-zA-Z0-9$_]+)(?:\\[(\\d+)])?\\([a-zA-Z0-9$_]\\)"), Pattern.compile("\\.get\\(\"n\"\\)\\)&&\\([a-zA-Z0-9$_]=([a-zA-Z0-9$_]+)(?:\\[(\\d+)])?\\([a-zA-Z0-9$_]\\)")};

    public static String a(String str, String str2) {
        try {
            return d(str, str2);
        } catch (Exception unused) {
            return e(str, str2);
        }
    }

    public static String b(String str) {
        try {
            Matcher e = RegexParser.e(b, str);
            String group = e.group(1);
            if (e.groupCount() == 1) {
                return group;
            }
            int parseInt = Integer.parseInt(e.group(2));
            String replace = group.replace("$", "\\$");
            return RegexParser.d(Pattern.compile("var " + Pattern.quote(replace) + "\\s*=\\s*\\[(.+?)][;,]"), str).split(RequestTimeModel.DELIMITER)[parseInt];
        } catch (ParsingException e2) {
            throw new ParsingException("Could not find deobfuscation function with any of the known patterns in the base JavaScript player code", e2);
        }
    }

    public static String c(String str) {
        try {
            return RegexParser.d(a, str);
        } catch (RegexParser.RegexException unused) {
            return null;
        }
    }

    public static String d(String str, String str2) {
        String str3;
        return (str2 + "=function") + zs3.a(str, str3) + ";";
    }

    public static String e(String str, String str2) {
        Pattern compile = Pattern.compile(Pattern.quote(str2) + "=\\s*function([\\S\\s]*?\\}\\s*return [\\w$]+?\\.join\\(\"\"\\)\\s*\\};)", 32);
        return f("function " + str2 + RegexParser.d(compile, str));
    }

    public static String f(String str) {
        try {
            at3.a(str);
            return str;
        } catch (Exception e) {
            throw new ParsingException("validateFunction fail", e);
        }
    }
}
