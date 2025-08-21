package com.snaptube.mixed_list.data.youtube;

import android.text.TextUtils;
import androidx.annotation.Keep;
import androidx.annotation.Nullable;
import androidx.annotation.UiThread;
import com.snaptube.dataadapter.model.SettingChoice;
import com.snaptube.dataadapter.model.SettingOption;
import com.snaptube.dataadapter.model.Settings;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
import o.e89;
import o.qr7;
import o.v3;
import o.w3;
import o.yh;
@Keep
/* loaded from: classes3.dex */
public class YouTubeSettingCache {
    private static Settings sYoutubeSettings;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Settings settings) {
            YouTubeSettingCache.setSettings(settings);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.errorLog("YouTubeSettingCache", th);
        }
    }

    /* loaded from: classes3.dex */
    public static class c {
        public Object a;
        public boolean b;

        public c(Object obj, boolean z) {
            this.a = obj;
            this.b = z;
        }
    }

    public static int findSettingChoiceSelectPos(List<c> list, int i) {
        if (list != null) {
            int i2 = 0;
            for (c cVar : list) {
                if (cVar != null && cVar.b) {
                    return i2;
                }
                i2++;
            }
            return i;
        }
        return i;
    }

    @UiThread
    public static String getCountry() {
        SettingChoice settingChoice;
        Settings settings = sYoutubeSettings;
        if (settings != null) {
            settingChoice = getSettingYoutubeChoice(settings.getCountry());
        } else {
            settingChoice = null;
        }
        if (settingChoice != null) {
            return settingChoice.getName();
        }
        return "";
    }

    @UiThread
    public static String getCountryCode() {
        SettingOption<String> settingOption;
        Settings settings = sYoutubeSettings;
        if (settings != null) {
            settingOption = settings.getCountry();
        } else {
            settingOption = null;
        }
        if (settingOption != null) {
            return settingOption.getValue();
        }
        return "";
    }

    @UiThread
    public static String getLanguage() {
        SettingChoice settingChoice;
        Settings settings = sYoutubeSettings;
        if (settings != null) {
            settingChoice = getSettingYoutubeChoice(settings.getLanguage());
        } else {
            settingChoice = null;
        }
        if (settingChoice != null) {
            return settingChoice.getName();
        }
        return "";
    }

    @UiThread
    public static String getLanguageCode() {
        SettingOption<String> settingOption;
        Settings settings = sYoutubeSettings;
        if (settings != null) {
            settingOption = settings.getLanguage();
        } else {
            settingOption = null;
        }
        if (settingOption != null) {
            return settingOption.getValue();
        }
        return "";
    }

    private static List<c> getSettingChoiceList(SettingOption<String> settingOption, boolean z) {
        if (settingOption != null && settingOption.getChoices() != null) {
            ArrayList arrayList = new ArrayList(settingOption.getChoices().size());
            String value = settingOption.getValue();
            for (SettingChoice settingChoice : settingOption.getChoices()) {
                boolean z2 = false;
                if (z) {
                    boolean equals = TextUtils.equals(value, settingChoice.getStringValue());
                    z2 = equals;
                    if (equals) {
                        z = false;
                    }
                }
                arrayList.add(new c(settingChoice, z2));
            }
            return arrayList;
        }
        return null;
    }

    @UiThread
    public static List<c> getSettingCountryChoiceList() {
        Settings settings = sYoutubeSettings;
        if (settings != null) {
            return getSettingChoiceList(settings.getCountry(), true);
        }
        return null;
    }

    @UiThread
    public static List<c> getSettingLanguageChoiceList(boolean z) {
        Settings settings = sYoutubeSettings;
        if (settings != null) {
            return getSettingChoiceList(settings.getLanguage(), z);
        }
        return null;
    }

    private static SettingChoice getSettingYoutubeChoice(SettingOption<String> settingOption) {
        List<SettingChoice> list;
        if (settingOption != null) {
            list = settingOption.getChoices();
        } else {
            list = null;
        }
        if (list != null) {
            String value = settingOption.getValue();
            for (SettingChoice settingChoice : list) {
                if (settingChoice != null && TextUtils.equals(value, settingChoice.getStringValue())) {
                    return settingChoice;
                }
            }
        }
        return null;
    }

    @UiThread
    public static Settings getSettings() {
        return sYoutubeSettings;
    }

    @UiThread
    public static boolean isCacheEmpty() {
        if (sYoutubeSettings == null) {
            return true;
        }
        return false;
    }

    @UiThread
    public static boolean isSafetyModeOn() {
        SettingOption<Boolean> settingOption;
        Settings settings = sYoutubeSettings;
        if (settings != null) {
            settingOption = settings.getSafetyMode();
        } else {
            settingOption = null;
        }
        if (settingOption != null) {
            return settingOption.getValue().booleanValue();
        }
        return false;
    }

    @Nullable
    @UiThread
    public static qr7 requestYoutubeSetting(e89 e89Var, v3 v3Var, v3 v3Var2, w3 w3Var) {
        rx.c b2;
        if (e89Var == null || (b2 = e89Var.b()) == null) {
            return null;
        }
        return b2.W(yh.c()).x(v3Var).u(v3Var2).v(w3Var).s0(new a(), new b());
    }

    @UiThread
    public static void setSettings(Settings settings) {
        sYoutubeSettings = settings;
    }
}
