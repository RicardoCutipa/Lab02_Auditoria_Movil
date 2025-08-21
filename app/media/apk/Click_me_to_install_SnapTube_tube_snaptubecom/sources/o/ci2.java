package o;

import android.net.Uri;
import java.io.File;
/* loaded from: classes.dex */
public final class ci2 implements bi4 {
    @Override // o.bi4
    /* renamed from: c */
    public boolean a(Uri uri) {
        String c;
        cr3.f(uri, "data");
        if (cr3.a(uri.getScheme(), "file") && (c = f.c(uri)) != null && !cr3.a(c, "android_asset")) {
            return true;
        }
        return false;
    }

    @Override // o.bi4
    /* renamed from: d */
    public File b(Uri uri) {
        cr3.f(uri, "data");
        return lf8.a(uri);
    }
}
