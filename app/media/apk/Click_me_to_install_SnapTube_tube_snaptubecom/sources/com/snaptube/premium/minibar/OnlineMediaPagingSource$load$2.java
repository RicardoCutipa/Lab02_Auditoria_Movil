package com.snaptube.premium.minibar;

import androidx.paging.PagingSource;
import com.snaptube.player.OnlineMediaQueueManager;
import com.snaptube.premium.configs.Config;
import java.util.Collections;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nc0;
import o.sh5;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo/c61;", "Landroidx/paging/PagingSource$b;", "", "Lo/sh5;", "<anonymous>", "(Lo/c61;)Landroidx/paging/PagingSource$b;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.premium.minibar.OnlineMediaPagingSource$load$2", f = "OnlineMediaPagingSource.kt", i = {0}, l = {60}, m = "invokeSuspend", n = {"data"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nOnlineMediaPagingSource.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OnlineMediaPagingSource.kt\ncom/snaptube/premium/minibar/OnlineMediaPagingSource$load$2\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,93:1\n1#2:94\n*E\n"})
/* loaded from: classes4.dex */
public final class OnlineMediaPagingSource$load$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ PagingSource.a $params;
    Object L$0;
    int label;
    final /* synthetic */ OnlineMediaPagingSource this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public OnlineMediaPagingSource$load$2(PagingSource.a aVar, OnlineMediaPagingSource onlineMediaPagingSource, Continuation<? super OnlineMediaPagingSource$load$2> continuation) {
        super(2, continuation);
        this.$params = aVar;
        this.this$0 = onlineMediaPagingSource;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new OnlineMediaPagingSource$load$2(this.$params, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List list;
        Long l;
        Object f = dr3.f();
        int i = this.label;
        try {
            if (i != 0) {
                if (i == 1) {
                    list = (List) this.L$0;
                    kotlin.c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                kotlin.c.b(obj);
                List j = vu0.j();
                OnlineMediaQueueManager onlineMediaQueueManager = OnlineMediaQueueManager.a;
                long p = onlineMediaQueueManager.p();
                PagingSource.a aVar = this.$params;
                if (aVar instanceof PagingSource.a.d) {
                    if (p < 100) {
                        j = onlineMediaQueueManager.w();
                    } else {
                        long v = onlineMediaQueueManager.v(Config.E0());
                        j = onlineMediaQueueManager.z(v, this.$params.a());
                        if (j == null) {
                            j = vu0.j();
                        }
                        if ((!j.isEmpty()) && j.size() < this.$params.a()) {
                            j = onlineMediaQueueManager.H(v + 1, this.$params.a());
                            if (j == null) {
                                j = vu0.j();
                            }
                            Collections.reverse(j);
                        }
                    }
                } else if (aVar instanceof PagingSource.a.C0030a) {
                    j = onlineMediaQueueManager.G(((Number) ((PagingSource.a.C0030a) aVar).b()).longValue(), this.$params.a());
                    if (j == null) {
                        j = vu0.j();
                    }
                } else if (aVar instanceof PagingSource.a.c) {
                    j = onlineMediaQueueManager.H(((Number) ((PagingSource.a.c) aVar).b()).longValue(), this.$params.a());
                    if (j == null) {
                        j = vu0.j();
                    }
                    if (!j.isEmpty()) {
                        Collections.reverse(j);
                    }
                }
                OnlineMediaPagingSource onlineMediaPagingSource = this.this$0;
                this.L$0 = j;
                this.label = 1;
                if (onlineMediaPagingSource.i(j, this) == f) {
                    return f;
                }
                list = j;
            }
            sh5 sh5Var = (sh5) CollectionsKt___CollectionsKt.a0(list);
            Long l2 = null;
            if (sh5Var != null) {
                l = nc0.d(OnlineMediaQueueManager.a.v(sh5Var.j()));
            } else {
                l = null;
            }
            sh5 sh5Var2 = (sh5) CollectionsKt___CollectionsKt.l0(list);
            if (sh5Var2 != null) {
                l2 = nc0.d(OnlineMediaQueueManager.a.v(sh5Var2.j()));
            }
            return new PagingSource.b.c(list, l, l2);
        } catch (Exception e) {
            return new PagingSource.b.a(e);
        }
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super PagingSource.b> continuation) {
        return ((OnlineMediaPagingSource$load$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
