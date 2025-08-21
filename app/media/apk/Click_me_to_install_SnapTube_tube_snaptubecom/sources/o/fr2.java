package o;

import androidx.fragment.app.Fragment;
import androidx.navigation.NavController;
import androidx.navigation.fragment.NavHostFragment;
/* loaded from: classes.dex */
public abstract class fr2 {
    public static final NavController a(Fragment fragment) {
        cr3.f(fragment, "<this>");
        return NavHostFragment.g.c(fragment);
    }
}
