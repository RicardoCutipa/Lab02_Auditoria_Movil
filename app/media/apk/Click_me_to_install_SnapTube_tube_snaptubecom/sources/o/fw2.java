package o;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.text.TextUtils;
import android.view.View;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1AdModel;
import com.snaptube.ads.selfbuild.request.model.api.SnaptubeAPIV1DataModel;
import com.snaptube.ads.selfbuild.request.model.api.Strategy;
import com.snaptube.util.ProductionEnv;
import javax.inject.Inject;
import net.pubnative.URLDriller;
import net.pubnative.library.utils.SystemUtils;
/* loaded from: classes3.dex */
public class fw2 implements URLDriller.Listener {
    public SnaptubeAPIV1AdModel a;
    public String b;
    public String c;
    public Context d;
    public View e;
    public Strategy f;
    public Handler g;
    public n54 h = new n54();
    @Inject
    ae i;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            Context applicationContext = fw2.this.d.getApplicationContext();
            ve7.e(applicationContext, "start download " + fw2.this.f(), 0).f();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            fw2.this.h.d();
        }
    }

    /* loaded from: classes3.dex */
    public class c implements Runnable {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                h27.m(fw2.this.d, this.a);
            } catch (Exception unused) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface d {
        void f(fw2 fw2Var);
    }

    public fw2(SnaptubeAPIV1AdModel snaptubeAPIV1AdModel, View view) {
        this.a = snaptubeAPIV1AdModel;
        this.b = snaptubeAPIV1AdModel.link;
        Strategy strategy = snaptubeAPIV1AdModel.getStrategy();
        this.f = strategy;
        if (strategy != null) {
            this.c = strategy.downloadUrl;
        }
        this.e = view;
        this.d = view.getContext();
        this.h.f(view);
        this.g = new Handler(this.d.getMainLooper());
        ((d) fb1.a(this.d.getApplicationContext())).f(this);
    }

    public void c() {
        if (!TextUtils.isEmpty(this.b) && !TextUtils.isEmpty(this.c)) {
            this.h.g();
            sg7 sg7Var = new sg7();
            View view = this.e;
            if (view != null) {
                sg7Var.setUserAgent(SystemUtils.getWebViewUserAgent(view.getContext()));
            }
            sg7Var.setListener(this);
            sg7Var.drill(this.b);
        }
    }

    public final void d(String str) {
        String str2;
        Strategy strategy = this.f;
        if (strategy == null) {
            str2 = null;
        } else {
            str2 = strategy.installer;
        }
        if (this.i.installDownloadedApk(str)) {
            return;
        }
        this.i.insertAdApkDownloadTask(str, this.c, e(), str2);
        q54.b(this.d).d(la4.a("log.apk.start.download", str));
        this.g.post(new a());
    }

    public String e() {
        SnaptubeAPIV1DataModel asset = this.a.getAsset("icon");
        if (asset != null) {
            return asset.getURL();
        }
        return null;
    }

    public String f() {
        SnaptubeAPIV1DataModel asset = this.a.getAsset("title");
        if (asset != null) {
            return asset.getText();
        }
        return null;
    }

    public void g(String str) {
        this.g.post(new b());
        try {
            Uri parse = Uri.parse(str);
            String packageName = this.a.getPackageName();
            if (TextUtils.isEmpty(packageName)) {
                packageName = parse.getQueryParameter("id");
            }
            String queryParameter = parse.getQueryParameter("referrer");
            if (!TextUtils.isEmpty(packageName)) {
                if (!TextUtils.isEmpty(queryParameter)) {
                    me6.c(this.d, packageName, queryParameter);
                }
                d(packageName);
                if (!this.f.launchGP) {
                    return;
                }
            }
            this.g.post(new c(str));
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("IllegalCharactersUrlException", new Exception(str, e));
        }
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerFail(String str, Exception exc) {
        g(str);
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerFinish(String str) {
        g(str);
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerRedirect(String str) {
    }

    @Override // net.pubnative.URLDriller.Listener
    public void onURLDrillerStart(String str) {
    }
}
