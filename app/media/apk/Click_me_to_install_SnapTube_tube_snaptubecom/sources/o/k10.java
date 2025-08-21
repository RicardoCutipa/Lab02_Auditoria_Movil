package o;

import android.content.Context;
import com.mbridge.msdk.MBridgeConstans;
import dagger.Provides;
import java.io.File;
import javax.inject.Named;
import javax.inject.Singleton;
import o.ee5;
/* loaded from: classes3.dex */
public abstract class k10 {
    public final Context a;

    public k10(Context context) {
        this.a = context;
    }

    @Provides
    @Singleton
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    public ee5 a(k35 k35Var) {
        return j(new ee5.a().h(com.snaptube.base.http.a.a()).d(new ef0(new File(this.a.getCacheDir(), "app_okhttp"), 20971520L)), k35Var).c();
    }

    @Provides
    @Singleton
    @Named("cache")
    public ee5 b(k35 k35Var) {
        return i(new ee5.a().h(com.snaptube.base.http.a.a()).d(new ef0(new File(this.a.getCacheDir(), "app_okhttp"), 20971520L)), k35Var).c();
    }

    @Provides
    @Singleton
    public r93 c() {
        return e();
    }

    @Provides
    @Singleton
    public h61 d() {
        return new h61("common");
    }

    public abstract r93 e();

    public Context f() {
        return this.a;
    }

    @Provides
    @Singleton
    public k35 g() {
        return h();
    }

    public abstract k35 h();

    @Provides
    @Singleton
    @Named("video")
    public ee5 k(k35 k35Var) {
        return j(new ee5.a().h(com.snaptube.base.http.a.a()).d(new ef0(new File(this.a.getCacheDir(), "video_okhttp"), 20971520L)), k35Var).c();
    }

    public ee5.a i(ee5.a aVar, k35 k35Var) {
        return aVar;
    }

    public ee5.a j(ee5.a aVar, k35 k35Var) {
        return aVar;
    }
}
