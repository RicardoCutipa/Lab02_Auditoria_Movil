package com.dayuwuxian.clean.photo.dao;

import com.dayuwuxian.clean.bean.PhotoInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$insertPhotos$1", f = "PhotoInfoRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoInfoRepository$insertPhotos$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<PhotoInfo> $photos;
    int label;
    final /* synthetic */ PhotoInfoRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoInfoRepository$insertPhotos$1(PhotoInfoRepository photoInfoRepository, List<PhotoInfo> list, Continuation<? super PhotoInfoRepository$insertPhotos$1> continuation) {
        super(2, continuation);
        this.this$0 = photoInfoRepository;
        this.$photos = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoInfoRepository$insertPhotos$1(this.this$0, this.$photos, continuation);
    }

    /* JADX WARN: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r2 == null) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x0032, code lost:
        return o.dd8.a;
     */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r2) {
        /*
            r1 = this;
            o.dr3.f()
            int r0 = r1.label
            if (r0 != 0) goto L3f
            kotlin.c.b(r2)
            com.dayuwuxian.clean.photo.dao.PhotoInfoRepository r2 = r1.this$0     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            com.dayuwuxian.clean.photo.dao.PhotoInfoDao r2 = com.dayuwuxian.clean.photo.dao.PhotoInfoRepository.b(r2)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.util.List<com.dayuwuxian.clean.bean.PhotoInfo> r0 = r1.$photos     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            r2.insertAll(r0)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            com.dayuwuxian.clean.photo.dao.PhotoInfoRepository r2 = r1.this$0
            o.tu2 r2 = r2.m()
            if (r2 == 0) goto L30
        L1d:
            r2.invoke()
            goto L30
        L21:
            r2 = move-exception
            goto L33
        L23:
            r2 = move-exception
            r2.printStackTrace()     // Catch: java.lang.Throwable -> L21
            com.dayuwuxian.clean.photo.dao.PhotoInfoRepository r2 = r1.this$0
            o.tu2 r2 = r2.m()
            if (r2 == 0) goto L30
            goto L1d
        L30:
            o.dd8 r2 = o.dd8.a
            return r2
        L33:
            com.dayuwuxian.clean.photo.dao.PhotoInfoRepository r0 = r1.this$0
            o.tu2 r0 = r0.m()
            if (r0 == 0) goto L3e
            r0.invoke()
        L3e:
            throw r2
        L3f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r2.<init>(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$insertPhotos$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoInfoRepository$insertPhotos$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
