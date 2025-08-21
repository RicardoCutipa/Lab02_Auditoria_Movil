package o;
/* loaded from: classes.dex */
public final class xf0 extends mt {
    public int i;

    @Override // o.xa7, java.util.Map
    public void clear() {
        this.i = 0;
        super.clear();
    }

    @Override // o.xa7, java.util.Map
    public int hashCode() {
        if (this.i == 0) {
            this.i = super.hashCode();
        }
        return this.i;
    }

    @Override // o.xa7
    public void k(xa7 xa7Var) {
        this.i = 0;
        super.k(xa7Var);
    }

    @Override // o.xa7
    public Object l(int i) {
        this.i = 0;
        return super.l(i);
    }

    @Override // o.xa7
    public Object m(int i, Object obj) {
        this.i = 0;
        return super.m(i, obj);
    }

    @Override // o.xa7, java.util.Map
    public Object put(Object obj, Object obj2) {
        this.i = 0;
        return super.put(obj, obj2);
    }
}
