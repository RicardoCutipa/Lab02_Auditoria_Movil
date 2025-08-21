package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.FeaturesSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SessionSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import com.google.firebase.crashlytics.internal.settings.network.AbstractAppSpiCall;
import java.util.Locale;
import org.json.JSONObject;
/* loaded from: classes.dex */
class SettingsV3JsonTransform implements SettingsJsonTransform {
    @Override // com.google.firebase.crashlytics.internal.settings.SettingsJsonTransform
    public SettingsData buildFromJson(CurrentTimeProvider currentTimeProvider, JSONObject jSONObject) {
        String format;
        long currentTimeMillis;
        int optInt = jSONObject.optInt("settings_version", 0);
        int optInt2 = jSONObject.optInt("cache_duration", 3600);
        JSONObject jSONObject2 = jSONObject.getJSONObject("fabric");
        JSONObject jSONObject3 = jSONObject.getJSONObject("app");
        String string = jSONObject3.getString("status");
        boolean equals = AppSettingsData.STATUS_NEW.equals(string);
        String string2 = jSONObject2.getString("bundle_id");
        String string3 = jSONObject2.getString(AbstractAppSpiCall.ORGANIZATION_ID_PARAM);
        if (equals) {
            format = "https://update.crashlytics.com/spi/v1/platforms/android/apps";
        } else {
            format = String.format(Locale.US, "https://update.crashlytics.com/spi/v1/platforms/android/apps/%s", string2);
        }
        String str = format;
        Locale locale = Locale.US;
        AppSettingsData appSettingsData = new AppSettingsData(string, str, String.format(locale, "https://reports.crashlytics.com/spi/v1/platforms/android/apps/%s/reports", string2), String.format(locale, "https://reports.crashlytics.com/sdk-api/v1/platforms/android/apps/%s/minidumps", string2), string2, string3, jSONObject3.optBoolean("update_required", false), jSONObject3.optInt("report_upload_variant", 0), jSONObject3.optInt("native_report_upload_variant", 0));
        SessionSettingsData sessionSettingsData = new SessionSettingsData(8, 4);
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
        JSONObject put2 = put.put("app", new JSONObject().put("status", appSettingsData.status).put("update_required", appSettingsData.updateRequired).put("report_upload_variant", appSettingsData.reportUploadVariant).put("native_report_upload_variant", appSettingsData.nativeReportUploadVariant));
        AppSettingsData appSettingsData2 = settingsData.appData;
        return put2.put("fabric", new JSONObject().put("bundle_id", appSettingsData2.bundleId).put(AbstractAppSpiCall.ORGANIZATION_ID_PARAM, appSettingsData2.organizationId));
    }
}
