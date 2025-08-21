package com.snaptube.premium.minibar;

import com.snaptube.player.OnlineMediaQueueManager;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.sh5;
import o.z35;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.minibar.OnlineMediaPagingSource$setCachedStatus$2", f = "OnlineMediaPagingSource.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nOnlineMediaPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlineMediaPagingSource.kt\ncom/snaptube/premium/minibar/OnlineMediaPagingSource$setCachedStatus$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,93:1\n1855#2,2:94\n*S KotlinDebug\n*F\n+ 1 OnlineMediaPagingSource.kt\ncom/snaptube/premium/minibar/OnlineMediaPagingSource$setCachedStatus$2\n*L\n78#1:94,2\n*E\n"})
/* loaded from: classes4.dex */
public final class OnlineMediaPagingSource$setCachedStatus$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<sh5> $medias;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineMediaPagingSource$setCachedStatus$2(List<sh5> list, Continuation<? super OnlineMediaPagingSource$setCachedStatus$2> continuation) {
        super(2, continuation);
        this.$medias = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OnlineMediaPagingSource$setCachedStatus$2(this.$medias, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        dr3.f();
        if (this.label == 0) {
            kotlin.c.b(obj);
            boolean B = z35.B(GlobalConfig.getAppContext());
            for (sh5 sh5Var : this.$medias) {
                if (!B && !OnlineMediaQueueManager.a.J(sh5Var.m(), sh5Var.e(), sh5Var.l())) {
                    z = false;
                } else {
                    z = true;
                }
                sh5Var.q(z);
            }
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((OnlineMediaPagingSource$setCachedStatus$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
