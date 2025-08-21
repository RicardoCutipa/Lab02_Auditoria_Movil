package o;

import java.net.URL;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public final class ll8 {
    public final String a;
    public final URL b;
    public final String c;

    public ll8(String str, URL url, String str2) {
        this.a = str;
        this.b = url;
        this.c = str2;
    }

    public static ll8 a(String str, URL url, String str2) {
        bi9.e(str, "VendorKey is null or empty");
        bi9.c(url, "ResourceURL is null");
        bi9.e(str2, "VerificationParameters is null or empty");
        return new ll8(str, url, str2);
    }

    public URL b() {
        return this.b;
    }

    public String c() {
        return this.a;
    }

    public String d() {
        return this.c;
    }

    public JSONObject e() {
        JSONObject jSONObject = new JSONObject();
        sg9.h(jSONObject, "vendorKey", this.a);
        sg9.h(jSONObject, "resourceUrl", this.b.toString());
        sg9.h(jSONObject, "verificationParameters", this.c);
        return jSONObject;
    }
}
