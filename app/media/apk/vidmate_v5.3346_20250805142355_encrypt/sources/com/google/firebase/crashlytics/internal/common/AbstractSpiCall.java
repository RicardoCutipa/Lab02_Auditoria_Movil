package com.google.firebase.crashlytics.internal.common;

import c.b;
import com.google.firebase.crashlytics.internal.network.HttpMethod;
import com.google.firebase.crashlytics.internal.network.HttpRequest;
import com.google.firebase.crashlytics.internal.network.HttpRequestFactory;
import java.util.Map;
import java.util.regex.Pattern;
/* loaded from: classes.dex */
public abstract class AbstractSpiCall {
    public static final String ACCEPT_JSON_VALUE = "application/json";
    public static final String ANDROID_CLIENT_TYPE = "android";
    public static final String CRASHLYTICS_USER_AGENT = "Crashlytics Android SDK/";
    public static final String HEADER_ACCEPT = "Accept";
    public static final String HEADER_CLIENT_TYPE = "X-CRASHLYTICS-API-CLIENT-TYPE";
    public static final String HEADER_CLIENT_VERSION = "X-CRASHLYTICS-API-CLIENT-VERSION";
    public static final String HEADER_DEVELOPER_TOKEN = "X-CRASHLYTICS-DEVELOPER-TOKEN";
    public static final String HEADER_GOOGLE_APP_ID = "X-CRASHLYTICS-GOOGLE-APP-ID";
    public static final String HEADER_ORG_ID = "X-CRASHLYTICS-ORG-ID";
    public static final String HEADER_REQUEST_ID = "X-REQUEST-ID";
    public static final String HEADER_USER_AGENT = "User-Agent";

    /* renamed from: d  reason: collision with root package name */
    public static final Pattern f490d = Pattern.compile("http(s?)://[^\\/]+", 2);

    /* renamed from: a  reason: collision with root package name */
    public final String f491a;

    /* renamed from: b  reason: collision with root package name */
    public final HttpRequestFactory f492b;

    /* renamed from: c  reason: collision with root package name */
    public final HttpMethod f493c;

    public AbstractSpiCall(String str, String str2, HttpRequestFactory httpRequestFactory, HttpMethod httpMethod) {
        if (str2 != null) {
            if (httpRequestFactory != null) {
                this.f491a = CommonUtils.isNullOrEmpty(str) ? str2 : f490d.matcher(str2).replaceFirst(str);
                this.f492b = httpRequestFactory;
                this.f493c = httpMethod;
                return;
            }
            throw new IllegalArgumentException("requestFactory must not be null.");
        }
        throw new IllegalArgumentException("url must not be null.");
    }

    public final HttpRequest a(Map<String, String> map) {
        HttpRequest buildHttpRequest = this.f492b.buildHttpRequest(this.f493c, this.f491a, map);
        StringBuilder c6 = b.c(CRASHLYTICS_USER_AGENT);
        c6.append(CrashlyticsCore.getVersion());
        return buildHttpRequest.header(HEADER_USER_AGENT, c6.toString()).header(HEADER_DEVELOPER_TOKEN, "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }
}
