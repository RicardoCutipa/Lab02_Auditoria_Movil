package o;

import android.content.pm.PackageInfo;
import android.os.Build;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.bn7;
import o.ek;
/* loaded from: classes.dex */
public abstract class jz8 {
    public static final ek.b a = new ek.b("VISUAL_STATE_CALLBACK", "VISUAL_STATE_CALLBACK");
    public static final ek.b b = new ek.b("OFF_SCREEN_PRERASTER", "OFF_SCREEN_PRERASTER");
    public static final ek.e c = new ek.e("SAFE_BROWSING_ENABLE", "SAFE_BROWSING_ENABLE");
    public static final ek.c d = new ek.c("DISABLED_ACTION_MODE_MENU_ITEMS", "DISABLED_ACTION_MODE_MENU_ITEMS");
    public static final ek.f e = new ek.f("START_SAFE_BROWSING", "START_SAFE_BROWSING");
    public static final ek.f f = new ek.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_WHITELIST");
    public static final ek.f g = new ek.f("SAFE_BROWSING_WHITELIST", "SAFE_BROWSING_ALLOWLIST");
    public static final ek.f h = new ek.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_WHITELIST");
    public static final ek.f i = new ek.f("SAFE_BROWSING_ALLOWLIST", "SAFE_BROWSING_ALLOWLIST");
    public static final ek.f j = new ek.f("SAFE_BROWSING_PRIVACY_POLICY_URL", "SAFE_BROWSING_PRIVACY_POLICY_URL");
    public static final ek.c k = new ek.c("SERVICE_WORKER_BASIC_USAGE", "SERVICE_WORKER_BASIC_USAGE");
    public static final ek.c l = new ek.c("SERVICE_WORKER_CACHE_MODE", "SERVICE_WORKER_CACHE_MODE");
    public static final ek.c m = new ek.c("SERVICE_WORKER_CONTENT_ACCESS", "SERVICE_WORKER_CONTENT_ACCESS");
    public static final ek.c n = new ek.c("SERVICE_WORKER_FILE_ACCESS", "SERVICE_WORKER_FILE_ACCESS");

    /* renamed from: o  reason: collision with root package name */
    public static final ek.c f592o = new ek.c("SERVICE_WORKER_BLOCK_NETWORK_LOADS", "SERVICE_WORKER_BLOCK_NETWORK_LOADS");
    public static final ek.c p = new ek.c("SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST", "SERVICE_WORKER_SHOULD_INTERCEPT_REQUEST");
    public static final ek.b q = new ek.b("RECEIVE_WEB_RESOURCE_ERROR", "RECEIVE_WEB_RESOURCE_ERROR");
    public static final ek.b r = new ek.b("RECEIVE_HTTP_ERROR", "RECEIVE_HTTP_ERROR");
    public static final ek.c s = new ek.c("SHOULD_OVERRIDE_WITH_REDIRECTS", "SHOULD_OVERRIDE_WITH_REDIRECTS");
    public static final ek.f t = new ek.f("SAFE_BROWSING_HIT", "SAFE_BROWSING_HIT");
    public static final ek.c u = new ek.c("WEB_RESOURCE_REQUEST_IS_REDIRECT", "WEB_RESOURCE_REQUEST_IS_REDIRECT");
    public static final ek.b v = new ek.b("WEB_RESOURCE_ERROR_GET_DESCRIPTION", "WEB_RESOURCE_ERROR_GET_DESCRIPTION");
    public static final ek.b w = new ek.b("WEB_RESOURCE_ERROR_GET_CODE", "WEB_RESOURCE_ERROR_GET_CODE");
    public static final ek.f x = new ek.f("SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY", "SAFE_BROWSING_RESPONSE_BACK_TO_SAFETY");
    public static final ek.f y = new ek.f("SAFE_BROWSING_RESPONSE_PROCEED", "SAFE_BROWSING_RESPONSE_PROCEED");
    public static final ek.f z = new ek.f("SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL", "SAFE_BROWSING_RESPONSE_SHOW_INTERSTITIAL");
    public static final ek.b A = new ek.b("WEB_MESSAGE_PORT_POST_MESSAGE", "WEB_MESSAGE_PORT_POST_MESSAGE");
    public static final ek.b B = new ek.b("WEB_MESSAGE_PORT_CLOSE", "WEB_MESSAGE_PORT_CLOSE");
    public static final ek.d C = new ek.d("WEB_MESSAGE_GET_MESSAGE_PAYLOAD", "WEB_MESSAGE_GET_MESSAGE_PAYLOAD");
    public static final ek.b D = new ek.b("WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK", "WEB_MESSAGE_PORT_SET_MESSAGE_CALLBACK");
    public static final ek.b E = new ek.b("CREATE_WEB_MESSAGE_CHANNEL", "CREATE_WEB_MESSAGE_CHANNEL");
    public static final ek.b F = new ek.b("POST_WEB_MESSAGE", "POST_WEB_MESSAGE");
    public static final ek.b G = new ek.b("WEB_MESSAGE_CALLBACK_ON_MESSAGE", "WEB_MESSAGE_CALLBACK_ON_MESSAGE");
    public static final ek.e H = new ek.e("GET_WEB_VIEW_CLIENT", "GET_WEB_VIEW_CLIENT");
    public static final ek.e I = new ek.e("GET_WEB_CHROME_CLIENT", "GET_WEB_CHROME_CLIENT");
    public static final ek.h J = new ek.h("GET_WEB_VIEW_RENDERER", "GET_WEB_VIEW_RENDERER");
    public static final ek.h K = new ek.h("WEB_VIEW_RENDERER_TERMINATE", "WEB_VIEW_RENDERER_TERMINATE");
    public static final ek.g L = new ek.g("TRACING_CONTROLLER_BASIC_USAGE", "TRACING_CONTROLLER_BASIC_USAGE");
    public static final bn7.b M = new bn7.b("STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX", "STARTUP_FEATURE_SET_DATA_DIRECTORY_SUFFIX");
    public static final bn7.a N = new bn7.a("STARTUP_FEATURE_SET_DIRECTORY_BASE_PATHS", "STARTUP_FEATURE_SET_DIRECTORY_BASE_PATH");
    public static final ek.h O = new ek.h("WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE", "WEB_VIEW_RENDERER_CLIENT_BASIC_USAGE");
    public static final ek.i P = new a("ALGORITHMIC_DARKENING", "ALGORITHMIC_DARKENING");
    public static final ek.d Q = new ek.d("PROXY_OVERRIDE", "PROXY_OVERRIDE:3");
    public static final ek.d R = new ek.d("SUPPRESS_ERROR_PAGE", "SUPPRESS_ERROR_PAGE");
    public static final ek.d S = new ek.d("MULTI_PROCESS", "MULTI_PROCESS_QUERY");
    public static final ek.h T = new ek.h("FORCE_DARK", "FORCE_DARK");
    public static final ek.d U = new ek.d("FORCE_DARK_STRATEGY", "FORCE_DARK_BEHAVIOR");
    public static final ek.d V = new ek.d("WEB_MESSAGE_LISTENER", "WEB_MESSAGE_LISTENER");
    public static final ek.d W = new ek.d("DOCUMENT_START_SCRIPT", "DOCUMENT_START_SCRIPT:1");
    public static final ek.d X = new ek.d("PROXY_OVERRIDE_REVERSE_BYPASS", "PROXY_OVERRIDE_REVERSE_BYPASS");
    public static final ek.d Y = new ek.d("GET_VARIATIONS_HEADER", "GET_VARIATIONS_HEADER");
    public static final ek.d Z = new ek.d("ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY", "ENTERPRISE_AUTHENTICATION_APP_LINK_POLICY");
    public static final ek.d a0 = new ek.d("GET_COOKIE_INFO", "GET_COOKIE_INFO");
    public static final ek.d b0 = new ek.d("REQUESTED_WITH_HEADER_ALLOW_LIST", "REQUESTED_WITH_HEADER_ALLOW_LIST");

    /* loaded from: classes.dex */
    public class a extends ek.i {
        public final Pattern d;

        public a(String str, String str2) {
            super(str, str2);
            this.d = Pattern.compile("\\A\\d+");
        }

        @Override // o.ek
        public boolean c() {
            boolean c = super.c();
            if (c && Build.VERSION.SDK_INT < 29) {
                PackageInfo c2 = hz8.c();
                if (c2 == null) {
                    return false;
                }
                Matcher matcher = this.d.matcher(c2.versionName);
                if (!matcher.find() || Integer.parseInt(c2.versionName.substring(matcher.start(), matcher.end())) < 105) {
                    return false;
                }
                return true;
            }
            return c;
        }
    }

    public static UnsupportedOperationException a() {
        return new UnsupportedOperationException("This method is not supported by the current version of the framework and the current WebView APK");
    }

    public static boolean b(String str) {
        return c(str, ek.d());
    }

    public static boolean c(String str, Collection collection) {
        HashSet<p01> hashSet = new HashSet();
        Iterator it2 = collection.iterator();
        while (it2.hasNext()) {
            p01 p01Var = (p01) it2.next();
            if (p01Var.a().equals(str)) {
                hashSet.add(p01Var);
            }
        }
        if (!hashSet.isEmpty()) {
            for (p01 p01Var2 : hashSet) {
                if (p01Var2.isSupported()) {
                    return true;
                }
            }
            return false;
        }
        throw new RuntimeException("Unknown feature " + str);
    }
}
