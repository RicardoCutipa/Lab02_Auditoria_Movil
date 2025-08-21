package o;
/* loaded from: classes5.dex */
public abstract class kd5 implements ec6 {
    public Object a;

    public kd5(Object obj) {
        this.a = obj;
    }

    @Override // o.ec6, o.dc6
    public Object a(Object obj, rx3 rx3Var) {
        cr3.f(rx3Var, "property");
        return this.a;
    }

    @Override // o.ec6
    public void b(Object obj, rx3 rx3Var, Object obj2) {
        cr3.f(rx3Var, "property");
        Object obj3 = this.a;
        if (!d(rx3Var, obj3, obj2)) {
            return;
        }
        this.a = obj2;
        c(rx3Var, obj3, obj2);
    }

    public abstract void c(rx3 rx3Var, Object obj, Object obj2);

    public boolean d(rx3 rx3Var, Object obj, Object obj2) {
        cr3.f(rx3Var, "property");
        return true;
    }

    public String toString() {
        return "ObservableProperty(value=" + this.a + ')';
    }
}
