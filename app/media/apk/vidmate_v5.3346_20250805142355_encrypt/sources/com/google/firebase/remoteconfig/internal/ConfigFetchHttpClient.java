package com.google.firebase.remoteconfig.internal;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Build;
import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.TimeZone;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONObject;
import t2.c;
/* loaded from: classes.dex */
public class ConfigFetchHttpClient {

    /* renamed from: h  reason: collision with root package name */
    public static final Pattern f1006h = Pattern.compile("^[^:]+:([0-9]+):(android|ios|web):([0-9a-f]+)");

    /* renamed from: a  reason: collision with root package name */
    public final Context f1007a;

    /* renamed from: b  reason: collision with root package name */
    public final String f1008b;

    /* renamed from: c  reason: collision with root package name */
    public final String f1009c;

    /* renamed from: d  reason: collision with root package name */
    public final String f1010d;
    public final String e;

    /* renamed from: f  reason: collision with root package name */
    public final long f1011f;

    /* renamed from: g  reason: collision with root package name */
    public final long f1012g;

    public ConfigFetchHttpClient(Context context, String str, String str2, long j6, long j7) {
        String str3;
        this.f1007a = context;
        this.f1008b = str;
        this.f1009c = str2;
        Matcher matcher = f1006h.matcher(str);
        if (matcher.matches()) {
            str3 = matcher.group(1);
        } else {
            str3 = null;
        }
        this.f1010d = str3;
        this.e = "firebase";
        this.f1011f = j6;
        this.f1012g = j7;
    }

    public static JSONObject c(URLConnection uRLConnection) {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(uRLConnection.getInputStream(), "utf-8"));
        StringBuilder sb = new StringBuilder();
        while (true) {
            int read = bufferedReader.read();
            if (read != -1) {
                sb.append((char) read);
            } else {
                return new JSONObject(sb.toString());
            }
        }
    }

    public static void d(HttpURLConnection httpURLConnection, byte[] bArr) {
        httpURLConnection.setFixedLengthStreamingMode(bArr.length);
        BufferedOutputStream bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        bufferedOutputStream.write(bArr);
        bufferedOutputStream.flush();
        bufferedOutputStream.close();
    }

    public final JSONObject a(String str, String str2, Map<String, String> map) {
        HashMap hashMap = new HashMap();
        if (str != null) {
            hashMap.put("appInstanceId", str);
            hashMap.put("appInstanceIdToken", str2);
            hashMap.put("appId", this.f1008b);
            Locale locale = this.f1007a.getResources().getConfiguration().locale;
            hashMap.put("countryCode", locale.getCountry());
            int i6 = Build.VERSION.SDK_INT;
            hashMap.put("languageCode", locale.toLanguageTag());
            hashMap.put("platformVersion", Integer.toString(i6));
            hashMap.put("timeZone", TimeZone.getDefault().getID());
            try {
                PackageInfo packageInfo = this.f1007a.getPackageManager().getPackageInfo(this.f1007a.getPackageName(), 0);
                if (packageInfo != null) {
                    hashMap.put("appVersion", packageInfo.versionName);
                }
            } catch (PackageManager.NameNotFoundException unused) {
            }
            hashMap.put("packageName", this.f1007a.getPackageName());
            hashMap.put("sdkVersion", "20.0.2");
            hashMap.put("analyticsUserProperties", new JSONObject(map));
            return new JSONObject(hashMap);
        }
        throw new t2.b("Fetch failed: Firebase installation id is null.");
    }

    public final HttpURLConnection b() {
        try {
            return (HttpURLConnection) new URL(String.format("https://firebaseremoteconfig.googleapis.com/v1/projects/%s/namespaces/%s:fetch", this.f1010d, this.e)).openConnection();
        } catch (IOException e) {
            throw new c(e.getMessage());
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0070 A[LOOP:0: B:10:0x006a->B:12:0x0070, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:15:0x00a2 A[Catch: IOException | JSONException -> 0x013c, IOException -> 0x013e, all -> 0x0147, TRY_LEAVE, TryCatch #4 {all -> 0x0147, blocks: (B:13:0x0086, B:15:0x00a2, B:49:0x0132, B:50:0x013b, B:54:0x013f, B:55:0x0146), top: B:74:0x006e }] */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0132 A[Catch: IOException | JSONException -> 0x013c, IOException -> 0x013e, all -> 0x0147, TRY_ENTER, TryCatch #4 {all -> 0x0147, blocks: (B:13:0x0086, B:15:0x00a2, B:49:0x0132, B:50:0x013b, B:54:0x013f, B:55:0x0146), top: B:74:0x006e }] */
    @androidx.annotation.Keep
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.firebase.remoteconfig.internal.a.C0014a fetch(java.net.HttpURLConnection r5, java.lang.String r6, java.lang.String r7, java.util.Map<java.lang.String, java.lang.String> r8, java.lang.String r9, java.util.Map<java.lang.String, java.lang.String> r10, java.util.Date r11) {
        /*
            Method dump skipped, instructions count: 339
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.remoteconfig.internal.ConfigFetchHttpClient.fetch(java.net.HttpURLConnection, java.lang.String, java.lang.String, java.util.Map, java.lang.String, java.util.Map, java.util.Date):com.google.firebase.remoteconfig.internal.a$a");
    }
}
