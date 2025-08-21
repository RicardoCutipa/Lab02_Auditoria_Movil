package com.google.firebase.heartbeatinfo;

import android.content.Context;
import android.util.Base64OutputStream;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import com.google.firebase.heartbeatinfo.HeartBeatInfo;
import com.mbridge.msdk.MBridgeConstans;
import java.io.ByteArrayOutputStream;
import java.util.Collection;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.zip.GZIPOutputStream;
import o.b76;
import o.d23;
import o.f23;
import o.gy0;
import o.m23;
import o.mk1;
import o.my0;
import o.n23;
import o.qg8;
import o.rj2;
import o.sy0;
import o.vg8;
import org.json.JSONArray;
import org.json.JSONObject;
/* loaded from: classes2.dex */
public class a implements f23, HeartBeatInfo {
    public static final ThreadFactory f = new ThreadFactory() { // from class: o.zf1
        @Override // java.util.concurrent.ThreadFactory
        public final Thread newThread(Runnable runnable) {
            Thread m;
            m = com.google.firebase.heartbeatinfo.a.m(runnable);
            return m;
        }
    };
    public final b76 a;
    public final Context b;
    public final b76 c;
    public final Set d;
    public final Executor e;

    public a(final Context context, final String str, Set set, b76 b76Var) {
        this(new b76() { // from class: o.ag1
            @Override // o.b76
            public final Object get() {
                m23 k;
                k = com.google.firebase.heartbeatinfo.a.k(context, str);
                return k;
            }
        }, set, new ThreadPoolExecutor(0, 1, 30L, TimeUnit.SECONDS, new LinkedBlockingQueue(), f), b76Var, context);
    }

    public static gy0 h() {
        return gy0.d(a.class, f23.class, HeartBeatInfo.class).b(mk1.j(Context.class)).b(mk1.j(rj2.class)).b(mk1.l(d23.class)).b(mk1.k(qg8.class)).f(new sy0() { // from class: o.yf1
            @Override // o.sy0
            public final Object a(my0 my0Var) {
                com.google.firebase.heartbeatinfo.a i;
                i = com.google.firebase.heartbeatinfo.a.i(my0Var);
                return i;
            }
        }).d();
    }

    public static /* synthetic */ a i(my0 my0Var) {
        return new a((Context) my0Var.a(Context.class), ((rj2) my0Var.a(rj2.class)).n(), my0Var.c(d23.class), my0Var.d(qg8.class));
    }

    public static /* synthetic */ m23 k(Context context, String str) {
        return new m23(context, str);
    }

    public static /* synthetic */ Thread m(Runnable runnable) {
        return new Thread(runnable, "heartbeat-information-executor");
    }

    @Override // o.f23
    public Task a() {
        if (!vg8.a(this.b)) {
            return Tasks.forResult("");
        }
        return Tasks.call(this.e, new Callable() { // from class: o.bg1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                String j;
                j = com.google.firebase.heartbeatinfo.a.this.j();
                return j;
            }
        });
    }

    @Override // com.google.firebase.heartbeatinfo.HeartBeatInfo
    public synchronized HeartBeatInfo.HeartBeat b(String str) {
        long currentTimeMillis = System.currentTimeMillis();
        m23 m23Var = (m23) this.a.get();
        if (m23Var.i(currentTimeMillis)) {
            m23Var.g();
            return HeartBeatInfo.HeartBeat.GLOBAL;
        }
        return HeartBeatInfo.HeartBeat.NONE;
    }

    public final /* synthetic */ String j() {
        String byteArrayOutputStream;
        synchronized (this) {
            try {
                m23 m23Var = (m23) this.a.get();
                List c = m23Var.c();
                m23Var.b();
                JSONArray jSONArray = new JSONArray();
                for (int i = 0; i < c.size(); i++) {
                    n23 n23Var = (n23) c.get(i);
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("agent", n23Var.c());
                    jSONObject.put("dates", new JSONArray((Collection) n23Var.b()));
                    jSONArray.put(jSONObject);
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("heartbeats", jSONArray);
                jSONObject2.put("version", MBridgeConstans.API_REUQEST_CATEGORY_APP);
                ByteArrayOutputStream byteArrayOutputStream2 = new ByteArrayOutputStream();
                Base64OutputStream base64OutputStream = new Base64OutputStream(byteArrayOutputStream2, 11);
                GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(base64OutputStream);
                gZIPOutputStream.write(jSONObject2.toString().getBytes("UTF-8"));
                gZIPOutputStream.close();
                base64OutputStream.close();
                byteArrayOutputStream = byteArrayOutputStream2.toString("UTF-8");
            } catch (Throwable th) {
                throw th;
            }
        }
        return byteArrayOutputStream;
    }

    public final /* synthetic */ Void l() {
        synchronized (this) {
            ((m23) this.a.get()).k(System.currentTimeMillis(), ((qg8) this.c.get()).getUserAgent());
        }
        return null;
    }

    public Task n() {
        if (this.d.size() <= 0) {
            return Tasks.forResult(null);
        }
        if (!vg8.a(this.b)) {
            return Tasks.forResult(null);
        }
        return Tasks.call(this.e, new Callable() { // from class: o.cg1
            @Override // java.util.concurrent.Callable
            public final Object call() {
                Void l;
                l = com.google.firebase.heartbeatinfo.a.this.l();
                return l;
            }
        });
    }

    public a(b76 b76Var, Set set, Executor executor, b76 b76Var2, Context context) {
        this.a = b76Var;
        this.d = set;
        this.e = executor;
        this.c = b76Var2;
        this.b = context;
    }
}
