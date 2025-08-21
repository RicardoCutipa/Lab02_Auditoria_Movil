package o;
/* loaded from: classes4.dex */
public final class a43 {
    public final int a;
    public final String b;
    public final t33 c;

    public a43(int i, String str, t33 t33Var) {
        cr3.f(str, "title");
        this.a = i;
        this.b = str;
        this.c = t33Var;
    }

    public final t33 a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final int c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a43)) {
            return false;
        }
        a43 a43Var = (a43) obj;
        if (this.a == a43Var.a && cr3.a(this.b, a43Var.b) && cr3.a(this.c, a43Var.c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.a * 31) + this.b.hashCode()) * 31;
        t33 t33Var = this.c;
        if (t33Var == null) {
            hashCode = 0;
        } else {
            hashCode = t33Var.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        int i = this.a;
        String str = this.b;
        t33 t33Var = this.c;
        return "HistoryItem(viewType=" + i + ", title=" + str + ", entry=" + t33Var + ")";
    }
}
