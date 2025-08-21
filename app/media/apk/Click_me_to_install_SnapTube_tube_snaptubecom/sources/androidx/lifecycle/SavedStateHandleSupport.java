package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.n;
import androidx.savedstate.a;
import o.cr3;
import o.dr6;
import o.fm3;
import o.gr6;
import o.nt8;
import o.ve6;
import o.vu2;
import o.x71;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes.dex */
public abstract class SavedStateHandleSupport {
    public static final x71.b a = new b();
    public static final x71.b b = new c();
    public static final x71.b c = new a();

    /* loaded from: classes.dex */
    public static final class a implements x71.b {
    }

    /* loaded from: classes.dex */
    public static final class b implements x71.b {
    }

    /* loaded from: classes.dex */
    public static final class c implements x71.b {
    }

    public static final k a(x71 x71Var) {
        cr3.f(x71Var, "<this>");
        gr6 gr6Var = (gr6) x71Var.a(a);
        if (gr6Var != null) {
            nt8 nt8Var = (nt8) x71Var.a(b);
            if (nt8Var != null) {
                Bundle bundle = (Bundle) x71Var.a(c);
                String str = (String) x71Var.a(n.c.c);
                if (str != null) {
                    return b(gr6Var, nt8Var, str, bundle);
                }
                throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_KEY`");
            }
            throw new IllegalArgumentException("CreationExtras must have a value by `VIEW_MODEL_STORE_OWNER_KEY`");
        }
        throw new IllegalArgumentException("CreationExtras must have a value by `SAVED_STATE_REGISTRY_OWNER_KEY`");
    }

    public static final k b(gr6 gr6Var, nt8 nt8Var, String str, Bundle bundle) {
        SavedStateHandlesProvider d = d(gr6Var);
        dr6 e = e(nt8Var);
        k kVar = (k) e.s().get(str);
        if (kVar == null) {
            k a2 = k.f.a(d.b(str), bundle);
            e.s().put(str, a2);
            return a2;
        }
        return kVar;
    }

    public static final void c(gr6 gr6Var) {
        cr3.f(gr6Var, "<this>");
        Lifecycle.State b2 = gr6Var.getLifecycle().b();
        if (b2 != Lifecycle.State.INITIALIZED && b2 != Lifecycle.State.CREATED) {
            throw new IllegalArgumentException("Failed requirement.".toString());
        }
        if (gr6Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider") == null) {
            SavedStateHandlesProvider savedStateHandlesProvider = new SavedStateHandlesProvider(gr6Var.getSavedStateRegistry(), (nt8) gr6Var);
            gr6Var.getSavedStateRegistry().h("androidx.lifecycle.internal.SavedStateHandlesProvider", savedStateHandlesProvider);
            gr6Var.getLifecycle().a(new SavedStateHandleAttacher(savedStateHandlesProvider));
        }
    }

    public static final SavedStateHandlesProvider d(gr6 gr6Var) {
        SavedStateHandlesProvider savedStateHandlesProvider;
        cr3.f(gr6Var, "<this>");
        a.c c2 = gr6Var.getSavedStateRegistry().c("androidx.lifecycle.internal.SavedStateHandlesProvider");
        if (c2 instanceof SavedStateHandlesProvider) {
            savedStateHandlesProvider = (SavedStateHandlesProvider) c2;
        } else {
            savedStateHandlesProvider = null;
        }
        if (savedStateHandlesProvider != null) {
            return savedStateHandlesProvider;
        }
        throw new IllegalStateException("enableSavedStateHandles() wasn't called prior to createSavedStateHandle() call");
    }

    public static final dr6 e(nt8 nt8Var) {
        cr3.f(nt8Var, "<this>");
        fm3 fm3Var = new fm3();
        fm3Var.a(ve6.b(dr6.class), new vu2() { // from class: androidx.lifecycle.SavedStateHandleSupport$savedStateHandlesVM$1$1
            @Override // o.vu2
            @NotNull
            public final dr6 invoke(@NotNull x71 x71Var) {
                cr3.f(x71Var, "$this$initializer");
                return new dr6();
            }
        });
        return (dr6) new n(nt8Var, fm3Var.b()).b("androidx.lifecycle.internal.SavedStateHandlesVM", dr6.class);
    }
}
