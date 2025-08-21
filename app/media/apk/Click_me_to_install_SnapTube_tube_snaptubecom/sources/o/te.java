package o;

import android.content.Context;
import com.snaptube.ad.mediation.repository.AdRepositoryServiceImpl;
import com.snaptube.ad.mediation.request.AdRequestServiceImpl;
import com.snaptube.ad.preload.AdResourceService;
import com.snaptube.ads.mraid.download.IDownloadDelegate;
import com.snaptube.premium.app.task.PlayableApkDownloadDelegate;
import dagger.Lazy;
import dagger.Provides;
import java.util.ArrayList;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import net.pubnative.mediation.dragger.PubnativeMediationDelegate;
import o.b8;
/* loaded from: classes4.dex */
public class te {
    public final Context a;

    public te(Context context) {
        this.a = context;
    }

    @Provides
    @Singleton
    public o7 a() {
        return new o7(this.a);
    }

    @Provides
    @Singleton
    public qa c() {
        return new ra();
    }

    @Provides
    @Singleton
    public tb d() {
        return new AdRepositoryServiceImpl();
    }

    @Provides
    @Singleton
    public wb e() {
        return new AdRequestServiceImpl();
    }

    @Provides
    @Singleton
    public ae f() {
        return new zd();
    }

    public final List g() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new b8.a("ads_default_config").c("cache_flag", "all").a());
        return arrayList;
    }

    @Provides
    @Singleton
    public j83 h() {
        return new AdResourceService(this.a);
    }

    @Provides
    @Singleton
    public IDownloadDelegate i() {
        return new PlayableApkDownloadDelegate();
    }

    @Provides
    @Singleton
    public zc3 j() {
        a15 a15Var = new a15(this.a);
        a15Var.b(g());
        return a15Var;
    }

    @Provides
    @Singleton
    public o96 k(@Named("app") Lazy<ee5> lazy) {
        return new o96(this.a, "7ea75bf2a9aedf2f86ae351283c1910cf273643bbf7bc1d9bc490c4f6e5bd0f5", lazy);
    }

    @Provides
    @Singleton
    public PubnativeMediationDelegate l() {
        return new da6();
    }

    @Provides
    @Singleton
    public i83 b(zc3 zc3Var) {
        return zc3Var;
    }
}
