package androidx.fragment.app;

import android.view.View;
import androidx.annotation.NonNull;
import androidx.core.app.e;
import androidx.transition.c;
import java.util.ArrayList;
import o.mt;
/* loaded from: classes.dex */
class FragmentTransition {
    static final FragmentTransitionImpl PLATFORM_IMPL = new FragmentTransitionCompat21();
    static final FragmentTransitionImpl SUPPORT_IMPL = resolveSupportImpl();

    private FragmentTransition() {
    }

    public static void callSharedElementStartEnd(Fragment fragment, Fragment fragment2, boolean z, mt mtVar, boolean z2) {
        e enterTransitionCallback;
        int size;
        if (z) {
            enterTransitionCallback = fragment2.getEnterTransitionCallback();
        } else {
            enterTransitionCallback = fragment.getEnterTransitionCallback();
        }
        if (enterTransitionCallback != null) {
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (mtVar == null) {
                size = 0;
            } else {
                size = mtVar.size();
            }
            for (int i = 0; i < size; i++) {
                arrayList2.add((String) mtVar.j(i));
                arrayList.add((View) mtVar.n(i));
            }
            if (z2) {
                enterTransitionCallback.g(arrayList2, arrayList, null);
            } else {
                enterTransitionCallback.f(arrayList2, arrayList, null);
            }
        }
    }

    public static String findKeyForValue(mt mtVar, String str) {
        int size = mtVar.size();
        for (int i = 0; i < size; i++) {
            if (str.equals(mtVar.n(i))) {
                return (String) mtVar.j(i);
            }
        }
        return null;
    }

    private static FragmentTransitionImpl resolveSupportImpl() {
        try {
            return (FragmentTransitionImpl) c.class.getDeclaredConstructor(null).newInstance(null);
        } catch (Exception unused) {
            return null;
        }
    }

    public static void retainValues(@NonNull mt mtVar, @NonNull mt mtVar2) {
        for (int size = mtVar.size() - 1; size >= 0; size--) {
            if (!mtVar2.containsKey((String) mtVar.n(size))) {
                mtVar.l(size);
            }
        }
    }

    public static void setViewVisibility(ArrayList<View> arrayList, int i) {
        if (arrayList == null) {
            return;
        }
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            arrayList.get(size).setVisibility(i);
        }
    }

    public static boolean supportsTransition() {
        if (PLATFORM_IMPL == null && SUPPORT_IMPL == null) {
            return false;
        }
        return true;
    }
}
