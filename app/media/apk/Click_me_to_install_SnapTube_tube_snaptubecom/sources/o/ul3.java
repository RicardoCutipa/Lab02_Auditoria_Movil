package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.util.ProductionEnv;
/* loaded from: classes4.dex */
public abstract /* synthetic */ class ul3 {
    public static View a(Context context, int i, ViewGroup viewGroup) {
        View view;
        if (i != 0 && context != null) {
            Object systemService = context.getSystemService("InflatePool");
            if (systemService instanceof vl3) {
                vl3 vl3Var = (vl3) systemService;
                view = vl3Var.a(i);
                vl3Var.b(context, i, view, viewGroup);
            } else {
                view = null;
            }
            if (view == null) {
                long currentTimeMillis = System.currentTimeMillis();
                LayoutInflater from = LayoutInflater.from(context);
                View inflate = from.inflate(i, viewGroup, false);
                ProductionEnv.d("InflatePool", "get view from " + from.getClass().getName() + ", res: " + bk6.c(context, i) + ", duration: " + (System.currentTimeMillis() - currentTimeMillis));
                view = inflate;
            }
            ee1.f(view, i);
            return view;
        }
        throw new IllegalArgumentException("InflatePool: inflate error resId:" + i + ", context:" + context);
    }

    public static View b(LayoutInflater layoutInflater, Context context, int i, ViewGroup viewGroup) {
        View view;
        if (i != 0 && context != null) {
            Object systemService = context.getSystemService("InflatePool");
            if (systemService instanceof vl3) {
                vl3 vl3Var = (vl3) systemService;
                view = vl3Var.a(i);
                vl3Var.b(context, i, view, viewGroup);
            } else {
                view = null;
            }
            if (view == null) {
                long currentTimeMillis = System.currentTimeMillis();
                View inflate = layoutInflater.inflate(i, viewGroup, false);
                ProductionEnv.d("InflatePool", "get view from " + layoutInflater.getClass().getName() + ", res: " + bk6.c(context, i) + ", duration: " + (System.currentTimeMillis() - currentTimeMillis));
                return inflate;
            }
            return view;
        }
        throw new IllegalArgumentException("InflatePool: inflate error resId:" + i + ", context:" + context);
    }
}
