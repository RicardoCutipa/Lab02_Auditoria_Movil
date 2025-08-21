package com.bykv.vk.openvk.preload.geckox;

import android.content.Context;
import android.text.TextUtils;
import com.bykv.vk.openvk.preload.geckox.net.INetWork;
import com.bykv.vk.openvk.preload.geckox.statistic.IStatisticMonitor;
import java.io.File;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class b {
    private static IThreadPoolCallback q;
    private static ThreadPoolExecutor r;
    private final Context a;
    private final com.bykv.vk.openvk.preload.geckox.a.a.c b;
    private final IStatisticMonitor c;
    private final INetWork d;
    private final List<String> e;
    private final List<String> f;
    private final com.bykv.vk.openvk.preload.geckox.a.a.a g;
    private final Long h;
    private final String i;
    private final String j;
    private final String k;
    private final String l;
    private final String m;
    private final File n;

    /* renamed from: o  reason: collision with root package name */
    private final boolean f87o;
    private JSONObject p;

    /* loaded from: classes.dex */
    public static class a {
        private INetWork a;
        private List<String> b;
        private List<String> c;
        private Context d;
        private IStatisticMonitor e;
        private boolean f = true;
        private com.bykv.vk.openvk.preload.geckox.a.a.a g;
        private Long h;
        private String i;
        private String j;
        private String k;
        private File l;

        public a(Context context) {
            this.d = context.getApplicationContext();
        }

        public final a a(String... strArr) {
            this.c = Arrays.asList(strArr);
            return this;
        }

        public final a b(String... strArr) {
            this.b = Arrays.asList(strArr);
            return this;
        }

        public final a c(String str) {
            this.k = str;
            return this;
        }

        public final a a(INetWork iNetWork) {
            this.a = iNetWork;
            return this;
        }

        public final a b() {
            this.h = 38L;
            return this;
        }

        public final a a(IStatisticMonitor iStatisticMonitor) {
            this.e = iStatisticMonitor;
            return this;
        }

        public final a b(String str) {
            this.j = str;
            return this;
        }

        public final a a() {
            this.f = false;
            return this;
        }

        public final a a(com.bykv.vk.openvk.preload.geckox.a.a.a aVar) {
            this.g = aVar;
            return this;
        }

        public final a a(String str) {
            this.i = str;
            return this;
        }

        public final a a(File file) {
            this.l = file;
            return this;
        }
    }

    public /* synthetic */ b(a aVar, byte b) {
        this(aVar);
    }

    public static Executor g() {
        return p();
    }

    public static Executor h() {
        return p();
    }

    public static ExecutorService p() {
        ExecutorService executorService;
        IThreadPoolCallback iThreadPoolCallback = q;
        if (iThreadPoolCallback != null) {
            executorService = iThreadPoolCallback.getThreadPool();
        } else {
            executorService = null;
        }
        if (executorService != null) {
            return executorService;
        }
        if (r == null) {
            synchronized (b.class) {
                try {
                    if (r == null) {
                        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(2, 2, 20L, TimeUnit.SECONDS, new LinkedBlockingQueue());
                        r = threadPoolExecutor;
                        threadPoolExecutor.allowCoreThreadTimeOut(true);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
        return r;
    }

    public final Context a() {
        return this.a;
    }

    public final com.bykv.vk.openvk.preload.geckox.a.a.a b() {
        return this.g;
    }

    public final boolean c() {
        return this.f87o;
    }

    public final List<String> d() {
        return this.f;
    }

    public final List<String> e() {
        return this.e;
    }

    public final JSONObject f() {
        return this.p;
    }

    public final INetWork i() {
        return this.d;
    }

    public final String j() {
        return this.k;
    }

    public final long k() {
        return this.h.longValue();
    }

    public final File l() {
        return this.n;
    }

    public final String m() {
        return this.i;
    }

    public final IStatisticMonitor n() {
        return this.c;
    }

    public final String o() {
        return this.j;
    }

    private b(a aVar) {
        Context context = aVar.d;
        this.a = context;
        if (context != null) {
            List<String> list = aVar.b;
            this.e = list;
            this.f = aVar.c;
            this.b = null;
            this.g = aVar.g;
            Long l = aVar.h;
            this.h = l;
            if (!TextUtils.isEmpty(aVar.i)) {
                this.i = aVar.i;
            } else {
                this.i = com.bykv.vk.openvk.preload.geckox.utils.a.a(context);
            }
            String str = aVar.j;
            this.j = str;
            this.l = null;
            this.m = null;
            if (aVar.l != null) {
                this.n = aVar.l;
            } else {
                this.n = new File(context.getFilesDir(), "gecko_offline_res_x");
            }
            String str2 = aVar.k;
            this.k = str2;
            if (!TextUtils.isEmpty(str2)) {
                if (list == null || list.isEmpty()) {
                    throw new IllegalArgumentException("access key empty");
                }
                if (l != null) {
                    if (!TextUtils.isEmpty(str)) {
                        this.d = aVar.a;
                        this.c = aVar.e;
                        this.f87o = aVar.f;
                        return;
                    }
                    throw new IllegalArgumentException("deviceId key empty");
                }
                throw new IllegalArgumentException("appId == null");
            }
            throw new IllegalArgumentException("host == null");
        }
        throw new IllegalArgumentException("context == null");
    }

    public final void a(JSONObject jSONObject) {
        this.p = jSONObject;
    }

    public static void a(IThreadPoolCallback iThreadPoolCallback) {
        q = iThreadPoolCallback;
    }
}
