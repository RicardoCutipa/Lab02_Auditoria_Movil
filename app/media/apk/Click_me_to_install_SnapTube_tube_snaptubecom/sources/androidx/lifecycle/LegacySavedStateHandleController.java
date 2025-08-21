package androidx.lifecycle;

import android.os.Bundle;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LegacySavedStateHandleController;
import androidx.lifecycle.Lifecycle;
import androidx.savedstate.a;
import o.cr3;
import o.gr6;
import o.gt8;
import o.j24;
import o.mt8;
import o.nt8;
/* loaded from: classes.dex */
public final class LegacySavedStateHandleController {
    public static final LegacySavedStateHandleController a = new LegacySavedStateHandleController();

    /* loaded from: classes.dex */
    public static final class a implements a.InterfaceC0049a {
        @Override // androidx.savedstate.a.InterfaceC0049a
        public void a(gr6 gr6Var) {
            cr3.f(gr6Var, "owner");
            if (gr6Var instanceof nt8) {
                mt8 viewModelStore = ((nt8) gr6Var).getViewModelStore();
                androidx.savedstate.a savedStateRegistry = gr6Var.getSavedStateRegistry();
                for (String str : viewModelStore.c()) {
                    gt8 b = viewModelStore.b(str);
                    cr3.c(b);
                    LegacySavedStateHandleController.a(b, savedStateRegistry, gr6Var.getLifecycle());
                }
                if (!viewModelStore.c().isEmpty()) {
                    savedStateRegistry.i(a.class);
                    return;
                }
                return;
            }
            throw new IllegalStateException("Internal error: OnRecreation should be registered only on components that implement ViewModelStoreOwner".toString());
        }
    }

    public static final void a(gt8 gt8Var, androidx.savedstate.a aVar, Lifecycle lifecycle) {
        cr3.f(gt8Var, "viewModel");
        cr3.f(aVar, "registry");
        cr3.f(lifecycle, "lifecycle");
        SavedStateHandleController savedStateHandleController = (SavedStateHandleController) gt8Var.getTag("androidx.lifecycle.savedstate.vm.tag");
        if (savedStateHandleController != null && !savedStateHandleController.d()) {
            savedStateHandleController.a(aVar, lifecycle);
            a.c(aVar, lifecycle);
        }
    }

    public static final SavedStateHandleController b(androidx.savedstate.a aVar, Lifecycle lifecycle, String str, Bundle bundle) {
        cr3.f(aVar, "registry");
        cr3.f(lifecycle, "lifecycle");
        cr3.c(str);
        SavedStateHandleController savedStateHandleController = new SavedStateHandleController(str, k.f.a(aVar.b(str), bundle));
        savedStateHandleController.a(aVar, lifecycle);
        a.c(aVar, lifecycle);
        return savedStateHandleController;
    }

    public final void c(final androidx.savedstate.a aVar, final Lifecycle lifecycle) {
        Lifecycle.State b = lifecycle.b();
        if (b != Lifecycle.State.INITIALIZED && !b.isAtLeast(Lifecycle.State.STARTED)) {
            lifecycle.a(new g() { // from class: androidx.lifecycle.LegacySavedStateHandleController$tryToAddRecreator$1
                @Override // androidx.lifecycle.g
                public void onStateChanged(j24 j24Var, Lifecycle.Event event) {
                    cr3.f(j24Var, "source");
                    cr3.f(event, NotificationCompat.CATEGORY_EVENT);
                    if (event == Lifecycle.Event.ON_START) {
                        Lifecycle.this.d(this);
                        aVar.i(LegacySavedStateHandleController.a.class);
                    }
                }
            });
        } else {
            aVar.i(a.class);
        }
    }
}
