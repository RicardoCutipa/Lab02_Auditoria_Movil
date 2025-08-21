package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.common.CurrentTimeProvider;
import com.google.firebase.crashlytics.internal.common.SystemCurrentTimeProvider;
import com.google.firebase.crashlytics.internal.settings.model.SettingsData;
import org.json.JSONObject;
/* loaded from: classes.dex */
public class SettingsJsonParser {

    /* renamed from: a  reason: collision with root package name */
    public final CurrentTimeProvider f973a;

    public SettingsJsonParser(SystemCurrentTimeProvider systemCurrentTimeProvider) {
        this.f973a = systemCurrentTimeProvider;
    }

    public SettingsData parseSettingsJson(JSONObject jSONObject) {
        SettingsJsonTransform settingsV3JsonTransform;
        if (jSONObject.getInt("settings_version") != 3) {
            settingsV3JsonTransform = new DefaultSettingsJsonTransform();
        } else {
            settingsV3JsonTransform = new SettingsV3JsonTransform();
        }
        return settingsV3JsonTransform.buildFromJson(this.f973a, jSONObject);
    }
}
