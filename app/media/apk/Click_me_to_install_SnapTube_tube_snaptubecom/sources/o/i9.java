package o;

import com.snaptube.ads.feedback.data.AdFbPostKey;
/* loaded from: classes3.dex */
public final class i9 {
    public final String a;
    public final String b;

    public i9(String str, String str2) {
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(str2, "networkCode");
        this.a = str;
        this.b = str2;
    }

    public final String a() {
        return this.a;
    }

    public final String b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj instanceof i9) {
            i9 i9Var = (i9) obj;
            if (cr3.a(this.a, i9Var.a) && cr3.a(this.b, i9Var.b)) {
                return true;
            }
        }
        return false;
    }

    public int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        return str + ":" + str2;
    }
}
