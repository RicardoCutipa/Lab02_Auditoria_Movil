package o;

import android.app.Activity;
import android.content.Intent;
import androidx.fragment.app.Fragment;
import com.zhihu.matisse.ui.MatisseActionActivity;
import com.zhihu.matisse.ui.MatisseActivity;
import java.util.Set;
/* loaded from: classes5.dex */
public final class b27 {
    public final ej4 a;
    public final c27 b;

    public b27(ej4 ej4Var, Set set, boolean z) {
        this.a = ej4Var;
        c27 a = c27.a();
        this.b = a;
        a.a = set;
        a.b = z;
        a.e = -1;
    }

    public b27 a(boolean z) {
        this.b.r = z;
        return this;
    }

    public b27 b() {
        this.b.z = true;
        return this;
    }

    public void c(int i) {
        Intent intent;
        Activity e = this.a.e();
        if (e == null) {
            return;
        }
        c27 c27Var = this.b;
        if (c27Var.B != null) {
            intent = new Intent(e, this.b.B);
        } else if (c27Var.z) {
            intent = new Intent(e, MatisseActionActivity.class);
        } else {
            intent = new Intent(e, MatisseActivity.class);
        }
        Fragment f = this.a.f();
        if (f != null) {
            f.startActivityForResult(intent, i);
        } else {
            e.startActivityForResult(intent, i);
        }
    }

    public b27 d(dj3 dj3Var) {
        this.b.f540o = dj3Var;
        return this;
    }

    public b27 e(int i) {
        if (i >= 1) {
            c27 c27Var = this.b;
            if (c27Var.h <= 0 && c27Var.i <= 0) {
                c27Var.g = i;
                return this;
            }
            throw new IllegalStateException("already set maxImageSelectable and maxVideoSelectable");
        }
        throw new IllegalArgumentException("maxSelectable must be greater than or equal to one");
    }

    public b27 f(boolean z) {
        this.b.q = z;
        return this;
    }

    public b27 g(boolean z) {
        this.b.c = z;
        return this;
    }

    public b27 h(Class cls) {
        this.b.B = cls;
        return this;
    }

    public b27 i(int i) {
        this.b.d = i;
        return this;
    }

    public b27 j(float f) {
        if (f > 0.0f && f <= 1.0f) {
            this.b.n = f;
            return this;
        }
        throw new IllegalArgumentException("Thumbnail scale must be between (0.0, 1.0]");
    }
}
