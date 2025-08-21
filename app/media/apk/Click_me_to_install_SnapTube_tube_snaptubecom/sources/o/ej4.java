package o;

import android.app.Activity;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.Set;
/* loaded from: classes5.dex */
public final class ej4 {
    public final WeakReference a;
    public final WeakReference b;

    public ej4(Activity activity) {
        this(activity, null);
    }

    public static ej4 c(Activity activity) {
        return new ej4(activity);
    }

    public static ej4 d(Fragment fragment) {
        return new ej4(fragment);
    }

    public b27 a(Set set) {
        return b(set, true);
    }

    public b27 b(Set set, boolean z) {
        return new b27(this, set, z);
    }

    public Activity e() {
        return (Activity) this.a.get();
    }

    public Fragment f() {
        WeakReference weakReference = this.b;
        if (weakReference != null) {
            return (Fragment) weakReference.get();
        }
        return null;
    }

    public ej4(Fragment fragment) {
        this(fragment.getActivity(), fragment);
    }

    public ej4(Activity activity, Fragment fragment) {
        this.a = new WeakReference(activity);
        this.b = new WeakReference(fragment);
    }
}
