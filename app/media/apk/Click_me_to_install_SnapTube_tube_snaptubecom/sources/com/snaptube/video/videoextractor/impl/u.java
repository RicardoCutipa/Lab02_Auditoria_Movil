package com.snaptube.video.videoextractor.impl;

import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.video.videoextractor.ExtractException;
import com.snaptube.video.videoextractor.model.VideoInfo;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.bg4;
import o.do8;
import o.fu7;
import o.gz8;
import o.h08;
import o.kc7;
import o.l51;
import o.la2;
import o.oq7;
import o.ss3;
import o.t51;
import o.tq1;
import o.uw3;
import o.zb8;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import org.jsoup.Jsoup;
import org.jsoup.nodes.Document;
import org.jsoup.nodes.Element;
import org.jsoup.select.Elements;
/* loaded from: classes4.dex */
public class u extends kc7 {
    public static final Pattern m = Pattern.compile("(/[^/]+/status/\\d+)\\?.*=\\d+.*");
    public static final Pattern n = Pattern.compile("/([^/]+)/status/(\\d+)(?:/(?:video|photo)(?:/(\\d))?)?/?(?:\\?.*)?");

    /* renamed from: o  reason: collision with root package name */
    public static final Pattern f495o = Pattern.compile("/v/([a-zA-Z0-9-]+)");
    public static final Pattern p = Pattern.compile("document.cookie\\s+=\\s+decodeURIComponent\\(\"gt=(\\d+);");
    public static final Pattern q = Pattern.compile("\\/(\\d+x\\d+)\\/");
    public static final Pattern r = Pattern.compile("error status (403|٤٠٣) Forbidden");
    public final c h;
    public final c i;
    public final c j;
    public final c k;
    public String l;

    /* loaded from: classes4.dex */
    public class b extends c {
        public b() {
            super();
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public List a(String str) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(new HttpHeader(HttpHeader.KEY_REFERER, str));
            arrayList.add(new HttpHeader(HttpHeader.KEY_ACCEPT, "application/json"));
            arrayList.add(new HttpHeader("User-Agent", "Googlebot"));
            return arrayList;
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String b() {
            return "cdn_syn_api";
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String e(String str) {
            return "https://cdn.syndication.twimg.com/tweet-result?id=" + str + "&token=" + fu7.a(str);
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public JSONArray i(String str, String str2) {
            return new JSONObject(str).getJSONArray("mediaDetails");
        }
    }

    /* loaded from: classes4.dex */
    public abstract class c {
        public boolean a = false;
        public Map b;

        public c() {
        }

        public List a(String str) {
            String str2;
            List t = gz8.t(str, d());
            if (u.this.Y(this.b)) {
                str2 = "Bearer AAAAAAAAAAAAAAAAAAAAANRILgAAAAAAnNwIzUejRCOuH5E6I8xnZz4puTs%3D1Zv7ttfk8LF81IUq16cHjhLTvJu4FA33AGWWjCpTnA";
            } else {
                str2 = "Bearer AAAAAAAAAAAAAAAAAAAAAIK1zgAAAAAA2tUWuhGZ2JceoId5GwYWU5GspY4%3DUq7gzFoCZs1QfwGoVdvSac3IniczZEYXIcDyumCauIXpcAPorE";
            }
            t.add(new HttpHeader("authorization", str2));
            t.add(new HttpHeader("referer", str));
            String str3 = (String) this.b.get(SiteExtractLog.INFO_COOKIE);
            if (!h08.b(str3)) {
                t.add(new HttpHeader("x-csrf-token", t51.d(str3, "ct0")));
            }
            return t;
        }

        public abstract String b();

        public JSONArray c(String str) {
            try {
                String k = k(e(str));
                try {
                    return i(k, str);
                } catch (JSONException e) {
                    if (g(k)) {
                        return f(h(k), str, k);
                    }
                    throw new ExtractException("parse media list fail ", e);
                }
            } catch (IOException e2) {
                if (u.r.matcher(e2.getMessage()).find()) {
                    return f(403, str, null);
                }
                throw e2;
            }
        }

        public String d() {
            return "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1";
        }

        public abstract String e(String str);

        public final JSONArray f(int i, String str, String str2) {
            if (i != 88 && i != 200 && i != 403) {
                throw new ExtractException(i + " not support to handle, please add the new method to handle it. " + str2);
            }
            return j(str);
        }

        public final boolean g(String str) {
            try {
                if (new JSONObject(str).optJSONArray("errors") == null) {
                    return false;
                }
                return true;
            } catch (JSONException unused) {
                return false;
            }
        }

        public final int h(String str) {
            try {
                return ((JSONObject) new JSONObject(str).getJSONArray("errors").get(0)).getInt("code");
            } catch (Exception e) {
                throw new ExtractException("parse api result failed, the json format not support to parse, please add the new rule to parse it: " + str, e);
            }
        }

        public abstract JSONArray i(String str, String str2);

        public final JSONArray j(String str) {
            if (!this.a) {
                this.a = true;
                u uVar = u.this;
                uVar.l = uVar.W();
                JSONArray c = c(str);
                this.a = false;
                return c;
            }
            this.a = false;
            throw new ExtractException("parse api result failed, do not multiple request guest token");
        }

        public final String k(String str) {
            return gz8.C(str, a(str));
        }

        public void l(Map map) {
            if (map == null) {
                map = Collections.emptyMap();
            }
            this.b = map;
        }
    }

    /* loaded from: classes4.dex */
    public class d extends c {
        public d() {
            super();
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public List a(String str) {
            List a = super.a(str);
            if (u.this.Y(this.b)) {
                a.add(new HttpHeader("x-twitter-auth-type", "'OAuth2Session'"));
            } else {
                a.add(new HttpHeader("x-guest-token", u.this.U()));
            }
            a.add(new HttpHeader("x-twitter-client-language", "en"));
            a.add(new HttpHeader("x-twitter-active-user", "yes"));
            String str2 = (String) this.b.get(SiteExtractLog.INFO_COOKIE);
            if (!h08.b(str2)) {
                a.add(new HttpHeader(HttpHeader.KEY_COOKIE, str2));
            }
            return a;
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String b() {
            return "video_api_graphql_v2";
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String d() {
            return "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/106.0.0.0 Safari/537.36";
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String e(String str) {
            return "https://x.com/i/api/graphql/2ICDjqPd81tulZcYrtpTuQ/TweetResultByRestId?" + m(str);
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public JSONArray i(String str, String str2) {
            JSONObject jSONObject = new JSONObject(str).getJSONObject("data").getJSONObject("tweetResult").getJSONObject(DbParams.KEY_CHANNEL_RESULT);
            JSONArray k = ss3.k(jSONObject, "legacy", "extended_entities", "media");
            if (k == null) {
                k = ss3.k(jSONObject, "tweet", "legacy", "extended_entities", "media");
            }
            if (k == null) {
                k = ss3.k(jSONObject, "quoted_status_result", DbParams.KEY_CHANNEL_RESULT, "legacy", "entities", "media");
            }
            if (k != null) {
                return k;
            }
            JSONArray k2 = ss3.k(jSONObject, "card", "legacy", "binding_values");
            if (k2 != null) {
                JSONObject R = u.R(k2);
                if (R != null) {
                    return u.h0(u.S(R, "value"));
                }
                throw new ExtractException("can not find unified_card !");
            }
            String optString = jSONObject.optString("reason");
            if (!h08.b(optString)) {
                throw new ExtractException(optString);
            }
            throw new ExtractException("can not find media & binding_values !!!", (la2) null, 6);
        }

        public String m(String str) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("tweetId", str);
            jSONObject.put("includePromotedContent", false);
            jSONObject.put("withCommunity", false);
            jSONObject.put("withVoice", false);
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("creator_subscriptions_tweet_preview_api_enabled", true);
            jSONObject2.put("tweetypie_unmention_optimization_enabled", true);
            jSONObject2.put("responsive_web_edit_tweet_api_enabled", true);
            jSONObject2.put("graphql_is_translatable_rweb_tweet_is_translatable_enabled", true);
            jSONObject2.put("view_counts_everywhere_api_enabled", true);
            jSONObject2.put("longform_notetweets_consumption_enabled", true);
            jSONObject2.put("responsive_web_twitter_article_tweet_consumption_enabled", false);
            jSONObject2.put("tweet_awards_web_tipping_enabled", false);
            jSONObject2.put("freedom_of_speech_not_reach_fetch_enabled", true);
            jSONObject2.put("standardized_nudges_misinfo", true);
            jSONObject2.put("tweet_with_visibility_results_prefer_gql_limited_actions_policy_enabled", true);
            jSONObject2.put("longform_notetweets_rich_text_read_enabled", true);
            jSONObject2.put("longform_notetweets_inline_media_enabled", true);
            jSONObject2.put("responsive_web_graphql_exclude_directive_enabled", true);
            jSONObject2.put("verified_phone_label_enabled", false);
            jSONObject2.put("responsive_web_media_download_video_enabled", false);
            jSONObject2.put("responsive_web_graphql_skip_user_profile_image_extensions_enabled", false);
            jSONObject2.put("responsive_web_graphql_timeline_navigation_enabled", true);
            jSONObject2.put("responsive_web_enhance_cards_enabled", false);
            JSONObject jSONObject3 = new JSONObject();
            jSONObject3.put("withArticleRichContentState", false);
            return "variables=" + zb8.o(jSONObject.toString()) + "&features=" + zb8.o(jSONObject2.toString()) + "&fieldToggles=" + zb8.o(jSONObject3.toString());
        }
    }

    /* loaded from: classes4.dex */
    public class e extends c {
        public e() {
            super();
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String b() {
            return "video_api_id";
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String e(String str) {
            return String.format("https://api.twitter.com/2/timeline/conversation/%s.json?include_profile_interstitial_type=1&include_blocking=1&include_blocked_by=1&include_followed_by=1&include_want_retweets=1&skip_status=1&cards_platform=Web-12&include_cards=1&include_ext_alt_text=true&include_reply_count=1&tweet_mode=extended&include_entities=true&include_user_entities=true&include_ext_media_color=true&send_error_codes=true&count=20", str);
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public JSONArray i(String str, String str2) {
            return new JSONObject(str).getJSONObject("globalObjects").getJSONObject("tweets").getJSONObject(str2).getJSONObject("extended_entities").getJSONArray("media");
        }
    }

    /* loaded from: classes4.dex */
    public class f extends c {
        public f() {
            super();
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String b() {
            return "video_api_show";
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public String e(String str) {
            return String.format("https://api.x.com/1.1/statuses/show/%s.json?cards_platform=Web-12&include_cards=1&include_reply_count=1&include_user_entities=0&tweet_mode=extended", str);
        }

        @Override // com.snaptube.video.videoextractor.impl.u.c
        public JSONArray i(String str, String str2) {
            JSONObject jSONObject = new JSONObject(str);
            try {
                return jSONObject.getJSONObject("extended_entities").getJSONArray("media");
            } catch (JSONException e) {
                e.printStackTrace();
                try {
                    return jSONObject.getJSONObject("quoted_status").getJSONObject("extended_entities").getJSONArray("media");
                } catch (JSONException e2) {
                    e2.printStackTrace();
                    return u.I(jSONObject);
                }
            }
        }
    }

    public u() {
        super("(?:.*\\.)?(?:x.com|amp.twimg.com|twitter.com)", n.pattern(), f495o.pattern(), m.pattern());
        this.h = new e();
        this.i = new f();
        this.j = new d();
        this.k = new b();
        this.l = null;
    }

    public static JSONArray I(JSONObject jSONObject) {
        JSONObject jSONObject2 = jSONObject.getJSONObject("card");
        JSONObject jSONObject3 = jSONObject2.getJSONObject("binding_values");
        JSONArray jSONArray = new JSONArray();
        try {
            jSONObject3.getJSONObject("player_hls_url");
            jSONArray.put(jSONObject3);
            return jSONArray;
        } catch (Exception e2) {
            e2.printStackTrace();
            try {
                return L(jSONObject2);
            } catch (Exception e3) {
                throw new ExtractException("parse card fail: " + e3.getMessage());
            }
        }
    }

    public static JSONObject J(JSONArray jSONArray) {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "video");
        JSONObject jSONObject2 = new JSONObject();
        jSONObject.put("video_info", jSONObject2);
        jSONObject2.put("variants", jSONArray);
        return jSONObject;
    }

    public static JSONArray L(JSONObject jSONObject) {
        String S;
        String optString = jSONObject.optString("name");
        JSONObject jSONObject2 = jSONObject.getJSONObject("binding_values");
        if ("unified_card".equals(optString)) {
            return h0(S(jSONObject2, "unified_card"));
        }
        try {
            S = S(jSONObject2, "amplify_url_vmap");
        } catch (Exception unused) {
            S = S(jSONObject2, "player_stream_url");
        }
        JSONObject M = M(S);
        O(M, jSONObject2);
        return new JSONArray().put(M);
    }

    public static JSONObject M(String str) {
        Elements elementsByTag = Jsoup.parse(gz8.A(str), str).getElementsByTag("tw:videoVariant");
        JSONArray jSONArray = new JSONArray();
        Iterator<Element> it2 = elementsByTag.iterator();
        while (it2.hasNext()) {
            Element next = it2.next();
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("url", next.attr("url"));
            jSONObject.put("content_type", next.attr("content_type"));
            jSONArray.put(jSONObject);
        }
        return J(jSONArray);
    }

    public static void O(JSONObject jSONObject, JSONObject jSONObject2) {
        String i0 = i0(jSONObject2);
        if (!oq7.g(i0)) {
            jSONObject.put("media_url", i0);
        }
        jSONObject.getJSONObject("video_info").put("duration_millis", d0(jSONObject2) * 1000);
    }

    public static JSONObject R(JSONArray jSONArray) {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = jSONArray.getJSONObject(i);
            if ("unified_card".equals(jSONObject.optString("key"))) {
                return jSONObject;
            }
        }
        return null;
    }

    public static String S(JSONObject jSONObject, String str) {
        JSONObject jSONObject2 = jSONObject.getJSONObject(str);
        return jSONObject2.getString(jSONObject2.getString("type").toLowerCase() + "_value");
    }

    public static String V(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getJSONObject(str).getJSONObject("image_value").getString("url");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static String X(JSONObject jSONObject, String str) {
        try {
            return jSONObject.getJSONObject(str).getString("string_value");
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public boolean Y(Map map) {
        if (map == null || map.isEmpty()) {
            return false;
        }
        String str = (String) map.get(SiteExtractLog.INFO_COOKIE);
        if (h08.b(str) || !str.contains("auth_token")) {
            return false;
        }
        return true;
    }

    public static int d0(JSONObject jSONObject) {
        try {
            return Integer.parseInt(S(jSONObject, "content_duration_seconds"));
        } catch (Exception e2) {
            e2.printStackTrace();
            return 0;
        }
    }

    public static void e0(VideoInfo videoInfo, JSONObject jSONObject, List list) {
        List f2 = bg4.f(X(jSONObject, "player_hls_url"));
        if (f2 == null) {
            return;
        }
        list.addAll(f2);
        String V = V(jSONObject, "player_image_small");
        if (oq7.g(videoInfo.getThumbnail()) && !oq7.g(V)) {
            videoInfo.setThumbnail(V);
        }
        String X = X(jSONObject, "title");
        if (oq7.g(videoInfo.getTitle()) && !oq7.g(X)) {
            videoInfo.setTitle(X);
        }
        String X2 = X(jSONObject, "content_duration_seconds");
        if (videoInfo.getDuration() == 0 && !oq7.g(X2)) {
            videoInfo.setDuration(Integer.valueOf(X2).intValue());
        }
    }

    public static JSONArray h0(String str) {
        JSONObject jSONObject = new JSONObject(str).getJSONObject("media_entities");
        Iterator<String> keys = jSONObject.keys();
        JSONArray jSONArray = new JSONArray();
        while (keys.hasNext()) {
            jSONArray.put(jSONObject.getJSONObject(keys.next()));
        }
        return jSONArray;
    }

    public static String i0(JSONObject jSONObject) {
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("cover_player_image");
            return jSONObject2.getJSONObject(jSONObject2.getString("type").toLowerCase() + "_value").getString("url");
        } catch (JSONException e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public final void K(List list, VideoInfo videoInfo) {
        if (videoInfo != null && list != null && list.size() > 1) {
            videoInfo.setMultiMedia(true);
        }
    }

    public final VideoInfo N(URI uri, Map map) {
        int i;
        Matcher matcher = n.matcher(zb8.i(uri.toString()));
        if (matcher.find()) {
            String group = matcher.group(3);
            if (group != null) {
                i = Integer.parseInt(group);
            } else {
                i = 0;
            }
            String group2 = matcher.group(2);
            VideoInfo videoInfo = new VideoInfo();
            P(videoInfo, uri.toString(), group2, i, map);
            return videoInfo;
        }
        return null;
    }

    public final void P(VideoInfo videoInfo, String str, String str2, int i, Map map) {
        ArrayList<c> arrayList = new ArrayList();
        arrayList.add(this.j);
        arrayList.add(this.i);
        arrayList.add(this.k);
        Exception exc = null;
        for (c cVar : arrayList) {
            try {
                cVar.l(map);
                g0(videoInfo, str, i, cVar.c(str2));
                videoInfo.setExtractType(cVar.b());
            } catch (Exception e2) {
                if (exc == null) {
                    exc = e2;
                }
            }
            if (do8.f(videoInfo)) {
                return;
            }
        }
        if (exc == null) {
            return;
        }
        throw new ExtractException("parse api result failed: ", exc);
    }

    public final void Q(VideoInfo videoInfo, String str, String str2, int i) {
        try {
            JSONObject jSONObject = new JSONObject(str2);
            JSONObject optJSONObject = jSONObject.getJSONObject(RemoteConfigConstants$ResponseFieldKey.STATE).optJSONObject("tweet");
            if (optJSONObject == null) {
                optJSONObject = jSONObject.getJSONObject(RemoteConfigConstants$ResponseFieldKey.STATE).getJSONObject("tweetDetail").getJSONObject("tweet");
            }
            JSONObject jSONObject2 = optJSONObject.getJSONObject("inlineMedia").getJSONObject("mediaDetails");
            String optString = jSONObject2.optString(IntentUtil.DURATION);
            if (oq7.h(optString)) {
                videoInfo.setDuration(l51.a(optString));
            }
            if (jSONObject2.has("photos")) {
                JSONArray jSONArray = jSONObject2.getJSONArray("photos");
                ArrayList arrayList = new ArrayList();
                int i2 = 0;
                while (true) {
                    if (i2 >= jSONArray.length()) {
                        break;
                    }
                    if (i <= 0 || i2 + 1 == i) {
                        JSONObject jSONObject3 = jSONArray.getJSONObject(i2);
                        if (jSONObject3.getString("permalinkUrl").equalsIgnoreCase(str)) {
                            String string = jSONObject3.getString("imageUrl");
                            String k = gz8.k(str);
                            String upperCase = k.toUpperCase();
                            if (i == 0) {
                                upperCase = upperCase + "_" + i;
                            }
                            arrayList.add(tq1.c(upperCase, k, string, str, 0L));
                        }
                    }
                    i2++;
                }
                K(arrayList, videoInfo);
                videoInfo.setDownloadInfoList(arrayList);
                return;
            }
            videoInfo.setThumbnail(jSONObject2.getString("imageUrl"));
            String string2 = jSONObject2.getString("imageUrl");
            if (jSONObject2.has("videoUrl")) {
                string2 = jSONObject2.getString("videoUrl");
            }
            videoInfo.setDownloadInfoList(Collections.singletonList(tq1.g(string2, str)));
        } catch (JSONException unused) {
            throw new ExtractException("parse resolve result failed");
        }
    }

    public final String T(String str, String str2) {
        Matcher matcher = q.matcher(str2);
        if (matcher.find()) {
            String[] split = matcher.group(1).split(SnapAdConstants.KEY_X);
            if (split.length >= 2) {
                int intValue = Integer.valueOf(split[0]).intValue();
                int intValue2 = Integer.valueOf(split[1]).intValue();
                if (intValue >= intValue2) {
                    intValue = intValue2;
                }
                return intValue + "P";
            }
        }
        return str.toUpperCase();
    }

    public final String U() {
        if (this.l == null) {
            this.l = W();
        }
        return this.l;
    }

    public final String W() {
        return f0(j0());
    }

    public final String Z(VideoInfo videoInfo, JSONObject jSONObject) {
        String optString = jSONObject.optString("media_url");
        if (optString == null || optString.equals("")) {
            optString = jSONObject.optString("media_url_https");
        }
        if (oq7.g(videoInfo.getThumbnail())) {
            videoInfo.setThumbnail(optString);
        }
        return optString;
    }

    public final void a0(VideoInfo videoInfo, JSONObject jSONObject) {
        if (videoInfo.getDuration() == 0 && jSONObject.has("video_info")) {
            videoInfo.setDuration(jSONObject.getJSONObject("video_info").optInt("duration_millis", 0) / 1000);
        }
    }

    @Override // o.kc7, o.in8
    public VideoInfo b(URI uri, Map map) {
        try {
            return super.b(uri, map);
        } catch (Exception e2) {
            VideoInfo N = N(uri, map);
            if (N != null) {
                return N;
            }
            throw e2;
        }
    }

    public final void b0(List list, String str, String str2) {
        list.add(tq1.g(str, str2));
    }

    public final void c0(List list, JSONObject jSONObject, String str) {
        JSONArray jSONArray = jSONObject.getJSONObject("video_info").getJSONArray("variants");
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject2 = jSONArray.getJSONObject(i);
            if (jSONObject2.getString("content_type").equals(MimeTypes.VIDEO_MP4)) {
                String string = jSONObject2.getString("url");
                String k = gz8.k(string);
                list.add(tq1.h(T(k, string), k, string, str));
            }
        }
    }

    public final String f0(String str) {
        String str2;
        try {
            str2 = new JSONObject(str).getString("guest_token");
        } catch (Exception unused) {
            str2 = null;
        }
        if (str2 != null && !str2.isEmpty()) {
            return str2;
        }
        throw new ExtractException("parseJsonGuestToken failed : " + str);
    }

    public final void g0(VideoInfo videoInfo, String str, int i, JSONArray jSONArray) {
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < jSONArray.length(); i2++) {
            if (i <= 0 || i2 + 1 == i) {
                JSONObject jSONObject = jSONArray.getJSONObject(i2);
                if (jSONObject.optJSONObject("player_hls_url") == null) {
                    String Z = Z(videoInfo, jSONObject);
                    a0(videoInfo, jSONObject);
                    if (jSONObject.getString("type").equals("video")) {
                        c0(arrayList, jSONObject, str);
                    } else {
                        b0(arrayList, Z, str);
                        K(arrayList, videoInfo);
                    }
                } else {
                    e0(videoInfo, jSONObject, arrayList);
                }
            }
        }
        videoInfo.setDownloadInfoList(arrayList);
    }

    public final String j0() {
        List t = gz8.t("", "Mozilla/5.0 (iPhone; CPU iPhone OS 16_6 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1");
        t.add(new HttpHeader("authorization", "Bearer AAAAAAAAAAAAAAAAAAAAAIK1zgAAAAAA2tUWuhGZ2JceoId5GwYWU5GspY4%3DUq7gzFoCZs1QfwGoVdvSac3IniczZEYXIcDyumCauIXpcAPorE"));
        return gz8.G("https://api.twitter.com/1.1/guest/activate.json", t, "");
    }

    @Override // o.kc7
    public URI l(URI uri) {
        Matcher matcher = m.matcher(uri.toString());
        if (!matcher.find()) {
            return uri;
        }
        try {
            return new URI("https://mobile.twitter.com" + matcher.group(1));
        } catch (URISyntaxException unused) {
            return uri;
        }
    }

    @Override // o.kc7
    public VideoInfo o(Document document, Map map) {
        String str;
        int i;
        int i2;
        Matcher matcher;
        VideoInfo videoInfo = new VideoInfo();
        String i3 = zb8.i(document.baseUri());
        if (zb8.g(document.baseUri()).equalsIgnoreCase("amp.twimg.com")) {
            if (f495o.matcher(i3).find()) {
                String trim = uw3.d(document, "meta[name=twitter:title]", "content").trim();
                int indexOf = trim.indexOf(64);
                if (indexOf > 0) {
                    trim = trim.substring(indexOf);
                }
                videoInfo.setTitle(trim + '_' + matcher.group(1));
                videoInfo.setDuration(Float.valueOf(uw3.d(document, "meta[name=twitter:amplify:content_duration_seconds]", "content")).intValue());
                videoInfo.setThumbnail(uw3.d(document, "meta[name=twitter:image:src]", "content"));
                videoInfo.setDownloadInfoList(Collections.singletonList(tq1.g(uw3.d(document, "meta[name=twitter:amplify:teaser_segments_stream]", "content"), document.baseUri())));
                return videoInfo;
            }
            throw new ExtractException("path not match");
        }
        Matcher matcher2 = n.matcher(i3);
        if (matcher2.find()) {
            String group = matcher2.group(3);
            if (group != null) {
                i2 = Integer.parseInt(group);
            } else {
                i2 = 0;
            }
            String group2 = matcher2.group(1);
            String group3 = matcher2.group(2);
            if (i2 > 1) {
                videoInfo.setTitle(String.format("%s_%s_%d", group2, group3, Integer.valueOf(i2)));
            } else {
                videoInfo.setTitle(String.format("%s_%s", group2, group3));
            }
            str = group3;
            i = i2;
        } else {
            str = null;
            i = 0;
        }
        Element first = document.select("#init-data").first();
        if (first != null) {
            Q(videoInfo, document.baseUri(), first.data(), i);
        } else if (oq7.i(str)) {
            P(videoInfo, document.baseUri(), str, i, map);
        }
        return videoInfo;
    }
}
