package androidx.fragment.app;

import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.mt8;
import o.nt8;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\n\b\u0000\u0010\u0001\u0018\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/gt8;", "VM", "Lo/mt8;", "<anonymous>", "()Lo/mt8;"}, k = 3, mv = {1, 5, 1})
/* loaded from: classes.dex */
public final class FragmentViewModelLazyKt$viewModels$2 extends Lambda implements tu2 {
    final /* synthetic */ tu2 $ownerProducer;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FragmentViewModelLazyKt$viewModels$2(tu2 tu2Var) {
        super(0);
        this.$ownerProducer = tu2Var;
    }

    @Override // o.tu2
    @NotNull
    public final mt8 invoke() {
        mt8 viewModelStore = ((nt8) this.$ownerProducer.invoke()).getViewModelStore();
        cr3.e(viewModelStore, "ownerProducer().viewModelStore");
        return viewModelStore;
    }
}
