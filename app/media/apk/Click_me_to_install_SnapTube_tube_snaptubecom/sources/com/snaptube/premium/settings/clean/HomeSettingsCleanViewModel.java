package com.snaptube.premium.settings.clean;

import android.content.Context;
import com.dayuwuxian.clean.bean.AppInfo;
import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import com.dayuwuxian.clean.repository.AppInfoRepository;
import com.dayuwuxian.clean.repository.JunkInfoRepository;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.clean.CleanJunkStatusManager;
import com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel;
import com.snaptube.premium.whatsapp.WhatsAppStatusHelper;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.Ref$LongRef;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.flow.internal.CombineKt;
import o.bj7;
import o.ca8;
import o.cj7;
import o.cr3;
import o.dd8;
import o.dr3;
import o.en7;
import o.fl0;
import o.fx0;
import o.gt8;
import o.hz4;
import o.io2;
import o.it8;
import o.iz4;
import o.j19;
import o.jo2;
import o.jz4;
import o.lv2;
import o.mo2;
import o.nc0;
import o.nf1;
import o.nn1;
import o.no5;
import o.rm;
import o.tu2;
import o.vu0;
import o.w57;
import o.wq7;
import o.xd0;
import o.xp0;
import o.zi7;
import o.zu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.CleanDatabase;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes4.dex */
public final class HomeSettingsCleanViewModel extends gt8 {
    public static final a r = new a(null);
    public final io2 a;
    public final iz4 b;
    public final io2 c;
    public final io2 d;
    public final io2 e;
    public final iz4 f;
    public final hz4 g;
    public final hz4 h;
    public final hz4 i;
    public final hz4 j;
    public final hz4 k;
    public final hz4 l;
    public final hz4 m;
    public final Map n;

    /* renamed from: o  reason: collision with root package name */
    public final hz4 f467o;
    public AtomicLong p;
    public AtomicLong q;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a() {
            int i;
            if (!no5.g()) {
                return;
            }
            int i2 = 0;
            for (String str : WhatsAppStatusHelper.a.i()) {
                File file = new File(str);
                if (file.exists() && file.isDirectory()) {
                    String[] list = file.list();
                    if (list != null) {
                        cr3.e(list, "list()");
                        ArrayList arrayList = new ArrayList();
                        for (String str2 : list) {
                            cr3.e(str2, "filePath");
                            if (!wq7.w(str2, ".nomedia", false, 2, null)) {
                                arrayList.add(str2);
                            }
                        }
                        i = arrayList.size();
                    } else {
                        i = 0;
                    }
                    i2 += i;
                }
            }
            j19.j(i2);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b implements jo2 {
        public b() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(List list, Continuation continuation) {
            Object O0 = HomeSettingsCleanViewModel.this.O0(list, continuation);
            if (O0 == dr3.f()) {
                return O0;
            }
            return dd8.a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class c implements jo2 {
        public final /* synthetic */ Ref$LongRef b;

        public c(Ref$LongRef ref$LongRef) {
            this.b = ref$LongRef;
        }

        public final Object a(long j, Continuation continuation) {
            Object S0 = HomeSettingsCleanViewModel.this.S0(this.b.element, continuation);
            if (S0 == dr3.f()) {
                return S0;
            }
            return dd8.a;
        }

        @Override // o.jo2
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Number) obj).longValue(), continuation);
        }
    }

    /* loaded from: classes4.dex */
    public static final class d implements jo2 {
        public d() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(List list, Continuation continuation) {
            Object O0 = HomeSettingsCleanViewModel.this.O0(list, continuation);
            if (O0 == dr3.f()) {
                return O0;
            }
            return dd8.a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class e implements jo2 {
        public e() {
        }

        public final Object a(long j, Continuation continuation) {
            if (zi7.a.c()) {
                Object S0 = HomeSettingsCleanViewModel.this.S0(j, continuation);
                if (S0 == dr3.f()) {
                    return S0;
                }
                return dd8.a;
            }
            return dd8.a;
        }

        @Override // o.jo2
        public /* bridge */ /* synthetic */ Object emit(Object obj, Continuation continuation) {
            return a(((Number) obj).longValue(), continuation);
        }
    }

    /* loaded from: classes4.dex */
    public static final class f implements jo2 {
        public f() {
        }

        @Override // o.jo2
        /* renamed from: a */
        public final Object emit(List list, Continuation continuation) {
            Object emit = HomeSettingsCleanViewModel.this.u0().emit(list, continuation);
            if (emit == dr3.f()) {
                return emit;
            }
            return dd8.a;
        }
    }

    /* loaded from: classes4.dex */
    public static final class g implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fx0.a(Integer.valueOf(((w57) obj).d()), Integer.valueOf(((w57) obj2).d()));
        }
    }

    public HomeSettingsCleanViewModel() {
        SCCleanDatabase.a aVar = SCCleanDatabase.a;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        this.a = new PhotoInfoRepository(aVar.b(appContext).k()).p();
        this.b = jz4.b(false, 1, null);
        this.c = cj7.a.e();
        CleanDatabase.Companion companion = CleanDatabase.Companion;
        Context appContext2 = GlobalConfig.getAppContext();
        cr3.e(appContext2, "getAppContext()");
        this.d = new JunkInfoRepository(companion.b(appContext2).junkInfoDao()).f();
        this.e = AppInfoRepository.a.g();
        this.f = jz4.b(false, 1, null);
        this.g = en7.a(null);
        this.h = en7.a(null);
        this.i = en7.a(null);
        this.j = en7.a(null);
        this.k = en7.a(null);
        this.l = en7.a(null);
        this.m = en7.a(null);
        this.n = new LinkedHashMap();
        this.f467o = en7.a(vu0.j());
        this.p = new AtomicLong(-1L);
        this.q = new AtomicLong(-1L);
        n0();
        E0();
        F0();
        G0();
        D0();
        M0();
        L0();
    }

    private final void F0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$subscribePhotoInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void A0(String str, int i) {
        xd0.d(it8.a(this), nn1.c(), null, new HomeSettingsCleanViewModel$reportExposureEventIfNotReportedOrChanged$$inlined$mainThreadLaunch$1(null, this, i, str), 2, null);
    }

    public final void B0() {
        j19.g(false);
    }

    public final void C0(List list) {
        ArrayList<w57> arrayList = new ArrayList();
        for (Object obj : list) {
            if (((w57) obj).e() == 4) {
                arrayList.add(obj);
            }
        }
        for (w57 w57Var : arrayList) {
            w57Var.g(3);
            w57Var.h(w57Var.c());
        }
        Iterator it2 = list.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            w57 w57Var2 = (w57) it2.next();
            if (!z && w57Var2.e() == 3) {
                w57Var2.g(4);
                if (w57Var2.a().length() > 0) {
                    w57Var2.h(w57Var2.a());
                }
                z = true;
            }
        }
    }

    public final void D0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$subscribeAppCountInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void E0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$subscribeJunkInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void G0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$subscribeSpecialInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void H0() {
        if (xp0.a.g() < 0) {
            xp0.a.n(System.currentTimeMillis());
        } else if (xp0.a.l()) {
            m0();
            o0();
            p0();
            r0();
            q0();
            M0();
            L0();
            xp0.a.n(-1L);
        }
        I0();
    }

    public final void I0() {
        if (!xp0.L()) {
            M0();
        }
        if (!xp0.J()) {
            L0();
        }
    }

    public final void J0() {
        CleanJunkStatusManager cleanJunkStatusManager = CleanJunkStatusManager.a;
        PhoenixApplication B = PhoenixApplication.B();
        cr3.e(B, "getInstance()");
        cleanJunkStatusManager.z(B, true, "settings_home");
    }

    public final Object K0(List list, Continuation continuation) {
        if (AppUtil.R() && !list.isEmpty()) {
            final ArrayList arrayList = new ArrayList();
            for (Object obj : list) {
                if (System.currentTimeMillis() - ((AppInfo) obj).getLastUsedTime() > TimeUnit.DAYS.toMillis(xp0.a.j())) {
                    arrayList.add(obj);
                }
            }
            hz4 hz4Var = this.j;
            Iterator it2 = list.iterator();
            long j = 0;
            while (it2.hasNext()) {
                j += ((AppInfo) it2.next()).getSize();
            }
            String r2 = rm.r(j, 2);
            cr3.e(r2, "getFormatSizeWithUnitSca… it.size }.toDouble(), 2)");
            Object emit = hz4Var.emit(new w57(6, "clean_app_uninstaller", r2, w0(new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateAppCount$4
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                /* JADX WARN: Multi-variable type inference failed */
                {
                    super(0);
                }

                @Override // o.tu2
                @NotNull
                public final Boolean invoke() {
                    long j2 = 0;
                    for (AppInfo appInfo : arrayList) {
                        j2 += appInfo.getSize();
                    }
                    return Boolean.valueOf(j2 >= xp0.a.a());
                }
            }), null, null, 48, null), continuation);
            if (emit == dr3.f()) {
                return emit;
            }
            return dd8.a;
        }
        Object emit2 = this.j.emit(new w57(6, "clean_app_uninstaller", "", w0(new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateAppCount$2
            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.FALSE;
            }
        }), null, null, 48, null), continuation);
        if (emit2 == dr3.f()) {
            return emit2;
        }
        return dd8.a;
    }

    public final void L0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$updateBatteryInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void M0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$updateBoostInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final Object N0(Continuation continuation) {
        final io2[] io2VarArr = {this.g, this.h, this.i, this.j, this.k, this.l, this.m};
        Object collect = mo2.Q(new io2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateInfo$$inlined$combine$1

            @Metadata(d1 = {"\u0000\u0016\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0006\u001a\u00020\u0005\"\u0006\b\u0000\u0010\u0000\u0018\u0001\"\u0004\b\u0001\u0010\u0001*\b\u0012\u0004\u0012\u00028\u00010\u00022\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u008a@¢\u0006\u0004\b\u0006\u0010\u0007"}, d2 = {"T", "R", "Lo/jo2;", "", "it", "Lo/dd8;", "<anonymous>", "(Lo/jo2;Lkotlin/Array;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateInfo$$inlined$combine$1$3", f = "HomeSettingsCleanViewModel.kt", i = {}, l = {238}, m = "invokeSuspend", n = {}, s = {})
            @SourceDebugExtension({"SMAP\nZip.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Zip.kt\nkotlinx/coroutines/flow/FlowKt__ZipKt$combine$5$2\n+ 2 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n+ 3 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n+ 4 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,332:1\n167#2,2:333\n169#2,4:336\n173#2,4:341\n177#2,3:347\n180#2,5:351\n185#2,5:357\n13309#3:335\n13310#3:340\n1002#4,2:345\n1855#4:350\n1856#4:356\n*S KotlinDebug\n*F\n+ 1 HomeSettingsCleanViewModel.kt\ncom/snaptube/premium/settings/clean/HomeSettingsCleanViewModel\n*L\n168#1:335\n168#1:340\n176#1:345,2\n179#1:350\n179#1:356\n*E\n"})
            /* renamed from: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateInfo$$inlined$combine$1$3  reason: invalid class name */
            /* loaded from: classes4.dex */
            public static final class AnonymousClass3 extends SuspendLambda implements lv2 {
                private /* synthetic */ Object L$0;
                /* synthetic */ Object L$1;
                int label;
                final /* synthetic */ HomeSettingsCleanViewModel this$0;

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass3(Continuation continuation, HomeSettingsCleanViewModel homeSettingsCleanViewModel) {
                    super(3, continuation);
                    this.this$0 = homeSettingsCleanViewModel;
                }

                /* JADX WARN: Multi-variable type inference failed */
                @Override // o.lv2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                    return invoke((jo2) obj, (w57[]) obj2, (Continuation<? super dd8>) obj3);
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
                        jo2 jo2Var = (jo2) this.L$0;
                        w57[] w57VarArr = (w57[]) ((Object[]) this.L$1);
                        List<w57> arrayList = new ArrayList();
                        for (w57 w57Var : w57VarArr) {
                            if (w57Var != null) {
                                arrayList.add(w57Var);
                            }
                        }
                        if (arrayList.size() < 7) {
                            arrayList = vu0.j();
                        } else {
                            if (arrayList.size() > 1) {
                                zu0.w(arrayList, new HomeSettingsCleanViewModel.g());
                            }
                            if (arrayList.size() >= 7) {
                                boolean z = true;
                                for (w57 w57Var2 : arrayList) {
                                    if (w57Var2.e() == 2) {
                                        z = false;
                                    }
                                    this.this$0.A0(w57Var2.b(), w57Var2.e());
                                }
                                if (z) {
                                    this.this$0.C0(arrayList);
                                }
                            }
                        }
                        this.label = 1;
                        if (jo2Var.emit(arrayList, this) == f) {
                            return f;
                        }
                    }
                    return dd8.a;
                }

                @Nullable
                public final Object invoke(@NotNull jo2 jo2Var, @NotNull w57[] w57VarArr, @Nullable Continuation<? super dd8> continuation) {
                    AnonymousClass3 anonymousClass3 = new AnonymousClass3(continuation, this.this$0);
                    anonymousClass3.L$0 = jo2Var;
                    anonymousClass3.L$1 = w57VarArr;
                    return anonymousClass3.invokeSuspend(dd8.a);
                }
            }

            @Override // o.io2
            public Object collect(jo2 jo2Var, Continuation continuation2) {
                final io2[] io2VarArr2 = io2VarArr;
                Object a2 = CombineKt.a(jo2Var, io2VarArr2, new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateInfo$$inlined$combine$1.2
                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(0);
                    }

                    @Override // o.tu2
                    @Nullable
                    public final w57[] invoke() {
                        return new w57[io2VarArr2.length];
                    }
                }, new AnonymousClass3(null, this), continuation2);
                if (a2 == dr3.f()) {
                    return a2;
                }
                return dd8.a;
            }
        }, 150L).collect(new f(), continuation);
        if (collect == dr3.f()) {
            return collect;
        }
        return dd8.a;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x0040  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00ba  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object O0(java.util.List r12, kotlin.coroutines.Continuation r13) {
        /*
            r11 = this;
            boolean r0 = r13 instanceof com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateJunkInfo$1
            if (r0 == 0) goto L13
            r0 = r13
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateJunkInfo$1 r0 = (com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateJunkInfo$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.label = r1
            goto L18
        L13:
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateJunkInfo$1 r0 = new com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateJunkInfo$1
            r0.<init>(r11, r13)
        L18:
            java.lang.Object r13 = r0.result
            java.lang.Object r1 = o.dr3.f()
            int r2 = r0.label
            r3 = 2
            r4 = 1
            if (r2 == 0) goto L40
            if (r2 == r4) goto L35
            if (r2 != r3) goto L2d
            kotlin.c.b(r13)
            goto Lcb
        L2d:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r13 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r13)
            throw r12
        L35:
            long r4 = r0.J$0
            java.lang.Object r12 = r0.L$0
            com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel r12 = (com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel) r12
            kotlin.c.b(r13)
            goto Lad
        L40:
            kotlin.c.b(r13)
            com.snaptube.premium.clean.CleanJunkStatusManager r13 = com.snaptube.premium.clean.CleanJunkStatusManager.a
            boolean r13 = r13.r()
            if (r13 == 0) goto L4e
            o.dd8 r12 = o.dd8.a
            return r12
        L4e:
            java.util.Iterator r12 = r12.iterator()
            r5 = 0
            r7 = r5
        L55:
            boolean r13 = r12.hasNext()
            if (r13 == 0) goto L8f
            java.lang.Object r13 = r12.next()
            snap.clean.boost.fast.security.master.data.JunkSizeInfo r13 = (snap.clean.boost.fast.security.master.data.JunkSizeInfo) r13
            java.lang.String r2 = r13.getPath()
            snap.clean.boost.fast.security.master.data.GarbageType r9 = r13.getJunkType()
            boolean r2 = o.jb1.u(r2, r9)
            if (r2 != 0) goto L70
            goto L55
        L70:
            snap.clean.boost.fast.security.master.data.GarbageType r2 = r13.getJunkType()
            boolean r2 = o.jb1.x(r2)
            if (r2 == 0) goto L7f
            long r9 = r13.getJunkSize()
            long r7 = r7 + r9
        L7f:
            snap.clean.boost.fast.security.master.data.GarbageType r2 = r13.getJunkType()
            boolean r2 = o.jb1.w(r2)
            if (r2 == 0) goto L55
            long r9 = r13.getJunkSize()
            long r5 = r5 + r9
            goto L55
        L8f:
            java.util.concurrent.atomic.AtomicLong r12 = r11.p
            long r12 = r12.get()
            int r2 = (r7 > r12 ? 1 : (r7 == r12 ? 0 : -1))
            if (r2 == 0) goto Laf
            java.util.concurrent.atomic.AtomicLong r12 = r11.p
            r12.set(r7)
            r0.L$0 = r11
            r0.J$0 = r5
            r0.label = r4
            java.lang.Object r12 = r11.R0(r7, r0)
            if (r12 != r1) goto Lab
            return r1
        Lab:
            r12 = r11
            r4 = r5
        Lad:
            r5 = r4
            goto Lb0
        Laf:
            r12 = r11
        Lb0:
            java.util.concurrent.atomic.AtomicLong r13 = r12.q
            long r7 = r13.get()
            int r13 = (r5 > r7 ? 1 : (r5 == r7 ? 0 : -1))
            if (r13 == 0) goto Lce
            java.util.concurrent.atomic.AtomicLong r13 = r12.q
            r13.set(r5)
            r13 = 0
            r0.L$0 = r13
            r0.label = r3
            java.lang.Object r12 = r12.P0(r5, r0)
            if (r12 != r1) goto Lcb
            return r1
        Lcb:
            o.dd8 r12 = o.dd8.a
            return r12
        Lce:
            o.dd8 r12 = o.dd8.a
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel.O0(java.util.List, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object P0(final long j, Continuation continuation) {
        hz4 hz4Var = this.k;
        String r2 = rm.r(j, 2);
        cr3.e(r2, "getFormatSizeWithUnitSca…geFileSize.toDouble(), 2)");
        Object emit = hz4Var.emit(new w57(4, "clean_large_files", r2, w0(new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateLargeFileSizeInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(!CleanJunkStatusManager.a.r() && j >= xp0.a.f());
            }
        }), null, null, 48, null), continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final Object Q0(List list, Continuation continuation) {
        final ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) obj;
            if (photoSizeInfo.getPhotoType() != GarbageType.TYPE_PHOTO && photoSizeInfo.canShowInHome()) {
                arrayList.add(obj);
            }
        }
        hz4 hz4Var = this.l;
        String F = AppUtil.F(R.plurals.photos, arrayList.size(), nc0.c(arrayList.size()));
        cr3.e(F, "getQuantityString(com.wa…o.size, existsPhoto.size)");
        Object emit = hz4Var.emit(new w57(7, "photo_clean", F, w0(new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updatePhotoInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(PhotoScanManager.a.o() && arrayList.size() >= xp0.a.i());
            }
        }), null, null, 48, null), continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final Object R0(final long j, Continuation continuation) {
        xd0.d(it8.a(this), nn1.c(), null, new HomeSettingsCleanViewModel$updateScanJunkInfo$$inlined$mainThreadLaunch$1(null, j), 2, null);
        hz4 hz4Var = this.g;
        String r2 = rm.r(j, 2);
        cr3.e(r2, "getFormatSizeWithUnitSca…B(junkSize.toDouble(), 2)");
        Object emit = hz4Var.emit(new w57(1, "clean_junk", r2, w0(new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateScanJunkInfo$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(j > xp0.a.e());
            }
        }), null, null, 48, null), continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final Object S0(final long j, Continuation continuation) {
        hz4 hz4Var = this.m;
        String r2 = rm.r(j, 2);
        cr3.e(r2, "getFormatSizeWithUnitSca…oveMB(size.toDouble(), 2)");
        Object emit = hz4Var.emit(new w57(5, "clean_whatsapp", r2, w0(new tu2() { // from class: com.snaptube.premium.settings.clean.HomeSettingsCleanViewModel$updateWASizeInfo$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Boolean invoke() {
                return Boolean.valueOf(zi7.a.c() && j >= xp0.a.k() && bj7.a.h("com.whatsapp"));
            }
        }), null, null, 48, null), continuation);
        if (emit == dr3.f()) {
            return emit;
        }
        return dd8.a;
    }

    public final void m0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$clearHighLight$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void n0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$combineInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void o0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$forceUpdateAppInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void p0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$forceUpdateJunkInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void q0() {
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$forceUpdatePhotoInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final void r0() {
        if (!zi7.a.c()) {
            return;
        }
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$forceUpdateWASizeInfo$$inlined$backgroundLaunch$1(null, this), 2, null);
    }

    public final Pair s0(int i) {
        boolean z;
        String str;
        boolean z2 = true;
        if (i == 3) {
            str = "weak";
            z = true;
        } else {
            z = false;
            str = "empty";
        }
        if (i == 4) {
            str = "strong";
        } else {
            z2 = z;
        }
        return ca8.a(Boolean.valueOf(z2), str);
    }

    public final String t0(String str) {
        String valueOf;
        String lowerCase = str.toLowerCase(Locale.ROOT);
        cr3.e(lowerCase, "toLowerCase(...)");
        if (lowerCase.length() > 0) {
            StringBuilder sb = new StringBuilder();
            char charAt = lowerCase.charAt(0);
            if (Character.isLowerCase(charAt)) {
                valueOf = fl0.e(charAt);
            } else {
                valueOf = String.valueOf(charAt);
            }
            sb.append((Object) valueOf);
            String substring = lowerCase.substring(1);
            cr3.e(substring, "substring(...)");
            sb.append(substring);
            return sb.toString();
        }
        return lowerCase;
    }

    public final hz4 u0() {
        return this.f467o;
    }

    public final String v0(String str) {
        switch (str.hashCode()) {
            case -1404727813:
                if (str.equals("clean_app_uninstaller")) {
                    return "click_setting_manager";
                }
                break;
            case -847610754:
                if (str.equals("clean_junk")) {
                    return "click_setting_cleaner";
                }
                break;
            case -602937656:
                if (str.equals("clean_whatsapp")) {
                    return "click_setting_whatsapp_cleaner";
                }
                break;
            case -513695187:
                if (str.equals("clean_boost")) {
                    return "click_setting_boost";
                }
                break;
            case -77244819:
                if (str.equals("clean_battery_saver")) {
                    return "click_setting_battery_saver";
                }
                break;
            case 1429105148:
                if (str.equals("photo_clean")) {
                    return "click_settings_photos_clean";
                }
                break;
            case 1949314941:
                if (str.equals("clean_large_files")) {
                    return "click_setting_large_files_clean";
                }
                break;
        }
        return "";
    }

    public final int w0(tu2 tu2Var) {
        if (!((Boolean) tu2Var.invoke()).booleanValue()) {
            return 1;
        }
        return 3;
    }

    public final String x0(String str) {
        switch (str.hashCode()) {
            case -1404727813:
                if (str.equals("clean_app_uninstaller")) {
                    return "app_manager_guide_badage_exposure";
                }
                break;
            case -847610754:
                if (str.equals("clean_junk")) {
                    return "clean_guide_badage_exposure";
                }
                break;
            case -602937656:
                if (str.equals("clean_whatsapp")) {
                    return "whatsapp_cleaner_guide_badage_exposure";
                }
                break;
            case -513695187:
                if (str.equals("clean_boost")) {
                    return "boost_guide_badage_exposure";
                }
                break;
            case -77244819:
                if (str.equals("clean_battery_saver")) {
                    return "battery_saver_guide_badage_exposure";
                }
                break;
            case 1429105148:
                if (str.equals("photo_clean")) {
                    return "photo_clean_guide_badage_exposure";
                }
                break;
            case 1949314941:
                if (str.equals("clean_large_files")) {
                    return "large_files_clean_guide_badage_exposure";
                }
                break;
        }
        return "";
    }

    public final boolean y0(String str, int i) {
        Integer num = (Integer) this.n.get(str);
        if (num != null && num.intValue() == i) {
            return false;
        }
        return true;
    }

    public final void z0(String str) {
        cr3.f(str, "key");
        xd0.d(it8.a(this), nn1.a(), null, new HomeSettingsCleanViewModel$onCleanTrackEvent$$inlined$backgroundLaunch$1(null, this, str), 2, null);
    }
}
