package o;

import android.content.Context;
import android.view.View;
import com.snaptube.premium.minibar.FloatBarView;
import com.snaptube.premium.minibar.MinibarViewController;
import com.snaptube.premium.views.CircularProgressBar;
/* loaded from: classes4.dex */
public abstract class tc3 {
    public MinibarViewController a;

    public abstract void a(Context context);

    public final void b(boolean z) {
        this.a = new MinibarViewController(e(), null, z);
    }

    public abstract void c();

    public abstract View d();

    public abstract FloatBarView e();

    public void f() {
        FloatBarView e = e();
        if (e != null) {
            e.setVisibility(4);
        }
    }

    public boolean g() {
        CircularProgressBar processView;
        FloatBarView e = e();
        if (e == null || (processView = e.getProcessView()) == null || !processView.getIndeterminateMode()) {
            return false;
        }
        return true;
    }

    public abstract boolean h();

    public void i() {
        MinibarViewController minibarViewController = this.a;
        if (minibarViewController != null) {
            minibarViewController.k();
        }
        this.a = null;
    }

    public abstract void j(float f);

    public abstract void k();
}
