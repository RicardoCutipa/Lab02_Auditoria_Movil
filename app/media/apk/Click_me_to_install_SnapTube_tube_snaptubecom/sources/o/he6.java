package o;

import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import java.lang.ref.WeakReference;
/* loaded from: classes3.dex */
public class he6 implements jf3 {
    public static final String d = "he6";
    public final WeakReference a;
    public final WeakReference b;
    public final WeakReference c;

    public he6(RecyclerView recyclerView, za3 za3Var, RxFragment rxFragment) {
        this.a = new WeakReference(recyclerView);
        this.c = new WeakReference(za3Var);
        this.b = new WeakReference(rxFragment);
    }

    public static float a() {
        int i = 1;
        int i2 = GlobalConfig.getAppContext().getSharedPreferences(GlobalConfig.PREF_CONTENT_CONFIG, 0).getInt("key.feed_trigger_preload_percent", 1);
        if (i2 >= 1 && i2 <= 100) {
            i = i2;
        }
        return i / 100.0f;
    }

    public void b(RecyclerView.a0 a0Var, float f) {
        if (a0Var instanceof jf3) {
            ((jf3) a0Var).q();
        }
        if (!(a0Var instanceof uh3)) {
            return;
        }
        uh3 uh3Var = (uh3) a0Var;
        String str = d;
        ProductionEnv.debugLog(str, "onVisiblePercentageChanged: percentage=" + f);
        if (GlobalConfig.isListVideoPreloadEnabled()) {
            if (f >= a()) {
                uh3Var.i();
            } else {
                uh3Var.e();
            }
        }
        if (f >= 0.5f) {
            uh3Var.k();
        } else {
            uh3Var.w();
        }
        if (f <= 0.2f) {
            uh3Var.B();
        }
        if (f >= 1.0f) {
            uh3Var.I();
        }
        if (f <= 1.0E-4f) {
            uh3Var.K();
        }
    }

    @Override // o.jf3
    public void q() {
        RecyclerView recyclerView = (RecyclerView) this.a.get();
        if (recyclerView == null) {
            return;
        }
        RecyclerView.Adapter adapter = recyclerView.getAdapter();
        if (!(adapter instanceof iu4)) {
            return;
        }
        ((iu4) adapter).b0();
    }

    @Override // o.jf3
    public void z() {
    }
}
