package com.wandoujia.download.rpc;

import android.text.TextUtils;
import com.wandoujia.download.rpc.DownloadConstants;
import java.util.Map;
import o.rh2;
/* loaded from: classes4.dex */
public class InnerDownloadRequest {
    public final String a;
    public final String b;
    public final String c;
    public final DownloadConstants.ResourceType d;
    public final String e;
    public final boolean f;
    public final long g;
    public final String h;
    public final String i;
    public final Map j;
    public final String k;
    public final String[] l;
    public final String m;
    public final String n;

    /* renamed from: o  reason: collision with root package name */
    public final long f501o;
    public final long p;
    public final String q;
    public final boolean r;
    public final long s;
    public final DownloadConstants.VerifyType t;
    public final String u;

    /* loaded from: classes4.dex */
    public enum VerifyType {
        MD5,
        PF5
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[VerifyType.values().length];
            a = iArr;
            try {
                iArr[VerifyType.MD5.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[VerifyType.PF5.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public final String a;
        public String b;
        public String c;
        public DownloadConstants.ResourceType d;
        public String e;
        public boolean f;
        public String g;
        public long h;
        public String i;
        public long j;
        public long k;
        public String l;
        public Map m;
        public String n;

        /* renamed from: o  reason: collision with root package name */
        public boolean f502o;
        public String[] p;
        public String q;
        public String r;
        public long s;
        public VerifyType t;
        public String u;

        public b(String str, DownloadConstants.ResourceType resourceType) {
            DownloadConstants.ResourceType resourceType2 = DownloadConstants.ResourceType.APP;
            this.g = "downloadmanager";
            this.h = -1L;
            this.f502o = true;
            this.s = -1L;
            this.a = str;
            this.d = resourceType;
        }

        public b A(String str) {
            this.q = str;
            return this;
        }

        public b B(String str) {
            if (!TextUtils.isEmpty(str) && !str.endsWith("/")) {
                str = str + "/";
            }
            this.r = str;
            return this;
        }

        public b C(Map map) {
            this.m = map;
            return this;
        }

        public b D(String str) {
            this.n = str;
            return this;
        }

        public b E(String str) {
            this.c = str;
            return this;
        }

        public b F(String str) {
            this.e = str;
            return this;
        }

        public b G(String str) {
            this.l = str;
            return this;
        }

        public b H(long j) {
            this.s = j;
            return this;
        }

        public b I(long j) {
            this.k = j;
            return this;
        }

        public b J(String str) {
            this.b = str;
            return this;
        }

        public b K(long j) {
            this.h = j;
            return this;
        }

        public b L(VerifyType verifyType, String str) {
            this.t = verifyType;
            this.u = str;
            return this;
        }

        public b M(boolean z) {
            this.f502o = z;
            return this;
        }

        public InnerDownloadRequest v() {
            if (TextUtils.isEmpty(this.c)) {
                this.c = this.a;
            }
            if (TextUtils.isEmpty(this.b)) {
                this.b = rh2.b(this.a);
            }
            return new InnerDownloadRequest(this);
        }

        public b w(boolean z) {
            this.f = z;
            return this;
        }

        public b x(long j) {
            this.j = j;
            return this;
        }

        public b y(String... strArr) {
            this.p = strArr;
            return this;
        }

        public b z(String str) {
            this.i = str;
            return this;
        }
    }

    public InnerDownloadRequest(b bVar) {
        this.f = bVar.f;
        this.e = bVar.e;
        this.b = bVar.b;
        this.c = bVar.c;
        this.g = bVar.h;
        this.d = bVar.d;
        this.a = bVar.a;
        this.q = bVar.g;
        this.h = bVar.i;
        this.f501o = bVar.k;
        this.p = bVar.j;
        this.i = bVar.l;
        this.j = bVar.m;
        this.k = bVar.n;
        this.r = bVar.f502o;
        this.l = bVar.p;
        this.n = bVar.q;
        this.m = bVar.r;
        this.s = bVar.s;
        if (bVar.t != null) {
            int i = a.a[bVar.t.ordinal()];
            if (i == 1) {
                this.t = DownloadConstants.VerifyType.MD5;
            } else if (i != 2) {
                this.t = null;
            } else {
                this.t = DownloadConstants.VerifyType.PF5;
            }
        } else {
            this.t = null;
        }
        this.u = bVar.u;
    }
}
