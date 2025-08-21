package o;

import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes3.dex */
public class e14 {
    public RecyclerView.LayoutManager a;

    public e14(w04 w04Var, RecyclerView.LayoutManager layoutManager) {
        if (layoutManager instanceof tb3) {
            ((tb3) layoutManager).k(w04Var);
        } else {
            ProductionEnv.throwExceptForDebugging(new IllegalStateException("layoutManager should be ILayoutDetector for exposure use"));
        }
        this.a = layoutManager;
    }

    public RecyclerView.LayoutManager a() {
        return this.a;
    }
}
