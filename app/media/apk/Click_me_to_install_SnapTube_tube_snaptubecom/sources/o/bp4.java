package o;
/* loaded from: classes4.dex */
public final class bp4 {
    public final String a;
    public final boolean b;

    public bp4(String str, boolean z) {
        cr3.f(str, "url");
        this.a = str;
        this.b = z;
    }

    public final String a() {
        return this.a;
    }

    public final boolean b() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof bp4)) {
            return false;
        }
        bp4 bp4Var = (bp4) obj;
        if (cr3.a(this.a, bp4Var.a) && this.b == bp4Var.b) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        boolean z = this.b;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return hashCode + i;
    }

    public String toString() {
        String str = this.a;
        boolean z = this.b;
        return "MediaThumbnail(url=" + str + ", isVideo=" + z + ")";
    }
}
