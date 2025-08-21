package com.dayuwuxian.clean.photo.dao;

import com.dayuwuxian.clean.bean.PhotoInfo;
import com.mbridge.msdk.playercommon.exoplayer2.extractor.ts.PsExtractor;
import java.util.List;
import kotlin.Metadata;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import o.c61;
import o.dd8;
import o.dr3;
import o.jv2;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$updatePhotos$2", f = "PhotoInfoRepository.kt", i = {}, l = {PsExtractor.AUDIO_STREAM, PsExtractor.AUDIO_STREAM}, m = "invokeSuspend", n = {}, s = {})
/* loaded from: classes2.dex */
public final class PhotoInfoRepository$updatePhotos$2 extends SuspendLambda implements jv2 {
    final /* synthetic */ jv2 $finishCallback;
    final /* synthetic */ List<PhotoInfo> $photos;
    private /* synthetic */ Object L$0;
    int label;
    final /* synthetic */ PhotoInfoRepository this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoInfoRepository$updatePhotos$2(PhotoInfoRepository photoInfoRepository, List<PhotoInfo> list, jv2 jv2Var, Continuation<? super PhotoInfoRepository$updatePhotos$2> continuation) {
        super(2, continuation);
        this.this$0 = photoInfoRepository;
        this.$photos = list;
        this.$finishCallback = jv2Var;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        PhotoInfoRepository$updatePhotos$2 photoInfoRepository$updatePhotos$2 = new PhotoInfoRepository$updatePhotos$2(this.this$0, this.$photos, this.$finishCallback, continuation);
        photoInfoRepository$updatePhotos$2.L$0 = obj;
        return photoInfoRepository$updatePhotos$2;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        PhotoInfoDao photoInfoDao;
        Object f = dr3.f();
        int i = this.label;
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                Throwable th = (Throwable) this.L$0;
                c.b(obj);
                throw th;
            }
            c.b(obj);
        } else {
            c.b(obj);
            c61 c61Var = (c61) this.L$0;
            try {
                photoInfoDao = this.this$0.a;
                photoInfoDao.updatePhotoInfoList(this.$photos);
                jv2 jv2Var = this.$finishCallback;
                this.label = 1;
                if (jv2Var.invoke(c61Var, this) == f) {
                    return f;
                }
            } catch (Throwable th2) {
                jv2 jv2Var2 = this.$finishCallback;
                this.L$0 = th2;
                this.label = 2;
                if (jv2Var2.invoke(c61Var, this) == f) {
                    return f;
                }
                throw th2;
            }
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoInfoRepository$updatePhotos$2) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
