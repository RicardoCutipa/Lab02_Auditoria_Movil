package o;

import android.webkit.WebView;
import com.iab.omid.library.mmadbridge.adsession.AdSessionContextType;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.UUID;
/* loaded from: classes2.dex */
public final class lc {
    public final mm5 a;
    public final WebView b;
    public final List c;
    public final Map d;
    public final String e;
    public final String f;
    public final String g;
    public final AdSessionContextType h;

    public lc(mm5 mm5Var, WebView webView, String str, List list, String str2, String str3, AdSessionContextType adSessionContextType) {
        ArrayList arrayList = new ArrayList();
        this.c = arrayList;
        this.d = new HashMap();
        this.a = mm5Var;
        this.b = webView;
        this.e = str;
        this.h = adSessionContextType;
        if (list != null) {
            arrayList.addAll(list);
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                String uuid = UUID.randomUUID().toString();
                this.d.put(uuid, (ml8) it2.next());
            }
        }
        this.g = str2;
        this.f = str3;
    }

    public static lc a(mm5 mm5Var, WebView webView, String str, String str2) {
        zh9.c(mm5Var, "Partner is null");
        zh9.c(webView, "WebView is null");
        if (str2 != null) {
            zh9.d(str2, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new lc(mm5Var, webView, null, null, str, str2, AdSessionContextType.HTML);
    }

    public static lc b(mm5 mm5Var, String str, List list, String str2, String str3) {
        zh9.c(mm5Var, "Partner is null");
        zh9.c(str, "OM SDK JS script content is null");
        zh9.c(list, "VerificationScriptResources is null");
        if (str3 != null) {
            zh9.d(str3, 256, "CustomReferenceData is greater than 256 characters");
        }
        return new lc(mm5Var, null, str, list, str2, str3, AdSessionContextType.NATIVE);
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

    public mm5 h() {
        return this.a;
    }

    public List i() {
        return Collections.unmodifiableList(this.c);
    }

    public WebView j() {
        return this.b;
    }
}
