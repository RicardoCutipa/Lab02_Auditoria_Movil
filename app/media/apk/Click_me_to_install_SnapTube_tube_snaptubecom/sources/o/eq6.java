package o;

import android.net.Uri;
import android.os.Bundle;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.VideoPlaybackActivity;
import com.snaptube.premium.files.FilesFragment;
import com.snaptube.premium.files.downloading.DownloadingTaskFragment;
import com.snaptube.premium.fragment.youtube.YtbUserFragment;
import com.snaptube.premium.home.SearchTabHomeFragment;
import com.snaptube.premium.home.SearchTabNavigationFragment;
import com.snaptube.premium.myfiles.FilesTabNavigationFragment;
import com.snaptube.premium.navigator.UnknownUrlException;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.search.HotQueryFragment;
import com.snaptube.premium.search.MixedSearchResultFragment;
import com.snaptube.premium.search.local.LocalSearchFragment;
import com.snaptube.premium.settings.ContentLocationFragment;
import com.snaptube.premium.settings.DownloadSettingFragment;
import com.snaptube.premium.settings.LanguageListFragment;
import com.snaptube.premium.settings.NotificationSettingFragment;
import com.snaptube.premium.settings.RegionLanguageSettingFragment;
import com.snaptube.premium.settings.SettingTabNavigationFragment;
import com.snaptube.premium.settings.SettingsHomeFragment;
import com.snaptube.premium.settings.ThemeDayNightSettingFragment;
import com.snaptube.premium.shorts.ShortsPlayFragment;
import com.snaptube.premium.subscription.SubscriptionListFragment;
import com.snaptube.premium.user.fragment.MeYouTubeLibraryFragment;
import com.snaptube.premium.whatsapp.WhatsAppDownloadFragment;
import com.snaptube.premium.youtube.PlaylistVideoFragment;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class eq6 implements rf3 {
    public final e88 a = new e88(R.anim.activity_open_enter, R.anim.activity_open_exit, R.anim.activity_close_enter, R.anim.activity_close_exit);
    public final e88 b = new e88(R.anim.activity_open_enter, R.anim.activity_open_exit, R.anim.activity_close_enter_slow, R.anim.activity_close_exit_slow);
    public final e88 c = new e88(R.anim.activity_open_enter, 0, 0, 0);

    @Override // o.rf3
    public dm6 a(String str, Bundle bundle) {
        dm6 dm6Var;
        cr3.f(str, "url");
        if (bundle == null) {
            bundle = new Bundle();
        }
        Bundle bundle2 = bundle;
        Uri parse = Uri.parse(str);
        cr3.e(parse, "parse(this)");
        String path = parse.getPath();
        if (path != null) {
            switch (path.hashCode()) {
                case -2137739839:
                    if (path.equals("/setting_theme_day_night")) {
                        bundle2.putInt("fragment_id", R.id.setting_theme_day_night);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, ThemeDayNightSettingFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -2053678009:
                    if (path.equals("/videos")) {
                        bundle2.putInt("fragment_id", R.id.path_videos);
                        return new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, PlaylistVideoFragment.class, bundle2, null, this.b);
                    }
                    break;
                case -1145229499:
                    if (path.equals("/setting_region_language")) {
                        bundle2.putInt("fragment_id", R.id.setting_region_language);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, RegionLanguageSettingFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -930760407:
                    if (path.equals("/setting_notification")) {
                        bundle2.putInt("fragment_id", R.id.setting_notification);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, NotificationSettingFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -917256250:
                    if (path.equals("/setting_download")) {
                        bundle2.putInt("fragment_id", R.id.setting_download);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, DownloadSettingFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -683366007:
                    if (path.equals("/search_mixed_result")) {
                        bundle2.putInt("fragment_id", R.id.search_mixed_result);
                        return new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, MixedSearchResultFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -668915859:
                    if (path.equals("/shorts_play")) {
                        bundle2.putInt("fragment_id", R.id.shorts_play);
                        dm6Var = new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, ShortsPlayFragment.class, bundle2, null, new e88(R.anim.nav_bottom_enter, 0, 0, R.anim.nav_top_exit, 6, null));
                        return dm6Var;
                    }
                    break;
                case -473693017:
                    if (path.equals("/setting_language_list")) {
                        bundle2.putInt("fragment_id", R.id.setting_language_list);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, LanguageListFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -448660541:
                    if (path.equals("/search_local")) {
                        bundle2.putInt("fragment_id", R.id.search_local);
                        return new dm6(ExploreActivity.class, FilesTabNavigationFragment.class, LocalSearchFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -388545763:
                    if (path.equals("/setting_home")) {
                        bundle2.putInt("fragment_id", R.id.setting_tab_home);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, SettingsHomeFragment.class, bundle2, null, this.a);
                    }
                    break;
                case -175335961:
                    if (path.equals("/video_play")) {
                        return new dm6(VideoPlaybackActivity.class, null, null, bundle2, null, null, 38, null);
                    }
                    break;
                case -170771303:
                    if (path.equals("/setting_account_profile")) {
                        bundle2.putInt("fragment_id", R.id.setting_account_profile);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, MeYouTubeLibraryFragment.class, bundle2, null, this.a);
                    }
                    break;
                case 179692154:
                    if (path.equals("/setting_youtube_history")) {
                        bundle2.putInt("fragment_id", R.id.setting_youtube_history);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, PlaylistVideoFragment.class, bundle2, null, this.a);
                    }
                    break;
                case 192854086:
                    if (path.equals("/whatsapp_download")) {
                        bundle2.putInt("fragment_id", R.id.whatsapp_download);
                        return new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, WhatsAppDownloadFragment.class, bundle2, null, this.a);
                    }
                    break;
                case 802135840:
                    if (path.equals("/search_video_play")) {
                        bundle2.putInt("fragment_id", R.id.search_video_play);
                        e88 e88Var = this.a;
                        if (bundle2.getBoolean("key_from_pip")) {
                            e88Var = new e88(R.anim.fragment_alpha_open_enter, R.anim.fragment_alpha_close_exit, R.anim.fragment_alpha_open_enter, R.anim.fragment_alpha_close_exit);
                        }
                        return new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, VideoPlaybackFragment.class, bundle2, null, e88Var);
                    }
                    break;
                case 1158063777:
                    if (path.equals("/search_sub_channel_list")) {
                        bundle2.putInt("fragment_id", R.id.sub_list);
                        return new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, SubscriptionListFragment.class, bundle2, null, this.a);
                    }
                    break;
                case 1186202891:
                    if (path.equals("/search_ytb_user")) {
                        bundle2.putInt("fragment_id", R.id.search_ytb_user);
                        return new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, YtbUserFragment.class, bundle2, null, this.b);
                    }
                    break;
                case 1232334215:
                    if (path.equals("/search_home")) {
                        bundle2.putInt("fragment_id", R.id.search_tab_home);
                        return new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, SearchTabHomeFragment.class, bundle2, null, this.a);
                    }
                    break;
                case 1290499577:
                    if (path.equals("/setting_content_location")) {
                        bundle2.putInt("fragment_id", R.id.setting_content_location);
                        return new dm6(ExploreActivity.class, SettingTabNavigationFragment.class, ContentLocationFragment.class, bundle2, null, this.a);
                    }
                    break;
                case 1741951662:
                    if (path.equals("/search_hot_query")) {
                        bundle2.putInt("fragment_id", R.id.search_hot_query);
                        dm6Var = new dm6(ExploreActivity.class, SearchTabNavigationFragment.class, HotQueryFragment.class, bundle2, null, new e88(R.anim.nav_bottom_enter, 0, 0, R.anim.nav_top_exit, 6, null));
                        return dm6Var;
                    }
                    break;
                case 1770899387:
                    if (path.equals("/play_home")) {
                        bundle2.putInt("fragment_id", R.id.files_tab_home);
                        return new dm6(ExploreActivity.class, FilesTabNavigationFragment.class, FilesFragment.class, bundle2, null, this.a);
                    }
                    break;
                case 2079605827:
                    if (path.equals("/files_downloading")) {
                        bundle2.putInt("fragment_id", R.id.files_downloading);
                        return new dm6(ExploreActivity.class, FilesTabNavigationFragment.class, DownloadingTaskFragment.class, bundle2, null, this.c);
                    }
                    break;
            }
        }
        ProductionEnv.throwExceptForDebugging("NavigatorException", new UnknownUrlException(str));
        return null;
    }
}
