package o;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.databinding.DataBinderMapperImpl;
import androidx.databinding.ViewDataBinding;
/* loaded from: classes.dex */
public abstract class ec1 {
    public static cc1 a = new DataBinderMapperImpl();

    public static ViewDataBinding a(dc1 dc1Var, View view, int i) {
        return a.b(dc1Var, view, i);
    }

    public static ViewDataBinding b(dc1 dc1Var, View[] viewArr, int i) {
        return a.c(dc1Var, viewArr, i);
    }

    public static ViewDataBinding c(dc1 dc1Var, ViewGroup viewGroup, int i, int i2) {
        int childCount = viewGroup.getChildCount();
        int i3 = childCount - i;
        if (i3 == 1) {
            return a(dc1Var, viewGroup.getChildAt(childCount - 1), i2);
        }
        View[] viewArr = new View[i3];
        for (int i4 = 0; i4 < i3; i4++) {
            viewArr[i4] = viewGroup.getChildAt(i4 + i);
        }
        return b(dc1Var, viewArr, i2);
    }

    public static dc1 d() {
        return null;
    }

    public static ViewDataBinding e(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z) {
        return f(layoutInflater, i, viewGroup, z, null);
    }

    public static ViewDataBinding f(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, dc1 dc1Var) {
        boolean z2;
        int i2 = 0;
        if (viewGroup != null && z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2) {
            i2 = viewGroup.getChildCount();
        }
        View inflate = layoutInflater.inflate(i, viewGroup, z);
        if (z2) {
            return c(dc1Var, viewGroup, i2, i);
        }
        return a(dc1Var, inflate, i);
    }

    public static ViewDataBinding g(Activity activity, int i) {
        return h(activity, i, null);
    }

    public static ViewDataBinding h(Activity activity, int i, dc1 dc1Var) {
        activity.setContentView(i);
        return c(dc1Var, (ViewGroup) activity.getWindow().getDecorView().findViewById(16908290), 0, i);
    }
}
