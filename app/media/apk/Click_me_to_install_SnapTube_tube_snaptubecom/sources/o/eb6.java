package o;

import com.snaptube.extractor.pluginlib.common.QuickDownloadConfigProvider;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.plugin.extension.download.QuickDownloadFormat;
import com.snaptube.plugin.extension.download.QuickDownloadMap;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.premium.configs.Config;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
/* loaded from: classes3.dex */
public final class eb6 {
    public static final eb6 a = new eb6();
    public static List b;

    public final Format a(String str, String str2, String str3, String str4) {
        cr3.f(str, Format.Fields.ALIAS);
        cr3.f(str2, Format.Fields.TAG);
        cr3.f(str3, Format.Fields.MIME);
        return new Format.Builder().f(-1).b(str).h(str2).e(str3).d(str4).a();
    }

    public final List b(String str) {
        Object obj;
        if (str != null && str.length() != 0 && f(str)) {
            if (jb9.g(str)) {
                return ChooseFormatViewModel.u.d();
            }
            List c = c();
            if (c != null) {
                Iterator it2 = c.iterator();
                while (true) {
                    if (it2.hasNext()) {
                        obj = it2.next();
                        QuickDownloadMap quickDownloadMap = (QuickDownloadMap) obj;
                        try {
                            if (Pattern.compile(quickDownloadMap.getRegex()).matcher(str).matches() && (!quickDownloadMap.getFormats().isEmpty())) {
                                break;
                            }
                        } catch (Throwable unused) {
                        }
                    } else {
                        obj = null;
                        break;
                    }
                }
                QuickDownloadMap quickDownloadMap2 = (QuickDownloadMap) obj;
                if (quickDownloadMap2 != null) {
                    ArrayList arrayList = new ArrayList();
                    for (QuickDownloadFormat quickDownloadFormat : quickDownloadMap2.getFormats()) {
                        arrayList.add(a.a(quickDownloadFormat.getAlias(), quickDownloadFormat.getTag(), quickDownloadFormat.getMime(), quickDownloadFormat.getExt()));
                    }
                    return arrayList;
                }
            }
            return vu0.j();
        }
        return vu0.j();
    }

    public final List c() {
        List list = b;
        if (list != null) {
            return list;
        }
        try {
            List f = d03.f(QuickDownloadConfigProvider.getInstance().get(), QuickDownloadMap.class);
            if (f == null) {
                return null;
            }
            b = f;
            return f;
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnExpectedException", th);
            return null;
        }
    }

    public final Pattern d() {
        String str;
        try {
            List c = c();
            if (c != null && !c.isEmpty()) {
                String str2 = "";
                int i = 0;
                for (Object obj : c) {
                    int i2 = i + 1;
                    if (i < 0) {
                        vu0.s();
                    }
                    QuickDownloadMap quickDownloadMap = (QuickDownloadMap) obj;
                    if (i == 0) {
                        str = "(" + quickDownloadMap.getRegex() + ")";
                    } else if (i == c.size() - 1) {
                        str = "|(" + quickDownloadMap.getRegex() + ")";
                    } else {
                        str = "|(" + quickDownloadMap.getRegex() + ")";
                    }
                    str2 = ((Object) str2) + str;
                    i = i2;
                }
                return Pattern.compile(str2);
            }
            return null;
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging("UnexpectedRegexException", th);
            return null;
        }
    }

    public final boolean e(String str) {
        String string = Config.i1().getString("key.disabled_quick_download_regex", "");
        if (str == null || str.length() == 0 || string == null) {
            return false;
        }
        if (string.length() != 0) {
            try {
            } catch (Throwable unused) {
                return false;
            }
        }
        return Pattern.compile(string).matcher(str).matches();
    }

    public final boolean f(String str) {
        Pattern d;
        Matcher matcher;
        if (hb9.r(str) || hb9.x(str)) {
            return false;
        }
        if (jb9.g(str)) {
            return true;
        }
        if (str == null || str.length() == 0 || e(str) || (d = d()) == null || (matcher = d.matcher(str)) == null) {
            return false;
        }
        return matcher.matches();
    }
}
