package com.wandoujia.zendesk.main;

import com.wandoujia.zendesk.main.ChoiceFileAdapter;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.wandoujia.zendesk.main.ZendeskMainFragment$sendFeedback$1", f = "ZendeskMainFragment.kt", i = {}, l = {346}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes4.dex */
public final class ZendeskMainFragment$sendFeedback$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<ChoiceFileAdapter.ChoiceFile> $fileList;
    Object L$0;
    int label;
    final /* synthetic */ ZendeskMainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZendeskMainFragment$sendFeedback$1(ZendeskMainFragment zendeskMainFragment, List<ChoiceFileAdapter.ChoiceFile> list, Continuation<? super ZendeskMainFragment$sendFeedback$1> continuation) {
        super(2, continuation);
        this.this$0 = zendeskMainFragment;
        this.$fileList = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new ZendeskMainFragment$sendFeedback$1(this.this$0, this.$fileList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        ZendeskMainFragment zendeskMainFragment;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                zendeskMainFragment = (ZendeskMainFragment) this.L$0;
                kotlin.c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            kotlin.c.b(obj);
            ZendeskMainFragment zendeskMainFragment2 = this.this$0;
            ZendeskMainViewModel o3 = zendeskMainFragment2.o3();
            List<ChoiceFileAdapter.ChoiceFile> list = this.$fileList;
            this.L$0 = zendeskMainFragment2;
            this.label = 1;
            Object d0 = o3.d0(list, this);
            if (d0 == f) {
                return f;
            }
            zendeskMainFragment = zendeskMainFragment2;
            obj = d0;
        }
        zendeskMainFragment.n = ((Number) obj).longValue();
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((ZendeskMainFragment$sendFeedback$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
