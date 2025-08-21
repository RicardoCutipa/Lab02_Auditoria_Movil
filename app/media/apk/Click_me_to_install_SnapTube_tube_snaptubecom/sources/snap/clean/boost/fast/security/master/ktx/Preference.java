package snap.clean.boost.fast.security.master.ktx;

import android.content.Context;
import android.content.SharedPreferences;
import kotlin.b;
import o.b56;
import o.cr3;
import o.dd8;
import o.i14;
import o.nf1;
import o.rx3;
import o.s20;
import o.tu2;
/* loaded from: classes5.dex */
public final class Preference {
    public static final a e = new a(null);
    public final String a;
    public final Object b;
    public final String c;
    public final i14 d;

    /* loaded from: classes5.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public Preference(String str, Object obj, String str2) {
        cr3.f(str, "name");
        cr3.f(str2, "spName");
        this.a = str;
        this.b = obj;
        this.c = str2;
        this.d = b.b(new tu2() { // from class: snap.clean.boost.fast.security.master.ktx.Preference$prefs$2
            {
                super(0);
            }

            @Override // o.tu2
            public final SharedPreferences invoke() {
                String str3;
                Context a2 = s20.a.a();
                str3 = Preference.this.c;
                return a2.getSharedPreferences(str3, 0);
            }
        });
    }

    public final SharedPreferences b() {
        Object value = this.d.getValue();
        cr3.e(value, "<get-prefs>(...)");
        return (SharedPreferences) value;
    }

    public final Object c(String str, Object obj) {
        SharedPreferences b = b();
        if (obj instanceof Long) {
            return Long.valueOf(b.getLong(str, ((Number) obj).longValue()));
        }
        if (obj instanceof String) {
            String string = b.getString(str, (String) obj);
            if (string == null) {
                string = "";
            }
            cr3.e(string, "getString(name, default)?:\"\"");
            return string;
        } else if (obj instanceof Integer) {
            return Integer.valueOf(b.getInt(str, ((Number) obj).intValue()));
        } else {
            if (obj instanceof Boolean) {
                return Boolean.valueOf(b.getBoolean(str, ((Boolean) obj).booleanValue()));
            }
            if (obj instanceof Float) {
                return Float.valueOf(b.getFloat(str, ((Number) obj).floatValue()));
            }
            b56.b("SafeBoxPreference", new IllegalArgumentException("This type of data cannot be saved!"));
            return dd8.a;
        }
    }

    public final Object d(Object obj, rx3 rx3Var) {
        cr3.f(rx3Var, "property");
        return c(this.a, this.b);
    }

    public final void e(String str, Object obj) {
        SharedPreferences.Editor putFloat;
        SharedPreferences.Editor edit = b().edit();
        if (obj instanceof Long) {
            putFloat = edit.putLong(str, ((Number) obj).longValue());
        } else if (obj instanceof String) {
            putFloat = edit.putString(str, (String) obj);
        } else if (obj instanceof Integer) {
            putFloat = edit.putInt(str, ((Number) obj).intValue());
        } else if (obj instanceof Boolean) {
            putFloat = edit.putBoolean(str, ((Boolean) obj).booleanValue());
        } else if (obj instanceof Float) {
            putFloat = edit.putFloat(str, ((Number) obj).floatValue());
        } else {
            throw new IllegalArgumentException("This type of data cannot be saved!");
        }
        putFloat.apply();
    }

    public final void f(Object obj, rx3 rx3Var, Object obj2) {
        cr3.f(rx3Var, "property");
        e(this.a, obj2);
    }

    public /* synthetic */ Preference(String str, Object obj, String str2, int i, nf1 nf1Var) {
        this(str, obj, (i & 4) != 0 ? "clean_content_sp" : str2);
    }
}
