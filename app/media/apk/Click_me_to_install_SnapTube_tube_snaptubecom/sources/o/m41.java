package o;

import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public abstract class m41 {
    public static void a(ContentResolver contentResolver, Uri uri, ContentObserver contentObserver) {
        if (contentResolver == null) {
            return;
        }
        try {
            contentResolver.notifyChange(uri, contentObserver);
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("DeadSystemException", e);
        }
    }
}
