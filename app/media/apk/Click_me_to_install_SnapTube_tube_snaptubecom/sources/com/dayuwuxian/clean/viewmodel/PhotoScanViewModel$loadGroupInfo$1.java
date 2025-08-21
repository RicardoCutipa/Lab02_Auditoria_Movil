package com.dayuwuxian.clean.viewmodel;

import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.PhotoGroupUtilsKt;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.viewmodel.PhotoScanViewModel;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import java.util.List;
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
import snap.clean.boost.fast.security.master.data.GarbageType;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
@DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$loadGroupInfo$1", f = "PhotoScanViewModel.kt", i = {0}, l = {271, 272}, m = "invokeSuspend", n = {DbParams.KEY_CHANNEL_RESULT}, s = {"L$0"})
@SourceDebugExtension({"SMAP\nPhotoScanViewModel.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$loadGroupInfo$1\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,754:1\n1855#2:755\n1855#2,2:756\n1856#2:758\n*S KotlinDebug\n*F\n+ 1 PhotoScanViewModel.kt\ncom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$loadGroupInfo$1\n*L\n253#1:755\n254#1:756,2\n253#1:758\n*E\n"})
/* loaded from: classes2.dex */
public final class PhotoScanViewModel$loadGroupInfo$1 extends SuspendLambda implements jv2 {
    final /* synthetic */ List<PhotoHeader> $cache;
    final /* synthetic */ GarbageType $type;
    Object L$0;
    int label;
    final /* synthetic */ PhotoScanViewModel this$0;

    /* loaded from: classes2.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GarbageType.values().length];
            try {
                iArr[GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GarbageType.TYPE_SIMILAR_PHOTO_JUNK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GarbageType.TYPE_SCREENSHOTS_JUNK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PhotoScanViewModel$loadGroupInfo$1(GarbageType garbageType, List<PhotoHeader> list, PhotoScanViewModel photoScanViewModel, Continuation<? super PhotoScanViewModel$loadGroupInfo$1> continuation) {
        super(2, continuation);
        this.$type = garbageType;
        this.$cache = list;
        this.this$0 = photoScanViewModel;
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @NotNull
    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
        return new PhotoScanViewModel$loadGroupInfo$1(this.$type, this.$cache, this.this$0, continuation);
    }

    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
    @Nullable
    public final Object invokeSuspend(@NotNull Object obj) {
        boolean z;
        PhotoInfoRepository photoInfoRepository;
        List<PhotoHeader> b;
        Object g1;
        List<PhotoHeader> list;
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
            int i2 = a.a[this.$type.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        z = false;
                    } else {
                        z = PhotoScanViewModel.I.get();
                    }
                } else {
                    z = PhotoScanViewModel.H.get();
                }
            } else {
                z = PhotoScanViewModel.G.get();
            }
            List<PhotoHeader> list2 = this.$cache;
            if (list2 == null || z) {
                photoInfoRepository = this.this$0.a;
                b = PhotoGroupUtilsKt.b(photoInfoRepository.h(this.$type), this.$type, null, null, 12, null);
                for (PhotoHeader photoHeader : b) {
                    for (PhotoInfo photoInfo : photoHeader.getChild()) {
                        photoInfo.initAttr();
                    }
                }
                PhotoScanViewModel.Companion companion = PhotoScanViewModel.C;
                companion.d(this.$type.getStringValue(), b);
                companion.b(this.$type, false);
            } else {
                b = list2;
            }
            boolean z2 = true;
            for (PhotoHeader photoHeader2 : b) {
                photoHeader2.initChildState();
                if (!photoHeader2.isSelectAll()) {
                    z2 = false;
                }
            }
            PhotoScanViewModel photoScanViewModel = this.this$0;
            this.L$0 = b;
            this.label = 1;
            g1 = photoScanViewModel.g1(z2, this);
            if (g1 == f) {
                return f;
            }
            list = b;
        }
        hz4 hz4Var = this.this$0.f;
        this.L$0 = null;
        this.label = 2;
        if (hz4Var.emit(list, this) == f) {
            return f;
        }
        return dd8.a;
    }

    @Override // o.jv2
    @Nullable
    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
        return ((PhotoScanViewModel$loadGroupInfo$1) create(c61Var, continuation)).invokeSuspend(dd8.a);
    }
}
