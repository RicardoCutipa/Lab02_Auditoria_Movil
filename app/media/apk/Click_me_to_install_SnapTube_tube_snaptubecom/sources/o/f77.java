package o;

import android.text.TextUtils;
import android.webkit.URLUtil;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class f77 {
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public boolean g;

    public static f77 h(JSONObject jSONObject) {
        f77 f77Var = new f77();
        f77Var.o(jSONObject.optString("linkUrl", null));
        f77Var.n(jSONObject.optString("title", null));
        f77Var.i(jSONObject.optString(CampaignEx.JSON_KEY_DESC, null));
        f77Var.l(jSONObject.optString("imgUrl", null));
        f77Var.k(jSONObject.optString("from", null));
        f77Var.j(jSONObject.optString("fileName", null));
        f77Var.m(jSONObject.optBoolean("shareApk", false));
        return f77Var;
    }

    public String a() {
        return this.c;
    }

    public String b() {
        return this.f;
    }

    public String c() {
        return this.e;
    }

    public String d() {
        return this.d;
    }

    public String e() {
        return this.b;
    }

    public String f() {
        return this.a;
    }

    public boolean g() {
        return this.g;
    }

    public final void i(String str) {
        this.c = str;
    }

    public void j(String str) {
        this.f = str;
    }

    public void k(String str) {
        this.e = str;
    }

    public final void l(String str) {
        this.d = str;
    }

    public void m(boolean z) {
        this.g = z;
    }

    public void n(String str) {
        this.b = str;
    }

    public void o(String str) {
        this.a = str;
    }

    public boolean p() {
        if (TextUtils.isEmpty(this.d)) {
            return true;
        }
        return URLUtil.isValidUrl(this.d);
    }

    public String toString() {
        return "ShareEntity{url='" + this.a + "', title='" + this.b + "', desc='" + this.c + "', imgUrl='" + this.d + "', from='" + this.e + "', fileName='" + this.f + "', needShareApk='" + this.g + "'}";
    }
}
