package o;

import android.content.Context;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.account.UserScope;
import com.snaptube.dataadapter.IYouTubeDataAdapter;
import com.snaptube.dataadapter.plugin.YouTubePlugin;
import com.snaptube.dataadapter.plugin.login.IYTWebViewSignInPlugin;
import com.snaptube.util.ProductionEnv;
import dagger.Provides;
import java.io.File;
import java.lang.reflect.Proxy;
import java.security.NoSuchAlgorithmException;
import javax.inject.Named;
import o.ee5;
import o.hy;
import o.oe5;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
import retrofit2.converter.wire.WireConverterFactory;
/* loaded from: classes3.dex */
public abstract class bh8 implements hy.a {
    public final Context a;
    public final String b;
    public ee5 c;
    public k35 d;

    public bh8(Context context, String str) {
        this.a = context;
        this.b = str;
    }

    public static String k(ih3 ih3Var) {
        t69 f = ih3Var.f();
        if (f != null) {
            String f2 = f.f();
            try {
                return ng4.e(f2);
            } catch (NoSuchAlgorithmException e) {
                ProductionEnv.throwExceptForDebugging(e);
                return f2;
            }
        }
        return null;
    }

    @Override // o.hy.a
    public final void a(di6 di6Var) {
        k35 k35Var;
        if (this.c == null || (k35Var = this.d) == null || !k35Var.isConnected()) {
            return;
        }
        FirebasePerfOkHttpClient.enqueue(this.c.a(di6Var), oe5.b.a);
    }

    @Provides
    @UserScope
    public dl b(@Named("user") ee5 ee5Var) {
        return (dl) new Retrofit.Builder().client(ee5Var).baseUrl(g()).addConverterFactory(n51.a(i())).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).build().create(dl.class);
    }

    @Provides
    @UserScope
    public r51 c() {
        return new r51(new com.snaptube.mixed_list.dagger.a(this.a));
    }

    @Provides
    @UserScope
    public wc3 d(@Named("user") ee5 ee5Var) {
        return q(ee5Var);
    }

    @Provides
    @UserScope
    public bj2 e() {
        return p();
    }

    public String g() {
        return "https://api.thejeu.com/adapter/v1/";
    }

    public String h() {
        return "https://api.thejeu.com/";
    }

    public Context i() {
        return this.a;
    }

    public String j() {
        return "https://plugins.thejeu.com";
    }

    @Provides
    @UserScope
    public n34 l() {
        return new fq4();
    }

    @Provides
    @UserScope
    public p34 m(@Named("user") ee5 ee5Var, dl dlVar, n34 n34Var, ih3 ih3Var, IYouTubeDataAdapter iYouTubeDataAdapter, l66 l66Var) {
        return new q34(r(ee5Var, dlVar, n34Var, ih3Var, iYouTubeDataAdapter, l66Var), o(n34Var));
    }

    @Provides
    @UserScope
    @Named("user")
    public ee5 n(ih3 ih3Var, k35 k35Var, r51 r51Var) {
        this.d = k35Var;
        File cacheDir = this.a.getCacheDir();
        ee5 c = s(new ee5.a().h(com.snaptube.base.http.a.a()).d(new ef0(new File(new File(cacheDir, "u_" + this.b), "okhttp"), 20971520L)).g(r51Var), ih3Var, k35Var).c();
        this.c = c;
        return c;
    }

    public abstract p34 o(n34 n34Var);

    public abstract bj2 p();

    public abstract wc3 q(ee5 ee5Var);

    public abstract p34 r(ee5 ee5Var, dl dlVar, n34 n34Var, ih3 ih3Var, IYouTubeDataAdapter iYouTubeDataAdapter, l66 l66Var);

    public ee5.a s(ee5.a aVar, ih3 ih3Var, k35 k35Var) {
        aVar.a(new pu4()).a(new el6()).a(new hf0(k35Var)).a(new hy(this));
        return aVar;
    }

    @Provides
    @UserScope
    public tw5 t(@Named("user") ee5 ee5Var) {
        return (tw5) new Retrofit.Builder().client(ee5Var).baseUrl(j()).addConverterFactory(WireConverterFactory.create()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).build().create(tw5.class);
    }

    @Provides
    @UserScope
    public k66 u(@Named("user") ee5 ee5Var) {
        return (k66) new Retrofit.Builder().client(ee5Var).baseUrl(h()).addConverterFactory(WireConverterFactory.create()).addConverterFactory(GsonConverterFactory.create()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).build().create(k66.class);
    }

    @Provides
    @UserScope
    public e89 v(IYouTubeDataAdapter iYouTubeDataAdapter) {
        return new e89(iYouTubeDataAdapter);
    }

    @Provides
    @UserScope
    public IYouTubeDataAdapter w(n99 n99Var) {
        return (IYouTubeDataAdapter) Proxy.newProxyInstance(IYouTubeDataAdapter.class.getClassLoader(), new Class[]{IYouTubeDataAdapter.class}, n99Var);
    }

    @Provides
    @UserScope
    public n99 x(@Named("user") ee5 ee5Var, ih3 ih3Var) {
        String k = k(ih3Var);
        return n99.l((IYouTubeDataAdapter) YouTubePlugin.create(ee5Var, k), k);
    }

    @Provides
    @UserScope
    public w79 y() {
        return w79.l(YouTubePlugin.createWebViewSignInPlugin());
    }

    @Provides
    @UserScope
    public IYTWebViewSignInPlugin z(w79 w79Var) {
        return (IYTWebViewSignInPlugin) Proxy.newProxyInstance(IYTWebViewSignInPlugin.class.getClassLoader(), new Class[]{IYTWebViewSignInPlugin.class}, w79Var);
    }

    @Provides
    @UserScope
    public gm6 f(wc3 wc3Var) {
        return wc3Var;
    }
}
