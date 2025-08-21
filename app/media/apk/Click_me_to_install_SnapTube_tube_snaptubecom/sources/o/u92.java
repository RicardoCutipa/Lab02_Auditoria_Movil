package o;

import android.app.Activity;
import android.graphics.Rect;
import androidx.window.extensions.layout.FoldingFeature;
import androidx.window.extensions.layout.WindowLayoutInfo;
import java.util.ArrayList;
import java.util.List;
import o.n13;
import o.wo2;
/* loaded from: classes.dex */
public final class u92 {
    public static final u92 a = new u92();

    public final wo2 a(Activity activity, FoldingFeature foldingFeature) {
        n13.b a2;
        wo2.b bVar;
        cr3.f(activity, "activity");
        cr3.f(foldingFeature, "oemFeature");
        int type = foldingFeature.getType();
        if (type != 1) {
            if (type != 2) {
                return null;
            }
            a2 = n13.b.b.b();
        } else {
            a2 = n13.b.b.a();
        }
        int state = foldingFeature.getState();
        if (state != 1) {
            if (state != 2) {
                return null;
            }
            bVar = wo2.b.d;
        } else {
            bVar = wo2.b.c;
        }
        Rect bounds = foldingFeature.getBounds();
        cr3.e(bounds, "oemFeature.bounds");
        if (!c(activity, new mc0(bounds))) {
            return null;
        }
        Rect bounds2 = foldingFeature.getBounds();
        cr3.e(bounds2, "oemFeature.bounds");
        return new n13(new mc0(bounds2), a2, bVar);
    }

    public final v39 b(Activity activity, WindowLayoutInfo windowLayoutInfo) {
        wo2 wo2Var;
        cr3.f(activity, "activity");
        cr3.f(windowLayoutInfo, "info");
        List<FoldingFeature> displayFeatures = windowLayoutInfo.getDisplayFeatures();
        cr3.e(displayFeatures, "info.displayFeatures");
        ArrayList arrayList = new ArrayList();
        for (FoldingFeature foldingFeature : displayFeatures) {
            if (foldingFeature instanceof FoldingFeature) {
                u92 u92Var = a;
                cr3.e(foldingFeature, "feature");
                wo2Var = u92Var.a(activity, foldingFeature);
            } else {
                wo2Var = null;
            }
            if (wo2Var != null) {
                arrayList.add(wo2Var);
            }
        }
        return new v39(arrayList);
    }

    public final boolean c(Activity activity, mc0 mc0Var) {
        Rect a2 = a49.a.a(activity).a();
        if (mc0Var.e()) {
            return false;
        }
        if (mc0Var.d() != a2.width() && mc0Var.a() != a2.height()) {
            return false;
        }
        if (mc0Var.d() < a2.width() && mc0Var.a() < a2.height()) {
            return false;
        }
        if (mc0Var.d() == a2.width() && mc0Var.a() == a2.height()) {
            return false;
        }
        return true;
    }
}
