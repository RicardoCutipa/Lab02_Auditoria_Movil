package com.dayuwuxian.clean.repository;

import com.dayuwuxian.clean.repository.AppInfoRepository;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.d61;
import o.dd8;
import o.dr3;
import o.jo2;
import o.jv2;
import o.kk0;
import o.mo2;
import o.nn1;
import o.yj0;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u0000H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"Lo/jo2;", "", "Lcom/dayuwuxian/clean/bean/AppInfo;", "Lo/dd8;", "<anonymous>", "(Lo/jo2;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1", f = "AppInfoRepository.kt", i = {}, l = {58}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class AppInfoRepository$getAppInfos$1 extends SuspendLambda implements jv2 {
    private /* synthetic */ Object L$0;
    int label;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1", f = "AppInfoRepository.kt", i = {}, l = {77}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ jo2 $$this$flow;
        private /* synthetic */ Object L$0;
        int label;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1$1", f = "AppInfoRepository.kt", i = {}, l = {70, 71}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C01941 extends SuspendLambda implements jv2 {
            final /* synthetic */ a $observer;
            final /* synthetic */ yj0 $observerChannel;
            final /* synthetic */ yj0 $resultChannel;
            Object L$0;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C01941(a aVar, yj0 yj0Var, yj0 yj0Var2, Continuation<? super C01941> continuation) {
                super(2, continuation);
                this.$observer = aVar;
                this.$observerChannel = yj0Var;
                this.$resultChannel = yj0Var2;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C01941(this.$observer, this.$observerChannel, this.$resultChannel, continuation);
            }

            /* JADX WARN: Removed duplicated region for block: B:20:0x0043 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:21:0x0044  */
            /* JADX WARN: Removed duplicated region for block: B:24:0x004f A[Catch: all -> 0x0017, TRY_LEAVE, TryCatch #0 {all -> 0x0017, blocks: (B:7:0x0012, B:18:0x0039, B:22:0x0047, B:24:0x004f, B:14:0x0025, B:17:0x002c), top: B:31:0x0008 }] */
            /* JADX WARN: Removed duplicated region for block: B:27:0x0073  */
            /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:25:0x0070 -> B:8:0x0015). Please submit an issue!!! */
            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @org.jetbrains.annotations.Nullable
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
                /*
                    r8 = this;
                    java.lang.Object r0 = o.dr3.f()
                    int r1 = r8.label
                    r2 = 2
                    r3 = 1
                    if (r1 == 0) goto L29
                    if (r1 == r3) goto L21
                    if (r1 != r2) goto L19
                    java.lang.Object r1 = r8.L$0
                    o.jk0 r1 = (o.jk0) r1
                    kotlin.c.b(r9)     // Catch: java.lang.Throwable -> L17
                L15:
                    r9 = r1
                    goto L39
                L17:
                    r9 = move-exception
                    goto L7d
                L19:
                    java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                    java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
                    r9.<init>(r0)
                    throw r9
                L21:
                    java.lang.Object r1 = r8.L$0
                    o.jk0 r1 = (o.jk0) r1
                    kotlin.c.b(r9)     // Catch: java.lang.Throwable -> L17
                    goto L47
                L29:
                    kotlin.c.b(r9)
                    com.dayuwuxian.clean.repository.AppInfoRepository r9 = com.dayuwuxian.clean.repository.AppInfoRepository.a     // Catch: java.lang.Throwable -> L17
                    com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1$a r1 = r8.$observer     // Catch: java.lang.Throwable -> L17
                    com.dayuwuxian.clean.repository.AppInfoRepository.b(r9, r1)     // Catch: java.lang.Throwable -> L17
                    o.yj0 r9 = r8.$observerChannel     // Catch: java.lang.Throwable -> L17
                    o.jk0 r9 = r9.iterator()     // Catch: java.lang.Throwable -> L17
                L39:
                    r8.L$0 = r9     // Catch: java.lang.Throwable -> L17
                    r8.label = r3     // Catch: java.lang.Throwable -> L17
                    java.lang.Object r1 = r9.a(r8)     // Catch: java.lang.Throwable -> L17
                    if (r1 != r0) goto L44
                    return r0
                L44:
                    r7 = r1
                    r1 = r9
                    r9 = r7
                L47:
                    java.lang.Boolean r9 = (java.lang.Boolean) r9     // Catch: java.lang.Throwable -> L17
                    boolean r9 = r9.booleanValue()     // Catch: java.lang.Throwable -> L17
                    if (r9 == 0) goto L73
                    r1.next()     // Catch: java.lang.Throwable -> L17
                    o.yj0 r9 = r8.$resultChannel     // Catch: java.lang.Throwable -> L17
                    com.dayuwuxian.clean.repository.AppInfoRepository r4 = com.dayuwuxian.clean.repository.AppInfoRepository.a     // Catch: java.lang.Throwable -> L17
                    android.content.Context r5 = com.wandoujia.base.config.GlobalConfig.getAppContext()     // Catch: java.lang.Throwable -> L17
                    r6 = 0
                    java.util.List r5 = com.dayuwuxian.clean.util.AppUtil.B(r5, r6)     // Catch: java.lang.Throwable -> L17
                    java.lang.String r6 = "getInstalledApplicationI…g.getAppContext(), false)"
                    o.cr3.e(r5, r6)     // Catch: java.lang.Throwable -> L17
                    java.util.List r4 = r4.e(r5)     // Catch: java.lang.Throwable -> L17
                    r8.L$0 = r1     // Catch: java.lang.Throwable -> L17
                    r8.label = r2     // Catch: java.lang.Throwable -> L17
                    java.lang.Object r9 = r9.E(r4, r8)     // Catch: java.lang.Throwable -> L17
                    if (r9 != r0) goto L15
                    return r0
                L73:
                    com.dayuwuxian.clean.repository.AppInfoRepository r9 = com.dayuwuxian.clean.repository.AppInfoRepository.a
                    com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1$a r0 = r8.$observer
                    com.dayuwuxian.clean.repository.AppInfoRepository.c(r9, r0)
                    o.dd8 r9 = o.dd8.a
                    return r9
                L7d:
                    com.dayuwuxian.clean.repository.AppInfoRepository r0 = com.dayuwuxian.clean.repository.AppInfoRepository.a
                    com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1$a r1 = r8.$observer
                    com.dayuwuxian.clean.repository.AppInfoRepository.c(r0, r1)
                    throw r9
                */
                throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1.AnonymousClass1.C01941.invokeSuspend(java.lang.Object):java.lang.Object");
            }

            @Override // o.jv2
            @Nullable
            public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                return ((C01941) create(c61Var, continuation)).invokeSuspend(dd8.a);
            }
        }

        /* renamed from: com.dayuwuxian.clean.repository.AppInfoRepository$getAppInfos$1$1$a */
        /* loaded from: classes2.dex */
        public static final class a implements AppInfoRepository.a {
            public final /* synthetic */ yj0 a;

            public a(yj0 yj0Var) {
                this.a = yj0Var;
            }

            @Override // com.dayuwuxian.clean.repository.AppInfoRepository.a
            public void onUpdate() {
                this.a.n(dd8.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(jo2 jo2Var, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.$$this$flow = jo2Var;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.$$this$flow, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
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
                c61 c61Var = (c61) this.L$0;
                yj0 b = kk0.b(-1, null, null, 6, null);
                a aVar = new a(b);
                b.n(dd8.a);
                yj0 b2 = kk0.b(0, null, null, 7, null);
                zd0.d(c61Var, nn1.b(), null, new C01941(aVar, b, b2, null), 2, null);
                jo2 jo2Var = this.$$this$flow;
                this.label = 1;
                if (mo2.s(jo2Var, b2, this) == f) {
                    return f;
                }
            }
            return dd8.a;
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    public AppInfoRepository$getAppInfos$1(Continuation<? super AppInfoRepository$getAppInfos$1> continuation) {
        super(2, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        AppInfoRepository$getAppInfos$1 appInfoRepository$getAppInfos$1 = new AppInfoRepository$getAppInfos$1(continuation);
        appInfoRepository$getAppInfos$1.L$0 = obj;
        return appInfoRepository$getAppInfos$1;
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
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((jo2) this.L$0, null);
            this.label = 1;
            if (d61.e(anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AppInfoRepository$getAppInfos$1) create(jo2Var, continuation)).invokeSuspend(dd8.a);
    }
}
