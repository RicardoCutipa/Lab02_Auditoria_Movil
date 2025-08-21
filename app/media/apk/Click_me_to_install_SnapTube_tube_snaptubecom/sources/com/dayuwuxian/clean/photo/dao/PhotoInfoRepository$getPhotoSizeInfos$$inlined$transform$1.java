package com.dayuwuxian.clean.photo.dao;

import com.vungle.ads.internal.protos.Sdk;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0004\u001a\u00020\u0003\"\u0004\b\u0000\u0010\u0000\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u0002H\u008a@¢\u0006\u0004\b\u0004\u0010\u0005"}, d2 = {"T", "R", "Lo/jo2;", "Lo/dd8;", "<anonymous>", "(Lo/jo2;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1", f = "PhotoInfoRepository.kt", i = {}, l = {40}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1\n*L\n1#1,222:1\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ io2 $this_transform;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PhotoInfoRepository this$0;

    /* renamed from: com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 implements jo2 {
        public final /* synthetic */ jo2 a;
        public final /* synthetic */ PhotoInfoRepository b;

        @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
        @DebugMetadata(c = "com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1$1", f = "PhotoInfoRepository.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
        @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$transform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
        /* renamed from: com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C01931 extends ContinuationImpl {
            int label;
            /* synthetic */ Object result;

            public C01931(Continuation continuation) {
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

        public AnonymousClass1(jo2 jo2Var, PhotoInfoRepository photoInfoRepository) {
            this.b = photoInfoRepository;
            this.a = jo2Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
        /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
        @Override // o.jo2
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
            /*
                r4 = this;
                boolean r0 = r6 instanceof com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1.AnonymousClass1.C01931
                if (r0 == 0) goto L13
                r0 = r6
                com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1$1$1 r0 = (com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1.AnonymousClass1.C01931) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1$1$1 r0 = new com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1$1$1
                r0.<init>(r6)
            L18:
                java.lang.Object r6 = r0.result
                java.lang.Object r1 = o.dr3.f()
                int r2 = r0.label
                r3 = 1
                if (r2 == 0) goto L31
                if (r2 != r3) goto L29
                kotlin.c.b(r6)
                goto L4b
            L29:
                java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                r5.<init>(r6)
                throw r5
            L31:
                kotlin.c.b(r6)
                o.jo2 r6 = r4.a
                java.lang.Number r5 = (java.lang.Number) r5
                int r5 = r5.intValue()
                com.dayuwuxian.clean.photo.dao.PhotoInfoRepository r2 = r4.b
                java.util.List r5 = com.dayuwuxian.clean.photo.dao.PhotoInfoRepository.a(r2, r5)
                r0.label = r3
                java.lang.Object r5 = r6.emit(r5, r0)
                if (r5 != r1) goto L4b
                return r1
            L4b:
                o.dd8 r5 = o.dd8.a
                return r5
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1.AnonymousClass1.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1(io2 io2Var, Continuation continuation, PhotoInfoRepository photoInfoRepository) {
        super(2, continuation);
        this.$this_transform = io2Var;
        this.this$0 = photoInfoRepository;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1 photoInfoRepository$getPhotoSizeInfos$$inlined$transform$1 = new PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1(this.$this_transform, continuation, this.this$0);
        photoInfoRepository$getPhotoSizeInfos$$inlined$transform$1.L$0 = obj;
        return photoInfoRepository$getPhotoSizeInfos$$inlined$transform$1;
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
            io2 io2Var = this.$this_transform;
            AnonymousClass1 anonymousClass1 = new AnonymousClass1((jo2) this.L$0, this.this$0);
            this.label = 1;
            if (io2Var.collect(anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1) create(jo2Var, continuation)).invokeSuspend(dd8.a);
    }
}
