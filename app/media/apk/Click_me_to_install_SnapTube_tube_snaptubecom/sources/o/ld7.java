package o;
/* loaded from: classes4.dex */
public final class ld7 implements rg3 {
    public final String a;
    public final String b;
    public final String c;

    public ld7(String str, String str2, String str3) {
        cr3.f(str2, "url");
        this.a = str;
        this.b = str2;
        this.c = str3;
    }

    @Override // o.rg3
    public String a() {
        return this.b;
    }

    public final String b() {
        return this.c;
    }

    public final String c() {
        return this.a;
    }

    public final String d() {
        return this.b;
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
        if (!cr3.a(ld7.class, cls)) {
            return false;
        }
        cr3.d(obj, "null cannot be cast to non-null type com.snaptube.premium.search.suggestion.SiteSuggestionItem");
        if (cr3.a(this.b, ((ld7) obj).b)) {
            return true;
        }
        return false;
    }

    @Override // o.rg3
    public int getType() {
        return 0;
    }

    public int hashCode() {
        return this.b.hashCode();
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        String str3 = this.c;
        return "SiteSuggestionItem(title=" + str + ", url=" + str2 + ", iconUrl=" + str3 + ")";
    }
}
