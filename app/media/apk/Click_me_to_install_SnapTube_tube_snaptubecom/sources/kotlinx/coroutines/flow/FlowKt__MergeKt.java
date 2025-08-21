package kotlinx.coroutines.flow;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.jv2;
import o.lv2;
import o.mo2;
import o.rv7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes5.dex */
public abstract /* synthetic */ class FlowKt__MergeKt {
    public static final int a = rv7.b("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

    /* loaded from: classes5.dex */
    public static final class a implements io2 {
        public final /* synthetic */ io2 a;

        public a(io2 io2Var) {
            this.a = io2Var;
        }

        @Override // o.io2
        public Object collect(jo2 jo2Var, Continuation continuation) {
            Object collect = this.a.collect(new FlowKt__MergeKt$flattenConcat$1$1(jo2Var), continuation);
            if (collect == dr3.f()) {
                return collect;
            }
            return dd8.a;
        }
    }

    public static final io2 a(final io2 io2Var, int i, final jv2 jv2Var) {
        return mo2.D(new io2() { // from class: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1

            /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes5.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;
                public final /* synthetic */ jv2 b;

                @Metadata(k = 3, mv = {1, 6, 0}, xi = 48)
                @DebugMetadata(c = "kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2", f = "Merge.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE, Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                /* renamed from: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes5.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(jo2 jo2Var, jv2 jv2Var) {
                    this.a = jo2Var;
                    this.b = jv2Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
                /* JADX WARN: Removed duplicated region for block: B:16:0x003c  */
                /* JADX WARN: Removed duplicated region for block: B:22:0x005c A[RETURN] */
                @Override // o.jo2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1 r0 = (kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1 r0 = new kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 2
                        r4 = 1
                        if (r2 == 0) goto L3c
                        if (r2 == r4) goto L34
                        if (r2 != r3) goto L2c
                        kotlin.c.b(r8)
                        goto L5d
                    L2c:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L34:
                        java.lang.Object r7 = r0.L$0
                        o.jo2 r7 = (o.jo2) r7
                        kotlin.c.b(r8)
                        goto L51
                    L3c:
                        kotlin.c.b(r8)
                        o.jo2 r8 = r6.a
                        o.jv2 r2 = r6.b
                        r0.L$0 = r8
                        r0.label = r4
                        java.lang.Object r7 = r2.invoke(r7, r0)
                        if (r7 != r1) goto L4e
                        return r1
                    L4e:
                        r5 = r8
                        r8 = r7
                        r7 = r5
                    L51:
                        r2 = 0
                        r0.L$0 = r2
                        r0.label = r3
                        java.lang.Object r7 = r7.emit(r8, r0)
                        if (r7 != r1) goto L5d
                        return r1
                    L5d:
                        o.dd8 r7 = o.dd8.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.FlowKt__MergeKt$flatMapMerge$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // o.io2
            public Object collect(jo2 jo2Var, Continuation continuation) {
                Object collect = io2.this.collect(new AnonymousClass2(jo2Var, jv2Var), continuation);
                if (collect == dr3.f()) {
                    return collect;
                }
                return dd8.a;
            }
        }, i);
    }

    public static /* synthetic */ io2 b(io2 io2Var, int i, jv2 jv2Var, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = a;
        }
        return mo2.A(io2Var, i, jv2Var);
    }

    public static final io2 c(io2 io2Var) {
        return new a(io2Var);
    }

    public static final io2 d(io2 io2Var, int i) {
        if (i > 0) {
            if (i == 1) {
                return mo2.C(io2Var);
            }
            return new ChannelFlowMerge(io2Var, i, null, 0, null, 28, null);
        }
        throw new IllegalArgumentException(("Expected positive concurrency level, but had " + i).toString());
    }

    public static final io2 e(io2 io2Var, jv2 jv2Var) {
        return mo2.U(io2Var, new FlowKt__MergeKt$mapLatest$1(jv2Var, null));
    }

    public static final io2 f(io2 io2Var, lv2 lv2Var) {
        return new ChannelFlowTransformLatest(lv2Var, io2Var, null, 0, null, 28, null);
    }
}
