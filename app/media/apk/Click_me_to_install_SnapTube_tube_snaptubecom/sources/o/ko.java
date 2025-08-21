package o;

import android.content.pm.ApplicationInfo;
/* loaded from: classes2.dex */
public final class ko {
    public String a;
    public ApplicationInfo b;

    public ko(String str, ApplicationInfo applicationInfo) {
        cr3.f(str, "packageName");
        this.a = str;
        this.b = applicationInfo;
    }

    public final ApplicationInfo a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public final void c(ApplicationInfo applicationInfo) {
        this.b = applicationInfo;
    }

    public final void d(String str) {
        cr3.f(str, "<set-?>");
        this.a = str;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ko)) {
            return false;
        }
        ko koVar = (ko) obj;
        if (cr3.a(this.a, koVar.a) && cr3.a(this.b, koVar.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        ApplicationInfo applicationInfo = this.b;
        if (applicationInfo == null) {
            hashCode = 0;
        } else {
            hashCode = applicationInfo.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        String str = this.a;
        ApplicationInfo applicationInfo = this.b;
        return "AppIconBean(packageName=" + str + ", applicationInfo=" + applicationInfo + ")";
    }
}
