package net.pubnative.mediation.adapter.network;

import android.content.Context;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.be1;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.kh0;
import o.qi1;
import o.qw8;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "", "<anonymous>", "(Lo/c61;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$2", f = "SnaptubeUnionAdapter.kt", i = {}, l = {70}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes5.dex */
public final class SnaptubeUnionAdapter$fillVungleBiddingParam$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "", "<anonymous>", "(Lo/c61;)Ljava/lang/String;"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$2$1", f = "SnaptubeUnionAdapter.kt", i = {}, l = {181}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nSnaptubeUnionAdapter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SnaptubeUnionAdapter.kt\nnet/pubnative/mediation/adapter/network/SnaptubeUnionAdapter$fillVungleBiddingParam$2$1\n+ 2 CancellableContinuation.kt\nkotlinx/coroutines/CancellableContinuationKt\n*L\n1#1,180:1\n314#2,11:181\n*S KotlinDebug\n*F\n+ 1 SnaptubeUnionAdapter.kt\nnet/pubnative/mediation/adapter/network/SnaptubeUnionAdapter$fillVungleBiddingParam$2$1\n*L\n65#1:181,11\n*E\n"})
    /* renamed from: net.pubnative.mediation.adapter.network.SnaptubeUnionAdapter$fillVungleBiddingParam$2$1  reason: invalid class name */
    /* loaded from: classes5.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ Context $context;
        Object L$0;
        int label;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(Context context, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$context = context;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(this.$context, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object f = dr3.f();
            int i = this.label;
            if (i != 0) {
                if (i == 1) {
                    Context context = (Context) this.L$0;
                    c.b(obj);
                } else {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            } else {
                c.b(obj);
                Context context2 = this.$context;
                this.L$0 = context2;
                this.label = 1;
                kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(this), 1);
                kh0Var.y();
                kh0Var.resumeWith(Result.m508constructorimpl(qw8.i(context2)));
                obj = kh0Var.u();
                if (obj == dr3.f()) {
                    be1.c(this);
                }
                if (obj == f) {
                    return f;
                }
            }
            return obj;
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super String> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SnaptubeUnionAdapter$fillVungleBiddingParam$2(Context context, Continuation<? super SnaptubeUnionAdapter$fillVungleBiddingParam$2> continuation) {
        super(2, continuation);
        this.$context = context;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        SnaptubeUnionAdapter$fillVungleBiddingParam$2 snaptubeUnionAdapter$fillVungleBiddingParam$2 = new SnaptubeUnionAdapter$fillVungleBiddingParam$2(this.$context, continuation);
        snaptubeUnionAdapter$fillVungleBiddingParam$2.L$0 = obj;
        return snaptubeUnionAdapter$fillVungleBiddingParam$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        qi1 b;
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
            b = zd0.b((c61) this.L$0, null, null, new AnonymousClass1(this.$context, null), 3, null);
            this.label = 1;
            obj = b.l(this);
            if (obj == f) {
                return f;
            }
        }
        return obj;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super String> continuation) {
        return ((SnaptubeUnionAdapter$fillVungleBiddingParam$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
