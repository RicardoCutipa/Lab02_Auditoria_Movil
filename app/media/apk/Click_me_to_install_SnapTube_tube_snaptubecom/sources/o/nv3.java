package o;

import com.google.gson.internal.LinkedTreeMap;
import java.util.Set;
/* loaded from: classes2.dex */
public final class nv3 extends av3 {
    public final LinkedTreeMap a = new LinkedTreeMap(false);

    public av3 A(String str) {
        return (av3) this.a.remove(str);
    }

    public boolean equals(Object obj) {
        if (obj != this && (!(obj instanceof nv3) || !((nv3) obj).a.equals(this.a))) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    public void p(String str, av3 av3Var) {
        LinkedTreeMap linkedTreeMap = this.a;
        if (av3Var == null) {
            av3Var = lv3.a;
        }
        linkedTreeMap.put(str, av3Var);
    }

    public void q(String str, Boolean bool) {
        av3 sv3Var;
        if (bool == null) {
            sv3Var = lv3.a;
        } else {
            sv3Var = new sv3(bool);
        }
        p(str, sv3Var);
    }

    public void r(String str, Character ch) {
        av3 sv3Var;
        if (ch == null) {
            sv3Var = lv3.a;
        } else {
            sv3Var = new sv3(ch);
        }
        p(str, sv3Var);
    }

    public void s(String str, Number number) {
        av3 sv3Var;
        if (number == null) {
            sv3Var = lv3.a;
        } else {
            sv3Var = new sv3(number);
        }
        p(str, sv3Var);
    }

    public int size() {
        return this.a.size();
    }

    public void t(String str, String str2) {
        av3 sv3Var;
        if (str2 == null) {
            sv3Var = lv3.a;
        } else {
            sv3Var = new sv3(str2);
        }
        p(str, sv3Var);
    }

    public Set u() {
        return this.a.entrySet();
    }

    public av3 v(String str) {
        return (av3) this.a.get(str);
    }

    public ou3 w(String str) {
        return (ou3) this.a.get(str);
    }

    public nv3 x(String str) {
        return (nv3) this.a.get(str);
    }

    public sv3 y(String str) {
        return (sv3) this.a.get(str);
    }

    public boolean z(String str) {
        return this.a.containsKey(str);
    }
}
