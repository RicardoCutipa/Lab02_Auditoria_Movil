package o;

import android.content.Context;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public class fk2 {
    public static boolean a(Context context) {
        if (rj2.p(context) == null) {
            ProductionEnv.i("FirebaseInitHelper", "FirebaseApp initialization unsuccessful");
            return false;
        }
        ProductionEnv.i("FirebaseInitHelper", "FirebaseApp initialization successful");
        return true;
    }
}
