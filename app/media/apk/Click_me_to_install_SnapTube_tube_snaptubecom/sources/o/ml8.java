package o;

import java.net.URL;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class ml8 {
    public final String a;
    public final URL b;
    public final String c;

    public ml8(String str, URL url, String str2) {
        this.a = str;
        this.b = url;
        this.c = str2;
    }

    public static ml8 a(String str, URL url, String str2) {
        zh9.e(str, "VendorKey is null or empty");
        zh9.c(url, "ResourceURL is null");
        zh9.e(str2, "VerificationParameters is null or empty");
        return new ml8(str, url, str2);
    }

    public static ml8 b(URL url) {
        zh9.c(url, "ResourceURL is null");
        return new ml8(null, url, null);
    }

    public URL c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public String e() {
        return this.c;
    }

    public JSONObject f() {
        JSONObject jSONObject = new JSONObject();
        ng9.h(jSONObject, "vendorKey", this.a);
        ng9.h(jSONObject, "resourceUrl", this.b.toString());
        ng9.h(jSONObject, "verificationParameters", this.c);
        return jSONObject;
    }
}
