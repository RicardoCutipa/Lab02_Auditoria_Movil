package o;

import android.app.Application;
import com.google.android.exoplayer2.upstream.cache.Cache;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.dataadapter.youtube.UserAgents;
import com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.ads.AdGuideNativeController;
import com.snaptube.premium.app.AppGenericDatabase;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.reyclerbin.DeleteRecordDataSourceImpl;
import com.snaptube.premium.reyclerbin.db.AppDatabase;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import dagger.Provides;
import java.io.File;
import javax.inject.Named;
import javax.inject.Singleton;
import net.pubnative.mediation.utils.WaterfallPlugin;
import o.di6;
import o.f89;
import o.iq3;
import o.lf;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
/* loaded from: classes4.dex */
public class vp {
    public final Application a;

    /* loaded from: classes4.dex */
    public class a implements iq3 {
        public a() {
        }

        @Override // o.iq3
        public gk6 intercept(iq3.a aVar) {
            di6 request = aVar.request();
            di6.a i = request.i();
            i.t(ci6.b(request.k()));
            return aVar.a(i.b());
        }
    }

    public vp(Application application) {
        this.a = (Application) application.getApplicationContext();
    }

    @Provides
    @Singleton
    public ff3 A() {
        return ma6.g();
    }

    @Provides
    @Singleton
    public ho6 B(@Named("app") ee5 ee5Var) {
        return (ho6) new Retrofit.Builder().client(ee5Var).baseUrl(bk.a()).addConverterFactory(GsonConverterFactory.create()).build().create(ho6.class);
    }

    @Provides
    @Singleton
    public vf3 C() {
        return new xv6();
    }

    @Provides
    @Singleton
    public zf3 D() {
        return bo6.P();
    }

    @Provides
    @Singleton
    public d87 E(@Named("app") ee5 ee5Var) {
        return (d87) new Retrofit.Builder().client(ee5Var).baseUrl(bk.a()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).addConverterFactory(GsonConverterFactory.create()).build().create(d87.class);
    }

    @Provides
    @Singleton
    public gg3 F() {
        return new SnapTubeLogger();
    }

    @Provides
    @Singleton
    public TaskMessageCenter G() {
        return new TaskMessageCenter();
    }

    @Provides
    @Singleton
    public ph3 H() {
        return new eq8();
    }

    @Provides
    @Singleton
    public er8 I() {
        return new fr8(this.a, PluginId.SITE_EXTRACTOR.getName());
    }

    @Provides
    @Singleton
    public VideoDetailCardViewHolder.j J(@Named("app") ee5 ee5Var) {
        return (VideoDetailCardViewHolder.j) new Retrofit.Builder().client(ee5Var).baseUrl("https://www.googleapis.com/").addConverterFactory(GsonConverterFactory.create()).build().create(VideoDetailCardViewHolder.j.class);
    }

    @Provides
    @Singleton
    public v4 a(@Named("app") ee5 ee5Var) {
        return (v4) new Retrofit.Builder().client(ee5Var).baseUrl(bk.a()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).addConverterFactory(GsonConverterFactory.create()).build().create(v4.class);
    }

    @Provides
    @Singleton
    public o83 b() {
        return new q7(PhoenixApplication.y());
    }

    @Provides
    @Singleton
    public com.snaptube.premium.ads.a c(n83 n83Var, zc3 zc3Var, tb tbVar) {
        return new com.snaptube.premium.ads.a(d(), zc3Var, tbVar);
    }

    @Provides
    @Singleton
    public n83 d() {
        return PhoenixApplication.B().x();
    }

    @Provides
    @Singleton
    public bl e(@Named("app") ee5 ee5Var) {
        return (bl) new Retrofit.Builder().client(ee5Var).baseUrl(bk.a()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).addConverterFactory(GsonConverterFactory.create()).build().create(bl.class);
    }

    @Provides
    @Singleton
    public AppDatabase f() {
        return AppDatabase.o(this.a);
    }

    @Provides
    @Singleton
    public AppGenericDatabase g() {
        return AppGenericDatabase.o(this.a);
    }

    @Provides
    @Singleton
    public a00 h() {
        return new lf.a(this.a).a();
    }

    @Provides
    @Singleton
    public p00 i(AppGenericDatabase appGenericDatabase) {
        return appGenericDatabase.n();
    }

    @Provides
    @Singleton
    public h93 j() {
        return new bb0(this.a);
    }

    @Provides
    @Singleton
    public com.google.android.exoplayer2.upstream.cache.a k(@Named("video") ee5 ee5Var, Cache cache, a00 a00Var) {
        r78 ef1Var;
        if (a00Var instanceof r78) {
            ef1Var = (r78) a00Var;
        } else {
            ef1Var = new ef1();
        }
        return new com.google.android.exoplayer2.upstream.cache.a(cache, new f89.a(new ge5(ee5Var, UserAgents.DESKTOP, ef1Var)), 2);
    }

    @Provides
    @Singleton
    public yg0 l(@Named("app") ee5 ee5Var) {
        return (yg0) new Retrofit.Builder().client(ee5Var).baseUrl(bk.a()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).addConverterFactory(GsonConverterFactory.create()).build().create(yg0.class);
    }

    @Provides
    @Singleton
    public hk1 m(AppDatabase appDatabase) {
        return new DeleteRecordDataSourceImpl(appDatabase.p());
    }

    @Provides
    @Singleton
    public Cache n() {
        return new com.google.android.exoplayer2.upstream.cache.e(new File(di2.K(this.a), "exo_cache"), new com.google.android.exoplayer2.upstream.cache.d(104857600L));
    }

    @Provides
    @Singleton
    public bb3 o() {
        return new cd();
    }

    @Provides
    @Singleton
    public u54 p() {
        return new u54() { // from class: o.up
            @Override // o.u54
            public final String a(String str) {
                return TaskInfoDBUtils.H0(str);
            }
        };
    }

    @Provides
    @Singleton
    public lc3 q() {
        return new ul4(this.a);
    }

    @Provides
    @Singleton
    public WaterfallPlugin.NetworkHandler r() {
        return AdGuideNativeController.a.e();
    }

    @Provides
    @Singleton
    public k65 s() {
        return new k65();
    }

    @Provides
    @Singleton
    public od3 t() {
        return new ye2();
    }

    @Provides
    @Singleton
    public cn5 u(@Named("app") ee5 ee5Var, k35 k35Var) {
        return (cn5) new Retrofit.Builder().client(ee5Var.y().a(new a()).c()).baseUrl(bk.c()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(q18.c)).addConverterFactory(GsonConverterFactory.create()).build().create(cn5.class);
    }

    @Provides
    @Singleton
    public WaterfallPlugin.PlacementHandler v() {
        return AdGuideNativeController.a.g();
    }

    @Provides
    @Singleton
    public IPlayerGuide w() {
        return new com.snaptube.player_guide.f(this.a);
    }

    @Provides
    @Singleton
    public uu5 x() {
        return new uu5(this.a);
    }

    @Provides
    @Singleton
    @Named("YouTubePlayer")
    public pe3 y() {
        return new zu5(this.a);
    }

    @Provides
    @Singleton
    public we3 z() {
        return com.snaptube.videoPlayer.preload.a.r();
    }
}
