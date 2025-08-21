package o;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
/* loaded from: classes4.dex */
public class ws2 {
    public static void a(AppCompatActivity appCompatActivity, int i, Fragment fragment) {
        if (vv7.U(appCompatActivity)) {
            appCompatActivity.getSupportFragmentManager().beginTransaction().add(i, fragment).commitNow();
        }
    }

    public static boolean b(FragmentManager fragmentManager, String str) {
        Fragment findFragmentByTag;
        if (fragmentManager == null || (findFragmentByTag = fragmentManager.findFragmentByTag(str)) == null || !findFragmentByTag.isVisible()) {
            return false;
        }
        return true;
    }

    public static void c(FragmentManager fragmentManager, int i, Fragment fragment, String str) {
        fragmentManager.beginTransaction().replace(i, fragment, str).commitNow();
    }
}
