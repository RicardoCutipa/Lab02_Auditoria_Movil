package com.snaptube.util;

import android.animation.Animator;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.view.View;
import android.widget.ImageView;
import o.cr3;
import o.ig1;
import o.j24;
import o.jg1;
import o.ln;
/* loaded from: classes4.dex */
public abstract class ViewExtKt {
    public static final Bitmap a(View view) {
        cr3.f(view, "<this>");
        Bitmap createBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.RGB_565);
        cr3.e(createBitmap, "createBitmap(\n        wi…tmap.Config.RGB_565\n    )");
        view.draw(new Canvas(createBitmap));
        return createBitmap;
    }

    public static final void b(View view) {
        cr3.f(view, "<this>");
        view.setVisibility(8);
    }

    public static final void c(View view) {
        cr3.f(view, "<this>");
        view.setVisibility(4);
    }

    public static final boolean d(View view) {
        cr3.f(view, "<this>");
        Rect rect = new Rect();
        if (view.isShown() && view.getGlobalVisibleRect(rect) && rect.width() >= view.getMeasuredWidth() && rect.height() >= view.getMeasuredHeight()) {
            return true;
        }
        return false;
    }

    public static final void e(ImageView imageView, int i) {
        cr3.f(imageView, "<this>");
        imageView.setImageDrawable(ln.b(imageView.getContext(), i));
    }

    public static final void f(final Animator animator, j24 j24Var) {
        cr3.f(animator, "<this>");
        cr3.f(j24Var, "lifecycleOwner");
        animator.start();
        j24Var.getLifecycle().a(new jg1() { // from class: com.snaptube.util.ViewExtKt$startLifecycleSafeAnimator$1
            @Override // o.jg1
            public /* synthetic */ void F(j24 j24Var2) {
                ig1.c(this, j24Var2);
            }

            @Override // o.jg1
            public /* synthetic */ void M(j24 j24Var2) {
                ig1.d(this, j24Var2);
            }

            @Override // o.jg1
            public void onDestroy(j24 j24Var2) {
                cr3.f(j24Var2, "owner");
                animator.cancel();
            }

            @Override // o.jg1
            public /* synthetic */ void onStart(j24 j24Var2) {
                ig1.e(this, j24Var2);
            }

            @Override // o.jg1
            public /* synthetic */ void onStop(j24 j24Var2) {
                ig1.f(this, j24Var2);
            }

            @Override // o.jg1
            public /* synthetic */ void u(j24 j24Var2) {
                ig1.a(this, j24Var2);
            }
        });
    }

    public static final void g(View view, boolean z) {
        int i;
        cr3.f(view, "<this>");
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }
}
