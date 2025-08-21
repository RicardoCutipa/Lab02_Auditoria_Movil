package com.snaptube.player_guide;

import android.content.Context;
import com.snaptube.player_guide.IPlayerGuideConfig;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import java.util.HashMap;
import java.util.Map;
import o.ii0;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class i {
    public static JSONObject a(Context context) {
        JSONObject jSONObject = new JSONObject();
        IPlayerGuideConfig.Key key = IPlayerGuideConfig.Key.ENABLED;
        Boolean bool = Boolean.TRUE;
        c.f(jSONObject, key, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.PLAYER_GUIDE_TYPE, 1);
        c.f(jSONObject, IPlayerGuideConfig.Key.CTA, c(context, R.string.install));
        c.f(jSONObject, IPlayerGuideConfig.Key.TITLE, c(context, R.string.player_guide_larkplayer_default_title));
        c.f(jSONObject, IPlayerGuideConfig.Key.SUBTITLE, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.DESCRIPTION, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.WOULD_NOT, c(context, R.string.would_not));
        c.f(jSONObject, IPlayerGuideConfig.Key.HEADER_IMAGE_URL, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.ICON_URL, ii0.c(R.drawable.lark_player_logo));
        c.f(jSONObject, IPlayerGuideConfig.Key.IMAGE_URL, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.INSTALLER, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.AUTO_LAUNCH, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.SEND_NOTIFICATION_WHEN_INSTALLED, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.NOTIFICATION_TITLE, c(context, R.string.player_guide_larkplayer_default_notification_title));
        c.f(jSONObject, IPlayerGuideConfig.Key.NOTIFICATION_BODY, c(context, R.string.player_guide_larkplayer_default_notification_body));
        c.f(jSONObject, IPlayerGuideConfig.Key.NOTIFICATION_URL, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.DOWNLOAD_URL, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.WEB_URL, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.APP_IDENTITY, "larkplayer");
        c.f(jSONObject, IPlayerGuideConfig.Key.APP_ICON_URL, ii0.c(R.drawable.lark_player_logo));
        c.f(jSONObject, IPlayerGuideConfig.Key.PACKAGE_NAME, "com.dywx.larkplayer");
        c.f(jSONObject, IPlayerGuideConfig.Key.FILTERED_PACKAGE_NAMES, null);
        c.f(jSONObject, IPlayerGuideConfig.Key.APP_NAME, c(context, R.string.player_guide_larkplayer_app_name));
        c.f(jSONObject, IPlayerGuideConfig.Key.MIN_SDK, 16);
        c.f(jSONObject, IPlayerGuideConfig.Key.ARCH, "armeabi|armeabi-v7a|armeabi-v7a-hard");
        c.f(jSONObject, IPlayerGuideConfig.Key.SUPPORT_MEDIA_TYPE, "audio|video");
        c.f(jSONObject, IPlayerGuideConfig.Key.IS_DEVELOPED_BY_US, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.LOG_EXPOSURE, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.LOG_CLICK, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.SET_AS_DEFAULT_PLAYER, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.SHOW_GUIDE_ACTIVITY, bool);
        IPlayerGuideConfig.Key key2 = IPlayerGuideConfig.Key.HIDE_GUIDE_ACTIVITY_AFTER_CLICK_CTA;
        Boolean bool2 = Boolean.FALSE;
        c.f(jSONObject, key2, bool2);
        c.f(jSONObject, IPlayerGuideConfig.Key.EXECUTE_CTA_AFTER_START_GUIDE_ACTIVITY, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.ACTIONS_AFTER_INSTALLED, 3);
        c.f(jSONObject, IPlayerGuideConfig.Key.REGISTER_INSTALL_RECEIVER, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.LAUNCH_IF_INSTALLED, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.LOG_INSTALLED, bool);
        c.f(jSONObject, IPlayerGuideConfig.Key.GUIDE_IF_SET_DEFAULT_PLAYER, bool2);
        c.f(jSONObject, IPlayerGuideConfig.Key.PLAY_AFTER_INSTALLED, bool2);
        c.f(jSONObject, IPlayerGuideConfig.Key.AUTO_JUMP_TO_GP, bool2);
        c.f(jSONObject, IPlayerGuideConfig.Key.POPUP_INSTALL_TIPS_OVERLAY_GP, bool2);
        c.f(jSONObject, IPlayerGuideConfig.Key.EXECUTE_SEMI_MANDATORY_GUIDE_COUNT, 3);
        c.f(jSONObject, IPlayerGuideConfig.Key.GUIDE_ACTIVITY_STYLE, 0);
        c.f(jSONObject, IPlayerGuideConfig.Key.ACTIVITY_LABEL, c(context, R.string.title_lark_player_guide));
        c.f(jSONObject, IPlayerGuideConfig.Key.INSTALL_REFERRER_TIMEOUT_DAYS, 7);
        c.f(jSONObject, IPlayerGuideConfig.Key.INSTALL_VIDEO_INFO_TIMEOUT_MINS, 10);
        return jSONObject;
    }

    public static Map b(Context context) {
        Integer valueOf = Integer.valueOf((int) R.string.play_now);
        Integer valueOf2 = Integer.valueOf((int) R.string.fit_for_full_screen_perfectly);
        Integer valueOf3 = Integer.valueOf((int) R.string.guide_play_trial_play_the_song);
        Integer valueOf4 = Integer.valueOf((int) R.drawable.guide_larkplayer_logo);
        Object[] objArr = {PlayerGuideAdPos.AD_POS_VIDEO_FULL_SCREEN, valueOf, valueOf2, valueOf2, valueOf3, valueOf4, null, null};
        Integer valueOf5 = Integer.valueOf((int) R.string.apply_now);
        Integer valueOf6 = Integer.valueOf((int) R.string.switch_speed_for_preview);
        Object[] objArr2 = {PlayerGuideAdPos.AD_POS_VIDEO_PLAYBACK_SPEED, valueOf5, valueOf6, valueOf6, valueOf3, valueOf4, null, null};
        Integer valueOf7 = Integer.valueOf((int) R.string.cool_lyrics_for_free);
        Object[] objArr3 = {PlayerGuideAdPos.AD_POS_AUDIO_FULL_SCREEN_LYRIC, valueOf, valueOf7, valueOf7, valueOf3, valueOf4, null, null};
        Integer valueOf8 = Integer.valueOf((int) R.string.player_audio_popup_list_title);
        Integer valueOf9 = Integer.valueOf((int) R.string.guide_play_list_sub_title);
        Object[] objArr4 = {PlayerGuideAdPos.AD_POS_MUSIC_DETAIL_CONTINUE_PLAY, valueOf, valueOf8, valueOf9, valueOf3, valueOf4, null, null};
        Integer valueOf10 = Integer.valueOf((int) R.string.play_as_audio);
        Integer valueOf11 = Integer.valueOf((int) R.string.playing_as_audio_for_preview);
        Object[] objArr5 = {PlayerGuideAdPos.AD_POS_VIDEO_PLAY_AS_AUDIO, valueOf10, valueOf11, valueOf11, valueOf3, valueOf4, null, null};
        Object[] objArr6 = {PlayerGuideAdPos.AD_POS_VIDEO_DETAIL_CONTINUE_PLAY, valueOf, valueOf8, valueOf9, Integer.valueOf((int) R.string.guide_play_trial_play_the_video), valueOf4, null, null};
        Integer valueOf12 = Integer.valueOf((int) R.string.cta_try);
        Integer valueOf13 = Integer.valueOf((int) R.string.player_audio_popup_lyrics_title);
        Object[][] objArr7 = {objArr, objArr2, objArr3, objArr4, objArr5, objArr6, new Object[]{PlayerGuideAdPos.AD_POS_BATCH_DOWNLOAD_REWARD, valueOf12, valueOf13, valueOf13, valueOf3, valueOf4, null, null}, new Object[]{PlayerGuideAdPos.AD_POS_START_DOWNLOAD_INTERSTITIAL, valueOf12, valueOf13, valueOf13, valueOf3, valueOf4, null, null}, new Object[]{PlayerGuideAdPos.AD_POS_DOWNLOAD_OUTSIDE_REWARD, valueOf12, valueOf13, valueOf13, valueOf3, valueOf4, null, null}, new Object[]{PlayerGuideAdPos.AD_POS_LOCAL_PLAY_AUDIO_GP, valueOf12, valueOf13, valueOf13, valueOf3, valueOf4, null, null}, new Object[]{PlayerGuideAdPos.AD_POS_LOCAL_PLAY_VIDEO_GP, valueOf12, valueOf13, valueOf13, valueOf3, valueOf4, null, null}, new Object[]{PlayerGuideAdPos.AD_POS_MUSIC_BAR_NEXT, valueOf12, valueOf13, valueOf13, valueOf3, valueOf4, null, null}};
        HashMap hashMap = new HashMap(12);
        for (int i = 0; i < 12; i++) {
            Object[] objArr8 = objArr7[i];
            PlayerGuideAdPos playerGuideAdPos = (PlayerGuideAdPos) objArr8[0];
            JSONObject a = a(context);
            c.e(context, a, playerGuideAdPos, ((Integer) objArr8[1]).intValue(), ((Integer) objArr8[2]).intValue(), ((Integer) objArr8[3]).intValue(), ((Integer) objArr8[4]).intValue(), (Integer) objArr8[5], objArr8[6], (Integer) objArr8[7]);
            hashMap.put(playerGuideAdPos, a);
        }
        return hashMap;
    }

    public static String c(Context context, int i) {
        try {
            return context.getResources().getString(i);
        } catch (IndexOutOfBoundsException e) {
            ProductionEnv.throwExceptForDebugging("HistoryException", e);
            return null;
        }
    }
}
