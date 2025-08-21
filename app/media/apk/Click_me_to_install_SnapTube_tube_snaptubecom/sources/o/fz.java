package o;

import o.vn7;
/* loaded from: classes2.dex */
public final class fz extends vn7.c {
    public final String a;
    public final String b;
    public final boolean c;

    public fz(String str, String str2, boolean z) {
        if (str != null) {
            this.a = str;
            if (str2 != null) {
                this.b = str2;
                this.c = z;
                return;
            }
            throw new NullPointerException("Null osCodeName");
        }
        throw new NullPointerException("Null osRelease");
    }

    @Override // o.vn7.c
    public boolean b() {
        return this.c;
    }

    @Override // o.vn7.c
    public String c() {
        return this.b;
    }

    @Override // o.vn7.c
    public String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vn7.c)) {
            return false;
        }
        vn7.c cVar = (vn7.c) obj;
        if (this.a.equals(cVar.d()) && this.b.equals(cVar.c()) && this.c == cVar.b()) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int i;
        int hashCode = (((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003;
        if (this.c) {
            i = 1231;
        } else {
            i = 1237;
        }
        return hashCode ^ i;
    }

    public String toString() {
        return "OsData{osRelease=" + this.a + ", osCodeName=" + this.b + ", isRooted=" + this.c + "}";
    }
}
