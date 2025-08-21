package o;

import android.app.Activity;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.wandoujia.base.R$bool;
import me.imid.swipebacklayout.lib.R$layout;
import me.imid.swipebacklayout.lib.SwipeBackLayout;
/* loaded from: classes5.dex */
public class ot7 {
    public Activity a;
    public SwipeBackLayout b;

    /* loaded from: classes5.dex */
    public class a extends SwipeBackLayout.b {
        public a() {
        }

        @Override // me.imid.swipebacklayout.lib.SwipeBackLayout.b, me.imid.swipebacklayout.lib.SwipeBackLayout.c
        public void e(int i) {
            cj8.a(ot7.this.a);
        }
    }

    public ot7(Activity activity) {
        this.a = activity;
    }

    public View b(int i) {
        SwipeBackLayout swipeBackLayout = this.b;
        if (swipeBackLayout != null) {
            return swipeBackLayout.findViewById(i);
        }
        return null;
    }

    public SwipeBackLayout c() {
        return this.b;
    }

    public void d() {
        this.a.getWindow().setBackgroundDrawable(new ColorDrawable(0));
        this.a.getWindow().getDecorView().setBackgroundDrawable(null);
        SwipeBackLayout swipeBackLayout = (SwipeBackLayout) LayoutInflater.from(this.a).inflate(R$layout.swipeback_layout, (ViewGroup) null);
        this.b = swipeBackLayout;
        swipeBackLayout.s(new a());
        if (this.b.getResources().getBoolean(R$bool.is_right_to_left)) {
            this.b.setEdgeTrackingEnabled(2);
        } else {
            this.b.setEdgeTrackingEnabled(1);
        }
    }

    public void e() {
        this.b.t(this.a);
    }
}
