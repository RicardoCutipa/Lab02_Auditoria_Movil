package androidx.paging;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlinx.coroutines.CoroutineDispatcher;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.kl5;
import o.vu2;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\b\b\u0000\u0010\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"", "T", "Lo/dd8;", "<anonymous>", "()V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "androidx.paging.PagingDataDiffer$collectFrom$2", f = "PagingDataDiffer.kt", i = {}, l = {467}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes.dex */
public final class PagingDataDiffer$collectFrom$2 extends SuspendLambda implements vu2 {
    final /* synthetic */ kl5 $pagingData;
    int label;
    final /* synthetic */ PagingDataDiffer this$0;

    /* loaded from: classes.dex */
    public static final class a implements jo2 {
        public final /* synthetic */ PagingDataDiffer a;

        public a(PagingDataDiffer pagingDataDiffer) {
            this.a = pagingDataDiffer;
        }

        @Override // o.jo2
        public Object emit(Object obj, Continuation continuation) {
            CoroutineDispatcher coroutineDispatcher;
            coroutineDispatcher = this.a.b;
            Object g = xd0.g(coroutineDispatcher, new PagingDataDiffer$collectFrom$2$1$1((PageEvent) obj, this.a, null), continuation);
            if (g == dr3.f()) {
                return g;
            }
            return dd8.a;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PagingDataDiffer$collectFrom$2(PagingDataDiffer pagingDataDiffer, kl5 kl5Var, Continuation<? super PagingDataDiffer$collectFrom$2> continuation) {
        super(1, continuation);
        this.this$0 = pagingDataDiffer;
        this.$pagingData = kl5Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@NotNull Continuation<?> continuation) {
        return new PagingDataDiffer$collectFrom$2(this.this$0, this.$pagingData, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            this.this$0.d = this.$pagingData.b();
            io2 a2 = this.$pagingData.a();
            a aVar = new a(this.this$0);
            this.label = 1;
            if (a2.collect(aVar, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.vu2
    @Nullable
    public final Object invoke(@Nullable Continuation<? super dd8> continuation) {
        return ((PagingDataDiffer$collectFrom$2) create(continuation)).invokeSuspend(dd8.a);
    }
}
