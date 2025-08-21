package com.dayuwuxian.clean.viewmodel;

import android.net.Uri;
import android.os.Parcelable;
import android.os.SystemClock;
import androidx.lifecycle.n;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.scan.MediaStoreObserver;
import com.snaptube.extractor.pluginlib.models.Format;
import com.vungle.ads.internal.protos.Sdk;
import java.lang.ref.SoftReference;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.c;
import kotlin.collections.d;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import o.av0;
import o.c61;
import o.cq5;
import o.cr3;
import o.dd8;
import o.dr3;
import o.en7;
import o.fm3;
import o.fx0;
import o.gt8;
import o.hj1;
import o.hz4;
import o.io2;
import o.it8;
import o.jo2;
import o.jv2;
import o.nc0;
import o.nf1;
import o.nn1;
import o.oy2;
import o.ve6;
import o.vu0;
import o.vu2;
import o.wu0;
import o.x71;
import o.xp0;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class PhotoScanViewModel extends gt8 {
    public static SoftReference D;
    public static SoftReference E;
    public static SoftReference F;
    public final io2 A;
    public String B;
    public final PhotoInfoRepository a;
    public final hj1 b;
    public final hz4 c;
    public String d;
    public GarbageType e;
    public final hz4 f;
    public final hz4 g;
    public final hz4 h;
    public final hz4 i;
    public int j;
    public final io2 k;
    public Parcelable l;
    public final hz4 m;
    public final hz4 n;

    /* renamed from: o  reason: collision with root package name */
    public final hz4 f111o;
    public boolean p;
    public String q;
    public final List r;
    public List s;
    public final String t;
    public long u;
    public final hz4 v;
    public final Set w;
    public final hz4 x;
    public final io2 y;
    public final io2 z;
    public static final Companion C = new Companion(null);
    public static final AtomicBoolean G = new AtomicBoolean(false);
    public static final AtomicBoolean H = new AtomicBoolean(false);
    public static final AtomicBoolean I = new AtomicBoolean(false);

    @Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u008a@¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lo/c61;", "it", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
    @DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$1", f = "PhotoScanViewModel.kt", i = {}, l = {138}, m = "invokeSuspend", n = {}, s = {})
    /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$1  reason: invalid class name */
    /* loaded from: classes2.dex */
    public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
        int label;

        /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$1$1  reason: invalid class name and collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C02001 implements jo2 {
            public final /* synthetic */ PhotoScanViewModel a;

            public C02001(PhotoScanViewModel photoScanViewModel) {
                this.a = photoScanViewModel;
            }

            /* JADX WARN: Removed duplicated region for block: B:10:0x002a  */
            /* JADX WARN: Removed duplicated region for block: B:20:0x0075  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x01b2 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:67:0x01b3  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x01c9 A[RETURN] */
            /* JADX WARN: Removed duplicated region for block: B:73:0x01de A[RETURN] */
            /* JADX WARN: Type inference failed for: r15v0, types: [T, com.dayuwuxian.clean.bean.PhotoHeader, java.lang.Object] */
            @Override // o.jo2
            /* renamed from: a */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.Object emit(java.util.List r19, kotlin.coroutines.Continuation r20) {
                /*
                    Method dump skipped, instructions count: 482
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.AnonymousClass1.C02001.emit(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
            }
        }

        public AnonymousClass1(Continuation<? super AnonymousClass1> continuation) {
            super(2, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @NotNull
        public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
            return new AnonymousClass1(continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        @Nullable
        public final Object invokeSuspend(@NotNull Object obj) {
            Object f = dr3.f();
            int i = this.label;
            if (i != 0) {
                if (i != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                c.b(obj);
            } else {
                c.b(obj);
                hz4 hz4Var = PhotoScanViewModel.this.f;
                C02001 c02001 = new C02001(PhotoScanViewModel.this);
                this.label = 1;
                if (hz4Var.collect(c02001, this) == f) {
                    return f;
                }
            }
            throw new KotlinNothingValueException();
        }

        @Override // o.jv2
        @Nullable
        public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
            return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
        }
    }

    /* loaded from: classes2.dex */
    public static final class Companion {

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
                try {
                    iArr[GarbageType.TYPE_PHOTO.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                a = iArr;
            }
        }

        public Companion() {
        }

        public final List a(String str) {
            SoftReference softReference;
            cr3.f(str, "key");
            if (cr3.a(str, GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.getStringValue())) {
                softReference = PhotoScanViewModel.D;
            } else {
                softReference = cr3.a(str, GarbageType.TYPE_SIMILAR_PHOTO_JUNK.getStringValue()) ? PhotoScanViewModel.E : cr3.a(str, GarbageType.TYPE_SCREENSHOTS_JUNK.getStringValue()) ? PhotoScanViewModel.F : null;
            }
            if (softReference == null) {
                return null;
            }
            return (List) softReference.get();
        }

        public final void b(GarbageType garbageType, boolean z) {
            cr3.f(garbageType, "type");
            int i = a.a[garbageType.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i == 4) {
                            PhotoScanViewModel.G.set(z);
                            PhotoScanViewModel.H.set(z);
                            PhotoScanViewModel.I.set(z);
                            return;
                        }
                        return;
                    }
                    PhotoScanViewModel.I.set(z);
                    return;
                }
                PhotoScanViewModel.H.set(z);
                return;
            }
            PhotoScanViewModel.G.set(z);
        }

        public final n.b c(final PhotoInfoRepository photoInfoRepository, final hj1 hj1Var) {
            cr3.f(photoInfoRepository, "photoInfoRepository");
            cr3.f(hj1Var, "deleteCompat");
            fm3 fm3Var = new fm3();
            fm3Var.a(ve6.b(PhotoScanViewModel.class), new vu2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$Companion$provideFactory$1$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final PhotoScanViewModel invoke(@NotNull x71 x71Var) {
                    cr3.f(x71Var, "$this$initializer");
                    return new PhotoScanViewModel(PhotoInfoRepository.this, hj1Var);
                }
            });
            return fm3Var.b();
        }

        public final void d(String str, List list) {
            cr3.f(str, "key");
            cr3.f(list, "cache");
            if (cr3.a(str, GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.getStringValue())) {
                PhotoScanViewModel.D = new SoftReference(list);
            } else if (cr3.a(str, GarbageType.TYPE_SIMILAR_PHOTO_JUNK.getStringValue())) {
                PhotoScanViewModel.E = new SoftReference(list);
            } else if (cr3.a(str, GarbageType.TYPE_SCREENSHOTS_JUNK.getStringValue())) {
                PhotoScanViewModel.F = new SoftReference(list);
            }
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }
    }

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, d2 = {"Lcom/dayuwuxian/clean/viewmodel/PhotoScanViewModel$LoadState;", "", "(Ljava/lang/String;I)V", "START", "COMPLETE", "clean_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes2.dex */
    public enum LoadState {
        START,
        COMPLETE
    }

    /* loaded from: classes2.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fx0.a(Long.valueOf(((PhotoInfo) obj2).getLastKeepTime()), Long.valueOf(((PhotoInfo) obj).getLastKeepTime()));
        }
    }

    public PhotoScanViewModel(PhotoInfoRepository photoInfoRepository, hj1 hj1Var) {
        cr3.f(photoInfoRepository, "photoInfoRepository");
        cr3.f(hj1Var, "deleteCompat");
        this.a = photoInfoRepository;
        this.b = hj1Var;
        this.c = en7.a(LoadState.START);
        this.d = "";
        this.e = GarbageType.TYPE_UNKNOWN;
        this.f = en7.a(vu0.j());
        this.g = en7.a(vu0.j());
        final hz4 a2 = en7.a(vu0.j());
        this.h = a2;
        this.i = en7.a(null);
        this.k = new io2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1

            /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1$2  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1$2", f = "PhotoScanViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1$2$1  reason: invalid class name */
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
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1$2$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1$2$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r12)
                        goto L72
                    L29:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L31:
                        kotlin.c.b(r12)
                        o.jo2 r12 = r10.a
                        java.util.List r11 = (java.util.List) r11
                        int r2 = r11.size()
                        java.lang.Integer r2 = o.nc0.c(r2)
                        java.util.Iterator r11 = r11.iterator()
                        r4 = 0
                        r6 = r4
                    L47:
                        boolean r8 = r11.hasNext()
                        if (r8 == 0) goto L61
                        java.lang.Object r8 = r11.next()
                        com.dayuwuxian.clean.bean.PhotoInfo r8 = (com.dayuwuxian.clean.bean.PhotoInfo) r8
                        boolean r9 = r8.isChecked()
                        if (r9 == 0) goto L5e
                        long r8 = r8.getPhotoSize()
                        goto L5f
                    L5e:
                        r8 = r4
                    L5f:
                        long r6 = r6 + r8
                        goto L47
                    L61:
                        java.lang.Long r11 = o.nc0.d(r6)
                        kotlin.Pair r11 = o.ca8.a(r2, r11)
                        r0.label = r3
                        java.lang.Object r11 = r12.emit(r11, r0)
                        if (r11 != r1) goto L72
                        return r1
                    L72:
                        o.dd8 r11 = o.dd8.a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$1.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
        xp0.b.e(System.currentTimeMillis());
        o0(new AnonymousClass1(null));
        Boolean bool = Boolean.TRUE;
        this.m = en7.a(bool);
        this.n = en7.a(bool);
        this.f111o = en7.a(d.g());
        this.q = "";
        this.r = new ArrayList();
        this.s = new ArrayList();
        this.t = "photo_detail_";
        final hz4 a3 = en7.a(vu0.j());
        this.v = a3;
        this.w = new LinkedHashSet();
        final hz4 a4 = en7.a(vu0.j());
        this.x = a4;
        this.y = new io2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2

            /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2$2  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2$2", f = "PhotoScanViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2$2$1  reason: invalid class name */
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
                public final java.lang.Object emit(java.lang.Object r7, kotlin.coroutines.Continuation r8) {
                    /*
                        r6 = this;
                        boolean r0 = r8 instanceof com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r8
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2$2$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2$2$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2$2$1
                        r0.<init>(r8)
                    L18:
                        java.lang.Object r8 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r8)
                        goto L6b
                    L29:
                        java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
                        java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
                        r7.<init>(r8)
                        throw r7
                    L31:
                        kotlin.c.b(r8)
                        o.jo2 r8 = r6.a
                        java.util.List r7 = (java.util.List) r7
                        java.util.ArrayList r2 = new java.util.ArrayList
                        r2.<init>()
                        java.util.Iterator r7 = r7.iterator()
                    L41:
                        boolean r4 = r7.hasNext()
                        if (r4 == 0) goto L59
                        java.lang.Object r4 = r7.next()
                        r5 = r4
                        com.dayuwuxian.clean.bean.PhotoInfo r5 = (com.dayuwuxian.clean.bean.PhotoInfo) r5
                        boolean r5 = r5.isHide()
                        r5 = r5 ^ r3
                        if (r5 == 0) goto L41
                        r2.add(r4)
                        goto L41
                    L59:
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$a r7 = new com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$a
                        r7.<init>()
                        java.util.List r7 = kotlin.collections.CollectionsKt___CollectionsKt.z0(r2, r7)
                        r0.label = r3
                        java.lang.Object r7 = r8.emit(r7, r0)
                        if (r7 != r1) goto L6b
                        return r1
                    L6b:
                        o.dd8 r7 = o.dd8.a
                        return r7
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$2.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
        this.z = new io2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3

            /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3$2  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;
                public final /* synthetic */ PhotoScanViewModel b;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3$2", f = "PhotoScanViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3$2$1  reason: invalid class name */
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

                public AnonymousClass2(jo2 jo2Var, PhotoScanViewModel photoScanViewModel) {
                    this.a = jo2Var;
                    this.b = photoScanViewModel;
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
                        boolean r0 = r7 instanceof com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r7
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3$2$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3$2$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3$2$1
                        r0.<init>(r7)
                    L18:
                        java.lang.Object r7 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r7)
                        goto L64
                    L29:
                        java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
                        java.lang.String r7 = "call to 'resume' before 'invoke' with coroutine"
                        r6.<init>(r7)
                        throw r6
                    L31:
                        kotlin.c.b(r7)
                        o.jo2 r7 = r5.a
                        java.util.List r6 = (java.util.List) r6
                        boolean r2 = r6.isEmpty()
                        r4 = 0
                        if (r2 == 0) goto L40
                        goto L57
                    L40:
                        int r6 = r6.size()
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel r2 = r5.b
                        o.hz4 r2 = com.dayuwuxian.clean.viewmodel.PhotoScanViewModel.e0(r2)
                        java.lang.Object r2 = r2.getValue()
                        java.util.List r2 = (java.util.List) r2
                        int r2 = r2.size()
                        if (r6 != r2) goto L57
                        r4 = 1
                    L57:
                        java.lang.Boolean r6 = o.nc0.a(r4)
                        r0.label = r3
                        java.lang.Object r6 = r7.emit(r6, r0)
                        if (r6 != r1) goto L64
                        return r1
                    L64:
                        o.dd8 r6 = o.dd8.a
                        return r6
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$3.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
                }
            }

            @Override // o.io2
            public Object collect(jo2 jo2Var, Continuation continuation) {
                Object collect = io2.this.collect(new AnonymousClass2(jo2Var, this), continuation);
                if (collect == dr3.f()) {
                    return collect;
                }
                return dd8.a;
            }
        };
        this.A = new io2() { // from class: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4

            /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4$2  reason: invalid class name */
            /* loaded from: classes2.dex */
            public static final class AnonymousClass2 implements jo2 {
                public final /* synthetic */ jo2 a;

                @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
                @DebugMetadata(c = "com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4$2", f = "PhotoScanViewModel.kt", i = {}, l = {Sdk.SDKError.Reason.STALE_CACHED_RESPONSE_VALUE}, m = "emit", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nEmitters.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Emitters.kt\nkotlinx/coroutines/flow/FlowKt__EmittersKt$unsafeTransform$1$1$emit$1\n*L\n1#1,222:1\n*E\n"})
                /* renamed from: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4$2$1  reason: invalid class name */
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
                public final java.lang.Object emit(java.lang.Object r11, kotlin.coroutines.Continuation r12) {
                    /*
                        r10 = this;
                        boolean r0 = r12 instanceof com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4.AnonymousClass2.AnonymousClass1
                        if (r0 == 0) goto L13
                        r0 = r12
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4$2$1 r0 = (com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4.AnonymousClass2.AnonymousClass1) r0
                        int r1 = r0.label
                        r2 = -2147483648(0xffffffff80000000, float:-0.0)
                        r3 = r1 & r2
                        if (r3 == 0) goto L13
                        int r1 = r1 - r2
                        r0.label = r1
                        goto L18
                    L13:
                        com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4$2$1 r0 = new com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4$2$1
                        r0.<init>(r12)
                    L18:
                        java.lang.Object r12 = r0.result
                        java.lang.Object r1 = o.dr3.f()
                        int r2 = r0.label
                        r3 = 1
                        if (r2 == 0) goto L31
                        if (r2 != r3) goto L29
                        kotlin.c.b(r12)
                        goto L72
                    L29:
                        java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
                        java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
                        r11.<init>(r12)
                        throw r11
                    L31:
                        kotlin.c.b(r12)
                        o.jo2 r12 = r10.a
                        java.util.List r11 = (java.util.List) r11
                        int r2 = r11.size()
                        java.lang.Integer r2 = o.nc0.c(r2)
                        java.util.Iterator r11 = r11.iterator()
                        r4 = 0
                        r6 = r4
                    L47:
                        boolean r8 = r11.hasNext()
                        if (r8 == 0) goto L61
                        java.lang.Object r8 = r11.next()
                        com.dayuwuxian.clean.bean.PhotoInfo r8 = (com.dayuwuxian.clean.bean.PhotoInfo) r8
                        boolean r9 = r8.isChecked()
                        if (r9 == 0) goto L5e
                        long r8 = r8.getPhotoSize()
                        goto L5f
                    L5e:
                        r8 = r4
                    L5f:
                        long r6 = r6 + r8
                        goto L47
                    L61:
                        java.lang.Long r11 = o.nc0.d(r6)
                        kotlin.Pair r11 = o.ca8.a(r2, r11)
                        r0.label = r3
                        java.lang.Object r11 = r12.emit(r11, r0)
                        if (r11 != r1) goto L72
                        return r1
                    L72:
                        o.dd8 r11 = o.dd8.a
                        return r11
                    */
                    throw new UnsupportedOperationException("Method not decompiled: com.dayuwuxian.clean.viewmodel.PhotoScanViewModel$special$$inlined$map$4.AnonymousClass2.emit(java.lang.Object, kotlin.coroutines.Continuation):java.lang.Object");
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
        this.B = "";
    }

    private final void o0(jv2 jv2Var) {
        zd0.d(it8.a(this), nn1.a(), null, new PhotoScanViewModel$backgroundLaunch$1(jv2Var, null), 2, null);
    }

    public final io2 A0() {
        return this.z;
    }

    public final Parcelable B0() {
        return this.l;
    }

    public final hz4 C0() {
        return this.c;
    }

    public final hz4 D0() {
        return this.g;
    }

    public final hz4 E0() {
        return this.i;
    }

    public final hz4 F0() {
        return this.n;
    }

    public final hz4 G0() {
        return this.m;
    }

    public final hz4 H0() {
        return this.h;
    }

    public final void I0(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        this.e = garbageType;
        o0(new PhotoScanViewModel$loadGroupInfo$1(garbageType, C.a(garbageType.getStringValue()), this, null));
    }

    public final void J0() {
        o0(new PhotoScanViewModel$loadKeepPhoto$1(this, null));
    }

    public final void K0(PhotoInfo photoInfo, boolean z) {
        cr3.f(photoInfo, "photoInfo");
        o0(new PhotoScanViewModel$onCheckedChange$1(this, photoInfo, z, null));
    }

    public final void L0(PhotoHeader photoHeader) {
        cr3.f(photoHeader, "target");
        cq5.j(photoHeader.getType(), this.d);
        o0(new PhotoScanViewModel$onClickKeepList$1(this, photoHeader, null));
    }

    public final void M0(PhotoInfo photoInfo) {
        cr3.f(photoInfo, "photoInfo");
        this.p = true;
        o0(new PhotoScanViewModel$onClickKeepPhoto$1(this, photoInfo, null));
    }

    public final void N0(PhotoHeader photoHeader, boolean z) {
        cr3.f(photoHeader, "header");
        o0(new PhotoScanViewModel$onHeaderCheckedChange$1(this, photoHeader, z, null));
    }

    public final void O0(String str, int i) {
        cr3.f(str, "photoHeaderTag");
        if (str.length() == 0) {
            return;
        }
        o0(new PhotoScanViewModel$onIndexChange$1(this, str, i, null));
    }

    public final void P0(String str, String str2) {
        cr3.f(str, "photoHeaderTag");
        cr3.f(str2, "photoUri");
        if (str.length() == 0) {
            return;
        }
        o0(new PhotoScanViewModel$onIndexChange$2(this, str, str2, null));
    }

    public final void Q0(PhotoInfo photoInfo, boolean z, boolean z2) {
        cr3.f(photoInfo, "photoInfo");
        o0(new PhotoScanViewModel$onKeepCheckedChange$1(this, z2, photoInfo, z, null));
    }

    public final void R0(boolean z, List list) {
    }

    public final void S0(String str, GarbageType garbageType) {
        cr3.f(str, "from");
        cr3.f(garbageType, "type");
        this.u = SystemClock.elapsedRealtime();
        this.d = str;
    }

    public final void T0(List list) {
    }

    public final void U0() {
        o0(new PhotoScanViewModel$resetChildIndex$1(this, null));
    }

    public final void V0() {
        List u0 = u0();
        d1(this.e, u0);
        zd0.d(oy2.a, nn1.b(), null, new PhotoScanViewModel$saveInfo$1(this, u0, null), 2, null);
    }

    public final void W0() {
        zd0.d(oy2.a, nn1.b(), null, new PhotoScanViewModel$saveKeepInfo$1(this, null), 2, null);
    }

    public final void X0(Parcelable parcelable) {
        this.l = parcelable;
    }

    public final void Y0(int i) {
        this.j = i;
    }

    public final void Z0() {
        o0(new PhotoScanViewModel$undoDeleteItem$1(this, null));
    }

    public final void a1() {
        o0(new PhotoScanViewModel$undoDeleteKeepItem$1(this, null));
    }

    public final void b1(String str, String str2) {
        cr3.f(str, "targetUri");
        cr3.f(str2, Format.Fields.TAG);
        List list = (List) this.v.getValue();
        int size = list.size();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (((PhotoInfo) obj).isChecked()) {
                arrayList.add(obj);
            }
        }
        PhotoHeader photoHeader = new PhotoHeader(size, arrayList.size(), 0, 0, "", GarbageType.TYPE_PHOTO);
        this.n.setValue(Boolean.FALSE);
        photoHeader.getChild().addAll(list);
        this.i.setValue(photoHeader);
    }

    public final void c1() {
        o0(new PhotoScanViewModel$updateKeepSelectAll$1(this, null));
    }

    public final void d1(GarbageType garbageType, List list) {
        List<PhotoInfo> j;
        List<PhotoHeader> a2 = C.a(garbageType.getStringValue());
        if (a2 != null) {
            j = new ArrayList();
            for (PhotoHeader photoHeader : a2) {
                av0.x(j, photoHeader.getChild());
            }
        } else {
            j = vu0.j();
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PhotoInfo photoInfo : j) {
            linkedHashMap.put(photoInfo.getUri(), photoInfo);
        }
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PhotoInfo photoInfo2 = (PhotoInfo) it2.next();
            PhotoInfo photoInfo3 = (PhotoInfo) linkedHashMap.get(photoInfo2.getUri());
            if (photoInfo3 != null) {
                photoInfo3.setEditState(1);
            }
            if (photoInfo3 != null) {
                photoInfo3.setAttributeFlags(photoInfo2.getAttributeFlags());
            }
        }
    }

    public final void e1(String str, String str2) {
        cr3.f(str, "targetUri");
        cr3.f(str2, Format.Fields.TAG);
        o0(new PhotoScanViewModel$updatePreviewState$1(this, str2, null));
    }

    public final void f1() {
        cq5.k(this.e, this.d, !((Boolean) this.m.getValue()).booleanValue());
        o0(new PhotoScanViewModel$updateSelectAll$1(this, null));
    }

    public final Object g1(boolean z, Continuation continuation) {
        Object emit = this.m.emit(nc0.a(z), continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    @Override // o.gt8
    public void onCleared() {
        super.onCleared();
    }

    public final void p0() {
        List<PhotoInfo> list = this.s;
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        for (PhotoInfo photoInfo : list) {
            MediaStoreObserver.c.a().add(photoInfo.getUri());
            arrayList.add(Uri.parse(photoInfo.getUri()));
        }
        zd0.d(oy2.a, nn1.b(), null, new PhotoScanViewModel$deleteFile$1(this, arrayList, list, null), 2, null);
    }

    public final void q0(List list) {
        o0(new PhotoScanViewModel$deleteItemByList$1(this, list, null));
    }

    public final void r0() {
        o0(new PhotoScanViewModel$deleteKeepPhotos$1(this, null));
    }

    public final void s0(PhotoHeader photoHeader) {
        cr3.f(photoHeader, "photoHeader");
        List<PhotoInfo> child = photoHeader.getChild();
        ArrayList arrayList = new ArrayList();
        for (Object obj : child) {
            if (((PhotoInfo) obj).isChecked()) {
                arrayList.add(obj);
            }
        }
        q0(arrayList);
    }

    public final void t0() {
        q0((List) this.h.getValue());
    }

    public final List u0() {
        ArrayList arrayList = new ArrayList();
        for (PhotoHeader photoHeader : (Iterable) this.f.getValue()) {
            av0.x(arrayList, photoHeader.filterUpdateList());
        }
        return arrayList;
    }

    public final io2 v0() {
        return this.k;
    }

    public final String w0() {
        return this.d;
    }

    public final GarbageType x0() {
        return this.e;
    }

    public final io2 y0() {
        return this.A;
    }

    public final io2 z0() {
        return this.y;
    }
}
