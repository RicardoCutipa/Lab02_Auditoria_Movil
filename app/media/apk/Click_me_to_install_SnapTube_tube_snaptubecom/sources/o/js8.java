package o;

import android.view.MotionEvent;
import android.view.View;
/* loaded from: classes4.dex */
public abstract class js8 {
    public static final void b(final View view, final float f, final long j) {
        cr3.f(view, "<this>");
        view.setOnTouchListener(new View.OnTouchListener() { // from class: o.is8
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view2, MotionEvent motionEvent) {
                boolean c;
                c = js8.c(view, f, j, view2, motionEvent);
                return c;
            }
        });
    }

    public static final boolean c(View view, float f, long j, View view2, MotionEvent motionEvent) {
        cr3.f(view, "$this_addClickScale");
        int action = motionEvent.getAction();
        if (action != 0) {
            if (action == 1 || action == 3) {
                view.animate().scaleX(1.0f).scaleY(1.0f).setDuration(j).start();
            }
        } else {
            view.animate().scaleX(f).scaleY(f).setDuration(j).start();
        }
        return view.onTouchEvent(motionEvent);
    }
}
