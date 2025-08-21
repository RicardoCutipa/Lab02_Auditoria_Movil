package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
/* loaded from: classes4.dex */
public abstract class b14 {
    public static final View a(LayoutInflater layoutInflater, int i, ViewGroup viewGroup, boolean z, boolean z2) {
        cr3.f(layoutInflater, "<this>");
        if (z2) {
            Context context = layoutInflater.getContext();
            cr3.e(context, "context");
            View inflate = layoutInflater.cloneInContext(y41.b(context, 0, 1, null)).inflate(i, viewGroup, false);
            cr3.e(inflate, "{\n    val ctw = context.…esource, root, false)\n  }");
            return inflate;
        }
        View inflate2 = layoutInflater.inflate(i, viewGroup, false);
        cr3.e(inflate2, "{\n    inflate(resource, root, false)\n  }");
        return inflate2;
    }
}
