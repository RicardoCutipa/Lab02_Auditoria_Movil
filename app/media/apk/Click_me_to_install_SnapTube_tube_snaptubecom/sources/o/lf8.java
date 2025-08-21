package o;

import android.net.Uri;
import java.io.File;
/* loaded from: classes.dex */
public abstract class lf8 {
    public static final File a(Uri uri) {
        cr3.f(uri, "<this>");
        if (cr3.a(uri.getScheme(), "file")) {
            String path = uri.getPath();
            if (path != null) {
                return new File(path);
            }
            throw new IllegalArgumentException(("Uri path is null: " + uri).toString());
        }
        throw new IllegalArgumentException(("Uri lacks 'file' scheme: " + uri).toString());
    }
}
