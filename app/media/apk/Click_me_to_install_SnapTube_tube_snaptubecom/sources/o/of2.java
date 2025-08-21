package o;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.config.GlobalConfig;
import java.util.Random;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class of2 {
    public boolean a = true;
    public int b = 15;
    public int c = 5;
    public int d = 10000;
    public boolean e = true;
    public int f = 5;
    public int g = 10000;
    public boolean h = true;
    public int i = 15;
    public int j = 10000;
    public boolean k = true;
    public int l = 10000;
    public SharedPreferences.OnSharedPreferenceChangeListener m = new a();

    /* loaded from: classes3.dex */
    public class a implements SharedPreferences.OnSharedPreferenceChangeListener {
        public a() {
        }

        @Override // android.content.SharedPreferences.OnSharedPreferenceChangeListener
        public void onSharedPreferenceChanged(SharedPreferences sharedPreferences, String str) {
            if ("key.feedback_log_config".equals(str)) {
                of2.this.k();
            }
        }
    }

    public of2() {
        p();
        k();
    }

    public boolean b() {
        return f(this.l);
    }

    public boolean c() {
        return f(this.g);
    }

    public boolean d() {
        return f(this.d);
    }

    public boolean e() {
        return f(this.j);
    }

    public boolean f(int i) {
        if (i >= 10000) {
            return true;
        }
        if (i > 0 && new Random().nextInt(10000) <= i) {
            return true;
        }
        return false;
    }

    public int g() {
        return this.f;
    }

    public int h() {
        return this.c;
    }

    public int i() {
        return this.b;
    }

    public int j() {
        return this.i;
    }

    public final void k() {
        String string = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getString("key.feedback_log_config", null);
        if (!TextUtils.isEmpty(string)) {
            try {
                JSONObject jSONObject = new JSONObject(string);
                JSONObject optJSONObject = jSONObject.optJSONObject("extract");
                if (optJSONObject != null) {
                    this.a = optJSONObject.getBoolean("enable");
                    this.d = optJSONObject.getInt("samplePercent");
                    this.b = optJSONObject.getInt("maxTotalLog");
                    this.c = optJSONObject.getInt("maxHostLog");
                }
                JSONObject optJSONObject2 = jSONObject.optJSONObject(NativeAdPresenter.DOWNLOAD);
                if (optJSONObject2 != null) {
                    this.e = optJSONObject2.getBoolean("enable");
                    this.g = optJSONObject2.getInt("samplePercent");
                    this.f = optJSONObject2.getInt("maxTotalLog");
                }
                JSONObject optJSONObject3 = jSONObject.optJSONObject("play");
                if (optJSONObject3 != null) {
                    this.h = optJSONObject3.getBoolean("enable");
                    this.j = optJSONObject3.getInt("samplePercent");
                    this.i = optJSONObject3.getInt("maxTotalLog");
                }
                JSONObject optJSONObject4 = jSONObject.optJSONObject("common");
                if (optJSONObject4 != null) {
                    this.k = optJSONObject4.getBoolean("enable");
                    this.l = optJSONObject4.getInt("samplePercent");
                }
            } catch (JSONException e) {
                e.printStackTrace();
            }
        }
    }

    public boolean l() {
        return this.k;
    }

    public boolean m() {
        return this.e;
    }

    public boolean n() {
        return this.a;
    }

    public boolean o() {
        return this.h;
    }

    public void p() {
        GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).registerOnSharedPreferenceChangeListener(this.m);
    }
}
