package com.google.firebase.crashlytics.internal.network;

import g5.s;
import g5.t;
import g5.u;
import g5.y;
import g5.z;
import h5.c;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.TimeUnit;
/* loaded from: classes.dex */
public class HttpRequest {

    /* renamed from: f  reason: collision with root package name */
    public static final u f892f;

    /* renamed from: a  reason: collision with root package name */
    public final HttpMethod f893a;

    /* renamed from: b  reason: collision with root package name */
    public final String f894b;

    /* renamed from: c  reason: collision with root package name */
    public final Map<String, String> f895c;
    public t.a e = null;

    /* renamed from: d  reason: collision with root package name */
    public final HashMap f896d = new HashMap();

    static {
        u.b bVar = new u.b(new u());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        byte[] bArr = c.f1847a;
        if (timeUnit != null) {
            long millis = timeUnit.toMillis(10000L);
            if (millis <= 2147483647L) {
                if (millis != 0) {
                    bVar.f1739v = (int) millis;
                    f892f = new u(bVar);
                    return;
                }
                throw new IllegalArgumentException("timeout too small.");
            }
            throw new IllegalArgumentException("timeout too large.");
        }
        throw new NullPointerException("unit == null");
    }

    public HttpRequest(HttpMethod httpMethod, String str, Map<String, String> map) {
        this.f893a = httpMethod;
        this.f894b = str;
        this.f895c = map;
    }

    public final t.a a() {
        if (this.e == null) {
            t.a aVar = new t.a();
            s sVar = t.f1681f;
            if (sVar != null) {
                if (sVar.f1679b.equals("multipart")) {
                    aVar.f1690b = sVar;
                    this.e = aVar;
                } else {
                    throw new IllegalArgumentException("multipart != " + sVar);
                }
            } else {
                throw new NullPointerException("type == null");
            }
        }
        return this.e;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x01d9 A[Catch: all -> 0x01ea, TryCatch #8 {all -> 0x01ea, blocks: (B:82:0x01d1, B:84:0x01d9, B:85:0x01e4, B:86:0x01e9, B:74:0x01c8, B:75:0x01c9), top: B:107:0x01c8 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.google.firebase.crashlytics.internal.network.HttpResponse execute() {
        /*
            Method dump skipped, instructions count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.firebase.crashlytics.internal.network.HttpRequest.execute():com.google.firebase.crashlytics.internal.network.HttpResponse");
    }

    public HttpRequest header(String str, String str2) {
        this.f896d.put(str, str2);
        return this;
    }

    public String method() {
        return this.f893a.name();
    }

    public HttpRequest part(String str, String str2) {
        t.a a6 = a();
        a6.getClass();
        byte[] bytes = str2.getBytes(c.f1854i);
        int length = bytes.length;
        long length2 = bytes.length;
        long j6 = 0;
        long j7 = length;
        if ((j6 | j7) >= 0 && j6 <= length2 && length2 - j6 >= j7) {
            a6.f1691c.add(t.b.a(str, null, new y(length, null, bytes)));
            this.e = a6;
            return this;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public HttpRequest header(Map.Entry<String, String> entry) {
        return header(entry.getKey(), entry.getValue());
    }

    public HttpRequest part(String str, String str2, String str3, File file) {
        s sVar;
        try {
            sVar = s.a(str3);
        } catch (IllegalArgumentException unused) {
            sVar = null;
        }
        if (file != null) {
            z zVar = new z(sVar, file);
            t.a a6 = a();
            a6.getClass();
            a6.f1691c.add(t.b.a(str, str2, zVar));
            this.e = a6;
            return this;
        }
        throw new NullPointerException("file == null");
    }
}
