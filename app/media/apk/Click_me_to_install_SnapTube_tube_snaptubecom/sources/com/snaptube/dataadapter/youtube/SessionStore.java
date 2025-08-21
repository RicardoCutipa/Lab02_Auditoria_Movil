package com.snaptube.dataadapter.youtube;

import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.snaptube.dataadapter.TraceContext;
import com.snaptube.dataadapter.utils.StringUnicodeUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.ClientSettings;
import java.io.IOException;
import java.util.List;
import java.util.Locale;
import o.di6;
import o.ee5;
import o.gk6;
import o.hk6;
import o.m73;
import o.p51;
import o.q51;
import o.qv3;
/* loaded from: classes3.dex */
public class SessionStore {
    private q51 cookieJar;
    private volatile ClientSettings desktopClientSettings;
    private volatile ClientSettings desktopMusicClientSettings;
    private volatile ClientSettings mobileClientSettings;

    /* loaded from: classes3.dex */
    public static class SessionStoreBuilder {
        private q51 cookieJar;
        private ClientSettings desktopClientSettings;
        private ClientSettings desktopMusicClientSettings;
        private ClientSettings mobileClientSettings;

        public SessionStore build() {
            return new SessionStore(this.cookieJar, this.mobileClientSettings, this.desktopClientSettings, this.desktopMusicClientSettings);
        }

        public SessionStoreBuilder cookieJar(q51 q51Var) {
            this.cookieJar = q51Var;
            return this;
        }

        public SessionStoreBuilder desktopClientSettings(ClientSettings clientSettings) {
            this.desktopClientSettings = clientSettings;
            return this;
        }

        public SessionStoreBuilder desktopMusicClientSettings(ClientSettings clientSettings) {
            this.desktopMusicClientSettings = clientSettings;
            return this;
        }

        public SessionStoreBuilder mobileClientSettings(ClientSettings clientSettings) {
            this.mobileClientSettings = clientSettings;
            return this;
        }

        public String toString() {
            q51 q51Var = this.cookieJar;
            ClientSettings clientSettings = this.mobileClientSettings;
            ClientSettings clientSettings2 = this.desktopClientSettings;
            ClientSettings clientSettings3 = this.desktopMusicClientSettings;
            return "SessionStore.SessionStoreBuilder(cookieJar=" + q51Var + ", mobileClientSettings=" + clientSettings + ", desktopClientSettings=" + clientSettings2 + ", desktopMusicClientSettings=" + clientSettings3 + ")";
        }
    }

    public SessionStore(q51 q51Var, ClientSettings clientSettings, ClientSettings clientSettings2, ClientSettings clientSettings3) {
        this.cookieJar = q51Var;
        this.mobileClientSettings = clientSettings;
        this.desktopClientSettings = clientSettings2;
        this.desktopMusicClientSettings = clientSettings3;
    }

    public static SessionStoreBuilder builder() {
        return new SessionStoreBuilder();
    }

    private String cookieHeader(List<p51> list) {
        StringBuilder sb = new StringBuilder();
        int size = list.size();
        for (int i = 0; i < size; i++) {
            if (i > 0) {
                sb.append("; ");
            }
            p51 p51Var = list.get(i);
            sb.append(p51Var.i());
            sb.append('=');
            sb.append(p51Var.o());
        }
        return sb.toString();
    }

    private static String extractConfigAt(String str, int i, String str2) {
        int length;
        int i2;
        int skipBlank;
        char charAt = str.charAt(i - 1);
        if (isQuote(charAt)) {
            length = str.indexOf(charAt, i);
            i2 = length + 1;
        } else {
            length = str2.length() + i;
            i2 = length;
        }
        if (length < 0 || !str2.equals(str.substring(i, length)) || (skipBlank = skipBlank(str, i2)) == str.length()) {
            return null;
        }
        char charAt2 = str.charAt(skipBlank);
        if (charAt2 != ',' && charAt2 != ':' && charAt2 != '=') {
            return null;
        }
        int skipBlank2 = skipBlank(str, skipBlank + 1);
        char charAt3 = str.charAt(skipBlank2);
        if (isQuote(charAt3)) {
            return readJsonString(str, skipBlank2);
        }
        if (!Character.isDigit(charAt3) && charAt3 != '.') {
            return null;
        }
        return readJsonNumber(str, skipBlank2);
    }

    private static String extractConfigValue(String str, String str2) {
        String extractConfigAt;
        int i = -1;
        do {
            i = str.indexOf(str2, i + 1);
            if (i > 1 && (extractConfigAt = extractConfigAt(str, i, str2)) != null) {
                return extractConfigAt;
            }
        } while (i > 0);
        return null;
    }

    private ClientSettings getMobileClientSettings() {
        String identityToken;
        if (this.mobileClientSettings != null && (((identityToken = this.mobileClientSettings.getIdentityToken()) == null || identityToken.length() <= 0) && isYoutubeLogin())) {
            return null;
        }
        return this.mobileClientSettings;
    }

    private static boolean isQuote(char c) {
        return c == '\'' || c == '\"';
    }

    private static String readJsonNumber(String str, int i) {
        char charAt;
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (i < str.length() && ((charAt = str.charAt(i)) != '.' || !z)) {
            if (charAt == '.') {
                z = true;
            } else if (!Character.isDigit(charAt)) {
                break;
            }
            sb.append(charAt);
            i++;
        }
        return sb.toString();
    }

    private static String readJsonString(String str, int i) {
        char charAt;
        char charAt2 = str.charAt(i);
        int i2 = i + 1;
        StringBuilder sb = new StringBuilder();
        boolean z = false;
        while (i2 < str.length() && ((charAt = str.charAt(i2)) != charAt2 || z)) {
            if (z) {
                sb.append(charAt);
                z = false;
            } else if (charAt == '\\') {
                sb.append(charAt);
                z = true;
            } else {
                if (isQuote(charAt)) {
                    sb.append('\\');
                }
                sb.append(charAt);
            }
            i2++;
        }
        if (i2 == str.length()) {
            return null;
        }
        qv3 qv3Var = new qv3();
        String sb2 = sb.toString();
        return StringUnicodeUtil.unicodeStr2String(qv3Var.b("\"" + sb2 + "\"").k());
    }

    private static int skipBlank(String str, int i) {
        while (i < str.length() && Character.isWhitespace(str.charAt(i))) {
            i++;
        }
        return i;
    }

    public String findCookieValue(String str) {
        List<p51> loadForRequest = this.cookieJar.loadForRequest(m73.m("https://www.youtube.com"));
        if (loadForRequest != null && loadForRequest.size() > 0) {
            for (p51 p51Var : loadForRequest) {
                if (str.equals(p51Var.i())) {
                    return p51Var.o();
                }
            }
        }
        return null;
    }

    public ClientSettings getClientSettings(ClientSettings.Type type) {
        if (type == ClientSettings.Type.DESKTOP) {
            return this.desktopClientSettings;
        }
        if (type == ClientSettings.Type.DESKTOP_MUSIC) {
            return this.desktopMusicClientSettings;
        }
        if (type == ClientSettings.Type.MOBILE) {
            return getMobileClientSettings();
        }
        if (type == ClientSettings.Type.DESKTOP_NULL || type == ClientSettings.Type.MOBILE_NULL) {
            return null;
        }
        throw new IllegalArgumentException("Unknown type " + type);
    }

    public q51 getCookieJar() {
        return this.cookieJar;
    }

    public boolean isYoutubeLogin() {
        List<p51> loadForRequest;
        q51 q51Var = this.cookieJar;
        if (q51Var == null || (loadForRequest = q51Var.loadForRequest(m73.m("https://www.youtube.com"))) == null || loadForRequest.size() <= 0) {
            return false;
        }
        for (p51 p51Var : loadForRequest) {
            if ("LOGIN_INFO".equals(p51Var.i())) {
                String o2 = p51Var.o();
                if (o2 == null || o2.length() <= 10) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    public String parseCookieStr(m73 m73Var) {
        List loadForRequest = this.cookieJar.loadForRequest(m73Var);
        if (loadForRequest != null && !loadForRequest.isEmpty()) {
            return cookieHeader(loadForRequest);
        }
        return "";
    }

    public ClientSettings updateClientSettings(ee5 ee5Var, ClientSettings.Type type) throws IOException {
        String str;
        Locale locale = Locale.getDefault();
        String format = String.format("%s-%s,%s,en-US;q=0.8,en;q=0.6", locale.getLanguage(), locale.getCountry(), locale.getLanguage());
        ClientSettings.Type type2 = ClientSettings.Type.DESKTOP_MUSIC;
        if (type == type2) {
            str = Constants.YTB_MUSIC_HOME;
        } else {
            str = "https://www.youtube.com";
        }
        di6.a a = new di6.a().s(str).a(Headers.ACCEPT_LANGUAGE, format);
        ClientSettings.Type type3 = ClientSettings.Type.MOBILE;
        if (type != type3 && type != ClientSettings.Type.MOBILE_NULL) {
            a.a(Headers.USER_AGENT, UserAgents.DESKTOP);
        } else {
            a.a(Headers.USER_AGENT, UserAgents.IPHONE);
        }
        di6 b = a.b();
        m73 k = b.k();
        TraceContext.log("updateClientSettings Request: " + k);
        gk6 execute = FirebasePerfOkHttpClient.execute(ee5Var.a(b));
        if (execute.isSuccessful()) {
            hk6 a2 = execute.a();
            if (a2 != null) {
                String string = a2.string();
                TraceContext.http(string);
                String extractConfigValue = extractConfigValue(string, "INNERTUBE_CONTEXT_CLIENT_VERSION");
                if (TextUtils.isEmpty(extractConfigValue)) {
                    extractConfigValue = Constants.DEF_CLIENT_VERSION;
                }
                ClientSettings build = ClientSettings.builder().type(type).clientName(extractConfigValue(string, "INNERTUBE_CONTEXT_CLIENT_NAME")).clientVersion(extractConfigValue).identityToken(extractConfigValue(string, "ID_TOKEN")).variantsChecksum(extractConfigValue(string, "VARIANTS_CHECKSUM")).pageCl(extractConfigValue(string, "PAGE_CL")).pageLabel(extractConfigValue(string, "PAGE_BUILD_LABEL")).xsrfToken(extractConfigValue(string, "XSRF_TOKEN")).innerTubeContextHl(extractConfigValue(string, "INNERTUBE_CONTEXT_HL")).csn(extractConfigValue(string, "csn")).requestLanguage(extractConfigValue(string, "REQUEST_LANGUAGE")).requestDomain(extractConfigValue(string, "REQUEST_DOMAIN")).innertubeApiKey(extractConfigValue(string, "INNERTUBE_API_KEY")).visitorData(extractConfigValue(string, "visitorData")).gl(extractConfigValue(string, "gl")).hl(extractConfigValue(string, "hl")).build();
                if (type != type3 && type != ClientSettings.Type.MOBILE_NULL) {
                    if (type == type2) {
                        this.desktopMusicClientSettings = build;
                    } else {
                        this.desktopClientSettings = build;
                    }
                } else {
                    this.mobileClientSettings = build;
                }
                return build;
            }
            throw new IOException("Empty body");
        }
        throw new HttpException(execute.f(), String.format("Request failed %d %s", Integer.valueOf(execute.f()), execute.v()));
    }
}
