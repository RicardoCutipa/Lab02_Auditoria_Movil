package com.dayuwuxian.clean.photo.dao;

import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.dd8;
import o.dr3;
import o.jo2;
import o.lv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0006\u0010\u0004\u001a\u00020\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"Lo/jo2;", "", "Lcom/dayuwuxian/clean/bean/PhotoSizeInfo;", "", "it", "Lo/dd8;", "<anonymous>", "(Lo/jo2;Ljava/lang/Throwable;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPhotoSizeInfos$2", f = "PhotoInfoRepository.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoInfoRepository$getPhotoSizeInfos$2 extends SuspendLambda implements lv2 {
    /* synthetic */ Object L$0;
    int label;

    public PhotoInfoRepository$getPhotoSizeInfos$2(Continuation<? super PhotoInfoRepository$getPhotoSizeInfos$2> continuation) {
        super(3, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            ProductionEnv.printStacktrace((Throwable) this.L$0);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.lv2
    @Nullable
    public final Object invoke(@NotNull jo2 jo2Var, @NotNull Throwable th, @Nullable Continuation<? super dd8> continuation) {
        PhotoInfoRepository$getPhotoSizeInfos$2 photoInfoRepository$getPhotoSizeInfos$2 = new PhotoInfoRepository$getPhotoSizeInfos$2(continuation);
        photoInfoRepository$getPhotoSizeInfos$2.L$0 = th;
        return photoInfoRepository$getPhotoSizeInfos$2.invokeSuspend(dd8.a);
    }
}
