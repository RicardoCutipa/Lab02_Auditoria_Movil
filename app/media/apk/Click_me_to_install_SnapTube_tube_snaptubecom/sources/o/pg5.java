package o;

import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.log.LaunchLogger;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public final class pg5 implements ViewTreeObserver.OnGlobalLayoutListener, View.OnAttachStateChangeListener {
    public static final a c = new a(null);
    public final RecyclerView a;
    public final String b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final void a(RecyclerView recyclerView, String str) {
            cr3.f(recyclerView, "recyclerView");
            cr3.f(str, "phase");
            PhoenixApplication.E.K(str);
            pg5 pg5Var = new pg5(recyclerView, str, null);
            recyclerView.addOnAttachStateChangeListener(pg5Var);
            recyclerView.getViewTreeObserver().addOnGlobalLayoutListener(pg5Var);
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public /* synthetic */ pg5(RecyclerView recyclerView, String str, nf1 nf1Var) {
        this(recyclerView, str);
    }

    public static final void b(RecyclerView recyclerView, String str) {
        c.a(recyclerView, str);
    }

    public final void a() {
        if (this.a.getViewTreeObserver().isAlive()) {
            this.a.getViewTreeObserver().removeOnGlobalLayoutListener(this);
        }
        this.a.removeOnAttachStateChangeListener(this);
    }

    @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
    public void onGlobalLayout() {
        String str = this.b;
        int childCount = this.a.getChildCount();
        ProductionEnv.debugLog("OneRenderingObserver", "phase: " + str + ", onGlobalLayout " + childCount);
        if (this.a.getChildCount() <= 0) {
            return;
        }
        LaunchLogger launchLogger = PhoenixApplication.E;
        launchLogger.j(this.b);
        launchLogger.C(this.b);
        a();
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        cr3.f(view, "v");
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        cr3.f(view, "v");
        a();
    }

    public pg5(RecyclerView recyclerView, String str) {
        this.a = recyclerView;
        this.b = str;
    }
}
