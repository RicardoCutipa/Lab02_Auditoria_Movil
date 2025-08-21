package com.snaptube.dataadapter.plugin.cache;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import androidx.browser.customtabs.CustomTabsCallback;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import io.intercom.android.sdk.metrics.MetricTracker;
import java.io.File;
import java.io.IOException;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import o.di6;
import o.ee5;
import o.ef0;
import o.gk6;
import o.gy5;
import o.ig0;
import o.kg0;
import o.nx5;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class PluginOnlineResourceManager {
    private static final String BASE_URL_ONLINE = "https://api.thejeu.com/onlineConfig/";
    private static final String BASE_URL_STAGING = "http://staging.api.snaptube.app/onlineConfig/";
    private static final String CACHE_DIR = "app_okhttp";
    private static final long CACHE_SIZE = 20971520;
    private static final String KEY_CONFIG = "config";
    private static final String KEY_CONTENT_UPDATE_TIME = "content_update_time";
    private static final String KEY_ENABLE_REWRITE_LOCATIONS = "key.enable_rewrite_locations";
    private static final String KEY_LOCATION = "location";
    private static final String KEY_NAME = "name";
    private static final String KEY_REWRITE = "rewrite";
    private static final String KEY_URLS = "urls";
    private static final String KEY_VALUE = "value";
    private static final String KEY_VERSION = "_version";
    private static final String KEY_WEBVIEW_URL_REWRITE = "key.webview_url_rewrites";
    private static final String PREF_SITES_REPLACE_RULES = "pref.sites_replace_rules";
    @SuppressLint({"StaticFieldLeak"})
    private static final PluginOnlineResourceManager instance = new PluginOnlineResourceManager(nx5.a());
    private final Map<String, String> caches = new ConcurrentHashMap();
    private final Context context;
    private String[][] prefConfigs;

    private PluginOnlineResourceManager(Context context) {
        String str;
        Context applicationContext = context.getApplicationContext();
        this.context = applicationContext;
        if (isOnlineApi(applicationContext)) {
            str = BASE_URL_ONLINE;
        } else {
            str = BASE_URL_STAGING;
        }
        this.prefConfigs = new String[][]{new String[]{PREF_SITES_REPLACE_RULES, str + "android_extractor_site_replacement_rules.json"}};
    }

    public static PluginOnlineResourceManager getInstance() {
        return instance;
    }

    private ef0 getOkHttpCache() {
        return new ef0(new File(this.context.getCacheDir(), CACHE_DIR), CACHE_SIZE);
    }

    private boolean isOnlineApi(Context context) {
        return TextUtils.equals(CustomTabsCallback.ONLINE_EXTRAS_KEY, context.getSharedPreferences(nx5.a, 0).getString(MetricTracker.Place.API, CustomTabsCallback.ONLINE_EXTRAS_KEY));
    }

    private void parseRewriteUrls(SharedPreferences.Editor editor, JSONObject jSONObject) {
        try {
            JSONArray jSONArray = jSONObject.getJSONArray(KEY_URLS);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                editor.putString(jSONObject2.getString("location"), jSONObject2.getString(KEY_REWRITE));
            }
        } catch (JSONException e) {
            gy5.b(e);
        }
    }

    private void updatePreference(ee5 ee5Var, final String str, String str2) {
        FirebasePerfOkHttpClient.enqueue(ee5Var.a(new di6.a().s(str2).b()), new kg0() { // from class: com.snaptube.dataadapter.plugin.cache.PluginOnlineResourceManager.1
            @Override // o.kg0
            public void onResponse(ig0 ig0Var, gk6 gk6Var) throws IOException {
                if (gk6Var.f() == 200 && gk6Var.a() != null) {
                    try {
                        PluginOnlineResourceManager.this.updatePreference(str, new JSONObject(gk6Var.a().string()));
                    } catch (JSONException e) {
                        gy5.b(new RuntimeException(e));
                    }
                }
            }

            @Override // o.kg0
            public void onFailure(ig0 ig0Var, IOException iOException) {
            }
        });
    }

    public boolean enableRewriteLocations() {
        return this.context.getSharedPreferences(PREF_SITES_REPLACE_RULES, 0).getBoolean(KEY_ENABLE_REWRITE_LOCATIONS, true);
    }

    public Map<String, String> getAllRewriteLocations() {
        if (this.caches.size() > 0) {
            return this.caches;
        }
        Map<String, ?> all = this.context.getSharedPreferences(PREF_SITES_REPLACE_RULES, 0).getAll();
        all.remove(KEY_VERSION);
        all.remove(KEY_CONTENT_UPDATE_TIME);
        all.remove(KEY_ENABLE_REWRITE_LOCATIONS);
        try {
            this.caches.putAll(all);
        } catch (Exception e) {
            gy5.b(e);
        }
        return this.caches;
    }

    public void updateOnlinePreferences() {
        String[][] strArr;
        ee5 c = new ee5.a().d(getOkHttpCache()).a(new CommonParamInterceptor(nx5.a())).c();
        for (String[] strArr2 : this.prefConfigs) {
            updatePreference(c, strArr2[0], strArr2[1]);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void updatePreference(String str, JSONObject jSONObject) {
        try {
            SharedPreferences sharedPreferences = this.context.getSharedPreferences(str, 0);
            String string = jSONObject.getString(KEY_VERSION);
            if (TextUtils.equals(string, sharedPreferences.getString(KEY_VERSION, "_old_version"))) {
                return;
            }
            SharedPreferences.Editor clear = sharedPreferences.edit().clear();
            Object opt = jSONObject.opt(KEY_ENABLE_REWRITE_LOCATIONS);
            if (opt != null && (opt instanceof Boolean)) {
                clear.putBoolean(KEY_ENABLE_REWRITE_LOCATIONS, ((Boolean) opt).booleanValue()).apply();
            }
            JSONArray jSONArray = jSONObject.getJSONArray(KEY_CONFIG);
            for (int i = 0; i < jSONArray.length(); i++) {
                JSONObject jSONObject2 = jSONArray.getJSONObject(i);
                String string2 = jSONObject2.getString("name");
                Object obj = jSONObject2.get("value");
                if ((obj instanceof JSONObject) && TextUtils.equals(string2, KEY_WEBVIEW_URL_REWRITE)) {
                    parseRewriteUrls(clear, (JSONObject) obj);
                }
            }
            clear.putString(KEY_VERSION, string);
            clear.apply();
            clear.putLong(KEY_CONTENT_UPDATE_TIME, System.currentTimeMillis());
            clear.apply();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
