package com.google.firebase.crashlytics.internal.settings;

import com.google.firebase.crashlytics.internal.settings.model.AppSettingsData;
import com.google.firebase.crashlytics.internal.settings.model.Settings;
import s1.h;
/* loaded from: classes.dex */
public interface SettingsDataProvider {
    h<AppSettingsData> getAppSettings();

    Settings getSettings();
}
