package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoInfo;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$undoDeleteKeepItem$1", f = "PhotoScanViewModel.kt", i = {0}, l = {374, 375}, m = "invokeSuspend", n = {"newList"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nPhotoScanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$undoDeleteKeepItem$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,754:1\n766#2:755\n857#2,2:756\n*S KotlinDebug\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$undoDeleteKeepItem$1\n*L\n374#1:755\n374#1:756,2\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$undoDeleteKeepItem$1 extends SuspendLambda implements jv2 {
    Object L$0;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$undoDeleteKeepItem$1(PhotoScanViewModel photoScanViewModel, Continuation<? super PhotoScanViewModel$undoDeleteKeepItem$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$undoDeleteKeepItem$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List arrayList;
        Set<PhotoInfo> set;
        hz4 hz4Var;
        hz4 hz4Var2;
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
            arrayList = (List) this.L$0;
            c.b(obj);
        } else {
            c.b(obj);
            arrayList = new ArrayList();
            set = this.this$0.w;
            for (PhotoInfo photoInfo : set) {
                arrayList.add(photoInfo);
            }
            hz4Var = this.this$0.x;
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : arrayList) {
                if (((PhotoInfo) obj2).isChecked()) {
                    arrayList2.add(obj2);
                }
            }
            this.L$0 = arrayList;
            this.label = 1;
            if (hz4Var.emit(arrayList2, this) == f) {
                return f;
            }
        }
        hz4Var2 = this.this$0.v;
        this.L$0 = null;
        this.label = 2;
        if (hz4Var2.emit(arrayList, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$undoDeleteKeepItem$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
