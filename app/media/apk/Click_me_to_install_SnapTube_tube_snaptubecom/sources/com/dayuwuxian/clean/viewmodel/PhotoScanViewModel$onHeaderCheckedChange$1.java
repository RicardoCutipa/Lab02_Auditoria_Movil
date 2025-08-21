package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoHeader;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.cr3;
import o.dd8;
import o.dr3;
import o.hz4;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$onHeaderCheckedChange$1", f = "PhotoScanViewModel.kt", i = {0}, l = {577, 578}, m = "invokeSuspend", n = {"newList"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$onHeaderCheckedChange$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ boolean $checked;
    final /* synthetic */ PhotoHeader $header;
    Object L$0;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$onHeaderCheckedChange$1(PhotoScanViewModel photoScanViewModel, PhotoHeader photoHeader, boolean z, Continuation<? super PhotoScanViewModel$onHeaderCheckedChange$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
        this.$header = photoHeader;
        this.$checked = z;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$onHeaderCheckedChange$1(this.this$0, this.$header, this.$checked, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List arrayList;
        Object g1;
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
            boolean z = true;
            for (PhotoHeader photoHeader : (List) this.this$0.f.getValue()) {
                if (cr3.a(photoHeader.getTag(), this.$header.getTag())) {
                    PhotoHeader copyValue = photoHeader.copyValue();
                    copyValue.updateSelectState(photoHeader, this.$checked);
                    photoHeader = copyValue;
                }
                if (!photoHeader.isSelectAll()) {
                    z = false;
                }
                arrayList.add(photoHeader);
            }
            PhotoScanViewModel photoScanViewModel = this.this$0;
            this.L$0 = arrayList;
            this.label = 1;
            g1 = photoScanViewModel.g1(z, this);
            if (g1 == f) {
                return f;
            }
        }
        hz4 hz4Var = this.this$0.f;
        this.L$0 = null;
        this.label = 2;
        if (hz4Var.emit(arrayList, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$onHeaderCheckedChange$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
