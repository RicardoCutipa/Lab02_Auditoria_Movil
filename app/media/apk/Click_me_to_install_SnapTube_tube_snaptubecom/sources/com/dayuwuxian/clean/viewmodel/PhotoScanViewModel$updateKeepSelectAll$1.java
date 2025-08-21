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
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1", f = "PhotoScanViewModel.kt", i = {}, l = {642}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$updateKeepSelectAll$1 extends SuspendLambda implements jv2 {
    /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 implements jo2 {
        public final /* synthetic */ PhotoScanViewModel a;
        public final /* synthetic */ c61 b;

        public AnonymousClass1(PhotoScanViewModel photoScanViewModel, c61 c61Var) {
            this.a = photoScanViewModel;
            this.b = c61Var;
        }

        /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
        /* JADX WARN: Removed duplicated region for block: B:16:0x0041  */
        /* JADX WARN: Removed duplicated region for block: B:27:0x009e  */
        /* JADX WARN: Removed duplicated region for block: B:32:0x00b9 A[RETURN] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final java.lang.Object a(boolean r9, kotlin.coroutines.Continuation r10) {
            /*
                r8 = this;
                boolean r0 = r10 instanceof com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1
                if (r0 == 0) goto L13
                r0 = r10
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1) r0
                int r1 = r0.label
                r2 = -2147483648(0xffffffff80000000, float:-0.0)
                r3 = r1 & r2
                if (r3 == 0) goto L13
                int r1 = r1 - r2
                r0.label = r1
                goto L18
            L13:
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1$emit$1
                r0.<init>(r8, r10)
            L18:
                java.lang.Object r10 = r0.result
                java.lang.Object r1 = o.dr3.f()
                int r2 = r0.label
                r3 = 2
                r4 = 1
                if (r2 == 0) goto L41
                if (r2 == r4) goto L39
                if (r2 != r3) goto L31
                java.lang.Object r9 = r0.L$0
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1 r9 = (com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1.AnonymousClass1) r9
                kotlin.c.b(r10)
                goto Lba
            L31:
                java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
                java.lang.String r10 = "call to 'resume' before 'invoke' with coroutine"
                r9.<init>(r10)
                throw r9
            L39:
                java.lang.Object r9 = r0.L$0
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1$1 r9 = (com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1.AnonymousClass1) r9
                kotlin.c.b(r10)
                goto L7d
            L41:
                kotlin.c.b(r10)
                r10 = r9 ^ 1
                o.cq5.p(r10)
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r10 = r8.a
                o.hz4 r10 = com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.e0(r10)
                java.lang.Object r10 = r10.getValue()
                java.util.List r10 = (java.util.List) r10
                java.util.Iterator r2 = r10.iterator()
            L59:
                boolean r5 = r2.hasNext()
                if (r5 == 0) goto L6b
                java.lang.Object r5 = r2.next()
                com.dayuwuxian.clean.bean.PhotoInfo r5 = (com.dayuwuxian.clean.bean.PhotoInfo) r5
                r6 = r9 ^ 1
                r5.setCheck(r6)
                goto L59
            L6b:
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r9 = r8.a
                o.hz4 r9 = com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.e0(r9)
                r0.L$0 = r8
                r0.label = r4
                java.lang.Object r9 = r9.emit(r10, r0)
                if (r9 != r1) goto L7c
                return r1
            L7c:
                r9 = r8
            L7d:
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r10 = r9.a
                o.hz4 r10 = com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.N(r10)
                com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r2 = r9.a
                o.hz4 r2 = com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.e0(r2)
                java.lang.Object r2 = r2.getValue()
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                java.util.ArrayList r5 = new java.util.ArrayList
                r5.<init>()
                java.util.Iterator r2 = r2.iterator()
            L98:
                boolean r6 = r2.hasNext()
                if (r6 == 0) goto Laf
                java.lang.Object r6 = r2.next()
                r7 = r6
                com.dayuwuxian.clean.bean.PhotoInfo r7 = (com.dayuwuxian.clean.bean.PhotoInfo) r7
                boolean r7 = r7.isChecked()
                if (r7 == 0) goto L98
                r5.add(r6)
                goto L98
            Laf:
                r0.L$0 = r9
                r0.label = r3
                java.lang.Object r10 = r10.emit(r5, r0)
                if (r10 != r1) goto Lba
                return r1
            Lba:
                o.c61 r9 = r9.b
                r10 = 0
                o.d61.d(r9, r10, r4, r10)
                o.dd8 r9 = o.dd8.a
                return r9
            */
            throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updateKeepSelectAll$1.AnonymousClass1.a(boolean, kotlin.coroutines.Continuation):java.lang.Object");
        }

        @Override // o.jo2
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Boolean) obj).booleanValue(), continuation);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$updateKeepSelectAll$1(PhotoScanViewModel photoScanViewModel, Continuation<? super PhotoScanViewModel$updateKeepSelectAll$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PhotoScanViewModel$updateKeepSelectAll$1 photoScanViewModel$updateKeepSelectAll$1 = new PhotoScanViewModel$updateKeepSelectAll$1(this.this$0, continuation);
        photoScanViewModel$updateKeepSelectAll$1.L$0 = obj;
        return photoScanViewModel$updateKeepSelectAll$1;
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
            io2 f2 = mo2.f(this.this$0.A0());
            AnonymousClass1 anonymousClass1 = new AnonymousClass1(this.this$0, (c61) this.L$0);
            this.label = 1;
            if (f2.collect(anonymousClass1, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$updateKeepSelectAll$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
