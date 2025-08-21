package o;

import com.snaptube.ads.feedback.data.AdFbPostKey;
import java.util.Map;
/* loaded from: classes3.dex */
public final class vb implements cc6, zy4 {
    public static final a e = new a(null);
    public final String a;
    public final float b;
    public final Map c;
    public final String d;

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public static /* synthetic */ vb c(a aVar, String str, float f, int i, Object obj) {
            if ((i & 2) != 0) {
                f = 0.0f;
            }
            return aVar.b(str, f);
        }

        public final vb a(String str) {
            cr3.f(str, AdFbPostKey.AD_POS);
            return new vb(str, -1.0f, null, null, 12, null);
        }

        public final vb b(String str, float f) {
            cr3.f(str, AdFbPostKey.AD_POS);
            return new vb(str, f, null, null, 12, null);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public vb(String str, float f, Map map, String str2) {
        cr3.f(str, AdFbPostKey.AD_POS);
        cr3.f(map, "parameters");
        cr3.f(str2, "adUnit");
        this.a = str;
        this.b = f;
        this.c = map;
        this.d = str2;
    }

    public static final vb e(String str) {
        return e.a(str);
    }

    @Override // o.cc6
    public String b() {
        return this.d;
    }

    @Override // o.cc6
    public float c() {
        return this.b;
    }

    public final String d() {
        return this.a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vb)) {
            return false;
        }
        vb vbVar = (vb) obj;
        if (cr3.a(this.a, vbVar.a) && Float.compare(this.b, vbVar.b) == 0 && cr3.a(this.c, vbVar.c) && cr3.a(this.d, vbVar.d)) {
            return true;
        }
        return false;
    }

    @Override // o.zy4
    /* renamed from: f */
    public vb a(String str, Object obj) {
        cr3.f(str, "key");
        cr3.f(obj, "value");
        Map parameters = getParameters();
        if (!ma8.m(parameters)) {
            parameters = null;
        }
        if (parameters != null) {
            parameters.put(str, obj);
        }
        return this;
    }

    @Override // o.cc6
    public Map getParameters() {
        return this.c;
    }

    public int hashCode() {
        return (((((this.a.hashCode() * 31) + Float.floatToIntBits(this.b)) * 31) + this.c.hashCode()) * 31) + this.d.hashCode();
    }

    public String toString() {
        String str = this.a;
        float f = this.b;
        Map map = this.c;
        String str2 = this.d;
        return "AdRequestModel(adPos=" + str + ", urgentPrice=" + f + ", parameters=" + map + ", adUnit=" + str2 + ")";
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public /* synthetic */ vb(java.lang.String r1, float r2, java.util.Map r3, java.lang.String r4, int r5, o.nf1 r6) {
        /*
            r0 = this;
            r6 = r5 & 4
            if (r6 == 0) goto L9
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
        L9:
            r5 = r5 & 8
            if (r5 == 0) goto L1e
            android.content.Context r4 = o.j78.a()
            o.n83 r4 = o.ke.a(r4)
            java.lang.String r4 = r4.G(r1)
            java.lang.String r5 = "get(appContext).getAdUnit(adPos)"
            o.cr3.e(r4, r5)
        L1e:
            r0.<init>(r1, r2, r3, r4)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.vb.<init>(java.lang.String, float, java.util.Map, java.lang.String, int, o.nf1):void");
    }
}
