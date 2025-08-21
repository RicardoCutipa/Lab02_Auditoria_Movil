package androidx.fragment.app;

import androidx.annotation.MainThread;
import androidx.lifecycle.ViewModelLazy;
import androidx.lifecycle.n;
import kotlin.Metadata;
import o.cr3;
import o.ex3;
import o.gt8;
import o.i14;
import o.tu2;
import o.ve6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u000e\b\n\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u001a;\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000*\u00020\u00022\u0010\b\n\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0087\bø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u001aQ\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\b\"\b\b\u0000\u0010\u0001*\u00020\u0000*\u00020\u00022\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\r2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00032\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0003H\u0007¢\u0006\u0004\b\u0011\u0010\u0012\u0082\u0002\u0007\n\u0005\b\u009920\u0001¨\u0006\u0013"}, d2 = {"Lo/gt8;", "VM", "Landroidx/fragment/app/Fragment;", "Lkotlin/Function0;", "Lo/nt8;", "ownerProducer", "Landroidx/lifecycle/n$b;", "factoryProducer", "Lo/i14;", "viewModels", "(Landroidx/fragment/app/Fragment;Lo/tu2;Lo/tu2;)Lo/i14;", "activityViewModels", "(Landroidx/fragment/app/Fragment;Lo/tu2;)Lo/i14;", "Lo/ex3;", "viewModelClass", "Lo/mt8;", "storeProducer", "createViewModelLazy", "(Landroidx/fragment/app/Fragment;Lo/ex3;Lo/tu2;Lo/tu2;)Lo/i14;", "fragment-ktx_release"}, k = 2, mv = {1, 5, 1})
/* loaded from: classes.dex */
public final class FragmentViewModelLazyKt {
    @MainThread
    public static final /* synthetic */ <VM extends gt8> i14 activityViewModels(Fragment fragment, tu2 tu2Var) {
        cr3.f(fragment, "<this>");
        cr3.l(4, "VM");
        ex3 b = ve6.b(gt8.class);
        FragmentViewModelLazyKt$activityViewModels$1 fragmentViewModelLazyKt$activityViewModels$1 = new FragmentViewModelLazyKt$activityViewModels$1(fragment);
        if (tu2Var == null) {
            tu2Var = new FragmentViewModelLazyKt$activityViewModels$2(fragment);
        }
        return createViewModelLazy(fragment, b, fragmentViewModelLazyKt$activityViewModels$1, tu2Var);
    }

    public static /* synthetic */ i14 activityViewModels$default(Fragment fragment, tu2 tu2Var, int i, Object obj) {
        if ((i & 1) != 0) {
            tu2Var = null;
        }
        cr3.f(fragment, "<this>");
        cr3.l(4, "VM");
        ex3 b = ve6.b(gt8.class);
        FragmentViewModelLazyKt$activityViewModels$1 fragmentViewModelLazyKt$activityViewModels$1 = new FragmentViewModelLazyKt$activityViewModels$1(fragment);
        if (tu2Var == null) {
            tu2Var = new FragmentViewModelLazyKt$activityViewModels$2(fragment);
        }
        return createViewModelLazy(fragment, b, fragmentViewModelLazyKt$activityViewModels$1, tu2Var);
    }

    @MainThread
    @NotNull
    public static final <VM extends gt8> i14 createViewModelLazy(@NotNull final Fragment fragment, @NotNull ex3 ex3Var, @NotNull tu2 tu2Var, @Nullable tu2 tu2Var2) {
        cr3.f(fragment, "<this>");
        cr3.f(ex3Var, "viewModelClass");
        cr3.f(tu2Var, "storeProducer");
        if (tu2Var2 == null) {
            tu2Var2 = new tu2() { // from class: androidx.fragment.app.FragmentViewModelLazyKt$createViewModelLazy$factoryPromise$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final n.b invoke() {
                    n.b defaultViewModelProviderFactory = Fragment.this.getDefaultViewModelProviderFactory();
                    cr3.e(defaultViewModelProviderFactory, "defaultViewModelProviderFactory");
                    return defaultViewModelProviderFactory;
                }
            };
        }
        return new ViewModelLazy(ex3Var, tu2Var, tu2Var2);
    }

    public static /* synthetic */ i14 createViewModelLazy$default(Fragment fragment, ex3 ex3Var, tu2 tu2Var, tu2 tu2Var2, int i, Object obj) {
        if ((i & 4) != 0) {
            tu2Var2 = null;
        }
        return createViewModelLazy(fragment, ex3Var, tu2Var, tu2Var2);
    }

    @MainThread
    public static final /* synthetic */ <VM extends gt8> i14 viewModels(Fragment fragment, tu2 tu2Var, tu2 tu2Var2) {
        cr3.f(fragment, "<this>");
        cr3.f(tu2Var, "ownerProducer");
        cr3.l(4, "VM");
        ex3 b = ve6.b(gt8.class);
        FragmentViewModelLazyKt$viewModels$2 fragmentViewModelLazyKt$viewModels$2 = new FragmentViewModelLazyKt$viewModels$2(tu2Var);
        if (tu2Var2 == null) {
            tu2Var2 = new FragmentViewModelLazyKt$viewModels$3(tu2Var, fragment);
        }
        return createViewModelLazy(fragment, b, fragmentViewModelLazyKt$viewModels$2, tu2Var2);
    }

    public static /* synthetic */ i14 viewModels$default(final Fragment fragment, tu2 tu2Var, tu2 tu2Var2, int i, Object obj) {
        if ((i & 1) != 0) {
            tu2Var = new tu2() { // from class: androidx.fragment.app.FragmentViewModelLazyKt$viewModels$1
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Fragment invoke() {
                    return Fragment.this;
                }
            };
        }
        if ((i & 2) != 0) {
            tu2Var2 = null;
        }
        cr3.f(fragment, "<this>");
        cr3.f(tu2Var, "ownerProducer");
        cr3.l(4, "VM");
        ex3 b = ve6.b(gt8.class);
        FragmentViewModelLazyKt$viewModels$2 fragmentViewModelLazyKt$viewModels$2 = new FragmentViewModelLazyKt$viewModels$2(tu2Var);
        if (tu2Var2 == null) {
            tu2Var2 = new FragmentViewModelLazyKt$viewModels$3(tu2Var, fragment);
        }
        return createViewModelLazy(fragment, b, fragmentViewModelLazyKt$viewModels$2, tu2Var2);
    }
}
