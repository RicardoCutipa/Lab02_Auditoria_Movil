package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.phoenix.extensions.PagerSlidingTabStrip;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.exoplayer.impl.VideoDetailInfo;
import com.snaptube.mixed_list.fragment.AlbumsFragment;
import com.snaptube.mixed_list.fragment.ChannelsFragment;
import com.snaptube.mixed_list.util.IntentDecoder;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.CommonMixedListActivity;
import com.snaptube.premium.activity.CommonMultiTabActivity;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.MultiSelectActivity;
import com.snaptube.premium.activity.ZendeskPushActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.fragment.GCSWebViewWrapperFragment;
import com.snaptube.premium.fragment.PlayableListFragment;
import com.snaptube.premium.fragment.StaggeredDiscoveryFragment;
import com.snaptube.premium.fragment.YouTubeSearchFragment;
import com.snaptube.premium.fragment.moweb.DefaultWebFragment;
import com.snaptube.premium.fragment.moweb.SearchVideoWebFragment;
import com.snaptube.premium.fragment.moweb.YouTubeHomeWebFragment;
import com.snaptube.premium.fragment.youtube.AdCardInjectFragment;
import com.snaptube.premium.fragment.youtube.YouTubeHomeFragment;
import com.snaptube.premium.fragment.youtube.YtbChannelFeaturedFragment;
import com.snaptube.premium.fragment.youtube.YtbChannelVideosFragment;
import com.snaptube.premium.fragment.youtube.YtbListExpandFragment;
import com.snaptube.premium.home.SearchHomeFragment;
import com.snaptube.premium.hybrid.HybridWebViewActivity;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.mixed_list.view.card.YoutubeHistoryListVideoHeaderCardViewHolder;
import com.snaptube.premium.mixed_list.view.card.YoutubeShortsContentViewHolder;
import com.snaptube.premium.mixed_list.view.card.YtbVideoAnimViewHolder;
import com.snaptube.premium.navigator.LaunchFlag;
import com.snaptube.premium.navigator.STNavigator;
import com.snaptube.premium.onlineaudio.OnlineAudioUtils;
import com.snaptube.premium.push_lib.protocol.PushEntityV1;
import com.snaptube.premium.search.MixedSearchResultFragment;
import com.snaptube.premium.search.SearchConst$SearchType;
import com.snaptube.premium.search.SearchConst$YoutubeContentType;
import com.snaptube.premium.subscription.SubscriptionFragment;
import com.snaptube.premium.viewholder.CollectionAdsVideoContainerViewHolder;
import com.snaptube.premium.webview.common.CommonWebActivity;
import com.snaptube.premium.youtube.PlaylistVideoFragment;
import com.snaptube.search.view.SearchChannelFragment;
import com.snaptube.search.view.SearchPlaylistFragment;
import com.snaptube.search.view.SearchSiteFragment;
import com.snaptube.search.view.SearchVideoFragment;
import com.snaptube.search.view.SearchYoutubeAllFragment;
import com.snaptube.search.view.viewholder.SearchPlayListHeroViewHolder;
import com.snaptube.util.ProductionEnv;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.regex.Pattern;
import o.nh7;
import o.pn0;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class tg1 extends g80 {
    public static final Pattern c = Pattern.compile("/list/creator/[^/]+/snaplists");
    public static final Pattern d = Pattern.compile("/list/creator/[^/]+/videos");
    public final ee5 b;

    public tg1(ee5 ee5Var) {
        this.b = ee5Var;
        try {
            b(Sdk.SDKMetric.SDKMetricType.AD_WILL_CLOSE_VALUE, R.layout.card_speed_dials, kj7.class);
            b(2006, R.layout.card_history_searches, zx6.class);
            b(2007, R.layout.card_hot_searches, y53.class);
            b(AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS, R.layout.card_alert, xf.class);
            b(6, R.layout.card_ad_unit, x7.class);
            b(24, R.layout.card_ad_unit, x7.class);
            b(12, R.layout.card_ad_unit, x7.class);
            b(28, R.layout.card_ad_unit, x7.class);
            b(30, R.layout.card_empty, bw0.class);
            b(29, R.layout.card_ad_carousel_container, y7.class);
            b(9, R.layout.card_search_video, n07.class);
            b(10, R.layout.card_search_playlist_new, yy6.class);
            b(11, R.layout.card_search_channel, ow6.class);
            b(1001, R.layout.card_big_cover_video, km8.class);
            b(2020, R.layout.card_collection, q82.class);
            b(2022, R.layout.card_collection_linear, r82.class);
            b(2021, R.layout.card_unlimited_gird_collection, tz2.class);
            b(1174, R.layout.card_grid_small_video, l89.class);
            b(1204, R.layout.card_video_middle, l89.class);
            b(1178, R.layout.youtube_card_big_cover_video, l89.class);
            b(1184, R.layout.card_youtube_channels_empty, k22.class);
            b(1185, R.layout.card_youtube_history_list_header, YoutubeHistoryListVideoHeaderCardViewHolder.class);
            b(1186, R.layout.card_youtube_history_list_empty, b32.class);
            b(1187, R.layout.card_subscription_list_author_item, tr7.class);
            b(1188, R.layout.card_subscription_top_author_item, ur7.class);
            b(1189, R.layout.card_subscription_author_item, sr7.class);
            b(1190, R.layout.card_subscription_empty_item, z22.class);
            b(1194, R.layout.ytb_card_comment_item, qa9.class);
            b(1196, R.layout.ytb_card_comment_item, qa9.class);
            b(2024, R.layout.card_play_list_header, bw0.class);
            b(2025, R.layout.card_play_list_expand, o69.class);
            b(2026, R.layout.card_play_list_divider, b32.class);
            b(1199, R.layout.card_subscription_empty_item, tb4.class);
            b(1201, R.layout.card_whatsapp_small_item, m09.class);
            b(1200, R.layout.card_whatsapp_small_item, m09.class);
            b(1230, R.layout.card_whats_app_view_status_item, b29.class);
            b(1514, R.layout.card_horizontal_sliding_collection_ads_video, CollectionAdsVideoContainerViewHolder.class);
            b(1527, R.layout.card_horizontal_sliding_collection_ads_video, CollectionAdsVideoContainerViewHolder.class);
            b(33, R.layout.card_ad_unit, x7.class);
            b(1209, R.layout.card_search_shorts_item, YoutubeShortsContentViewHolder.class);
            b(1208, R.layout.card_shorts_item, YoutubeShortsContentViewHolder.class);
            b(2044, R.layout.card_shorts_horizontal_list, wa9.class);
            b(2039, R.layout.card_search_playlist_hero, SearchPlayListHeroViewHolder.class);
            b(2035, R.layout.card_search_playlist_new, yy6.class);
            b(1547, R.layout.card_music_mix_item, gc9.class);
            b(1545, R.layout.card_music_single_item, YtbVideoAnimViewHolder.class);
        } catch (Throwable th) {
            th.printStackTrace();
        }
    }

    public static void A(Context context, Intent intent) {
        if (intent != null && intent.getData() != null && intent.getData().getPath() != null) {
            intent.setClass(context, NavigationManager.C());
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:15:0x002d, code lost:
        if (r0 != 1159) goto L30;
     */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0073  */
    /* JADX WARN: Removed duplicated region for block: B:31:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void C(android.content.Intent r4, com.wandoujia.em.common.protomodel.Card r5) {
        /*
            java.lang.String r0 = o.ri0.p(r5)
            boolean r1 = android.text.TextUtils.isEmpty(r0)
            if (r1 != 0) goto Lf
            java.lang.String r1 = "duration"
            r4.putExtra(r1, r0)
        Lf:
            if (r5 == 0) goto L6c
            java.lang.Integer r0 = r5.cardId
            int r0 = r0.intValue()
            r1 = 1000(0x3e8, float:1.401E-42)
            r2 = 20002(0x4e22, float:2.8029E-41)
            java.lang.String r3 = "cover_url"
            if (r0 == r1) goto L65
            r1 = 1003(0x3eb, float:1.406E-42)
            if (r0 == r1) goto L5e
            r1 = 1005(0x3ed, float:1.408E-42)
            if (r0 == r1) goto L57
            r1 = 1101(0x44d, float:1.543E-42)
            if (r0 == r1) goto L30
            r1 = 1159(0x487, float:1.624E-42)
            if (r0 == r1) goto L5e
            goto L6c
        L30:
            java.lang.String r0 = "video_title"
            java.lang.String r1 = r4.getStringExtra(r0)
            boolean r1 = android.text.TextUtils.isEmpty(r1)
            if (r1 == 0) goto L45
            r1 = 20001(0x4e21, float:2.8027E-41)
            java.lang.String r1 = o.ri0.h(r5, r1)
            r4.putExtra(r0, r1)
        L45:
            java.lang.String r0 = r4.getStringExtra(r3)
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L6c
            java.lang.String r5 = o.ri0.h(r5, r2)
            r4.putExtra(r3, r5)
            goto L6c
        L57:
            r0 = 20008(0x4e28, float:2.8037E-41)
            java.lang.String r5 = o.ri0.h(r5, r0)
            goto L6d
        L5e:
            r0 = 20024(0x4e38, float:2.806E-41)
            java.lang.String r5 = o.ri0.h(r5, r0)
            goto L6d
        L65:
            java.lang.String r5 = o.ri0.h(r5, r2)
            r4.putExtra(r3, r5)
        L6c:
            r5 = 0
        L6d:
            boolean r0 = android.text.TextUtils.isEmpty(r5)
            if (r0 != 0) goto L78
            java.lang.String r0 = "author"
            r4.putExtra(r0, r5)
        L78:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.tg1.C(android.content.Intent, com.wandoujia.em.common.protomodel.Card):void");
    }

    public static Intent d(Context context, Intent intent, Card card) {
        Uri data = intent.getData();
        String queryParameter = data.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("invalid argument: " + data));
            return null;
        }
        C(intent, card);
        A(context, intent);
        intent.putExtra("isPlaylist", hb9.q(queryParameter));
        return intent;
    }

    public static boolean u(String str) {
        Set<String> snaptubeAppNativePathSet = GlobalConfig.getSnaptubeAppNativePathSet();
        if (snaptubeAppNativePathSet == null) {
            return false;
        }
        for (String str2 : snaptubeAppNativePathSet) {
            if (str.startsWith(str2)) {
                return true;
            }
        }
        return false;
    }

    public static void z(Intent intent) {
        if (intent == null) {
            return;
        }
        if (intent.getAction() == null) {
            intent.setAction("android.intent.action.VIEW");
        }
        Uri data = intent.getData();
        if (data == null) {
            return;
        }
        String host = data.getHost();
        if (!TextUtils.isEmpty(host) && host.endsWith(IntentUtil.INTERNAL_URL_HOST)) {
            String queryParameter = data.getQueryParameter(IntentUtil.POS);
            String stringExtra = intent.getStringExtra(IntentUtil.POS);
            if (!TextUtils.isEmpty(stringExtra) && !TextUtils.equals(stringExtra, queryParameter)) {
                intent.setDataAndType(og8.n(data, IntentUtil.POS).buildUpon().appendQueryParameter(IntentUtil.POS, stringExtra).build(), intent.getType());
            }
        }
    }

    @Override // o.g80, o.wc3
    public void B(List list, boolean z, String str) {
        OnlineAudioUtils.b(list, z, str);
    }

    @Override // o.g80, o.wc3
    public void F0(Activity activity) {
        com.snaptube.premium.minibar.c.a.z(activity, 0.0f, false);
    }

    @Override // o.g80, o.wc3
    public void X(Fragment fragment, List list, String str, String str2, String str3, String str4, String str5) {
        FragmentActivity activity;
        nf3 property = new ReportPropertyBuilder().setEventName("Click").setAction("fab_batch_download_btn").setProperty("position_source", str);
        if (list != null) {
            property.setProperty("batch_download_count", Integer.valueOf(list.size()));
        }
        property.reportEvent();
        if (list != null && !list.isEmpty()) {
            String str6 = null;
            if (fragment == null) {
                activity = null;
            } else {
                activity = fragment.getActivity();
            }
            if (!vv7.U(activity)) {
                return;
            }
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(ri0.E((Card) it2.next()));
            }
            if (fragment != null && fragment.getArguments() != null) {
                str6 = fragment.getArguments().getString("from");
            }
            new pn0.a().c(new pn0.c().m(str).h(true).n(str4).o(str5)).b(new pn0.b().e(str6).b(list, arrayList.size()).a()).f(arrayList, true, activity);
        }
    }

    @Override // o.g80, o.gm6
    public qw7 a(String str, Intent intent) {
        if (intent == null) {
            return null;
        }
        z(intent);
        Uri data = intent.getData();
        if (data == null) {
            return null;
        }
        if (TextUtils.equals(intent.getAction(), "snaptube.intent.action.OPEN_WEBVIEW")) {
            return y(str, intent, data);
        }
        List<String> pathSegments = data.getPathSegments();
        if (pathSegments != null && pathSegments.size() >= 1) {
            String str2 = pathSegments.get(0);
            if (TextUtils.equals("list", str2)) {
                return w(str, intent, data, pathSegments);
            }
            if (TextUtils.equals("search", str2)) {
                return x(str, data, pathSegments);
            }
        }
        return null;
    }

    public final Intent c(Card card, Uri uri, String str) {
        VideoDetailInfo b;
        if (card == null || (b = IntentDecoder.b(card)) == null) {
            return null;
        }
        if (!TextUtils.isEmpty(str)) {
            b.g = str;
        }
        Intent intent = new Intent("snaptube.intent.action.DOWNLOAD_AFTER_LOGIN");
        intent.putExtra("phoenix.intent.extra.DOWNLOAD_VIDEO", d03.h(b));
        intent.putExtra("phoenix.intent.extra.URL", uri.toString());
        return intent;
    }

    public final String e(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Intent.parseUri(str, 1).getStringExtra("playlistTitle");
        } catch (Exception e) {
            e.printStackTrace();
            return "";
        }
    }

    public final boolean f(Context context, Card card, Uri uri, String str, Intent intent) {
        String stringExtra;
        int intExtra;
        JSONObject jSONObject;
        if (uri == null) {
            return false;
        }
        if (!z35.B(GlobalConfig.getAppContext())) {
            q48.l(GlobalConfig.getAppContext(), R.string.no_network_tips2);
            return false;
        }
        String queryParameter = uri.getQueryParameter("url");
        qx7.b(str, og8.j(queryParameter), false);
        if (TextUtils.isEmpty(queryParameter)) {
            ProductionEnv.errorLog("mixed_list", "invalid argument: " + uri);
            return false;
        }
        AppCompatActivity v = vv7.v(context);
        VideoDetailInfo videoDetailInfo = null;
        if (v != null && !v.isFinishing()) {
            v.getSupportFragmentManager();
            if (card != null) {
                videoDetailInfo = IntentDecoder.b(card);
            }
            if (!TextUtils.isEmpty(str) && videoDetailInfo != null) {
                videoDetailInfo.g = str;
            }
            if (videoDetailInfo == null) {
                new pn0.a().b(new pn0.b().f(videoDetailInfo.y).a()).c(new pn0.c().e(queryParameter).m(str)).f(Collections.singletonList(queryParameter), true, v);
                return true;
            }
            if (intent != null && (intExtra = intent.getIntExtra("card_pos", -1)) != -1) {
                try {
                    if (videoDetailInfo.r == null) {
                        jSONObject = new JSONObject();
                    } else {
                        jSONObject = new JSONObject(videoDetailInfo.r);
                    }
                    jSONObject.put("card_pos", intExtra);
                    videoDetailInfo.r = jSONObject.toString();
                } catch (JSONException e) {
                    e.printStackTrace();
                }
            }
            pn0.a aVar = new pn0.a();
            pn0.b bVar = new pn0.b();
            if (intent == null) {
                stringExtra = "";
            } else {
                stringExtra = intent.getStringExtra("from");
            }
            aVar.b(bVar.e(stringExtra).f(videoDetailInfo.y).a()).c(new pn0.c().e(videoDetailInfo.n).t(videoDetailInfo.i).k(e(uri.toString())).l(uri.toString()).g(uri.toString()).q("normal").p(videoDetailInfo.b()).m(str)).d(videoDetailInfo.r).f(Collections.singletonList(videoDetailInfo.n), true, v);
            return true;
        }
        NavigationManager.W0(context, queryParameter, null, true, str);
        return false;
    }

    public final boolean g(Context context, Intent intent, Uri uri, String str, String str2) {
        if (!z35.B(GlobalConfig.getAppContext())) {
            q48.l(GlobalConfig.getAppContext(), R.string.no_network_tips2);
            return false;
        }
        qx7.b(str2, str, true);
        if (str == null) {
            ProductionEnv.errorLog("mixed_list", "invalid intent: " + intent);
            return false;
        } else if (!str.endsWith(IntentUtil.INTERNAL_URL_HOST)) {
            return NavigationManager.q1(context, intent);
        } else {
            if (intent.getPackage() == null || TextUtils.equals(intent.getPackage(), "_package.local")) {
                intent.setPackage(context.getPackageName());
            }
            String path = uri.getPath();
            if (path == null) {
                ProductionEnv.errorLog("mixed_list", "invalid intent: " + intent);
                return false;
            } else if (path.startsWith("/list/")) {
                intent.setClass(context, MultiSelectActivity.class);
                intent.setFlags(67108864);
                NavigationManager.q1(context, intent);
                return true;
            } else {
                ProductionEnv.errorLog("mixed_list", "unknown path: " + path);
                return false;
            }
        }
    }

    @Override // o.g80, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        if (!n(context, intent, card)) {
            return false;
        }
        oe5.b(this.b, intent.getStringExtra("click_log"));
        return true;
    }

    public final boolean h(Context context, Card card, Uri uri, String str, Intent intent) {
        if (oj8.n(context, c(card, uri, str))) {
            return false;
        }
        return f(context, card, uri, str, intent);
    }

    public final boolean i(Context context, Card card, Uri uri, Intent intent) {
        if (TextUtils.isEmpty(intent.getStringExtra(IntentUtil.POS))) {
            String u = ri0.u(card);
            if (TextUtils.isEmpty(u)) {
                u = ri0.y(card);
            }
            intent.putExtra(IntentUtil.POS, u);
            return true;
        }
        return true;
    }

    public final boolean j(Context context, Intent intent) {
        if (!z35.B(GlobalConfig.getAppContext())) {
            q48.l(GlobalConfig.getAppContext(), R.string.no_network_tips2);
            return false;
        }
        Uri data = intent.getData();
        if (data != null && data.getPath() != null) {
            intent.putExtra("title", context.getResources().getString(R.string.playlist_detail));
            if (data.getPath().startsWith("/list/")) {
                intent.setClass(context, MultiSelectActivity.class);
                intent.setFlags(67108864);
                NavigationManager.q1(context, intent);
                return true;
            }
        }
        return false;
    }

    public final boolean k(Context context, Intent intent, String str) {
        Uri data;
        if (str == null || (data = intent.getData()) == null) {
            return false;
        }
        if (intent.getPackage() == null || TextUtils.equals(intent.getPackage(), "_package.local")) {
            intent.setPackage(context.getPackageName());
        }
        if (!data.getPath().startsWith("/list/youtube")) {
            return false;
        }
        String queryParameter = data.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            return false;
        }
        Intent u = NavigationManager.u(context, queryParameter, intent.getStringExtra(IntentUtil.POS));
        u.putExtras(intent.getExtras());
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", u);
        STNavigator.a.a(context, "/search_video_play", bundle, LaunchFlag.SINGLE_TOP);
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00d5  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0113  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x014f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean l(android.content.Context r25, com.wandoujia.em.common.protomodel.Card r26, android.net.Uri r27, android.content.Intent r28) {
        /*
            Method dump skipped, instructions count: 375
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.tg1.l(android.content.Context, com.wandoujia.em.common.protomodel.Card, android.net.Uri, android.content.Intent):boolean");
    }

    public final boolean m(Context context, Intent intent, Card card, String str, String str2) {
        if (str == null) {
            ProductionEnv.errorLog("mixed_list", "invalid intent: " + intent);
            return false;
        }
        Uri data = intent.getData();
        if (TextUtils.equals(intent.getPackage(), "_package.local")) {
            intent.setPackage(context.getPackageName());
        }
        if (!str.endsWith(IntentUtil.INTERNAL_URL_HOST)) {
            return p(context, intent, data, str);
        }
        if (intent.getPackage() == null) {
            intent.setPackage(context.getPackageName());
        }
        String path = data.getPath();
        if (!TextUtils.isEmpty(path) && !path.equals("/")) {
            if (!path.equals("/detail") && !path.equals("/list/video/sync") && !path.equals("/detail/rcmd") && !path.equals("/detail/sync_list/one_way")) {
                if (path.equals("/shorts")) {
                    return q(context, intent);
                }
                if (path.startsWith("/list/youtube/channel/videos")) {
                    v(context, intent);
                    return true;
                } else if (path.startsWith("/watch")) {
                    return r(context, intent, card);
                } else {
                    if (!path.equals("/play_home") && !path.equals("/setting_home") && !path.equals("/search_hot_query")) {
                        if (path.startsWith("/list/youtube/playlist")) {
                            Intent u = NavigationManager.u(context, data.getQueryParameter("url"), str2);
                            if (s(intent)) {
                                return NavigationManager.q1(context, u);
                            }
                            u.putExtras(intent.getExtras());
                            Bundle bundle = new Bundle();
                            bundle.putParcelable("intent", u);
                            STNavigator.a.a(context, "/search_video_play", bundle, LaunchFlag.SINGLE_TOP);
                            return true;
                        } else if (!path.startsWith("/list/youtube/history") && !path.startsWith("/list/youtube/watchlater") && !path.startsWith("/list/youtube/me/playlist")) {
                            if (path.startsWith("/list/")) {
                                intent.setClass(context, CommonMixedListActivity.class);
                            } else if (path.startsWith("/tab/search")) {
                                STNavigator.a.a(context, "/search_mixed_result", intent.getExtras(), LaunchFlag.SINGLE_TOP);
                                return true;
                            } else if (path.startsWith("/tab/creators")) {
                                intent.putExtra("title", context.getString(R.string.creators_to_follow));
                                if (!s(intent)) {
                                    intent.putExtra("data", intent.getData().toString());
                                    STNavigator.a.a(context, "/search_ytb_user", intent.getExtras(), LaunchFlag.SINGLE_TOP);
                                    return true;
                                }
                                intent.setClass(context, CommonMultiTabActivity.class);
                                intent.setFlags(67108864);
                                intent.putExtra("title", context.getString(R.string.creators_to_follow));
                            } else if (path.startsWith("/tab/")) {
                                if (!s(intent)) {
                                    intent.putExtra("data", intent.getData().toString());
                                    STNavigator.a.a(context, "/search_ytb_user", intent.getExtras(), LaunchFlag.STANDARD);
                                    return true;
                                }
                                intent.setClass(context, CommonMultiTabActivity.class);
                                intent.setFlags(67108864);
                            } else if (path.startsWith("/explore/")) {
                                intent.setClass(context, ExploreActivity.class);
                                intent.setFlags(67108864);
                            } else if (path.startsWith("/web")) {
                                intent.setClass(context, CommonWebActivity.class);
                            } else if (path.equalsIgnoreCase("/zendesk/feedback")) {
                                Uri data2 = intent.getData();
                                if (data2 != null && "feedback_push_local".equals(data2.getQueryParameter(IntentUtil.POS))) {
                                    od9.a.d(data2);
                                }
                                intent.setClass(context, ZendeskPushActivity.class);
                                if (!md9.g()) {
                                    md9.f(PhoenixApplication.B().E(), PhoenixApplication.B().b().w0(), new nf2(PhoenixApplication.y()));
                                }
                                NavigationManager.q1(context, intent);
                                return true;
                            } else if (u(path)) {
                                ProductionEnv.errorLog("mixed_list", "unknown path: " + path);
                                return false;
                            } else {
                                intent.setClass(context, zc0.a.a());
                            }
                            return NavigationManager.q1(context, intent);
                        } else {
                            v(context, intent);
                            return true;
                        }
                    }
                    STNavigator.a.a(context, path, intent.getExtras(), LaunchFlag.SINGLE_TASK);
                    return true;
                }
            }
            return o(context, intent, card, str2);
        }
        intent.setClass(context, zc0.a.a());
        return NavigationManager.q1(context, intent);
    }

    public final boolean n(Context context, Intent intent, Card card) {
        if (intent == null) {
            return false;
        }
        intent.setExtrasClassLoader(getClass().getClassLoader());
        z(intent);
        xy2.a(context, intent);
        ProductionEnv.d("mixed_list", "handleIntentImpl: intent= " + dq3.a(intent));
        String action = intent.getAction();
        if (ow2.p(intent)) {
            ow2.k().r();
            return true;
        } else if ("snaptube.intent.action.SHOW_UPGRADE_DIALOG".equals(action)) {
            intent.setPackage(context.getPackageName());
            intent.setClass(context, ExploreActivity.class);
            intent.setFlags(335544320);
            NavigationManager.q1(context, intent);
            return true;
        } else if ("phoenix.intent.action.SUBSCRIBE".equals(action)) {
            lr7.d(context, intent, card);
            return true;
        } else {
            Uri data = intent.getData();
            if (data == null) {
                ProductionEnv.errorLog("mixed_list", "invalid intent: " + intent);
                return false;
            }
            String host = data.getHost();
            String stringExtra = intent.getStringExtra(IntentUtil.POS);
            if ("android.intent.action.VIEW".equals(action)) {
                return m(context, intent, card, host, stringExtra);
            }
            if ("snaptube.intent.action.SEARCH".equals(action)) {
                return k(context, intent, host);
            }
            if ("snaptube.intent.action.OPEN_WEBVIEW".equals(action)) {
                intent.setClass(context, zc0.a.a());
                return NavigationManager.q1(context, intent);
            } else if ("snaptube.intent.action.DOWNLOAD".equals(action)) {
                return h(context, card, data, stringExtra, intent);
            } else {
                if ("snaptube.intent.action.SHARE".equals(action)) {
                    return l(context, card, data, intent);
                }
                if ("snaptube.intent.action.GET_SHARE_POS".equals(action)) {
                    return i(context, card, data, intent);
                }
                if ("snaptube.intent.action.DOWNLOAD_ALL".equals(action)) {
                    return g(context, intent, data, host, stringExtra);
                }
                if ("snaptube.intent.action.SEND_RXBUS_EVENT".equals(action)) {
                    RxBus.d().g(intent.getIntExtra("rxbus_event", -1), intent);
                    return true;
                } else if ("phoenix.intent.action.EXPLORE_NAVIGATE".equals(action)) {
                    NavigationManager.q1(context, intent);
                    return true;
                } else if ("snaptube.intent.action.LISTEN_ALL".equals(action)) {
                    return j(context, intent);
                } else {
                    ProductionEnv.d("mixed_list", "handleIntentImpl: unknown intent: " + intent);
                    return false;
                }
            }
        }
    }

    public final boolean o(Context context, Intent intent, Card card, String str) {
        Uri data = intent.getData();
        String queryParameter = data.getQueryParameter("url");
        if (TextUtils.isEmpty(queryParameter)) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("invalid argument: " + data));
            return false;
        } else if (!i56.f() && t(intent)) {
            intent.setClass(context, ExploreActivity.class);
            intent.setFlags(335544320);
            return NavigationManager.q1(context, intent);
        } else {
            C(intent, card);
            intent.setData(Uri.parse(queryParameter));
            intent.setClass(context, zc0.a.a());
            return NavigationManager.q1(context, intent);
        }
    }

    public final boolean p(Context context, Intent intent, Uri uri, String str) {
        String scheme = uri.getScheme();
        if (TextUtils.equals(scheme, "market") && TextUtils.equals(str, "details")) {
            return NavigationManager.b0(context, intent);
        }
        if (TextUtils.equals(scheme, "http") || TextUtils.equals(scheme, "https")) {
            String queryParameter = uri.getQueryParameter("web_type");
            if ("common".equals(queryParameter)) {
                intent.setClass(context, CommonWebActivity.class);
                intent.putExtra("url", intent.getDataString());
            } else if ("hybrid".equals(queryParameter)) {
                intent.setClass(context, HybridWebViewActivity.class);
                intent.putExtra("arg_key_should_hide_toolbar", uri.getBooleanQueryParameter("hide_toolbar", false));
                intent.putExtra("arg_key_title", uri.getQueryParameter("title"));
            } else {
                intent.setClass(context, zc0.a.a());
                if (Boolean.parseBoolean(uri.getQueryParameter("needFullScreen"))) {
                    return NavigationManager.b1(context, uri.toString(), 0);
                }
            }
        }
        if (TextUtils.equals("dy5eez9gc3kot.cloudfront.net", str)) {
            return true;
        }
        return NavigationManager.q1(context, intent);
    }

    public final boolean q(Context context, Intent intent) {
        STNavigator.a.a(context, "/shorts_play", intent.getExtras(), LaunchFlag.SINGLE_TOP);
        return true;
    }

    public final boolean r(Context context, Intent intent, Card card) {
        Intent d2 = d(context, intent, card);
        if (d2 == null) {
            return false;
        }
        if (s(intent)) {
            return NavigationManager.q1(context, d2);
        }
        Bundle bundle = new Bundle();
        bundle.putParcelable("intent", d2);
        STNavigator.a.a(context, "/search_video_play", bundle, LaunchFlag.SINGLE_TOP);
        return true;
    }

    public final boolean s(Intent intent) {
        if (intent == null) {
            return false;
        }
        return intent.getBooleanExtra("phoenix.intent.extra.IS_ACTIVITY_INTENT", false);
    }

    public final boolean t(Intent intent) {
        if (intent == null || intent.getData() == null || intent.getData().getPath() == null || !"video".equals(intent.getStringExtra(PushEntityV1.Intent.Extra.KEY_PUSH_TYPE)) || !intent.getData().getPath().equals("/detail")) {
            return false;
        }
        return true;
    }

    public final void v(Context context, Intent intent) {
        STNavigator.a.a(context, "/videos", PlaylistVideoFragment.o6(intent), LaunchFlag.STANDARD);
    }

    public final qw7 w(String str, Intent intent, Uri uri, List list) {
        Bundle bundle;
        String str2;
        Class cls;
        String a = el.a(uri);
        if (intent.getExtras() != null) {
            bundle = intent.getExtras();
        } else {
            bundle = new Bundle();
        }
        String str3 = "";
        if (uri == null) {
            str2 = "";
        } else {
            str2 = uri.getPath();
        }
        if (str2 != null) {
            str3 = str2;
        }
        bundle.putString("url", a);
        if (list.size() == 2 && "channels".equals(list.get(1))) {
            return new qw7(str, new PagerSlidingTabStrip.f(str), ChannelsFragment.class, bundle);
        }
        if (TextUtils.equals("/list/music/artist/albums", str3)) {
            return new qw7(str, new PagerSlidingTabStrip.f(str), AlbumsFragment.class, bundle);
        }
        if (TextUtils.equals("/list/richFeedStream", str3)) {
            if (TextUtils.isEmpty(com.snaptube.premium.ads.b.a0())) {
                RxBus.d().i(new RxBus.d(1026));
                com.snaptube.premium.ads.b.p0(a);
            }
            return new qw7(str, new PagerSlidingTabStrip.f(str), StaggeredDiscoveryFragment.class, bundle);
        } else if (!TextUtils.isEmpty(str3) && c.matcher(str3).find()) {
            return new qw7(str, new PagerSlidingTabStrip.f(str), ChannelsFragment.class, bundle);
        } else {
            if (TextUtils.equals("/list/youtube/home", str3)) {
                RxBus.d().i(new RxBus.d(1062));
                if (Config.N4()) {
                    cls = YouTubeHomeWebFragment.class;
                } else {
                    cls = YouTubeHomeFragment.class;
                }
                return new qw7(str, new PagerSlidingTabStrip.f(str), cls, bundle);
            } else if (TextUtils.equals("/list/youtube/channels", str3)) {
                return new qw7(str, new PagerSlidingTabStrip.f(str), YtbListExpandFragment.class, bundle);
            } else {
                if (TextUtils.equals("/list/youtube/subscription", str3)) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), SubscriptionFragment.class, SubscriptionFragment.E5());
                }
                if (TextUtils.equals("/list/youtube/channel/channels", str3)) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), YtbListExpandFragment.class, bundle);
                }
                if (TextUtils.equals("/list/youtube/channel/videos", str3)) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), YtbChannelVideosFragment.class, bundle);
                }
                if (TextUtils.equals("/list/youtube/channel/playlists", str3)) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), YtbChannelVideosFragment.class, bundle);
                }
                if (TextUtils.equals("/list/youtube/channel/featured", str3)) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), YtbChannelFeaturedFragment.class, bundle);
                }
                if (TextUtils.equals("/list/search", str3)) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), PlayableListFragment.class, bundle);
                }
                if (str3.startsWith("/list/playable")) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), PlayableListFragment.class, bundle);
                }
                if (str3.startsWith("/list/search/home")) {
                    return new qw7(str, new PagerSlidingTabStrip.f(str), SearchHomeFragment.class, bundle);
                }
                return new qw7(str, new PagerSlidingTabStrip.f(str), AdCardInjectFragment.class, bundle);
            }
        }
    }

    public final qw7 x(String str, Uri uri, List list) {
        Class cls;
        if (list.size() < 2) {
            return null;
        }
        String str2 = (String) list.get(1);
        String queryParameter = uri.getQueryParameter("q");
        String queryParameter2 = uri.getQueryParameter(IntentUtil.POS);
        String Z2 = MixedSearchResultFragment.Z2(queryParameter2);
        Bundle bundle = new Bundle();
        bundle.putString("phoenix.intent.extra.SEARCH_QUERY", queryParameter);
        bundle.putString("phoenix.intent.extra.SEARCH_FROM", queryParameter2);
        bundle.putString("query_from", Z2);
        bundle.putString("phoenix.intent.extra.SEARCH_TYPE", SearchConst$SearchType.VIDEO.getTypeKey());
        bundle.putString("phoenix.intent.extra.SEARCH_TAB_NAME", str);
        bundle.putString("url", el.a(uri));
        bundle.putString("search_site", str2);
        if ("web".equals(str2)) {
            return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), GCSWebViewWrapperFragment.class, GCSWebViewWrapperFragment.L2(queryParameter));
        }
        if ("youtube".equals(str2)) {
            if (Config.I4()) {
                Bundle bundle2 = new Bundle();
                bundle2.putString(IntentUtil.POS, "ytb_webview_search");
                bundle2.putBoolean("show_toolbar", true);
                bundle2.putString("url", Config.y2() + queryParameter);
                return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), YouTubeSearchFragment.class, bundle2);
            }
            bundle.putString("phoenix.intent.extra.CONTENT_TYPE", SearchConst$YoutubeContentType.YOUTUBE.getTypeName());
            if (Config.l4()) {
                cls = SearchVideoWebFragment.class;
            } else {
                cls = SearchVideoFragment.class;
            }
            return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), cls, bundle);
        } else if ("all".equals(str2)) {
            bundle.putString("phoenix.intent.extra.CONTENT_TYPE", SearchConst$YoutubeContentType.YOUTUBE.getTypeName());
            return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), SearchYoutubeAllFragment.class, bundle);
        } else if ("client_playlist".equals(str2)) {
            bundle.putString("phoenix.intent.extra.CONTENT_TYPE", SearchConst$YoutubeContentType.PLAYLIST.getTypeName());
            return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), SearchPlaylistFragment.class, bundle);
        } else if ("client_channel".equals(str2)) {
            bundle.putString("phoenix.intent.extra.CONTENT_TYPE", SearchConst$YoutubeContentType.CHANNEL.getTypeName());
            return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), SearchChannelFragment.class, bundle);
        } else if (nh7.c.h.b().equals(str2)) {
            return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), SearchSiteFragment.class, bundle);
        } else {
            if (nh7.d.h.b().equals(str2)) {
                return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), SearchSiteFragment.class, bundle);
            }
            if (!nh7.b.h.b().equals(str2)) {
                return null;
            }
            return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), SearchSiteFragment.class, bundle);
        }
    }

    public final qw7 y(String str, Intent intent, Uri uri) {
        Bundle bundle = new Bundle();
        bundle.putString(IntentUtil.POS, intent.getStringExtra(IntentUtil.POS));
        bundle.putBoolean("show_toolbar", intent.getBooleanExtra("show_toolbar", false));
        bundle.putString("url", uri.toString());
        return new qw7(str.toLowerCase(), new PagerSlidingTabStrip.f(str), DefaultWebFragment.class, bundle);
    }
}
