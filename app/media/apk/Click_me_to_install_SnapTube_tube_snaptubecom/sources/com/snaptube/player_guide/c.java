package com.snaptube.player_guide;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.util.DisplayMetrics;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.premium.NavigationManager;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import net.pubnative.mediation.adapter.model.SnaptubeNativeAdModel;
import o.ii0;
import o.rz3;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public final class c {
    public static final String a = "c";
    public static final String[][] b = {new String[]{"choose_player_audio", "choose_player_audio"}, new String[]{"choose_player_video", "choose_player_video"}, new String[]{"my_files_download", "my_files_download"}, new String[]{"my_files_video", "my_files_video"}, new String[]{"my_files_music", "my_files_music"}, new String[]{"actionbar", "actionbar"}, new String[]{"choose_format_external", "download_popup_external"}, new String[]{"choose_format", "download_popup"}, new String[]{"adpos_music_detail_continue_play", "audio_switch_song"}, new String[]{"adpos_music_detail_lyrics", "audio_fulllyric"}, new String[]{"adpos_video_detail_continue_play", "video_switch_song"}, new String[]{"adpos_video_detail_full_screen", "video_fullscreen"}, new String[]{"adpos_video_detail_listen_play", "video_play_as_audio"}, new String[]{"adpos_video_detail_speed_play", "video_speed_play"}, new String[]{"start_download_interstitial", "start_download_interstitial"}, new String[]{"download_outside_reward", "download_outside_reward"}, new String[]{"batch_download_reward", "batch_download_reward"}};
    public static boolean c = false;

    public static String a(PlayerGuideAdPos playerGuideAdPos) {
        return NavigationManager.l(c(playerGuideAdPos), SnaptubeNativeAdModel.NETWORK_NAME, playerGuideAdPos.getName(), "{version}", "{random_id}{install_days}");
    }

    public static void b(Context context, Map map, Map map2) {
        Map b2 = i.b(context);
        for (PlayerGuideAdPos playerGuideAdPos : PlayerGuideAdPos.values()) {
            HashMap hashMap = new HashMap(2);
            JSONObject jSONObject = (JSONObject) b2.get(playerGuideAdPos);
            if (jSONObject != null) {
                hashMap.put("larkplayer", jSONObject);
            }
            if (!hashMap.isEmpty() && map != null) {
                map.put(playerGuideAdPos, hashMap);
            }
        }
        for (PlayerGuideAdPos playerGuideAdPos2 : PlayerGuideAdPos.values()) {
            map2.put(playerGuideAdPos2, "larkplayer");
        }
    }

    public static String c(PlayerGuideAdPos playerGuideAdPos) {
        String name;
        String[][] strArr;
        if (playerGuideAdPos == null) {
            name = "";
        } else {
            name = playerGuideAdPos.getName();
        }
        if (TextUtils.isEmpty(name)) {
            return "";
        }
        for (String[] strArr2 : b) {
            if (name.contains(strArr2[0])) {
                return strArr2[1];
            }
        }
        return name;
    }

    public static String d(Context context, int i) {
        if (!c) {
            h(context);
            c = true;
        }
        String c2 = i.c(context, i);
        String str = a;
        ProductionEnv.debugLog(str, "text = " + c2);
        return c2;
    }

    public static JSONObject e(Context context, JSONObject jSONObject, PlayerGuideAdPos playerGuideAdPos, int i, int i2, int i3, int i4, Integer num, Object obj, Integer num2) {
        String c2;
        String a2;
        if (context != null && context.getResources() != null) {
            f(jSONObject, IPlayerGuideConfig.Key.CTA, d(context, i));
            f(jSONObject, IPlayerGuideConfig.Key.TITLE, d(context, i2));
            f(jSONObject, IPlayerGuideConfig.Key.SUBTITLE, d(context, i3));
            f(jSONObject, IPlayerGuideConfig.Key.DESCRIPTION, d(context, i4));
        }
        f(jSONObject, IPlayerGuideConfig.Key.GP_REFERRER, a(playerGuideAdPos));
        IPlayerGuideConfig.Key key = IPlayerGuideConfig.Key.ICON_URL;
        String str = null;
        if (num == null) {
            c2 = null;
        } else {
            c2 = ii0.c(num.intValue());
        }
        f(jSONObject, key, c2);
        IPlayerGuideConfig.Key key2 = IPlayerGuideConfig.Key.IMAGE_URL;
        if (obj == null) {
            a2 = null;
        } else {
            a2 = ii0.a(obj);
        }
        f(jSONObject, key2, a2);
        IPlayerGuideConfig.Key key3 = IPlayerGuideConfig.Key.HEADER_IMAGE_URL;
        if (num2 != null) {
            str = ii0.c(num2.intValue());
        }
        f(jSONObject, key3, str);
        return jSONObject;
    }

    public static JSONObject f(JSONObject jSONObject, IPlayerGuideConfig.Key key, Object obj) {
        return g(jSONObject, key.getName(), obj);
    }

    public static JSONObject g(JSONObject jSONObject, String str, Object obj) {
        try {
            jSONObject.put(str, obj);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
        return jSONObject;
    }

    public static void h(Context context) {
        Resources resources = context.getApplicationContext().getResources();
        Configuration configuration = resources.getConfiguration();
        Locale b2 = rz3.b(rz3.a());
        if (b2.equals(configuration.locale)) {
            return;
        }
        configuration.locale = b2;
        DisplayMetrics displayMetrics = resources.getDisplayMetrics();
        try {
            resources.updateConfiguration(configuration, displayMetrics);
        } catch (Throwable th) {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("updateLanguage failed config: " + configuration + " displayMetrics:" + displayMetrics, th));
        }
    }
}
