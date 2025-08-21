package o;

import android.content.Context;
import android.net.Uri;
import android.provider.DocumentsContract;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class xo1 {
    public static final xo1 a = new xo1();

    public final boolean a(Context context, Uri uri) {
        cr3.f(context, "context");
        cr3.f(uri, "treeUri");
        if (!zo1.a(uri)) {
            return false;
        }
        try {
            return DocumentsContract.deleteDocument(context.getContentResolver(), uri);
        } catch (Throwable th) {
            ProductionEnv.logException("DocumentUtils", th);
            return false;
        }
    }
}
