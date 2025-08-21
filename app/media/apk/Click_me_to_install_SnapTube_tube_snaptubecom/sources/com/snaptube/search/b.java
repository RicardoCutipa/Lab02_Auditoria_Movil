package com.snaptube.search;

import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.plugin.PluginException;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.search.plugin.log.SearchException;
import com.snaptube.premium.search.plugin.log.TraceContext;
import com.snaptube.premium.search.plugin.log.TraceSearchException;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.utils.RxBus;
import dalvik.system.DexClassLoader;
import java.io.File;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import net.pubnative.library.request.PubnativeRequest;
import o.bo6;
import o.ee5;
import o.gn6;
import o.ny5;
import o.pu2;
import o.pu6;
import o.qb9;
import o.qr7;
import o.sb9;
import o.sq8;
import o.t18;
import o.ta9;
import o.th3;
import o.u18;
import o.vw5;
import o.w3;
import o.yw6;
import o.z35;
/* loaded from: classes4.dex */
public class b implements th3 {
    public static final List i;
    public final Context a;
    public final ee5 b;
    public th3 c;
    public qr7 d;
    public sq8 e;
    public final Callable g = new d();
    public Map h = new HashMap();
    public final boolean f = Config.c0().getBoolean("search_plugin_debug", false);

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(th3 th3Var) {
            b.this.u(th3Var, null);
        }
    }

    /* renamed from: com.snaptube.search.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0453b implements w3 {
        public C0453b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            b.this.u(null, th);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(th3 th3Var) {
            gn6.g("videoSearch");
        }
    }

    /* loaded from: classes4.dex */
    public class d implements Callable {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public th3 call() {
            if (!Config.E4()) {
                try {
                    th3 r = b.this.r();
                    if (r != null) {
                        return r;
                    }
                } catch (PluginException e) {
                    ProductionEnv.d(PubnativeRequest.Parameters.TEST, e.toString());
                    ProductionEnv.throwExceptForDebugging("PluginOnlineException", e);
                    bo6.K().g(new ReportPropertyBuilder().setEventName("AppError").setAction("load_plugin").setProperty("plugin", PluginId.VIDEO_SEARCH_ENGINE.getName()).setProperty("error", e.getMessage()).setProperty(SiteExtractLog.INFO_EXCEPTION_STACK, Log.getStackTraceString(e)));
                }
                return b.this.s();
            }
            return b.this.s();
        }
    }

    /* loaded from: classes4.dex */
    public class e {
        public long a;

        public void a(String str, th3 th3Var, int i, SearchResult searchResult, String str2, String str3) {
            String str4;
            boolean z;
            boolean z2;
            long currentTimeMillis = System.currentTimeMillis() - this.a;
            if (th3Var != null) {
                str4 = th3Var.getName();
            } else {
                str4 = "EmptyEngine";
            }
            if (searchResult != null) {
                str4 = str4 + "|result[" + searchResult.getEngineName() + "]";
            }
            String str5 = str4;
            int m = b.m(searchResult);
            if (searchResult != null) {
                z = true;
            } else {
                z = false;
            }
            if (i > 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            sq8.e(str, str5, m, currentTimeMillis, z, str2, z2, i, str3);
        }

        public void b() {
            this.a = System.currentTimeMillis();
        }

        public e() {
        }
    }

    static {
        LinkedList linkedList = new LinkedList();
        i = linkedList;
        linkedList.add("SearchIgnoreException");
        linkedList.add("SocketException");
        linkedList.add("InterruptedIOException");
        linkedList.add("ConnectException");
        linkedList.add("SocketTimeoutException");
    }

    public b(Context context, ee5 ee5Var) {
        this.a = context;
        this.b = ee5Var;
        this.e = new sq8(context);
        v();
    }

    public static SearchException i(Throwable th, boolean z) {
        if (th instanceof SearchException) {
            return (SearchException) th;
        }
        return u18.b(th, z);
    }

    public static int m(SearchResult searchResult) {
        if (searchResult == null || searchResult.getEntities() == null) {
            return 0;
        }
        if (searchResult.getEntities().size() == 1 && searchResult.getEntities().get(0).isPlaylistInfo()) {
            return 0;
        }
        return searchResult.getEntities().size();
    }

    public static String n(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            TraceContext.a aVar = (TraceContext.a) it2.next();
            if (TextUtils.equals(aVar.d(), "http_response")) {
                return aVar.b();
            }
        }
        return "";
    }

    public static /* synthetic */ Boolean o(RxBus.d dVar) {
        boolean z;
        Object obj = dVar.d;
        if ((obj instanceof String) && TextUtils.equals((String) obj, PluginId.VIDEO_SEARCH_ENGINE.getName()) && dVar.b == 7) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static void t(Throwable th) {
        String str;
        String simpleName = t18.b(th).getClass().getSimpleName();
        if (!TextUtils.isEmpty(simpleName)) {
            for (String str2 : i) {
                if (TextUtils.equals(str2, simpleName)) {
                    return;
                }
            }
        }
        if (th instanceof TraceSearchException) {
            str = n(((TraceSearchException) th).getTraceItems());
        } else {
            str = null;
        }
        if (TextUtils.isEmpty(str)) {
            str = th.getMessage();
        }
        ProductionEnv.errorLog("SearchVideoException", new RuntimeException(str, th));
    }

    @Override // o.th3
    public SearchResult a(String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        th3 th3Var = null;
        if (!z35.B(PhoenixApplication.y())) {
            return null;
        }
        String str8 = "";
        e eVar = new e();
        eVar.b();
        int j = j(str, str4);
        try {
            th3 k = k();
            try {
                SearchResult a2 = k.a(str, str2, str3, str4, str5, str6, str7);
                eVar.a(str2, k, j, a2, "", str7);
                return a2;
            } catch (Throwable th) {
                th = th;
                th3Var = k;
                try {
                    SearchException i2 = i(th, !TextUtils.isEmpty(str4));
                    t(i2);
                    Throwable c2 = u18.c(i2);
                    i2.setLoadMore(!TextUtils.isEmpty(str4));
                    str8 = yw6.c(Log.getStackTraceString(c2));
                    this.e.h(str2, str, getName(), i2, str8);
                    throw i2;
                } catch (Throwable th2) {
                    eVar.a(str2, th3Var, j, null, str8, str7);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    @Override // o.th3
    public String getName() {
        th3 th3Var = this.c;
        if (th3Var != null) {
            return th3Var.getName();
        }
        return "";
    }

    public final int j(String str, String str2) {
        Pair pair = (Pair) this.h.get(str);
        if (!TextUtils.isEmpty(str2) && pair != null) {
            if (!TextUtils.equals(str2, (CharSequence) pair.first)) {
                pair = new Pair(str2, Integer.valueOf(((Integer) pair.second).intValue() + 1));
            }
        } else {
            pair = new Pair(str2, 1);
        }
        this.h.put(str, pair);
        return ((Integer) pair.second).intValue();
    }

    public final synchronized th3 k() {
        th3 th3Var = this.c;
        if (th3Var != null) {
            return th3Var;
        }
        w();
        try {
            wait();
        } catch (InterruptedException unused) {
        }
        if (this.c == null) {
            this.c = s();
        }
        return this.c;
    }

    public final File l() {
        PluginId pluginId = PluginId.VIDEO_SEARCH_ENGINE;
        String o2 = ny5.o(pluginId);
        if (TextUtils.isEmpty(o2)) {
            return null;
        }
        return ny5.n(pluginId.getName(), o2);
    }

    @Override // o.th3
    public SearchResult listChannel(String str, String str2) {
        th3 th3Var;
        if (!z35.B(PhoenixApplication.y())) {
            return null;
        }
        String str3 = "";
        e eVar = new e();
        eVar.b();
        int j = j("listChannel", str2);
        try {
            th3 k = k();
            try {
                SearchResult listChannel = k.listChannel(str, str2);
                eVar.a("listChannel:" + str, k, j, listChannel, "", null);
                return listChannel;
            } catch (Throwable th) {
                th = th;
                th3Var = k;
                try {
                    SearchException i2 = i(th, !TextUtils.isEmpty(str2));
                    t(i2);
                    this.e.d("fake.query", "channels", "fake.listTitle", "id: " + str + ", nextOffset: " + str2, i2.getError(), i2.getMessage(), Log.getStackTraceString(i2), getName(), i2.getErrorJson(), i2);
                    str3 = yw6.c(Log.getStackTraceString(u18.c(i2)));
                    throw i2;
                } catch (Throwable th2) {
                    eVar.a("listChannel:" + str, th3Var, j, null, str3, null);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            th3Var = null;
        }
    }

    @Override // o.th3
    public SearchResult listPlaylist(String str, String str2) {
        th3 th3Var;
        if (!z35.B(PhoenixApplication.y())) {
            return null;
        }
        String str3 = "";
        e eVar = new e();
        eVar.b();
        int j = j("listPlaylist", str2);
        try {
            th3 k = k();
            try {
                SearchResult listPlaylist = k.listPlaylist(str, str2);
                eVar.a("listPlaylist:" + str, k, j, listPlaylist, "", null);
                return listPlaylist;
            } catch (Throwable th) {
                th = th;
                th3Var = k;
                try {
                    SearchException i2 = i(th, !TextUtils.isEmpty(str2));
                    t(i2);
                    this.e.d("fake.query", "playlists", "fake.listTitle", "id: " + str + ", nextOffset: " + str2, i2.getError(), i2.getMessage(), Log.getStackTraceString(i2), getName(), i2.getErrorJson(), i2);
                    str3 = yw6.c(Log.getStackTraceString(u18.c(i2)));
                    throw i2;
                } catch (Throwable th2) {
                    eVar.a("listPlaylist:" + str, th3Var, j, null, str3, null);
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            th3Var = null;
        }
    }

    public final /* synthetic */ void p(RxBus.d dVar) {
        if (this.c != null) {
            x(true);
        }
    }

    public final th3 r() {
        File l = l();
        if (l != null && l.exists()) {
            l.setReadOnly();
            File parentFile = l.getParentFile();
            File file = new File(parentFile, "dex");
            File file2 = new File(parentFile, "lib");
            file.mkdirs();
            file2.mkdirs();
            DexClassLoader dexClassLoader = new DexClassLoader(l.getAbsolutePath(), file.getAbsolutePath(), file2.getAbsolutePath(), ClassLoader.getSystemClassLoader());
            ProductionEnv.d(PubnativeRequest.Parameters.TEST, "try to load apkFile: " + l);
            sb9 sb9Var = new sb9();
            sb9Var.a(this.a, dexClassLoader);
            ProductionEnv.d(PubnativeRequest.Parameters.TEST, "load plugin finished: " + l);
            vw5.a(dexClassLoader);
            ProductionEnv.d("search", "start using client engine in plugin");
            return qb9.b(this.b, sb9Var);
        }
        return null;
    }

    public final th3 s() {
        ProductionEnv.d("search", "start using builtin client engine");
        return qb9.b(this.b, new ta9(this.a));
    }

    public final synchronized void u(th3 th3Var, Throwable th) {
        if (th3Var != null) {
            try {
                this.c = th3Var;
            } catch (Throwable th2) {
                throw th2;
            }
        }
        this.d = null;
        notifyAll();
    }

    public final void v() {
        RxBus.d().c(1109).C(new pu2() { // from class: o.oq8
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean o2;
                o2 = com.snaptube.search.b.o((RxBus.d) obj);
                return o2;
            }
        }).g(RxBus.g).s0(new w3() { // from class: o.pq8
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.search.b.this.p((RxBus.d) obj);
            }
        }, new w3() { // from class: o.qq8
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.logException("RxjavaExecuteException", (Throwable) obj);
            }
        });
    }

    public synchronized void w() {
        x(false);
    }

    public synchronized void x(boolean z) {
        if (this.c != null && !z) {
            return;
        }
        if (this.d != null) {
            return;
        }
        this.d = rx.c.K(this.g).x0(pu6.d()).w(new c()).I0(3L, TimeUnit.SECONDS).s0(new a(), new C0453b());
    }
}
