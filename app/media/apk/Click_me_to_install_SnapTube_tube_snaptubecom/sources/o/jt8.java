package o;

import androidx.lifecycle.n;
/* loaded from: classes.dex */
public abstract /* synthetic */ class jt8 {
    public static gt8 a(n.b bVar, Class cls) {
        cr3.f(cls, "modelClass");
        throw new UnsupportedOperationException("Factory.create(String) is unsupported.  This Factory requires `CreationExtras` to be passed into `create` method.");
    }

    public static gt8 b(n.b bVar, Class cls, x71 x71Var) {
        cr3.f(cls, "modelClass");
        cr3.f(x71Var, "extras");
        return bVar.create(cls);
    }
}
