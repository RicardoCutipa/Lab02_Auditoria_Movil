package o;

import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import com.wandoujia.base.config.GlobalConfig;
import io.intercom.android.sdk.metrics.MetricTracker;
import o.jf2;
import o.ne8;
import retrofit2.Retrofit;
import retrofit2.adapter.rxjava.RxJavaCallAdapterFactory;
import retrofit2.converter.gson.GsonConverterFactory;
/* loaded from: classes4.dex */
public final class md9 {
    public static final md9 a = new md9();
    public static ee5 b;
    public static jf2.a c;
    public static boolean d;
    public static mg2 e;
    public static mf2 f;
    public static ua3 g;

    public static final void f(ee5 ee5Var, jf2.a aVar, ua3 ua3Var) {
        cr3.f(ee5Var, "okHttpClient");
        cr3.f(aVar, "activityComponentBuilder");
        cr3.f(ua3Var, "paramsProvider");
        if (d) {
            return;
        }
        d = true;
        b = ee5Var;
        md9 md9Var = a;
        md9Var.i(aVar);
        md9Var.l(ua3Var);
        Retrofit.Builder baseUrl = new Retrofit.Builder().client(ee5Var).baseUrl("https://aquila-space.zendesk.com");
        rx.d dVar = q18.c;
        Object create = baseUrl.addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(dVar)).addConverterFactory(ne8.a.b(ne8.b, null, 1, null)).build().create(mg2.class);
        cr3.e(create, "Builder()\n      .client(…adApiService::class.java)");
        md9Var.k((mg2) create);
        Object create2 = new Retrofit.Builder().client(ee5Var).baseUrl(md9Var.b()).addCallAdapterFactory(RxJavaCallAdapterFactory.createWithScheduler(dVar)).addConverterFactory(GsonConverterFactory.create()).build().create(mf2.class);
        cr3.e(create2, "Builder()\n      .client(…ckApiService::class.java)");
        md9Var.j((mf2) create2);
    }

    public static final boolean g() {
        return d;
    }

    public final jf2.a a() {
        jf2.a aVar = c;
        if (aVar != null) {
            return aVar;
        }
        cr3.w("activityComponentBuilder");
        return null;
    }

    public final String b() {
        if (h()) {
            return "https://api.thejeu.com";
        }
        return "https://staging.api.snappea.com";
    }

    public final mf2 c() {
        mf2 mf2Var = f;
        if (mf2Var != null) {
            return mf2Var;
        }
        cr3.w("feedbackApiService");
        return null;
    }

    public final mg2 d() {
        mg2 mg2Var = e;
        if (mg2Var != null) {
            return mg2Var;
        }
        cr3.w("feedbackUploadApiService");
        return null;
    }

    public final ua3 e() {
        ua3 ua3Var = g;
        if (ua3Var != null) {
            return ua3Var;
        }
        cr3.w("paramsProvider");
        return null;
    }

    public final boolean h() {
        return TextUtils.equals(CustomTabsCallback.ONLINE_EXTRAS_KEY, GlobalConfig.getAppContext().getSharedPreferences(fk5.a, 0).getString(MetricTracker.Place.API, CustomTabsCallback.ONLINE_EXTRAS_KEY));
    }

    public final void i(jf2.a aVar) {
        cr3.f(aVar, "<set-?>");
        c = aVar;
    }

    public final void j(mf2 mf2Var) {
        cr3.f(mf2Var, "<set-?>");
        f = mf2Var;
    }

    public final void k(mg2 mg2Var) {
        cr3.f(mg2Var, "<set-?>");
        e = mg2Var;
    }

    public final void l(ua3 ua3Var) {
        cr3.f(ua3Var, "<set-?>");
        g = ua3Var;
    }
}
