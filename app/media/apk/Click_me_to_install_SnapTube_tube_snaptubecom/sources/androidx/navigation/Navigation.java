package androidx.navigation;

import android.view.View;
import android.view.ViewParent;
import com.mbridge.msdk.MBridgeConstans;
import java.lang.ref.WeakReference;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.cr3;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public final class Navigation {
    public static final Navigation a = new Navigation();

    public static final NavController b(View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        NavController c = a.c(view);
        if (c != null) {
            return c;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }

    public static final void e(View view, NavController navController) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        view.setTag(R$id.nav_controller_view_tag, navController);
    }

    public final NavController c(View view) {
        return (NavController) SequencesKt___SequencesKt.q(SequencesKt___SequencesKt.y(SequencesKt__SequencesKt.h(view, new vu2() { // from class: androidx.navigation.Navigation$findViewNavController$1
            @Override // o.vu2
            @Nullable
            public final View invoke(@NotNull View view2) {
                cr3.f(view2, "it");
                ViewParent parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new vu2() { // from class: androidx.navigation.Navigation$findViewNavController$2
            @Override // o.vu2
            @Nullable
            public final NavController invoke(@NotNull View view2) {
                NavController d;
                cr3.f(view2, "it");
                d = Navigation.a.d(view2);
                return d;
            }
        }));
    }

    public final NavController d(View view) {
        Object tag = view.getTag(R$id.nav_controller_view_tag);
        if (tag instanceof WeakReference) {
            return (NavController) ((WeakReference) tag).get();
        }
        if (tag instanceof NavController) {
            return (NavController) tag;
        }
        return null;
    }
}
