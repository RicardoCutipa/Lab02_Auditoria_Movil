package com.mopub.mraid;

import android.content.Context;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import o.h7;
/* loaded from: classes3.dex */
public class AdAlertGestureListener extends GestureDetector.SimpleOnGestureListener {
    public final AdReport a;
    public float b;
    public float c;
    public boolean d;
    public boolean e;
    public h7 f;
    public int g;
    public float h;
    public ZigZagState i = ZigZagState.UNSET;
    public View j;
    public boolean k;

    /* loaded from: classes3.dex */
    public enum ZigZagState {
        UNSET,
        GOING_RIGHT,
        GOING_LEFT,
        FINISHED,
        FAILED
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[ZigZagState.values().length];
            a = iArr;
            try {
                iArr[ZigZagState.UNSET.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[ZigZagState.GOING_RIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[ZigZagState.GOING_LEFT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[ZigZagState.FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public AdAlertGestureListener(View view, AdReport adReport) {
        this.b = 100.0f;
        if (view != null && view.getWidth() > 0) {
            this.b = Math.min(100.0f, view.getWidth() / 3.0f);
        }
        this.k = false;
        this.j = view;
        this.a = adReport;
    }

    public void a() {
        Context context = this.j.getContext();
        if (this.i == ZigZagState.FINISHED && context != null) {
            h7 h7Var = new h7(context, this.j, this.a);
            this.f = h7Var;
            h7Var.e();
        }
        h();
    }

    public final void b() {
        int i = this.g + 1;
        this.g = i;
        if (i >= 4) {
            this.i = ZigZagState.FINISHED;
        }
    }

    public boolean c() {
        return this.k;
    }

    public final boolean d(float f) {
        if (f < this.c) {
            return true;
        }
        return false;
    }

    public final boolean e(float f) {
        if (f > this.c) {
            return true;
        }
        return false;
    }

    public final boolean f(MotionEvent motionEvent, MotionEvent motionEvent2) {
        if (motionEvent == null || motionEvent2 == null) {
            return false;
        }
        if (Math.abs(motionEvent2.getY() - motionEvent.getY()) <= 100.0f) {
            return false;
        }
        return true;
    }

    public final boolean g(float f) {
        if (this.d) {
            return true;
        }
        if (f > this.h - this.b) {
            return false;
        }
        this.e = false;
        this.d = true;
        b();
        return true;
    }

    public void h() {
        this.g = 0;
        this.i = ZigZagState.UNSET;
    }

    public final boolean i(float f) {
        if (this.e) {
            return true;
        }
        if (f < this.h + this.b) {
            return false;
        }
        this.d = false;
        this.e = true;
        return true;
    }

    public final void j(float f) {
        if (f > this.h) {
            this.i = ZigZagState.GOING_RIGHT;
        }
    }

    public final void k(float f) {
        if (g(f) && e(f)) {
            this.i = ZigZagState.GOING_RIGHT;
            this.h = f;
        }
    }

    public final void l(float f) {
        if (i(f) && d(f)) {
            this.i = ZigZagState.GOING_LEFT;
            this.h = f;
        }
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onScroll(MotionEvent motionEvent, MotionEvent motionEvent2, float f, float f2) {
        if (this.i == ZigZagState.FINISHED) {
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
        if (f(motionEvent, motionEvent2)) {
            this.i = ZigZagState.FAILED;
            return super.onScroll(motionEvent, motionEvent2, f, f2);
        }
        int i = a.a[this.i.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    k(motionEvent2.getX());
                }
            } else {
                l(motionEvent2.getX());
            }
        } else {
            this.h = motionEvent.getX();
            j(motionEvent2.getX());
        }
        this.c = motionEvent2.getX();
        return super.onScroll(motionEvent, motionEvent2, f, f2);
    }

    @Override // android.view.GestureDetector.SimpleOnGestureListener, android.view.GestureDetector.OnGestureListener
    public boolean onSingleTapUp(MotionEvent motionEvent) {
        this.k = true;
        return super.onSingleTapUp(motionEvent);
    }
}
