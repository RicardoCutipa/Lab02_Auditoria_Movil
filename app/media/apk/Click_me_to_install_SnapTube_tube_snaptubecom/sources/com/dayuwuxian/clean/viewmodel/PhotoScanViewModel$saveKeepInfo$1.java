package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$saveKeepInfo$1", f = "PhotoScanViewModel.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$saveKeepInfo$1 extends SuspendLambda implements jv2 {
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$saveKeepInfo$1(PhotoScanViewModel photoScanViewModel, Continuation<? super PhotoScanViewModel$saveKeepInfo$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$saveKeepInfo$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        hz4 hz4Var;
        PhotoInfoRepository photoInfoRepository;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            hz4Var = this.this$0.v;
            List<PhotoInfo> list = (List) hz4Var.getValue();
            for (PhotoInfo photoInfo : list) {
                photoInfo.setEditState(1);
            }
            photoInfoRepository = this.this$0.a;
            PhotoInfoRepository.s(photoInfoRepository, list, null, 2, null);
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$saveKeepInfo$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
