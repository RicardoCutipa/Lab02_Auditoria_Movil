package com.dayuwuxian.clean.viewmodel;

import android.net.Uri;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.hj1;
import o.jv2;
import o.uj1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$deleteFile$1", f = "PhotoScanViewModel.kt", i = {}, l = {349}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$deleteFile$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<PhotoInfo> $deleteList;
    final /* synthetic */ List<Uri> $paths;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public PhotoScanViewModel$deleteFile$1(PhotoScanViewModel photoScanViewModel, List<? extends Uri> list, List<PhotoInfo> list2, Continuation<? super PhotoScanViewModel$deleteFile$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
        this.$paths = list;
        this.$deleteList = list2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$deleteFile$1(this.this$0, this.$paths, this.$deleteList, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        hj1 hj1Var;
        PhotoInfoRepository photoInfoRepository;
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
            hj1Var = this.this$0.b;
            uj1.a aVar = new uj1.a(this.$paths);
            this.label = 1;
            obj = hj1Var.a(aVar, this);
            if (obj == f) {
                return f;
            }
        }
        Map map = (Map) obj;
        this.this$0.B = "";
        photoInfoRepository = this.this$0.a;
        PhotoInfoRepository.d(photoInfoRepository, this.$deleteList, null, 2, null);
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$deleteFile$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
