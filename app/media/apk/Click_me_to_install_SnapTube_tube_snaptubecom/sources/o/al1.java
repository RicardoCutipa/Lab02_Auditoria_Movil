package o;

import com.wandoujia.em.common.protomodel.ListPageResponse;
/* loaded from: classes4.dex */
public final class al1 {
    public final String a;
    public final ListPageResponse b;

    public al1(String str, ListPageResponse listPageResponse) {
        cr3.f(str, "url");
        this.a = str;
        this.b = listPageResponse;
    }

    public final ListPageResponse a() {
        return this.b;
    }

    public final String b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof al1)) {
            return false;
        }
        al1 al1Var = (al1) obj;
        if (cr3.a(this.a, al1Var.a) && cr3.a(this.b, al1Var.b)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2 = this.a.hashCode() * 31;
        ListPageResponse listPageResponse = this.b;
        if (listPageResponse == null) {
            hashCode = 0;
        } else {
            hashCode = listPageResponse.hashCode();
        }
        return hashCode2 + hashCode;
    }

    public String toString() {
        String str = this.a;
        ListPageResponse listPageResponse = this.b;
        return "Detail(url=" + str + ", response=" + listPageResponse + ")";
    }
}
