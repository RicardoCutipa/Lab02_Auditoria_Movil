package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoInfo;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$BooleanRef;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$onKeepCheckedChange$1", f = "PhotoScanViewModel.kt", i = {0, 1}, l = {549, 550}, m = "invokeSuspend", n = {"isChangeChecked", "isChangeChecked"}, s = {"L$0", "L$0"})
@SourceDebugExtension({"SMAP\nPhotoScanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$onKeepCheckedChange$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,754:1\n1855#2,2:755\n766#2:757\n857#2,2:758\n*S KotlinDebug\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$onKeepCheckedChange$1\n*L\n543#1:755,2\n550#1:757\n550#1:758,2\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$onKeepCheckedChange$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ boolean $checked;
    final /* synthetic */ boolean $isPreview;
    final /* synthetic */ PhotoInfo $photoInfo;
    Object L$0;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$onKeepCheckedChange$1(PhotoScanViewModel photoScanViewModel, boolean z, PhotoInfo photoInfo, boolean z2, Continuation<? super PhotoScanViewModel$onKeepCheckedChange$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
        this.$isPreview = z;
        this.$photoInfo = photoInfo;
        this.$checked = z2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$onKeepCheckedChange$1(this.this$0, this.$isPreview, this.$photoInfo, this.$checked, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        Ref$BooleanRef ref$BooleanRef;
        hz4 hz4Var;
        hz4 hz4Var2;
        hz4 hz4Var3;
        hz4 hz4Var4;
        Ref$BooleanRef ref$BooleanRef2;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    ref$BooleanRef2 = (Ref$BooleanRef) this.L$0;
                    c.b(obj);
                    if (ref$BooleanRef2.element && this.$isPreview) {
                        this.this$0.b1(this.$photoInfo.getUri(), this.$photoInfo.getParentTag());
                    }
                    return dd8.a;
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            c.b(obj);
            ref$BooleanRef = (Ref$BooleanRef) this.L$0;
        } else {
            c.b(obj);
            ref$BooleanRef = new Ref$BooleanRef();
            hz4Var = this.this$0.v;
            List<PhotoInfo> list = (List) hz4Var.getValue();
            PhotoInfo photoInfo = this.$photoInfo;
            boolean z = this.$checked;
            for (PhotoInfo photoInfo2 : list) {
                if (cr3.a(photoInfo2.getUri(), photoInfo.getUri())) {
                    photoInfo2.setCheck(z);
                    ref$BooleanRef.element = true;
                }
            }
            hz4Var2 = this.this$0.v;
            this.L$0 = ref$BooleanRef;
            this.label = 1;
            if (hz4Var2.emit(list, this) == f) {
                return f;
            }
        }
        hz4Var3 = this.this$0.x;
        hz4Var4 = this.this$0.v;
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : (Iterable) hz4Var4.getValue()) {
            if (((PhotoInfo) obj2).isChecked()) {
                arrayList.add(obj2);
            }
        }
        this.L$0 = ref$BooleanRef;
        this.label = 2;
        if (hz4Var3.emit(arrayList, this) == f) {
            return f;
        }
        ref$BooleanRef2 = ref$BooleanRef;
        if (ref$BooleanRef2.element) {
            this.this$0.b1(this.$photoInfo.getUri(), this.$photoInfo.getParentTag());
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$onKeepCheckedChange$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
