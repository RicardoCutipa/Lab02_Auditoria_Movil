package com.snaptube.extractor.pluginlib.youtube;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.text.TextUtils;
import android.util.Log;
import android.util.Pair;
import androidx.annotation.Keep;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.common.ExtractException;
import com.snaptube.extractor.pluginlib.common.HttpException;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.PageContext;
import com.snaptube.extractor.pluginlib.sites.youtube.ParsingException;
import com.snaptube.extractor.pluginlib.youtube.potoken.BotGuardPoTokenProvider;
import com.snaptube.extractor.pluginlib.youtube.subtitle.Subtitle;
import com.snaptube.plugin.HostConfigType;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.ac0;
import o.az5;
import o.ba9;
import o.ca9;
import o.cw3;
import o.d78;
import o.e16;
import o.eb9;
import o.fe1;
import o.g28;
import o.ga2;
import o.ge1;
import o.gm3;
import o.hb9;
import o.hu;
import o.j68;
import o.j73;
import o.k36;
import o.lb9;
import o.mc5;
import o.mq3;
import o.n53;
import o.nb4;
import o.nk6;
import o.nm4;
import o.om4;
import o.p73;
import o.q79;
import o.t51;
import o.ts3;
import o.ug5;
import o.wy5;
import o.yw5;
import o.yy5;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
@Keep
/* loaded from: classes3.dex */
public class Parser {
    private static final String ALERT_START_PATTERN = "<div class=\"yt-alert-message\">";
    private static final String API_HEADER_AUTHORIZATION = "Authorization";
    private static final String API_HEADER_X_ORIGIN = "X-Origin";
    private static final String API_HEADER_X_VISITOR_ID = "X-Goog-Visitor-Id";
    private static final String API_PATH_PLAYER = "/youtubei/v1/player";
    private static final String API_PATH_REEL_WATCH = "/youtubei/v1/reel/reel_item_watch";
    private static final boolean IS_REMOTE_DECIPHER_ENABLED = false;
    public static final String LOGIN_INFO_KEY = "LOGIN_INFO";
    private static final String PREF_APP_COOKIE_REGULAR = "(PREF=[=&\\w]*app=)\\w+";
    public static final String RECAPTCHA_KEY = "goojf";
    private static final String TAG = "Parser";
    private static final String UNSUPPORTED_TYPE = "FORMAT_STREAM_TYPE_OTF";
    private static final String YOUTUBE_HOMEPAGE_URL = "https://www.youtube.com";
    private static final String YOUTUBE_THUMBNAIL_PREFIX = "https://i1.ytimg.com/vi/";
    private fe1 decipher;
    private Context mAppContext;
    @Nullable
    private q79 youTubeJSResource;
    private static final Pattern[] PC_PLAYER_PATTERNS = {Pattern.compile("ytplayer\\.config\\s*=\\s*(\\{.+?\\});"), Pattern.compile("ytInitialPlayerResponse\\s*=\\s*(\\{.+?\\});")};
    private static final Pattern[] MOBILE_PLAYER_PATTERNS = {Pattern.compile("ytInitialPlayerConfig\\s*=\\s*(\\{.+?\\});"), Pattern.compile("ytInitialPlayerResponse\\s*=\\s*(\\{.+?\\});")};
    private static final Pattern[] STS_PATTERNS = {Pattern.compile("\"STS\"\\s*:\\s*(\\d+)", 2)};
    private static final Pattern[] PLAYER_JS_PATTERNS = {Pattern.compile("\"jsUrl\":\"(.*?base\\.js)\""), Pattern.compile("\"js\":\"(.*?base\\.js)\""), Pattern.compile("\"PLAYER_JS_URL\":\"(.*?base\\.js)\""), Pattern.compile("src\\s*=\\s*\"(.*?base\\.js)\"")};
    private static final Pattern PATTERN_YT_CFG = Pattern.compile("ytcfg\\.set\\s*\\(\\s*(\\{.+?\\})\\s*\\)\\s*;");
    private static final Pattern[] PLAY_STATUS = {Pattern.compile("\"playabilityStatus\":\\{(.*?)\\{"), Pattern.compile("\\\\\"playabilityStatus\\\\\":\\{(.*?)\\{")};
    private boolean hasMuxer = true;
    private boolean isBotLoginRequired = false;
    private final Map<ClientConfig, JSONObject> ytConfigCache = new ConcurrentHashMap();
    private String cacheVisitorData = null;

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ClientConfig.values().length];
            a = iArr;
            try {
                iArr[ClientConfig.DESKTOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ClientConfig.WEB_EMBEDDED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ClientConfig.WEB_MUSIC_API.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ClientConfig.TV_API.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[ClientConfig.ONESIE_TV_API.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public Parser() {
        this.youTubeJSResource = null;
        if (!n53.f()) {
            this.youTubeJSResource = new q79();
        }
    }

    private void addCheckOkParams(JSONObject jSONObject) throws JSONException {
        jSONObject.put("contentCheckOk", true);
        jSONObject.put("racyCheckOk", true);
    }

    private void addFormatMapsToList(JSONArray jSONArray, List list) throws JSONException {
        for (int i = 0; i < jSONArray.length(); i++) {
            JSONObject jSONObject = (JSONObject) jSONArray.get(i);
            Map C = hb9.C(jSONObject);
            if (jSONObject.has("cipher")) {
                C.putAll(hb9.E(jSONObject.getString("cipher")));
            }
            if (C != null && C.size() > 0) {
                list.add(C);
            }
        }
    }

    private void addPlaybackContext(String str, JSONObject jSONObject) throws ExtractException, JSONException {
        JSONObject jSONObject2 = new JSONObject();
        JSONObject jSONObject3 = new JSONObject();
        Integer f = ca9.g().f();
        if (f == null) {
            if (!ca9.g().l()) {
                try {
                    f = ca9.g().i(str);
                } catch (Exception e) {
                    throw new ExtractException(22, "extract signature timestamp fail", e);
                }
            } else {
                throw new ExtractException(22, "js code extract fail too much times");
            }
        }
        jSONObject3.put("signatureTimestamp", f);
        jSONObject3.put("html5Preference", "HTML5_PREF_WANTS");
        jSONObject2.put("contentPlaybackContext", jSONObject3);
        jSONObject.put("playbackContext", jSONObject2);
    }

    private void addPoToken(nm4 nm4Var) {
        az5 b;
        if (nm4Var == null || nm4Var.i == null || nm4Var.x || (b = getPoTokenProvider().b(nm4Var.b)) == null) {
            return;
        }
        String str = b.b;
        for (om4 om4Var : nm4Var.i) {
            if (!TextUtils.isEmpty(om4Var.c)) {
                try {
                    om4Var.c = Uri.parse(om4Var.c).buildUpon().appendQueryParameter("pot", URLEncoder.encode(str, "UTF-8")).toString();
                } catch (UnsupportedEncodingException unused) {
                }
            }
        }
    }

    private static ExtractException appendPlayabilityStatus(ExtractException extractException, String str) {
        String findString = findString(str, PLAY_STATUS);
        String str2 = TAG;
        Log.d(str2, "page status:" + findString);
        if (!TextUtils.isEmpty(findString)) {
            if (findString.length() > 512) {
                findString = findString.substring(0, 512);
            }
            try {
                extractException.setReason(findString.split("\"reason\":\"")[1].split("\"")[0]);
            } catch (Throwable unused) {
            }
            extractException.setExtraMsg(findString);
        }
        return extractException;
    }

    private static Map<String, String> buildHeader(String str, String str2) {
        HashMap hashMap = new HashMap();
        if (!TextUtils.isEmpty(str)) {
            hashMap.put("User-Agent", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            hashMap.put(HttpHeader.KEY_COOKIE, str2);
        }
        return hashMap;
    }

    private String buildPcWatchUrl(String str) {
        return buildVideoUrl(str) + "&has_verified=1&bpctr=9999999999";
    }

    public static String buildVideoUrl(String str) {
        return "https://www.youtube.com/watch?v=" + str;
    }

    public static String calculateSHA1Hex(String str) throws NoSuchAlgorithmException {
        byte[] digest = MessageDigest.getInstance("SHA-1").digest(str.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) {
            String hexString = Integer.toHexString(b & 255);
            if (hexString.length() == 1) {
                sb.append('0');
            }
            sb.append(hexString);
        }
        return sb.toString();
    }

    private void checkAndFillArtist(@Nullable nm4 nm4Var, String str) {
        if (nm4Var != null && TextUtils.isEmpty(nm4Var.l)) {
            String d = lb9.d(str);
            if (!TextUtils.isEmpty(d)) {
                fillArtist(nm4Var, d);
            }
        }
    }

    private void decipher(nm4 nm4Var, String str) throws ExtractException {
        if (!n53.f()) {
            decipherRemote(nm4Var, str);
        } else {
            decipherLocal(nm4Var, str);
        }
    }

    private void decipherLocal(nm4 nm4Var, String str) throws ExtractException {
        for (om4 om4Var : nm4Var.i) {
            if (!TextUtils.isEmpty(om4Var.d)) {
                om4Var.c += "&" + om4Var.j + "=" + ca9.h(str).a(nm4Var.b, om4Var.d);
                nm4Var.g = true;
            }
        }
        resolveNParam(nm4Var, str);
    }

    private void decipherRemote(nm4 nm4Var, String str) throws ExtractException {
        ArrayList arrayList = new ArrayList();
        for (om4 om4Var : nm4Var.i) {
            if (!TextUtils.isEmpty(om4Var.b)) {
                arrayList.add(om4Var.b);
            } else if (!TextUtils.isEmpty(eb9.c(om4Var.c))) {
                arrayList.add(om4Var.c);
            }
        }
        if (arrayList.isEmpty()) {
            return;
        }
        if (!ba9.i(str)) {
            str = gm3.d().f().l(ClientConfig.DESKTOP.getExtractorType());
        }
        if (!TextUtils.isEmpty(str)) {
            boolean z = false;
            for (VideoDecipherInfo videoDecipherInfo : decipherSignature(str, arrayList)) {
                for (om4 om4Var2 : nm4Var.i) {
                    if (!TextUtils.isEmpty(videoDecipherInfo.getSignDecrypted()) && (TextUtils.equals(om4Var2.b, videoDecipherInfo.getSignEncrypted()) || TextUtils.equals(om4Var2.c, videoDecipherInfo.getSignEncrypted()))) {
                        om4Var2.c = videoDecipherInfo.getSignDecrypted();
                        z = true;
                    }
                }
            }
            if (z) {
                return;
            }
            throw new ExtractException(7, "remote decipher fail");
        }
        throw new ExtractException(7, "can not decipher because player url not found");
    }

    private List<VideoDecipherInfo> decipherSignature(String str, List<String> list) throws ExtractException {
        q79 q79Var;
        if (TextUtils.isEmpty(str) && (q79Var = this.youTubeJSResource) != null) {
            str = q79Var.o();
        }
        fe1 fe1Var = this.decipher;
        if (fe1Var != null) {
            if (fe1Var.enable()) {
                try {
                    ge1 a2 = this.decipher.a(str, list);
                    if (ge1.a(a2)) {
                        return a2.a;
                    }
                    throw new ExtractException(7, "decipher failed: player=" + str);
                } catch (ExtractException e) {
                    throw e;
                } catch (Exception e2) {
                    throw new ExtractException(3, e2);
                }
            }
            throw new ExtractException(7, "decipher not enabled");
        }
        throw new ExtractException(7, "there is no signature decipher");
    }

    private JSONObject downloadYtcfg(ClientConfig clientConfig, String str) throws ExtractException {
        JSONObject jSONObject = this.ytConfigCache.get(clientConfig);
        if (jSONObject != null) {
            try {
                return new JSONObject(jSONObject.toString());
            } catch (JSONException unused) {
                return null;
            }
        }
        try {
            String userAgent = clientConfig.getUserAgent();
            if (TextUtils.isEmpty(userAgent)) {
                userAgent = "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36";
            }
            String parseYtcfg = parseYtcfg(p73.h(str, userAgent));
            this.ytConfigCache.put(clientConfig, new JSONObject(parseYtcfg));
            return new JSONObject(parseYtcfg);
        } catch (IOException e) {
            throw new ExtractException(14, e);
        } catch (JSONException e2) {
            throw new ExtractException(9, e2);
        }
    }

    @Nullable
    private List<k36> extractPreviewFrames(JSONObject jSONObject) {
        JSONObject jSONObject2;
        String str;
        ArrayList singletonList;
        try {
            JSONObject jSONObject3 = jSONObject.getJSONObject("storyboards");
            if (jSONObject3.has("playerLiveStoryboardSpecRenderer")) {
                jSONObject2 = jSONObject3.getJSONObject("playerLiveStoryboardSpecRenderer");
            } else {
                jSONObject2 = jSONObject3.getJSONObject("playerStoryboardSpecRenderer");
            }
            if (jSONObject2 == null) {
                return Collections.emptyList();
            }
            String string = jSONObject2.getString("spec");
            if (string == null) {
                return Collections.emptyList();
            }
            String[] split = string.split("\\|");
            char c = 0;
            String str2 = split[0];
            ArrayList arrayList = new ArrayList(split.length - 1);
            int i = 1;
            while (i < split.length) {
                String[] split2 = split[i].split("#");
                if (split2.length != 8 || Integer.parseInt(split2[5]) == 0) {
                    str = str2;
                } else {
                    int parseInt = Integer.parseInt(split2[c]);
                    int parseInt2 = Integer.parseInt(split2[1]);
                    int parseInt3 = Integer.parseInt(split2[2]);
                    int parseInt4 = Integer.parseInt(split2[3]);
                    int parseInt5 = Integer.parseInt(split2[4]);
                    String str3 = str2.replace("$L", String.valueOf(i - 1)).replace("$N", split2[6]) + "&sigh=" + split2[7];
                    if (str3.contains("$M")) {
                        str = str2;
                        int ceil = (int) Math.ceil(parseInt3 / (parseInt4 * parseInt5));
                        ArrayList arrayList2 = new ArrayList(ceil);
                        for (int i2 = 0; i2 < ceil; i2++) {
                            arrayList2.add(str3.replace("$M", String.valueOf(i2)));
                        }
                        singletonList = arrayList2;
                    } else {
                        str = str2;
                        singletonList = Collections.singletonList(str3);
                    }
                    arrayList.add(new k36(singletonList, parseInt, parseInt2, parseInt3, Integer.parseInt(split2[5]), parseInt4, parseInt5));
                }
                i++;
                str2 = str;
                c = 0;
            }
            arrayList.trimToSize();
            return arrayList;
        } catch (Throwable th) {
            th.printStackTrace();
            return null;
        }
    }

    private String extractVisitorData(ClientConfig clientConfig) {
        try {
            JSONObject extractYtcfg = extractYtcfg(clientConfig, null);
            String h = ts3.h(extractYtcfg, "VISITOR_DATA");
            if (TextUtils.isEmpty(h)) {
                h = ts3.h(extractYtcfg, "INNERTUBE_CONTEXT", HostConfigType.CLIENT, "visitorData");
            }
            if (TextUtils.isEmpty(h)) {
                return ts3.h(extractYtcfg, "responseContext", "visitorData");
            }
            return h;
        } catch (Throwable unused) {
            return null;
        }
    }

    private JSONObject extractYtcfg(ClientConfig clientConfig, @Nullable String str) throws ExtractException {
        String ytcfgUrl = getYtcfgUrl(clientConfig, str);
        if (TextUtils.isEmpty(ytcfgUrl)) {
            clientConfig = ClientConfig.DESKTOP;
            ytcfgUrl = getYtcfgUrl(clientConfig, str);
        }
        return downloadYtcfg(clientConfig, ytcfgUrl);
    }

    @Nullable
    private j73 fetchPlayApiResponse(PageContext pageContext, ClientConfig clientConfig, String str, boolean z) throws ExtractException {
        String str2;
        String str3;
        if (clientConfig == ClientConfig.REEL_API_ANDROID) {
            str2 = API_PATH_REEL_WATCH;
            str3 = "playerResponse";
        } else {
            str2 = API_PATH_PLAYER;
            str3 = null;
        }
        if (z) {
            str3 = "videoDetails";
        }
        Uri.Builder buildUpon = Uri.parse(Format.DOWNLOAD_HTTPS + clientConfig.getHost() + str2).buildUpon();
        if (!TextUtils.isEmpty(str3)) {
            buildUpon.appendQueryParameter("$fields", str3);
        }
        String uri = buildUpon.build().toString();
        Map<String, String> generateApiHeaders = generateApiHeaders(clientConfig, str);
        boolean containsKey = generateApiHeaders.containsKey(API_HEADER_AUTHORIZATION);
        if (!clientConfig.isLoginAuthSupport()) {
            generateApiHeaders.remove(API_HEADER_AUTHORIZATION);
            generateApiHeaders.remove(API_HEADER_X_ORIGIN);
        }
        JSONObject preparePlayerApiBody = preparePlayerApiBody(pageContext, clientConfig, str, containsKey);
        try {
            if (clientConfig.isOnesieRequest()) {
                return ug5.g(clientConfig, str, generateApiHeaders, preparePlayerApiBody);
            }
            return p73.f(uri, generateApiHeaders, preparePlayerApiBody.toString(), null);
        } catch (IOException e) {
            throw new ExtractException(14, e);
        }
    }

    private nm4 fillArtist(nm4 nm4Var, String str) {
        if (nm4Var != null && TextUtils.isEmpty(nm4Var.l)) {
            nm4Var.l = str;
        }
        return nm4Var;
    }

    private void fillFramesToMediaInfo(List<k36> list, nm4 nm4Var) {
        if (nm4Var != null && list != null) {
            nm4Var.f611o = list;
        }
    }

    private void fillTitle(nm4 nm4Var, String str) {
        if (nm4Var != null && TextUtils.isEmpty(nm4Var.c)) {
            nm4Var.c = getTitle(str);
        }
    }

    private void filterMediaItem(List<om4> list, String str) {
        Iterator<om4> it2 = list.iterator();
        boolean z = !TextUtils.isEmpty(str);
        while (it2.hasNext()) {
            om4 next = it2.next();
            boolean isEmpty = TextUtils.isEmpty(next.c);
            if (isEmpty && z && n53.m()) {
                isEmpty = false;
            }
            String str2 = next.f;
            if ((str2 != null && str2.equals(MBridgeConstans.ENDCARD_URL_TYPE_PL)) || UNSUPPORTED_TYPE.equals(next.e) || isEmpty) {
                it2.remove();
            }
        }
    }

    private String findAlertMessage(String str) {
        int indexOf;
        int i;
        int indexOf2;
        int indexOf3 = str.indexOf("<div id=\"watch7-notification-area\">");
        if (indexOf3 < 0 || (indexOf = str.indexOf(ALERT_START_PATTERN, indexOf3)) < 0 || (indexOf2 = str.indexOf("</div>", (i = indexOf + 30))) < 0) {
            return null;
        }
        return str.substring(i, indexOf2).trim();
    }

    private String findJsPlayerFromPage(String str) {
        return formatPlayer(findString(str, PLAYER_JS_PATTERNS));
    }

    private static Matcher findMatcher(String str, Pattern... patternArr) {
        for (Pattern pattern : patternArr) {
            Matcher matcher = pattern.matcher(str);
            if (matcher.find()) {
                return matcher;
            }
        }
        return null;
    }

    private static String findString(String str, Pattern... patternArr) {
        Matcher findMatcher = findMatcher(str, patternArr);
        if (findMatcher != null) {
            return findMatcher.group(1);
        }
        return null;
    }

    private static String formatPlayer(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.startsWith("//")) {
                return "http:" + str;
            }
            return str;
        }
        return null;
    }

    private Map<String, String> generateApiHeaders(ClientConfig clientConfig, String str) throws ExtractException {
        String str2;
        Map<String, String> buildHeader = buildHeader("Mozilla/5.0 (Linux;  Android 6.0; Nexus 5 Build/MRA58N) AppleWebKit/537.36 (KHTML, like Gecko) Version/4.0 Chrome/79.0.3945.116 Mobile Safari/537.36", getValidCookieOrNull());
        buildHeader.put("Content-Type", "application/json");
        String str3 = Format.DOWNLOAD_HTTPS + clientConfig.getHost();
        if (hasAuthCookie()) {
            str2 = generateSapisidHeader(str3);
        } else {
            str2 = null;
        }
        boolean z = !TextUtils.isEmpty(str2);
        if (!z && clientConfig == ClientConfig.TV_EMBEDDED) {
            throw new ExtractException(103, "tv_embedded always require login");
        }
        if (z) {
            buildHeader.put(API_HEADER_AUTHORIZATION, str2);
            buildHeader.put(API_HEADER_X_ORIGIN, str3);
        }
        buildHeader.putAll(clientConfig.getHeaders());
        if (clientConfig.isNeedVisitorDataHeader() && (!z || !clientConfig.isLoginAuthSupport())) {
            String obtainVisitorData = obtainVisitorData(clientConfig, str);
            if (!TextUtils.isEmpty(obtainVisitorData)) {
                buildHeader.put(API_HEADER_X_VISITOR_ID, obtainVisitorData);
            }
        }
        return buildHeader;
    }

    private String generateSapisidHeader(String str) {
        long currentTimeMillis = System.currentTimeMillis() / 1000;
        String b = p73.b("https://www.youtube.com");
        if (TextUtils.isEmpty(b)) {
            return null;
        }
        String sapisid = getSapisid(b);
        if (TextUtils.isEmpty(sapisid)) {
            return null;
        }
        try {
            Locale locale = Locale.US;
            return String.format(locale, "SAPISIDHASH %d_%s", Long.valueOf(currentTimeMillis), calculateSHA1Hex(String.format(locale, "%d %s %s", Long.valueOf(currentTimeMillis), sapisid, str)));
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    private JSONObject getInnerTubeContext(ClientConfig clientConfig, String str) throws ExtractException {
        try {
            return extractYtcfg(clientConfig, str).getJSONObject("INNERTUBE_CONTEXT");
        } catch (Throwable unused) {
            return null;
        }
    }

    private String getJsPlayer(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject.isNull("assets") || (optJSONObject = jSONObject.optJSONObject("assets")) == null) {
            return null;
        }
        return formatPlayer(optJSONObject.optString("js"));
    }

    private static String getNotNullString(String str, Map<String, String> map) throws ExtractException {
        try {
            String k = p73.k(str, map, null);
            if (!TextUtils.isEmpty(k)) {
                return k;
            }
            j68.a(str, null, headerToString(map), null);
            throw new ExtractException(5, "html is empty, url = " + str);
        } catch (IOException e) {
            if (e instanceof HttpException) {
                j68.a(str, null, headerToString(map), null);
                throw new ExtractException(18, "status code is " + ((HttpException) e).getStatusCode() + ", url=" + str, e);
            }
            throw new ExtractException(4, str, e);
        }
    }

    private yy5 getPoTokenProvider() {
        if (Build.VERSION.SDK_INT >= 24) {
            return BotGuardPoTokenProvider.a;
        }
        return mq3.t();
    }

    private JSONObject getRequestContext(ClientConfig clientConfig, String str) throws JSONException, ExtractException {
        JSONObject innerTubeContext;
        if ((clientConfig == ClientConfig.WEB_EMBEDDED || clientConfig == ClientConfig.TV_API || clientConfig == ClientConfig.ONESIE_TV_API) && (innerTubeContext = getInnerTubeContext(clientConfig, str)) != null) {
            updateContextLanguage(innerTubeContext);
            return innerTubeContext;
        }
        JSONObject jSONObject = new JSONObject();
        jSONObject.put(HostConfigType.CLIENT, clientConfig.getContextClient());
        updateContextLanguage(jSONObject);
        if (clientConfig.isEmbedded()) {
            JSONObject jSONObject2 = new JSONObject();
            jSONObject2.put("embedUrl", "https://www.youtube.com/");
            jSONObject.put("thirdParty", jSONObject2);
        }
        return jSONObject;
    }

    private String getSapisid(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String d = t51.d(str, "__Secure-3PAPISID");
        if (TextUtils.isEmpty(d)) {
            return t51.d(str, "SAPISID");
        }
        return d;
    }

    public static String getString(@Nullable JSONObject jSONObject) {
        if (jSONObject == null || !jSONObject.has("runs")) {
            return "";
        }
        JSONArray optJSONArray = jSONObject.optJSONArray("runs");
        StringBuilder sb = new StringBuilder();
        if (optJSONArray != null) {
            for (int i = 0; i < optJSONArray.length(); i++) {
                JSONObject optJSONObject = optJSONArray.optJSONObject(i);
                if (optJSONObject != null) {
                    sb.append(optJSONObject.opt("text"));
                }
            }
        }
        return sb.toString();
    }

    private String getSts(JSONObject jSONObject) throws JSONException {
        return String.valueOf(jSONObject.getInt("sts"));
    }

    private List<g28> getThumbnails(String str) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new g28(YOUTUBE_THUMBNAIL_PREFIX + str + "/default.jpg", 1));
        arrayList.add(new g28(YOUTUBE_THUMBNAIL_PREFIX + str + "/mqdefault.jpg", 2));
        arrayList.add(new g28(YOUTUBE_THUMBNAIL_PREFIX + str + "/hqdefault.jpg", 3));
        arrayList.add(new g28(YOUTUBE_THUMBNAIL_PREFIX + str + "/sddefault.jpg", 4));
        arrayList.add(new g28(YOUTUBE_THUMBNAIL_PREFIX + str + "/maxresdefault.jpg", 5));
        return arrayList;
    }

    private String getTitle(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return lb9.e(str);
    }

    private String getValidCookieOrNull() {
        String ytbDesktopCookie = getYtbDesktopCookie();
        if (!isCookieValid(ytbDesktopCookie)) {
            return null;
        }
        return ytbDesktopCookie;
    }

    private String getYtbDesktopCookie() {
        String a2 = p73.a("https://www.youtube.com", this.mAppContext);
        if (a2 != null) {
            if (!a2.contains("PREF=")) {
                return a2 + "; PREF=app=desktop";
            } else if (!a2.contains("app=")) {
                return a2.replaceAll("PREF=", "PREF=app=desktop&");
            } else {
                String[] split = a2.split("; ");
                StringBuilder sb = new StringBuilder();
                for (int i = 0; i < split.length; i++) {
                    String str = split[i];
                    if (str.startsWith("PREF=")) {
                        if (str.contains("app=")) {
                            str = str.replaceFirst(PREF_APP_COOKIE_REGULAR, "$1desktop");
                        } else {
                            str = str.replace("PREF=", "PREF=app=desktop&");
                        }
                    }
                    sb.append(str);
                    if (i != split.length - 1) {
                        sb.append("; ");
                    }
                }
                return sb.toString();
            }
        }
        return null;
    }

    private String getYtcfgUrl(ClientConfig clientConfig, @Nullable String str) {
        int i = a.a[clientConfig.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4 && i != 5) {
                        return null;
                    }
                    return "https://www.youtube.com/tv";
                }
                return "https://music.youtube.com";
            } else if (!TextUtils.isEmpty(str)) {
                return String.format("https://www.youtube.com/embed/%s?html5=1", str);
            } else {
                return "https://music.youtube.com";
            }
        }
        return "https://www.youtube.com";
    }

    private boolean hasAuthCookie() {
        String b = p73.b("https://www.youtube.com");
        if (TextUtils.isEmpty(b) || !b.contains("LOGIN_INFO") || TextUtils.isEmpty(getSapisid(b))) {
            return false;
        }
        return true;
    }

    private static String headerToString(Map<String, String> map) {
        if (map != null) {
            StringBuilder sb = new StringBuilder();
            for (Map.Entry<String, String> entry : map.entrySet()) {
                sb.append(entry.getKey());
                sb.append(":");
                sb.append(entry.getValue());
                sb.append(RequestTimeModel.DELIMITER);
            }
            return sb.toString();
        }
        return null;
    }

    private static ExtractException interceptException(ExtractException extractException, String str, String str2, String str3) {
        if (extractException.getErrorCode() != 7) {
            nb4.d().b(extractException + "; ulr=" + str, str3);
            j68.a(str, str2, null, str3);
        }
        return appendPlayabilityStatus(extractException, str3);
    }

    private boolean isAgeGatedType(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject != null && (optJSONObject = jSONObject.optJSONObject("playabilityStatus")) != null) {
            if (optJSONObject.has("desktopLegacyAgeGateReason")) {
                return true;
            }
            String optString = optJSONObject.optString("status");
            List asList = Arrays.asList("age_verification_required", "age_check_required");
            if (!TextUtils.isEmpty(optString) && asList.contains(optString.toLowerCase())) {
                return true;
            }
            String optString2 = optJSONObject.optString("reason");
            if (!TextUtils.isEmpty(optString2)) {
                List<String> asList2 = Arrays.asList("confirm your age", "age-restricted", "inappropriate");
                String lowerCase = optString2.toLowerCase();
                for (String str : asList2) {
                    if (lowerCase.contains(str)) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public static boolean isCookieValid(String str) {
        try {
            Map c = p73.c(str);
            String str2 = (String) c.get(RECAPTCHA_KEY);
            if (TextUtils.isEmpty((String) c.get("LOGIN_INFO"))) {
                if (TextUtils.isEmpty(str2)) {
                    return false;
                }
            }
            return true;
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }

    private boolean isDefaultAudio(String str) {
        try {
            return new JSONObject(str).optBoolean("audioIsDefault");
        } catch (JSONException unused) {
            return false;
        }
    }

    private String obtainVisitorData(ClientConfig clientConfig, String str) {
        if (clientConfig.isPoTokenSupported()) {
            try {
                az5 a2 = getPoTokenProvider().a(str);
                if (a2 != null) {
                    return a2.c;
                }
                return null;
            } catch (ExtractException unused) {
                return null;
            }
        } else if (!TextUtils.isEmpty(this.cacheVisitorData)) {
            return this.cacheVisitorData;
        } else {
            String extractVisitorData = extractVisitorData(clientConfig);
            if (!TextUtils.isEmpty(extractVisitorData)) {
                this.cacheVisitorData = extractVisitorData;
            }
            return extractVisitorData;
        }
    }

    private nm4 parse(PageContext pageContext, JSONObject jSONObject, String str, String str2) throws ExtractException, JSONException {
        nm4 parsePlayerResponse;
        JSONObject optJSONObject = jSONObject.optJSONObject("args");
        if (optJSONObject != null) {
            parsePlayerResponse = parseArgs(str, hb9.C(optJSONObject));
            if (TextUtils.isEmpty(str2)) {
                str2 = getJsPlayer(jSONObject);
            }
            parsePlayerResponse.j = str2;
        } else {
            try {
                parsePlayerResponse = parsePlayerResponse(jSONObject, str, str2);
            } catch (ExtractException e) {
                if (isAgeGatedType(jSONObject)) {
                    e.setErrorCode(102);
                }
                throw e;
            }
        }
        if (!pageContext.l() && wy5.a(jSONObject)) {
            throw new ExtractException(23, "format is broken");
        }
        try {
            parsePlayerResponse.k = getSts(jSONObject);
        } catch (JSONException unused) {
            parsePlayerResponse.k = null;
        }
        parsePlayerResponse.t = pageContext.i("EXTRACT_POS");
        filterMediaItem(parsePlayerResponse.i, parsePlayerResponse.r);
        tryConvertSabrItem(parsePlayerResponse);
        decipher(parsePlayerResponse, str2);
        if (pageContext.l()) {
            addPoToken(parsePlayerResponse);
        }
        return parsePlayerResponse;
    }

    private nm4 parseArgs(String str, Map<String, String> map) throws ExtractException {
        nm4 nm4Var = new nm4();
        nm4Var.b = str;
        nm4Var.c = parseTitle(map);
        try {
            nm4Var.f = Long.valueOf(map.get("length_seconds")).longValue();
        } catch (Exception unused) {
        }
        nm4Var.d = YOUTUBE_THUMBNAIL_PREFIX + str + "/sddefault.jpg";
        nm4Var.q = getThumbnails(str);
        List<Map<String, String>> parseFormatMap = parseFormatMap(map);
        if (parseFormatMap != null && parseFormatMap.size() == 0) {
            String str2 = map.get("reason");
            if (TextUtils.isEmpty(str2)) {
                str2 = "Not found format map";
            }
            throw new ExtractException(11, str2);
        }
        parseMediaItemList(parseFormatMap, nm4Var, parseFmtList(map.get("fmt_list")));
        return nm4Var;
    }

    private void parseAutoTranslationSubtitles(List<Subtitle> list, JSONObject jSONObject) throws JSONException {
        if (list != null && !list.isEmpty()) {
            JSONArray jSONArray = jSONObject.getJSONArray("translationLanguages");
            if (jSONArray.length() == 0) {
                return;
            }
            String i = list.get(0).i();
            ArrayList arrayList = new ArrayList(jSONArray.length());
            for (int i2 = 0; i2 < jSONArray.length(); i2++) {
                arrayList.add(Subtitle.p(jSONArray.getJSONObject(i2), i));
            }
            list.addAll(arrayList);
        }
    }

    private Map<String, String> parseFmtList(String str) {
        HashMap hashMap = new HashMap();
        if (str != null && !str.isEmpty()) {
            for (String str2 : str.split(RequestTimeModel.DELIMITER)) {
                String[] split = str2.split("/");
                if (split.length == 2) {
                    hashMap.put(split[0].trim(), split[1].trim());
                }
            }
        }
        return hashMap;
    }

    private List<Map<String, String>> parseFormatMap(Map<String, String> map) {
        ArrayList arrayList = new ArrayList();
        String str = map.get("url_encoded_fmt_stream_map");
        if (!TextUtils.isEmpty(str)) {
            arrayList.addAll(parseFormatMap(str));
        }
        String str2 = map.get("adaptive_fmts");
        if (!TextUtils.isEmpty(str2)) {
            arrayList.addAll(parseFormatMap(str2));
        }
        String str3 = map.get("player_response");
        if (!TextUtils.isEmpty(str3)) {
            arrayList.addAll(parseResponseFormatMap(str3));
        }
        return arrayList;
    }

    private nm4 parseMediaInfo(PageContext pageContext, String str, String str2, String str3) throws ExtractException {
        nm4 nm4Var = null;
        ExtractException e = null;
        for (Pattern pattern : PC_PLAYER_PATTERNS) {
            try {
                nm4Var = parseMediaInfoImpl(pageContext, str2, str3, pattern);
                break;
            } catch (ExtractException e2) {
                e = e2;
            }
        }
        if (nm4Var != null) {
            nm4Var.a = str;
            nm4Var.e = findAlertMessage(str2);
            if (TextUtils.isEmpty(nm4Var.k)) {
                nm4Var.k = findString(str2, STS_PATTERNS);
            }
            return nm4Var;
        }
        throw e;
    }

    private nm4 parseMediaInfoImpl(PageContext pageContext, String str, String str2, Pattern pattern) throws ExtractException {
        JSONObject jSONObject;
        Matcher findMatcher = findMatcher(str, pattern);
        if (findMatcher != null) {
            try {
                try {
                    jSONObject = new JSONObject(findMatcher.group(1));
                } catch (JSONException e) {
                    Pair a2 = cw3.a(str, findMatcher.start());
                    if (a2 != null) {
                        jSONObject = new JSONObject(str.substring(((Integer) a2.first).intValue(), ((Integer) a2.second).intValue() + 1));
                    } else {
                        throw e;
                    }
                }
                return parse(pageContext, jSONObject, str2, findJsPlayerFromPage(str));
            } catch (JSONException e2) {
                throw new ExtractException(9, e2);
            }
        }
        throw new ExtractException(5, "match content failed for parseMediaInfo: " + pattern.toString());
    }

    private om4 parseMediaItem(Map<String, String> map) {
        String str;
        String[] split;
        String str2 = map.get("url");
        if (TextUtils.isEmpty(str2)) {
            str = map.get("cipher");
            if (TextUtils.isEmpty(str)) {
                str = map.get("signatureCipher");
            }
            if (!TextUtils.isEmpty(str) && (split = str.split("&")) != null) {
                for (String str3 : split) {
                    String[] split2 = str3.split("=");
                    if (split2 != null && split2.length == 2) {
                        try {
                            String decode = URLDecoder.decode(split2[1], "UTF-8");
                            if (TextUtils.equals(split2[0], "url")) {
                                str2 = decode;
                            } else {
                                map.put(split2[0], decode);
                            }
                        } catch (Exception e) {
                            e.printStackTrace();
                        }
                    }
                }
            }
        } else {
            str = null;
        }
        om4 b = om4.b(map.get("itag"), this.hasMuxer);
        if (b == null) {
            return null;
        }
        b.c = str2;
        String str4 = map.get("s");
        if (TextUtils.isEmpty(str4)) {
            str4 = map.get("sig");
        }
        String str5 = map.get("sp");
        if (!TextUtils.isEmpty(str5)) {
            b.j = str5;
        }
        b.b = str;
        b.d = str4;
        b.e = map.get("type");
        String str6 = map.get("clen");
        b.f = str6;
        if (TextUtils.isEmpty(str6)) {
            b.f = map.get("contentLength");
        }
        b.g = map.get(Format.Fields.LAST_MODIFIED);
        b.h = map.get("width");
        b.i = map.get("height");
        return b;
    }

    private nm4 parseMediaItemList(List<Map<String, String>> list, nm4 nm4Var, Map<String, String> map) {
        if (nm4Var == null) {
            nm4Var = new nm4();
        }
        if (nm4Var.i == null) {
            nm4Var.i = new ArrayList();
        }
        HashSet hashSet = new HashSet();
        for (om4 om4Var : nm4Var.i) {
            hashSet.add(om4Var.g());
        }
        for (Map<String, String> map2 : list) {
            if (!hashSet.contains(map2.get("itag"))) {
                String str = map2.get("audioTrack");
                if (TextUtils.isEmpty(str) || isDefaultAudio(str)) {
                    if ("36".equals(map2.get("itag")) && map != null && map.containsKey("36") && map.get("36").endsWith("x180")) {
                        map2.put("itag", "1800");
                    }
                    om4 parseMediaItem = parseMediaItem(map2);
                    if (parseMediaItem != null) {
                        if (nm4Var.f == 0 && map2.containsKey("approxDurationMs")) {
                            long parseLong = Long.parseLong(map2.get("approxDurationMs"));
                            int i = ((parseLong % 1000) > 0L ? 1 : ((parseLong % 1000) == 0L ? 0 : -1));
                            long j = parseLong / 1000;
                            if (i != 0) {
                                j++;
                            }
                            nm4Var.f = j;
                        }
                        nm4Var.i.add(parseMediaItem);
                    }
                }
            }
        }
        return nm4Var;
    }

    private nm4 parseMobilePageImpl(PageContext pageContext, String str, String str2, String str3) throws ExtractException {
        String findString = findString(str3, MOBILE_PLAYER_PATTERNS);
        if (!TextUtils.isEmpty(findString)) {
            try {
                nm4 parse = parse(pageContext, new JSONObject(findString), str2, findJsPlayerFromPage(str3));
                if (parse != null) {
                    parse.a = str;
                    parse.e = findAlertMessage(str3);
                    if (TextUtils.isEmpty(parse.k)) {
                        parse.k = findString(str3, STS_PATTERNS);
                    }
                }
                return parse;
            } catch (JSONException e) {
                throw new ExtractException(9, e);
            }
        }
        throw new ExtractException(6, "parseMobilePage match failed.");
    }

    private nm4 parsePlayerResponse(JSONObject jSONObject, String str, String str2) throws ExtractException {
        JSONObject optJSONObject;
        String parsePlayerResponseVideoId = parsePlayerResponseVideoId(jSONObject);
        if (TextUtils.isEmpty(parsePlayerResponseVideoId) && jSONObject.has("playerResponse") && (optJSONObject = jSONObject.optJSONObject("playerResponse")) != null) {
            parsePlayerResponseVideoId = parsePlayerResponseVideoId(optJSONObject);
            jSONObject = optJSONObject;
        }
        if (!TextUtils.isEmpty(parsePlayerResponseVideoId) && !TextUtils.equals(str, parsePlayerResponseVideoId)) {
            throw new ExtractException(10, "The response video id not match! request = " + str + ", response = " + parsePlayerResponseVideoId);
        }
        nk6 parseResponseFormatMap = parseResponseFormatMap(jSONObject);
        List<Map<String, String>> list = (List) parseResponseFormatMap.a;
        if (list != null && !list.isEmpty()) {
            nm4 nm4Var = new nm4();
            nm4Var.r = ts3.h(jSONObject, "streamingData", "serverAbrStreamingUrl");
            nm4Var.s = ts3.h(jSONObject, "playerConfig", "mediaCommonConfig", "mediaUstreamerRequestConfig", "videoPlaybackUstreamerConfig");
            nm4Var.u = ts3.h(jSONObject, "streamingData", "dashManifestUrl");
            nm4Var.v = ts3.h(jSONObject, "streamingData", "hlsManifestUrl");
            try {
                JSONObject jSONObject2 = jSONObject.getJSONObject("videoDetails");
                if (jSONObject2 != null) {
                    nm4Var.c = jSONObject2.optString("title");
                    nm4Var.l = jSONObject2.optString("author");
                    nm4Var.f = Long.valueOf(jSONObject2.optString("lengthSeconds")).longValue();
                    nm4Var.w = jSONObject2.optBoolean("isLive");
                    nm4Var.x = jSONObject2.optBoolean("isPostLiveDvr");
                    nm4Var.y = jSONObject2.optBoolean("isLiveContent");
                    nm4Var.z = mc5.a(jSONObject2.optString("lengthSeconds"));
                    lb9.f(str, nm4Var.c, nm4Var.l);
                }
                if (yw5.e()) {
                    JSONObject jSONObject3 = jSONObject.getJSONObject("captions").getJSONObject("playerCaptionsTracklistRenderer");
                    List<Subtitle> parseSubtitles = parseSubtitles(jSONObject3.getJSONArray("captionTracks"));
                    nm4Var.n = parseSubtitles;
                    parseAutoTranslationSubtitles(parseSubtitles, jSONObject3);
                    ga2.a().f(nm4Var.n);
                }
            } catch (Throwable th) {
                th.printStackTrace();
            }
            nm4Var.b = str;
            nm4Var.j = str2;
            nm4Var.d = YOUTUBE_THUMBNAIL_PREFIX + str + "/sddefault.jpg";
            nm4Var.q = getThumbnails(str);
            parseMediaItemList(list, nm4Var, null);
            d78.b(nm4Var, list);
            if (nm4Var.x) {
                e16.h(nm4Var);
            }
            return nm4Var;
        }
        throw new ExtractException(11, "parse format map failed for parsePlayerResponse, extra msg :" + ((String) parseResponseFormatMap.b));
    }

    @Nullable
    private String parsePlayerResponseVideoId(JSONObject jSONObject) {
        return ts3.h(jSONObject, "videoDetails", IntentUtil.KEY_SNAPTUBE_VIDEO_ID);
    }

    private List<Map<String, String>> parseResponseFormatMap(String str) {
        ArrayList arrayList = new ArrayList();
        try {
            return (List) parseResponseFormatMap(new JSONObject(str)).a;
        } catch (JSONException e) {
            e.printStackTrace();
            return arrayList;
        }
    }

    private List<Subtitle> parseSubtitles(JSONArray jSONArray) throws JSONException {
        Subtitle subtitle = null;
        if (jSONArray == null || jSONArray.length() == 0) {
            return null;
        }
        ArrayList arrayList = new ArrayList(jSONArray.length());
        for (int i = 0; i < jSONArray.length(); i++) {
            Subtitle n = Subtitle.n(jSONArray.getJSONObject(i));
            if (n != null) {
                if (n.j().booleanValue() && subtitle == null) {
                    subtitle = n;
                } else {
                    arrayList.add(n);
                }
            }
        }
        if (subtitle != null) {
            arrayList.add(subtitle);
        }
        return arrayList;
    }

    private String parseTitle(Map<String, String> map) {
        String str = map.get("title");
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        String str2 = map.get("player_response");
        if (TextUtils.isEmpty(str2)) {
            return str;
        }
        try {
            return new JSONObject(str2).getJSONObject("videoDetails").getString("title");
        } catch (JSONException e) {
            e.printStackTrace();
            return str;
        }
    }

    private String parseYtcfg(String str) throws ExtractException {
        Matcher matcher = PATTERN_YT_CFG.matcher(str);
        if (matcher.find()) {
            return matcher.group(1);
        }
        throw new ExtractException(6, "cannot find yt cfg");
    }

    private JSONObject preparePlayerApiBody(PageContext pageContext, ClientConfig clientConfig, String str, boolean z) throws ExtractException {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("context", getRequestContext(clientConfig, str));
            jSONObject.put(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, str);
            addCheckOkParams(jSONObject);
            if (clientConfig.requireJsPlayer()) {
                addPlaybackContext(str, jSONObject);
            }
            if (clientConfig == ClientConfig.REEL_API_ANDROID) {
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put(IntentUtil.KEY_SNAPTUBE_VIDEO_ID, str);
                jSONObject.put("playerRequest", jSONObject2);
                jSONObject.put("disablePlayerResponse", false);
            }
            if (!gm3.d().g().c()) {
                return jSONObject;
            }
            if (!z && clientConfig.isPoTokenSupported()) {
                if (pageContext.k() && getPoTokenProvider().b(str) == null) {
                    return jSONObject;
                }
                pageContext.p(true);
                az5 a2 = getPoTokenProvider().a(str);
                if (a2 != null) {
                    try {
                        JSONObject optJSONObject = jSONObject.getJSONObject("context").optJSONObject(HostConfigType.CLIENT);
                        if (optJSONObject != null) {
                            optJSONObject.put("visitorData", a2.c);
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("poToken", a2.a);
                            jSONObject.put("serviceIntegrityDimensions", jSONObject3);
                        }
                        pageContext.q(true);
                    } catch (JSONException unused) {
                    }
                }
            }
            return jSONObject;
        } catch (JSONException e) {
            throw new ExtractException(9, e);
        }
    }

    private void resolveNParam(nm4 nm4Var, String str) throws ParsingException {
        List<om4> list;
        if (nm4Var != null && (list = nm4Var.i) != null) {
            for (om4 om4Var : list) {
                String str2 = om4Var.c;
                if (!TextUtils.isEmpty(str2)) {
                    String j = ca9.h(str).j(nm4Var.b, str2);
                    if (!TextUtils.isEmpty(j)) {
                        om4Var.c = j;
                    }
                }
            }
        }
    }

    private void throwExtractException(Throwable th, int i) throws ExtractException {
        if (th instanceof ExtractException) {
            throw ((ExtractException) th);
        }
        throw new ExtractException(i, th);
    }

    private void tryConvertSabrItem(nm4 nm4Var) {
        for (om4 om4Var : nm4Var.i) {
            if (TextUtils.isEmpty(om4Var.c) && !TextUtils.isEmpty(nm4Var.r)) {
                om4Var.c = nm4Var.r;
            }
        }
    }

    private static void tryLogPlayerUrl(String str, nm4 nm4Var, String str2) {
        if (nm4Var != null && nm4Var.g && TextUtils.isEmpty(nm4Var.j) && !TextUtils.isEmpty(str2)) {
            nb4.d().b(str, str2);
        }
    }

    private void updateBotLoginRequiredStatus(ClientConfig clientConfig, JSONObject jSONObject) {
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3;
        JSONObject optJSONObject4 = jSONObject.optJSONObject("playabilityStatus");
        if (optJSONObject4 == null) {
            return;
        }
        String optString = optJSONObject4.optString("reason");
        boolean z = true;
        if (!TextUtils.isEmpty(optString) && ac0.a(optString)) {
            this.isBotLoginRequired = true;
        } else if (!clientConfig.isBotDetectType()) {
        } else {
            this.isBotLoginRequired = false;
            if (!TextUtils.equals(optJSONObject4.optString("status"), "LOGIN_REQUIRED") || (optJSONObject = optJSONObject4.optJSONObject("errorScreen")) == null || (optJSONObject2 = optJSONObject.optJSONObject("playerErrorMessageRenderer")) == null || (optJSONObject3 = optJSONObject2.optJSONObject("subreason")) == null) {
                return;
            }
            JSONArray optJSONArray = optJSONObject3.optJSONArray("runs");
            this.isBotLoginRequired = (optJSONArray == null || optJSONArray.length() <= 1) ? false : false;
        }
    }

    private void updateContextLanguage(JSONObject jSONObject) {
        JSONObject optJSONObject;
        if (jSONObject == null || (optJSONObject = jSONObject.optJSONObject(HostConfigType.CLIENT)) == null) {
            return;
        }
        String language = Locale.getDefault().getLanguage();
        if (!TextUtils.isEmpty(language)) {
            try {
                optJSONObject.put("hl", language);
            } catch (Throwable unused) {
            }
        }
    }

    public Context getAppContext() {
        return this.mAppContext;
    }

    public String getVideoPage(String str) throws ExtractException {
        return getNotNullString(str, buildHeader("Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/127.0.0.0 Safari/537.36", getValidCookieOrNull()));
    }

    public boolean isBotLoginRequired() {
        return this.isBotLoginRequired;
    }

    public boolean isLogin() {
        return hasAuthCookie();
    }

    public nm4 parseByMobilePage(PageContext pageContext, String str) throws ExtractException {
        String f = hb9.f(str);
        HashMap hashMap = new HashMap();
        String a2 = p73.a(f, this.mAppContext);
        if (a2 != null) {
            hashMap.put(HttpHeader.KEY_COOKIE, a2);
        }
        hashMap.put("User-Agent", "Mozilla/5.0 (iPad; CPU OS 16_7_10 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1,gzip(gfe)");
        String notNullString = getNotNullString(f, hashMap);
        String b = hu.b(notNullString, true);
        try {
            nm4 parseMobilePageImpl = parseMobilePageImpl(pageContext, f, str, notNullString);
            tryLogPlayerUrl("parseByMobilePage: playerUrl is empty", parseMobilePageImpl, notNullString);
            return fillArtist(parseMobilePageImpl, b);
        } catch (ExtractException e) {
            throw interceptException(e, f, a2, notNullString);
        }
    }

    public nm4 parseByPcPage(PageContext pageContext, String str) throws ExtractException {
        String k = hb9.k(str);
        if (!TextUtils.isEmpty(k)) {
            String videoPage = getVideoPage(buildPcWatchUrl(k));
            try {
                nm4 parseMediaInfo = parseMediaInfo(pageContext, str, videoPage, k);
                tryLogPlayerUrl("parseByPcPage: playerUrl is empty", parseMediaInfo, videoPage);
                return fillArtist(parseMediaInfo, hu.b(videoPage, false));
            } catch (ExtractException e) {
                throw interceptException(e, str, getValidCookieOrNull(), videoPage);
            }
        }
        throw new ExtractException(1, "can't parse videoId");
    }

    public nm4 parseByPlayerApi(PageContext pageContext, ClientConfig clientConfig, String str) throws ExtractException {
        JSONObject jSONObject;
        String i = pageContext.i("playerUrl");
        boolean c = pageContext.c("from_player");
        j73 fetchPlayApiResponse = fetchPlayApiResponse(pageContext, clientConfig, str, false);
        nm4 nm4Var = null;
        JSONObject jSONObject2 = null;
        if (fetchPlayApiResponse != null) {
            try {
                try {
                    jSONObject = new JSONObject(fetchPlayApiResponse.j());
                } catch (ExtractException e) {
                    e = e;
                }
                try {
                    nm4Var = parse(pageContext, jSONObject, str, i);
                    if (c) {
                        fillFramesToMediaInfo(extractPreviewFrames(jSONObject), nm4Var);
                    }
                } catch (ExtractException e2) {
                    e = e2;
                    jSONObject2 = jSONObject;
                    updateBotLoginRequiredStatus(clientConfig, jSONObject2);
                    if (this.isBotLoginRequired) {
                        e.setErrorCode(101);
                        if (pageContext.l()) {
                            mq3.t().p();
                        }
                    }
                    throw appendPlayabilityStatus(e, jSONObject2);
                }
            } catch (JSONException e3) {
                throw new ExtractException(9, e3);
            }
        }
        checkAndFillArtist(nm4Var, str);
        if (clientConfig.isTvClient()) {
            fillTitle(nm4Var, str);
        }
        return nm4Var;
    }

    public void setAppContext(Context context) {
        this.mAppContext = context;
        if (this.decipher == null) {
            this.decipher = gm3.d().j();
        }
    }

    public void setDecipher(fe1 fe1Var) {
        this.decipher = fe1Var;
    }

    public void setHasMuxer(boolean z) {
        this.hasMuxer = z;
    }

    @NonNull
    private nk6 parseResponseFormatMap(JSONObject jSONObject) {
        String message;
        ArrayList arrayList = new ArrayList();
        try {
            JSONObject jSONObject2 = jSONObject.getJSONObject("streamingData");
            JSONArray optJSONArray = jSONObject2.optJSONArray("formats");
            JSONArray optJSONArray2 = jSONObject2.optJSONArray("adaptiveFormats");
            if (optJSONArray != null) {
                addFormatMapsToList(optJSONArray, arrayList);
            }
            if (optJSONArray2 != null) {
                addFormatMapsToList(optJSONArray2, arrayList);
            }
            message = null;
        } catch (JSONException e) {
            e.printStackTrace();
            message = e.getMessage();
        }
        return new nk6(arrayList, message);
    }

    private static ExtractException appendPlayabilityStatus(ExtractException extractException, @NonNull JSONObject jSONObject) {
        String str;
        JSONObject optJSONObject;
        JSONObject optJSONObject2;
        JSONObject optJSONObject3 = jSONObject.optJSONObject("playabilityStatus");
        StringBuilder sb = new StringBuilder();
        String str2 = null;
        if (optJSONObject3 != null) {
            String optString = optJSONObject3.optString("reason");
            sb.append("status: ");
            sb.append(optJSONObject3.optString("status"));
            sb.append(", reason: ");
            sb.append(optString);
            JSONObject optJSONObject4 = optJSONObject3.optJSONObject("errorScreen");
            if (optJSONObject4 != null && (optJSONObject = optJSONObject4.optJSONObject("playerErrorMessageRenderer")) != null && (optJSONObject2 = optJSONObject.optJSONObject("subreason")) != null) {
                str2 = getString(optJSONObject2);
                sb.append(", subreason: ");
                sb.append(str2);
            }
            extractException.setExtraMsg(sb.toString());
            str = str2;
            str2 = optString;
        } else {
            str = null;
        }
        extractException.setReason(str2);
        extractException.setSubreason(str);
        return extractException;
    }

    private List<Map<String, String>> parseFormatMap(String str) {
        ArrayList arrayList = new ArrayList();
        for (String str2 : str.split(RequestTimeModel.DELIMITER)) {
            arrayList.add(hb9.E(str2));
        }
        return arrayList;
    }
}
