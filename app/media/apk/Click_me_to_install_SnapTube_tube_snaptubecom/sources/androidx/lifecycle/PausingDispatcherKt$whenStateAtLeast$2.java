package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.it3;
import o.jv2;
import o.pn5;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\b\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\u0002\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u0000*\u00020\u0001H\u008a@"}, d2 = {"T", "Lo/c61;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "androidx.lifecycle.PausingDispatcherKt$whenStateAtLeast$2", f = "PausingDispatcher.kt", i = {0}, l = {Sdk.SDKError.Reason.AD_IS_LOADING_VALUE}, m = "invokeSuspend", n = {"controller"}, s = {"L$0"})
/* loaded from: classes.dex */
public final class PausingDispatcherKt$whenStateAtLeast$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ jv2 $block;
    final /* synthetic */ Lifecycle.State $minState;
    final /* synthetic */ Lifecycle $this_whenStateAtLeast;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PausingDispatcherKt$whenStateAtLeast$2(Lifecycle lifecycle, Lifecycle.State state, jv2 jv2Var, Continuation<? super PausingDispatcherKt$whenStateAtLeast$2> continuation) {
        super(2, continuation);
        this.$this_whenStateAtLeast = lifecycle;
        this.$minState = state;
        this.$block = jv2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PausingDispatcherKt$whenStateAtLeast$2 pausingDispatcherKt$whenStateAtLeast$2 = new PausingDispatcherKt$whenStateAtLeast$2(this.$this_whenStateAtLeast, this.$minState, this.$block, continuation);
        pausingDispatcherKt$whenStateAtLeast$2.L$0 = obj;
        return pausingDispatcherKt$whenStateAtLeast$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        e eVar;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                eVar = (e) this.L$0;
                try {
                    kotlin.c.b(obj);
                } catch (Throwable th) {
                    th = th;
                    eVar.b();
                    throw th;
                }
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            it3 it3Var = (it3) ((c61) this.L$0).Z().get(it3.u0);
            if (it3Var != null) {
                pn5 pn5Var = new pn5();
                e eVar2 = new e(this.$this_whenStateAtLeast, this.$minState, pn5Var.c, it3Var);
                try {
                    jv2 jv2Var = this.$block;
                    this.L$0 = eVar2;
                    this.label = 1;
                    obj = xd0.g(pn5Var, jv2Var, this);
                    if (obj == f) {
                        return f;
                    }
                    eVar = eVar2;
                } catch (Throwable th2) {
                    th = th2;
                    eVar = eVar2;
                    eVar.b();
                    throw th;
                }
            } else {
                throw new IllegalStateException("when[State] methods should have a parent job".toString());
            }
        }
        eVar.b();
        return obj;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<Object> continuation) {
        return ((PausingDispatcherKt$whenStateAtLeast$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
