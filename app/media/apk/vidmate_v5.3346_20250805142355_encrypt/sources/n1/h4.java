package n1;
/* compiled from: com.google.android.gms:play-services-measurement-base@@17.4.0 */
/* loaded from: classes.dex */
public final class h4 implements o4 {

    /* renamed from: a  reason: collision with root package name */
    public o4[] f2852a;

    public h4(o4... o4VarArr) {
        this.f2852a = o4VarArr;
    }

    @Override // n1.o4
    public final boolean a(Class<?> cls) {
        for (o4 o4Var : this.f2852a) {
            if (o4Var.a(cls)) {
                return true;
            }
        }
        return false;
    }

    @Override // n1.o4
    public final l4 b(Class<?> cls) {
        o4[] o4VarArr;
        String str;
        for (o4 o4Var : this.f2852a) {
            if (o4Var.a(cls)) {
                return o4Var.b(cls);
            }
        }
        String name = cls.getName();
        if (name.length() != 0) {
            str = "No factory is available for message type: ".concat(name);
        } else {
            str = new String("No factory is available for message type: ");
        }
        throw new UnsupportedOperationException(str);
    }
}
