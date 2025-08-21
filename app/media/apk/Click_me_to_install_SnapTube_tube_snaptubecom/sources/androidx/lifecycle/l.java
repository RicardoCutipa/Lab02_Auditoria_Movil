package androidx.lifecycle;

import android.app.Application;
import android.os.Bundle;
import androidx.lifecycle.n;
import java.lang.reflect.Constructor;
import o.bi;
import o.cr3;
import o.gr6;
import o.gt8;
import o.hr6;
import o.x71;
/* loaded from: classes.dex */
public final class l extends n.d implements n.b {
    public Application a;
    public final n.b b;
    public Bundle c;
    public Lifecycle d;
    public androidx.savedstate.a e;

    public l() {
        this.b = new n.a();
    }

    @Override // androidx.lifecycle.n.d
    public void a(gt8 gt8Var) {
        cr3.f(gt8Var, "viewModel");
        if (this.d != null) {
            androidx.savedstate.a aVar = this.e;
            cr3.c(aVar);
            Lifecycle lifecycle = this.d;
            cr3.c(lifecycle);
            LegacySavedStateHandleController.a(gt8Var, aVar, lifecycle);
        }
    }

    public final gt8 b(String str, Class cls) {
        Constructor c;
        gt8 d;
        Application application;
        cr3.f(str, "key");
        cr3.f(cls, "modelClass");
        Lifecycle lifecycle = this.d;
        if (lifecycle != null) {
            boolean isAssignableFrom = bi.class.isAssignableFrom(cls);
            if (isAssignableFrom && this.a != null) {
                c = hr6.c(cls, hr6.a());
            } else {
                c = hr6.c(cls, hr6.b());
            }
            if (c == null) {
                if (this.a != null) {
                    return this.b.create(cls);
                }
                return n.c.a.a().create(cls);
            }
            androidx.savedstate.a aVar = this.e;
            cr3.c(aVar);
            SavedStateHandleController b = LegacySavedStateHandleController.b(aVar, lifecycle, str, this.c);
            if (isAssignableFrom && (application = this.a) != null) {
                cr3.c(application);
                d = hr6.d(cls, c, application, b.c());
            } else {
                d = hr6.d(cls, c, b.c());
            }
            d.setTagIfAbsent("androidx.lifecycle.savedstate.vm.tag", b);
            return d;
        }
        throw new UnsupportedOperationException("SavedStateViewModelFactory constructed with empty constructor supports only calls to create(modelClass: Class<T>, extras: CreationExtras).");
    }

    @Override // androidx.lifecycle.n.b
    public gt8 create(Class cls, x71 x71Var) {
        Constructor c;
        cr3.f(cls, "modelClass");
        cr3.f(x71Var, "extras");
        String str = (String) x71Var.a(n.c.c);
        if (str != null) {
            if (x71Var.a(SavedStateHandleSupport.a) != null && x71Var.a(SavedStateHandleSupport.b) != null) {
                Application application = (Application) x71Var.a(n.a.g);
                boolean isAssignableFrom = bi.class.isAssignableFrom(cls);
                if (isAssignableFrom && application != null) {
                    c = hr6.c(cls, hr6.a());
                } else {
                    c = hr6.c(cls, hr6.b());
                }
                if (c == null) {
                    return this.b.create(cls, x71Var);
                }
                return (!isAssignableFrom || application == null) ? hr6.d(cls, c, SavedStateHandleSupport.a(x71Var)) : hr6.d(cls, c, application, SavedStateHandleSupport.a(x71Var));
            } else if (this.d != null) {
                return b(str, cls);
            } else {
                throw new IllegalStateException("SAVED_STATE_REGISTRY_OWNER_KEY andVIEW_MODEL_STORE_OWNER_KEY must be provided in the creation extras tosuccessfully create a ViewModel.");
            }
        }
        throw new IllegalStateException("VIEW_MODEL_KEY must always be provided by ViewModelProvider");
    }

    public l(Application application, gr6 gr6Var, Bundle bundle) {
        n.a aVar;
        cr3.f(gr6Var, "owner");
        this.e = gr6Var.getSavedStateRegistry();
        this.d = gr6Var.getLifecycle();
        this.c = bundle;
        this.a = application;
        if (application != null) {
            aVar = n.a.e.b(application);
        } else {
            aVar = new n.a();
        }
        this.b = aVar;
    }

    @Override // androidx.lifecycle.n.b
    public gt8 create(Class cls) {
        cr3.f(cls, "modelClass");
        String canonicalName = cls.getCanonicalName();
        if (canonicalName != null) {
            return b(canonicalName, cls);
        }
        throw new IllegalArgumentException("Local and anonymous classes can not be ViewModels");
    }
}
