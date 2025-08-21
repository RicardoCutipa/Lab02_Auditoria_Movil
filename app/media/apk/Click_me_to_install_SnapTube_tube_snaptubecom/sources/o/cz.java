package o;

import o.vn7;
/* loaded from: classes2.dex */
public final class cz extends vn7 {
    public final vn7.a a;
    public final vn7.c b;
    public final vn7.b c;

    public cz(vn7.a aVar, vn7.c cVar, vn7.b bVar) {
        if (aVar != null) {
            this.a = aVar;
            if (cVar != null) {
                this.b = cVar;
                if (bVar != null) {
                    this.c = bVar;
                    return;
                }
                throw new NullPointerException("Null deviceData");
            }
            throw new NullPointerException("Null osData");
        }
        throw new NullPointerException("Null appData");
    }

    @Override // o.vn7
    public vn7.a a() {
        return this.a;
    }

    @Override // o.vn7
    public vn7.b c() {
        return this.c;
    }

    @Override // o.vn7
    public vn7.c d() {
        return this.b;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof vn7)) {
            return false;
        }
        vn7 vn7Var = (vn7) obj;
        if (this.a.equals(vn7Var.a()) && this.b.equals(vn7Var.d()) && this.c.equals(vn7Var.c())) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return ((((this.a.hashCode() ^ 1000003) * 1000003) ^ this.b.hashCode()) * 1000003) ^ this.c.hashCode();
    }

    public String toString() {
        return "StaticSessionData{appData=" + this.a + ", osData=" + this.b + ", deviceData=" + this.c + "}";
    }
}
