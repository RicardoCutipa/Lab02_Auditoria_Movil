package o;

import android.os.Build;
import android.text.TextUtils;
import android.util.Pair;
import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
/* loaded from: classes3.dex */
public class na1 extends com.snaptube.extractor.pluginlib.sites.youtube.deobfuscation.a {
    public static final Pattern d = Pattern.compile("(?:\\.get\\(\"n\"\\)\\)&&\\(b=|(?:b=String\\.fromCharCode\\(110\\)|(?<stridx>[a-zA-Z0-9_$.]+)&&\\(b=\"nn\"\\[\\+(\\1)\\])(?:,[a-zA-Z0-9_$]+\\(a\\))?,c=a\\.(?:get\\(b\\)|[a-zA-Z0-9_$]+\\[b\\]\\|\\|null)\\)&&\\(c=|\\b(?<var>[a-zA-Z0-9_$]+)=)(?<nfunc>[a-zA-Z0-9_$]+)(?:\\[(?<idx>\\d+)\\])?\\([a-zA-Z]\\)", 32);
    public static final Pattern e = Pattern.compile("(?:\\.get\\(\"n\"\\)\\)&&\\(b=|(?:b=String\\.fromCharCode\\(110\\)|(?<stridx>[a-zA-Z0-9_$.]+)&&\\(b=\"nn\"\\[\\+(\\1)\\])(?:,[a-zA-Z0-9_$]+\\(a\\))?,c=a\\.(?:get\\(b\\)|[a-zA-Z0-9_$]+\\[b\\]\\|\\|null)\\)&&\\(c=|\\b(?<var>[a-zA-Z0-9_$]+)=)(?<nfunc>[a-zA-Z0-9_$]+)(?:\\[(?<idx>\\d+)\\])?\\([a-zA-Z]\\)(,[a-zA-Z0-9_$]+\\.set\\((?:\"n+\"|[a-zA-Z0-9_$]+)\\,(\\3)\\))", 32);
    public static final Pattern f = Pattern.compile(";\\s*([a-zA-Z0-9_$]+)\\s*=\\s*function\\([a-zA-Z0-9_$]+\\)\\s*\\{(?:(?!\\};).)+?return\\s*[\"'][\\w-]+_w8_[\"']\\s*\\+\\s*[a-zA-Z0-9_$]+", 32);

    @Override // com.snaptube.extractor.pluginlib.sites.youtube.deobfuscation.a, o.kk1
    public /* bridge */ /* synthetic */ String a(String str, String str2) {
        return super.a(str, str2);
    }

    @Override // com.snaptube.extractor.pluginlib.sites.youtube.deobfuscation.a
    public String c(String str) {
        return e(str);
    }

    public final String e(String str) {
        Pair g = g(str);
        if (((Integer) g.second).intValue() < 0) {
            return (String) g.first;
        }
        Matcher matcher = Pattern.compile("var " + ((String) g.first) + "\\s*=\\s*(\\[.+?])\\s*[,;]").matcher(str);
        if (matcher.find()) {
            String group = matcher.group(1);
            if (!TextUtils.isEmpty(group)) {
                try {
                    return new JSONArray(group).getString(((Integer) g.second).intValue());
                } catch (JSONException e2) {
                    throw new RuntimeException(e2);
                }
            }
        }
        throw new ParsingException("dlp function name not found!");
    }

    public final Pair f(String str) {
        int i;
        String group;
        String group2;
        String group3;
        Matcher matcher = d.matcher(str);
        String str2 = null;
        String str3 = null;
        while (true) {
            if (!matcher.find()) {
                break;
            }
            group = matcher.group("var");
            group2 = matcher.group("nfunc");
            group3 = matcher.group("idx");
            if (!TextUtils.isEmpty(group)) {
                String substring = str.substring(matcher.end(), str.indexOf("};", matcher.end()));
                Matcher matcher2 = e.matcher(matcher.group() + substring);
                if (matcher2.find()) {
                    str2 = matcher2.group("nfunc");
                    str3 = matcher2.group("idx");
                    break;
                }
                str3 = group3;
            } else {
                str2 = group2;
                str3 = group3;
                break;
            }
        }
        if (!TextUtils.isEmpty(str3)) {
            i = Integer.parseInt(str3);
        } else {
            i = -1;
        }
        if (!TextUtils.isEmpty(str2)) {
            return new Pair(str2, Integer.valueOf(i));
        }
        throw new ParsingException("function name first match fail");
    }

    public final Pair g(String str) {
        if (Build.VERSION.SDK_INT >= 26) {
            try {
                return f(str);
            } catch (Exception unused) {
            }
        }
        return h(str);
    }

    @Override // o.kk1
    public String getType() {
        return "dlp";
    }

    public final Pair h(String str) {
        Matcher matcher = f.matcher(str);
        if (matcher.find()) {
            return new Pair(matcher.group(1), -1);
        }
        throw new ParsingException("dlp fallback n function find fail");
    }
}
