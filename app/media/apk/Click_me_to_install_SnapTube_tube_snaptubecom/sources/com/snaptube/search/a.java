package com.snaptube.search;

import com.snaptube.dataadapter.youtube.Constants;
import o.cr3;
import o.nf1;
/* loaded from: classes4.dex */
public final class a {
    public static final C0451a h = new C0451a(null);
    public String a;
    public String b;
    public String c;
    public String d;
    public String e;
    public String f;
    public Boolean g;

    /* renamed from: com.snaptube.search.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0451a {
        public C0451a() {
        }

        public final a a() {
            return new a(Constants.BROWSE_MORE_URL, null, null, null, null, null, null, 126, null);
        }

        public final a b() {
            return new a("https://www.youtube.com/youtubei/v1/search", null, null, null, null, null, null, 126, null);
        }

        public final a c() {
            return new a(Constants.YTB_MUSIC_BROWSE, null, "WEB_REMIX", "1.20250317.01.00", null, null, null, 114, null);
        }

        public /* synthetic */ C0451a(nf1 nf1Var) {
            this();
        }
    }

    public a() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public final String a() {
        return this.c;
    }

    public final String b() {
        return this.d;
    }

    public final String c() {
        return this.b;
    }

    public final Boolean d() {
        return this.g;
    }

    public final String e() {
        return this.e;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof a) {
            a aVar = (a) obj;
            return cr3.a(this.a, aVar.a) && cr3.a(this.b, aVar.b) && cr3.a(this.c, aVar.c) && cr3.a(this.d, aVar.d) && cr3.a(this.e, aVar.e) && cr3.a(this.f, aVar.f) && cr3.a(this.g, aVar.g);
        }
        return false;
    }

    public final String f() {
        return this.f;
    }

    public final String g() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.b;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.c;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.d;
        int hashCode4 = (hashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.e;
        int hashCode5 = (hashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.f;
        int hashCode6 = (hashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Boolean bool = this.g;
        return hashCode6 + (bool != null ? bool.hashCode() : 0);
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        String str4 = this.d;
        String str5 = this.e;
        String str6 = this.f;
        Boolean bool = this.g;
        return "SearchRequestConfig(url=" + str + ", key=" + str2 + ", clientName=" + str3 + ", clientVersion=" + str4 + ", originalUrl=" + str5 + ", platform=" + str6 + ", lockedSafetyMode=" + bool + ")";
    }

    public a(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = str4;
        this.e = str5;
        this.f = str6;
        this.g = bool;
    }

    public /* synthetic */ a(String str, String str2, String str3, String str4, String str5, String str6, Boolean bool, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? "https://www.youtube.com/youtubei/v1/search" : str, (i & 2) != 0 ? "AIzaSyAO_FJ2SlqU8Q4STEHLGCilw_Y9_11qcW8" : str2, (i & 4) != 0 ? "WEB" : str3, (i & 8) != 0 ? "2.20230508.00.00" : str4, (i & 16) != 0 ? "https://www.youtube.com" : str5, (i & 32) != 0 ? "DESKTOP" : str6, (i & 64) != 0 ? Boolean.FALSE : bool);
    }
}
