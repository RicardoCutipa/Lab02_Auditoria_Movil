package o;

import android.net.Uri;
import android.text.TextUtils;
import o.iq3;
/* loaded from: classes3.dex */
public class pu4 implements iq3 {
    @Override // o.iq3
    public gk6 intercept(iq3.a aVar) {
        di6 request = aVar.request();
        Uri parse = Uri.parse(request.k().toString());
        String path = parse.getPath();
        if (!path.contains("_url_place_holder")) {
            return aVar.a(aVar.request());
        }
        String queryParameter = parse.getQueryParameter("url");
        Uri.Builder buildUpon = Uri.parse(parse.getScheme() + "://" + parse.getAuthority() + path.replace("_url_place_holder", queryParameter)).buildUpon();
        for (String str : parse.getQueryParameterNames()) {
            if (!TextUtils.equals(str, "url")) {
                for (String str2 : parse.getQueryParameters(str)) {
                    buildUpon.appendQueryParameter(str, str2);
                }
            }
        }
        return aVar.a(request.i().s(buildUpon.build().toString()).b());
    }
}
