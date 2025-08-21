package o;

import android.webkit.WebView;
import com.iab.omid.library.vungle.adsession.AdSessionContextType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes2.dex */
public final class kc {
    public final lm5 a;
    public final WebView b;
    public final List c;
    public final Map d;
    public final String e;
    public final String f;
    public final String g;
    public final AdSessionContextType h;

    public kc(lm5 lm5Var, WebView webView, String str, List list, String str2, String str3, AdSessionContextType adSessionContextType) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new HashMap();
        this.a = lm5Var;
        this.b = webView;
        this.e = str;
        this.h = adSessionContextType;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String uuid = UUID.randomUUID().toString();
                this.d.put(uuid, (ll8) it2.next());
            }
        }
        this.g = str2;
        this.f = str3;
    }

    public static kc a(lm5 lm5Var, WebView webView, String str, String str2) {
        bi9.c(lm5Var, "Partner is null");
        bi9.c(webView, "WebView is null");
        if (str2 != null) {
            bi9.d(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new kc(lm5Var, webView, null, null, str, str2, AdSessionContextType.HTML);
    }

    public static kc b(lm5 lm5Var, String str, List list, String str2, String str3) {
        bi9.c(lm5Var, "Partner is null");
        bi9.c(str, "OM SDK JS script content is null");
        bi9.c(list, "VerificationScriptResources is null");
        if (str3 != null) {
            bi9.d(str3, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new kc(lm5Var, null, str, list, str2, str3, AdSessionContextType.NATIVE);
    }

    public AdSessionContextType c() {
        return this.h;
    }

    public String d() {
        return this.g;
    }

    public String e() {
        return this.f;
    }

    public Map f() {
        return Collections.unmodifiableMap(this.d);
    }

    public String g() {
        return this.e;
    }

    public lm5 h() {
        return this.a;
    }

    public List i() {
        return Collections.unmodifiableList(this.c);
    }

    public WebView j() {
        return this.b;
    }
}
