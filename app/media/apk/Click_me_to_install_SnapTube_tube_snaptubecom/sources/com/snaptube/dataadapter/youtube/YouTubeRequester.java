package com.snaptube.dataadapter.youtube;

import com.google.firebase.perf.FirebasePerformance;
import com.google.firebase.perf.network.FirebasePerfOkHttpClient;
import com.google.gson.JsonParseException;
import com.snaptube.dataadapter.TraceContext;
import com.snaptube.dataadapter.utils.HashUtil;
import com.snaptube.dataadapter.utils.JsonUtil;
import com.snaptube.dataadapter.utils.TextUtils;
import com.snaptube.dataadapter.youtube.ClientSettings;
import java.io.IOException;
import java.util.Date;
import o.av3;
import o.di6;
import o.ee5;
import o.fi6;
import o.fp4;
import o.gk6;
import o.hk6;
import o.m73;
import o.q51;
import o.qp2;
import o.qv3;
/* loaded from: classes3.dex */
public class YouTubeRequester {
    private static final fp4 MEDIA_TYPE_JSON = fp4.h("application/json;charset=utf-8");
    private ee5 httpClient;
    protected SessionStore sessionStore;

    /* renamed from: com.snaptube.dataadapter.youtube.YouTubeRequester$1  reason: invalid class name */
    /* loaded from: classes3.dex */
    public static /* synthetic */ class AnonymousClass1 {
        static final /* synthetic */ int[] $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type;

        static {
            int[] iArr = new int[ClientSettings.Type.values().length];
            $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type = iArr;
            try {
                iArr[ClientSettings.Type.DESKTOP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[ClientSettings.Type.DESKTOP_MUSIC.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[ClientSettings.Type.MOBILE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[ClientSettings.Type.MOBILE_NULL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                $SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[ClientSettings.Type.DESKTOP_NULL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public YouTubeRequester(ee5 ee5Var, SessionStore sessionStore) {
        this.httpClient = ee5Var;
        this.sessionStore = sessionStore;
    }

    private String requestParamsToString(qp2 qp2Var) {
        StringBuilder sb = new StringBuilder();
        if (qp2Var != null && qp2Var.c() > 0) {
            for (int i = 0; i < qp2Var.c(); i++) {
                sb.append(qp2Var.a(i));
                sb.append(" - ");
                sb.append(qp2Var.b(i));
                sb.append("\n");
            }
        }
        return sb.toString();
    }

    public void addAuthorization(di6.a aVar) {
        if (isYoutubeLogin()) {
            aVar.a("origin", "https://www.youtube.com").a("authorization", buildAuthorization());
        }
    }

    public void addJsonPostData(di6.a aVar, String str) {
        aVar.j(FirebasePerformance.HttpMethod.POST, fi6.create(MEDIA_TYPE_JSON, str));
    }

    public String buildAuthorization() {
        long time = new Date().getTime();
        String hash = HashUtil.hash(getSapisid(), time);
        return "SAPISIDHASH " + time + "_" + hash;
    }

    public m73 checkUrl(String str) {
        m73 m = m73.m(str);
        if (m != null) {
            return m;
        }
        throw new IllegalArgumentException(str + " is not a valid url");
    }

    public ClientSettings ensureClientSettings(ClientSettings.Type type) throws IOException {
        ClientSettings clientSettings = this.sessionStore.getClientSettings(type);
        if (clientSettings == null) {
            return this.sessionStore.updateClientSettings(this.httpClient, type);
        }
        return clientSettings;
    }

    public gk6 executeRequest(di6 di6Var) throws IOException {
        m73 k = di6Var.k();
        TraceContext.log("Request " + k);
        gk6 execute = FirebasePerfOkHttpClient.execute(this.httpClient.a(di6Var));
        String b23Var = di6Var.f().toString();
        TraceContext.log("Header: " + b23Var);
        String parseCookieStr = this.sessionStore.parseCookieStr(di6Var.k());
        TraceContext.log("Cookie: " + parseCookieStr);
        return execute;
    }

    public gk6 executeRequestWithCheck(di6 di6Var) throws IOException {
        gk6 executeRequest = executeRequest(di6Var);
        if (executeRequest.isSuccessful()) {
            return executeRequest;
        }
        throw new HttpException(executeRequest.f(), String.format("Request failed %d %s", Integer.valueOf(executeRequest.f()), executeRequest.v()));
    }

    public ClientSettings.Type getClientType() {
        return ClientSettings.Type.DESKTOP;
    }

    public q51 getCookieJar() {
        return this.sessionStore.getCookieJar();
    }

    public String getSapisid() {
        return this.sessionStore.findCookieValue("SAPISID");
    }

    public String getUserAgent() {
        int i = AnonymousClass1.$SwitchMap$com$snaptube$dataadapter$youtube$ClientSettings$Type[getClientType().ordinal()];
        if (i != 1 && i != 2) {
            return UserAgents.IPHONE;
        }
        return UserAgents.DESKTOP;
    }

    public boolean isYoutubeLogin() {
        return this.sessionStore.isYoutubeLogin();
    }

    public di6.a newRequestBuilder(String str, ClientSettings.Type type) throws IOException {
        di6.a s = new di6.a().s(str);
        ensureClientSettings(type).inject(s);
        return s;
    }

    public av3 parseJson(gk6 gk6Var) throws IOException {
        hk6 a = gk6Var.a();
        return parseJson(a == null ? null : a.string());
    }

    public YouTubeResponse performRequest(di6 di6Var, ClientSettings.Type type) throws IOException {
        YouTubeResponse fromJson;
        String requestString = requestString(di6Var);
        try {
            av3 parseJson = parseJson(requestString);
            if (type != ClientSettings.Type.DESKTOP && type != ClientSettings.Type.DESKTOP_NULL) {
                fromJson = YouTubeResponse.fromJsonMobile(di6Var.k().toString(), parseJson);
                TraceContext.current().setYouTubeResponse(fromJson);
                return fromJson;
            }
            fromJson = YouTubeResponse.fromJson(parseJson);
            TraceContext.current().setYouTubeResponse(fromJson);
            return fromJson;
        } catch (JsonParseException e) {
            throw new YouTubeResponseException("performRequest: parse json failed, " + requestString, e);
        }
    }

    public String requestString(di6 di6Var) throws IOException {
        String string;
        hk6 a = executeRequestWithCheck(di6Var).a();
        if (a == null) {
            string = null;
        } else {
            string = a.string();
        }
        TraceContext.http(string);
        return string;
    }

    public ClientSettings updateClientSettings(ClientSettings.Type type) throws IOException {
        return this.sessionStore.updateClientSettings(this.httpClient, type);
    }

    public di6.a newRequestBuilder(String str, ClientSettings.Type type, boolean z) throws IOException {
        di6.a a = new di6.a().s(str).a(Headers.USER_AGENT, getUserAgent());
        ensureClientSettings(type).inject(a);
        if (z) {
            addAuthorization(a);
        }
        return a;
    }

    public av3 parseJson(String str) {
        if (!TextUtils.isEmpty(str)) {
            qv3 qv3Var = new qv3();
            if (str.contains("\\U")) {
                str = JsonUtil.normalizeJson(str);
            }
            return qv3Var.b(str);
        }
        throw new YouTubeResponseException("Response body is empty!");
    }
}
