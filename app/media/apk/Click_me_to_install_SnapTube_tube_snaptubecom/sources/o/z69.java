package o;

import android.net.Uri;
import android.text.TextUtils;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.nio.charset.Charset;
import o.di6;
/* loaded from: classes3.dex */
public class z69 {

    /* loaded from: classes3.dex */
    public class a implements kg0 {

        /* renamed from: o.z69$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C0582a implements w3 {
            public C0582a() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(gk6 gk6Var) {
                z69.h(gk6Var.a().source());
            }
        }

        /* loaded from: classes3.dex */
        public class b implements w3 {
            public b() {
            }

            @Override // o.w3
            /* renamed from: a */
            public void call(Throwable th) {
                ProductionEnv.logException("WriteYoutubeResponseException", new IllegalStateException("Write youtube html player to local failed", th));
            }
        }

        @Override // o.kg0
        public void onFailure(ig0 ig0Var, IOException iOException) {
            ProductionEnv.logException("RequestYoutubeFailedException", new RuntimeException("request youtube player html failed", iOException));
        }

        @Override // o.kg0
        public void onResponse(ig0 ig0Var, gk6 gk6Var) {
            if (gk6Var.f() != 200) {
                ProductionEnv.logException("RequestYoutubeResponseException", new IllegalStateException("request youtube player html failed, response code: " + gk6Var.f()));
            } else if (gk6Var.c() != null && di2.v(z69.a())) {
            } else {
                rx.c.O(gk6Var).W(pu6.d()).s0(new C0582a(), new b());
            }
        }
    }

    public static /* synthetic */ String a() {
        return e();
    }

    public static synchronized String c() {
        synchronized (z69.class) {
            File file = new File(e());
            if (file.exists()) {
                try {
                    return f(new FileInputStream(file));
                } catch (IOException e) {
                    ProductionEnv.throwExceptForDebugging(e);
                }
            }
            return "";
        }
    }

    public static String d() {
        String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString(GlobalConfig.KEY_YOUTUBE_PLAYER_VERSION, null);
        if (TextUtils.isEmpty(string)) {
            return hq6.f();
        }
        return Uri.parse(hq6.f()).buildUpon().appendQueryParameter("version", string).toString();
    }

    public static String e() {
        return GlobalConfig.getAppContext().getFilesDir() + "/.YouTubePlayer.html";
    }

    public static String f(InputStream inputStream) {
        try {
            return se5.d(se5.l(inputStream)).readString(Charset.forName("UTF-8"));
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            return "";
        } finally {
            jd3.b(inputStream);
        }
    }

    public static void g(ee5 ee5Var) {
        FirebasePerfOkHttpClient.enqueue(ee5Var.y().k(false).c().a(new di6.a().s(d()).b()), new a());
    }

    public static synchronized void h(bi7 bi7Var) {
        synchronized (z69.class) {
            try {
                td0 c = se5.c(se5.f(new File(e())));
                c.O(bi7Var);
                c.flush();
                c.close();
            } catch (Exception e) {
                di2.s(e());
                ProductionEnv.throwExceptForDebugging(e);
            }
        }
    }
}
