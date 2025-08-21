package o;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
/* loaded from: classes3.dex */
public abstract class oq2 {
    public static final boolean a(FragmentActivity fragmentActivity) {
        cr3.f(fragmentActivity, "<this>");
        if (!fragmentActivity.isFinishing() && fragmentActivity.getLifecycle().b() != Lifecycle.State.DESTROYED) {
            return true;
        }
        return false;
    }
}
