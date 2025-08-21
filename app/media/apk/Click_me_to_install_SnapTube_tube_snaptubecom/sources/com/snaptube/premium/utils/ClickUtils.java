package com.snaptube.premium.utils;

import android.view.MotionEvent;
import android.view.View;
import androidx.core.app.NotificationCompat;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.premium.utils.ClickUtils;
import kotlin.b;
import o.cr3;
import o.i14;
import o.tu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ClickUtils {
    public static final ClickUtils a = new ClickUtils();
    public static final i14 b = b.b(new tu2() { // from class: com.snaptube.premium.utils.ClickUtils$mOnUtilsTouchListener$2
        @Override // o.tu2
        @NotNull
        public final ClickUtils.a invoke() {
            return new ClickUtils.a();
        }
    });

    /* loaded from: classes4.dex */
    public static final class a implements View.OnTouchListener {
        public final void a(View view, boolean z) {
            int i;
            Float f;
            if (z) {
                i = -3;
            } else {
                i = -4;
            }
            Object tag = view.getTag(i);
            if (tag instanceof Float) {
                f = (Float) tag;
            } else {
                f = null;
            }
            if (f != null) {
                ViewKt.d(view).alpha(f.floatValue()).setDuration(100L).start();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final void b(View view, boolean z) {
            Float f;
            float f2;
            Object tag = view.getTag(-1);
            View view2 = null;
            if (tag instanceof Float) {
                f = (Float) tag;
            } else {
                f = null;
            }
            if (f != null) {
                float floatValue = f.floatValue();
                Object tag2 = view.getTag(-2);
                if (tag2 != null) {
                    if (tag2 instanceof View) {
                        view2 = tag2;
                    }
                    view2 = view2;
                }
                if (z) {
                    f2 = 1 + floatValue;
                } else {
                    f2 = 1.0f;
                }
                view.animate().cancel();
                ViewKt.d(view).scaleX(f2).scaleY(f2).setDuration(100L).start();
                if (view2 != null) {
                    view2.animate().cancel();
                    ViewKt.d(view2).scaleX(f2).scaleY(f2).setDuration(100L).start();
                }
            }
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            cr3.f(view, "v");
            cr3.f(motionEvent, NotificationCompat.CATEGORY_EVENT);
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    b(view, false);
                    a(view, false);
                }
            } else {
                b(view, true);
                a(view, true);
            }
            return false;
        }
    }

    public final void a(View view, float f) {
        if (view == null) {
            return;
        }
        view.setTag(-3, Float.valueOf(f));
        view.setTag(-4, Float.valueOf(view.getAlpha()));
        view.setClickable(true);
        view.setOnTouchListener(a.c());
    }

    public final void b(View view, float f) {
        if (view == null) {
            return;
        }
        view.setTag(-1, Float.valueOf(f));
        view.setClickable(true);
        view.setOnTouchListener(new a());
    }

    public final a c() {
        return (a) b.getValue();
    }
}
