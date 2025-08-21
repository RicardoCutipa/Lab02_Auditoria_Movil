package com.phoenix.download;

import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.HashMap;
import java.util.Map;
import o.eb8;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public class DownloadRequest {
    public final String a;
    public final String b;
    public final String c;
    public final String d;
    public final HashMap e;
    public final DownloadInfo.ContentType f;
    public final boolean g;
    public final long h;
    public final String i;
    public final String j;
    public final Map k;
    public final String l;
    public final String[] m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public String f351o;
    public final long p;
    public final long q;
    public final boolean r;
    public long s;
    public final VerifyType t;
    public final String u;

    /* loaded from: classes3.dex */
    public enum VerifyType {
        MD5,
        PF5
    }

    /* loaded from: classes3.dex */
    public static class a {
        public Map j;

        /* renamed from: o  reason: collision with root package name */
        public String[] f352o;
        public String p;
        public String q;
        public VerifyType s;
        public String t;
        public String a = null;
        public String b = null;
        public String c = null;
        public HashMap d = null;
        public DownloadInfo.ContentType e = null;
        public boolean f = false;
        public long g = -1;
        public String h = null;
        public String i = null;
        public String k = null;
        public long l = 0;
        public long m = 0;
        public boolean n = true;
        public long r = -1;

        public a A(String str) {
            this.i = str;
            return this;
        }

        public a B(String str) {
            this.b = str;
            return this;
        }

        public a C(long j) {
            this.g = j;
            return this;
        }

        public a D(String str) {
            this.a = str;
            return this;
        }

        public a E(VerifyType verifyType, String str) {
            this.s = verifyType;
            this.t = str;
            return this;
        }

        public DownloadRequest u() {
            if (!TextUtils.isEmpty(this.a) && this.e != null) {
                return new DownloadRequest(this);
            }
            throw new IllegalArgumentException("Lack of Parameters to build a download request,  current url: " + this.a + ", ContentType: " + this.e + ", title: " + this.b + ", identity: " + this.c);
        }

        public a v(String str, String str2) {
            if (this.d == null) {
                this.d = new HashMap();
            }
            this.d.put(str, str2);
            return this;
        }

        public a w(DownloadInfo.ContentType contentType) {
            this.e = contentType;
            return this;
        }

        public a x(Map map) {
            this.j = map;
            return this;
        }

        public a y(String str) {
            this.k = str;
            return this;
        }

        public a z(String str) {
            this.c = str;
            return this;
        }
    }

    public static a a() {
        return new a();
    }

    public void b(String str) {
        this.f351o = str;
    }

    public void c(String str) {
        this.n = str;
    }

    public DownloadRequest(a aVar) {
        this.s = -1L;
        this.g = aVar.f;
        this.q = aVar.m;
        DownloadInfo.ContentType contentType = aVar.e;
        this.f = contentType;
        this.i = aVar.h;
        this.l = aVar.k;
        this.c = aVar.c;
        this.j = aVar.i;
        this.k = aVar.j;
        this.p = aVar.l;
        this.b = aVar.b;
        this.h = aVar.g;
        this.r = aVar.n;
        this.m = aVar.f352o;
        this.f351o = aVar.p;
        this.n = aVar.q;
        this.s = aVar.r;
        this.t = aVar.s;
        this.u = aVar.t;
        if (contentType != DownloadInfo.ContentType.APP || !aVar.a.contains("wandoujia.com") || aVar.a.contains("udid=")) {
            this.a = aVar.a;
        } else {
            StringBuilder sb = new StringBuilder(aVar.a);
            String g = eb8.g(PhoenixApplication.y());
            if (aVar.a.contains("?")) {
                sb.append("&");
                sb.append("udid=");
                sb.append(g);
            } else {
                sb.append("?");
                sb.append("udid=");
                sb.append(g);
            }
            this.a = sb.toString();
        }
        this.e = aVar.d;
        if (aVar.d == null) {
            this.d = null;
        } else {
            this.d = new JSONObject(aVar.d).toString();
        }
    }
}
