package com.dayuwuxian.clean.photo.scan;

import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import com.dywx.imagehash.ImageHash;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import o.mt;
import o.nc0;
import o.t68;
import o.wu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.scan.SimilarPhotoScanManager$onSimilarScanFinish$1", f = "SimilarPhotoScanManager.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
@SourceDebugExtension({"SMAP\nSimilarPhotoScanManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SimilarPhotoScanManager.kt\ncom/dayuwuxian/clean/photo/scan/SimilarPhotoScanManager$onSimilarScanFinish$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,672:1\n1549#2:673\n1620#2,3:674\n*S KotlinDebug\n*F\n+ 1 SimilarPhotoScanManager.kt\ncom/dayuwuxian/clean/photo/scan/SimilarPhotoScanManager$onSimilarScanFinish$1\n*L\n330#1:673\n330#1:674,3\n*E\n"})
/* loaded from: classes2.dex */
public final class SimilarPhotoScanManager$onSimilarScanFinish$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ long $duration;
    final /* synthetic */ String $from;
    final /* synthetic */ List<PhotoInfo> $result;
    int label;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarPhotoScanManager$onSimilarScanFinish$1(List<PhotoInfo> list, long j, String str, Continuation<? super SimilarPhotoScanManager$onSimilarScanFinish$1> continuation) {
        super(2, continuation);
        this.$result = list;
        this.$duration = j;
        this.$from = str;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new SimilarPhotoScanManager$onSimilarScanFinish$1(this.$result, this.$duration, this.$from, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PhotoScanManager.a aVar;
        mt mtVar;
        mt mtVar2;
        Pair pair;
        dr3.f();
        if (this.label == 0) {
            c.b(obj);
            List<PhotoInfo> list = this.$result;
            ArrayList arrayList = new ArrayList(wu0.t(list, 10));
            for (PhotoInfo photoInfo : list) {
                arrayList.add(photoInfo.convert2SizeInfo());
            }
            aVar = SimilarPhotoScanManager.c;
            if (aVar != null) {
                aVar.d(arrayList);
            }
            PhotoScanManager photoScanManager = PhotoScanManager.a;
            String i = photoScanManager.i();
            mtVar = SimilarPhotoScanManager.b;
            photoScanManager.z(mtVar, arrayList);
            mtVar2 = SimilarPhotoScanManager.b;
            t68 t68Var = (t68) mtVar2.get(GarbageType.TYPE_SIMILAR_PHOTO_JUNK);
            if (t68Var == null || (pair = t68Var.a()) == null) {
                pair = new Pair(nc0.d(0L), nc0.c(0));
            }
            PhotoScanManager.u(photoScanManager, "photo_scan_similar_finish", this.$duration, i, pair, this.$from, false, 32, null);
            ImageHash.a.a();
            return dd8.a;
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((SimilarPhotoScanManager$onSimilarScanFinish$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
