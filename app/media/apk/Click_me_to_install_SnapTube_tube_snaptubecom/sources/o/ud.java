package o;

import android.content.Context;
import android.content.SharedPreferences;
import com.wandoujia.base.config.GlobalConfig;
import javax.inject.Inject;
import net.pubnative.mediation.request.model.PubnativeAdModel;
/* loaded from: classes3.dex */
public class ud {
    @Inject
    o83 a;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ String a;

        public a(String str) {
            this.a = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            ud.this.a.b(this.a);
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void e(ud udVar);
    }

    /* loaded from: classes3.dex */
    public static class c {
        public static final ud a = new ud();
    }

    public ud() {
        ((b) fb1.a(GlobalConfig.getAppContext())).e(this);
    }

    public static ud b() {
        return c.a;
    }

    public boolean a(String str) {
        Context appContext = GlobalConfig.getAppContext();
        if (appContext == null) {
            return false;
        }
        SharedPreferences sharedPreferences = appContext.getSharedPreferences(PubnativeAdModel.PREF_NAME, 0);
        return sharedPreferences.getBoolean("/" + str + "/image_preload", false);
    }

    public void c(String str, String str2) {
        if (this.a != null && a(str2)) {
            this.a.a(str, str2);
        }
    }

    public void d(String str) {
        if (this.a != null && GlobalConfig.isAdGifPreloadEnabled()) {
            this.a.c(str);
        }
    }

    public void e(String str) {
        if (this.a != null && GlobalConfig.isAdVideoPreloadEnabled()) {
            qc.b().a().execute(new a(str));
        }
    }
}
