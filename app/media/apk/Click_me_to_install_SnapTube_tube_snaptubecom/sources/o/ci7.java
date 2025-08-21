package o;

import coil.decode.DataSource;
/* loaded from: classes.dex */
public final class ci7 extends tg2 {
    public final ud0 a;
    public final String b;
    public final DataSource c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ci7(ud0 ud0Var, String str, DataSource dataSource) {
        super(null);
        cr3.f(ud0Var, "source");
        cr3.f(dataSource, "dataSource");
        this.a = ud0Var;
        this.b = str;
        this.c = dataSource;
    }

    public final DataSource a() {
        return this.c;
    }

    public final String b() {
        return this.b;
    }

    public final ud0 c() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ci7)) {
            return false;
        }
        ci7 ci7Var = (ci7) obj;
        if (cr3.a(this.a, ci7Var.a) && cr3.a(this.b, ci7Var.b) && this.c == ci7Var.c) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        String str = this.b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return ((hashCode2 + hashCode) * 31) + this.c.hashCode();
    }

    public String toString() {
        return "SourceResult(source=" + this.a + ", mimeType=" + ((Object) this.b) + ", dataSource=" + this.c + ')';
    }
}
