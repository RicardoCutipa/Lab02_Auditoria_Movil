package androidx.lifecycle;

import android.os.Bundle;
import androidx.lifecycle.n;
import o.cr3;
import o.gr6;
import o.gt8;
import o.nf1;
import o.x71;
/* loaded from: classes.dex */
public abstract class a extends n.d implements n.b {
    public static final C0023a d = new C0023a(null);
    public androidx.savedstate.a a;
    public Lifecycle b;
    public Bundle c;

    /* renamed from: androidx.lifecycle.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0023a {
        public C0023a() {
        }

        public /* synthetic */ C0023a(nf1 nf1Var) {
            this();
        }
    }

    public a() {
    }

    private final gt8 b(String str, Class cls) {
        androidx.savedstate.a aVar = this.a;
        cr3.c(aVar);
        Lifecycle lifecycle = this.b;
        cr3.c(lifecycle);
        SavedStateHandleController b = LegacySavedStateHandleController.b(aVar, lifecycle, str, this.c);
        gt8 c = c(str, cls, b.c());
        c.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", b);
        return c;
    }

    @Override // androidx.lifecycle.n.d
    public void a(gt8 gt8Var) {
        cr3.f(gt8Var, "viewModel");
        androidx.savedstate.a aVar = this.a;
        if (aVar != null) {
            cr3.c(aVar);
            Lifecycle lifecycle = this.b;
            cr3.c(lifecycle);
            LegacySavedStateHandleController.a(gt8Var, aVar, lifecycle);
        }
    }

    public abstract gt8 c(String str, Class cls, k kVar);

    @Override // androidx.lifecycle.n.b
    public gt8 create(Class cls, x71 x71Var) {
        cr3.f(cls, "modelClass");
        cr3.f(x71Var, "extras");
        String str = (String) x71Var.a(n.c.c);
        if (str != null) {
            if (this.a != null) {
                return b(str, cls);
            }
            return c(str, cls, SavedStateHandleSupport.a(x71Var));
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    public a(gr6 gr6Var, Bundle bundle) {
        cr3.f(gr6Var, "owner");
        this.a = gr6Var.getSavedStateRegistry();
        this.b = gr6Var.getLifecycle();
        this.c = bundle;
    }

    @Override // androidx.lifecycle.n.b
    public gt8 create(Class cls) {
        cr3.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            if (this.b != null) {
                return b(canonicalName, cls);
            }
            throw new UnsupportedOperationException("AbstractSavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
