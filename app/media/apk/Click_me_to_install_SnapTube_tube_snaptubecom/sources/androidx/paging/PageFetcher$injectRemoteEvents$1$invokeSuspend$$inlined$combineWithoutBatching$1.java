package androidx.paging;

import androidx.paging.PageEvent;
import com.vungle.ads.internal.protos.Sdk;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c54;
import o.c61;
import o.d54;
import o.dd8;
import o.dr3;
import o.dz4;
import o.io2;
import o.it3;
import o.jo2;
import o.jv2;
import o.lb7;
import o.n27;
import o.nv2;
import o.tu2;
import o.ux0;
import o.vt3;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\b\u0012\u0004\u0012\u00028\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lo/lb7;", "Lo/dd8;", "<anonymous>", "(Lo/lb7;)V"}, k = 3, mv = {1, 5, 1})
@DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1", f = "PageFetcher.kt", i = {}, l = {Token.LETEXPR}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes.dex */
public final class PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ io2 $otherFlow;
    final /* synthetic */ dz4 $sourceStates$inlined;
    final /* synthetic */ io2 $this_combineWithoutBatching;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0010\b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u00022\u0006\u0010\u0003\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u008a@"}, d2 = {"T1", "T2", "R", "t1", "t2", "Landroidx/paging/CombineSource;", "updateFrom", "Lo/dd8;", "<anonymous>"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1", f = "PageFetcher.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$1  reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements nv2 {
        final /* synthetic */ lb7 $$this$simpleChannelFlow;
        final /* synthetic */ dz4 $sourceStates$inlined;
        /* synthetic */ Object L$0;
        /* synthetic */ Object L$1;
        /* synthetic */ Object L$2;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(lb7 lb7Var, Continuation continuation, dz4 dz4Var) {
            super(4, continuation);
            this.$sourceStates$inlined = dz4Var;
            this.$$this$simpleChannelFlow = lb7Var;
        }

        @Nullable
        public final Object invoke(d54 d54Var, PageEvent pageEvent, @NotNull CombineSource combineSource, @Nullable Continuation<? super dd8> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$simpleChannelFlow, continuation, this.$sourceStates$inlined);
            anonymousClass1.L$0 = d54Var;
            anonymousClass1.L$1 = pageEvent;
            anonymousClass1.L$2 = combineSource;
            return anonymousClass1.invokeSuspend(dd8.a);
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
                Object obj2 = this.L$0;
                Object obj3 = this.L$1;
                CombineSource combineSource = (CombineSource) this.L$2;
                lb7 lb7Var = this.$$this$simpleChannelFlow;
                Object obj4 = (PageEvent) obj3;
                d54 d54Var = (d54) obj2;
                if (combineSource != CombineSource.RECEIVER) {
                    if (obj4 instanceof PageEvent.Insert) {
                        PageEvent.Insert insert = (PageEvent.Insert) obj4;
                        this.$sourceStates$inlined.c(insert.k());
                        obj4 = PageEvent.Insert.e(insert, null, null, 0, 0, insert.k(), d54Var, 15, null);
                    } else if (obj4 instanceof PageEvent.a) {
                        this.$sourceStates$inlined.b(((PageEvent.a) obj4).c(), c54.c.b.b());
                    } else if (obj4 instanceof PageEvent.b) {
                        PageEvent.b bVar = (PageEvent.b) obj4;
                        this.$sourceStates$inlined.c(bVar.d());
                        obj4 = new PageEvent.b(bVar.d(), d54Var);
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    obj4 = new PageEvent.b(this.$sourceStates$inlined.d(), d54Var);
                }
                this.label = 1;
                if (lb7Var.E(obj4, this) == f) {
                    return f;
                }
            }
            return dd8.a;
        }

        @Override // o.nv2
        public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3, Object obj4) {
            return invoke((d54) obj, (PageEvent) obj2, (CombineSource) obj3, (Continuation) obj4);
        }
    }

    @Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0005\u001a\u00020\u0004\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001\"\u0004\b\u0002\u0010\u0002*\u00020\u0003H\u008a@¢\u0006\u0004\b\u0005\u0010\u0006"}, d2 = {"T1", "T2", "R", "Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 5, 1})
    @DebugMetadata(c = "androidx.paging.FlowExtKt$combineWithoutBatching$2$1$1", f = "FlowExt.kt", i = {}, l = {Sdk.SDKError.Reason.INVALID_WATERFALL_PLACEMENT_ID_VALUE}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2  reason: invalid class name */
    /* loaded from: classes.dex */
    public static final class AnonymousClass2 extends SuspendLambda implements jv2 {
        final /* synthetic */ lb7 $$this$simpleChannelFlow;
        final /* synthetic */ io2 $flow;
        final /* synthetic */ AtomicInteger $incompleteFlows;
        final /* synthetic */ int $index;
        final /* synthetic */ UnbatchedFlowCombiner $unbatchedFlowCombiner;
        int label;

        /* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2$1  reason: invalid class name */
        /* loaded from: classes.dex */
        public static final class AnonymousClass1 implements jo2 {
            public final /* synthetic */ UnbatchedFlowCombiner a;
            public final /* synthetic */ int b;

            @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
            @DebugMetadata(c = "androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2$1", f = "PageFetcher.kt", i = {}, l = {135, 138}, m = "emit", n = {}, s = {})
            /* renamed from: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2$1$1  reason: invalid class name and collision with other inner class name */
            /* loaded from: classes.dex */
            public static final class C00291 extends ContinuationImpl {
                int label;
                /* synthetic */ Object result;

                public C00291(Continuation continuation) {
                    super(continuation);
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @Nullable
                public final Object invokeSuspend(@NotNull Object obj) {
                    this.result = obj;
                    this.label |= Integer.MIN_VALUE;
                    return AnonymousClass1.this.emit(null, this);
                }
            }

            public AnonymousClass1(UnbatchedFlowCombiner unbatchedFlowCombiner, int i) {
                this.a = unbatchedFlowCombiner;
                this.b = i;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
            /* JADX WARN: Removed duplicated region for block: B:16:0x0038  */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0050 A[RETURN] */
            @Override // o.jo2
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                /*
                    r5 = this;
                    boolean r0 = r7 instanceof androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1.AnonymousClass2.AnonymousClass1.C00291
                    if (r0 == 0) goto L13
                    r0 = r7
                    androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2$1$1 r0 = (androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1.AnonymousClass2.AnonymousClass1.C00291) r0
                    int r1 = r0.label
                    r2 = -2147483648(0xffffffff80000000, float:-0.0)
                    r3 = r1 & r2
                    if (r3 == 0) goto L13
                    int r1 = r1 - r2
                    r0.label = r1
                    goto L18
                L13:
                    androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2$1$1 r0 = new androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1$2$1$1
                    r0.<init>(r7)
                L18:
                    java.lang.Object r7 = r0.result
                    java.lang.Object r1 = o.dr3.f()
                    int r2 = r0.label
                    r3 = 2
                    r4 = 1
                    if (r2 == 0) goto L38
                    if (r2 == r4) goto L34
                    if (r2 != r3) goto L2c
                    kotlin.c.b(r7)
                    goto L51
                L2c:
                    java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                    java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                    r6.<init>(r7)
                    throw r6
                L34:
                    kotlin.c.b(r7)
                    goto L48
                L38:
                    kotlin.c.b(r7)
                    androidx.paging.UnbatchedFlowCombiner r7 = r5.a
                    int r2 = r5.b
                    r0.label = r4
                    java.lang.Object r6 = r7.a(r2, r6, r0)
                    if (r6 != r1) goto L48
                    return r1
                L48:
                    r0.label = r3
                    java.lang.Object r6 = o.q69.a(r0)
                    if (r6 != r1) goto L51
                    return r1
                L51:
                    o.dd8 r6 = o.dd8.a
                    return r6
                */
                throw new UnsupportedOperationException("Method not decompiled: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1.AnonymousClass2.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass2(io2 io2Var, AtomicInteger atomicInteger, lb7 lb7Var, UnbatchedFlowCombiner unbatchedFlowCombiner, int i, Continuation continuation) {
            super(2, continuation);
            this.$flow = io2Var;
            this.$incompleteFlows = atomicInteger;
            this.$unbatchedFlowCombiner = unbatchedFlowCombiner;
            this.$index = i;
            this.$$this$simpleChannelFlow = lb7Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass2(this.$flow, this.$incompleteFlows, this.$$this$simpleChannelFlow, this.$unbatchedFlowCombiner, this.$index, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            AtomicInteger atomicInteger;
            Object f = dr3.f();
            int i = this.label;
            try {
                if (i != 0) {
                    if (i == 1) {
                        c.b(obj);
                    } else {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                } else {
                    c.b(obj);
                    io2 io2Var = this.$flow;
                    AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$unbatchedFlowCombiner, this.$index);
                    this.label = 1;
                    if (io2Var.collect(anonymousClass1, this) == f) {
                        return f;
                    }
                }
                if (atomicInteger.decrementAndGet() == 0) {
                    n27.a.a(this.$$this$simpleChannelFlow, null, 1, null);
                }
                return dd8.a;
            } finally {
                if (this.$incompleteFlows.decrementAndGet() == 0) {
                    n27.a.a(this.$$this$simpleChannelFlow, null, 1, null);
                }
            }
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass2) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1(io2 io2Var, io2 io2Var2, Continuation continuation, dz4 dz4Var) {
        super(2, continuation);
        this.$this_combineWithoutBatching = io2Var;
        this.$otherFlow = io2Var2;
        this.$sourceStates$inlined = dz4Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1 pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1 = new PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1(this.$this_combineWithoutBatching, this.$otherFlow, continuation, this.$sourceStates$inlined);
        pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1.L$0 = obj;
        return pageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        final ux0 b;
        int i = 0;
        Object f = dr3.f();
        int i2 = this.label;
        if (i2 != 0) {
            if (i2 == 1) {
                c.b(obj);
            } else {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
        } else {
            c.b(obj);
            lb7 lb7Var = (lb7) this.L$0;
            AtomicInteger atomicInteger = new AtomicInteger(2);
            UnbatchedFlowCombiner unbatchedFlowCombiner = new UnbatchedFlowCombiner(new AnonymousClass1(lb7Var, null, this.$sourceStates$inlined));
            b = vt3.b(null, 1, null);
            io2[] io2VarArr = {this.$this_combineWithoutBatching, this.$otherFlow};
            int i3 = 0;
            while (i < 2) {
                zd0.d(lb7Var, b, null, new AnonymousClass2(io2VarArr[i], atomicInteger, lb7Var, unbatchedFlowCombiner, i3, null), 2, null);
                i++;
                i3++;
                io2VarArr = io2VarArr;
            }
            tu2 tu2Var = new tu2() { // from class: androidx.paging.PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1.3
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m12invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m12invoke() {
                    it3.a.a(ux0.this, null, 1, null);
                }
            };
            this.label = 1;
            if (lb7Var.e0(tu2Var, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull lb7 lb7Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PageFetcher$injectRemoteEvents$1$invokeSuspend$$inlined$combineWithoutBatching$1) create(lb7Var, continuation)).invokeSuspend(dd8.a);
    }
}
