package kotlinx.serialization.json.internal;

import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import kotlin.collections.d;
import kotlinx.serialization.json.JsonNull;
import kotlinx.serialization.json.JsonObject;
import kotlinx.serialization.json.b;
import kotlinx.serialization.json.c;
import o.cr3;
import o.cv3;
import o.fv3;
import o.h57;
import o.hv3;
import o.i57;
import o.j37;
import o.nf1;
import o.nu3;
import o.o0;
import o.o37;
import o.qz0;
import o.xz5;
import o.yv3;
/* loaded from: classes5.dex */
public class JsonTreeDecoder extends o0 {
    public final JsonObject f;
    public final String g;
    public final j37 h;
    public int i;
    public boolean j;

    public /* synthetic */ JsonTreeDecoder(nu3 nu3Var, JsonObject jsonObject, String str, j37 j37Var, int i, nf1 nf1Var) {
        this(nu3Var, jsonObject, (i & 4) != 0 ? null : str, (i & 8) != 0 ? null : j37Var);
    }

    @Override // o.o0, kotlinx.serialization.internal.TaggedDecoder, o.le1
    public boolean D() {
        if (!this.j && super.D()) {
            return true;
        }
        return false;
    }

    @Override // o.o0, kotlinx.serialization.internal.TaggedDecoder, o.le1
    public qz0 b(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        if (j37Var == this.h) {
            return this;
        }
        return super.b(j37Var);
    }

    @Override // o.o0, kotlinx.serialization.internal.TaggedDecoder, o.qz0
    public void c(j37 j37Var) {
        Set set;
        Set l;
        cr3.f(j37Var, "descriptor");
        if (!this.e.g() && !(j37Var.d() instanceof xz5)) {
            if (!this.e.j()) {
                l = hv3.a(j37Var);
            } else {
                Set a = hv3.a(j37Var);
                Map map = (Map) yv3.a(d()).a(j37Var, JsonNamesMapKt.c());
                if (map != null) {
                    set = map.keySet();
                } else {
                    set = null;
                }
                if (set == null) {
                    set = h57.e();
                }
                l = i57.l(a, set);
            }
            for (String str : v0().keySet()) {
                if (!l.contains(str) && !cr3.a(str, this.g)) {
                    throw fv3.g(str, v0().toString());
                }
            }
        }
    }

    @Override // o.m05
    public String c0(j37 j37Var, int i) {
        Object obj;
        cr3.f(j37Var, CampaignEx.JSON_KEY_DESC);
        String f = j37Var.f(i);
        if (!this.e.j()) {
            return f;
        }
        if (v0().keySet().contains(f)) {
            return f;
        }
        Map map = (Map) yv3.a(d()).b(j37Var, JsonNamesMapKt.c(), new JsonTreeDecoder$elementName$alternativeNamesMap$1(j37Var));
        Iterator it2 = v0().keySet().iterator();
        while (true) {
            if (it2.hasNext()) {
                obj = it2.next();
                Integer num = (Integer) map.get((String) obj);
                if (num != null && num.intValue() == i) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        String str = (String) obj;
        if (str != null) {
            return str;
        }
        return f;
    }

    @Override // o.o0
    public b g0(String str) {
        cr3.f(str, Format.Fields.TAG);
        return (b) d.h(v0(), str);
    }

    @Override // o.qz0
    public int k(j37 j37Var) {
        cr3.f(j37Var, "descriptor");
        while (this.i < j37Var.e()) {
            int i = this.i;
            this.i = i + 1;
            String X = X(j37Var, i);
            int i2 = this.i - 1;
            this.j = false;
            if (v0().containsKey(X) || x0(j37Var, i2)) {
                if (!this.e.d() || !y0(j37Var, i2, X)) {
                    return i2;
                }
            }
        }
        return -1;
    }

    public final boolean x0(j37 j37Var, int i) {
        boolean z;
        if (!d().e().f() && !j37Var.j(i) && j37Var.h(i).b()) {
            z = true;
        } else {
            z = false;
        }
        this.j = z;
        return z;
    }

    public final boolean y0(j37 j37Var, int i, String str) {
        c cVar;
        nu3 d = d();
        j37 h = j37Var.h(i);
        if (!h.b() && (g0(str) instanceof JsonNull)) {
            return true;
        }
        if (cr3.a(h.d(), o37.b.a)) {
            b g0 = g0(str);
            String str2 = null;
            if (g0 instanceof c) {
                cVar = (c) g0;
            } else {
                cVar = null;
            }
            if (cVar != null) {
                str2 = cv3.f(cVar);
            }
            if (str2 != null && JsonNamesMapKt.d(h, d, str2) == -3) {
                return true;
            }
        }
        return false;
    }

    @Override // o.o0
    /* renamed from: z0 */
    public JsonObject v0() {
        return this.f;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public JsonTreeDecoder(nu3 nu3Var, JsonObject jsonObject, String str, j37 j37Var) {
        super(nu3Var, jsonObject, null);
        cr3.f(nu3Var, "json");
        cr3.f(jsonObject, "value");
        this.f = jsonObject;
        this.g = str;
        this.h = j37Var;
    }
}
