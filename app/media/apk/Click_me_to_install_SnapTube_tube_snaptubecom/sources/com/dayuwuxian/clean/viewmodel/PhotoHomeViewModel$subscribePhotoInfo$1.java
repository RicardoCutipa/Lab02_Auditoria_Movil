package com.dayuwuxian.clean.viewmodel;

import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.io2;
import o.jo2;
import o.jv2;
import o.mo2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1", f = "PhotoHomeViewModel.kt", i = {}, l = {134}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoHomeViewModel$subscribePhotoInfo$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ PhotoHomeViewModel this$0;

    /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 implements jo2 {
        public final /* synthetic */ PhotoHomeViewModel a;

        public AnonymousClass1(PhotoHomeViewModel photoHomeViewModel) {
            this.a = photoHomeViewModel;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
        /* JADX WARN: Removed duplicated region for block: B:22:0x005d  */
        /* JADX WARN: Removed duplicated region for block: B:35:0x009e A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:36:0x009f  */
        /* JADX WARN: Removed duplicated region for block: B:39:0x00af A[RETURN] */
        /* JADX WARN: Removed duplicated region for block: B:40:0x00b0  */
        @Override // o.jo2
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object emit(java.util.List r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1
                if (r0 == 0) goto L13
                r0 = r10
                com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1$emit$1
                r0.<init>(r8, r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = o.dr3.f()
                int r2 = r0.label
                r3 = 3
                r4 = 2
                r5 = 1
                r6 = 0
                if (r2 == 0) goto L5d
                if (r2 == r5) goto L51
                if (r2 == r4) goto L40
                if (r2 != r3) goto L38
                java.lang.Object r9 = r0.L$0
                o.iz4 r9 = (o.iz4) r9
                kotlin.c.b(r10)     // Catch: java.lang.Throwable -> L35
                goto Lb1
            L35:
                r10 = move-exception
                goto Lbd
            L38:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L40:
                java.lang.Object r9 = r0.L$2
                com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel r9 = (com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel) r9
                java.lang.Object r2 = r0.L$1
                o.iz4 r2 = (o.iz4) r2
                java.lang.Object r4 = r0.L$0
                java.util.List r4 = (java.util.List) r4
                kotlin.c.b(r10)
                r10 = r2
                goto La1
            L51:
                java.lang.Object r9 = r0.L$1
                java.util.List r9 = (java.util.List) r9
                java.lang.Object r2 = r0.L$0
                com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1$1 r2 = (com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1.AnonymousClass1) r2
                kotlin.c.b(r10)
                goto L74
            L5d:
                kotlin.c.b(r10)
                com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel r10 = r8.a
                o.io2 r10 = r10.i0()
                r0.L$0 = r8
                r0.L$1 = r9
                r0.label = r5
                java.lang.Object r10 = o.mo2.v(r10, r0)
                if (r10 != r1) goto L73
                return r1
            L73:
                r2 = r8
            L74:
                java.lang.Boolean r10 = (java.lang.Boolean) r10
                boolean r10 = r10.booleanValue()
                if (r10 == 0) goto L88
                com.dayuwuxian.clean.photo.scan.PhotoScanManager r10 = com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
                boolean r10 = r10.o()
                if (r10 == 0) goto L85
                goto L88
            L85:
                o.dd8 r9 = o.dd8.a
                return r9
            L88:
                com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel r10 = r2.a
                o.iz4 r10 = com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel.S(r10)
                com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel r2 = r2.a
                r0.L$0 = r9
                r0.L$1 = r10
                r0.L$2 = r2
                r0.label = r4
                java.lang.Object r4 = r10.a(r6, r0)
                if (r4 != r1) goto L9f
                return r1
            L9f:
                r4 = r9
                r9 = r2
            La1:
                r0.L$0 = r10     // Catch: java.lang.Throwable -> Lb9
                r0.L$1 = r6     // Catch: java.lang.Throwable -> Lb9
                r0.L$2 = r6     // Catch: java.lang.Throwable -> Lb9
                r0.label = r3     // Catch: java.lang.Throwable -> Lb9
                java.lang.Object r9 = com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel.y(r9, r4, r0)     // Catch: java.lang.Throwable -> Lb9
                if (r9 != r1) goto Lb0
                return r1
            Lb0:
                r9 = r10
            Lb1:
                o.dd8 r10 = o.dd8.a     // Catch: java.lang.Throwable -> L35
                r9.b(r6)
                o.dd8 r9 = o.dd8.a
                return r9
            Lb9:
                r9 = move-exception
                r7 = r10
                r10 = r9
                r9 = r7
            Lbd:
                r9.b(r6)
                throw r10
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$subscribePhotoInfo$1.AnonymousClass1.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoHomeViewModel$subscribePhotoInfo$1(PhotoHomeViewModel photoHomeViewModel, Continuation<? super PhotoHomeViewModel$subscribePhotoInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = photoHomeViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoHomeViewModel$subscribePhotoInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        io2 io2Var;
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
            io2Var = this.this$0.h;
            io2 Q = mo2.Q(io2Var, 50L);
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0);
            this.label = 1;
            if (Q.collect(anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoHomeViewModel$subscribePhotoInfo$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
