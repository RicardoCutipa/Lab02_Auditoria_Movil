package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoHeader;
import java.util.ArrayList;
import java.util.Iterator;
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
import o.nc0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$updatePreviewState$1", f = "PhotoScanViewModel.kt", i = {0}, l = {287, 288}, m = "invokeSuspend", n = {"preViewList"}, s = {"L$0"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$updatePreviewState$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $tag;
    Object L$0;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$updatePreviewState$1(PhotoScanViewModel photoScanViewModel, String str, Continuation<? super PhotoScanViewModel$updatePreviewState$1> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
        this.$tag = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$updatePreviewState$1(this.this$0, this.$tag, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        List arrayList;
        PhotoHeader photoHeader;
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
            Iterator it2 = ((List) this.this$0.f.getValue()).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                PhotoHeader photoHeader2 = (PhotoHeader) it2.next();
                if (cr3.a(photoHeader2.getTag(), this.$tag)) {
                    this.this$0.q = this.$tag;
                    arrayList.add(photoHeader2.filterNormal());
                    break;
                }
            }
            hz4 F0 = this.this$0.F0();
            Boolean a = nc0.a(true);
            this.L$0 = arrayList;
            this.label = 1;
            if (F0.emit(a, this) == f) {
                return f;
            }
        }
        hz4 E0 = this.this$0.E0();
        if (arrayList.isEmpty()) {
            photoHeader = null;
        } else {
            photoHeader = (PhotoHeader) arrayList.get(0);
        }
        this.L$0 = null;
        this.label = 2;
        if (E0.emit(photoHeader, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$updatePreviewState$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
