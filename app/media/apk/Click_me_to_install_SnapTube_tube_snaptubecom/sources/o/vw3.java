package o;

import java.util.ArrayList;
import java.util.List;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes5.dex */
public class vw3 implements Comparable {
    public String a;
    public long b;
    public String c;
    public String d;
    public GarbageType e;
    public List f;

    /* loaded from: classes5.dex */
    public static final class b {
        public String a;
        public long b;
        public String c;
        public String d;
        public GarbageType e;
        public List f;

        public vw3 g() {
            return new vw3(this);
        }

        public b h(String str) {
            this.a = str;
            return this;
        }

        public b i(long j) {
            this.b = j;
            return this;
        }

        public b j(String str) {
            this.d = str;
            return this;
        }
    }

    @Override // java.lang.Comparable
    /* renamed from: a */
    public int compareTo(vw3 vw3Var) {
        if (vw3Var != null) {
            long j = this.b;
            long j2 = vw3Var.b;
            if (j <= j2) {
                if (j < j2) {
                    return -1;
                }
                return 0;
            }
            return 1;
        }
        return 1;
    }

    public List b() {
        if (this.f == null) {
            this.f = new ArrayList();
        }
        return this.f;
    }

    public String c() {
        return this.a;
    }

    public long d() {
        return this.b;
    }

    public String f() {
        return this.c;
    }

    public String g() {
        return this.d;
    }

    public void h(String str) {
        this.a = str;
    }

    public void i(long j) {
        this.b = j;
    }

    public void j(GarbageType garbageType) {
        this.e = garbageType;
    }

    public void k(String str) {
        this.c = str;
    }

    public void l(String str) {
        this.d = str;
    }

    public vw3() {
    }

    public vw3(b bVar) {
        h(bVar.a);
        i(bVar.b);
        k(bVar.c);
        l(bVar.d);
        j(bVar.e);
        this.f = bVar.f;
    }
}
