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
import kotlin.jvm.internal.Ref$IntRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$deleteKeepPhotos$1", f = "PhotoScanViewModel.kt", i = {0}, l = {437, 438}, m = "invokeSuspend", n = {"newList"}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nPhotoScanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$deleteKeepPhotos$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,754:1\n1855#2,2:755\n766#2:757\n857#2,2:758\n*S KotlinDebug\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$deleteKeepPhotos$1\n*L\n425#1:755,2\n437#1:757\n437#1:758,2\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$deleteKeepPhotos$1 extends SuspendLambda implements jv2 {
    Object L$0;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$deleteKeepPhotos$1(PhotoScanViewModel photoScanViewModel, Continuation<? super PhotoScanViewModel$deleteKeepPhotos$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$deleteKeepPhotos$1(this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Set set;
        hz4 hz4Var;
        hz4 hz4Var2;
        List list;
        Set set2;
        hz4 hz4Var3;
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
            list = (List) this.L$0;
            c.b(obj);
        } else {
            c.b(obj);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ArrayList arrayList = new ArrayList();
            set = this.this$0.w;
            set.clear();
            hz4Var = this.this$0.v;
            ArrayList arrayList2 = new ArrayList();
            PhotoScanViewModel photoScanViewModel = this.this$0;
            for (PhotoInfo photoInfo : (List) hz4Var.getValue()) {
                int attributeFlags = photoInfo.getAttributeFlags();
                if (!photoInfo.isChecked()) {
                    arrayList2.add(photoInfo);
                } else {
                    photoInfo.setClassify(240);
                    ref$IntRef.element++;
                    arrayList.add(photoInfo);
                }
                set2 = photoScanViewModel.w;
                set2.add(photoInfo.copyValue(attributeFlags));
            }
            this.this$0.s = arrayList;
            hz4Var2 = this.this$0.x;
            ArrayList arrayList3 = new ArrayList();
            for (Object obj2 : arrayList2) {
                if (((PhotoInfo) obj2).isChecked()) {
                    arrayList3.add(obj2);
                }
            }
            this.L$0 = arrayList2;
            this.label = 1;
            if (hz4Var2.emit(arrayList3, this) == f) {
                return f;
            }
            list = arrayList2;
        }
        hz4Var3 = this.this$0.v;
        this.L$0 = null;
        this.label = 2;
        if (hz4Var3.emit(list, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$deleteKeepPhotos$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
