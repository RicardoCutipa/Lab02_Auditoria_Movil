package o;

import android.app.Activity;
import androidx.fragment.app.Fragment;
/* loaded from: classes3.dex */
public abstract class aa2 {
    public static final v90 a(Fragment fragment, String str, Object obj) {
        cr3.f(fragment, "<this>");
        cr3.f(str, "key");
        return new v90(str, obj);
    }

    public static /* synthetic */ v90 b(Fragment fragment, String str, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return a(fragment, str, obj);
    }

    public static final v90 c(Activity activity, String str, Object obj) {
        cr3.f(activity, "<this>");
        cr3.f(str, "key");
        return new v90(str, obj);
    }

    public static /* synthetic */ v90 d(Activity activity, String str, Object obj, int i, Object obj2) {
        if ((i & 2) != 0) {
            obj = null;
        }
        return c(activity, str, obj);
    }
}
