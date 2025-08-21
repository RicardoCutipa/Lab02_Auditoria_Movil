package m;

import android.graphics.Rect;
import android.transition.Transition;
import android.transition.TransitionSet;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import java.util.List;
import l.e;
/* compiled from: FragmentTransitionImpl.java */
/* loaded from: classes.dex */
public abstract class t {
    public static void f(d.b bVar, View view) {
        if (view.getVisibility() == 0) {
            int i6 = l.e.f2206a;
            String k6 = e.c.k(view);
            if (k6 != null) {
                bVar.put(k6, view);
            }
            if (view instanceof ViewGroup) {
                ViewGroup viewGroup = (ViewGroup) view;
                int childCount = viewGroup.getChildCount();
                for (int i7 = 0; i7 < childCount; i7++) {
                    f(bVar, viewGroup.getChildAt(i7));
                }
            }
        }
    }

    public static void g(View view, Rect rect) {
        int[] iArr = new int[2];
        view.getLocationOnScreen(iArr);
        int i6 = iArr[0];
        rect.set(i6, iArr[1], view.getWidth() + i6, view.getHeight() + iArr[1]);
    }

    public static boolean h(List list) {
        if (list != null && !list.isEmpty()) {
            return false;
        }
        return true;
    }

    public abstract void a(Object obj, View view);

    public abstract void b(Object obj, ArrayList<View> arrayList);

    public abstract void c(ViewGroup viewGroup, Object obj);

    public abstract boolean d(Object obj);

    public abstract Transition e(Object obj);

    public abstract TransitionSet i(Object obj, Object obj2, Object obj3);

    public abstract void j(Object obj, View view);

    public abstract void k(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract void l(Object obj, View view, ArrayList<View> arrayList);

    public abstract void m(Object obj, Object obj2, ArrayList<View> arrayList, Object obj3, ArrayList<View> arrayList2, Object obj4, ArrayList<View> arrayList3);

    public abstract void n(Object obj, ArrayList<View> arrayList, ArrayList<View> arrayList2);

    public abstract TransitionSet o(Object obj);
}
