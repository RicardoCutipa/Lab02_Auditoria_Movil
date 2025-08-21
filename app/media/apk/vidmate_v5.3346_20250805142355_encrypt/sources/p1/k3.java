package p1;

import android.os.Bundle;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;
/* compiled from: com.google.android.gms:play-services-measurement-impl@@17.4.0 */
/* loaded from: classes.dex */
public final class k3 extends x4 {

    /* renamed from: d  reason: collision with root package name */
    public static final AtomicReference<String[]> f3677d = new AtomicReference<>();
    public static final AtomicReference<String[]> e = new AtomicReference<>();

    /* renamed from: f  reason: collision with root package name */
    public static final AtomicReference<String[]> f3678f = new AtomicReference<>();

    public k3(m4 m4Var) {
        super(m4Var);
    }

    public static String x(String str, String[] strArr, String[] strArr2, AtomicReference<String[]> atomicReference) {
        boolean z5;
        String str2;
        a1.n.g(atomicReference);
        if (strArr.length == strArr2.length) {
            z5 = true;
        } else {
            z5 = false;
        }
        a1.n.b(z5);
        for (int i6 = 0; i6 < strArr.length; i6++) {
            if (c7.q0(str, strArr[i6])) {
                synchronized (atomicReference) {
                    String[] strArr3 = atomicReference.get();
                    if (strArr3 == null) {
                        strArr3 = new String[strArr2.length];
                        atomicReference.set(strArr3);
                    }
                    if (strArr3[i6] == null) {
                        strArr3[i6] = strArr2[i6] + "(" + strArr[i6] + ")";
                    }
                    str2 = strArr3[i6];
                }
                return str2;
            }
        }
        return str;
    }

    public final String A(String str) {
        if (str == null) {
            return null;
        }
        if (!C()) {
            return str;
        }
        return x(str, c1.a.f366o, c1.a.f365n, e);
    }

    public final String B(String str) {
        if (str == null) {
            return null;
        }
        if (!C()) {
            return str;
        }
        if (str.startsWith("_exp_")) {
            return "experiment_id(" + str + ")";
        }
        return x(str, c1.a.f370s, c1.a.f369r, f3678f);
    }

    public final boolean C() {
        h();
        if (TextUtils.isEmpty(((m4) this.f98b).f3777b) && ((m4) this.f98b).k().z(3)) {
            return true;
        }
        return false;
    }

    @Override // p1.x4
    public final boolean u() {
        return false;
    }

    public final String v(Bundle bundle) {
        String valueOf;
        if (bundle == null) {
            return null;
        }
        if (!C()) {
            return bundle.toString();
        }
        StringBuilder c6 = c.b.c("Bundle[{");
        for (String str : bundle.keySet()) {
            if (c6.length() != 8) {
                c6.append(", ");
            }
            c6.append(A(str));
            c6.append("=");
            n1.b7.b();
            if (r().x(null, m.E0)) {
                Object obj = bundle.get(str);
                if (obj instanceof Bundle) {
                    valueOf = z(new Object[]{obj});
                } else if (obj instanceof Object[]) {
                    valueOf = z((Object[]) obj);
                } else if (obj instanceof ArrayList) {
                    valueOf = z(((ArrayList) obj).toArray());
                } else {
                    valueOf = String.valueOf(obj);
                }
                c6.append(valueOf);
            } else {
                c6.append(bundle.get(str));
            }
        }
        c6.append("}]");
        return c6.toString();
    }

    public final String w(String str) {
        if (str == null) {
            return null;
        }
        if (!C()) {
            return str;
        }
        return x(str, u1.a.f4474l, u1.a.f4473k, f3677d);
    }

    public final String y(k kVar) {
        String v5;
        if (!C()) {
            return kVar.toString();
        }
        StringBuilder c6 = c.b.c("origin=");
        c6.append(kVar.f3672c);
        c6.append(",name=");
        c6.append(w(kVar.f3670a));
        c6.append(",params=");
        j jVar = kVar.f3671b;
        if (jVar == null) {
            v5 = null;
        } else if (!C()) {
            v5 = jVar.toString();
        } else {
            v5 = v(jVar.h());
        }
        c6.append(v5);
        return c6.toString();
    }

    public final String z(Object[] objArr) {
        String valueOf;
        if (objArr == null) {
            return "[]";
        }
        StringBuilder c6 = c.b.c("[");
        for (Object obj : objArr) {
            if (obj instanceof Bundle) {
                valueOf = v((Bundle) obj);
            } else {
                valueOf = String.valueOf(obj);
            }
            if (valueOf != null) {
                if (c6.length() != 1) {
                    c6.append(", ");
                }
                c6.append(valueOf);
            }
        }
        c6.append("]");
        return c6.toString();
    }
}
