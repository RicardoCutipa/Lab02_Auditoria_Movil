package com.snaptube.dataadapter.youtube.engine;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.model.BrowseEndpoint;
import com.snaptube.dataadapter.model.ClientParams;
import com.snaptube.dataadapter.model.Continuation;
import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.ServiceEndpoint;
import com.snaptube.dataadapter.model.WebCommandMetadata;
import com.snaptube.dataadapter.utils.ForceRestrictModeUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.StringUnicodeUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.ClientSettings;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.dataadapter.youtube.Endpoints;
import com.snaptube.dataadapter.youtube.Headers;
import com.snaptube.dataadapter.youtube.SessionStore;
import com.snaptube.dataadapter.youtube.UserAgents;
import com.snaptube.dataadapter.youtube.YouTubeJsonUtil;
import com.snaptube.dataadapter.youtube.YouTubeResponse;
import com.snaptube.plugin.HostConfigType;
import com.vungle.ads.internal.ui.AdActivity;
import java.io.IOException;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.annotation.Nonnull;
import javax.annotation.Nullable;
import o.av3;
import o.di6;
import o.ee5;
import o.gk6;
import o.m73;
import o.nv3;
import o.ou3;
import o.qp2;
import o.qv3;
/* loaded from: classes3.dex */
abstract class BaseDataAdapter extends BaseDataEngine implements YoutubeDataEngine {
    private static final Set<String> FILTERS = new HashSet<String>() { // from class: com.snaptube.dataadapter.youtube.engine.BaseDataAdapter.1
        {
            add(StringUnicodeUtil.unicodeStr2String("\\u97f3\\u4e50"));
            add("Music");
            add(StringUnicodeUtil.unicodeStr2String("\\u645\\u648\\u633\\u64a\\u642\\u649"));
            add(StringUnicodeUtil.unicodeStr2String("\\u004d\\u00fa\\u0073\\u0069\\u0063\\u0061"));
        }
    };
    private static final String HOME_VIDEOS_URL = "https://www.youtube.com?pbj=1";
    private static final String SERVICE_AJAX = "/service_ajax";

    /* renamed from: com.snaptube.dataadapter.youtube.engine.BaseDataAdapter$2  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass2 {
        static final /* synthetic */ int[] $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type;

        static {
            int[] iArr = new int[ClientSettings.Type.values().length];
            $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type = iArr;
            try {
                iArr[ClientSettings.Type.DESKTOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[ClientSettings.Type.MOBILE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[ClientSettings.Type.MOBILE_NULL.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[ClientSettings.Type.DESKTOP_NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public BaseDataAdapter(ee5 ee5Var, SessionStore sessionStore) {
        super(ee5Var, sessionStore);
    }

    private nv3 addJsonParamsFromMap(nv3 nv3Var, Map<String, Object> map) {
        if (nv3Var != null && map != null) {
            for (Map.Entry<String, Object> entry : map.entrySet()) {
                String key = entry.getKey();
                Object value = entry.getValue();
                if (key != null && value != null) {
                    if (value instanceof String) {
                        nv3Var.t(key, (String) value);
                    } else if (value instanceof Boolean) {
                        nv3Var.q(key, (Boolean) value);
                    } else if (value instanceof Number) {
                        nv3Var.s(key, (Number) value);
                    } else if (value instanceof av3) {
                        nv3Var.p(key, (av3) value);
                    }
                }
            }
        }
        return nv3Var;
    }

    private String buildRequestBody(BrowseEndpoint browseEndpoint, ClientSettings clientSettings) throws IOException {
        nv3 nv3Var = new nv3();
        nv3 nv3Var2 = new nv3();
        nv3Var2.t("hl", clientSettings.getHl());
        nv3Var2.t("gl", clientSettings.getGl());
        nv3Var2.t("clientName", "WEB");
        nv3Var2.t("originalUrl", "https://www.youtube.com");
        nv3Var2.t("platform", "DESKTOP");
        nv3Var2.t("clientVersion", clientSettings.getClientVersion());
        nv3Var.p(HostConfigType.CLIENT, nv3Var2);
        nv3 nv3Var3 = new nv3();
        nv3Var3.q("lockedSafetyMode", Boolean.FALSE);
        nv3Var.p("user", nv3Var3);
        nv3 nv3Var4 = new nv3();
        nv3Var4.p("internalExperimentFlags", new ou3());
        nv3Var4.q("useSsl", Boolean.TRUE);
        nv3Var.p(AdActivity.REQUEST_KEY_EXTRA, nv3Var4);
        nv3 nv3Var5 = new nv3();
        nv3Var5.p("context", nv3Var);
        nv3Var5.t("browseId", browseEndpoint.getBrowseId());
        nv3Var5.t(SnapAdConstants.KEY_PARAMS, browseEndpoint.getParams());
        return nv3Var5.toString();
    }

    private nv3 changeCommentRequestBody(nv3 nv3Var, av3 av3Var) {
        av3 v = nv3Var.v("action");
        if (v == null) {
            return nv3Var;
        }
        ou3 ou3Var = new ou3();
        ou3Var.p(v);
        nv3 nv3Var2 = new nv3();
        try {
            nv3Var2.p("clickTrackingParams", nv3Var.v("clientActions").f().r(0).g().v("clickTrackingParams"));
            nv3 g = av3Var.g();
            g.p("clickTracking", nv3Var2);
            nv3Var.p("actions", ou3Var);
            nv3Var.p("context", g);
            nv3Var.A("clientActions");
            nv3Var.A("action");
        } catch (Exception unused) {
        }
        return nv3Var;
    }

    private String getUrl(String str) {
        return "https://www.youtube.com/youtubei/v1/browse?key=" + str + "&prettyPrint=false";
    }

    public String buildCompleteUrl(String str, @Nullable Continuation continuation) {
        String str2;
        if (str.startsWith("/")) {
            if (getClientType() == ClientSettings.Type.DESKTOP) {
                str2 = "https://www.youtube.com";
            } else {
                str2 = Constants.MOBILE_BASE_URL;
            }
            return str2 + str;
        }
        return str;
    }

    public di6 buildRequest(BrowseEndpoint browseEndpoint) throws IOException {
        ClientSettings ensureClientSettings = ensureClientSettings(ClientSettings.Type.MOBILE);
        di6.a aVar = new di6.a();
        aVar.s(getUrl(ensureClientSettings.getInnertubeApiKey()));
        aVar.a(Headers.USER_AGENT, UserAgents.DESKTOP);
        addAuthorization(aVar);
        addJsonPostData(aVar, buildRequestBody(browseEndpoint, ensureClientSettings));
        return aVar.b();
    }

    public YouTubeResponse doRequest(String str) throws IOException {
        return doRequest(str, null, null);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public gk6 executeCommand(ServiceEndpoint serviceEndpoint, Map<String, Object> map, ClientSettings.Type type) throws IOException {
        Map.Entry entry;
        String url = serviceEndpoint.getWebCommandMetadata().getUrl();
        if (!TextUtils.isEmpty(url) && !SERVICE_AJAX.equalsIgnoreCase(url)) {
            m73.a k = m73.m(JsonUtil.absUrl(HOME_VIDEOS_URL, url)).k();
            Iterator it2 = new qv3().b(serviceEndpoint.getData()).g().u().iterator();
            while (true) {
                if (it2.hasNext()) {
                    entry = (Map.Entry) it2.next();
                    if (!((String) entry.getKey()).equals("clickTrackingParams") && !((String) entry.getKey()).equals("commandMetadata") && ((av3) entry.getValue()).n()) {
                        break;
                    }
                } else {
                    entry = null;
                    break;
                }
            }
            if (entry == null) {
                return null;
            }
            k.e("name", (String) entry.getKey());
            if (type == ClientSettings.Type.MOBILE) {
                k.r(Constants.MOBILE_HOST);
            }
            qp2.a aVar = new qp2.a();
            ClientSettings ensureClientSettings = ensureClientSettings(type);
            aVar.a("sej", serviceEndpoint.getData());
            if (!TextUtils.isEmpty(ensureClientSettings.getCsn())) {
                aVar.a("csn", ensureClientSettings.getCsn());
            }
            if (!TextUtils.isEmpty(ensureClientSettings.getXsrfToken())) {
                aVar.a("session_token", ensureClientSettings.getXsrfToken());
            }
            if (map != null) {
                for (Map.Entry<String, Object> entry2 : map.entrySet()) {
                    aVar.a(entry2.getKey(), String.valueOf(entry2.getValue()));
                }
            }
            return executeRequestWithCheck(newRequestBuilder(k.f().toString(), type).k(aVar.c()).b());
        }
        return executeCommandWithApiUrl(serviceEndpoint, map, type);
    }

    public gk6 executeCommandWithApiUrl(ServiceEndpoint serviceEndpoint, Map<String, Object> map, ClientSettings.Type type) throws IOException {
        boolean z;
        String apiUrl = serviceEndpoint.getWebCommandMetadata().getApiUrl();
        if (TextUtils.isEmpty(apiUrl)) {
            apiUrl = tryGetApiUrlFromData(serviceEndpoint.getData());
        }
        m73.a k = checkUrl("https://www.youtube.com" + apiUrl).k();
        ClientSettings ensureClientSettings = ensureClientSettings(getClientType());
        k.e("key", ensureClientSettings.getInnertubeApiKey());
        nv3 g = new qv3().b(serviceEndpoint.getData()).g();
        nv3 nv3Var = new nv3();
        boolean equals = "/youtubei/v1/feedback".equals(apiUrl);
        boolean z2 = false;
        if (!apiUrl.startsWith("/youtubei/v1/like") && !apiUrl.startsWith("/youtubei/v1/comment/perform_comment_action")) {
            z = false;
        } else {
            z = true;
        }
        z2 = (apiUrl.startsWith("/youtubei/v1/comment") || apiUrl.startsWith("/youtubei/v1/comment/create_comment")) ? true : true;
        for (Map.Entry entry : g.u()) {
            String str = (String) entry.getKey();
            if (!str.equals("clickTrackingParams") && !str.equals("commandMetadata") && ((av3) entry.getValue()).n()) {
                for (Map.Entry entry2 : ((av3) entry.getValue()).g().u()) {
                    if (equals && "feedbackToken".equals(entry2.getKey())) {
                        ou3 ou3Var = new ou3();
                        ou3Var.p((av3) entry2.getValue());
                        nv3Var.p("feedbackTokens", ou3Var);
                    } else if ("commands".equals(entry2.getKey()) && z) {
                        nv3 findObject = JsonUtil.findObject((av3) entry.getValue(), "likeEndpoint");
                        if (findObject != null) {
                            for (Map.Entry entry3 : findObject.u()) {
                                nv3Var.p((String) entry3.getKey(), (av3) entry3.getValue());
                            }
                        }
                    } else {
                        nv3Var.p((String) entry2.getKey(), (av3) entry2.getValue());
                    }
                }
            }
        }
        addJsonParamsFromMap(nv3Var, map);
        av3 context = ClientParams.builder(ensureClientSettings).userAgent(getUserAgent()).build().getContext();
        nv3Var.p("context", context);
        if (z2) {
            nv3Var = changeCommentRequestBody(nv3Var, context);
        }
        di6.a newRequestBuilder = newRequestBuilder(k.f().toString(), getClientType(), true);
        addJsonPostData(newRequestBuilder, nv3Var.toString());
        return executeRequestWithCheck(newRequestBuilder.b());
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getAuthorDetail(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return doRequest(navigationEndpoint.getUrl());
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getChannelsFeed() throws IOException {
        return doRequest(Constants.PATH_GUIDE_BUILDER);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getCommentReplies(@Nonnull Continuation continuation) throws IOException {
        return loadMore(null, continuation, null);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getCommentSection(@Nonnull Continuation continuation) throws IOException {
        return loadMore(null, continuation, null);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getCommentThreads(@Nonnull Continuation continuation) throws IOException {
        return loadMore(null, continuation, null);
    }

    public YouTubeResponse getFeedMusicInternal(@Nullable Continuation continuation) throws IOException {
        if (continuation == null) {
            YouTubeResponse homeContents = getHomeContents(null);
            av3 find = JsonUtil.find(homeContents.getResponseNode(), "contents", "twoColumnBrowseResultsRenderer");
            if (find == null) {
                find = JsonUtil.find(homeContents.getResponseNode(), "contents", "singleColumnBrowseResultsRenderer");
            }
            Iterator it2 = JsonUtil.findArray(find, "tabRenderer", "content", "richGridRenderer", "header", "feedFilterChipBarRenderer", "contents").iterator();
            while (it2.hasNext()) {
                av3 av3Var = (av3) it2.next();
                String string = YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "chipCloudChipRenderer", "text"));
                if (!TextUtils.isEmpty(string) && FILTERS.contains(string)) {
                    String string2 = YouTubeJsonUtil.getString(JsonUtil.find(av3Var, "chipCloudChipRenderer", "navigationEndpoint", "continuationCommand", BidResponsed.KEY_TOKEN));
                    if (!TextUtils.isEmpty(string2)) {
                        Continuation continuation2 = new Continuation();
                        continuation2.setToken(string2);
                        return loadMoreWithBrowseApi("https://www.youtube.com/youtubei/v1/browse?force_restrict_mode=1", continuation2);
                    }
                }
            }
            String engineName = getEngineName();
            throw new IOException("can not find music filter in " + engineName);
        }
        return loadMoreWithBrowseApi("https://www.youtube.com/youtubei/v1/browse?force_restrict_mode=1", continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getMixList(String str, Continuation continuation) throws IOException {
        return doRequest(str, continuation, null);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getPlaylist(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return doRequest(navigationEndpoint.getUrl());
    }

    @Override // com.snaptube.dataadapter.youtube.YouTubeRequester
    public String getSapisid() {
        return this.sessionStore.findCookieValue("SAPISID");
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getSubscriptionVideos() throws IOException {
        return doRequest(Constants.PATH_SUBSCRIPTION_VIDEOS);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getSubscriptions() throws IOException {
        return doRequest(Constants.PATH_CHANNELS);
    }

    @Override // com.snaptube.dataadapter.youtube.YouTubeRequester
    public String getUserAgent() {
        if (AnonymousClass2.$SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[getClientType().ordinal()] != 1) {
            return UserAgents.IPHONE;
        }
        return UserAgents.DESKTOP;
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getWatchHistory() throws IOException {
        return getWatchHistoryWithActions();
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getWatchHistoryWithActions() throws IOException {
        return doRequest(Constants.PATH_HISTORY);
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getWatchInfo(@Nonnull NavigationEndpoint navigationEndpoint) throws IOException {
        return doRequest(navigationEndpoint.getUrl());
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse getWatchLater() throws IOException {
        return doRequest(Endpoints.playlist("WL").getUrl());
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public YouTubeResponse loadMore(@Nullable String str, @Nonnull Continuation continuation, @Nullable qp2 qp2Var) throws IOException {
        String str2;
        boolean z;
        WebCommandMetadata webCommandMetadata = continuation.getWebCommandMetadata();
        if (webCommandMetadata != null) {
            str2 = webCommandMetadata.getApiUrl();
        } else {
            str2 = null;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = Constants.PATH_V1_BROWSE;
        }
        if (str != null) {
            z = str.contains(Constants.QUERY_FORCE_RESTRICT_MODE);
        } else {
            z = false;
        }
        try {
            return loadMoreWithBrowseApi(ForceRestrictModeUtil.buildLoadMoreUrl("https://www.youtube.com" + str2, z), continuation);
        } catch (Exception e) {
            if (str != null && str.contains(Constants.RELATED_AJAX_URL)) {
                return loadMoreWithBrowseApi(ForceRestrictModeUtil.buildLoadMoreUrl("https://www.youtube.com/youtubei/v1/next", z), continuation);
            }
            if (!TextUtils.isEmpty(str)) {
                return doRequest(str, continuation, qp2Var);
            }
            throw new IllegalArgumentException("https://www.youtube.com" + str2 + " - loadMore url is empty", e);
        }
    }

    public YouTubeResponse loadMoreWithBrowseApi(String str, Continuation continuation) throws IOException {
        return requestWithBrowseApi(str, continuation, null, null);
    }

    @Override // com.snaptube.dataadapter.youtube.YouTubeRequester
    public di6.a newRequestBuilder(String str, ClientSettings.Type type) throws IOException {
        return newRequestBuilder(str, type, false);
    }

    public di6 onBuildRequest(String str, @Nullable Continuation continuation, @Nullable qp2 qp2Var) throws IOException {
        m73.a k = checkUrl(str).k();
        if (continuation != null) {
            k.e("ctoken", continuation.getToken()).e("continuation", continuation.getToken());
            if (continuation.getClickTrackingParams() != null) {
                k.e("itct", continuation.getClickTrackingParams());
            }
        }
        di6.a t = new di6.a().t(k.f());
        ensureClientSettings(getClientType()).inject(t);
        t.a(Headers.USER_AGENT, getUserAgent());
        if (qp2Var != null) {
            t.k(qp2Var);
        }
        return t.b();
    }

    public String onInterceptUrl(String str, @Nullable Continuation continuation) {
        return buildCompleteUrl(str, continuation);
    }

    @Override // com.snaptube.dataadapter.youtube.YouTubeRequester
    public av3 parseJson(String str) {
        Matcher matcher = Pattern.compile("ytInitialData\\s*=\\s*(\\{.+?\\});").matcher(str);
        if (matcher.find()) {
            str = matcher.group(1);
        }
        return super.parseJson(str);
    }

    public YouTubeResponse requestWithBrowseApi(String str, Continuation continuation, String str2, String str3) throws IOException {
        String str4;
        m73.a k = checkUrl(onInterceptUrl(str, continuation)).k();
        di6.a newRequestBuilder = newRequestBuilder(k.f().toString(), getClientType(), true);
        ClientSettings ensureClientSettings = ensureClientSettings(getClientType());
        k.e("key", ensureClientSettings.getInnertubeApiKey());
        if (continuation != null) {
            str4 = continuation.getToken();
        } else {
            str4 = null;
        }
        addJsonPostData(newRequestBuilder, ClientParams.builder(ensureClientSettings).userAgent(getUserAgent()).continuation(str4).browseId(str2).params(str3).build().toJson());
        return performRequest(newRequestBuilder.b(), getClientType());
    }

    public String tryGetApiUrlFromData(String str) {
        if (!TextUtils.isEmpty(str)) {
            return YouTubeJsonUtil.getString(JsonUtil.find(new qv3().b(str), "commandMetadata", "webCommandMetadata", "apiUrl"));
        }
        throw new RuntimeException("tryGetApiUrlFromData, data == null");
    }

    public YouTubeResponse doRequest(String str, @Nullable Continuation continuation, @Nullable qp2 qp2Var) throws IOException {
        return performRequest(onBuildRequest(onInterceptUrl(str, continuation), continuation, qp2Var), getClientType());
    }

    @Override // com.snaptube.dataadapter.youtube.YouTubeRequester
    public di6.a newRequestBuilder(String str, ClientSettings.Type type, boolean z) throws IOException {
        di6.a a = new di6.a().s(str).a(Headers.USER_AGENT, getUserAgent());
        ensureClientSettings(type).inject(a);
        if (z) {
            addAuthorization(a);
        }
        return a;
    }

    @Override // com.snaptube.dataadapter.youtube.engine.BaseDataEngine, com.snaptube.dataadapter.youtube.engine.YoutubeDataEngine
    public gk6 doRequest(di6 di6Var) throws IOException {
        return executeRequest(di6Var);
    }
}
