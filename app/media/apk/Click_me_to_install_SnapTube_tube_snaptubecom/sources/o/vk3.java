package o;

import android.os.Bundle;
/* loaded from: classes2.dex */
public final class vk3 {
    public static final oh b = oh.e();
    public final Bundle a;

    public vk3() {
        this(new Bundle());
    }

    public boolean a(String str) {
        if (str != null && this.a.containsKey(str)) {
            return true;
        }
        return false;
    }

    public gj5 b(String str) {
        if (!a(str)) {
            return gj5.a();
        }
        try {
            return gj5.b((Boolean) this.a.get(str));
        } catch (ClassCastException e) {
            b.b("Metadata key %s contains type other than boolean: %s", str, e.getMessage());
            return gj5.a();
        }
    }

    public gj5 c(String str) {
        if (!a(str)) {
            return gj5.a();
        }
        try {
            return gj5.b((Float) this.a.get(str));
        } catch (ClassCastException e) {
            b.b("Metadata key %s contains type other than float: %s", str, e.getMessage());
            return gj5.a();
        }
    }

    public final gj5 d(String str) {
        if (!a(str)) {
            return gj5.a();
        }
        try {
            return gj5.b((Integer) this.a.get(str));
        } catch (ClassCastException e) {
            b.b("Metadata key %s contains type other than int: %s", str, e.getMessage());
            return gj5.a();
        }
    }

    public gj5 e(String str) {
        gj5 d = d(str);
        if (d.d()) {
            return gj5.e(Long.valueOf(((Integer) d.c()).intValue()));
        }
        return gj5.a();
    }

    public vk3(Bundle bundle) {
        this.a = (Bundle) bundle.clone();
    }
}
