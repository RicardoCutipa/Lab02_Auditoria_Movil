package o;

import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.io.IOException;
import javax.inject.Inject;
import javax.inject.Named;
import o.di6;
/* loaded from: classes4.dex */
public class s01 extends k0 {
    public static String d;
    @Inject
    @Named(MBridgeConstans.DYNAMIC_VIEW_WX_APP)
    ee5 b;
    public volatile boolean c = false;

    /* loaded from: classes4.dex */
    public class a implements kg0 {

        /* renamed from: o.s01$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class C0562a implements w3 {
            public C0562a() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(gk6 gk6Var) {
                s01.this.q(gk6Var.a().source());
                s01.this.o();
                s01.this.c = false;
            }
        }

        /* loaded from: classes4.dex */
        public class b implements w3 {
            public b() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(Throwable th) {
                ProductionEnv.logException("WriteHostResponseException", new IllegalStateException("Write ad hosts to local failed " + th));
            }
        }

        public a() {
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            ProductionEnv.logException("RequestHostFailedException", new RuntimeException("request ad hosts failed", iOException));
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            if (gk6Var.f() != 200) {
                ProductionEnv.logException("RequestHostResponseException", new IllegalStateException("request ad hosts failed, response code: " + gk6Var.f()));
            } else if ((gk6Var.c() != null && di2.v(s01.h())) || gk6Var.a() == null) {
            } else {
                rx.c.O(gk6Var).W(pu6.d()).s0(new C0562a(), new b());
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public static n7 a = new s01();
    }

    /* loaded from: classes4.dex */
    public interface c {
        void F(s01 s01Var);
    }

    public s01() {
        ((c) fb1.a(GlobalConfig.getAppContext())).F(this);
    }

    public static /* bridge */ /* synthetic */ String h() {
        return j();
    }

    public static String i() {
        File[] externalFilesDirs;
        for (File file : ContextCompat.getExternalFilesDirs(GlobalConfig.getAppContext(), null)) {
            if (file != null && di2.d(file.getAbsoluteFile())) {
                return file.getAbsolutePath();
            }
        }
        return null;
    }

    public static String j() {
        if (m()) {
            d = i();
            if (m()) {
                return GlobalConfig.getAppContext().getFilesDir() + "/.ad_block_host.txt";
            }
        }
        return d + "/.ad_block_host.txt";
    }

    public static n7 k() {
        return b.a;
    }

    public static String l() {
        String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.ad_blocker_url", null);
        if (TextUtils.isEmpty(string)) {
            return "https://static.snaptube.in/ad-config/hosts.txt";
        }
        return string;
    }

    public static boolean m() {
        if (!TextUtils.isEmpty(d) && di2.v(d)) {
            return false;
        }
        return true;
    }

    @Override // o.k0
    public void c() {
        ((c) fb1.a(GlobalConfig.getAppContext())).F(this);
        if (n()) {
            o();
        }
        p();
    }

    @Override // o.k0
    public void d() {
        if (!this.c && !n()) {
            p();
        }
    }

    public final boolean n() {
        return di2.v(j());
    }

    public final void o() {
        try {
            ud0 d2 = se5.d(se5.k(new File(j())));
            while (true) {
                String readUtf8Line = d2.readUtf8Line();
                if (readUtf8Line != null) {
                    this.a.add(readUtf8Line);
                } else {
                    d2.close();
                    return;
                }
            }
        } catch (IOException e) {
            ProductionEnv.throwExceptForDebugging(e);
        }
    }

    public final void p() {
        this.c = true;
        FirebasePerfOkHttpClient.enqueue(this.b.y().k(false).c().a(new di6.a().s(l()).b()), new a());
    }

    public final synchronized void q(bi7 bi7Var) {
        try {
            td0 c2 = se5.c(se5.f(new File(j())));
            c2.O(bi7Var);
            c2.flush();
            c2.close();
        } catch (Exception e) {
            di2.s(j());
            ProductionEnv.throwExceptForDebugging(e);
        }
    }
}
