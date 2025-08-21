package o;
/* loaded from: classes.dex */
public class k06 extends i06 {
    public final Object c;

    public k06(int i) {
        super(i);
        this.c = new Object();
    }

    @Override // o.i06, o.g06
    public Object a() {
        Object a;
        synchronized (this.c) {
            a = super.a();
        }
        return a;
    }

    @Override // o.i06, o.g06
    public boolean b(Object obj) {
        boolean b;
        synchronized (this.c) {
            b = super.b(obj);
        }
        return b;
    }
}
