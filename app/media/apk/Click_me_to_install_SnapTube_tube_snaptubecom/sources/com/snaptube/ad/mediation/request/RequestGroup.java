package com.snaptube.ad.mediation.request;

import android.content.Context;
import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.b;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.PropertyReference1Impl;
import net.pubnative.mediation.request.model.PubnativeAdModel;
import o.am0;
import o.cc6;
import o.cr3;
import o.go1;
import o.i14;
import o.io2;
import o.it3;
import o.j78;
import o.jv2;
import o.lv2;
import o.mo2;
import o.nf1;
import o.o26;
import o.px0;
import o.rx0;
import o.rx3;
import o.tu2;
import o.ve6;
import o.vu2;
import o.w52;
import o.yl0;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class RequestGroup implements px0 {
    public final cc6 a;
    public final List b;
    public final String c;
    public final String d;
    public final CoroutineContext e;
    public final /* synthetic */ px0 f;
    public final o26 g;
    public final i14 h;
    public final i14 i;
    public final AtomicBoolean j;
    public PubnativeAdModel k;
    public static final /* synthetic */ rx3[] m = {ve6.i(new PropertyReference1Impl(RequestGroup.class, "requestTimeout", "getRequestTimeout()J", 0))};
    public static final a l = new a(null);
    public static final String n = w52.a("RequestGroup");

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public RequestGroup(cc6 cc6Var, List list, String str, String str2, CoroutineContext coroutineContext) {
        cr3.f(cc6Var, "requestModel");
        cr3.f(list, "layers");
        cr3.f(str, "version");
        cr3.f(str2, "requestId");
        cr3.f(coroutineContext, "parentContext");
        this.a = cc6Var;
        this.b = list;
        this.c = str;
        this.d = str2;
        this.e = coroutineContext;
        this.f = rx0.a((it3) coroutineContext.get(it3.u0));
        Context a2 = j78.a();
        Long valueOf = Long.valueOf(TimeUnit.SECONDS.toMillis(8L));
        SharedPreferences sharedPreferences = a2.getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0);
        cr3.e(sharedPreferences, "getSharedPreferences(\n  …ontext.MODE_PRIVATE\n    )");
        this.g = new o26(sharedPreferences, "/new_water_fall/request_waiting_time", valueOf, new lv2() { // from class: com.snaptube.ad.mediation.request.RequestGroup$special$$inlined$preference$default$1
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences) obj, (String) obj2, (Long) obj3);
            }

            public final Long invoke(@NotNull SharedPreferences sharedPreferences2, @NotNull String str3, Long l2) {
                cr3.f(sharedPreferences2, "sp");
                cr3.f(str3, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Boolean");
                    return (Long) Boolean.valueOf(sharedPreferences2.getBoolean(str3, ((Boolean) l2).booleanValue()));
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Int");
                    return (Long) Integer.valueOf(sharedPreferences2.getInt(str3, ((Integer) l2).intValue()));
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.String");
                    String string = sharedPreferences2.getString(str3, (String) l2);
                    if (string != null) {
                        return (Long) string;
                    }
                    throw new NullPointerException("null cannot be cast to non-null type kotlin.Long");
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Float");
                    return (Long) Float.valueOf(sharedPreferences2.getFloat(str3, ((Float) l2).floatValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences2.getLong(str3, l2.longValue()));
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Long");
                    return Long.valueOf(sharedPreferences2.getLong(str3, l2.longValue()));
                }
                return l2;
            }
        }, new lv2() { // from class: com.snaptube.ad.mediation.request.RequestGroup$special$$inlined$preference$default$2
            @Override // o.lv2
            public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2, Object obj3) {
                return invoke((SharedPreferences.Editor) obj, (String) obj2, (Long) obj3);
            }

            @NotNull
            public final SharedPreferences.Editor invoke(@NotNull SharedPreferences.Editor editor, @NotNull String str3, Long l2) {
                cr3.f(editor, "editor");
                cr3.f(str3, "key");
                if (cr3.a(Long.class, Boolean.class) ? true : cr3.a(Long.class, Boolean.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Boolean");
                    SharedPreferences.Editor putBoolean = editor.putBoolean(str3, ((Boolean) l2).booleanValue());
                    cr3.e(putBoolean, "editor::putBoolean.invoke(key, value as Boolean)");
                    return putBoolean;
                }
                if (cr3.a(Long.class, Integer.class) ? true : cr3.a(Long.class, Integer.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Int");
                    SharedPreferences.Editor putInt = editor.putInt(str3, ((Integer) l2).intValue());
                    cr3.e(putInt, "editor::putInt.invoke(key, value as Int)");
                    return putInt;
                }
                if (cr3.a(Long.class, String.class) ? true : cr3.a(Long.class, String.class)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.String");
                    SharedPreferences.Editor putString = editor.putString(str3, (String) l2);
                    cr3.e(putString, "editor::putString.invoke(key, value as String)");
                    return putString;
                }
                if (cr3.a(Long.class, Float.class) ? true : cr3.a(Long.class, Float.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Float");
                    SharedPreferences.Editor putFloat = editor.putFloat(str3, ((Float) l2).floatValue());
                    cr3.e(putFloat, "editor::putFloat.invoke(key, value as Float)");
                    return putFloat;
                }
                if (cr3.a(Long.class, Long.class) ? true : cr3.a(Long.class, Long.TYPE)) {
                    cr3.d(l2, "null cannot be cast to non-null type kotlin.Long");
                    SharedPreferences.Editor putLong = editor.putLong(str3, l2.longValue());
                    cr3.e(putLong, "editor::putLong.invoke(key, value as Long)");
                    return putLong;
                }
                return editor;
            }
        });
        this.h = b.b(new tu2() { // from class: com.snaptube.ad.mediation.request.RequestGroup$order$2
            @Override // o.tu2
            @NotNull
            public final AtomicInteger invoke() {
                return new AtomicInteger(1);
            }
        });
        this.i = b.b(new tu2() { // from class: com.snaptube.ad.mediation.request.RequestGroup$requests$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final ArrayList<DeferredMediationNode> invoke() {
                List list2;
                list2 = RequestGroup.this.b;
                return new ArrayList<>(list2.size());
            }
        });
        this.j = new AtomicBoolean(false);
    }

    @Override // o.qi1
    /* renamed from: A */
    public PubnativeAdModel f() {
        return (PubnativeAdModel) this.f.f();
    }

    public final AtomicInteger B() {
        return (AtomicInteger) this.h.getValue();
    }

    public final long C() {
        return ((Number) this.g.a(this, m[0])).longValue();
    }

    public final ArrayList D() {
        return (ArrayList) this.i.getValue();
    }

    public final io2 E() {
        return mo2.i(new RequestGroup$request$1(this, null));
    }

    public final void F(DeferredMediationNode deferredMediationNode, Throwable th) {
        float f;
        float f2;
        if (th == null) {
            PubnativeAdModel f3 = deferredMediationNode.f();
            float price = f3.getPrice();
            PubnativeAdModel pubnativeAdModel = this.k;
            if (pubnativeAdModel != null) {
                f2 = pubnativeAdModel.getPrice();
            } else {
                f2 = -1.0f;
            }
            if (price <= f2) {
                f3 = null;
            }
            if (f3 != null) {
                this.k = f3;
            }
        }
        ArrayList<DeferredMediationNode> D = D();
        if (!(D instanceof Collection) || !D.isEmpty()) {
            for (DeferredMediationNode deferredMediationNode2 : D) {
                if (!deferredMediationNode2.a()) {
                    float b = deferredMediationNode2.m().b();
                    PubnativeAdModel pubnativeAdModel2 = this.k;
                    if (pubnativeAdModel2 != null) {
                        f = pubnativeAdModel2.getPrice();
                    } else {
                        f = -1.0f;
                    }
                    if (b >= f) {
                        return;
                    }
                }
            }
        }
        if (this.j.compareAndSet(false, true)) {
            u(this.k);
        }
    }

    @Override // o.it3
    public Object U(Continuation continuation) {
        return this.f.U(continuation);
    }

    @Override // o.it3
    public go1 Y(boolean z, boolean z2, vu2 vu2Var) {
        cr3.f(vu2Var, "handler");
        return this.f.Y(z, z2, vu2Var);
    }

    @Override // o.it3
    public boolean a() {
        return this.f.a();
    }

    @Override // o.it3
    public void b(CancellationException cancellationException) {
        this.f.b(cancellationException);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public Object fold(Object obj, jv2 jv2Var) {
        cr3.f(jv2Var, "operation");
        return this.f.fold(obj, jv2Var);
    }

    @Override // o.it3
    public go1 g0(vu2 vu2Var) {
        cr3.f(vu2Var, "handler");
        return this.f.g0(vu2Var);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext.a get(CoroutineContext.b bVar) {
        cr3.f(bVar, "key");
        return this.f.get(bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext.a
    public CoroutineContext.b getKey() {
        return this.f.getKey();
    }

    @Override // o.it3
    public boolean isActive() {
        return this.f.isActive();
    }

    @Override // o.it3
    public boolean isCancelled() {
        return this.f.isCancelled();
    }

    @Override // o.it3
    public CancellationException k() {
        return this.f.k();
    }

    @Override // o.qi1
    public Object l(Continuation continuation) {
        return this.f.l(continuation);
    }

    @Override // kotlin.coroutines.CoroutineContext.a, kotlin.coroutines.CoroutineContext
    public CoroutineContext minusKey(CoroutineContext.b bVar) {
        cr3.f(bVar, "key");
        return this.f.minusKey(bVar);
    }

    @Override // kotlin.coroutines.CoroutineContext
    public CoroutineContext plus(CoroutineContext coroutineContext) {
        cr3.f(coroutineContext, "context");
        return this.f.plus(coroutineContext);
    }

    @Override // o.it3
    public boolean start() {
        return this.f.start();
    }

    @Override // o.px0
    public boolean t(Throwable th) {
        cr3.f(th, "exception");
        return this.f.t(th);
    }

    @Override // o.it3
    public yl0 y(am0 am0Var) {
        cr3.f(am0Var, "child");
        return this.f.y(am0Var);
    }

    @Override // o.px0
    /* renamed from: z */
    public boolean u(PubnativeAdModel pubnativeAdModel) {
        return this.f.u(pubnativeAdModel);
    }
}
