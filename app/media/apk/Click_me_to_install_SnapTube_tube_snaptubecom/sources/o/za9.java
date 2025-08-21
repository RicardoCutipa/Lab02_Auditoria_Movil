package o;

import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import com.snaptube.extractor.pluginlib.utils.RegexParser;
import java.util.regex.Pattern;
import o.hu5;
/* loaded from: classes3.dex */
public abstract class za9 {
    public static final lf6[] a = {new lf6("\\b([a-zA-Z0-9_$]+)&&\\((\\1)=([a-zA-Z0-9_$]{2,})\\(decodeURIComponent\\((\\1)\\)\\)", 3), new lf6("\\bm=([a-zA-Z0-9$]{2,})\\(decodeURIComponent\\(h\\.s\\)\\)", 1), new lf6("\\bc&&\\(c=([a-zA-Z0-9$]{2,})\\(decodeURIComponent\\(c\\)\\)", 1), new lf6("(?:\\b|[^a-zA-Z0-9$])([a-zA-Z0-9$]{2,})\\s*=\\s*function\\(\\s*a\\s*\\)\\s*\\{\\s*a\\s*=\\s*a\\.split\\(\\s*\"\"\\s*\\)", 1), new lf6("([\\w$]+)\\s*=\\s*function\\((\\w+)\\)\\{\\s*\\2=\\s*\\2\\.split\\(\"\"\\)\\s*;", 1)};

    public static String a(String str, String str2) {
        String str3;
        return (str2 + "=function") + zs3.a(str, str3);
    }

    public static String b(String str, String str2) {
        String str3 = "(" + Pattern.quote(str2) + "=function\\([a-zA-Z0-9_]+\\)\\{.+?\\})";
        return "var " + RegexParser.c(str3, str);
    }

    public static String c(String str) {
        String b;
        hu5.a c;
        try {
            String d = d(str);
            try {
                b = a(str, d);
            } catch (Exception unused) {
                b = b(str, d);
            }
            at3.a(b);
            String str2 = e(str, RegexParser.c(";([A-Za-z0-9_\\$]{2,})(?:\\...\\(|\\[)", b)) + b + ";" + ("function deobfuscate(a){return " + d + "(a);}");
            if (hu5.c(str).a != null) {
                return c.a + ";" + str2;
            }
            return str2;
        } catch (Exception e) {
            throw new ParsingException("Could not parse deobfuscation function", e);
        }
    }

    public static String d(String str) {
        lf6[] lf6VarArr;
        RegexParser.RegexException regexException = null;
        for (lf6 lf6Var : a) {
            try {
                return RegexParser.a(lf6Var.a, str, lf6Var.b);
            } catch (RegexParser.RegexException e) {
                if (regexException == null) {
                    regexException = e;
                }
            }
        }
        throw new ParsingException("Could not find deobfuscation function with any of the known patterns", regexException);
    }

    public static String e(String str, String str2) {
        return RegexParser.c("(var " + Pattern.quote(str2) + "=\\{(?>.|\\n)+?\\}\\};)", str).replace("\n", "");
    }

    public static String f(String str) {
        try {
            return RegexParser.c("signatureTimestamp[=:](\\d+)", str);
        } catch (ParsingException e) {
            throw new ParsingException("Could not extract signature timestamp from JavaScript code", e);
        }
    }
}
