package o;
/* loaded from: classes4.dex */
public final class eo0 {
    public final String a;
    public final long b;
    public final boolean c;
    public final String d;

    public eo0(String str, long j, boolean z, String str2) {
        cr3.f(str, "currentDir");
        cr3.f(str2, "positionSource");
        this.a = str;
        this.b = j;
        this.c = z;
        this.d = str2;
    }

    public final long a() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof eo0)) {
            return false;
        }
        eo0 eo0Var = (eo0) obj;
        if (cr3.a(this.a, eo0Var.a) && this.b == eo0Var.b && this.c == eo0Var.c && cr3.a(this.d, eo0Var.d)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode = ((this.a.hashCode() * 31) + gq5.a(this.b)) * 31;
        boolean z = this.c;
        int i = z;
        if (z != 0) {
            i = 1;
        }
        return ((hashCode + i) * 31) + this.d.hashCode();
    }

    public String toString() {
        String str = this.a;
        long j = this.b;
        boolean z = this.c;
        String str2 = this.d;
        return "ChoosePathData(currentDir=" + str + ", needFileSize=" + j + ", changeDefaultDir=" + z + ", positionSource=" + str2 + ")";
    }
}
