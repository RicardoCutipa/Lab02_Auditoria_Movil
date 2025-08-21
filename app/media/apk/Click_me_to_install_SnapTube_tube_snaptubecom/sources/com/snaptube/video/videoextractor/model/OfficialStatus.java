package com.snaptube.video.videoextractor.model;

import o.h08;
import o.oq7;
/* loaded from: classes4.dex */
public class OfficialStatus {
    public String a;
    public String b;

    public OfficialStatus(String str, String str2) {
        this.a = str;
        this.b = str2;
    }

    public static OfficialStatus b(String str, String str2) {
        if (h08.b(str) && h08.b(str2)) {
            return null;
        }
        return new OfficialStatus(str, str2);
    }

    public boolean a(Object obj) {
        return obj instanceof OfficialStatus;
    }

    public String c() {
        return this.b;
    }

    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof OfficialStatus)) {
            return false;
        }
        OfficialStatus officialStatus = (OfficialStatus) obj;
        if (!officialStatus.a(this)) {
            return false;
        }
        String d = d();
        String d2 = officialStatus.d();
        if (d != null ? !d.equals(d2) : d2 != null) {
            return false;
        }
        String c = c();
        String c2 = officialStatus.c();
        if (c != null ? c.equals(c2) : c2 == null) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        String d = d();
        int i = 0;
        if (d == null) {
            hashCode = 0;
        } else {
            hashCode = d.hashCode();
        }
        String c = c();
        int i2 = (hashCode + 31) * 31;
        if (c != null) {
            i = c.hashCode();
        }
        return i2 + i;
    }

    public String toString() {
        return "official[" + oq7.a("|", this.a, this.b) + "]";
    }
}
