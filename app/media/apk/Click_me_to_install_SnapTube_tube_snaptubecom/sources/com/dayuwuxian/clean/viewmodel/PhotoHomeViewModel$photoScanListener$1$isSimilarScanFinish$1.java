package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1", f = "PhotoHomeViewModel.kt", i = {0, 0, 1, 1, 2, 2}, l = {341, 78, 79}, m = "invokeSuspend", n = {"it", "$this$withLock_u24default$iv", "it", "$this$withLock_u24default$iv", "it", "$this$withLock_u24default$iv"}, s = {"L$0", "L$1", "L$0", "L$1", "L$0", "L$1"})
@SourceDebugExtension({"SMAP\nPhotoHomeViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoHomeViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1\n+ 2 Mutex.kt\nkotlinx/coroutines/sync/MutexKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,335:1\n107#2,8:336\n116#2:345\n115#2:346\n1#3:344\n*S KotlinDebug\n*F\n+ 1 PhotoHomeViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1\n*L\n75#1:336,8\n75#1:345\n75#1:346\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<PhotoSizeInfo> $photoInfos;
    /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;
    final /* synthetic */ PhotoHomeViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1(PhotoHomeViewModel photoHomeViewModel, List<PhotoSizeInfo> list, Continuation<? super PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1> continuation) {
        super(2, continuation);
        this.this$0 = photoHomeViewModel;
        this.$photoInfos = list;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1 photoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1 = new PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1(this.this$0, this.$photoInfos, continuation);
        photoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1.L$0 = obj;
        return photoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1;
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x00aa A[Catch: all -> 0x00a5, TryCatch #0 {all -> 0x00a5, blocks: (B:29:0x009f, B:33:0x00aa, B:34:0x00ae, B:23:0x007a, B:25:0x0088), top: B:43:0x007a }] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x00be A[RETURN] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00bf  */
    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @org.jetbrains.annotations.Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            Method dump skipped, instructions count: 214
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
