package o;

import java.util.Map;
import net.pubnative.mediation.insights.model.PubnativeInsightCrashModel;
/* loaded from: classes3.dex */
public final class sp4 {
    public final String a;
    public final String b;
    public final Map c;
    public final boolean d;
    public float e;
    public final int f;

    public sp4(String str, String str2, Map map, boolean z, float f, int i) {
        cr3.f(str, "networkCode");
        cr3.f(str2, PubnativeInsightCrashModel.ERROR_ADAPTER);
        this.a = str;
        this.b = str2;
        this.c = map;
        this.d = z;
        this.e = f;
        this.f = i;
    }

    public final String a() {
        return this.b;
    }

    public final float b() {
        return this.e;
    }

    public final String c() {
        return this.a;
    }

    public final Map d() {
        return this.c;
    }

    public final int e() {
        return this.f;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof sp4)) {
            return false;
        }
        sp4 sp4Var = (sp4) obj;
        if (cr3.a(this.a, sp4Var.a) && cr3.a(this.b, sp4Var.b) && cr3.a(this.c, sp4Var.c) && this.d == sp4Var.d && Float.compare(this.e, sp4Var.e) == 0 && this.f == sp4Var.f) {
            return true;
        }
        return false;
    }

    public final boolean f() {
        return this.d;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int hashCode;
        int hashCode2 = ((this.a.hashCode() * 31) + this.b.hashCode()) * 31;
        Map map = this.c;
        if (map == null) {
            hashCode = 0;
        } else {
            hashCode = map.hashCode();
        }
        int i = (hashCode2 + hashCode) * 31;
        boolean z = this.d;
        int i2 = z;
        if (z != 0) {
            i2 = 1;
        }
        return ((((i + i2) * 31) + Float.floatToIntBits(this.e)) * 31) + this.f;
    }

    public String toString() {
        String str = this.a;
        String str2 = this.b;
        Map map = this.c;
        boolean z = this.d;
        float f = this.e;
        int i = this.f;
        return "MediationLayer(networkCode=" + str + ", adapter=" + str2 + ", params=" + map + ", isActive=" + z + ", expectedPrice=" + f + ", priority=" + i + ")";
    }
}
