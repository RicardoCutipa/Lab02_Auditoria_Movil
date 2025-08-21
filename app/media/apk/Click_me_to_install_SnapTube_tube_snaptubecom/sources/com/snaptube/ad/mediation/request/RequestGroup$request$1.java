package com.snaptube.ad.mediation.request;

import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.a56;
import o.c61;
import o.cc6;
import o.d61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.nn1;
import o.qi1;
import o.sp4;
import o.ux0;
import o.wu0;
import o.xd0;
import o.yi1;
import o.ys7;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002*\b\u0012\u0004\u0012\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/a56;", "Lcom/snaptube/ad/mediation/request/a;", "Lo/dd8;", "<anonymous>", "(Lo/a56;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.mediation.request.RequestGroup$request$1", f = "RequestGroup.kt", i = {}, l = {53}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nRequestGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestGroup.kt\ncom/snaptube/ad/mediation/request/RequestGroup$request$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1549#2:97\n1620#2,3:98\n*S KotlinDebug\n*F\n+ 1 RequestGroup.kt\ncom/snaptube/ad/mediation/request/RequestGroup$request$1\n*L\n41#1:97\n41#1:98,3\n*E\n"})
/* loaded from: classes3.dex */
public final class RequestGroup$request$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ RequestGroup this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.ad.mediation.request.RequestGroup$request$1$3", f = "RequestGroup.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
    @SourceDebugExtension({"SMAP\nRequestGroup.kt\nKotlin\n*S Kotlin\n*F\n+ 1 RequestGroup.kt\ncom/snaptube/ad/mediation/request/RequestGroup$request$1$3\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,96:1\n1855#2,2:97\n*S KotlinDebug\n*F\n+ 1 RequestGroup.kt\ncom/snaptube/ad/mediation/request/RequestGroup$request$1$3\n*L\n54#1:97,2\n*E\n"})
    /* renamed from: com.snaptube.ad.mediation.request.RequestGroup$request$1$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass3 extends SuspendLambda implements jv2 {
        final /* synthetic */ a56 $$this$channelFlow;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ RequestGroup this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.snaptube.ad.mediation.request.RequestGroup$request$1$3$2", f = "RequestGroup.kt", i = {}, l = {69}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.snaptube.ad.mediation.request.RequestGroup$request$1$3$2  reason: invalid class name */
        /* loaded from: classes3.dex */
        public static final class AnonymousClass2 extends SuspendLambda implements jv2 {
            int label;
            final /* synthetic */ RequestGroup this$0;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public AnonymousClass2(RequestGroup requestGroup, Continuation<? super AnonymousClass2> continuation) {
                super(2, continuation);
                this.this$0 = requestGroup;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new AnonymousClass2(this.this$0, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                long C;
                AtomicBoolean atomicBoolean;
                PubnativeAdModel pubnativeAdModel;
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
                    C = this.this$0.C();
                    this.label = 1;
                    if (yi1.a(C, this) == f) {
                        return f;
                    }
                }
                atomicBoolean = this.this$0.j;
                if (atomicBoolean.compareAndSet(false, true)) {
                    RequestGroup requestGroup = this.this$0;
                    pubnativeAdModel = requestGroup.k;
                    requestGroup.u(pubnativeAdModel);
                }
                return dd8.a;
            }

            @Override // o.jv2
            @Nullable
            public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                return ((AnonymousClass2) create(c61Var, continuation)).invokeSuspend(dd8.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass3(RequestGroup requestGroup, a56 a56Var, Continuation<? super AnonymousClass3> continuation) {
            super(2, continuation);
            this.this$0 = requestGroup;
            this.$$this$channelFlow = a56Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, this.$$this$channelFlow, continuation);
            anonymousClass3.L$0 = obj;
            return anonymousClass3;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            ArrayList<DeferredMediationNode> D;
            qi1 b;
            dr3.f();
            if (this.label == 0) {
                c.b(obj);
                c61 c61Var = (c61) this.L$0;
                D = this.this$0.D();
                a56 a56Var = this.$$this$channelFlow;
                RequestGroup requestGroup = this.this$0;
                for (DeferredMediationNode deferredMediationNode : D) {
                    b = zd0.b(c61Var, null, null, new RequestGroup$request$1$3$1$1(deferredMediationNode, a56Var, requestGroup, null), 3, null);
                    b.start();
                }
                zd0.d(c61Var, null, null, new AnonymousClass2(this.this$0, null), 3, null);
                return dd8.a;
            }
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass3) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RequestGroup$request$1(RequestGroup requestGroup, Continuation<? super RequestGroup$request$1> continuation) {
        super(2, continuation);
        this.this$0 = requestGroup;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        RequestGroup$request$1 requestGroup$request$1 = new RequestGroup$request$1(this.this$0, continuation);
        requestGroup$request$1.L$0 = obj;
        return requestGroup$request$1;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        String str;
        cc6 cc6Var;
        List list;
        List list2;
        List<sp4> list3;
        ArrayList D;
        String str2;
        String str3;
        cc6 cc6Var2;
        AtomicInteger B;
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
            a56 a56Var = (a56) this.L$0;
            str = RequestGroup.n;
            cc6Var = this.this$0.a;
            String b = cc6Var.b();
            list = this.this$0.b;
            int e = ((sp4) CollectionsKt___CollectionsKt.X(list)).e();
            list2 = this.this$0.b;
            int size = list2.size();
            ProductionEnv.debugLog(str, b + ": " + e + " priority layer size = " + size);
            list3 = this.this$0.b;
            RequestGroup requestGroup = this.this$0;
            ArrayList arrayList = new ArrayList(wu0.t(list3, 10));
            for (sp4 sp4Var : list3) {
                str2 = requestGroup.c;
                str3 = requestGroup.d;
                cc6Var2 = requestGroup.a;
                B = requestGroup.B();
                arrayList.add(new DeferredMediationNode(str2, str3, cc6Var2, B, sp4Var, d61.a(nn1.b()).Z()));
            }
            D = this.this$0.D();
            D.addAll(arrayList);
            ux0 b2 = ys7.b(null, 1, null);
            AnonymousClass3 anonymousClass3 = new AnonymousClass3(this.this$0, a56Var, null);
            this.label = 1;
            if (xd0.g(b2, anonymousClass3, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull a56 a56Var, @Nullable Continuation<? super dd8> continuation) {
        return ((RequestGroup$request$1) create(a56Var, continuation)).invokeSuspend(dd8.a);
    }
}
