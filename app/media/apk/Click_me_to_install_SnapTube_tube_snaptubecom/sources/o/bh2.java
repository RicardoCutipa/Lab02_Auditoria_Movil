package o;
/* loaded from: classes5.dex */
public final class bh2 {
    public String a;
    public String b;
    public String c;
    public int d = -1;

    public bh2(String str, String str2, String str3) {
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    public String a() {
        return this.b;
    }

    public String b() {
        return this.c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof bh2)) {
            return false;
        }
        bh2 bh2Var = (bh2) obj;
        if (!this.a.equals(bh2Var.a) || !this.b.equals(bh2Var.b) || !this.c.equals(bh2Var.c)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        if (this.d == -1) {
            this.d = (this.a.hashCode() ^ this.b.hashCode()) ^ this.c.hashCode();
        }
        return this.d;
    }
}
