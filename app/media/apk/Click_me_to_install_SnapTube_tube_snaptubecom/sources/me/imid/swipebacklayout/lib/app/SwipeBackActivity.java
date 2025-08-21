package me.imid.swipebacklayout.lib.app;

import android.os.Bundle;
import android.view.View;
import com.snaptube.base.BaseActivity;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
import o.cj8;
import o.nt7;
import o.ot7;
/* loaded from: classes5.dex */
public class SwipeBackActivity extends BaseActivity implements nt7 {
    public ot7 b;

    @Override // o.nt7
    public void e(boolean z) {
        y0().setEnableGesture(z);
    }

    @Override // androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public View findViewById(int i) {
        ot7 ot7Var;
        View findViewById = super.findViewById(i);
        if (findViewById == null && (ot7Var = this.b) != null) {
            return ot7Var.b(i);
        }
        return findViewById;
    }

    @Override // com.snaptube.base.BaseActivity, com.dywx.dyframework.base.DyAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        ot7 ot7Var = new ot7(this);
        this.b = ot7Var;
        ot7Var.d();
    }

    @Override // com.snaptube.base.BaseActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public void onPostCreate(Bundle bundle) {
        super.onPostCreate(bundle);
        this.b.e();
    }

    public SwipeBackLayout y0() {
        return this.b.c();
    }

    public void z0() {
        cj8.a(this);
        y0().y();
    }
}
