package com.snaptube.dataadapter.youtube;

import androidx.core.app.NotificationCompat;
import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.google.gson.JsonSyntaxException;
import com.google.gson.reflect.TypeToken;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.IBaseYouTubeDataAdapter;
import com.snaptube.dataadapter.TraceContext;
import com.snaptube.dataadapter.YoutubeResponseParser;
import com.snaptube.dataadapter.exceptions.YouTubeDataAdapterException;
import com.snaptube.dataadapter.model.Account;
import com.snaptube.dataadapter.model.ActionResult;
import com.snaptube.dataadapter.model.AdapterResult;
import com.snaptube.dataadapter.model.Author;
import com.snaptube.dataadapter.model.AuthorDetail;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.CaptionTrack;
import com.snaptube.dataadapter.model.ClientParams;
import com.snaptube.dataadapter.model.CommandType;
import com.snaptube.dataadapter.model.Comment;
import com.snaptube.dataadapter.model.CommentSection;
import com.snaptube.dataadapter.model.CommentThread;
import com.snaptube.dataadapter.model.ContentCollection;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.FrameSet;
import com.snaptube.dataadapter.model.IconType;
import com.snaptube.dataadapter.model.LayoutStyle;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.PageType;
import com.snaptube.dataadapter.model.PagedList;
import com.snaptube.dataadapter.model.Playlist;
import com.snaptube.dataadapter.model.ReelCommand;
import com.snaptube.dataadapter.model.ReelWatchInfo;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.model.SettingChoice;
import com.snaptube.dataadapter.model.SettingOption;
import com.snaptube.dataadapter.model.SettingOptionType;
import com.snaptube.dataadapter.model.Settings;
import com.snaptube.dataadapter.model.SubscribeButton;
import com.snaptube.dataadapter.model.Tab;
import com.snaptube.dataadapter.model.Thumbnail;
import com.snaptube.dataadapter.model.Tracking;
import com.snaptube.dataadapter.model.UserPlaylist;
import com.snaptube.dataadapter.model.Video;
import com.snaptube.dataadapter.model.VideoActions;
import com.snaptube.dataadapter.model.VideoWatchInfo;
import com.snaptube.dataadapter.model.WatchHistory;
import com.snaptube.dataadapter.model.WebCommandMetadata;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.dataadapter.utils.CookieUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.LruCache;
import com.snaptube.dataadapter.utils.Preconditions;
import com.snaptube.dataadapter.utils.RandomUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.utils.YoutubeMetaLoader;
import com.snaptube.dataadapter.utils.YtbUtil;
import com.snaptube.dataadapter.youtube.ClientSettings;
import com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine;
import com.snaptube.extractor.pluginlib.models.Format;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import net.pubnative.library.request.PubnativeAsset;
import o.av3;
import o.b03;
import o.di6;
import o.ee5;
import o.gk6;
import o.hk6;
import o.m73;
import o.nv3;
import o.ou3;
import o.p51;
import o.q51;
import o.qp2;
import o.qv3;
import o.sv3;
/* loaded from: classes3.dex */
public class BaseYoutubeDataAdapter extends YouTubeRequester implements IBaseYouTubeDataAdapter {
    private static final String ACCOUNT_AJAX_URL = "https://m.youtube.com/feed/account?pbj=1&lact=1&layout=mobile&tsp=1";
    private static final String ACCOUNT_HOME_PAGE_URL = "https://m.youtube.com/?noapp=1&client=mv-google";
    private static final String ACCOUNT_SERVICE_AJAX_URL = "https://www.youtube.com/service_ajax?name=signalServiceEndpoint&signal=GET_ACCOUNT_MENU";
    private static final String BROWSE_AJAX_URL = "https://www.youtube.com/browse_ajax";
    private static final String CHANNEL_FEED_URL = "https://www.youtube.com/feed/guide_builder?pbj=1";
    public static final String COMMENT_SERVICE_URL = "https://www.youtube.com/comment_service_ajax?pbj=1";
    private static final String HISTORY_URL = "https://www.youtube.com/feed/history?pbj=1";
    private static final String HOME_VIDEOS_URL = "https://www.youtube.com?pbj=1";
    public static final String METHOD_GET_HOME_CONTENTS = "method_get_home_contents";
    private static final String MOBILE_HOST = "m.youtube.com";
    public static final String MOBILE_SERVICE_AJAX_URL = "https://m.youtube.com/service_ajax";
    private static final String MOBILE_WATCH_COMMENT = "https://m.youtube.com/watch_comment?action_get_comments=1&pbj=1";
    private static final String SETTINGS_URL = "https://m.youtube.com/select_site?pbj=1&lact=5";
    private static final String SLOT_COMMENT_BODY = "RELOAD_CONTINUATION_SLOT_BODY";
    private static final String SLOT_COMMENT_HEADER = "RELOAD_CONTINUATION_SLOT_HEADER";
    private static final String SUBSCRIPTIONS_URL = "https://www.youtube.com/feed/channels?pbj=1";
    public static final String SUBSCRIPTION_AUTHORS_FEED_FLAG = "IS_SUBSCRIPTION_AUTHORS_FEED";
    public static final String SUBSCRIPTION_FEED_FLAG = "IS_SUBSCRIPTION_FEED";
    private static final String SUBSCRIPTION_VIDEOS_URL = "https://www.youtube.com/feed/subscriptions?flow=2&pbj=1";
    private static final String TRENDING_URL = "https://www.youtube.com/feed/trending?pbj=1";
    public static final String YOUTUBE_RECOMMEND_CHANNEL_ID = "youtube_recommend_channel_id";
    public static final String YOUTUBE_RECOMMEND_CHANNEL_TITLE = "youtube_recommend_channel_title";
    public static final String YOUTUBE_RECOMMEND_CONTENT_ID = "youtube_recommend_content_id";
    public static final String YOUTUBE_RECOMMEND_CONTENT_TITLE = "youtube_recommend_content_title";
    public static final String YOUTUBE_RECOMMEND_TOTAL_VIEWS = "youtube_recommend_total_views";
    public static final String YTB_CHANNEL_ID = "channel_id";
    public static final String YTB_CHANNEL_TITLE = "channel_name";
    public static final String YTB_COMMENT_AMOUNT = "total_replies";
    public static final String YTB_CONTENT_ID = "content_id";
    public static final String YTB_ISFAMILYSAFE = "youtube_mode";
    public static final String YTB_LABLE_LIST = "video_classify_tag";
    public static final String YTB_LIKE_AMOUNT = "total_likes";
    public static final String YTB_PLAYLIST = "list_title";
    public static final String YTB_PLAYLIST_ID = "list_id";
    public static final String YTB_PLAY_AMOUNT = "total_views";
    public static final String YTB_UPDATE_TIME = "online_time";
    private static Account sAccount;
    private YoutubeDataEngine mEngine;
    private final b03 mGson;
    private final YoutubeResponseParser mYoutubeResponseParser;
    private final LruCache<String, List<Tracking>> trackCache;
    private final YtbMusicExtractor ytbMusicHomeParser;

    /* renamed from: com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter$3  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass3 {
        static final /* synthetic */ int[] $SwitchMap$com$snaptube$dataadapter$model$SettingOptionType;

        static {
            int[] iArr = new int[SettingOptionType.values().length];
            $SwitchMap$com$snaptube$dataadapter$model$SettingOptionType = iArr;
            try {
                iArr[SettingOptionType.SAFETY_MODE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$model$SettingOptionType[SettingOptionType.LANGUAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$model$SettingOptionType[SettingOptionType.COUNTRY.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
        }
    }

    public BaseYoutubeDataAdapter(ee5 ee5Var, SessionStore sessionStore, b03 b03Var, YoutubeDataEngine youtubeDataEngine) {
        super(ee5Var, sessionStore);
        this.trackCache = new LruCache<>(3);
        this.mGson = b03Var;
        this.mEngine = youtubeDataEngine;
        this.mYoutubeResponseParser = new YoutubeResponseParserImpl(b03Var);
        this.ytbMusicHomeParser = new YtbMusicExtractor(ee5Var, sessionStore, b03Var);
    }

    private m73.a baseShortTrackBuilder(Tracking tracking, boolean z) {
        String str;
        m73.a k = m73.m(tracking.getUrl()).k();
        if (z) {
            str = "shortspage";
        } else {
            str = "detailpage";
        }
        m73.a N = k.N("el", str).N("cpn", tracking.getCpn());
        int ver = tracking.getVer();
        StringBuilder sb = new StringBuilder();
        sb.append(ver);
        return N.N("ver", sb.toString());
    }

    private Button buildAddCommentLikeButton(av3 av3Var, IconType iconType) {
        String str;
        String str2;
        b03 b03Var = this.mGson;
        IconType iconType2 = IconType.LIKE;
        if (iconType == iconType2) {
            str = "likeCommand";
        } else {
            str = "dislikeCommand";
        }
        ServiceEndpoint serviceEndpoint = (ServiceEndpoint) b03Var.n(JsonUtil.find(av3Var, str, "innertubeCommand"), ServiceEndpoint.class);
        b03 b03Var2 = this.mGson;
        if (iconType == iconType2) {
            str2 = "unlikeCommand";
        } else {
            str2 = "undislikeCommand";
        }
        Button.ButtonBuilder iconType3 = Button.builder().isToggleButton(true).iconType(iconType);
        Boolean bool = Boolean.FALSE;
        return iconType3.toggled(bool).disabled(bool).defaultServiceEndpoint(serviceEndpoint).toggledServiceEndpoint((ServiceEndpoint) b03Var2.n(JsonUtil.find(av3Var, str2, "innertubeCommand"), ServiceEndpoint.class)).build();
    }

    private Button buildAddCommentReplyButton(av3 av3Var) {
        return Button.builder().isToggleButton(false).text(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "buttonRenderer"))).disabled(Boolean.FALSE).defaultServiceEndpoint((ServiceEndpoint) this.mGson.n(JsonUtil.find(av3Var, "serviceEndpoint"), ServiceEndpoint.class)).build();
    }

    private Author buildAuthorFromSlimOwner(nv3 nv3Var) {
        Author.AuthorBuilder builder = Author.builder();
        builder.name(YouTubeJsonUtil.getString(nv3Var.v("title")));
        builder.avatar(parseThumbnail(JsonUtil.findArray(nv3Var, Format.Fields.THUMBNAIL, "thumbnails")));
        builder.totalSubscribersText(YouTubeJsonUtil.getString(nv3Var.v("collapsedSubtitle")));
        nv3 findObject = JsonUtil.findObject(nv3Var, "subscribeButton", "subscribeButtonRenderer");
        if (findObject != null) {
            SubscribeButton subscribeButton = (SubscribeButton) this.mGson.n(findObject, SubscribeButton.class);
            builder.subscribeButton(subscribeButton);
            builder.subscribed(subscribeButton.isSubscribed());
            builder.navigationEndpoint((NavigationEndpoint) this.mGson.n(nv3Var.v("navigationEndpoint"), NavigationEndpoint.class));
        }
        return builder.build();
    }

    @Nullable
    private NavigationEndpoint buildNavigationEndpoint(nv3 nv3Var) {
        String str;
        if (nv3Var == null) {
            return null;
        }
        av3 find = JsonUtil.find(nv3Var.x("navigationEndpoint"), "url");
        if (find != null) {
            str = JsonUtil.absUrl(HOME_VIDEOS_URL, find.k());
        } else {
            str = "";
        }
        return NavigationEndpoint.builder().iconType(YouTubeJsonUtil.parseIconType(nv3Var.v("icon"))).title(YouTubeJsonUtil.getString(nv3Var.v("title"))).url(str).type(PageTypeResolver.resolve(str)).clickTrackingParams(YouTubeJsonUtil.getString(nv3Var.v("navigationEndpoint").g().v("clickTrackingParams"))).build();
    }

    private void change2VttFmt(CaptionTrack captionTrack) {
        String baseUrl = captionTrack.getBaseUrl();
        if (baseUrl.contains("fmt=")) {
            captionTrack.setBaseUrl(baseUrl.replace("fmt=srv1", "fmt=vvt").replace("fmt=srv3", "fmt=vvt"));
            return;
        }
        captionTrack.setBaseUrl(baseUrl + "&fmt=vtt");
    }

    private CheckResult checkHomeContentResultValid(AdapterResult<PagedList<ContentCollection>> adapterResult, boolean z, boolean z2) {
        int i;
        int i2;
        boolean z3;
        HashSet<String> hashSet = new HashSet();
        if (adapterResult != null && adapterResult.getData() != null && adapterResult.getData().getItems() != null) {
            int i3 = 0;
            int i4 = 0;
            for (ContentCollection contentCollection : adapterResult.getData().getItems()) {
                if (contentCollection.getType() == ContentCollection.ContentType.VIDEO) {
                    List contents = contentCollection.getContents(Object.class);
                    if (contents != null && contents.size() == 1) {
                        i4++;
                        hashSet.add(contentCollection.getTitle());
                    } else if (contents != null && contents.size() > 1) {
                        i3++;
                    }
                }
            }
            i2 = i3;
            i = i4;
        } else {
            i = 0;
            i2 = 0;
        }
        StringBuilder sb = new StringBuilder();
        int length = sb.length();
        for (String str : hashSet) {
            sb.append(str);
            sb.append("&");
        }
        if (i == 0) {
            z3 = true;
        } else {
            z3 = false;
        }
        return new CheckResult(z3, i, i2, z, sb.toString(), length, z2);
    }

    private String createDefaultCover(String str) {
        return "https://i1.ytimg.com/vi/" + str + "/mqdefault.jpg";
    }

    private void dealContinuation(av3 av3Var, Tab tab) {
        Continuation continuation = (Continuation) this.mGson.n(JsonUtil.find(av3Var, "continuationItemRenderer"), Continuation.class);
        if (continuation != null) {
            tab.getContents().add(ContentCollection.builder().continuation(continuation).build());
        }
    }

    private static void fillRecommendedVideos(VideoWatchInfo.VideoWatchInfoBuilder videoWatchInfoBuilder, PagedList<ContentCollection> pagedList) {
        if (pagedList != null && pagedList.getItems() != null) {
            List<ContentCollection> items = pagedList.getItems();
            ArrayList arrayList = new ArrayList(items.size());
            for (ContentCollection contentCollection : items) {
                if (contentCollection != null && (contentCollection.getType() == ContentCollection.ContentType.VIDEO || contentCollection.getType() == ContentCollection.ContentType.SHORTS)) {
                    arrayList.addAll(contentCollection.getContents(Video.class));
                }
            }
            videoWatchInfoBuilder.recommendedVideos(PagedList.create(arrayList, pagedList.getContinuation()));
        }
    }

    private void filterShortsIfNeed(PagedList<ContentCollection> pagedList) {
        if (pagedList == null || !pagedList.isNotEmpty() || YoutubeMetaLoader.isShortsSupported()) {
            return;
        }
        Iterator<ContentCollection> it2 = pagedList.getItems().iterator();
        while (it2.hasNext()) {
            ContentCollection next = it2.next();
            if (next == null) {
                it2.remove();
            } else {
                ContentCollection.ContentType type = next.getType();
                if (type == null || type == ContentCollection.ContentType.SHORTS) {
                    it2.remove();
                }
            }
        }
    }

    private void filterWatchLater(List<Playlist> list) {
        if (list == null) {
            return;
        }
        for (Playlist playlist : list) {
            if (playlist != null && playlist.getPlayAllEndpoint() != null) {
                String url = playlist.getPlayAllEndpoint().getUrl();
                if (!TextUtils.isEmpty(url) && url.contains("list=WL")) {
                    list.remove(playlist);
                    return;
                }
            }
        }
    }

    private av3 findContinuationItems(YouTubeResponse youTubeResponse) {
        av3 find = JsonUtil.find(youTubeResponse.getResponseNode(), "onResponseReceivedActions", "appendContinuationItemsAction", "continuationItems");
        if (find == null) {
            return JsonUtil.find(youTubeResponse.getResponseNode(), "onResponseReceivedEndpoints", "appendContinuationItemsAction", "continuationItems");
        }
        return find;
    }

    private av3 findMePlaylistContent(ou3 ou3Var) {
        if (ou3Var == null) {
            return null;
        }
        if (ou3Var.size() == 1) {
            return ou3Var.r(0);
        }
        Iterator it2 = ou3Var.iterator();
        while (it2.hasNext()) {
            av3 av3Var = (av3) it2.next();
            if (av3Var.g().z("shelfRenderer")) {
                return av3Var;
            }
        }
        Iterator it3 = ou3Var.iterator();
        while (it3.hasNext()) {
            av3 av3Var2 = (av3) it3.next();
            if (!isLibraryRecent(av3Var2)) {
                av3 find = JsonUtil.find(av3Var2, "contents");
                if (find instanceof ou3) {
                    ou3 ou3Var2 = (ou3) find;
                    if (ou3Var2.size() == 0) {
                        continue;
                    } else if (JsonUtil.find(ou3Var2.r(0), "horizontalCardListRenderer", "cards", "playlistCardRenderer") != null) {
                        return av3Var2;
                    } else {
                        av3 find2 = JsonUtil.find(ou3Var2.r(0), "header", "icon", "iconType");
                        if (find2 != null && "PLAYLISTS".equals(find2.k())) {
                            return av3Var2;
                        }
                    }
                } else {
                    continue;
                }
            }
        }
        return ou3Var.r(0);
    }

    private String findServiceParams(ou3 ou3Var, String str, String str2) {
        ou3 findArray;
        for (int i = 0; i < ou3Var.size(); i++) {
            av3 r = ou3Var.r(i);
            if (str.equals(YouTubeJsonUtil.optString(JsonUtil.find(r, NotificationCompat.CATEGORY_SERVICE))) && (findArray = JsonUtil.findArray(r, SnapAdConstants.KEY_PARAMS)) != null) {
                for (int i2 = 0; i2 < findArray.size(); i2++) {
                    nv3 g = findArray.r(i2).g();
                    if (str2.equals(YouTubeJsonUtil.optString(JsonUtil.find(g, "key")))) {
                        return YouTubeJsonUtil.optString(JsonUtil.find(g, "value"));
                    }
                }
                continue;
            }
        }
        return null;
    }

    private AdapterResult<Account> getAccountByDesktop() throws IOException {
        av3 av3Var;
        ServiceEndpoint updateAccountServiceEndpoint = updateAccountServiceEndpoint(null);
        if (updateAccountServiceEndpoint == null) {
            return null;
        }
        qp2.a a = new qp2.a().a("session_token", updateAccountServiceEndpoint.getSessionToken()).a("sej", updateAccountServiceEndpoint.getData());
        if (!TextUtils.isEmpty(updateAccountServiceEndpoint.getCsn())) {
            a.a("csn", updateAccountServiceEndpoint.getCsn());
        }
        YouTubeResponse requestJson = requestJson(ACCOUNT_SERVICE_AJAX_URL, true, a.c());
        ou3 findArray = JsonUtil.findArray(requestJson.getResponseNode(), "actions");
        Iterator it2 = findArray.iterator();
        while (it2.hasNext()) {
            if (JsonUtil.find((av3) it2.next(), "openPopupAction") != null) {
                nv3 x = JsonUtil.findObject(findArray.r(0), "openPopupAction", "popup", "multiPageMenuRenderer").x("header");
                if (x != null) {
                    av3Var = JsonUtil.find(x, "activeAccountHeaderRenderer");
                } else {
                    av3Var = null;
                }
                if (av3Var != null) {
                    Account.AccountBuilder avatar = Account.builder().username(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "email"))).nickname(YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "accountName"))).avatar((Thumbnail) this.mGson.n(JsonUtil.find(av3Var, "thumbnails").f().r(0), Thumbnail.class));
                    avatar.playlists(PagedList.empty());
                    return requestJson.buildAdapterResult(avatar.build());
                }
            }
        }
        return null;
    }

    @Deprecated
    private Account getAccountByMobileHomePage() throws IOException {
        String requestMobile = requestMobile(ACCOUNT_HOME_PAGE_URL, null);
        if (requestMobile == null) {
            return null;
        }
        Pattern compile = Pattern.compile("initial-guide-data\"><!-- ?(\\{\"responseContext\":.*?\"\\}) ?-->");
        Matcher matcher = compile.matcher(requestMobile);
        if (!matcher.find()) {
            String requestMobile2 = requestMobile(ACCOUNT_HOME_PAGE_URL, new qp2.a().c());
            matcher = compile.matcher(requestMobile2);
            if (requestMobile2 == null || !matcher.find()) {
                return null;
            }
        }
        return parseAccountFromHtml(matcher.group(1));
    }

    @Deprecated
    private Account getAccountByMobileHomePageV2() throws IOException {
        String requestMobile = requestMobile(ACCOUNT_HOME_PAGE_URL, null);
        if (requestMobile == null) {
            return null;
        }
        Pattern compile = Pattern.compile("ytInitialGuideResponse ?= ?'(\\\\x7b\\\\x22responseContext\\\\x22:.*?\\\\x7d)'");
        Matcher matcher = compile.matcher(requestMobile);
        if (!matcher.find()) {
            String requestMobile2 = requestMobile(ACCOUNT_HOME_PAGE_URL, new qp2.a().c());
            matcher = compile.matcher(requestMobile2);
            if (requestMobile2 == null || !matcher.find()) {
                return null;
            }
        }
        String group = matcher.group(1);
        if (!TextUtils.isEmpty(group)) {
            group = group.replaceAll("\\\\x7b", "{").replaceAll("\\\\x22", "\"").replaceAll("\\\\x5b", "[").replaceAll("\\\\x7d", "}").replaceAll("\\\\x5d", "]").replaceAll("\\\\x27", "'").replaceAll("\\\\x3d", "=");
        }
        return parseAccountFromHtml(group);
    }

    private Account getAccountByMobileHomePageV3() throws IOException {
        return parseAccountFromResponse(loadAccountWithNewApi("https://www.youtube.com/youtubei/v1/account/account_menu"));
    }

    private static ActionResult.Code getActionCode(nv3 nv3Var) {
        if (nv3Var != null) {
            String string = YouTubeJsonUtil.getString(nv3Var.v("code"));
            if (!TextUtils.isEmpty(string)) {
                return ActionResult.Code.fromString(string);
            }
            if ("STATUS_SUCCEEDED".equalsIgnoreCase(YouTubeJsonUtil.getString(JsonUtil.find(nv3Var, "actionResult", "status")))) {
                return ActionResult.Code.SUCCESS;
            }
        }
        return ActionResult.Code.UNKNOWN;
    }

    private Continuation getContinuation(nv3 nv3Var) {
        av3 v = nv3Var.v("continuations");
        if (v == null) {
            return null;
        }
        return (Continuation) this.mGson.n(v, Continuation.class);
    }

    private String getCurrentUserEmail(ServiceEndpoint serviceEndpoint) throws IOException {
        String string;
        serviceEndpoint.setWebCommandMetadata(WebCommandMetadata.builder().url(MOBILE_SERVICE_AJAX_URL).build());
        gk6 executeCommand = executeCommand(serviceEndpoint, null, ClientSettings.Type.MOBILE);
        if (executeCommand != null && executeCommand.isSuccessful()) {
            ou3 findArray = JsonUtil.findArray(parseJson(executeCommand), "menu", "sections");
            if (findArray != null) {
                Iterator it2 = findArray.iterator();
                while (it2.hasNext()) {
                    av3 av3Var = (av3) it2.next();
                    av3 find = JsonUtil.find(av3Var, "accountItem", "isSelected");
                    if (find != null && find.a() && (string = YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "accountItemSectionHeaderRenderer", "title"))) != null) {
                        return string.toLowerCase();
                    }
                }
            }
            throw new IOException("get current account failed");
        }
        throw new IOException("get account list failed");
    }

    private String getLen(String str) {
        m73 m = m73.m(str);
        if (m != null) {
            return m.q("len");
        }
        return null;
    }

    private List<Tracking> getPlaybackTracking(String str) throws IOException {
        List<Tracking> list = this.trackCache.get(str);
        if (list == null || list.isEmpty()) {
            list = getWatchInfo(Endpoints.watch(str)).getData().getTrackings();
        }
        if (list != null && !list.isEmpty()) {
            return list;
        }
        throw new IOException("trackings is empty" + str);
    }

    private boolean getSafetyModeValue(q51 q51Var) {
        p51 p51Var;
        Iterator it2 = q51Var.loadForRequest(m73.m("https://www.youtube.com")).iterator();
        while (true) {
            if (it2.hasNext()) {
                p51Var = (p51) it2.next();
                if (p51Var.i().equals(Constants.YOUTUBE_PREF_COOKIE_KEY)) {
                    break;
                }
            } else {
                p51Var = null;
                break;
            }
        }
        if (p51Var == null) {
            return false;
        }
        return p51Var.o().contains(Constants.YOUTUBE_PREF_COOKIE_SAFETY_MODE);
    }

    private String getUsername(nv3 nv3Var, String str) throws IOException {
        String str2;
        Account account = sAccount;
        if (account != null && str != null && str.equals(account.getNickname())) {
            str2 = sAccount.getUsername();
        } else {
            str2 = null;
        }
        if (str2 != null && !str2.trim().isEmpty()) {
            return str2;
        }
        ServiceEndpoint serviceEndpoint = (ServiceEndpoint) this.mGson.n(JsonUtil.find(nv3Var, "header", "serviceEndpoint"), ServiceEndpoint.class);
        if (serviceEndpoint != null) {
            return getCurrentUserEmail(serviceEndpoint);
        }
        return str;
    }

    private String getValidEt(String str, String str2) {
        String len = getLen(str2);
        if (len == null) {
            return str;
        }
        try {
            if (Float.valueOf(len).compareTo(Float.valueOf(str)) < 0) {
                return len;
            }
            return str;
        } catch (NumberFormatException unused) {
            return str;
        }
    }

    private AdapterResult<PagedList<ContentCollection>> getYTHome(Continuation continuation) throws IOException {
        boolean z;
        YouTubeResponse homeContents = this.mEngine.getHomeContents(continuation);
        if (continuation != null) {
            z = true;
        } else {
            z = false;
        }
        return parseHomeContents(homeContents, z);
    }

    @Nullable
    private List<p51> getYoutubeCookies() {
        return getCookieJar().loadForRequest(m73.m("https://www.youtube.com"));
    }

    private boolean haveCompactVideoRenderNode(ou3 ou3Var) {
        Iterator it2 = ou3Var.iterator();
        while (it2.hasNext()) {
            if (((av3) it2.next()).g().z("compactVideoRenderer")) {
                return true;
            }
        }
        return false;
    }

    private boolean isInvalidAccount(Account account) {
        if (account != null && account.isValid()) {
            return false;
        }
        return true;
    }

    private boolean isLibraryRecent(av3 av3Var) {
        av3 find;
        if (av3Var == null || !av3Var.n() || (find = JsonUtil.find(av3Var, "sectionIdentifier")) == null || !"library-recent".equals(find.k())) {
            return false;
        }
        return true;
    }

    private boolean isNeedAdjust(ContentCollection contentCollection, ContentCollection contentCollection2) {
        if (contentCollection2.getType() != ContentCollection.ContentType.VIDEO) {
            return false;
        }
        if (contentCollection.getTitle() == null) {
            if (contentCollection2.getTitle() != null) {
                return false;
            }
            return true;
        }
        return contentCollection.getTitle().equals(contentCollection2.getTitle());
    }

    private boolean isPlaylistItemEmpty(UserPlaylist userPlaylist) {
        if (userPlaylist != null && userPlaylist.getPlaylists() != null && userPlaylist.getPlaylists().getItems() != null && userPlaylist.getPlaylists().getItems().size() != 0) {
            return false;
        }
        return true;
    }

    private static String makePbjUrl(String str) {
        return m73.m(str).k().a("pbj", "1").f().toString();
    }

    private di6.a newRequest(String str, ClientSettings.Type type) throws IOException {
        return newRequestBuilder(str, type, false);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0085 A[ADDED_TO_REGION] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.snaptube.dataadapter.model.Account parseAccountFromHtml(java.lang.String r8) {
        /*
            r7 = this;
            java.lang.String r0 = "text"
            java.lang.String r1 = "runs"
            o.b03 r2 = r7.mGson
            java.lang.Class<o.av3> r3 = o.av3.class
            java.lang.Object r8 = r2.k(r8, r3)
            o.av3 r8 = (o.av3) r8
            java.lang.String r2 = "mobileTopbarRenderer"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            o.nv3 r8 = com.snaptube.dataadapter.utils.JsonUtil.findObject(r8, r2)
            r2 = 0
            o.b03 r3 = r7.mGson     // Catch: java.lang.Exception -> L7c
            java.lang.String r4 = "avatar"
            java.lang.String r5 = "thumbnails"
            java.lang.String[] r4 = new java.lang.String[]{r4, r5}     // Catch: java.lang.Exception -> L7c
            o.av3 r4 = com.snaptube.dataadapter.utils.JsonUtil.find(r8, r4)     // Catch: java.lang.Exception -> L7c
            o.ou3 r4 = r4.f()     // Catch: java.lang.Exception -> L7c
            r5 = 0
            o.av3 r4 = r4.r(r5)     // Catch: java.lang.Exception -> L7c
            java.lang.Class<com.snaptube.dataadapter.model.Thumbnail> r6 = com.snaptube.dataadapter.model.Thumbnail.class
            java.lang.Object r3 = r3.n(r4, r6)     // Catch: java.lang.Exception -> L7c
            com.snaptube.dataadapter.model.Thumbnail r3 = (com.snaptube.dataadapter.model.Thumbnail) r3     // Catch: java.lang.Exception -> L7c
            java.lang.String r4 = "accountName"
            java.lang.String[] r4 = new java.lang.String[]{r4, r1}     // Catch: java.lang.Exception -> L79
            o.av3 r4 = com.snaptube.dataadapter.utils.JsonUtil.find(r8, r4)     // Catch: java.lang.Exception -> L79
            o.ou3 r4 = r4.f()     // Catch: java.lang.Exception -> L79
            o.av3 r4 = r4.r(r5)     // Catch: java.lang.Exception -> L79
            o.nv3 r4 = r4.g()     // Catch: java.lang.Exception -> L79
            o.av3 r4 = r4.v(r0)     // Catch: java.lang.Exception -> L79
            java.lang.String r4 = r4.k()     // Catch: java.lang.Exception -> L79
            java.lang.String r6 = "email"
            java.lang.String[] r1 = new java.lang.String[]{r6, r1}     // Catch: java.lang.Exception -> L77
            o.av3 r8 = com.snaptube.dataadapter.utils.JsonUtil.find(r8, r1)     // Catch: java.lang.Exception -> L77
            if (r8 == 0) goto L82
            o.ou3 r8 = r8.f()     // Catch: java.lang.Exception -> L77
            o.av3 r8 = r8.r(r5)     // Catch: java.lang.Exception -> L77
            o.nv3 r8 = r8.g()     // Catch: java.lang.Exception -> L77
            o.av3 r8 = r8.v(r0)     // Catch: java.lang.Exception -> L77
            java.lang.String r8 = r8.k()     // Catch: java.lang.Exception -> L77
            goto L83
        L77:
            r8 = move-exception
            goto L7f
        L79:
            r8 = move-exception
            r4 = r2
            goto L7f
        L7c:
            r8 = move-exception
            r3 = r2
            r4 = r3
        L7f:
            r8.printStackTrace()
        L82:
            r8 = r2
        L83:
            if (r3 == 0) goto Lae
            if (r4 == 0) goto Lae
            java.lang.String r0 = r4.trim()
            boolean r0 = r0.isEmpty()
            if (r0 == 0) goto L92
            goto Lae
        L92:
            com.snaptube.dataadapter.model.Account$AccountBuilder r0 = com.snaptube.dataadapter.model.Account.builder()
            com.snaptube.dataadapter.model.Account$AccountBuilder r8 = r0.username(r8)
            com.snaptube.dataadapter.model.Account$AccountBuilder r8 = r8.nickname(r4)
            com.snaptube.dataadapter.model.Account$AccountBuilder r8 = r8.avatar(r3)
            com.snaptube.dataadapter.model.PagedList r0 = com.snaptube.dataadapter.model.PagedList.empty()
            r8.playlists(r0)
            com.snaptube.dataadapter.model.Account r8 = r8.build()
            return r8
        Lae:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter.parseAccountFromHtml(java.lang.String):com.snaptube.dataadapter.model.Account");
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x0073  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    private com.snaptube.dataadapter.model.Account parseAccountFromResponse(com.snaptube.dataadapter.youtube.YouTubeResponse r6) {
        /*
            r5 = this;
            java.lang.String r0 = "simpleText"
            r1 = 0
            o.av3 r6 = r6.getResponseNode()     // Catch: java.lang.Exception -> L6a
            java.lang.String r2 = "header"
            java.lang.String r3 = "activeAccountHeaderRenderer"
            java.lang.String[] r2 = new java.lang.String[]{r2, r3}     // Catch: java.lang.Exception -> L6a
            o.av3 r6 = com.snaptube.dataadapter.utils.JsonUtil.find(r6, r2)     // Catch: java.lang.Exception -> L6a
            java.lang.String r2 = "accountName"
            java.lang.String[] r2 = new java.lang.String[]{r2, r0}     // Catch: java.lang.Exception -> L6a
            o.av3 r2 = com.snaptube.dataadapter.utils.JsonUtil.find(r6, r2)     // Catch: java.lang.Exception -> L6a
            java.lang.String r2 = r2.k()     // Catch: java.lang.Exception -> L6a
            java.lang.String r3 = "channelHandle"
            java.lang.String[] r0 = new java.lang.String[]{r3, r0}     // Catch: java.lang.Exception -> L32
            o.av3 r0 = com.snaptube.dataadapter.utils.JsonUtil.find(r6, r0)     // Catch: java.lang.Exception -> L32
            if (r0 == 0) goto L35
            java.lang.String r0 = r0.k()     // Catch: java.lang.Exception -> L32
            goto L36
        L32:
            r6 = move-exception
            r0 = r1
            goto L6d
        L35:
            r0 = r1
        L36:
            java.lang.String r3 = "accountPhoto"
            java.lang.String r4 = "thumbnails"
            java.lang.String[] r3 = new java.lang.String[]{r3, r4}     // Catch: java.lang.Exception -> L68
            o.av3 r6 = com.snaptube.dataadapter.utils.JsonUtil.find(r6, r3)     // Catch: java.lang.Exception -> L68
            if (r6 == 0) goto L70
            o.ou3 r3 = r6.f()     // Catch: java.lang.Exception -> L68
            if (r3 == 0) goto L70
            o.ou3 r3 = r6.f()     // Catch: java.lang.Exception -> L68
            int r3 = r3.size()     // Catch: java.lang.Exception -> L68
            if (r3 <= 0) goto L70
            o.b03 r3 = r5.mGson     // Catch: java.lang.Exception -> L68
            o.ou3 r6 = r6.f()     // Catch: java.lang.Exception -> L68
            r4 = 0
            o.av3 r6 = r6.r(r4)     // Catch: java.lang.Exception -> L68
            java.lang.Class<com.snaptube.dataadapter.model.Thumbnail> r4 = com.snaptube.dataadapter.model.Thumbnail.class
            java.lang.Object r6 = r3.n(r6, r4)     // Catch: java.lang.Exception -> L68
            com.snaptube.dataadapter.model.Thumbnail r6 = (com.snaptube.dataadapter.model.Thumbnail) r6     // Catch: java.lang.Exception -> L68
            goto L71
        L68:
            r6 = move-exception
            goto L6d
        L6a:
            r6 = move-exception
            r0 = r1
            r2 = r0
        L6d:
            r6.printStackTrace()
        L70:
            r6 = r1
        L71:
            if (r2 == 0) goto L93
            java.lang.String r3 = r2.trim()
            boolean r3 = r3.isEmpty()
            if (r3 == 0) goto L7e
            goto L93
        L7e:
            com.snaptube.dataadapter.model.Account$AccountBuilder r1 = com.snaptube.dataadapter.model.Account.builder()
            com.snaptube.dataadapter.model.Account$AccountBuilder r1 = r1.username(r2)
            com.snaptube.dataadapter.model.Account$AccountBuilder r0 = r1.nickname(r0)
            com.snaptube.dataadapter.model.Account$AccountBuilder r6 = r0.avatar(r6)
            com.snaptube.dataadapter.model.Account r6 = r6.build()
            return r6
        L93:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter.parseAccountFromResponse(com.snaptube.dataadapter.youtube.YouTubeResponse):com.snaptube.dataadapter.model.Account");
    }

    private AdapterResult<CommentSection> parseCommentSection(YouTubeResponse youTubeResponse, nv3 nv3Var) {
        Preconditions.checkNonNullJson(nv3Var, "cannot get itemSectionContinuation");
        ou3 w = nv3Var.w("contents");
        CommentSection.CommentSectionBuilder builder = CommentSection.builder();
        if (w == null) {
            builder.threads(PagedList.create(new ArrayList(), null));
        } else {
            builder.threads(new PagedList<>(YouTubeJsonUtil.parseList(this.mGson, nv3Var.w("contents"), (String) null, CommentThread.class), (Continuation) this.mGson.n(nv3Var.v("continuations"), Continuation.class)));
        }
        nv3 findObject = JsonUtil.findObject(nv3Var.x("header"), "commentsHeaderRenderer");
        Preconditions.checkNonNullJson(findObject, "cannot get header");
        nv3 findObject2 = JsonUtil.findObject(findObject, "sortMenu", "sortFilterSubMenuRenderer");
        Preconditions.checkNonNullJson(findObject2, "cannot get sort menu");
        builder.createCommentBox((CommentSection.CreateCommentBox) this.mGson.n(findObject.v("createRenderer"), CommentSection.CreateCommentBox.class)).countText(YouTubeJsonUtil.getString(findObject.v("countText"))).sortMenuText(YouTubeJsonUtil.getString(findObject2.v("title"))).sortMenus(YouTubeJsonUtil.parseList(this.mGson, findObject2.w("subMenuItems"), (String) null, CommentSection.SortMenu.class));
        return youTubeResponse.buildAdapterResult(builder.build());
    }

    private AdapterResult<CommentSection> parseCommentSectionV2(YouTubeResponse youTubeResponse) throws YouTubeDataAdapterException {
        ou3 findArray = JsonUtil.findArray(youTubeResponse.getResponseNode(), "onResponseReceivedEndpoints");
        Preconditions.checkNonNullJson(findArray, "onResponseReceivedEndpoints is null or not array");
        CommentSection.CommentSectionBuilder builder = CommentSection.builder();
        Iterator it2 = findArray.iterator();
        while (it2.hasNext()) {
            nv3 findObject = JsonUtil.findObject((av3) it2.next(), "reloadContinuationItemsCommand");
            if (findObject != null) {
                if (SLOT_COMMENT_HEADER.equals(YouTubeJsonUtil.getString(findObject.v("slot")))) {
                    nv3 findObject2 = JsonUtil.findObject(findObject, "continuationItems", "commentsHeaderRenderer");
                    Preconditions.checkNonNullJson(findObject2, "commentsHeaderRenderer is null");
                    builder.createCommentBox((CommentSection.CreateCommentBox) this.mGson.n(findObject2.v("createRenderer"), CommentSection.CreateCommentBox.class)).countText(YouTubeJsonUtil.getString(findObject2.v("countText")));
                    nv3 findObject3 = JsonUtil.findObject(findObject2, "sortMenu", "sortFilterSubMenuRenderer");
                    if (findObject3 != null) {
                        builder.sortMenuText(YouTubeJsonUtil.getString(findObject3.v("title"))).sortMenus(YouTubeJsonUtil.parseList(this.mGson, findObject3.w("subMenuItems"), (String) null, CommentSection.SortMenu.class));
                    } else {
                        builder.sortMenus(Collections.emptyList());
                    }
                } else {
                    ou3 findArray2 = JsonUtil.findArray(findObject, "continuationItems");
                    if (findArray2 == null) {
                        builder.threads(PagedList.empty());
                    } else {
                        builder.threads(PagedList.create(YouTubeJsonUtil.parseListUnCatch(this.mGson, findArray2, "commentThreadRenderer", CommentThread.class), YouTubeJsonUtil.parseContinuationFromArray(findArray2, this.mGson)));
                    }
                }
            }
        }
        return youTubeResponse.buildAdapterResult(builder.build());
    }

    private PagedList<ContentCollection> parseContentCollectionList(av3 av3Var) {
        nv3 g = av3Var.g();
        Continuation continuation = getContinuation(g);
        ou3 w = g.w("contents");
        List nonNulls = YouTubeJsonUtil.nonNulls(YouTubeJsonUtil.parseList(this.mGson, w, (String) null, ContentCollection.class));
        if (continuation == null) {
            continuation = YouTubeJsonUtil.parseContinuationFromArray(w, this.mGson);
        }
        return new PagedList<>(nonNulls, continuation);
    }

    private <T> PagedList<T> parseContinuationItems(YouTubeResponse youTubeResponse, String str, Class<T> cls) {
        ou3 findArray = JsonUtil.findArray(youTubeResponse.getResponseNode(), "onResponseReceivedEndpoints", "appendContinuationItemsAction", "continuationItems");
        Preconditions.checkNonNullJson(findArray, "continuationItems is null");
        return PagedList.create(YouTubeJsonUtil.parseList(this.mGson, findArray, str, cls), YouTubeJsonUtil.parseContinuationFromArray(findArray, this.mGson));
    }

    private AdapterResult<PagedList<ContentCollection>> parseHomeContents(YouTubeResponse youTubeResponse, boolean z) throws IOException {
        return youTubeResponse.buildAdapterResult(this.mYoutubeResponseParser.parseHomeContents(youTubeResponse, z));
    }

    private AdapterResult<PagedList<ContentCollection>> parseHomeContentsMore(YouTubeResponse youTubeResponse) {
        av3 find = JsonUtil.find(youTubeResponse.getResponseNode(), "onResponseReceivedActions", "appendContinuationItemsAction", "continuationItems");
        if (find == null) {
            find = JsonUtil.find(youTubeResponse.getResponseNode(), "onResponseReceivedActions", "reloadContinuationItemsCommand", "continuationItems");
        }
        if (find == null) {
            find = JsonUtil.find(youTubeResponse.getResponseNode(), "onResponseReceivedEndpoints", "appendContinuationItemsAction", "continuationItems");
        }
        Preconditions.checkNonNullJson(find, "cannot find continuationItems!");
        ou3 f = find.f();
        Continuation parseContinuationFromArray = YouTubeJsonUtil.parseContinuationFromArray(f, this.mGson);
        if (parseContinuationFromArray != null) {
            f.t(f.size() - 1);
        }
        return youTubeResponse.buildAdapterResult(PagedList.create(YouTubeJsonUtil.parseList(this.mGson, f, (String) null, ContentCollection.class), parseContinuationFromArray));
    }

    private UserPlaylist parseMePlaylistContent(av3 av3Var) {
        String str;
        av3 find;
        UserPlaylist.UserPlaylistBuilder builder = UserPlaylist.builder();
        NavigationEndpoint navigationEndpoint = null;
        if (av3Var == null) {
            return null;
        }
        builder.playlists(PagedList.empty());
        nv3 g = av3Var.g();
        ou3 findArray = JsonUtil.findArray(g, "contents");
        if (findArray == null && (find = JsonUtil.find(g, "content")) != null) {
            findArray = new ou3();
            findArray.p(find);
        }
        if (findArray != null) {
            NavigationEndpoint navigationEndpoint2 = null;
            for (int i = 0; i < findArray.size(); i++) {
                nv3 g2 = findArray.r(i).g();
                nv3 x = g2.x("compactLinkRenderer");
                if (x == null) {
                    x = g2.x("compactPlaylistRenderer");
                }
                NavigationEndpoint buildNavigationEndpoint = buildNavigationEndpoint(x);
                ou3 findArray2 = JsonUtil.findArray(g2, "cards");
                if (findArray2 == null) {
                    findArray2 = JsonUtil.findArray(g2, "items");
                }
                if (findArray2 != null && findArray2.size() > 0) {
                    Iterator it2 = findArray2.iterator();
                    while (true) {
                        if (it2.hasNext()) {
                            nv3 g3 = ((av3) it2.next()).g();
                            String[] strArr = {"compactPlaylistRenderer", "playlistCardRenderer"};
                            int i2 = 0;
                            while (true) {
                                if (i2 < 2) {
                                    str = strArr[i2];
                                    if (g3 != null && g3.z(str)) {
                                        g3 = g3.x(str);
                                        continue;
                                        break;
                                    }
                                    i2++;
                                } else {
                                    str = null;
                                    continue;
                                    break;
                                }
                            }
                            if (g3 != null) {
                                if (buildNavigationEndpoint == null) {
                                    buildNavigationEndpoint = buildNavigationEndpoint(g3);
                                }
                                List<Playlist> parseList = YouTubeJsonUtil.parseList(this.mGson, findArray2, str, Playlist.class);
                                filterWatchLater(parseList);
                                builder.playlists(new PagedList<>(parseList, null));
                            }
                        }
                    }
                }
                navigationEndpoint2 = buildNavigationEndpoint;
            }
            navigationEndpoint = navigationEndpoint2;
        }
        if (navigationEndpoint != null && navigationEndpoint.getType() != PageType.CREATE_CHANNEL) {
            builder.libraryEndpoint(navigationEndpoint);
        }
        return builder.build();
    }

    private Account parseSelectedAccountFromResponse(YouTubeResponse youTubeResponse) {
        try {
            ou3 f = JsonUtil.find(JsonUtil.find(youTubeResponse.getResponseNode(), "menu", "multiPageMenuRenderer"), "sections").f();
            if (f != null && f.size() != 0) {
                return parseSelectedAccountItem(f);
            }
            return null;
        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }

    private Account parseSelectedAccountItem(ou3 ou3Var) {
        String str;
        String str2;
        Thumbnail thumbnail;
        av3 find;
        Iterator it2 = ou3Var.iterator();
        while (true) {
            if (!it2.hasNext()) {
                break;
            }
            av3 av3Var = (av3) it2.next();
            if (JsonUtil.find(av3Var, "accountItem", "isSelected").a()) {
                try {
                    str = JsonUtil.find(av3Var, "accountName", "simpleText").k();
                    try {
                        av3 find2 = JsonUtil.find(av3Var, "channelHandle", "simpleText");
                        if (find2 == null) {
                            str2 = "";
                        } else {
                            str2 = find2.k();
                        }
                        try {
                            find = JsonUtil.find(av3Var, "accountPhoto", "thumbnails");
                        } catch (Exception unused) {
                        }
                    } catch (Exception unused2) {
                        str2 = null;
                    }
                } catch (Exception unused3) {
                    str = null;
                    str2 = null;
                }
                if (find != null && find.f() != null && find.f().size() > 0) {
                    thumbnail = (Thumbnail) this.mGson.n(find.f().r(0), Thumbnail.class);
                    if (str != null && !str.trim().isEmpty()) {
                        return Account.builder().username(str).nickname(str2).avatar(thumbnail).build();
                    }
                }
                thumbnail = null;
                if (str != null) {
                    return Account.builder().username(str).nickname(str2).avatar(thumbnail).build();
                }
            }
        }
        return null;
    }

    private List<Thumbnail> parseThumbnail(av3 av3Var) {
        if (av3Var == null) {
            return Collections.emptyList();
        }
        try {
            return (List) this.mGson.o(av3Var, new TypeToken<List<Thumbnail>>() { // from class: com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter.2
            }.getType());
        } catch (JsonSyntaxException e) {
            e.printStackTrace();
            return Collections.emptyList();
        }
    }

    private UserPlaylist parseUserPlaylist(nv3 nv3Var) throws IOException {
        ou3 findArray = JsonUtil.findArray(nv3Var.x("content"), "contents");
        if (findArray == null || findArray.size() <= 0) {
            return null;
        }
        UserPlaylist parseMePlaylistContent = parseMePlaylistContent(findMePlaylistContent(findArray));
        if (isPlaylistItemEmpty(parseMePlaylistContent)) {
            Iterator it2 = findArray.iterator();
            while (it2.hasNext()) {
                parseMePlaylistContent = parseMePlaylistContent((av3) it2.next());
                if (!isPlaylistItemEmpty(parseMePlaylistContent)) {
                    break;
                }
            }
        }
        if (isPlaylistItemEmpty(parseMePlaylistContent)) {
            return null;
        }
        return parseMePlaylistContent;
    }

    private void parseVideoDetail(nv3 nv3Var, VideoWatchInfo.VideoWatchInfoBuilder videoWatchInfoBuilder) {
        Video.VideoBuilder builder = Video.builder();
        if (nv3Var.z("contents")) {
            builder.videoId(YouTubeJsonUtil.getString(nv3Var.v(IntentUtil.KEY_SNAPTUBE_VIDEO_ID)));
            ou3 w = nv3Var.w("contents");
            for (int i = 0; i < w.size(); i++) {
                nv3 g = w.r(i).g();
                if (g.z("slimVideoInformationRenderer")) {
                    nv3 x = g.x("slimVideoInformationRenderer");
                    builder.title(YouTubeJsonUtil.getString(x.v("title")));
                    builder.viewsTextShort(YouTubeJsonUtil.getString(x.v("collapsedSubtitle")));
                    builder.viewsTextLong(YouTubeJsonUtil.getString(x.v("expandedSubtitle")));
                } else if (g.z("slimOwnerRenderer")) {
                    builder.author(buildAuthorFromSlimOwner(g.x("slimOwnerRenderer")));
                }
            }
            videoWatchInfoBuilder.video(builder.build());
            return;
        }
        videoWatchInfoBuilder.description(YouTubeJsonUtil.getString(nv3Var.v(PubnativeAsset.DESCRIPTION)));
        builder.title(YouTubeJsonUtil.getString(nv3Var.v("title")));
        builder.viewsTextShort(YouTubeJsonUtil.getString(nv3Var.v("collapsedSubtitle")));
        builder.viewsTextLong(YouTubeJsonUtil.getString(nv3Var.v("expandedSubtitle")));
        builder.videoId(YouTubeJsonUtil.getString(nv3Var.v(IntentUtil.KEY_SNAPTUBE_VIDEO_ID)));
        nv3 findObject = JsonUtil.findObject(nv3Var, "owner", "slimOwnerRenderer");
        if (findObject != null) {
            builder.author(buildAuthorFromSlimOwner(findObject));
        }
        videoWatchInfoBuilder.video(builder.build());
    }

    private AdapterResult<VideoWatchInfo> parseWatchInfoAsMobile(YouTubeResponse youTubeResponse) throws IOException {
        PagedList<ContentCollection> pagedList;
        VideoWatchInfo.VideoWatchInfoBuilder builder = VideoWatchInfo.builder();
        ou3 findArray = JsonUtil.findArray(youTubeResponse.getResponseNode(), "contents", "contents");
        if (findArray != null) {
            Iterator it2 = findArray.iterator();
            while (it2.hasNext()) {
                nv3 g = ((av3) it2.next()).g();
                if (g.z("slimVideoMetadataSectionRenderer")) {
                    nv3 x = g.x("slimVideoMetadataSectionRenderer");
                    if (x != null) {
                        parseVideoDetail(x, builder);
                    }
                } else if (g.z("itemSectionRenderer")) {
                    nv3 g2 = g.v("itemSectionRenderer").g();
                    nv3 findObject = JsonUtil.findObject(g2, "contents", "slimVideoMetadataRenderer");
                    if (findObject != null) {
                        parseVideoDetail(findObject, builder);
                    } else if ("related-items".equals(YouTubeJsonUtil.getString(g2.v("sectionIdentifier")))) {
                        ContentCollection contentCollection = (ContentCollection) this.mGson.n(g, ContentCollection.class);
                        if (contentCollection != null) {
                            pagedList = PagedList.create(Collections.singletonList(contentCollection), contentCollection.getContinuation());
                        } else {
                            pagedList = null;
                        }
                        if (pagedList == null) {
                            pagedList = parseContentCollectionList(g2);
                        }
                        if (!pagedList.getItems().isEmpty()) {
                            builder.recommends(pagedList);
                            fillRecommendedVideos(builder, pagedList);
                        }
                    }
                } else {
                    g.z("commentSectionRenderer");
                }
            }
            builder.actions(VideoActions.builder().buttons(Collections.emptyList()).build());
            return youTubeResponse.buildAdapterResult(builder.build());
        }
        throw new IOException("parseWatchInfoAsMobile : Can not find contents node!!!");
    }

    private String performWebClientRequest(AbsWebClientRequest absWebClientRequest) throws IOException {
        gk6 doRequest = this.mEngine.doRequest(absWebClientRequest.build());
        if (doRequest.isSuccessful()) {
            return doRequest.a().string();
        }
        throw new HttpException(doRequest.f(), doRequest.v());
    }

    private Tab processTab(Tab tab, YouTubeResponse youTubeResponse, NavigationEndpoint navigationEndpoint) {
        List contents;
        if (tab.isSelected() && tab.getContents() != null) {
            if (tab.getEndpoint().getType() == PageType.CHANNEL || tab.getEndpoint().getType() == PageType.USER) {
                for (ContentCollection contentCollection : tab.getContents()) {
                    if (contentCollection.getLayoutStyle() == LayoutStyle.FEATURED && contentCollection.getType() == ContentCollection.ContentType.PLAYER && (contents = contentCollection.getContents(Video.class)) != null && contents.size() == 1) {
                        Video video = (Video) contents.get(0);
                        nv3 findObject = JsonUtil.findObject(youTubeResponse.getRootNode(), "playerResponse", "videoDetails");
                        if (findObject != null && video.getVideoId().equals(YouTubeJsonUtil.getString(findObject.v(IntentUtil.KEY_SNAPTUBE_VIDEO_ID)))) {
                            video.setThumbnails(YouTubeJsonUtil.parseList(this.mGson, JsonUtil.findArray(findObject, Format.Fields.THUMBNAIL, "thumbnails"), (String) null, Thumbnail.class));
                        } else {
                            ArrayList arrayList = new ArrayList(1);
                            arrayList.add(Thumbnail.builder().url(createDefaultCover(video.getVideoId())).build());
                            video.setThumbnails(arrayList);
                        }
                    }
                }
            }
            for (ContentCollection contentCollection2 : tab.getContents()) {
                if (contentCollection2 != null && contentCollection2.getContinuation() != null) {
                    contentCollection2.getContinuation().addRefererToToken(makePbjUrl(navigationEndpoint.getUrl()));
                }
            }
        }
        return tab;
    }

    private YouTubeResponse requestJson(String str, Continuation continuation, qp2 qp2Var) throws IOException {
        if (continuation == null) {
            return requestJson(str);
        }
        m73 m = m73.m(str);
        if (m != null) {
            m73.a k = m.k();
            k.e("ctoken", continuation.getToken()).e("continuation", continuation.getToken());
            if (continuation.getClickTrackingParams() != null) {
                k.e("itct", continuation.getClickTrackingParams());
            }
            return requestJson(k.f().toString(), qp2Var != null, qp2Var);
        }
        throw new IllegalArgumentException(str + " is not a valid url");
    }

    private String requestMobile(String str, qp2 qp2Var) throws IOException {
        di6.a newRequest = newRequest(m73.m(str).k().toString(), UserAgents.IPHONE, ClientSettings.Type.MOBILE);
        if (qp2Var != null) {
            newRequest.j(FirebasePerformance.HttpMethod.POST, qp2Var);
        }
        return requestString(newRequest.b());
    }

    private YouTubeResponse requestMobileJson(String str) throws IOException {
        return requestMobileJson(str, ClientSettings.Type.MOBILE, null);
    }

    private PagedList<Video> transformToVideoList(PagedList<ContentCollection> pagedList) {
        List contents;
        ArrayList arrayList = new ArrayList();
        for (ContentCollection contentCollection : pagedList.getItems()) {
            if (contentCollection.getType() == ContentCollection.ContentType.VIDEO && (contents = contentCollection.getContents(Video.class)) != null && !contents.isEmpty()) {
                arrayList.add((Video) contents.get(0));
            }
        }
        return PagedList.create(arrayList, pagedList.getContinuation());
    }

    private ServiceEndpoint updateAccountServiceEndpoint(YouTubeResponse youTubeResponse) throws IOException {
        av3 find;
        if (youTubeResponse == null) {
            youTubeResponse = requestJson(HOME_VIDEOS_URL, false, null, ClientSettings.Type.DESKTOP_NULL);
        }
        try {
            ou3 findArray = JsonUtil.findArray(youTubeResponse.getResponseNode(), "topbar", "desktopTopbarRenderer", "topbarButtons");
            if (findArray != null) {
                Iterator it2 = findArray.iterator();
                while (it2.hasNext()) {
                    av3 av3Var = (av3) it2.next();
                    av3 find2 = JsonUtil.find(av3Var, "topbarMenuButtonRenderer", "menuRequest");
                    if (find2 != null && (find = JsonUtil.find(av3Var, "signalServiceEndpoint")) != null && find.n()) {
                        nv3 g = find.g();
                        if (g.z("signal") && "GET_ACCOUNT_MENU".equals(g.v("signal").k())) {
                            return ServiceEndpoint.builder().data(find2.toString()).csn(youTubeResponse.getCsn()).sessionToken(youTubeResponse.getXsrfToken()).build();
                        }
                    }
                }
            }
        } catch (Exception unused) {
        }
        return null;
    }

    private void updateCookieValue(List<p51> list, p51 p51Var, String str) {
        q51 cookieJar = getCookieJar();
        list.remove(p51Var);
        list.add(new p51.a().b(p51Var.e()).d(p51Var.f()).g(p51Var.i()).h(p51Var.k()).j(str).a());
        cookieJar.saveFromResponse(m73.m("https://www.youtube.com"), list);
    }

    private void updateCountryCookie(String str) {
        p51 prefCookie;
        String str2;
        List<p51> youtubeCookies = getYoutubeCookies();
        if (youtubeCookies == null || youtubeCookies.size() == 0 || (prefCookie = CookieUtil.getPrefCookie(youtubeCookies)) == null) {
            return;
        }
        String o2 = prefCookie.o();
        if (o2.contains("&gl=")) {
            str2 = o2.replaceAll("gl=[\\w-_]*", "gl=" + str);
        } else {
            str2 = o2 + "&gl=" + str;
        }
        updateCookieValue(youtubeCookies, prefCookie, str2);
    }

    private void updateLanguageCookie(String str) {
        p51 prefCookie;
        String str2;
        List<p51> youtubeCookies = getYoutubeCookies();
        if (youtubeCookies == null || youtubeCookies.size() == 0 || (prefCookie = CookieUtil.getPrefCookie(youtubeCookies)) == null) {
            return;
        }
        String o2 = prefCookie.o();
        if (o2.contains("&hl=")) {
            str2 = o2.replaceAll("hl=[\\w-_]*", "hl=" + str);
        } else {
            str2 = o2 + "&hl=" + str;
        }
        updateCookieValue(youtubeCookies, prefCookie, str2);
    }

    private void updateSafetyModeCookie(boolean z) {
        p51 prefCookie;
        String buildPrefValue;
        List<p51> youtubeCookies = getYoutubeCookies();
        if (youtubeCookies == null || youtubeCookies.size() == 0 || (prefCookie = CookieUtil.getPrefCookie(youtubeCookies)) == null || (buildPrefValue = CookieUtil.buildPrefValue(prefCookie, z)) == null) {
            return;
        }
        updateCookieValue(youtubeCookies, prefCookie, buildPrefValue);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public ActionResult<Comment> addComment(ServiceEndpoint serviceEndpoint, String str) throws IOException {
        hk6 hk6Var;
        gk6 executeCommand = executeCommand(serviceEndpoint, Collections.singletonMap("commentText", str));
        if (executeCommand != null) {
            hk6Var = executeCommand.a();
        } else {
            hk6Var = null;
        }
        if (hk6Var != null) {
            String string = hk6Var.string();
            if (executeCommand.isSuccessful()) {
                nv3 g = parseJson(string).g();
                ActionResult.ActionResultBuilder feedbackText = ActionResult.builder().code(getActionCode(g)).feedbackText(YouTubeJsonUtil.getString(JsonUtil.find(g, "actionResult", "feedbackText")));
                av3 find = JsonUtil.find(g, "actions", "commentViewModel");
                av3 find2 = JsonUtil.find(g, "commentEntityPayload");
                Comment.CommentBuilder publishedTimeText = Comment.builder().commentId(YouTubeJsonUtil.getString(JsonUtil.find(find, "commentId"))).contentText(YouTubeJsonUtil.getString(JsonUtil.find(find2, "properties", "content"))).currentUserReplyThumbnail(parseThumbnail(JsonUtil.find(find2, "avatar", AppearanceType.IMAGE, "sources"))).publishedTimeText(YouTubeJsonUtil.getString(JsonUtil.find(find2, "publishedTime")));
                av3 find3 = JsonUtil.find(find2, "author");
                ArrayList arrayList = new ArrayList();
                arrayList.add(Thumbnail.builder().url(YouTubeJsonUtil.getString(JsonUtil.find(find3, "avatarThumbnailUrl"))).build());
                publishedTimeText.author(Author.builder().name(YouTubeJsonUtil.getString(JsonUtil.find(find3, "displayName"))).avatar(arrayList).navigationEndpoint((NavigationEndpoint) this.mGson.n(YouTubeJsonUtil.anyChild((nv3) find3, "profileCardEndpoint", "channelPageEndpoint"), NavigationEndpoint.class)).build());
                av3 find4 = JsonUtil.find(g, "engagementToolbarSurfaceEntityPayload");
                Button buildAddCommentReplyButton = buildAddCommentReplyButton(JsonUtil.find(JsonUtil.find(g, "commentSurfaceEntityPayload"), "replyButton"));
                Button buildAddCommentLikeButton = buildAddCommentLikeButton(find4, IconType.LIKE);
                publishedTimeText.replyButton(buildAddCommentReplyButton).likeButton(buildAddCommentLikeButton).dislikeButton(buildAddCommentLikeButton(find4, IconType.DISLIKE));
                return feedbackText.content(publishedTimeText.build()).build();
            }
            throw new IOException("execute reply command failed: " + string);
        }
        throw new IOException("execute reply command failed: no response");
    }

    public AdapterResult<PagedList<ContentCollection>> adjustResult(AdapterResult<PagedList<ContentCollection>> adapterResult) {
        List<Object> contents;
        AdapterResult<PagedList<ContentCollection>> deepCopy = deepCopy(adapterResult);
        List<ContentCollection> items = deepCopy.getData().getItems();
        List<ContentCollection> items2 = adapterResult.getData().getItems();
        items.clear();
        for (ContentCollection contentCollection : items2) {
            if (contentCollection.getType() != ContentCollection.ContentType.VIDEO) {
                items.add(contentCollection);
            } else {
                List contents2 = contentCollection.getContents(Object.class);
                if (contents2 != null && contents2.size() == 1) {
                    boolean z = false;
                    for (ContentCollection contentCollection2 : items) {
                        if (isNeedAdjust(contentCollection, contentCollection2) && (contents = contentCollection2.getContents()) != null) {
                            contents.add(contents2.get(0));
                            z = true;
                        }
                    }
                    if (!z) {
                        items.add(contentCollection);
                    }
                } else if (contents2 != null && contents2.size() > 1) {
                    items.add(contentCollection);
                }
            }
        }
        return deepCopy;
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public boolean checkLogin(String str) throws IOException {
        String str2;
        Matcher matcher = Pattern.compile("ytInitialData\\s*=\\s*(\\{.+?\\});").matcher(requestString(new di6.a().s("https://www.youtube.com").b()));
        if (matcher.find()) {
            ou3 findArray = JsonUtil.findArray(parseJson(matcher.group(1)), "responseContext", "serviceTrackingParams");
            if (findArray != null) {
                String findServiceParams = findServiceParams(findArray, "GUIDED_HELP", "logged_in");
                if (!TextUtils.isEmpty(findServiceParams)) {
                    return "1".equals(findServiceParams);
                }
                str2 = "logged_in param not find";
            } else {
                str2 = "serviceTrackingParams not find";
            }
        } else {
            str2 = "ytInitialData match fail";
        }
        throw new IOException("checkLogin fail, " + str2);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public ServiceEndpoint createAddToWatchLaterServiceEndpoint(String str) {
        ou3 ou3Var = new ou3();
        nv3 nv3Var = new nv3();
        nv3Var.t("addedVideoId", str);
        nv3Var.t("action", "ACTION_ADD_VIDEO");
        ou3Var.p(nv3Var);
        nv3 nv3Var2 = new nv3();
        nv3Var2.t("playlistId", "WL");
        nv3Var2.p("actions", ou3Var);
        nv3 nv3Var3 = new nv3();
        nv3 nv3Var4 = new nv3();
        nv3Var4.t("url", "/service_ajax");
        nv3Var4.q("sendPost", Boolean.TRUE);
        nv3Var4.t("apiUrl", "/youtubei/v1/browse/edit_playlist");
        nv3 nv3Var5 = new nv3();
        nv3Var5.p("webCommandMetadata", nv3Var4);
        nv3Var3.p("commandMetadata", nv3Var5);
        nv3Var3.p("playlistEditEndpoint", nv3Var2);
        return ServiceEndpoint.builder().type(CommandType.ADD_TO_WATCH_LATER).webCommandMetadata(WebCommandMetadata.builder().url("/service_ajax").apiUrl("/youtubei/v1/browse/edit_playlist").sendPost(true).build()).data(nv3Var3.toString()).build();
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public ServiceEndpoint createRemoveWatchLaterServiceEndpoint(String str) {
        ou3 ou3Var = new ou3();
        nv3 nv3Var = new nv3();
        nv3Var.t("removedVideoId", str);
        nv3Var.t("action", "ACTION_REMOVE_VIDEO_BY_VIDEO_ID");
        ou3Var.p(nv3Var);
        nv3 nv3Var2 = new nv3();
        nv3Var2.t("playlistId", "WL");
        nv3Var2.p("actions", ou3Var);
        nv3 nv3Var3 = new nv3();
        nv3 nv3Var4 = new nv3();
        nv3Var4.t("url", "/service_ajax");
        nv3Var4.q("sendPost", Boolean.TRUE);
        nv3Var4.t("apiUrl", "/youtubei/v1/browse/edit_playlist");
        nv3 nv3Var5 = new nv3();
        nv3Var5.p("webCommandMetadata", nv3Var4);
        nv3Var3.p("commandMetadata", nv3Var5);
        nv3Var3.p("playlistEditEndpoint", nv3Var2);
        return ServiceEndpoint.builder().type(CommandType.REMOVE_FROM_WATCH_LATER).webCommandMetadata(WebCommandMetadata.builder().url("/service_ajax").apiUrl("/youtubei/v1/browse/edit_playlist").sendPost(true).build()).data(nv3Var3.toString()).build();
    }

    public AdapterResult<PagedList<ContentCollection>> deepCopy(AdapterResult<PagedList<ContentCollection>> adapterResult) {
        b03 gson = GsonFactory.getGson();
        return (AdapterResult) gson.l(gson.x(adapterResult), new TypeToken<AdapterResult<PagedList<ContentCollection>>>() { // from class: com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter.1
        }.getType());
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public boolean executeCommand(ServiceEndpoint serviceEndpoint) throws IOException {
        gk6 executeCommand = executeCommand(serviceEndpoint, null);
        return executeCommand != null && executeCommand.isSuccessful();
    }

    public av3 findSectionListRenderer(YouTubeResponse youTubeResponse) {
        av3 find = JsonUtil.find(youTubeResponse.getResponseNode(), "sectionListRenderer");
        if (find == null) {
            return JsonUtil.find(youTubeResponse.getResponseNode(), "richGridRenderer");
        }
        return find;
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Account> getAccount() throws IOException {
        AdapterResult<Account> userAccount = getUserAccount();
        if (userAccount != null && userAccount.getData() != null && userAccount.getData().isValid()) {
            userAccount.getData().setPlaylists(PagedList.empty());
            try {
                AdapterResult<UserPlaylist> userPlaylist = getUserPlaylist();
                if (userPlaylist != null && userPlaylist.getData() != null) {
                    userAccount.getData().setPlaylists(userPlaylist.getData().getPlaylists());
                    userAccount.getData().setLibraryEndpoints(userPlaylist.getData().getLibraryEndpoints());
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
            return userAccount;
        }
        throw new RuntimeException("getAccount fail");
    }

    public Account getAccountByMobileHomePageV4() throws IOException {
        String m73Var = checkUrl("https://www.youtube.com/getAccountSwitcherEndpoint").k().f().toString();
        ClientSettings.Type type = ClientSettings.Type.DESKTOP;
        return parseSelectedAccountFromResponse(performRequest(newRequestBuilder(m73Var, type, true).d().b(), type));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<AuthorDetail> getAuthorDetail(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        String name;
        YouTubeResponse authorDetail = this.mEngine.getAuthorDetail(navigationEndpoint);
        nv3 g = authorDetail.getResponseNode().g();
        av3 find = JsonUtil.find(g, "onResponseReceivedActions", "navigateAction", "endpoint");
        if (find != null) {
            authorDetail = this.mEngine.getAuthorDetail(Endpoints.channelPath(((ServiceEndpoint) this.mGson.n(find, ServiceEndpoint.class)).getWebCommandMetadata().getUrl()));
            g = authorDetail.getResponseNode().g();
        }
        Author author = (Author) this.mGson.n((av3) ((Map.Entry) g.v("header").g().u().iterator().next()).getValue(), Author.class);
        if (author == null) {
            author = (Author) this.mGson.n(JsonUtil.find(g, "header", "contents", "topicChannelDetailsRenderer"), Author.class);
        }
        ArrayList arrayList = new ArrayList();
        ou3 findArray = JsonUtil.findArray(g, "contents", "tabs");
        if (findArray.size() == 1) {
            av3 r = findArray.r(0);
            Tab tab = (Tab) this.mGson.n(r, Tab.class);
            tab.setEndpoint(navigationEndpoint);
            if (TextUtils.isEmpty(tab.getTitle())) {
                if (author == null) {
                    name = null;
                } else {
                    name = author.getName();
                }
                tab.setTitle(name);
            }
            dealContinuation(r, tab);
            arrayList.add(processTab(tab, authorDetail, navigationEndpoint));
        } else {
            Iterator it2 = findArray.iterator();
            while (it2.hasNext()) {
                av3 av3Var = (av3) it2.next();
                Tab tab2 = (Tab) this.mGson.n(av3Var, Tab.class);
                if (tab2.getEndpoint() != null && tab2.getEndpoint().getType() != PageType.UNKNOWN) {
                    dealContinuation(av3Var, tab2);
                    arrayList.add(processTab(tab2, authorDetail, navigationEndpoint));
                }
            }
        }
        return authorDetail.buildAdapterResult(AuthorDetail.builder().author(author).tabs(arrayList).build());
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<List<ContentCollection>> getChannelsFeed() throws IOException {
        YouTubeResponse channelsFeed = this.mEngine.getChannelsFeed();
        av3 find = JsonUtil.find(channelsFeed.getResponseNode(), "sectionListRenderer");
        if (find == null) {
            return channelsFeed.buildAdapterResult(Collections.emptyList());
        }
        return channelsFeed.buildAdapterResult(parseContentCollectionList(find).getItems());
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<Comment>> getCommentReplies(@Nonnull Continuation continuation) throws IOException {
        YouTubeResponse commentReplies = this.mEngine.getCommentReplies(continuation);
        return commentReplies.buildAdapterResult(parseContinuationItems(commentReplies, "commentRenderer", Comment.class));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<CommentSection> getCommentSection(@Nonnull Continuation continuation) throws IOException {
        YouTubeResponse commentSection = this.mEngine.getCommentSection(continuation);
        nv3 findObject = JsonUtil.findObject(commentSection.getResponseNode(), "continuationContents", "itemSectionContinuation");
        if (findObject != null) {
            return parseCommentSection(commentSection, findObject);
        }
        return parseCommentSectionV2(commentSection);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<CommentThread>> getCommentThreads(@Nonnull Continuation continuation) throws IOException {
        YouTubeResponse commentThreads = this.mEngine.getCommentThreads(continuation);
        return commentThreads.buildAdapterResult(parseContinuationItems(commentThreads, "commentThreadRenderer", CommentThread.class));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public PagedList<ContentCollection> getFeedMusic(@Nullable Continuation continuation) throws IOException {
        return parseHomeContentsMore(this.mEngine.getFeedMusic(continuation)).getData();
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public List<FrameSet> getFrames(String str) throws IOException {
        return FrameSetParseHelper.parse(str, this.mEngine);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<List<FrameSet>> getFramesV2(String str) throws IOException {
        return AdapterResult.create(getFrames(str));
    }

    /* JADX WARN: Code restructure failed: missing block: B:3:0x0004, code lost:
        if (r2 != null) goto L4;
     */
    /* JADX WARN: Code restructure failed: missing block: B:4:0x0006, code lost:
        filterShortsIfNeed(r2.getData());
     */
    /* JADX WARN: Code restructure failed: missing block: B:6:0x0014, code lost:
        if (r2 == null) goto L5;
     */
    /* JADX WARN: Code restructure failed: missing block: B:8:0x0017, code lost:
        return r2;
     */
    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.snaptube.dataadapter.model.AdapterResult<com.snaptube.dataadapter.model.PagedList<com.snaptube.dataadapter.model.ContentCollection>> getHomeContents(com.snaptube.dataadapter.model.Continuation r2) throws java.io.IOException {
        /*
            r1 = this;
            com.snaptube.dataadapter.model.AdapterResult r2 = r1.getYTHome(r2)     // Catch: java.lang.Throwable -> L10
            if (r2 == 0) goto L17
        L6:
            java.lang.Object r0 = r2.getData()
            com.snaptube.dataadapter.model.PagedList r0 = (com.snaptube.dataadapter.model.PagedList) r0
            r1.filterShortsIfNeed(r0)
            goto L17
        L10:
            com.snaptube.dataadapter.model.AdapterResult r2 = r1.getTrending(r2)
            if (r2 == 0) goto L17
            goto L6
        L17:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter.getHomeContents(com.snaptube.dataadapter.model.Continuation):com.snaptube.dataadapter.model.AdapterResult");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Playlist> getMixList(String str, Continuation continuation) throws IOException {
        YouTubeResponse mixList = this.mEngine.getMixList(str, continuation);
        av3 find = JsonUtil.find(mixList.getResponseNode(), "contents");
        if (find != null) {
            nv3 findObject = JsonUtil.findObject(find, "playlist", "playlist");
            if (findObject != null) {
                return mixList.buildAdapterResult((Playlist) this.mGson.n(findObject, Playlist.class));
            }
            throw new IOException("cannot find playlist");
        }
        throw new IOException("cannot find contents");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<Author>> getMoreAuthors(@Nullable Continuation continuation) throws IOException {
        return loadMore("https://www.youtube.com/browse_ajax", continuation, null, Author.class);
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:19:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0081  */
    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.snaptube.dataadapter.model.AdapterResult<com.snaptube.dataadapter.model.PagedList<com.snaptube.dataadapter.model.Author>> getMoreChannels(com.snaptube.dataadapter.model.Continuation r7) throws java.io.IOException {
        /*
            r6 = this;
            r0 = 0
            java.lang.String r1 = "https://www.youtube.com/browse_ajax"
            com.snaptube.dataadapter.youtube.YouTubeResponse r1 = r6.requestJson(r1, r7, r0)     // Catch: java.lang.Exception -> L3e
            o.av3 r2 = r1.getResponseNode()     // Catch: java.lang.Exception -> L3e
            o.nv3 r2 = r2.g()     // Catch: java.lang.Exception -> L3e
            java.lang.String r3 = "continuationContents"
            o.nv3 r2 = r2.x(r3)     // Catch: java.lang.Exception -> L3e
            java.util.Set r2 = r2.u()     // Catch: java.lang.Exception -> L3e
            java.util.Iterator r2 = r2.iterator()     // Catch: java.lang.Exception -> L3e
            java.lang.Object r2 = r2.next()     // Catch: java.lang.Exception -> L3e
            java.util.Map$Entry r2 = (java.util.Map.Entry) r2     // Catch: java.lang.Exception -> L3e
            java.lang.Object r2 = r2.getValue()     // Catch: java.lang.Exception -> L3e
            o.av3 r2 = (o.av3) r2     // Catch: java.lang.Exception -> L3e
            o.nv3 r2 = r2.g()     // Catch: java.lang.Exception -> L3e
            java.lang.String r3 = "items"
            o.ou3 r3 = r2.w(r3)     // Catch: java.lang.Exception -> L3c
            if (r3 != 0) goto L5c
            java.lang.String r3 = "contents"
            o.ou3 r3 = r2.w(r3)     // Catch: java.lang.Exception -> L3c
            goto L5c
        L3c:
            r1 = move-exception
            goto L40
        L3e:
            r1 = move-exception
            r2 = r0
        L40:
            java.lang.String r3 = r7.getReferer()
            boolean r4 = com.snaptube.dataadapter.utils.TextUtils.isEmpty(r3)
            if (r4 != 0) goto Lb5
            com.snaptube.dataadapter.TraceContext.error(r1)
            r1.printStackTrace()
            com.snaptube.dataadapter.youtube.YouTubeResponse r1 = r6.requestJson(r3, r7, r0)
            o.av3 r3 = r6.findContinuationItems(r1)
            o.ou3 r3 = r3.f()
        L5c:
            if (r2 == 0) goto L65
            java.lang.String r4 = "continuations"
            o.av3 r2 = r2.v(r4)
            goto L6f
        L65:
            java.lang.String r2 = "continuationItemRenderer"
            java.lang.String[] r2 = new java.lang.String[]{r2}
            o.nv3 r2 = com.snaptube.dataadapter.utils.JsonUtil.findObject(r3, r2)
        L6f:
            if (r2 == 0) goto L7b
            o.b03 r0 = r6.mGson
            java.lang.Class<com.snaptube.dataadapter.model.Continuation> r4 = com.snaptube.dataadapter.model.Continuation.class
            java.lang.Object r0 = r0.n(r2, r4)
            com.snaptube.dataadapter.model.Continuation r0 = (com.snaptube.dataadapter.model.Continuation) r0
        L7b:
            java.util.List r2 = java.util.Collections.emptyList()
            if (r3 == 0) goto L99
            o.b03 r2 = r6.mGson
            java.lang.String r4 = "gridChannelRenderer"
            java.lang.Class<com.snaptube.dataadapter.model.Author> r5 = com.snaptube.dataadapter.model.Author.class
            java.util.List r2 = com.snaptube.dataadapter.youtube.YouTubeJsonUtil.parseList(r2, r3, r4, r5)
            boolean r4 = r2.isEmpty()
            if (r4 == 0) goto L99
            o.b03 r2 = r6.mGson
            java.lang.String r4 = "compactChannelRenderer"
            java.util.List r2 = com.snaptube.dataadapter.youtube.YouTubeJsonUtil.parseList(r2, r3, r4, r5)
        L99:
            if (r0 == 0) goto Lac
            java.lang.String r3 = r7.getReferer()
            boolean r3 = com.snaptube.dataadapter.utils.TextUtils.isEmpty(r3)
            if (r3 != 0) goto Lac
            java.lang.String r7 = r7.getReferer()
            r0.addRefererToToken(r7)
        Lac:
            com.snaptube.dataadapter.model.PagedList r7 = com.snaptube.dataadapter.model.PagedList.create(r2, r0)
            com.snaptube.dataadapter.model.AdapterResult r7 = r1.buildAdapterResult(r7)
            return r7
        Lb5:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.dataadapter.youtube.BaseYoutubeDataAdapter.getMoreChannels(com.snaptube.dataadapter.model.Continuation):com.snaptube.dataadapter.model.AdapterResult");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<Playlist>> getMorePlaylists(Continuation continuation) throws IOException {
        return loadMore("https://www.youtube.com/browse_ajax", continuation, null, Playlist.class);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<Video>> getMoreVideos(Continuation continuation) throws IOException {
        if (continuation != null) {
            if (continuation.isMusicHost()) {
                return AdapterResult.create(this.ytbMusicHomeParser.loadMoreVideos(continuation));
            }
            return loadMore("https://www.youtube.com/browse_ajax", continuation, null, Video.class);
        }
        throw new IllegalArgumentException("getMoreVideos: continuation == null");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<AuthorDetail> getMusicChannel(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return getAuthorDetail(navigationEndpoint);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Playlist> getMusicPlaylist(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return AdapterResult.create(this.ytbMusicHomeParser.getMusicPlaylist(navigationEndpoint));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Playlist> getPlaylist(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        Playlist playlist;
        YouTubeResponse playlist2 = this.mEngine.getPlaylist(navigationEndpoint);
        try {
            playlist = (Playlist) this.mGson.n(playlist2.getResponseNode(), Playlist.class);
        } catch (JsonSyntaxException unused) {
            playlist = (Playlist) this.mGson.n(JsonUtil.findObject(playlist2.getResponseNode(), "contents", "tabs", "sectionListRenderer", "itemSectionRenderer", "playlistVideoListRenderer"), Playlist.class);
        }
        if (playlist == null) {
            return getMixList(navigationEndpoint.getUrl(), null);
        }
        if (playlist.getVideos() != null && playlist.getVideos().getContinuation() != null) {
            playlist.getVideos().getContinuation().addRefererToToken(navigationEndpoint.getUrl());
        }
        return playlist2.buildAdapterResult(playlist);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public Map<String, Object> getRecommendDetail(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        ou3 ou3Var;
        String str;
        String str2;
        String str3;
        String str4;
        av3 find;
        String str5;
        String str6 = "runs";
        String str7 = "title";
        String str8 = IntentUtil.KEY_SNAPTUBE_VIDEO_ID;
        YouTubeResponse watchInfo = this.mEngine.getWatchInfo(navigationEndpoint);
        av3 find2 = JsonUtil.find(watchInfo.getResponseNode(), "contents");
        if (find2 != null) {
            HashMap hashMap = new HashMap();
            try {
                nv3 findObject = JsonUtil.findObject(find2, "videoPrimaryInfoRenderer");
                av3 find3 = JsonUtil.find(watchInfo.getRootNode(), "playerResponse", "videoDetails");
                hashMap.put("content_id", YouTubeJsonUtil.getString(JsonUtil.find(find3, IntentUtil.KEY_SNAPTUBE_VIDEO_ID)));
                hashMap.put(YTB_PLAY_AMOUNT, YouTubeJsonUtil.parseNumber(YouTubeJsonUtil.getString(JsonUtil.find(find3, "viewCount"))));
                String str9 = "simpleText";
                hashMap.put(YTB_LIKE_AMOUNT, YouTubeJsonUtil.parseNumber(YouTubeJsonUtil.getString(JsonUtil.find(findObject, "topLevelButtons", "label"))));
                hashMap.put(YTB_CHANNEL_TITLE, YouTubeJsonUtil.getString(JsonUtil.find(find3, "author")));
                hashMap.put(YTB_CHANNEL_ID, YouTubeJsonUtil.getString(JsonUtil.find(find3, "channelId")));
                av3 find4 = JsonUtil.find(find2, "playlist", "playlist");
                hashMap.put(YTB_PLAYLIST, YouTubeJsonUtil.getString(JsonUtil.find(find4, "title")));
                hashMap.put(YTB_PLAYLIST_ID, YouTubeJsonUtil.getString(JsonUtil.find(find4, "playlistId")));
                av3 find5 = JsonUtil.find(watchInfo.getRootNode(), "playerResponse", "microformat");
                if (find5 != null) {
                    hashMap.put(YTB_UPDATE_TIME, YouTubeJsonUtil.getString(JsonUtil.find(find5, "publishDate")));
                    if (YouTubeJsonUtil.getBoolean(JsonUtil.find(find5, "isFamilySafe"))) {
                        str5 = "family_safe";
                    } else {
                        str5 = "not_family_safe";
                    }
                    hashMap.put(YTB_ISFAMILYSAFE, str5);
                }
                ou3 jsonArrayOrNull = YouTubeJsonUtil.getJsonArrayOrNull(JsonUtil.find(findObject, "superTitleLink", "runs"));
                if (jsonArrayOrNull != null) {
                    StringBuilder sb = new StringBuilder();
                    for (int i = 0; i < jsonArrayOrNull.size(); i++) {
                        String string = YouTubeJsonUtil.getString(jsonArrayOrNull.r(i).g().v("text"));
                        if (!TextUtils.isBlank(string)) {
                            sb.append("<");
                            sb.append(string);
                            sb.append(">");
                        }
                    }
                    hashMap.put("video_classify_tag", sb.toString());
                }
                nv3 findObject2 = JsonUtil.findObject(find2, "secondaryResults", "secondaryResults");
                if (findObject2 != null) {
                    ou3 w = findObject2.w("results");
                    if (!haveCompactVideoRenderNode(w) && (find = JsonUtil.find(findObject2, "itemSectionRenderer", "contents")) != null && find.l()) {
                        w = find.f();
                    }
                    nv3 nv3Var = new nv3();
                    nv3 nv3Var2 = new nv3();
                    nv3 nv3Var3 = new nv3();
                    nv3 nv3Var4 = new nv3();
                    nv3 nv3Var5 = new nv3();
                    int i2 = 0;
                    while (i2 < w.size()) {
                        av3 v = w.r(i2).g().v("compactVideoRenderer");
                        av3 find6 = JsonUtil.find(v, "shortBylineText", str6);
                        if (v != null && find6 != null) {
                            String valueOf = String.valueOf(i2);
                            nv3Var.p(valueOf, v.g().v(str8));
                            ou3Var = w;
                            str3 = str9;
                            str4 = str6;
                            str = str7;
                            str2 = str8;
                            nv3Var2.p(valueOf, new sv3(YouTubeJsonUtil.getSubString(JsonUtil.find(v, str7, str3), 0, 50)));
                            nv3Var3.p(valueOf, new sv3(String.valueOf(YouTubeJsonUtil.parseNumber(YouTubeJsonUtil.getString(JsonUtil.find(v, "viewCountText", str3))))));
                            nv3Var4.p(valueOf, JsonUtil.find(find6, "browseEndpoint", "browseId"));
                            nv3Var5.p(valueOf, new sv3(YouTubeJsonUtil.getSubString(JsonUtil.find(find6, "text"), 0, 50)));
                        } else {
                            ou3Var = w;
                            str = str7;
                            str2 = str8;
                            str3 = str9;
                            str4 = str6;
                        }
                        if (nv3Var.size() == 10) {
                            break;
                        }
                        i2++;
                        str6 = str4;
                        str7 = str;
                        str8 = str2;
                        str9 = str3;
                        w = ou3Var;
                    }
                    hashMap.put(YOUTUBE_RECOMMEND_CONTENT_ID, nv3Var.toString());
                    hashMap.put(YOUTUBE_RECOMMEND_CONTENT_TITLE, nv3Var2.toString());
                    hashMap.put(YOUTUBE_RECOMMEND_TOTAL_VIEWS, nv3Var3.toString());
                    hashMap.put(YOUTUBE_RECOMMEND_CHANNEL_ID, nv3Var4.toString());
                    hashMap.put(YOUTUBE_RECOMMEND_CHANNEL_TITLE, nv3Var5.toString());
                }
            } catch (Throwable unused) {
            }
            return hashMap;
        }
        throw new IOException("cannot find contents");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public boolean getSafeMode() throws IOException {
        return getSafetyModeValue(getCookieJar());
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Settings> getSettings() throws IOException {
        ClientSettings updateClientSettings = updateClientSettings(ClientSettings.Type.MOBILE);
        YouTubeResponse requestMobileJson = requestMobileJson(SETTINGS_URL);
        nv3 g = requestMobileJson.getResponseNode().g();
        SettingOption<Boolean> build = SettingOption.builder().choice(SettingChoice.builder().booleanValue(Boolean.TRUE).name("ON").build()).choice(SettingChoice.builder().booleanValue(Boolean.FALSE).name("OFF").build()).value(Boolean.valueOf(getSafetyModeValue(getCookieJar()))).type(SettingOptionType.SAFETY_MODE).extraData(Constants.XSRF_TOKEN, requestMobileJson.getXsrfToken()).build();
        if (m73.m(SETTINGS_URL) != null) {
            String innerTubeContextHl = updateClientSettings.getInnerTubeContextHl();
            String requestDomain = updateClientSettings.getRequestDomain();
            if (requestDomain != null) {
                requestDomain = requestDomain.toUpperCase();
            }
            List parseList = YouTubeJsonUtil.parseList(this.mGson, YouTubeJsonUtil.findFirstNodeByChildKeyValue(g, "itemId", SettingOptionType.LANGUAGE.itemId).w("items"), "settingMenuItemRenderer", SettingChoice.class);
            List parseList2 = YouTubeJsonUtil.parseList(this.mGson, YouTubeJsonUtil.findFirstNodeByChildKeyValue(g, "itemId", SettingOptionType.COUNTRY.itemId).w("items"), "settingMenuItemRenderer", SettingChoice.class);
            Iterator it2 = parseList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                SettingChoice settingChoice = (SettingChoice) it2.next();
                if (settingChoice.getStringValue().equalsIgnoreCase(innerTubeContextHl)) {
                    innerTubeContextHl = settingChoice.getStringValue();
                    break;
                }
            }
            return requestMobileJson.buildAdapterResult(Settings.builder().safetyMode(build).country(SettingOption.builder().type(SettingOptionType.COUNTRY).value(requestDomain).choices(parseList2).extraData(Constants.XSRF_TOKEN, requestMobileJson.getXsrfToken()).build()).language(SettingOption.builder().type(SettingOptionType.LANGUAGE).value(innerTubeContextHl).choices(parseList).extraData(Constants.XSRF_TOKEN, requestMobileJson.getXsrfToken()).build()).build());
        }
        throw new RuntimeException("parse settings url failed");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<Video>> getSubscriptionVideos() throws IOException {
        return AdapterResult.create(transformToVideoList(getSubscriptionVideosV2()));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public PagedList<ContentCollection> getSubscriptionVideosV2() throws IOException {
        PagedList<ContentCollection> pagedList;
        YouTubeResponse subscriptionVideos = this.mEngine.getSubscriptionVideos();
        nv3 findObject = JsonUtil.findObject(subscriptionVideos.getResponseNode(), "contents", "tabs", "sectionListRenderer");
        if (findObject == null) {
            findObject = JsonUtil.findObject(subscriptionVideos.getResponseNode(), "contents", "tabs", "richGridRenderer");
        }
        if (findObject != null) {
            pagedList = parseContentCollectionList(findObject);
            if (pagedList.getContinuation() != null) {
                pagedList.getContinuation().addSessionMeta(SUBSCRIPTION_FEED_FLAG, Boolean.TRUE);
                pagedList.getContinuation().addRefererToToken(SUBSCRIPTION_VIDEOS_URL);
            }
        } else {
            pagedList = null;
        }
        if (pagedList == null) {
            return PagedList.empty();
        }
        return pagedList;
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<Author>> getSubscriptions() throws IOException {
        Continuation continuation;
        YouTubeResponse subscriptions = this.mEngine.getSubscriptions();
        ou3 findArray = JsonUtil.findArray(subscriptions.getResponseNode(), "sectionListRenderer", "contents", "items");
        List parseList = YouTubeJsonUtil.parseList(this.mGson, findArray, "channelRenderer", Author.class);
        if (findArray == null || parseList.isEmpty()) {
            parseList = YouTubeJsonUtil.parseList(this.mGson, JsonUtil.findArray(subscriptions.getResponseNode(), "tabs", "sectionListRenderer", "itemSectionRenderer", "contents"), "channelListItemRenderer", Author.class);
        }
        av3 find = JsonUtil.find(subscriptions.getResponseNode(), "sectionListRenderer", "continuations");
        if (find == null) {
            continuation = null;
        } else {
            continuation = (Continuation) this.mGson.n(find, Continuation.class);
        }
        if (continuation != null) {
            continuation.addSessionMeta(SUBSCRIPTION_AUTHORS_FEED_FLAG, Boolean.TRUE);
            continuation.addRefererToToken(SUBSCRIPTION_VIDEOS_URL);
        }
        return subscriptions.buildAdapterResult(new PagedList(parseList, continuation));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<ContentCollection>> getTrending(Continuation continuation) throws IOException {
        boolean z;
        YouTubeResponse trending = this.mEngine.getTrending(continuation);
        if (continuation != null) {
            z = true;
        } else {
            z = false;
        }
        return parseHomeContents(trending, z);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Account> getUserAccount() throws IOException {
        Account account;
        try {
            account = getAccountByMobileHomePageV4();
        } catch (Exception e) {
            if (e instanceof InterruptedIOException) {
                return null;
            }
            TraceContext.error(e);
            account = null;
        }
        if (isInvalidAccount(account)) {
            try {
                account = getAccountByMobileHomePageV3();
            } catch (Exception e2) {
                if (e2 instanceof InterruptedIOException) {
                    return null;
                }
                TraceContext.error(e2);
            }
        }
        if (isInvalidAccount(account)) {
            try {
                account = getAccountByMobileHomePageV2();
            } catch (Exception e3) {
                if (e3 instanceof InterruptedIOException) {
                    return null;
                }
                TraceContext.error(e3);
            }
        }
        if (isInvalidAccount(account)) {
            try {
                AdapterResult<Account> accountByDesktop = getAccountByDesktop();
                if (accountByDesktop != null) {
                    account = accountByDesktop.getData();
                }
            } catch (Exception e4) {
                if (e4 instanceof InterruptedIOException) {
                    return null;
                }
                TraceContext.error(e4);
            }
        }
        if (isInvalidAccount(account)) {
            try {
                account = getAccountByMobileHomePage();
            } catch (Exception e5) {
                if (e5 instanceof InterruptedIOException) {
                    return null;
                }
                TraceContext.error(e5);
            }
        }
        if (!isInvalidAccount(account)) {
            if (account.getUsername() == null) {
                account.setUsername(account.getNickname());
            }
            sAccount = account;
            return AdapterResult.builder().data(account).build();
        }
        throw new RuntimeException("getUserAccount fail");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<UserPlaylist> getUserPlaylist() throws IOException {
        YouTubeResponse youTubeResponse;
        ou3 ou3Var;
        UserPlaylist parseUserPlaylist;
        nv3 nv3Var = null;
        try {
            youTubeResponse = requestMobileJson(ACCOUNT_AJAX_URL);
            try {
                ou3Var = JsonUtil.findArray(youTubeResponse.getResponseNode(), "tabs");
                try {
                    if (JsonUtil.isEmpty(ou3Var)) {
                        youTubeResponse = requestMobileJson(ACCOUNT_AJAX_URL, ClientSettings.Type.MOBILE_NULL, null);
                        ou3Var = JsonUtil.findArray(youTubeResponse.getResponseNode(), "tabs");
                    }
                    if (JsonUtil.isEmpty(ou3Var)) {
                        youTubeResponse = requestMobileJson(ACCOUNT_AJAX_URL, ClientSettings.Type.MOBILE, new qp2.a().c());
                        ou3Var = JsonUtil.findArray(youTubeResponse.getResponseNode(), "tabs");
                    }
                    e = null;
                } catch (IOException e) {
                    e = e;
                    if (e instanceof InterruptedIOException) {
                        return null;
                    }
                } catch (Exception e2) {
                    e = e2;
                }
            } catch (IOException e3) {
                e = e3;
                ou3Var = null;
            } catch (Exception e4) {
                e = e4;
                ou3Var = null;
            }
        } catch (IOException e5) {
            e = e5;
            youTubeResponse = null;
            ou3Var = null;
        } catch (Exception e6) {
            e = e6;
            youTubeResponse = null;
            ou3Var = null;
        }
        if (ou3Var == null && youTubeResponse == null && e != null) {
            if (e instanceof IOException) {
                throw ((IOException) e);
            }
            throw new RuntimeException(e.getMessage(), e);
        }
        if (ou3Var != null) {
            for (int i = 0; i < ou3Var.size(); i++) {
                nv3Var = ou3Var.r(i).g().x("tabRenderer");
                if (nv3Var.v("selected").a()) {
                    break;
                }
            }
        }
        if (nv3Var != null && (parseUserPlaylist = parseUserPlaylist(nv3Var)) != null) {
            return AdapterResult.builder().data(parseUserPlaylist).build();
        }
        if (youTubeResponse.getResponseNode() != null) {
            TraceContext.http(youTubeResponse.getResponseNode().toString());
        } else {
            TraceContext.log("response.getResponseNode() is null");
        }
        throw new YouTubeDataAdapterException("getUserPlaylist fail", new RuntimeException("getUserPlaylist fail"), TraceContext.getItems());
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<PagedList<Video>> getWatchHistory() throws IOException {
        YouTubeResponse watchHistory = this.mEngine.getWatchHistory();
        return watchHistory.buildAdapterResult(YouTubeJsonUtil.parseVideoList(JsonUtil.findObject(watchHistory.getResponseNode(), "tabs", "content", "sectionListRenderer", "itemSectionRenderer"), this.mGson));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<WatchHistory> getWatchHistoryWithActions() throws IOException {
        Continuation continuation;
        YouTubeResponse watchHistoryWithActions = this.mEngine.getWatchHistoryWithActions();
        PagedList<Video> pagedList = null;
        Continuation continuation2 = null;
        List<Button> nonNulls = YouTubeJsonUtil.nonNulls(YouTubeJsonUtil.parseList(this.mGson, JsonUtil.findArray(watchHistoryWithActions.getResponseNode(), "contents", "browseFeedActionsRenderer", "contents"), (String) null, Button.class));
        Iterator<Button> it2 = nonNulls.iterator();
        while (it2.hasNext()) {
            Button next = it2.next();
            if (next.getText() == null || next.getDefaultServiceEndpoint() == null) {
                it2.remove();
            }
        }
        ou3 findArray = JsonUtil.findArray(watchHistoryWithActions.getResponseNode(), "tabs", "content", "sectionListRenderer", "contents");
        if (findArray != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            for (int i = 0; i < findArray.size(); i++) {
                av3 r = findArray.r(i);
                nv3 findObject = JsonUtil.findObject(r, "itemSectionRenderer");
                if (findObject != null) {
                    PagedList<Video> parseVideoList = YouTubeJsonUtil.parseVideoList(findObject, this.mGson);
                    if (parseVideoList.isNotEmpty()) {
                        for (Video video : parseVideoList.getItems()) {
                            if (video != null) {
                                linkedHashMap.put(video.getVideoId(), video);
                            }
                        }
                    }
                } else if (r.n() && r.g().v("continuationItemRenderer") != null && (continuation = (Continuation) this.mGson.n(r, Continuation.class)) != null) {
                    continuation2 = continuation;
                }
            }
            pagedList = PagedList.create(new ArrayList(linkedHashMap.values()), continuation2);
        } else {
            nv3 findObject2 = JsonUtil.findObject(watchHistoryWithActions.getResponseNode(), "tabs", "content", "sectionListRenderer", "itemSectionRenderer");
            if (findObject2 != null) {
                pagedList = YouTubeJsonUtil.parseVideoList(findObject2, this.mGson);
            }
        }
        if (pagedList != null && pagedList.getContinuation() != null) {
            pagedList.getContinuation().addRefererToToken(HISTORY_URL);
        }
        return watchHistoryWithActions.buildAdapterResult(WatchHistory.builder().videoList(pagedList).buttons(nonNulls).build());
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<VideoWatchInfo> getWatchInfo(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        String str;
        String str2;
        String str3;
        String str4;
        av3 v;
        nv3 findObject;
        nv3 findObject2;
        av3 v2;
        String str5;
        Iterator it2;
        String str6;
        YouTubeResponse watchInfo = this.mEngine.getWatchInfo(navigationEndpoint);
        String str7 = "contents";
        av3 find = JsonUtil.find(watchInfo.getResponseNode(), "contents");
        if (find != null) {
            nv3 findObject3 = JsonUtil.findObject(find, "videoPrimaryInfoRenderer");
            nv3 findObject4 = JsonUtil.findObject(find, "videoSecondaryInfoRenderer");
            if (findObject3 == null) {
                return parseWatchInfoAsMobile(watchInfo);
            }
            VideoWatchInfo.VideoWatchInfoBuilder builder = VideoWatchInfo.builder();
            Video video = (Video) this.mGson.n(findObject3, Video.class);
            nv3 findObject5 = JsonUtil.findObject(watchInfo.getRootNode(), "playerResponse", "playbackTracking");
            String str8 = "baseUrl";
            if (findObject5 == null) {
                str = "contents";
                str2 = "baseUrl";
            } else {
                ArrayList arrayList = new ArrayList();
                String randomString = RandomUtil.randomString(16);
                Iterator it3 = findObject5.u().iterator();
                while (it3.hasNext()) {
                    Map.Entry entry = (Map.Entry) it3.next();
                    if (((av3) entry.getValue()).n()) {
                        it2 = it3;
                        if (((av3) entry.getValue()).g().z(str8)) {
                            str6 = str8;
                            str5 = str7;
                            arrayList.add(((Tracking) this.mGson.n((av3) entry.getValue(), Tracking.class)).withName((String) entry.getKey()).withCpn(randomString).withVer(2));
                            str7 = str5;
                            it3 = it2;
                            str8 = str6;
                        } else {
                            str5 = str7;
                        }
                    } else {
                        str5 = str7;
                        it2 = it3;
                    }
                    str6 = str8;
                    str7 = str5;
                    it3 = it2;
                    str8 = str6;
                }
                str = str7;
                str2 = str8;
                if (!arrayList.isEmpty()) {
                    builder.trackings(arrayList);
                    String parseYoutubeVideoId = YtbUtil.parseYoutubeVideoId(navigationEndpoint.getUrl());
                    if (parseYoutubeVideoId != null) {
                        this.trackCache.put(parseYoutubeVideoId, arrayList);
                    }
                }
            }
            video.setNavigationEndpoint(navigationEndpoint);
            Author author = (Author) this.mGson.n(JsonUtil.find(find, "videoOwnerRenderer"), Author.class);
            av3 find2 = JsonUtil.find(find, "videoSecondaryInfoRenderer", "subscribeButton");
            if (find2 != null) {
                author.setSubscribeButton((SubscribeButton) this.mGson.n(find2, SubscribeButton.class));
            }
            String string = YouTubeJsonUtil.getString(JsonUtil.find(findObject4, "dateText"));
            if (TextUtils.isEmpty(string)) {
                string = YouTubeJsonUtil.getString(JsonUtil.find(findObject3, "dateText"));
            }
            video.setPublishTime(string);
            video.setAuthor(author);
            builder.video(video);
            if (findObject4 != null && (v2 = findObject4.v(PubnativeAsset.DESCRIPTION)) != null) {
                str3 = YouTubeJsonUtil.getString(v2);
            } else {
                str3 = null;
            }
            if (TextUtils.isEmpty(str3) && (findObject2 = JsonUtil.findObject(watchInfo.getRootNode(), "playerResponse", "videoDetails")) != null) {
                str3 = YouTubeJsonUtil.getString(findObject2.v("shortDescription"));
            }
            if (TextUtils.isEmpty(str3) && (findObject = JsonUtil.findObject(watchInfo.getRootNode(), "microformat", "playerMicroformatRenderer")) != null) {
                str3 = YouTubeJsonUtil.getString(findObject.v(PubnativeAsset.DESCRIPTION));
            }
            if (findObject4 != null && TextUtils.isEmpty(str3) && (v = findObject4.v("attributedDescription")) != null && v.n()) {
                str3 = YouTubeJsonUtil.getString(v.g().v("content"));
            }
            builder.description(str3);
            if (findObject3.z("viewCount")) {
                av3 v3 = findObject3.v("viewCount");
                video.setViewsTextLong(YouTubeJsonUtil.getString(JsonUtil.find(v3, "viewCount")));
                video.setViews(YouTubeJsonUtil.parseNumber(video.getViewsTextLong()).longValue());
                video.setViewsTextShort(YouTubeJsonUtil.getString(JsonUtil.find(v3, "shortViewCount")));
            }
            av3 find3 = JsonUtil.find(find, "playlist", "playlist");
            if (find3 != null) {
                builder.playlist((Playlist) this.mGson.n(find3, Playlist.class));
            }
            nv3 findObject6 = JsonUtil.findObject(find, "secondaryResults", "secondaryResults");
            if (findObject6 != null) {
                ou3 w = findObject6.w("results");
                List parseList = YouTubeJsonUtil.parseList(this.mGson, w, (String) null, ContentCollection.class);
                Continuation continuation = getContinuation(findObject6);
                if (continuation == null) {
                    continuation = YouTubeJsonUtil.parseContinuationFromArray(w, this.mGson);
                }
                PagedList<ContentCollection> create = PagedList.create(parseList, continuation);
                builder.recommends(create);
                fillRecommendedVideos(builder, create);
            }
            builder.actions((VideoActions) this.mGson.n(findObject3.v("videoActions"), VideoActions.class));
            ou3 findArray = JsonUtil.findArray(find, "results", str);
            if (findArray != null) {
                Iterator it4 = findArray.iterator();
                while (true) {
                    if (!it4.hasNext()) {
                        break;
                    }
                    av3 find4 = JsonUtil.find((av3) it4.next(), "itemSectionRenderer");
                    if ("comment-item-section".equals(YouTubeJsonUtil.getString(JsonUtil.find(find4, "sectionIdentifier")))) {
                        av3 find5 = JsonUtil.find(find4, "continuations");
                        if (find5 == null) {
                            find5 = JsonUtil.find(find4, "continuationItemRenderer");
                        }
                        builder.commentContinuation((Continuation) this.mGson.n(find5, Continuation.class));
                    }
                }
            }
            ou3 findArray2 = JsonUtil.findArray(watchInfo.getRootNode(), "playerResponse", "captions", "playerCaptionsTracklistRenderer", "captionTracks");
            if (findArray2 != null) {
                Iterator it5 = findArray2.iterator();
                while (it5.hasNext()) {
                    av3 av3Var = (av3) it5.next();
                    if (av3Var.n()) {
                        str4 = str2;
                        if (av3Var.g().z(str4)) {
                            CaptionTrack captionTrack = (CaptionTrack) this.mGson.n(av3Var, CaptionTrack.class);
                            change2VttFmt(captionTrack);
                            builder.captionTrack(captionTrack);
                        }
                    } else {
                        str4 = str2;
                    }
                    str2 = str4;
                }
            }
            return watchInfo.buildAdapterResult(builder.build());
        }
        throw new IOException("cannot find contents");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Playlist> getWatchLater() throws IOException {
        return getPlaylist(Endpoints.playlist("WL"));
    }

    public YoutubeResponseParser getYoutubeResponseParser() {
        return this.mYoutubeResponseParser;
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public PagedList<ContentCollection> getYtbMusicHome(@Nullable Continuation continuation) throws IOException {
        return this.ytbMusicHomeParser.extract(continuation);
    }

    public YouTubeResponse loadAccountWithNewApi(String str) throws IOException {
        m73.a k = checkUrl(str).k();
        ClientSettings.Type type = ClientSettings.Type.DESKTOP;
        ClientSettings ensureClientSettings = ensureClientSettings(type);
        k.e("key", ensureClientSettings.getInnertubeApiKey());
        di6.a newRequestBuilder = newRequestBuilder(k.f().toString(), type, true);
        addJsonPostData(newRequestBuilder, ClientParams.builder(ensureClientSettings).userAgent(UserAgents.DESKTOP).build().toJson());
        return performRequest(newRequestBuilder.b(), type);
    }

    public <T> AdapterResult<PagedList<T>> loadMore(String str, Continuation continuation, qp2 qp2Var, Class<T> cls) throws IOException {
        String str2;
        Continuation parseContinuationFromArray;
        if (continuation != null) {
            str2 = continuation.getReferer();
        } else {
            str2 = null;
        }
        YouTubeResponse loadMore = this.mEngine.loadMore(str, continuation, qp2Var);
        List arrayList = new ArrayList();
        nv3 x = loadMore.getResponseNode().g().x("continuationContents");
        boolean z = true;
        if (x != null) {
            nv3 g = ((av3) ((Map.Entry) x.u().iterator().next()).getValue()).g();
            parseContinuationFromArray = (Continuation) this.mGson.n(g.v("continuations"), Continuation.class);
            ou3 w = g.w("contents");
            if (w == null) {
                w = g.w("items");
            }
            if (w == null) {
                w = g.w("results");
            }
            if (!continuation.isMetaTrue(SUBSCRIPTION_FEED_FLAG) && !SUBSCRIPTION_VIDEOS_URL.equals(str) && !SUBSCRIPTION_VIDEOS_URL.equals(str2)) {
                z = false;
            }
            if (z && parseContinuationFromArray != null) {
                continuation.addSessionMeta(SUBSCRIPTION_FEED_FLAG, Boolean.TRUE);
            }
            boolean isMetaTrue = continuation.isMetaTrue(SUBSCRIPTION_AUTHORS_FEED_FLAG);
            if (isMetaTrue && parseContinuationFromArray != null) {
                parseContinuationFromArray.addSessionMeta(SUBSCRIPTION_FEED_FLAG, Boolean.TRUE);
            }
            if (cls == Author.class && isMetaTrue) {
                arrayList = YouTubeJsonUtil.parseList(this.mGson, JsonUtil.findArray(w, "items"), "channelRenderer", cls);
            } else {
                for (int i = 0; i < w.size(); i++) {
                    if (cls == Video.class && z) {
                        arrayList.add(this.mGson.n(YouTubeJsonUtil.transformSubscriptionVideoElement(w.r(i)), cls));
                    } else {
                        nv3 g2 = w.r(i).g();
                        if (cls != ContentCollection.class || (!g2.z("richItemRenderer") && !g2.z("compactPlaylistRenderer") && !g2.z("compactVideoRenderer") && !g2.z("compactRadioRenderer"))) {
                            g2 = ((av3) ((Map.Entry) g2.u().iterator().next()).getValue()).g();
                        }
                        arrayList.add(this.mGson.n(g2, cls));
                    }
                }
            }
        } else {
            av3 findContinuationItems = findContinuationItems(loadMore);
            Preconditions.checkNonNullJson(findContinuationItems, "cannot find continuationItems!");
            ou3 f = findContinuationItems.f();
            parseContinuationFromArray = YouTubeJsonUtil.parseContinuationFromArray(f, this.mGson);
            if (parseContinuationFromArray != null) {
                f.t(f.size() - 1);
            }
            List<ContentCollection> parseList = YouTubeJsonUtil.parseList(this.mGson, f, (String) null, ContentCollection.class);
            if (cls == ContentCollection.class) {
                arrayList = parseList;
            } else if (parseList.size() > 0) {
                for (ContentCollection contentCollection : parseList) {
                    List<T> contents = contentCollection.getContents(cls);
                    if (contents != null && contents.size() != 0) {
                        arrayList.addAll(contents);
                    }
                }
            }
        }
        if (parseContinuationFromArray != null && !TextUtils.isEmpty(str2)) {
            parseContinuationFromArray.addRefererToToken(str2);
        }
        if (parseContinuationFromArray != null && parseContinuationFromArray.getMeta(Constants.XSRF_TOKEN) == null) {
            parseContinuationFromArray.addSessionMeta(Constants.XSRF_TOKEN, loadMore.getXsrfToken());
        }
        return loadMore.buildAdapterResult(new PagedList(arrayList, parseContinuationFromArray));
    }

    @Override // com.snaptube.dataadapter.youtube.YouTubeRequester
    public av3 parseJson(gk6 gk6Var) throws IOException {
        int indexOf;
        hk6 a = gk6Var.a();
        if (a != null) {
            String string = a.string();
            TraceContext.http(string);
            if (string.charAt(0) != '[' && string.charAt(0) != '{' && (indexOf = string.indexOf(39)) > 0) {
                string = string.substring(indexOf + 1);
            }
            return parseJson(string);
        }
        throw new YouTubeResponseException("Body is null");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public ReelWatchInfo reelItemWatch(String str, String str2, boolean z) throws IOException {
        return (ReelWatchInfo) this.mGson.n(new qv3().b(performWebClientRequest(new ReelItemWatchRequest(ensureClientSettings(ClientSettings.Type.DESKTOP), str, str2, z))), ReelWatchInfo.class);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<ReelWatchInfo> reelItemWatchV2(String str, String str2, Boolean bool) throws IOException {
        return AdapterResult.create(reelItemWatch(str, str2, bool.booleanValue()));
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public PagedList<ReelCommand> reelWatchList(String str) throws IOException {
        return YouTubeJsonUtil.parseShortSequence(new qv3().b(performWebClientRequest(new ReelWatchSequenceRequest(ensureClientSettings(ClientSettings.Type.DESKTOP), str))).g(), this.mGson);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public boolean track(String str) throws IOException {
        return executeRequest(newRequest(str, ClientSettings.Type.DESKTOP).b()).isSuccessful();
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public boolean trackPlayback(String str) throws IOException {
        String str2;
        boolean z;
        m73 m = m73.m(str);
        if (m != null) {
            str2 = YtbUtil.parseYoutubeVideoId(str);
        } else {
            str2 = str;
        }
        if (m != null && !str.contains("shorts")) {
            z = false;
        } else {
            z = true;
        }
        if (str2 != null) {
            for (Tracking tracking : getPlaybackTracking(str2)) {
                if ("videostatsPlaybackUrl".equals(tracking.getName())) {
                    return track(baseShortTrackBuilder(tracking, z).f().toString());
                }
            }
            throw new IOException("cannot find videostatsPlaybackUrl");
        }
        throw new NullPointerException("id is null sourceUrl:" + str);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public boolean trackWatchTime(String str, String str2, String str3) throws IOException {
        String str4;
        boolean z;
        m73 m = m73.m(str);
        if (m != null) {
            str4 = YtbUtil.parseYoutubeVideoId(str);
        } else {
            str4 = str;
        }
        if (m != null && !str.contains("shorts")) {
            z = false;
        } else {
            z = true;
        }
        for (Tracking tracking : getPlaybackTracking(str4)) {
            if ("videostatsWatchtimeUrl".equals(tracking.getName())) {
                return track(baseShortTrackBuilder(tracking, z).N("st", str2).N("et", getValidEt(str3, tracking.getUrl())).N(RemoteConfigConstants$ResponseFieldKey.STATE, "playing").f().toString());
            }
        }
        throw new IOException("cannot find videostatsWatchtimeUrl");
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public void updateSafeMode(boolean z) throws IOException {
        updateSafetyModeCookie(z);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public AdapterResult<Boolean> updateSetting(SettingOption settingOption) throws IOException {
        int i = AnonymousClass3.$SwitchMap$com$snaptube$dataadapter$model$SettingOptionType[settingOption.getType().ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    updateCountryCookie(String.valueOf(settingOption.getValue()));
                }
            } else {
                updateLanguageCookie(String.valueOf(settingOption.getValue()));
            }
        } else {
            updateSafetyModeCookie(((Boolean) settingOption.getValue()).booleanValue());
        }
        updateClientSettings(ClientSettings.Type.MOBILE);
        updateClientSettings(ClientSettings.Type.DESKTOP);
        updateClientSettings(ClientSettings.Type.DESKTOP_MUSIC);
        return AdapterResult.builder().data(Boolean.TRUE).build();
    }

    private di6.a newRequest(String str, String str2, ClientSettings.Type type) throws IOException {
        return newRequest(str, type).a(Headers.USER_AGENT, str2);
    }

    private YouTubeResponse requestMobileJson(String str, ClientSettings.Type type, qp2 qp2Var) throws IOException {
        String aVar = m73.m(str).k().r("m.youtube.com").e("itct", ensureClientSettings(type).getIdentityToken()).toString();
        ClientSettings.Type type2 = ClientSettings.Type.MOBILE;
        di6.a newRequest = newRequest(aVar, UserAgents.IPHONE, type2);
        if (qp2Var != null) {
            newRequest.j(FirebasePerformance.HttpMethod.POST, qp2Var);
        }
        return performRequest(newRequest.b(), type2);
    }

    @Override // com.snaptube.dataadapter.IBaseYouTubeDataAdapter
    public boolean track(Tracking tracking) throws IOException {
        String url = tracking.getUrl();
        String cpn = tracking.getCpn();
        int ver = tracking.getVer();
        return track(url + "&cpn=" + cpn + "&ver=" + ver);
    }

    private gk6 executeCommand(ServiceEndpoint serviceEndpoint, Map<String, Object> map) throws IOException {
        return executeCommand(serviceEndpoint, map, ClientSettings.Type.DESKTOP);
    }

    private gk6 executeCommand(ServiceEndpoint serviceEndpoint, Map<String, Object> map, ClientSettings.Type type) throws IOException {
        return this.mEngine.executeCommand(serviceEndpoint, map, type);
    }

    private YouTubeResponse requestJson(String str) throws IOException {
        return requestJson(str, false, (qp2) null);
    }

    private YouTubeResponse requestJson(String str, boolean z, qp2 qp2Var) throws IOException {
        return requestJson(str, z, qp2Var, ClientSettings.Type.DESKTOP);
    }

    private YouTubeResponse requestJson(String str, boolean z, qp2 qp2Var, ClientSettings.Type type) throws IOException {
        di6.a newRequest = newRequest(str, UserAgents.DESKTOP, type);
        if (z) {
            newRequest.j(FirebasePerformance.HttpMethod.POST, qp2Var);
        }
        return performRequest(newRequest.b(), type);
    }
}
