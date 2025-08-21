package androidx.lifecycle;

import android.view.View;
import android.view.ViewParent;
import androidx.lifecycle.runtime.R$id;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.cr3;
import o.j24;
import o.vu2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes.dex */
public abstract class ViewTreeLifecycleOwner {
    public static final j24 a(View view) {
        cr3.f(view, "<this>");
        return (j24) SequencesKt___SequencesKt.q(SequencesKt___SequencesKt.y(SequencesKt__SequencesKt.h(view, new vu2() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$1
            @Override // o.vu2
            @Nullable
            public final View invoke(@NotNull View view2) {
                cr3.f(view2, "currentView");
                ViewParent parent = view2.getParent();
                if (parent instanceof View) {
                    return (View) parent;
                }
                return null;
            }
        }), new vu2() { // from class: androidx.lifecycle.ViewTreeLifecycleOwner$findViewTreeLifecycleOwner$2
            @Override // o.vu2
            @Nullable
            public final j24 invoke(@NotNull View view2) {
                cr3.f(view2, "viewParent");
                Object tag = view2.getTag(R$id.view_tree_lifecycle_owner);
                if (tag instanceof j24) {
                    return (j24) tag;
                }
                return null;
            }
        }));
    }

    public static final void b(View view, j24 j24Var) {
        cr3.f(view, "<this>");
        view.setTag(R$id.view_tree_lifecycle_owner, j24Var);
    }
}
