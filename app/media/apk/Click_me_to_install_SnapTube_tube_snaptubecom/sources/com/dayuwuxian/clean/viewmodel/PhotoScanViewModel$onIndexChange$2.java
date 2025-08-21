package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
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
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$onIndexChange$2", f = "PhotoScanViewModel.kt", i = {}, l = {520}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nPhotoScanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$onIndexChange$2\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,754:1\n350#2,7:755\n*S KotlinDebug\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$onIndexChange$2\n*L\n509#1:755,7\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$onIndexChange$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ String $photoHeaderTag;
    final /* synthetic */ String $photoUri;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$onIndexChange$2(PhotoScanViewModel photoScanViewModel, String str, String str2, Continuation<? super PhotoScanViewModel$onIndexChange$2> continuation) {
        super(2, continuation);
        this.this$0 = photoScanViewModel;
        this.$photoHeaderTag = str;
        this.$photoUri = str2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$onIndexChange$2(this.this$0, this.$photoHeaderTag, this.$photoUri, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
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
            ArrayList arrayList = new ArrayList();
            for (PhotoHeader photoHeader : (List) this.this$0.f.getValue()) {
                if (cr3.a(photoHeader.getTag(), this.$photoHeaderTag)) {
                    List<PhotoInfo> child = photoHeader.getChild();
                    String str = this.$photoUri;
                    Iterator<PhotoInfo> it2 = child.iterator();
                    int i2 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            if (cr3.a(it2.next().getUri(), str)) {
                                break;
                            }
                            i2++;
                        } else {
                            i2 = -1;
                            break;
                        }
                    }
                    photoHeader = photoHeader.copyValue();
                    photoHeader.setChildIndex(i2);
                }
                arrayList.add(photoHeader);
            }
            hz4 hz4Var = this.this$0.f;
            this.label = 1;
            if (hz4Var.emit(arrayList, this) == f) {
                return f;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$onIndexChange$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
