package o;

import android.content.Context;
import android.content.res.Resources;
import android.net.Uri;
import java.util.List;
/* loaded from: classes.dex */
public final class ak6 implements bi4 {
    public final Context a;

    public ak6(Context context) {
        cr3.f(context, "context");
        this.a = context;
    }

    @Override // o.bi4
    /* renamed from: c */
    public boolean a(Uri uri) {
        String authority;
        cr3.f(uri, "data");
        if (cr3.a(uri.getScheme(), "android.resource") && (authority = uri.getAuthority()) != null && !wq7.A(authority)) {
            List<String> pathSegments = uri.getPathSegments();
            cr3.e(pathSegments, "data.pathSegments");
            if (pathSegments.size() == 2) {
                return true;
            }
        }
        return false;
    }

    @Override // o.bi4
    /* renamed from: d */
    public Uri b(Uri uri) {
        cr3.f(uri, "data");
        String authority = uri.getAuthority();
        if (authority == null) {
            authority = "";
        }
        Resources resourcesForApplication = this.a.getPackageManager().getResourcesForApplication(authority);
        cr3.e(resourcesForApplication, "context.packageManager.getResourcesForApplication(packageName)");
        List<String> pathSegments = uri.getPathSegments();
        cr3.e(pathSegments, "pathSegments");
        boolean z = false;
        int identifier = resourcesForApplication.getIdentifier(pathSegments.get(1), pathSegments.get(0), authority);
        if (identifier != 0) {
            z = true;
        }
        if (z) {
            Uri parse = Uri.parse("android.resource://" + authority + '/' + identifier);
            cr3.e(parse, "parse(this)");
            return parse;
        }
        throw new IllegalStateException(cr3.o("Invalid android.resource URI: ", uri).toString());
    }
}
