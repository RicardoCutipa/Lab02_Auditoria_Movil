package o;

import android.content.Context;
import android.graphics.Point;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.view.WindowManager;
import com.bumptech.glide.R$id;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes.dex */
public abstract class z91 implements ax7 {
    public static final int f = R$id.glide_custom_view_target_tag;
    public final a a;
    public final View b;
    public View.OnAttachStateChangeListener c;
    public boolean d;
    public boolean e;

    /* loaded from: classes.dex */
    public static final class a {
        public static Integer e;
        public final View a;
        public final List b = new ArrayList();
        public boolean c;
        public ViewTreeObserver$OnPreDrawListenerC0583a d;

        /* renamed from: o.z91$a$a  reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public static final class ViewTreeObserver$OnPreDrawListenerC0583a implements ViewTreeObserver.OnPreDrawListener {
            public final WeakReference a;

            public ViewTreeObserver$OnPreDrawListenerC0583a(a aVar) {
                this.a = new WeakReference(aVar);
            }

            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public boolean onPreDraw() {
                if (Log.isLoggable("CustomViewTarget", 2)) {
                    Log.v("CustomViewTarget", "OnGlobalLayoutListener called attachStateListener=" + this);
                }
                a aVar = (a) this.a.get();
                if (aVar != null) {
                    aVar.a();
                    return true;
                }
                return true;
            }
        }

        public a(View view) {
            this.a = view;
        }

        public static int c(Context context) {
            if (e == null) {
                Display defaultDisplay = ((WindowManager) w16.d((WindowManager) context.getSystemService("window"))).getDefaultDisplay();
                Point point = new Point();
                defaultDisplay.getSize(point);
                e = Integer.valueOf(Math.max(point.x, point.y));
            }
            return e.intValue();
        }

        public void a() {
            if (this.b.isEmpty()) {
                return;
            }
            int g = g();
            int f = f();
            if (!i(g, f)) {
                return;
            }
            j(g, f);
            b();
        }

        public void b() {
            ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
            if (viewTreeObserver.isAlive()) {
                viewTreeObserver.removeOnPreDrawListener(this.d);
            }
            this.d = null;
            this.b.clear();
        }

        public void d(sd7 sd7Var) {
            int g = g();
            int f = f();
            if (i(g, f)) {
                sd7Var.e(g, f);
                return;
            }
            if (!this.b.contains(sd7Var)) {
                this.b.add(sd7Var);
            }
            if (this.d == null) {
                ViewTreeObserver viewTreeObserver = this.a.getViewTreeObserver();
                ViewTreeObserver$OnPreDrawListenerC0583a viewTreeObserver$OnPreDrawListenerC0583a = new ViewTreeObserver$OnPreDrawListenerC0583a(this);
                this.d = viewTreeObserver$OnPreDrawListenerC0583a;
                viewTreeObserver.addOnPreDrawListener(viewTreeObserver$OnPreDrawListenerC0583a);
            }
        }

        public final int e(int i, int i2, int i3) {
            int i4 = i2 - i3;
            if (i4 > 0) {
                return i4;
            }
            if (this.c && this.a.isLayoutRequested()) {
                return 0;
            }
            int i5 = i - i3;
            if (i5 > 0) {
                return i5;
            }
            if (this.a.isLayoutRequested() || i2 != -2) {
                return 0;
            }
            if (Log.isLoggable("CustomViewTarget", 4)) {
                Log.i("CustomViewTarget", "Glide treats LayoutParams.WRAP_CONTENT as a request for an image the size of this device's screen dimensions. If you want to load the original image and are ok with the corresponding memory cost and OOMs (depending on the input size), use .override(Target.SIZE_ORIGINAL). Otherwise, use LayoutParams.MATCH_PARENT, set layout_width and layout_height to fixed dimension, or use .override() with fixed dimensions.");
            }
            return c(this.a.getContext());
        }

        public final int f() {
            int i;
            int paddingTop = this.a.getPaddingTop() + this.a.getPaddingBottom();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            if (layoutParams != null) {
                i = layoutParams.height;
            } else {
                i = 0;
            }
            return e(this.a.getHeight(), i, paddingTop);
        }

        public final int g() {
            int i;
            int paddingLeft = this.a.getPaddingLeft() + this.a.getPaddingRight();
            ViewGroup.LayoutParams layoutParams = this.a.getLayoutParams();
            if (layoutParams != null) {
                i = layoutParams.width;
            } else {
                i = 0;
            }
            return e(this.a.getWidth(), i, paddingLeft);
        }

        public final boolean h(int i) {
            if (i <= 0 && i != Integer.MIN_VALUE) {
                return false;
            }
            return true;
        }

        public final boolean i(int i, int i2) {
            if (h(i) && h(i2)) {
                return true;
            }
            return false;
        }

        public final void j(int i, int i2) {
            Iterator it2 = new ArrayList(this.b).iterator();
            while (it2.hasNext()) {
                ((sd7) it2.next()).e(i, i2);
            }
        }

        public void k(sd7 sd7Var) {
            this.b.remove(sd7Var);
        }
    }

    public z91(View view) {
        this.b = (View) w16.d(view);
        this.a = new a(view);
    }

    private Object a() {
        return this.b.getTag(f);
    }

    private void c() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener != null && !this.e) {
            this.b.addOnAttachStateChangeListener(onAttachStateChangeListener);
            this.e = true;
        }
    }

    private void d() {
        View.OnAttachStateChangeListener onAttachStateChangeListener = this.c;
        if (onAttachStateChangeListener != null && this.e) {
            this.b.removeOnAttachStateChangeListener(onAttachStateChangeListener);
            this.e = false;
        }
    }

    private void h(Object obj) {
        this.b.setTag(f, obj);
    }

    @Override // o.ax7
    public final ei6 b() {
        Object a2 = a();
        if (a2 != null) {
            if (a2 instanceof ei6) {
                return (ei6) a2;
            }
            throw new IllegalArgumentException("You must not pass non-R.id ids to setTag(id)");
        }
        return null;
    }

    @Override // o.ax7
    public final void e(sd7 sd7Var) {
        this.a.k(sd7Var);
    }

    public abstract void f(Drawable drawable);

    @Override // o.ax7
    public final void k(ei6 ei6Var) {
        h(ei6Var);
    }

    @Override // o.ax7
    public final void l(sd7 sd7Var) {
        this.a.d(sd7Var);
    }

    @Override // o.ax7
    public final void n(Drawable drawable) {
        c();
        g(drawable);
    }

    @Override // o.ax7
    public final void p(Drawable drawable) {
        this.a.b();
        f(drawable);
        if (!this.d) {
            d();
        }
    }

    public String toString() {
        return "Target for: " + this.b;
    }

    @Override // o.h24
    public void onDestroy() {
    }

    @Override // o.h24
    public void onStart() {
    }

    @Override // o.h24
    public void onStop() {
    }

    public void g(Drawable drawable) {
    }
}
