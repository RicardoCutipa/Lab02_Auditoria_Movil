package com.snaptube.extractor.pluginlib.youtube;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.dataadapter.youtube.Constants;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.video.videoextractor.net.HttpHeader;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import o.tj5;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public enum ClientConfig {
    MWEB("MWEB", "2.20250311.03.00", true, Constants.MOBILE_HOST) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.1
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "Mozilla/5.0 (iPad; CPU OS 16_7_10 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1,gzip(gfe)");
        }
    },
    ONESIE_MWEB("MWEB", "2.20241202.07.00", true, Constants.MOBILE_HOST) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.2
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "Mozilla/5.0 (iPad; CPU OS 16_7_10 like Mac OS X) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/16.6 Mobile/15E148 Safari/604.1,gzip(gfe)");
        }
    },
    WEB_EMBEDDED("WEB_EMBEDDED_PLAYER", "1.20250310.01.00"),
    ANDROID_CREATOR("ANDROID_CREATOR", "24.30.100", false, Constants.MOBILE_HOST) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.3
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.android.apps.youtube.creator/" + getClientVersion() + " (Linux; U; " + tj5.b() + ") gzip");
            addAndroidFields(jSONObject);
        }
    },
    IOS_API("IOS", "20.10.4", false, Constants.MOBILE_HOST) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.4
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.ios.youtube/" + getClientVersion() + " (iPhone16,2; U; CPU iOS 18_2_1 like Mac OS X;)");
            addIOSFields(jSONObject);
        }
    },
    VISIONOS("VISIONOS", "0.1", false),
    ANDROID_MUSIC_API("ANDROID_MUSIC", "7.11.50", false, Constants.MUSIC_HOST) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.5
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.android.apps.youtube.music/" + getClientVersion() + " (Linux; U; " + tj5.b() + ") gzip");
            addAndroidFields(jSONObject);
        }
    },
    WEB_MUSIC_API("WEB_REMIX", "1.20250310.01.00", true, Constants.MUSIC_HOST),
    DESKTOP("WEB", "2.20250312.04.00") { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.6
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("platform", "DESKTOP");
        }
    },
    TV_EMBEDDED("TVHTML5_SIMPLY_EMBEDDED_PLAYER", MBridgeConstans.NATIVE_VIDEO_VERSION),
    TV_API("TVHTML5", "7.20250312.16.00") { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.7
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "Mozilla/5.0 (ChromiumStylePlatform) Cobalt/Version");
        }
    },
    ONESIE_TV_API("TVHTML5", "7.20250120.19.00") { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.8
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "Mozilla/5.0 (ChromiumStylePlatform) Cobalt/Version");
        }
    },
    WEB_SAFARI("WEB", "2.20250312.04.00") { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.9
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "Mozilla/5.0 (Macintosh; Intel Mac OS X 10_15_7) AppleWebKit/605.1.15 (KHTML, like Gecko) Version/15.5 Safari/605.1.15,gzip(gfe)");
        }
    },
    WEB_CREATOR("WEB_CREATOR", "1.20250312.03.01"),
    ANDROID_VR("ANDROID_VR", "1.62.27", false) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.10
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.android.apps.youtube.vr.oculus/" + getClientVersion() + " (Linux; U; Android 12L; eureka-user Build/SQ3A.220605.009.A1) gzip");
            jSONObject.put("deviceMake", "Oculus");
            jSONObject.put("deviceModel", "Quest 3");
            jSONObject.put("androidSdkVersion", "32");
            jSONObject.put("osName", "Android");
            jSONObject.put("osVersion", "12L");
        }
    },
    ANDROID_TESTSUITE("ANDROID_TESTSUITE", "1.9", false) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.11
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.android.youtube/" + getClientVersion() + " (Linux; U; Android 11) gzip");
            jSONObject.put("androidSdkVersion", "30");
            jSONObject.put("osName", "Android");
            jSONObject.put("osVersion", "11");
        }
    },
    ANDROID_PRODUCER("ANDROID_PRODUCER", "0.111.1", false) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.12
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.android.apps.youtube.producer/" + getClientVersion() + " (Linux; U; Android 11) gzip");
            jSONObject.put("androidSdkVersion", "30");
            jSONObject.put("osName", "Android");
            jSONObject.put("osVersion", "11");
        }
    },
    IOS_MUSIC("IOS_MUSIC", "7.08.2", false) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.13
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.ios.youtubemusic/" + getClientVersion() + " (iPhone16,2; U; CPU iOS 17_5_1 like Mac OS X;)");
            addIOSFields(jSONObject);
        }
    },
    IOS_CREATOR("IOS_CREATOR", "24.30.100", false) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.14
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.ios.ytcreator/" + getClientVersion() + "iPhone16,2; U; CPU iOS 17_5_1 like Mac OS X;)");
            addIOSFields(jSONObject);
        }
    },
    MEDIACONNECT("MEDIA_CONNECT_FRONTEND", "0.1", false),
    YOUTUBEWEB_HTML_PC("WEB", "2.20240718.01.00"),
    YOUTUBEWEB_HTML_MOBILE("MWEB", "2.20240726.01.00"),
    YOUTUBEAPI("ANDROID", "19.28.35", false),
    YOUTUBEWEB_EMBED_PLAYER("ANDROID_EMBEDDED_PLAYER", "19.28.35", false, Constants.MOBILE_HOST),
    ANDROID_API("ANDROID", "20.10.38", false, Constants.MOBILE_HOST) { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.15
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("userAgent", "com.google.android.youtube/" + getClientVersion() + " (Linux; U; " + tj5.b() + ") gzip");
            jSONObject.put("androidSdkVersion", tj5.a());
        }
    },
    REEL_API_ANDROID("ANDROID", "19.28.35", false, "youtubei.googleapis.com") { // from class: com.snaptube.extractor.pluginlib.youtube.ClientConfig.16
        @Override // com.snaptube.extractor.pluginlib.youtube.ClientConfig
        public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
            jSONObject.put("androidSdkVersion", tj5.a());
        }
    };
    
    private static final List<ClientConfig> BOT_DETECT_TYPES;
    private final String clientName;
    private final String clientVersion;
    private JSONObject contextClient;
    private final String host;
    private final boolean requireJsPlayer;

    static {
        ClientConfig clientConfig;
        ClientConfig clientConfig2;
        ClientConfig clientConfig3;
        ClientConfig clientConfig4;
        ClientConfig clientConfig5;
        ClientConfig clientConfig6;
        BOT_DETECT_TYPES = Arrays.asList(clientConfig4, clientConfig, clientConfig2, clientConfig3, clientConfig6, clientConfig5);
    }

    public static ClientConfig getConfig(String str) {
        return valueOf(str.toUpperCase(Locale.US));
    }

    public void addAndroidFields(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("androidSdkVersion", tj5.a());
        jSONObject.put("osName", "Android");
        jSONObject.put("osVersion", tj5.d());
    }

    public void addClientFields(@NonNull JSONObject jSONObject) throws JSONException {
    }

    public void addIOSFields(@NonNull JSONObject jSONObject) throws JSONException {
        jSONObject.put("deviceMake", "Apple");
        jSONObject.put("deviceModel", "iPhone16,2");
        jSONObject.put("osName", "iPhone");
        jSONObject.put("osVersion", "18.3.2.22D82");
    }

    public String getClientName() {
        return this.clientName;
    }

    public String getClientVersion() {
        return this.clientVersion;
    }

    @NonNull
    public final JSONObject getContextClient() {
        JSONObject jSONObject = this.contextClient;
        if (jSONObject != null) {
            return jSONObject;
        }
        JSONObject jSONObject2 = new JSONObject();
        try {
            jSONObject2.put("clientName", this.clientName);
            jSONObject2.put("clientVersion", this.clientVersion);
            addClientFields(jSONObject2);
            this.contextClient = jSONObject2;
            return jSONObject2;
        } catch (JSONException e) {
            throw new RuntimeException(e);
        }
    }

    @NonNull
    public String getExtractorType() {
        return name().toLowerCase(Locale.US);
    }

    public final Map<String, String> getHeaders() {
        HashMap hashMap = new HashMap();
        hashMap.put(HttpHeader.KEY_ORIGIN, Format.DOWNLOAD_HTTPS + this.host);
        String userAgent = getUserAgent();
        if (!TextUtils.isEmpty(userAgent)) {
            hashMap.put("User-Agent", userAgent);
        }
        return hashMap;
    }

    public String getHost() {
        return this.host;
    }

    @Nullable
    public String getUserAgent() {
        return getContextClient().optString("userAgent");
    }

    public boolean isBotDetectType() {
        return BOT_DETECT_TYPES.contains(this);
    }

    public boolean isEmbedded() {
        return name().contains("embedded".toUpperCase(Locale.US));
    }

    public boolean isLoginAuthSupport() {
        if (this != ANDROID_CREATOR && this != IOS_CREATOR && this != IOS_API && this != DESKTOP && this != REEL_API_ANDROID && this != ANDROID_VR && this != ANDROID_MUSIC_API && this != VISIONOS) {
            return true;
        }
        return false;
    }

    public boolean isNeedVisitorDataHeader() {
        if (this != WEB_EMBEDDED && this != DESKTOP && this != IOS_API && this != ANDROID_VR && this != TV_API && this != ONESIE_TV_API && this != ONESIE_MWEB) {
            return false;
        }
        return true;
    }

    public boolean isOnesieRequest() {
        if (this != ONESIE_MWEB && this != ONESIE_TV_API) {
            return false;
        }
        return true;
    }

    public boolean isPlayerApi() {
        if (this != YOUTUBEWEB_HTML_MOBILE && this != YOUTUBEWEB_HTML_PC && this != YOUTUBEAPI) {
            return true;
        }
        return false;
    }

    public boolean isPoTokenSupported() {
        if (this != MWEB && this != DESKTOP && this != WEB_SAFARI && this != WEB_CREATOR && this != WEB_MUSIC_API && this != IOS_API && this != ANDROID_MUSIC_API && this != ONESIE_MWEB) {
            return false;
        }
        return true;
    }

    public boolean isTvClient() {
        if (this != TV_API && this != ONESIE_TV_API) {
            return false;
        }
        return true;
    }

    public boolean requireJsPlayer() {
        return this.requireJsPlayer;
    }

    ClientConfig(String str, String str2) {
        this(str, str2, true, Constants.WEB_HOST);
    }

    ClientConfig(String str, String str2, boolean z) {
        this(str, str2, z, Constants.WEB_HOST);
    }

    ClientConfig(String str, String str2, boolean z, String str3) {
        this.contextClient = null;
        this.clientName = str;
        this.clientVersion = str2;
        this.requireJsPlayer = z;
        this.host = str3;
    }
}
