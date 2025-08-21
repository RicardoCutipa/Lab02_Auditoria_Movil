package o;

import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class n98 implements p31, u40.b {
    public final String a;
    public final boolean b;
    public final List c = new ArrayList();
    public final ShapeTrimPath.Type d;
    public final u40 e;
    public final u40 f;
    public final u40 g;

    public n98(com.airbnb.lottie.model.layer.a aVar, ShapeTrimPath shapeTrimPath) {
        this.a = shapeTrimPath.c();
        this.b = shapeTrimPath.g();
        this.d = shapeTrimPath.f();
        u40 a = shapeTrimPath.e().a();
        this.e = a;
        u40 a2 = shapeTrimPath.b().a();
        this.f = a2;
        u40 a3 = shapeTrimPath.d().a();
        this.g = a3;
        aVar.i(a);
        aVar.i(a2);
        aVar.i(a3);
        a.a(this);
        a2.a(this);
        a3.a(this);
    }

    @Override // o.u40.b
    public void a() {
        for (int i = 0; i < this.c.size(); i++) {
            ((u40.b) this.c.get(i)).a();
        }
    }

    public void c(u40.b bVar) {
        this.c.add(bVar);
    }

    public u40 d() {
        return this.f;
    }

    public u40 g() {
        return this.g;
    }

    public u40 i() {
        return this.e;
    }

    public ShapeTrimPath.Type j() {
        return this.d;
    }

    public boolean k() {
        return this.b;
    }

    @Override // o.p31
    public void b(List list, List list2) {
    }
}
