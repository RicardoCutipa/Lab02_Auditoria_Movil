package o;
/* loaded from: classes2.dex */
public final class no3 implements gd2 {
    public static final no3 b = new no3(null);
    public final Object a;

    public no3(Object obj) {
        this.a = obj;
    }

    public static gd2 a(Object obj) {
        return new no3(x16.c(obj, "instance cannot be null"));
    }

    @Override // o.a76
    public Object get() {
        return this.a;
    }
}
