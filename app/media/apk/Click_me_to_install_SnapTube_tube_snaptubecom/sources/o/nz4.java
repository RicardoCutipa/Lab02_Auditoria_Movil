package o;

import net.pubnative.library.request.PubnativeAsset;
/* loaded from: classes4.dex */
public final class nz4 {
    public final y77 a;
    public final String b;

    public nz4(y77 y77Var, String str) {
        cr3.f(y77Var, "shareSnaptube");
        cr3.f(str, PubnativeAsset.DESCRIPTION);
        this.a = y77Var;
        this.b = str;
    }

    public final String a() {
        return this.b;
    }

    public final y77 b() {
        return this.a;
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!cr3.a(nz4.class, cls)) {
            return false;
        }
        cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.share.model.MyFilesShareInfo");
        if (cr3.a(this.a, ((nz4) obj).a)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public String toString() {
        y77 y77Var = this.a;
        String str = this.b;
        return "MyFilesShareInfo(shareSnaptube=" + y77Var + ", description=" + str + ")";
    }
}
