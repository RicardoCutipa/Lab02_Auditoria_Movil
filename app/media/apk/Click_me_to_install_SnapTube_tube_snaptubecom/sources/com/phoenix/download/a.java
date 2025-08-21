package com.phoenix.download;

import com.phoenix.download.DownloadInfo;
import com.snaptube.util.ProductionEnv;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes3.dex */
public class a {
    public static final String g = "a";
    public final List a;
    public final List b;
    public final List c;
    public final long d;
    public final long e;
    public final Boolean f;

    /* renamed from: com.phoenix.download.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public static class C0345a {
        public List a;
        public List b;
        public List c;
        public long d = -1;
        public long e = -1;
        public Boolean f;

        public a g() {
            long j = this.e;
            if (j != -1) {
                long j2 = this.d;
                if (j2 != -1 && j > j2) {
                    ProductionEnv.d(a.g, "wrong size range, check it again");
                    return null;
                }
            }
            return new a(this);
        }

        public C0345a h(DownloadInfo.Status... statusArr) {
            if (statusArr != null && statusArr.length >= 0) {
                this.b = new ArrayList();
                for (DownloadInfo.Status status : statusArr) {
                    this.b.add(status);
                }
            }
            return this;
        }
    }

    public static C0345a h() {
        return new C0345a();
    }

    public List b() {
        return this.c;
    }

    public List c() {
        return this.b;
    }

    public List d() {
        return this.a;
    }

    public long e() {
        return this.d;
    }

    public long f() {
        return this.e;
    }

    public Boolean g() {
        return this.f;
    }

    public a(C0345a c0345a) {
        this.a = c0345a.a;
        this.b = c0345a.b;
        this.d = c0345a.d;
        this.e = c0345a.e;
        this.f = c0345a.f;
        this.c = c0345a.c;
    }
}
