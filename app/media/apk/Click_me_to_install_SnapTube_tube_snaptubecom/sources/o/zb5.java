package o;
/* loaded from: classes4.dex */
public final class zb5 {
    public final String a;
    public final String b;
    public int c;

    public zb5(String str, String str2, int i) {
        cr3.f(str, "key");
        cr3.f(str2, "text");
        this.a = str;
        this.b = str2;
        this.c = i;
    }

    public final int a() {
        return this.c;
    }

    public final String b() {
        return this.a;
    }

    public final String c() {
        return this.b;
    }

    public final void d(int i) {
        this.c = i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof zb5)) {
            return false;
        }
        zb5 zb5Var = (zb5) obj;
        if (cr3.a(this.a, zb5Var.a) && cr3.a(this.b, zb5Var.b) && this.c == zb5Var.c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return (((this.a.hashCode() * 31) + this.b.hashCode()) * 31) + this.c;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        int i = this.c;
        return "NotificationToolbarBarData(key=" + str + ", text=" + str2 + ", displayState=" + i + ")";
    }
}
