package com.snaptube.premium.minibar;

import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.dd8;
import o.dr3;
import o.kl5;
import o.lv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lo/kl5;", "Lo/sh5;", "pagingData", "", "Lcom/snaptube/premium/minibar/e;", "modifications", "<anonymous>", "(Lo/kl5;Ljava/util/List;)Lo/kl5;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.minibar.OnlineAudioViewModel$combined$2", f = "OnlineAudioViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOnlineAudioViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlineAudioViewModel.kt\ncom/snaptube/premium/minibar/OnlineAudioViewModel$combined$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,54:1\n1789#2,3:55\n*S KotlinDebug\n*F\n+ 1 OnlineAudioViewModel.kt\ncom/snaptube/premium/minibar/OnlineAudioViewModel$combined$2\n*L\n28#1:55,3\n*E\n"})
/* loaded from: classes4.dex */
public final class OnlineAudioViewModel$combined$2 extends SuspendLambda implements lv2 {
    /* synthetic */ Object L$0;
    /* synthetic */ Object L$1;
    int label;
    final /* synthetic */ OnlineAudioViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineAudioViewModel$combined$2(OnlineAudioViewModel onlineAudioViewModel, Continuation<? super OnlineAudioViewModel$combined$2> continuation) {
        super(3, continuation);
        this.this$0 = onlineAudioViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            kl5 kl5Var = (kl5) this.L$0;
            OnlineAudioViewModel onlineAudioViewModel = this.this$0;
            for (e eVar : (List) this.L$1) {
                kl5Var = onlineAudioViewModel.t(kl5Var, eVar);
            }
            return kl5Var;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.lv2
    @Nullable
    public final Object invoke(@NotNull kl5 kl5Var, @NotNull List<? extends e> list, @Nullable Continuation<? super kl5> continuation) {
        OnlineAudioViewModel$combined$2 onlineAudioViewModel$combined$2 = new OnlineAudioViewModel$combined$2(this.this$0, continuation);
        onlineAudioViewModel$combined$2.L$0 = kl5Var;
        onlineAudioViewModel$combined$2.L$1 = list;
        return onlineAudioViewModel$combined$2.invokeSuspend(dd8.a);
    }
}
