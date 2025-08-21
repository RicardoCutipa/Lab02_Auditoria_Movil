package a2;

import android.database.Cursor;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.ndk.CrashlyticsNdkRegistrar;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.remoteconfig.internal.a;
import j2.x;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ScheduledFuture;
import n1.d1;
import org.json.JSONArray;
import org.json.JSONException;
import p1.t3;
import p1.v6;
import r0.c;
import r0.f;
import t0.b;
/* compiled from: Component.java */
/* loaded from: classes.dex */
public final /* synthetic */ class b implements f, u3.b, b.a, t3, s1.c, s1.a, s1.g {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f95a;

    /* renamed from: b  reason: collision with root package name */
    public Object f96b;

    public /* synthetic */ b(int i6, Object obj) {
        this.f95a = i6;
        this.f96b = obj;
    }

    @Override // p1.t3
    public void a(String str, int i6, Throwable th, byte[] bArr, Map map) {
        ((v6) this.f96b).c(str, i6, th, bArr, map);
    }

    @Override // t0.b.a
    public Object b() {
        switch (this.f95a) {
            case 5:
                return Integer.valueOf(((s0.c) this.f96b).e());
            default:
                r0.m mVar = (r0.m) this.f96b;
                for (o0.j jVar : mVar.f4253b.o()) {
                    mVar.f4254c.a(jVar, 1);
                }
                return null;
        }
    }

    @Override // a2.f
    public Object c(t tVar) {
        switch (this.f95a) {
            case 0:
                return this.f96b;
            default:
                return CrashlyticsNdkRegistrar.a((CrashlyticsNdkRegistrar) this.f96b, tVar);
        }
    }

    @Override // s1.c
    public void d(s1.h hVar) {
        switch (this.f95a) {
            case 10:
                ((x) this.f96b).f2070b.c(null);
                return;
            case 11:
                ((ScheduledFuture) this.f96b).cancel(false);
                return;
            default:
                j2.r rVar = FirebaseInstanceId.f985j;
                ((CountDownLatch) this.f96b).countDown();
                return;
        }
    }

    @Override // p4.a
    /* renamed from: e */
    public r0.b get() {
        u0.a aVar = (u0.a) ((p4.a) this.f96b).get();
        HashMap hashMap = new HashMap();
        l0.d dVar = l0.d.DEFAULT;
        c.a aVar2 = new c.a();
        Set<f.b> emptySet = Collections.emptySet();
        if (emptySet != null) {
            aVar2.f4215c = emptySet;
            aVar2.f4213a = 30000L;
            aVar2.f4214b = 86400000L;
            hashMap.put(dVar, aVar2.a());
            l0.d dVar2 = l0.d.HIGHEST;
            c.a aVar3 = new c.a();
            Set<f.b> emptySet2 = Collections.emptySet();
            if (emptySet2 != null) {
                aVar3.f4215c = emptySet2;
                aVar3.f4213a = 1000L;
                aVar3.f4214b = 86400000L;
                hashMap.put(dVar2, aVar3.a());
                l0.d dVar3 = l0.d.VERY_LOW;
                c.a aVar4 = new c.a();
                Set<f.b> emptySet3 = Collections.emptySet();
                if (emptySet3 != null) {
                    aVar4.f4215c = emptySet3;
                    aVar4.f4213a = 86400000L;
                    aVar4.f4214b = 86400000L;
                    Set<f.b> unmodifiableSet = Collections.unmodifiableSet(new HashSet(Arrays.asList(f.b.NETWORK_UNMETERED, f.b.DEVICE_IDLE)));
                    if (unmodifiableSet != null) {
                        aVar4.f4215c = unmodifiableSet;
                        hashMap.put(dVar3, aVar4.a());
                        if (aVar != null) {
                            if (hashMap.keySet().size() >= l0.d.values().length) {
                                new HashMap();
                                return new r0.b(aVar, hashMap);
                            }
                            throw new IllegalStateException("Not all priorities have been configured");
                        }
                        throw new NullPointerException("missing required property: clock");
                    }
                    throw new NullPointerException("Null flags");
                }
                throw new NullPointerException("Null flags");
            }
            throw new NullPointerException("Null flags");
        }
        throw new NullPointerException("Null flags");
    }

    public void f() {
        ((m.f) this.f96b).f2355d.i0();
    }

    public Object g() {
        Map hashMap;
        d1 d1Var = (d1) this.f96b;
        Cursor query = d1Var.f2782a.query(d1Var.f2783b, d1.f2781h, null, null, null);
        if (query == null) {
            return Collections.emptyMap();
        }
        try {
            int count = query.getCount();
            if (count == 0) {
                return Collections.emptyMap();
            }
            if (count <= 256) {
                hashMap = new d.b(count);
            } else {
                hashMap = new HashMap(count, 1.0f);
            }
            while (query.moveToNext()) {
                hashMap.put(query.getString(0), query.getString(1));
            }
            query.close();
            return hashMap;
        } finally {
            query.close();
        }
    }

    @Override // s1.a
    public Object then(s1.h hVar) {
        boolean z5;
        switch (this.f95a) {
            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                Bundle bundle = (Bundle) hVar.k(IOException.class);
                if (bundle != null) {
                    String string = bundle.getString("registration_id");
                    if (string == null && (string = bundle.getString("unregistered")) == null) {
                        String string2 = bundle.getString("error");
                        if ("RST".equals(string2)) {
                            throw new IOException("INSTANCE_ID_RESET");
                        }
                        if (string2 != null) {
                            throw new IOException(string2);
                        }
                        String valueOf = String.valueOf(bundle);
                        StringBuilder sb = new StringBuilder(valueOf.length() + 21);
                        sb.append("Unexpected response: ");
                        sb.append(valueOf);
                        Log.w("FirebaseInstanceId", sb.toString(), new Throwable());
                        throw new IOException("SERVICE_NOT_AVAILABLE");
                    }
                    return string;
                }
                throw new IOException("SERVICE_NOT_AVAILABLE");
            default:
                t2.a aVar = (t2.a) this.f96b;
                aVar.getClass();
                if (hVar.n()) {
                    u2.c cVar = aVar.f4440c;
                    synchronized (cVar) {
                        cVar.f4512c = s1.k.e(null);
                    }
                    u2.f fVar = cVar.f4511b;
                    synchronized (fVar) {
                        fVar.f4524a.deleteFile(fVar.f4525b);
                    }
                    if (hVar.j() != null) {
                        JSONArray jSONArray = ((u2.d) hVar.j()).f4518d;
                        if (aVar.f4438a != null) {
                            try {
                                aVar.f4438a.a(t2.a.a(jSONArray));
                            } catch (JSONException unused) {
                            } catch (v1.a e) {
                                Log.w("FirebaseRemoteConfig", "Could not update ABT experiments.", e);
                            }
                        }
                    }
                    z5 = true;
                } else {
                    z5 = false;
                }
                return Boolean.valueOf(z5);
        }
    }

    public /* synthetic */ b(int i6) {
        Handler handler;
        Handler handler2;
        this.f95a = i6;
        if (i6 != 2) {
            this.f96b = new HashMap();
            return;
        }
        Looper mainLooper = Looper.getMainLooper();
        if (Build.VERSION.SDK_INT >= 28) {
            handler2 = j.b.a(mainLooper);
        } else {
            try {
                handler = (Handler) Handler.class.getDeclaredConstructor(Looper.class, Handler.Callback.class, Boolean.TYPE).newInstance(mainLooper, null, Boolean.TRUE);
            } catch (IllegalAccessException e) {
                e = e;
                Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                handler = new Handler(mainLooper);
                handler2 = handler;
                this.f96b = handler2;
            } catch (InstantiationException e6) {
                e = e6;
                Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                handler = new Handler(mainLooper);
                handler2 = handler;
                this.f96b = handler2;
            } catch (NoSuchMethodException e7) {
                e = e7;
                Log.w("HandlerCompat", "Unable to invoke Handler(Looper, Callback, boolean) constructor", e);
                handler = new Handler(mainLooper);
                handler2 = handler;
                this.f96b = handler2;
            } catch (InvocationTargetException e8) {
                Throwable cause = e8.getCause();
                if (!(cause instanceof RuntimeException)) {
                    if (cause instanceof Error) {
                        throw ((Error) cause);
                    }
                    throw new RuntimeException(cause);
                }
                throw ((RuntimeException) cause);
            }
            handler2 = handler;
        }
        this.f96b = handler2;
    }

    @Override // s1.g
    public s1.h then(Object obj) {
        u2.d dVar = (u2.d) obj;
        int[] iArr = com.google.firebase.remoteconfig.internal.a.f1014j;
        return s1.k.e((a.C0014a) this.f96b);
    }
}
