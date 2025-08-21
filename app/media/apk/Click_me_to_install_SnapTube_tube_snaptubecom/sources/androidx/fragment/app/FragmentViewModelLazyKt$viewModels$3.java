package androidx.fragment.app;

import androidx.lifecycle.d;
import androidx.lifecycle.n;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/gt8;", "VM", "Landroidx/lifecycle/n$b;", "<anonymous>", "()Landroidx/lifecycle/n$b;"}, k = 3, mv = {1, 5, 1})
/* loaded from: classes.dex */
public final class FragmentViewModelLazyKt$viewModels$3 extends Lambda implements tu2 {
    final /* synthetic */ tu2 $ownerProducer;
    final /* synthetic */ Fragment $this_viewModels;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazyKt$viewModels$3(tu2 tu2Var, Fragment fragment) {
        super(0);
        this.$ownerProducer = tu2Var;
        this.$this_viewModels = fragment;
    }

    @Override // o.tu2
    @NotNull
    public final n.b invoke() {
        Object invoke = this.$ownerProducer.invoke();
        d dVar = invoke instanceof d ? (d) invoke : null;
        n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
        if (defaultViewModelProviderFactory == null) {
            defaultViewModelProviderFactory = this.$this_viewModels.getDefaultViewModelProviderFactory();
        }
        cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
        return defaultViewModelProviderFactory;
    }
}
