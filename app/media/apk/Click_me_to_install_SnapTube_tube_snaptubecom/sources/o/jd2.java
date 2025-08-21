package o;

import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.VelocityTracker;
import android.view.ViewConfiguration;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;
/* loaded from: classes.dex */
public final class jd2 {
    public final ViewPager2 a;
    public final androidx.viewpager2.widget.d b;
    public final RecyclerView c;
    public VelocityTracker d;
    public int e;
    public float f;
    public int g;
    public long h;

    public jd2(ViewPager2 viewPager2, androidx.viewpager2.widget.d dVar, RecyclerView recyclerView) {
        this.a = viewPager2;
        this.b = dVar;
        this.c = recyclerView;
    }

    public final void a(long j, int i, float f, float f2) {
        MotionEvent obtain = MotionEvent.obtain(this.h, j, i, f, f2, 0);
        this.d.addMovement(obtain);
        obtain.recycle();
    }

    public boolean b() {
        if (this.b.h()) {
            return false;
        }
        this.g = 0;
        this.f = 0;
        this.h = SystemClock.uptimeMillis();
        c();
        this.b.r();
        if (!this.b.n()) {
            this.c.stopScroll();
        }
        a(this.h, 0, 0.0f, 0.0f);
        return true;
    }

    public final void c() {
        VelocityTracker velocityTracker = this.d;
        if (velocityTracker == null) {
            this.d = VelocityTracker.obtain();
            this.e = ViewConfiguration.get(this.a.getContext()).getScaledMaximumFlingVelocity();
            return;
        }
        velocityTracker.clear();
    }

    public boolean d() {
        if (!this.b.i()) {
            return false;
        }
        this.b.t();
        VelocityTracker velocityTracker = this.d;
        velocityTracker.computeCurrentVelocity(1000, this.e);
        if (!this.c.fling((int) velocityTracker.getXVelocity(), (int) velocityTracker.getYVelocity())) {
            this.a.o();
            return true;
        }
        return true;
    }

    public boolean e(float f) {
        boolean z;
        int i;
        float f2;
        float f3;
        int i2 = 0;
        if (!this.b.i()) {
            return false;
        }
        float f4 = this.f - f;
        this.f = f4;
        int round = Math.round(f4 - this.g);
        this.g += round;
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.a.getOrientation() == 0) {
            z = true;
        } else {
            z = false;
        }
        if (z) {
            i = round;
        } else {
            i = 0;
        }
        if (!z) {
            i2 = round;
        }
        if (z) {
            f2 = this.f;
        } else {
            f2 = 0.0f;
        }
        if (z) {
            f3 = 0.0f;
        } else {
            f3 = this.f;
        }
        this.c.scrollBy(i, i2);
        a(uptimeMillis, 2, f2, f3);
        return true;
    }

    public boolean f() {
        return this.b.i();
    }
}
