package com.snaptube.ad.preload;

import com.snaptube.ad.preload.AdResourceService;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.TimeoutKt;
import o.c61;
import o.cr3;
import o.cz4;
import o.dd8;
import o.dr3;
import o.fh4;
import o.jv2;
import o.nn1;
import o.of0;
import o.vu2;
import o.xd0;
import o.xp4;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.mozilla.javascript.Token;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$internalLoad$1", f = "AdResourceService.kt", i = {}, l = {137}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes3.dex */
public final class AdResourceService$internalLoad$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ xp4 $result;
    final /* synthetic */ long $timeOut;
    final /* synthetic */ boolean $unzip;
    final /* synthetic */ String $url;
    final /* synthetic */ long $validDuration;
    int label;
    final /* synthetic */ AdResourceService this$0;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$internalLoad$1$1", f = "AdResourceService.kt", i = {0}, l = {138, Token.CONST}, m = "invokeSuspend", n = {"$this$withTimeout"}, s = {"L$0"})
    @SourceDebugExtension({"SMAP\nAdResourceService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdResourceService.kt\ncom/snaptube/ad/preload/AdResourceService$internalLoad$1$1\n+ 2 MapsJVM.kt\nkotlin/collections/MapsKt__MapsJVMKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n73#2,2:339\n1#3:341\n*S KotlinDebug\n*F\n+ 1 AdResourceService.kt\ncom/snaptube/ad/preload/AdResourceService$internalLoad$1$1\n*L\n142#1:339,2\n142#1:341\n*E\n"})
    /* renamed from: com.snaptube.ad.preload.AdResourceService$internalLoad$1$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        final /* synthetic */ xp4 $result;
        final /* synthetic */ boolean $unzip;
        final /* synthetic */ String $url;
        final /* synthetic */ long $validDuration;
        private /* synthetic */ Object L$0;
        int label;
        final /* synthetic */ AdResourceService this$0;

        @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
        @DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$internalLoad$1$1$1", f = "AdResourceService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
        /* renamed from: com.snaptube.ad.preload.AdResourceService$internalLoad$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes3.dex */
        public static final class C03661 extends SuspendLambda implements jv2 {
            final /* synthetic */ xp4 $result;
            final /* synthetic */ cz4 $source;
            int label;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C03661(cz4 cz4Var, xp4 xp4Var, Continuation<? super C03661> continuation) {
                super(2, continuation);
                this.$source = cz4Var;
                this.$result = xp4Var;
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @NotNull
            public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                return new C03661(this.$source, this.$result, continuation);
            }

            @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
            @Nullable
            public final Object invokeSuspend(@NotNull Object obj) {
                dr3.f();
                if (this.label == 0) {
                    c.b(obj);
                    if (!cr3.a(this.$source, this.$result)) {
                        final xp4 xp4Var = this.$result;
                        xp4Var.q(this.$source, new AdResourceService.e(new vu2() { // from class: com.snaptube.ad.preload.AdResourceService.internalLoad.1.1.1.1
                            {
                                super(1);
                            }

                            @Override // o.vu2
                            public /* bridge */ /* synthetic */ Object invoke(Object obj2) {
                                invoke((AdResourceService.CacheState) obj2);
                                return dd8.a;
                            }

                            public final void invoke(AdResourceService.CacheState cacheState) {
                                xp4.this.m(cacheState);
                            }
                        }));
                    }
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            @Override // o.jv2
            @Nullable
            public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                return ((C03661) create(c61Var, continuation)).invokeSuspend(dd8.a);
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public AnonymousClass1(AdResourceService adResourceService, String str, xp4 xp4Var, long j, boolean z, Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
            this.this$0 = adResourceService;
            this.$url = str;
            this.$result = xp4Var;
            this.$validDuration = j;
            this.$unzip = z;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$url, this.$result, this.$validDuration, this.$unzip, continuation);
            anonymousClass1.L$0 = obj;
            return anonymousClass1;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            c61 c61Var;
            Object f = dr3.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    if (i == 2) {
                        c.b(obj);
                        return dd8.a;
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c61Var = (c61) this.L$0;
                c.b(obj);
            } else {
                c.b(obj);
                c61Var = (c61) this.L$0;
                AdResourceService adResourceService = this.this$0;
                String str = this.$url;
                this.L$0 = c61Var;
                this.label = 1;
                obj = adResourceService.L(str, this);
                if (obj == f) {
                    return f;
                }
            }
            c61 c61Var2 = c61Var;
            if (!((Boolean) obj).booleanValue()) {
                ConcurrentHashMap F = this.this$0.F();
                String str2 = this.$url;
                xp4 xp4Var = this.$result;
                AdResourceService adResourceService2 = this.this$0;
                long j = this.$validDuration;
                boolean z = this.$unzip;
                Object obj2 = F.get(str2);
                if (obj2 == null) {
                    zd0.d(c61Var2, null, null, new AdResourceService$internalLoad$1$1$source$1$1(adResourceService2, str2, j, z, xp4Var, null), 3, null);
                    Object putIfAbsent = F.putIfAbsent(str2, xp4Var);
                    if (putIfAbsent != 0) {
                        xp4Var = putIfAbsent;
                    }
                    obj2 = xp4Var;
                }
                fh4 c = nn1.c();
                C03661 c03661 = new C03661((cz4) obj2, this.$result, null);
                this.L$0 = null;
                this.label = 2;
                if (xd0.g(c, c03661, this) == f) {
                    return f;
                }
            } else {
                String str3 = this.$url;
                String d = of0.d(str3);
                ProductionEnv.d("AdResourceService", "internalLoad hasCache " + str3 + ", " + d);
                this.$result.m(AdResourceService.CacheState.DISK);
            }
            return dd8.a;
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AdResourceService$internalLoad$1(long j, AdResourceService adResourceService, String str, xp4 xp4Var, long j2, boolean z, Continuation<? super AdResourceService$internalLoad$1> continuation) {
        super(2, continuation);
        this.$timeOut = j;
        this.this$0 = adResourceService;
        this.$url = str;
        this.$result = xp4Var;
        this.$validDuration = j2;
        this.$unzip = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new AdResourceService$internalLoad$1(this.$timeOut, this.this$0, this.$url, this.$result, this.$validDuration, this.$unzip, continuation);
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
            long j = this.$timeOut;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, this.$url, this.$result, this.$validDuration, this.$unzip, null);
            this.label = 1;
            if (TimeoutKt.c(j, anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((AdResourceService$internalLoad$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
