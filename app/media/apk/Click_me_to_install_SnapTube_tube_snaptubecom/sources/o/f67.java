package o;

import android.graphics.Path;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.model.content.ShapeTrimPath;
import java.util.ArrayList;
import java.util.List;
import o.u40;
/* loaded from: classes.dex */
public class f67 implements dn5, u40.b {
    public final String b;
    public final boolean c;
    public final LottieDrawable d;
    public final m67 e;
    public boolean f;
    public final Path a = new Path();
    public final zz0 g = new zz0();

    public f67(LottieDrawable lottieDrawable, com.airbnb.lottie.model.layer.a aVar, p67 p67Var) {
        this.b = p67Var.b();
        this.c = p67Var.d();
        this.d = lottieDrawable;
        m67 a = p67Var.c().a();
        this.e = a;
        aVar.i(a);
        a.a(this);
    }

    private void c() {
        this.f = false;
        this.d.invalidateSelf();
    }

    @Override // o.u40.b
    public void a() {
        c();
    }

    @Override // o.p31
    public void b(List list, List list2) {
        ArrayList arrayList = null;
        for (int i = 0; i < list.size(); i++) {
            p31 p31Var = (p31) list.get(i);
            if (p31Var instanceof n98) {
                n98 n98Var = (n98) p31Var;
                if (n98Var.j() == ShapeTrimPath.Type.SIMULTANEOUSLY) {
                    this.g.a(n98Var);
                    n98Var.c(this);
                }
            }
            if (p31Var instanceof o67) {
                if (arrayList == null) {
                    arrayList = new ArrayList();
                }
                arrayList.add((o67) p31Var);
            }
        }
        this.e.q(arrayList);
    }

    @Override // o.dn5
    public Path z() {
        if (this.f) {
            return this.a;
        }
        this.a.reset();
        if (this.c) {
            this.f = true;
            return this.a;
        }
        Path path = (Path) this.e.h();
        if (path == null) {
            return this.a;
        }
        this.a.set(path);
        this.a.setFillType(Path.FillType.EVEN_ODD);
        this.g.b(this.a);
        this.f = true;
        return this.a;
    }
}
