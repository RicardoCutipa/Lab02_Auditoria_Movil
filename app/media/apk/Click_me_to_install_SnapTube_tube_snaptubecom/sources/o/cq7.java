package o;

import android.webkit.URLUtil;
import kotlin.text.Regex;
/* loaded from: classes3.dex */
public abstract class cq7 {
    public static final Regex a = new Regex("[\r\n]+");

    public static final boolean a(String str) {
        cr3.f(str, "<this>");
        return URLUtil.isNetworkUrl(str);
    }
}
