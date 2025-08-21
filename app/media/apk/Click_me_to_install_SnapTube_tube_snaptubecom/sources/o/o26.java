package o;

import android.content.SharedPreferences;
/* loaded from: classes3.dex */
public final class o26 implements ec6 {
    public final SharedPreferences a;
    public final String b;
    public final Object c;
    public final lv2 d;
    public final lv2 e;

    public o26(SharedPreferences sharedPreferences, String str, Object obj, lv2 lv2Var, lv2 lv2Var2) {
        cr3.f(sharedPreferences, "sharedPreferences");
        cr3.f(str, "key");
        cr3.f(lv2Var, "getter");
        cr3.f(lv2Var2, "setter");
        this.a = sharedPreferences;
        this.b = str;
        this.c = obj;
        this.d = lv2Var;
        this.e = lv2Var2;
    }

    @Override // o.ec6, o.dc6
    public Object a(Object obj, rx3 rx3Var) {
        cr3.f(rx3Var, "property");
        return this.d.invoke(this.a, this.b, this.c);
    }

    @Override // o.ec6
    public void b(Object obj, rx3 rx3Var, Object obj2) {
        cr3.f(rx3Var, "property");
        lv2 lv2Var = this.e;
        SharedPreferences.Editor edit = this.a.edit();
        cr3.e(edit, "sharedPreferences.edit()");
        ((SharedPreferences.Editor) lv2Var.invoke(edit, this.b, obj2)).apply();
    }
}
