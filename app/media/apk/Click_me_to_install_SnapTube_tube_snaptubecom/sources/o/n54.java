package o;

import android.graphics.Color;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public class n54 {
    public String a = n54.class.getSimpleName();
    public View b;
    public RelativeLayout c;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            n54.this.e();
        }
    }

    public RelativeLayout b() {
        if (this.c == null) {
            RelativeLayout relativeLayout = new RelativeLayout(this.b.getContext());
            this.c = relativeLayout;
            relativeLayout.setGravity(17);
            this.c.setBackgroundColor(Color.argb(77, 0, 0, 0));
            this.c.setClickable(true);
            this.c.addView(new ProgressBar(this.b.getContext()));
        }
        return this.c;
    }

    public ViewGroup c() {
        View view = this.b;
        if (view == null) {
            ProductionEnv.w(this.a, "assistView should be set first");
            return null;
        }
        return (ViewGroup) view.getRootView();
    }

    public void d() {
        RelativeLayout relativeLayout = this.c;
        if (relativeLayout != null) {
            relativeLayout.post(new a());
        }
    }

    public final void e() {
        RelativeLayout relativeLayout = this.c;
        if (relativeLayout != null && relativeLayout.getParent() != null) {
            ((ViewGroup) this.c.getParent()).removeView(this.c);
            this.c = null;
        }
    }

    public void f(View view) {
        this.b = view;
    }

    public void g() {
        if (c() != null) {
            e();
            c().addView(b(), new ViewGroup.LayoutParams(-1, -1));
        }
    }
}
