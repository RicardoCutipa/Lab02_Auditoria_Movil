package com.snaptube.dataadapter.model;
/* loaded from: classes3.dex */
public final class Settings {
    private final SettingOption<String> country;
    private final SettingOption<String> language;
    private final SettingOption<Boolean> safetyMode;

    /* loaded from: classes3.dex */
    public static class SettingsBuilder {
        private SettingOption<String> country;
        private SettingOption<String> language;
        private SettingOption<Boolean> safetyMode;

        public Settings build() {
            return new Settings(this.safetyMode, this.language, this.country);
        }

        public SettingsBuilder country(SettingOption<String> settingOption) {
            this.country = settingOption;
            return this;
        }

        public SettingsBuilder language(SettingOption<String> settingOption) {
            this.language = settingOption;
            return this;
        }

        public SettingsBuilder safetyMode(SettingOption<Boolean> settingOption) {
            this.safetyMode = settingOption;
            return this;
        }

        public String toString() {
            SettingOption<Boolean> settingOption = this.safetyMode;
            SettingOption<String> settingOption2 = this.language;
            SettingOption<String> settingOption3 = this.country;
            return "Settings.SettingsBuilder(safetyMode=" + settingOption + ", language=" + settingOption2 + ", country=" + settingOption3 + ")";
        }
    }

    public Settings(SettingOption<Boolean> settingOption, SettingOption<String> settingOption2, SettingOption<String> settingOption3) {
        this.safetyMode = settingOption;
        this.language = settingOption2;
        this.country = settingOption3;
    }

    public static SettingsBuilder builder() {
        return new SettingsBuilder();
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Settings)) {
            return false;
        }
        Settings settings = (Settings) obj;
        SettingOption<Boolean> safetyMode = getSafetyMode();
        SettingOption<Boolean> safetyMode2 = settings.getSafetyMode();
        if (safetyMode != null ? !safetyMode.equals(safetyMode2) : safetyMode2 != null) {
            return false;
        }
        SettingOption<String> language = getLanguage();
        SettingOption<String> language2 = settings.getLanguage();
        if (language != null ? !language.equals(language2) : language2 != null) {
            return false;
        }
        SettingOption<String> country = getCountry();
        SettingOption<String> country2 = settings.getCountry();
        if (country != null ? country.equals(country2) : country2 == null) {
            return true;
        }
        return false;
    }

    public SettingOption<String> getCountry() {
        return this.country;
    }

    public SettingOption<String> getLanguage() {
        return this.language;
    }

    public SettingOption<Boolean> getSafetyMode() {
        return this.safetyMode;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        SettingOption<Boolean> safetyMode = getSafetyMode();
        int i = 43;
        if (safetyMode == null) {
            hashCode = 43;
        } else {
            hashCode = safetyMode.hashCode();
        }
        SettingOption<String> language = getLanguage();
        int i2 = (hashCode + 59) * 59;
        if (language == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = language.hashCode();
        }
        int i3 = i2 + hashCode2;
        SettingOption<String> country = getCountry();
        int i4 = i3 * 59;
        if (country != null) {
            i = country.hashCode();
        }
        return i4 + i;
    }

    public String toString() {
        SettingOption<Boolean> safetyMode = getSafetyMode();
        SettingOption<String> language = getLanguage();
        SettingOption<String> country = getCountry();
        return "Settings(safetyMode=" + safetyMode + ", language=" + language + ", country=" + country + ")";
    }
}
