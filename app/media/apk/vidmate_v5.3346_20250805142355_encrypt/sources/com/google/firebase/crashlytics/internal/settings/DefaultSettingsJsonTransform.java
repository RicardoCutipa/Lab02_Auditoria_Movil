package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.FeaturesSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SessionSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONObject;
/* loaded from: classes.dex */
class DefaultSettingsJsonTransform implements SettingsJsonTransform {
    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public SettingsData buildFromJson(CurrentTimeProvider currentTimeProvider, JSONObject jSONObject) {
        long currentTimeMillis;
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        JSONObject jSONObject2 = jSONObject.getJSONObject("app");
        AppSettingsData appSettingsData = new AppSettingsData(jSONObject2.getString("status"), jSONObject2.getString("url"), jSONObject2.getString("reports_url"), jSONObject2.getString("ndk_reports_url"), jSONObject2.optBoolean("update_required", false));
        SessionSettingsData sessionSettingsData = new SessionSettingsData(jSONObject.getJSONObject("session").optInt("max_custom_exception_events", 8), 4);
        FeaturesSettingsData featuresSettingsData = new FeaturesSettingsData(jSONObject.getJSONObject("features").optBoolean("collect_reports", true));
        long j6 = optInt2;
        if (jSONObject.has("expires_at")) {
            currentTimeMillis = jSONObject.optLong("expires_at");
        } else {
            currentTimeMillis = (j6 * 1000) + currentTimeProvider.getCurrentTimeMillis();
        }
        return new SettingsData(currentTimeMillis, appSettingsData, sessionSettingsData, featuresSettingsData, optInt, optInt2);
    }

    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public JSONObject toJson(SettingsData settingsData) {
        JSONObject put = new JSONObject().put("expires_at", settingsData.expiresAtMillis).put("cache_duration", settingsData.cacheDuration).put("settings_version", settingsData.settingsVersion).put("features", new JSONObject().put("collect_reports", settingsData.featuresData.collectReports));
        AppSettingsData appSettingsData = settingsData.appData;
        JSONObject put2 = put.put("app", new JSONObject().put("status", appSettingsData.status).put("url", appSettingsData.url).put("reports_url", appSettingsData.reportsUrl).put("ndk_reports_url", appSettingsData.ndkReportsUrl).put("update_required", appSettingsData.updateRequired));
        SessionSettingsData sessionSettingsData = settingsData.sessionData;
        return put2.put("session", new JSONObject().put("max_custom_exception_events", sessionSettingsData.maxCustomExceptionEvents).put("max_complete_sessions_count", sessionSettingsData.maxCompleteSessionsCount));
    }
}
