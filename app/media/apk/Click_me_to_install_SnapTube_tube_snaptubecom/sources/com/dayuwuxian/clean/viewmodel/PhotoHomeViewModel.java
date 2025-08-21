package com.dayuwuxian.clean.viewmodel;

import android.content.Context;
import androidx.lifecycle.n;
import com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem;
import com.dayuwuxian.clean.bean.PhotoResultType;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cq5;
import o.cr3;
import o.dd8;
import o.dr3;
import o.en7;
import o.fm3;
import o.fq5;
import o.gt8;
import o.hz4;
import o.io2;
import o.it8;
import o.iy2;
import o.iz4;
import o.jo2;
import o.jv2;
import o.jz4;
import o.nf1;
import o.nn1;
import o.s59;
import o.ve6;
import o.vu0;
import o.vu2;
import o.x71;
import o.xd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class PhotoHomeViewModel extends gt8 {
    public static final Companion j = new Companion(null);
    public final PhotoInfoRepository a;
    public final hz4 b;
    public final io2 c;
    public final io2 d;
    public String e;
    public boolean f;
    public final iz4 g;
    public final io2 h;
    public final PhotoHomeViewModel$photoScanListener$1 i;

    /* loaded from: classes2.dex */
    public static final class Companion {
        public Companion() {
        }

        public final n.b a(final PhotoInfoRepository photoInfoRepository) {
            cr3.f(photoInfoRepository, "photoInfoRepository");
            fm3 fm3Var = new fm3();
            fm3Var.a(ve6.b(PhotoHomeViewModel.class), new vu2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$Companion$provideFactory$1$1
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final PhotoHomeViewModel invoke(@NotNull x71 x71Var) {
                    cr3.f(x71Var, "$this$initializer");
                    return new PhotoHomeViewModel(PhotoInfoRepository.this);
                }
            });
            return fm3Var.b();
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r4v2, types: [com.dayuwuxian.clean.photo.scan.PhotoScanManager$a, com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$photoScanListener$1] */
    public PhotoHomeViewModel(PhotoInfoRepository photoInfoRepository) {
        cr3.f(photoInfoRepository, "photoInfoRepository");
        this.a = photoInfoRepository;
        final hz4 a = en7.a(e0());
        this.b = a;
        this.c = new io2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1

            /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1$2", f = "PhotoHomeViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1$2$1  reason: invalid class name */
                /* loaded from: classes2.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(jo2 jo2Var) {
                    this.a = jo2Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // o.jo2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r6, kotlin.coroutines.Continuation r7) {
                    /*
                        r5 = this;
                        boolean r0 = r7 instanceof com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1$2$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1$2$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r7)
                        goto L66
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.c.b(r7)
                        o.jo2 r7 = r5.a
                        java.util.List r6 = (java.util.List) r6
                        java.util.Iterator r6 = r6.iterator()
                        r2 = 0
                    L3d:
                        boolean r4 = r6.hasNext()
                        if (r4 == 0) goto L59
                        java.lang.Object r4 = r6.next()
                        com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem r4 = (com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem) r4
                        kotlin.Pair r4 = r4.getContentInfo()
                        java.lang.Object r4 = r4.getFirst()
                        java.lang.Number r4 = (java.lang.Number) r4
                        int r4 = r4.intValue()
                        int r2 = r2 + r4
                        goto L3d
                    L59:
                        java.lang.Integer r6 = o.nc0.c(r2)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L66
                        return r1
                    L66:
                        o.dd8 r6 = o.dd8.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // o.io2
            public Object collect(jo2 jo2Var, Continuation continuation) {
                Object collect = io2.this.collect(new AnonymousClass2(jo2Var), continuation);
                if (collect == dr3.f()) {
                    return collect;
                }
                return dd8.a;
            }
        };
        this.d = new io2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2

            /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2$2  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2$2", f = "PhotoHomeViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2$2$1  reason: invalid class name */
                /* loaded from: classes2.dex */
                public static final class AnonymousClass1 extends ContinuationImpl {
                    Object L$0;
                    int label;
                    /* synthetic */ Object result;

                    public AnonymousClass1(Continuation continuation) {
                        super(continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        this.result = obj;
                        this.label |= Integer.MIN_VALUE;
                        return AnonymousClass2.this.emit(null, this);
                    }
                }

                public AnonymousClass2(jo2 jo2Var) {
                    this.a = jo2Var;
                }

                /* JADX WARN: Removed duplicated region for block: B:10:0x0023  */
                /* JADX WARN: Removed duplicated region for block: B:14:0x0031  */
                @Override // o.jo2
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final java.lang.Object emit(java.lang.Object r5, kotlin.coroutines.Continuation r6) {
                    /*
                        r4 = this;
                        boolean r0 = r6 instanceof com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r6
                        com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2$2$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2$2$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2$2$1
                        r0.<init>(r6)
                    L18:
                        java.lang.Object r6 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r6)
                        goto L5e
                    L29:
                        java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
                        java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
                        r5.<init>(r6)
                        throw r5
                    L31:
                        kotlin.c.b(r6)
                        o.jo2 r6 = r4.a
                        java.util.List r5 = (java.util.List) r5
                        java.util.Iterator r5 = r5.iterator()
                    L3c:
                        boolean r2 = r5.hasNext()
                        if (r2 == 0) goto L50
                        java.lang.Object r2 = r5.next()
                        com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem r2 = (com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem) r2
                        boolean r2 = r2.isCompleted()
                        if (r2 != 0) goto L3c
                        r5 = 0
                        goto L51
                    L50:
                        r5 = 1
                    L51:
                        java.lang.Boolean r5 = o.nc0.a(r5)
                        r0.label = r3
                        java.lang.Object r5 = r6.emit(r5, r0)
                        if (r5 != r1) goto L5e
                        return r1
                    L5e:
                        o.dd8 r5 = o.dd8.a
                        return r5
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // o.io2
            public Object collect(jo2 jo2Var, Continuation continuation) {
                Object collect = io2.this.collect(new AnonymousClass2(jo2Var), continuation);
                if (collect == dr3.f()) {
                    return collect;
                }
                return dd8.a;
            }
        };
        this.e = "";
        this.g = jz4.b(false, 1, null);
        this.h = photoInfoRepository.p();
        ?? r4 = new PhotoScanManager.a() { // from class: com.dayuwuxian.clean.viewmodel.PhotoHomeViewModel$photoScanListener$1
            @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
            public void a() {
            }

            @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
            public void b() {
            }

            @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
            public void c(List list) {
                cr3.f(list, "photoInfos");
                PhotoHomeViewModel photoHomeViewModel = PhotoHomeViewModel.this;
                photoHomeViewModel.V(new PhotoHomeViewModel$photoScanListener$1$isScreenShotFinish$1(photoHomeViewModel, list, null));
            }

            @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
            public void d(List list) {
                cr3.f(list, "photoInfos");
                PhotoHomeViewModel photoHomeViewModel = PhotoHomeViewModel.this;
                photoHomeViewModel.V(new PhotoHomeViewModel$photoScanListener$1$isSimilarScanFinish$1(photoHomeViewModel, list, null));
            }

            @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
            public void e(List list) {
                cr3.f(list, "photoInfos");
                PhotoHomeViewModel photoHomeViewModel = PhotoHomeViewModel.this;
                photoHomeViewModel.V(new PhotoHomeViewModel$photoScanListener$1$isSameScanFinish$1(photoHomeViewModel, list, null));
            }

            @Override // com.dayuwuxian.clean.photo.scan.PhotoScanManager.a
            public void f(GarbageType garbageType) {
                cr3.f(garbageType, "type");
                PhotoScanViewModel.C.b(garbageType, true);
            }
        };
        this.i = r4;
        PhotoScanManager.a.y(r4);
        l0();
        m0();
    }

    public final void V(jv2 jv2Var) {
        xd0.d(it8.a(this), nn1.a(), null, new PhotoHomeViewModel$backgroundLaunch$1(jv2Var, null), 2, null);
    }

    public final PhotoResultModel$PhotoItem W(List list, Pair pair, int i, GarbageType garbageType) {
        return fq5.a(list, i, garbageType, pair);
    }

    public final Object X(List list, Continuation continuation) {
        int i;
        ArrayList arrayList = new ArrayList();
        for (PhotoResultModel$PhotoItem photoResultModel$PhotoItem : (List) this.b.getValue()) {
            arrayList.add(photoResultModel$PhotoItem);
        }
        iy2 iy2Var = iy2.a;
        iy2Var.a(list);
        if (iy2Var.g()) {
            i = 2;
        } else {
            i = 1;
        }
        Iterator it2 = arrayList.iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                if (((PhotoResultModel$PhotoItem) it2.next()).getPhotoType() == PhotoResultType.SamePhoto) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        GarbageType garbageType = GarbageType.TYPE_DUPLICATE_PHOTO_JUNK;
        PhotoResultModel$PhotoItem W = W(g0(garbageType, true), iy2.a.e(garbageType), i, garbageType);
        if (i2 != -1) {
            arrayList.set(i2, W);
        } else {
            arrayList.add(W);
        }
        Object emit = this.b.emit(arrayList, continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final Object Z(List list, Continuation continuation) {
        int i;
        boolean z;
        int i2;
        Pair pair;
        Pair pair2;
        ArrayList<PhotoResultModel$PhotoItem> arrayList = new ArrayList();
        iy2 iy2Var = iy2.a;
        iy2Var.b(list);
        if (!iy2Var.g() && ((pair2 = (Pair) s59.l.f()) == null || ((Number) pair2.getFirst()).intValue() != 4)) {
            i = 1;
        } else {
            i = 2;
        }
        GarbageType garbageType = GarbageType.TYPE_DUPLICATE_PHOTO_JUNK;
        List f = iy2Var.f(garbageType);
        boolean z2 = false;
        if (i == 1 && f.size() < 4) {
            z = true;
        } else {
            z = false;
        }
        arrayList.add(W(g0(garbageType, z), iy2Var.e(garbageType), i, garbageType));
        GarbageType garbageType2 = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
        List f2 = iy2Var.f(garbageType2);
        if (!iy2Var.h() && ((pair = (Pair) s59.l.f()) == null || ((Number) pair.getFirst()).intValue() != 4)) {
            i2 = 1;
        } else {
            i2 = 2;
        }
        if (i2 == 1 && f2.size() < 4) {
            z2 = true;
        }
        arrayList.add(W(g0(garbageType2, z2), iy2Var.e(garbageType2), i2, garbageType2));
        GarbageType garbageType3 = GarbageType.TYPE_SCREENSHOTS_JUNK;
        arrayList.add(W(g0(garbageType3, true), iy2Var.e(garbageType3), 2, garbageType3));
        if (!this.f) {
            for (PhotoResultModel$PhotoItem photoResultModel$PhotoItem : arrayList) {
                cq5.c(photoResultModel$PhotoItem.getPhotoType().getType(), this.e);
            }
            this.f = true;
        }
        Object emit = this.b.emit(arrayList, continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final Object b0(List list, Continuation continuation) {
        ArrayList arrayList = new ArrayList();
        for (PhotoResultModel$PhotoItem photoResultModel$PhotoItem : (List) this.b.getValue()) {
            arrayList.add(photoResultModel$PhotoItem);
        }
        iy2.a.c(list);
        Iterator it2 = arrayList.iterator();
        int i = 0;
        while (true) {
            if (it2.hasNext()) {
                if (((PhotoResultModel$PhotoItem) it2.next()).getPhotoType() == PhotoResultType.ScreenShot) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        GarbageType garbageType = GarbageType.TYPE_SCREENSHOTS_JUNK;
        PhotoResultModel$PhotoItem W = W(g0(garbageType, true), iy2.a.e(garbageType), 2, garbageType);
        if (i != -1) {
            arrayList.set(i, W);
        } else {
            arrayList.add(W);
        }
        Object emit = this.b.emit(arrayList, continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final Object d0(List list, Continuation continuation) {
        int i;
        List M0 = CollectionsKt___CollectionsKt.M0((Collection) this.b.getValue());
        iy2 iy2Var = iy2.a;
        iy2Var.d(list);
        if (iy2Var.h()) {
            i = 2;
        } else {
            i = 1;
        }
        Iterator it2 = M0.iterator();
        int i2 = 0;
        while (true) {
            if (it2.hasNext()) {
                if (((PhotoResultModel$PhotoItem) it2.next()).getPhotoType() == PhotoResultType.SimilarPhoto) {
                    break;
                }
                i2++;
            } else {
                i2 = -1;
                break;
            }
        }
        GarbageType garbageType = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
        PhotoResultModel$PhotoItem W = W(g0(garbageType, true), iy2.a.e(garbageType), i, garbageType);
        if (i2 != -1) {
            M0.set(i2, W);
        } else {
            M0.add(W);
        }
        Object emit = this.b.emit(M0, continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final List e0() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new PhotoResultModel$PhotoItem(vu0.j(), PhotoResultType.SamePhoto, 0, null, 12, null));
        arrayList.add(new PhotoResultModel$PhotoItem(vu0.j(), PhotoResultType.SimilarPhoto, 0, null, 12, null));
        arrayList.add(new PhotoResultModel$PhotoItem(vu0.j(), PhotoResultType.ScreenShot, 0, null, 12, null));
        return arrayList;
    }

    public final hz4 f0() {
        return this.b;
    }

    public final List g0(GarbageType garbageType, boolean z) {
        iy2 iy2Var = iy2.a;
        List f = iy2Var.f(garbageType);
        if (!z && !f.isEmpty()) {
            return f;
        }
        List o2 = this.a.o(garbageType);
        iy2Var.m(o2, garbageType);
        return o2;
    }

    public final io2 h0() {
        return this.c;
    }

    public final io2 i0() {
        return this.d;
    }

    public final void j0(String str) {
        cr3.f(str, "<set-?>");
        this.e = str;
    }

    public final void k0() {
        PhotoScanManager photoScanManager = PhotoScanManager.a;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        photoScanManager.c(appContext);
        Context appContext2 = GlobalConfig.getAppContext();
        cr3.e(appContext2, "getAppContext()");
        photoScanManager.b(appContext2);
    }

    public final void l0() {
        V(new PhotoHomeViewModel$subscribePhotoInfo$1(this, null));
    }

    public final void m0() {
        V(new PhotoHomeViewModel$tryScan$1(this, null));
    }
}
