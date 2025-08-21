package com.snaptube.ad.preload;

import android.content.Context;
import android.content.SharedPreferences;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.app.NotificationCompat;
import androidx.lifecycle.LiveData;
import androidx.room.RoomDatabase;
import androidx.room.f;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.ad.preload.AdResourceService;
import com.snaptube.base.http.a;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.TimeUnit;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.c;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt__IntrinsicsJvmKt;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.TimeoutCancellationException;
import o.ac;
import o.bc;
import o.be1;
import o.bn1;
import o.c61;
import o.cr3;
import o.cz4;
import o.d61;
import o.dd8;
import o.di6;
import o.dr3;
import o.ee5;
import o.f62;
import o.fb1;
import o.gk6;
import o.i14;
import o.ig0;
import o.j83;
import o.jh0;
import o.jv2;
import o.kg0;
import o.kh0;
import o.mv2;
import o.nc0;
import o.nf1;
import o.nn1;
import o.of0;
import o.qa;
import o.rd5;
import o.tu2;
import o.ud0;
import o.uv2;
import o.vu2;
import o.xb;
import o.xd0;
import o.xp4;
import o.ys7;
import o.z51;
import o.zb;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes3.dex */
public final class AdResourceService implements j83 {

    /* renamed from: o  reason: collision with root package name */
    public static final a f364o = new a(null);
    public final Context a;
    public final i14 b;
    public final i14 c;
    public final SharedPreferences d;
    public final i14 e;
    public final i14 f;
    public final i14 g;
    public final i14 h;
    public final i14 i;
    public final i14 j;
    public final i14 k;
    public final i14 l;
    @Inject
    public qa m;
    public final i14 n;

    @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, d2 = {"Lcom/snaptube/ad/preload/AdResourceService$CacheState;", "", "(Ljava/lang/String;I)V", "REALTIME", "DISK", "FAIL", "ad_preload_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes3.dex */
    public enum CacheState {
        REALTIME,
        DISK,
        FAIL
    }

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void u(AdResourceService adResourceService);
    }

    /* loaded from: classes3.dex */
    public static final class c extends kotlin.coroutines.a implements z51 {
        public final /* synthetic */ String b;
        public final /* synthetic */ AdResourceService c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(z51.a aVar, String str, AdResourceService adResourceService) {
            super(aVar);
            this.b = str;
            this.c = adResourceService;
        }

        @Override // o.z51
        public void handleException(CoroutineContext coroutineContext, Throwable th) {
            String str = this.b;
            String b = f62.b(th);
            ProductionEnv.errorLog("AdResourceService", "request " + str + " exception caught : " + b);
            if (this.c.F().containsKey(this.b)) {
                cz4 cz4Var = (cz4) this.c.F().get(this.b);
                if (cz4Var != null) {
                    cz4Var.m(CacheState.FAIL);
                }
                this.c.F().remove(this.b);
                this.c.delete(this.b);
            }
            if (th instanceof AdResourceException) {
                this.c.K().c(this.b, (AdResourceException) th);
            } else if (th instanceof TimeoutCancellationException) {
                this.c.K().c(this.b, new AdResourceException(4, f62.b(th)));
            } else {
                this.c.K().c(this.b, new AdResourceException(6, f62.b(th)));
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class d implements kg0 {
        public final /* synthetic */ jh0 a;
        public final /* synthetic */ String b;

        public d(jh0 jh0Var, String str) {
            this.a = jh0Var;
            this.b = str;
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
            cr3.f(iOException, "e");
            jh0 jh0Var = this.a;
            Result.a aVar = Result.Companion;
            jh0Var.resumeWith(Result.m508constructorimpl(kotlin.c.a(iOException)));
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            cr3.f(ig0Var, NotificationCompat.CATEGORY_CALL);
            cr3.f(gk6Var, "response");
            if (gk6Var.f() != 200) {
                jh0 jh0Var = this.a;
                Result.a aVar = Result.Companion;
                String str = this.b;
                jh0Var.resumeWith(Result.m508constructorimpl(kotlin.c.a(new AdResourceException(1, "request " + str + " with error response code."))));
            } else if (gk6Var.a() == null) {
                jh0 jh0Var2 = this.a;
                Result.a aVar2 = Result.Companion;
                String str2 = this.b;
                jh0Var2.resumeWith(Result.m508constructorimpl(kotlin.c.a(new AdResourceException(2, "request " + str2 + " with empty response body."))));
            } else {
                this.a.resumeWith(Result.m508constructorimpl(gk6Var));
            }
        }
    }

    /* loaded from: classes3.dex */
    public static final class e implements rd5, uv2 {
        public final /* synthetic */ vu2 a;

        public e(vu2 vu2Var) {
            cr3.f(vu2Var, "function");
            this.a = vu2Var;
        }

        @Override // o.uv2
        public final mv2 a() {
            return this.a;
        }

        public final boolean equals(Object obj) {
            if ((obj instanceof rd5) && (obj instanceof uv2)) {
                return cr3.a(a(), ((uv2) obj).a());
            }
            return false;
        }

        public final int hashCode() {
            return a().hashCode();
        }

        @Override // o.rd5
        public final /* synthetic */ void onChanged(Object obj) {
            this.a.invoke(obj);
        }
    }

    public AdResourceService(Context context) {
        cr3.f(context, "context");
        this.a = context;
        this.b = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$internalScope$2
            @Override // o.tu2
            @NotNull
            public final c61 invoke() {
                return d61.a(nn1.b().plus(ys7.b(null, 1, null)));
            }
        });
        this.c = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$adResourceDao$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final xb invoke() {
                AdResourceDatabase u;
                u = AdResourceService.this.u();
                return u.i();
            }
        });
        this.d = context.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        this.e = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$cacheSize$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = AdResourceService.this.d;
                return Integer.valueOf(sharedPreferences.getInt("ad_resource_preload/cache_size", 100));
            }
        });
        this.f = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$cachePath$2
            {
                super(0);
            }

            @Override // o.tu2
            @Nullable
            public final String invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = AdResourceService.this.d;
                return sharedPreferences.getString("ad_resource_preload/cache_path", "/ad/cache/resource");
            }
        });
        this.g = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$connectionTimeout$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = AdResourceService.this.d;
                return Integer.valueOf(sharedPreferences.getInt("ad_resource_preload/connection_timeout", 10));
            }
        });
        this.h = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$maxFileSize$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = AdResourceService.this.d;
                return Integer.valueOf(sharedPreferences.getInt("ad_resource_preload/max_file_size", 10));
            }
        });
        this.i = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$readTimeout$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Integer invoke() {
                SharedPreferences sharedPreferences;
                sharedPreferences = AdResourceService.this.d;
                return Integer.valueOf(sharedPreferences.getInt("ad_resource_preload/read_timeout", 10));
            }
        });
        this.j = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$loadingSources$2
            @Override // o.tu2
            @NotNull
            public final ConcurrentHashMap<String, cz4> invoke() {
                return new ConcurrentHashMap<>();
            }
        });
        this.k = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$report$2
            @Override // o.tu2
            @NotNull
            public final ac invoke() {
                return new ac();
            }
        });
        this.l = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$adResourceCache$2
            {
                super(0);
            }

            @Override // o.tu2
            public final bn1 invoke() {
                String A;
                int B;
                String path = AdResourceService.this.D().getCacheDir().getPath();
                A = AdResourceService.this.A();
                File file = new File(path + A);
                B = AdResourceService.this.B();
                return bn1.U(file, 1, 1, B * PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED);
            }
        });
        ((b) fb1.a(context.getApplicationContext())).u(this);
        this.n = kotlin.b.b(new tu2() { // from class: com.snaptube.ad.preload.AdResourceService$okHttpClient$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ee5 invoke() {
                int C;
                int J;
                AdResourceService adResourceService = AdResourceService.this;
                if (adResourceService.m != null && adResourceService.H().b()) {
                    return AdResourceService.this.H().a();
                }
                ee5.a aVar = new ee5.a();
                C = AdResourceService.this.C();
                TimeUnit timeUnit = TimeUnit.SECONDS;
                ee5.a e2 = aVar.e(C, timeUnit);
                J = AdResourceService.this.J();
                ee5.a S = e2.S(J, timeUnit);
                a a2 = a.a();
                cr3.e(a2, "getInstance()");
                return S.h(a2).c();
            }
        });
    }

    public final String A() {
        return (String) this.f.getValue();
    }

    public final int B() {
        return ((Number) this.e.getValue()).intValue();
    }

    public final int C() {
        return ((Number) this.g.getValue()).intValue();
    }

    public final Context D() {
        return this.a;
    }

    public final c61 E() {
        return (c61) this.b.getValue();
    }

    public final ConcurrentHashMap F() {
        return (ConcurrentHashMap) this.j.getValue();
    }

    public final int G() {
        return ((Number) this.h.getValue()).intValue();
    }

    public final qa H() {
        qa qaVar = this.m;
        if (qaVar != null) {
            return qaVar;
        }
        cr3.w("networkProvider");
        return null;
    }

    public final ee5 I() {
        return (ee5) this.n.getValue();
    }

    public final int J() {
        return ((Number) this.i.getValue()).intValue();
    }

    public final ac K() {
        return (ac) this.k.getValue();
    }

    public final Object L(String str, Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        ArrayList<zb> arrayList = new ArrayList();
        List b2 = y().b(of0.d(str));
        if (b2 != null) {
            nc0.a(arrayList.addAll(b2));
        }
        zb a2 = y().a(of0.d(str));
        if (a2 != null) {
            nc0.a(arrayList.add(a2));
        }
        String c2 = of0.c(str);
        dd8 dd8Var = null;
        if (!(!cr3.a(c2, str))) {
            c2 = null;
        }
        if (c2 != null) {
            ProductionEnv.d("AdResourceService", "pureUrl: " + c2 + ", " + of0.d(c2));
            zb a3 = y().a(of0.d(c2));
            if (a3 != null) {
                arrayList.add(a3);
            }
        }
        if (!(!arrayList.isEmpty())) {
            arrayList = null;
        }
        if (arrayList != null) {
            for (zb zbVar : arrayList) {
                if (zbVar.a() < System.currentTimeMillis() || x().x(zbVar.d()) == null) {
                    if (!kh0Var.a()) {
                        Result.a aVar = Result.Companion;
                        kh0Var.resumeWith(Result.m508constructorimpl(nc0.a(false)));
                    }
                }
            }
            dd8Var = dd8.a;
        }
        if (dd8Var == null) {
            Result.a aVar2 = Result.Companion;
            kh0Var.resumeWith(Result.m508constructorimpl(nc0.a(false)));
        }
        if (!kh0Var.a()) {
            Result.a aVar3 = Result.Companion;
            kh0Var.resumeWith(Result.m508constructorimpl(nc0.a(true)));
        }
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    public final LiveData M(String str, long j, long j2, boolean z) {
        xp4 xp4Var = new xp4();
        final z51 v = v(str);
        xd0.d(E(), v, null, new AdResourceService$internalLoad$1(j, this, str, xp4Var, j2, z, null), 2, null).g0(new vu2() { // from class: com.snaptube.ad.preload.AdResourceService$internalLoad$2
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(@Nullable Throwable th) {
                if (th != null) {
                    z51.this.handleException(nn1.b(), th);
                }
            }
        });
        return xp4Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x002c  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x017a  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x017c  */
    /* JADX WARN: Type inference failed for: r0v21, types: [T, java.util.zip.ZipEntry] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object N(o.gk6 r21, long r22, boolean r24, kotlin.coroutines.Continuation r25) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ad.preload.AdResourceService.N(o.gk6, long, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final Object O(ud0 ud0Var, String str, Continuation continuation) {
        return xd0.g(nn1.b(), new AdResourceService$save$2(this, str, ud0Var, null), continuation);
    }

    @Override // o.j83
    public LiveData a(String str, long j, long j2) {
        cr3.f(str, "url");
        final xp4 xp4Var = new xp4();
        xp4Var.q(M(str, j, j2, true), new e(new vu2() { // from class: com.snaptube.ad.preload.AdResourceService$preload$1$1
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AdResourceService.CacheState) obj);
                return dd8.a;
            }

            public final void invoke(AdResourceService.CacheState cacheState) {
                xp4.this.m(Boolean.valueOf(cacheState != AdResourceService.CacheState.FAIL));
            }
        }));
        return xp4Var;
    }

    @Override // o.j83
    public LiveData b(final String str, long j) {
        cr3.f(str, "url");
        String d2 = of0.d(str);
        ProductionEnv.d("AdResourceService", "load url: " + str + ", resourceId: " + d2);
        final xp4 xp4Var = new xp4();
        xp4Var.q(M(str, j, 10800000L, false), new e(new vu2() { // from class: com.snaptube.ad.preload.AdResourceService$load$1$1

            @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
            @DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$load$1$1$1", f = "AdResourceService.kt", i = {}, l = {99}, m = "invokeSuspend", n = {}, s = {})
            /* renamed from: com.snaptube.ad.preload.AdResourceService$load$1$1$1  reason: invalid class name */
            /* loaded from: classes3.dex */
            public static final class AnonymousClass1 extends SuspendLambda implements jv2 {
                final /* synthetic */ AdResourceService.CacheState $it;
                final /* synthetic */ xp4 $this_apply;
                final /* synthetic */ String $url;
                int label;
                final /* synthetic */ AdResourceService this$0;

                @Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\u008a@¢\u0006\u0004\b\u0002\u0010\u0003"}, d2 = {"Lo/c61;", "Lo/dd8;", "<anonymous>", "(Lo/c61;)V"}, k = 3, mv = {1, 8, 0})
                @DebugMetadata(c = "com.snaptube.ad.preload.AdResourceService$load$1$1$1$1", f = "AdResourceService.kt", i = {}, l = {}, m = "invokeSuspend", n = {}, s = {})
                @SourceDebugExtension({"SMAP\nAdResourceService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdResourceService.kt\ncom/snaptube/ad/preload/AdResourceService$load$1$1$1$1\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,338:1\n1#2:339\n*E\n"})
                /* renamed from: com.snaptube.ad.preload.AdResourceService$load$1$1$1$1  reason: invalid class name and collision with other inner class name */
                /* loaded from: classes3.dex */
                public static final class C03681 extends SuspendLambda implements jv2 {
                    final /* synthetic */ AdResourceService.CacheState $it;
                    final /* synthetic */ xp4 $this_apply;
                    final /* synthetic */ String $url;
                    int label;
                    final /* synthetic */ AdResourceService this$0;

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    public C03681(AdResourceService adResourceService, AdResourceService.CacheState cacheState, String str, xp4 xp4Var, Continuation<? super C03681> continuation) {
                        super(2, continuation);
                        this.this$0 = adResourceService;
                        this.$it = cacheState;
                        this.$url = str;
                        this.$this_apply = xp4Var;
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @NotNull
                    public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                        return new C03681(this.this$0, this.$it, this.$url, this.$this_apply, continuation);
                    }

                    @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                    @Nullable
                    public final Object invokeSuspend(@NotNull Object obj) {
                        bc z;
                        dr3.f();
                        if (this.label == 0) {
                            c.b(obj);
                            AdResourceService adResourceService = this.this$0;
                            AdResourceService.CacheState cacheState = this.$it;
                            cr3.e(cacheState, "it");
                            z = adResourceService.z(cacheState, of0.d(this.$url));
                            if (z == null) {
                                String c = of0.c(this.$url);
                                if (c == null || c.length() == 0) {
                                    c = null;
                                }
                                if (c != null) {
                                    AdResourceService adResourceService2 = this.this$0;
                                    AdResourceService.CacheState cacheState2 = this.$it;
                                    cr3.e(cacheState2, "it");
                                    z = adResourceService2.z(cacheState2, of0.d(c));
                                } else {
                                    z = null;
                                }
                            }
                            if (z != null) {
                                this.$this_apply.m(z);
                            }
                            return dd8.a;
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    @Override // o.jv2
                    @Nullable
                    public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                        return ((C03681) create(c61Var, continuation)).invokeSuspend(dd8.a);
                    }
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                public AnonymousClass1(AdResourceService adResourceService, AdResourceService.CacheState cacheState, String str, xp4 xp4Var, Continuation<? super AnonymousClass1> continuation) {
                    super(2, continuation);
                    this.this$0 = adResourceService;
                    this.$it = cacheState;
                    this.$url = str;
                    this.$this_apply = xp4Var;
                }

                @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
                @NotNull
                public final Continuation<dd8> create(@Nullable Object obj, @NotNull Continuation<?> continuation) {
                    return new AnonymousClass1(this.this$0, this.$it, this.$url, this.$this_apply, continuation);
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
                        CoroutineDispatcher b = nn1.b();
                        C03681 c03681 = new C03681(this.this$0, this.$it, this.$url, this.$this_apply, null);
                        this.label = 1;
                        if (xd0.g(b, c03681, this) == f) {
                            return f;
                        }
                    }
                    return dd8.a;
                }

                @Override // o.jv2
                @Nullable
                public final Object invoke(@NotNull c61 c61Var, @Nullable Continuation<? super dd8> continuation) {
                    return ((AnonymousClass1) create(c61Var, continuation)).invokeSuspend(dd8.a);
                }
            }

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((AdResourceService.CacheState) obj);
                return dd8.a;
            }

            public final void invoke(AdResourceService.CacheState cacheState) {
                c61 E;
                z51 v;
                if (cacheState != AdResourceService.CacheState.FAIL) {
                    E = AdResourceService.this.E();
                    v = AdResourceService.this.v(str);
                    zd0.d(E, v, null, new AnonymousClass1(AdResourceService.this, cacheState, str, xp4Var, null), 2, null);
                    return;
                }
                xp4Var.m(null);
            }
        }));
        return xp4Var;
    }

    @Override // o.j83
    public void delete(String str) {
        cr3.f(str, "url");
        xd0.d(E(), nn1.b(), null, new AdResourceService$delete$1(str, this, null), 2, null);
    }

    public final AdResourceDatabase u() {
        RoomDatabase d2 = f.a(this.a, AdResourceDatabase.class, "ad_resource.db").d();
        cr3.e(d2, "databaseBuilder(context,…BASE_NAME)\n      .build()");
        return (AdResourceDatabase) d2;
    }

    public final z51 v(String str) {
        return new c(z51.t0, str, this);
    }

    public final Object w(String str, Continuation continuation) {
        kh0 kh0Var = new kh0(IntrinsicsKt__IntrinsicsJvmKt.d(continuation), 1);
        kh0Var.y();
        FirebasePerfOkHttpClient.enqueue(I().a(new di6.a().s(str).b()), new d(kh0Var, str));
        Object u = kh0Var.u();
        if (u == dr3.f()) {
            be1.c(continuation);
        }
        return u;
    }

    public final bn1 x() {
        return (bn1) this.l.getValue();
    }

    public final xb y() {
        return (xb) this.c.getValue();
    }

    public final bc z(CacheState cacheState, String str) {
        bn1.e x;
        boolean z;
        zb a2 = y().a(str);
        bc bcVar = null;
        if (a2 != null && (x = x().x(a2.d())) != null) {
            cr3.e(x, "get(entity.resourceId)");
            if (cacheState == CacheState.DISK) {
                z = true;
            } else {
                z = false;
            }
            String b2 = a2.b();
            InputStream a3 = x.a(0);
            cr3.e(a3, "snapshot.getInputStream(0)");
            bcVar = new bc(z, b2, a3);
        }
        return bcVar;
    }
}
