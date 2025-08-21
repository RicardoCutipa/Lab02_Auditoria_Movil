package androidx.fragment.app;

import android.app.Application;
import android.content.Context;
import android.content.ContextWrapper;
import android.os.Bundle;
import androidx.annotation.CallSuper;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.SavedStateHandleSupport;
import androidx.lifecycle.d;
import androidx.lifecycle.h;
import androidx.lifecycle.l;
import androidx.lifecycle.n;
import androidx.savedstate.a;
import o.bz4;
import o.fr6;
import o.gr6;
import o.mt8;
import o.nt8;
import o.x71;
/* JADX INFO: Access modifiers changed from: package-private */
/* loaded from: classes.dex */
public class FragmentViewLifecycleOwner implements d, gr6, nt8 {
    private n.b mDefaultFactory;
    private final Fragment mFragment;
    private h mLifecycleRegistry = null;
    private fr6 mSavedStateRegistryController = null;
    private final mt8 mViewModelStore;

    public FragmentViewLifecycleOwner(@NonNull Fragment fragment, @NonNull mt8 mt8Var) {
        this.mFragment = fragment;
        this.mViewModelStore = mt8Var;
    }

    @Override // androidx.lifecycle.d
    @NonNull
    @CallSuper
    public x71 getDefaultViewModelCreationExtras() {
        Application application;
        Context applicationContext = this.mFragment.requireContext().getApplicationContext();
        while (true) {
            if (applicationContext instanceof ContextWrapper) {
                if (applicationContext instanceof Application) {
                    application = (Application) applicationContext;
                    break;
                }
                applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
            } else {
                application = null;
                break;
            }
        }
        bz4 bz4Var = new bz4();
        if (application != null) {
            bz4Var.c(n.a.g, application);
        }
        bz4Var.c(SavedStateHandleSupport.a, this.mFragment);
        bz4Var.c(SavedStateHandleSupport.b, this);
        if (this.mFragment.getArguments() != null) {
            bz4Var.c(SavedStateHandleSupport.c, this.mFragment.getArguments());
        }
        return bz4Var;
    }

    @Override // androidx.lifecycle.d
    @NonNull
    public n.b getDefaultViewModelProviderFactory() {
        Application application;
        n.b defaultViewModelProviderFactory = this.mFragment.getDefaultViewModelProviderFactory();
        if (!defaultViewModelProviderFactory.equals(this.mFragment.mDefaultFactory)) {
            this.mDefaultFactory = defaultViewModelProviderFactory;
            return defaultViewModelProviderFactory;
        }
        if (this.mDefaultFactory == null) {
            Context applicationContext = this.mFragment.requireContext().getApplicationContext();
            while (true) {
                if (applicationContext instanceof ContextWrapper) {
                    if (applicationContext instanceof Application) {
                        application = (Application) applicationContext;
                        break;
                    }
                    applicationContext = ((ContextWrapper) applicationContext).getBaseContext();
                } else {
                    application = null;
                    break;
                }
            }
            Fragment fragment = this.mFragment;
            this.mDefaultFactory = new l(application, fragment, fragment.getArguments());
        }
        return this.mDefaultFactory;
    }

    @Override // o.j24
    @NonNull
    public Lifecycle getLifecycle() {
        initialize();
        return this.mLifecycleRegistry;
    }

    @Override // o.gr6
    @NonNull
    public a getSavedStateRegistry() {
        initialize();
        return this.mSavedStateRegistryController.b();
    }

    @Override // o.nt8
    @NonNull
    public mt8 getViewModelStore() {
        initialize();
        return this.mViewModelStore;
    }

    public void handleLifecycleEvent(@NonNull Lifecycle.Event event) {
        this.mLifecycleRegistry.i(event);
    }

    public void initialize() {
        if (this.mLifecycleRegistry == null) {
            this.mLifecycleRegistry = new h(this);
            fr6 a = fr6.a(this);
            this.mSavedStateRegistryController = a;
            a.c();
        }
    }

    public boolean isInitialized() {
        if (this.mLifecycleRegistry != null) {
            return true;
        }
        return false;
    }

    public void performRestore(@Nullable Bundle bundle) {
        this.mSavedStateRegistryController.d(bundle);
    }

    public void performSave(@NonNull Bundle bundle) {
        this.mSavedStateRegistryController.e(bundle);
    }

    public void setCurrentState(@NonNull Lifecycle.State state) {
        this.mLifecycleRegistry.o(state);
    }
}
