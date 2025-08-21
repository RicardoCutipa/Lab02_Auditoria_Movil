package o;

import android.net.Uri;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public abstract class kf8 {
    public static final Uri.Builder a(Uri.Builder builder, String str, String str2) {
        cr3.f(builder, "<this>");
        cr3.f(str, "key");
        if (str2 != null && (!wq7.A(str2))) {
            builder.appendQueryParameter(str, str2);
        }
        return builder;
    }

    public static final Map b(Uri uri) {
        cr3.f(uri, "<this>");
        HashMap hashMap = new HashMap();
        for (String str : uri.getQueryParameterNames()) {
            String queryParameter = uri.getQueryParameter(str);
            if (queryParameter != null) {
                cr3.e(str, "name");
                hashMap.put(str, queryParameter);
            }
        }
        return hashMap;
    }

    public static final Uri.Builder c(Uri.Builder builder, String str, String str2) {
        cr3.f(builder, "<this>");
        cr3.f(str, "key");
        Uri build = builder.build();
        String queryParameter = build.getQueryParameter(str);
        if (queryParameter != null && queryParameter.length() != 0) {
            Uri.Builder clearQuery = build.buildUpon().clearQuery();
            cr3.e(build, "uri");
            for (Map.Entry entry : b(build).entrySet()) {
                String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (cr3.a(str3, str)) {
                    if (str2 != null && str2.length() != 0) {
                        clearQuery.appendQueryParameter(str, str2);
                    }
                } else {
                    clearQuery.appendQueryParameter(str3, str4);
                }
            }
            builder.clearQuery().encodedQuery(clearQuery.build().getEncodedQuery());
            return builder;
        }
        if (str2 != null && str2.length() != 0) {
            builder.appendQueryParameter(str, str2);
        }
        return builder;
    }
}
