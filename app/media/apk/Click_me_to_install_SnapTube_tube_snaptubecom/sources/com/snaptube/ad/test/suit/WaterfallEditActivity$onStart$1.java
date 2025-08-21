package com.snaptube.ad.test.suit;

import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.config.model.PubnativeConfigModel;
import net.pubnative.mediation.config.model.PubnativePlacementModel;
import net.pubnative.mediation.config.model.PubnativePriorityRuleModel;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.test.suit.WaterfallEditActivity$onStart$1", f = "WaterfallEditActivity.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nWaterfallEditActivity.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WaterfallEditActivity.kt\ncom/snaptube/ad/test/suit/WaterfallEditActivity$onStart$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,161:1\n1#2:162\n*E\n"})
/* loaded from: classes3.dex */
public final class WaterfallEditActivity$onStart$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ WaterfallEditActivity this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WaterfallEditActivity$onStart$1(WaterfallEditActivity waterfallEditActivity, Continuation<? super WaterfallEditActivity$onStart$1> continuation) {
        super(2, continuation);
        this.this$0 = waterfallEditActivity;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new WaterfallEditActivity$onStart$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PubnativeConfigModel W0;
        String T0;
        List<PubnativePriorityRuleModel> list;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            W0 = this.this$0.W0();
            T0 = this.this$0.T0();
            PubnativePlacementModel placement = W0.getPlacement(T0);
            if (placement != null && (list = placement.priority_rules) != null) {
                this.this$0.i1(list);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((WaterfallEditActivity$onStart$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
