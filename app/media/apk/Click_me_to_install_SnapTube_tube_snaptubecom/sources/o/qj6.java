package o;

import android.content.Context;
import android.content.pm.PackageManager;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import java.util.List;
/* loaded from: classes.dex */
public class qj6 implements oj6 {
    public static final ej5 b = ej5.e("com.bumptech.glide.load.resource.bitmap.Downsampler.Theme");
    public final Context a;

    public qj6(Context context) {
        this.a = context.getApplicationContext();
    }

    @Override // o.oj6
    /* renamed from: c */
    public jj6 a(Uri uri, int i, int i2, pj5 pj5Var) {
        boolean z;
        Drawable a;
        String authority = uri.getAuthority();
        Context d = d(uri, authority);
        int g = g(d, uri);
        Resources.Theme theme = (Resources.Theme) pj5Var.a(b);
        if (!d.getPackageName().equals(authority) && theme != null) {
            z = false;
        } else {
            z = true;
        }
        w16.a(z, "Can't get a theme from another package");
        if (theme == null) {
            a = nw1.b(this.a, d, g);
        } else {
            a = nw1.a(this.a, g, theme);
        }
        return m55.f(a);
    }

    public final Context d(Uri uri, String str) {
        if (str.equals(this.a.getPackageName())) {
            return this.a;
        }
        try {
            return this.a.createPackageContext(str, 0);
        } catch (PackageManager.NameNotFoundException e) {
            if (str.contains(this.a.getPackageName())) {
                return this.a;
            }
            throw new IllegalArgumentException("Failed to obtain context or unrecognized Uri format for: " + uri, e);
        }
    }

    public final int e(Uri uri) {
        try {
            return Integer.parseInt(uri.getPathSegments().get(0));
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException("Unrecognized Uri format: " + uri, e);
        }
    }

    public final int f(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        String authority = uri.getAuthority();
        String str = pathSegments.get(0);
        String str2 = pathSegments.get(1);
        int identifier = context.getResources().getIdentifier(str2, str, authority);
        if (identifier == 0) {
            identifier = Resources.getSystem().getIdentifier(str2, str, "android");
        }
        if (identifier != 0) {
            return identifier;
        }
        throw new IllegalArgumentException("Failed to find resource id for: " + uri);
    }

    public final int g(Context context, Uri uri) {
        List<String> pathSegments = uri.getPathSegments();
        if (pathSegments.size() == 2) {
            return f(context, uri);
        }
        if (pathSegments.size() == 1) {
            return e(uri);
        }
        throw new IllegalArgumentException("Unrecognized Uri format: " + uri);
    }

    @Override // o.oj6
    /* renamed from: h */
    public boolean b(Uri uri, pj5 pj5Var) {
        return uri.getScheme().equals("android.resource");
    }
}
