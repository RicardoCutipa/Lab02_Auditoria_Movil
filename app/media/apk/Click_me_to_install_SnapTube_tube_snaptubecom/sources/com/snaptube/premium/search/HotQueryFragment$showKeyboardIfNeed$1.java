package com.snaptube.premium.search;

import com.snaptube.ktx.fragment.FragmentKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cb2;
import o.dd8;
import o.dr3;
import o.jv2;
import o.tu2;
import o.xm3;
import o.yi1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.search.HotQueryFragment$showKeyboardIfNeed$1", f = "HotQueryFragment.kt", i = {}, l = {593}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class HotQueryFragment$showKeyboardIfNeed$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ tu2 $action;
    int label;
    final /* synthetic */ HotQueryFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotQueryFragment$showKeyboardIfNeed$1(HotQueryFragment hotQueryFragment, tu2 tu2Var, Continuation<? super HotQueryFragment$showKeyboardIfNeed$1> continuation) {
        super(2, continuation);
        this.this$0 = hotQueryFragment;
        this.$action = tu2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new HotQueryFragment$showKeyboardIfNeed$1(this.this$0, this.$action, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean d6;
        ActionBarSearchNewView actionBarSearchNewView;
        SearchSuggestionTextView searchSuggestionTextView;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            this.label = 1;
            if (yi1.a(200L, this) == f) {
                return f;
            }
        }
        if (FragmentKt.d(this.this$0) && !cb2.a.c()) {
            d6 = this.this$0.d6();
            if (d6) {
                this.this$0.R5();
                actionBarSearchNewView = this.this$0.f0;
                if (actionBarSearchNewView != null) {
                    searchSuggestionTextView = actionBarSearchNewView.getSearchTextView();
                } else {
                    searchSuggestionTextView = null;
                }
                xm3.d(searchSuggestionTextView);
                tu2 tu2Var = this.$action;
                if (tu2Var != null) {
                    tu2Var.invoke();
                }
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((HotQueryFragment$showKeyboardIfNeed$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
