package com.google.firebase.remoteconfig.internal;

import com.google.firebase.remoteconfig.internal.b;
import java.net.HttpURLConnection;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Random;
import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.TimeUnit;
import m2.c;
import t2.e;
import u2.d;
/* compiled from: ConfigFetchHandler.java */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: i  reason: collision with root package name */
    public static final long f1013i = TimeUnit.HOURS.toSeconds(12);

    /* renamed from: j  reason: collision with root package name */
    public static final int[] f1014j = {2, 4, 8, 16, 32, 64, 128, 256};

    /* renamed from: a  reason: collision with root package name */
    public final c f1015a;

    /* renamed from: b  reason: collision with root package name */
    public final y1.a f1016b;

    /* renamed from: c  reason: collision with root package name */
    public final Executor f1017c;

    /* renamed from: d  reason: collision with root package name */
    public final Random f1018d;
    public final u2.c e;

    /* renamed from: f  reason: collision with root package name */
    public final ConfigFetchHttpClient f1019f;

    /* renamed from: g  reason: collision with root package name */
    public final b f1020g;

    /* renamed from: h  reason: collision with root package name */
    public final Map<String, String> f1021h;

    /* compiled from: ConfigFetchHandler.java */
    /* renamed from: com.google.firebase.remoteconfig.internal.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0014a {

        /* renamed from: a  reason: collision with root package name */
        public final int f1022a;

        /* renamed from: b  reason: collision with root package name */
        public final d f1023b;

        /* renamed from: c  reason: collision with root package name */
        public final String f1024c;

        public C0014a(int i6, d dVar, String str) {
            this.f1022a = i6;
            this.f1023b = dVar;
            this.f1024c = str;
        }
    }

    public a(c cVar, y1.a aVar, ExecutorService executorService, Random random, u2.c cVar2, ConfigFetchHttpClient configFetchHttpClient, b bVar, HashMap hashMap) {
        this.f1015a = cVar;
        this.f1016b = aVar;
        this.f1017c = executorService;
        this.f1018d = random;
        this.e = cVar2;
        this.f1019f = configFetchHttpClient;
        this.f1020g = bVar;
        this.f1021h = hashMap;
    }

    public final C0014a a(String str, String str2, Date date) {
        boolean z5;
        String str3;
        boolean z6 = false;
        try {
            HttpURLConnection b6 = this.f1019f.b();
            ConfigFetchHttpClient configFetchHttpClient = this.f1019f;
            HashMap hashMap = new HashMap();
            y1.a aVar = this.f1016b;
            if (aVar != null) {
                for (Map.Entry entry : aVar.d().entrySet()) {
                    hashMap.put((String) entry.getKey(), entry.getValue().toString());
                }
            }
            C0014a fetch = configFetchHttpClient.fetch(b6, str, str2, hashMap, this.f1020g.f1026a.getString("last_fetch_etag", null), this.f1021h, date);
            String str4 = fetch.f1024c;
            if (str4 != null) {
                b bVar = this.f1020g;
                synchronized (bVar.f1027b) {
                    bVar.f1026a.edit().putString("last_fetch_etag", str4).apply();
                }
            }
            this.f1020g.b(0, b.e);
            return fetch;
        } catch (e e) {
            int i6 = e.f4445a;
            if (i6 != 429 && i6 != 502 && i6 != 503 && i6 != 504) {
                z5 = false;
            } else {
                z5 = true;
            }
            if (z5) {
                int i7 = this.f1020g.a().f1029a + 1;
                TimeUnit timeUnit = TimeUnit.MINUTES;
                int[] iArr = f1014j;
                long millis = timeUnit.toMillis(iArr[Math.min(i7, iArr.length) - 1]);
                this.f1020g.b(i7, new Date(date.getTime() + (millis / 2) + this.f1018d.nextInt((int) millis)));
            }
            b.a a6 = this.f1020g.a();
            int i8 = e.f4445a;
            if (!((a6.f1029a > 1 || i8 == 429) ? true : true)) {
                if (i8 != 401) {
                    if (i8 != 403) {
                        if (i8 != 429) {
                            if (i8 != 500) {
                                switch (i8) {
                                    case 502:
                                    case 503:
                                    case 504:
                                        str3 = "The server is unavailable. Please try again later.";
                                        break;
                                    default:
                                        str3 = "The server returned an unexpected error.";
                                        break;
                                }
                            } else {
                                str3 = "There was an internal server error.";
                            }
                        } else {
                            throw new t2.b("The throttled response from the server was not handled correctly by the FRC SDK.");
                        }
                    } else {
                        str3 = "The user is not authorized to access the project. Please make sure you are using the API key that corresponds to your Firebase project.";
                    }
                } else {
                    str3 = "The request did not have the required credentials. Please make sure your google-services.json is valid.";
                }
                throw new e(e.f4445a, k3.e.e("Fetch failed: ", str3), e);
            }
            a6.f1030b.getTime();
            throw new t2.d();
        }
    }
}
