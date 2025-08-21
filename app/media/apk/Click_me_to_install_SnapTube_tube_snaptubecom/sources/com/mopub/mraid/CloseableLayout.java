package com.mopub.mraid;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.StateListDrawable;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.widget.FrameLayout;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import o.nm1;
/* loaded from: classes3.dex */
public class CloseableLayout extends FrameLayout {
    public final int a;
    public b b;
    public final StateListDrawable c;
    public ClosePosition d;
    public final int e;
    public final int f;
    public final int g;
    public boolean h;
    public final Rect i;
    public final Rect j;
    public final Rect k;
    public final Rect l;
    public boolean m;
    public c n;

    /* loaded from: classes3.dex */
    public enum ClosePosition {
        TOP_LEFT(51),
        TOP_CENTER(49),
        TOP_RIGHT(53),
        CENTER(17),
        BOTTOM_LEFT(83),
        BOTTOM_CENTER(81),
        BOTTOM_RIGHT(85);
        
        private final int mGravity;

        ClosePosition(int i) {
            this.mGravity = i;
        }

        public int getGravity() {
            return this.mGravity;
        }
    }

    /* loaded from: classes3.dex */
    public interface b {
        void a();
    }

    /* loaded from: classes3.dex */
    public final class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            CloseableLayout.this.setClosePressed(false);
        }
    }

    public CloseableLayout(@NonNull Context context) {
        this(context, null, 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void setClosePressed(boolean z) {
        int[] iArr;
        if (z == e()) {
            return;
        }
        StateListDrawable stateListDrawable = this.c;
        if (z) {
            iArr = FrameLayout.SELECTED_STATE_SET;
        } else {
            iArr = FrameLayout.EMPTY_STATE_SET;
        }
        stateListDrawable.setState(iArr);
        invalidate(this.j);
    }

    public final void b(ClosePosition closePosition, int i, Rect rect, Rect rect2) {
        Gravity.apply(closePosition.getGravity(), i, i, rect, rect2);
    }

    public final void c(ClosePosition closePosition, Rect rect, Rect rect2) {
        b(closePosition, this.f, rect, rect2);
    }

    public void d(ClosePosition closePosition, Rect rect, Rect rect2) {
        b(closePosition, this.e, rect, rect2);
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        if (this.h) {
            this.h = false;
            this.i.set(0, 0, getWidth(), getHeight());
            d(this.d, this.i, this.j);
            this.l.set(this.j);
            Rect rect = this.l;
            int i = this.g;
            rect.inset(i, i);
            c(this.d, this.l, this.k);
            this.c.setBounds(this.k);
        }
        if (this.c.isVisible()) {
            this.c.draw(canvas);
        }
    }

    public boolean e() {
        if (this.c.getState() == FrameLayout.SELECTED_STATE_SET) {
            return true;
        }
        return false;
    }

    public boolean f() {
        return this.c.isVisible();
    }

    public final void g() {
        playSoundEffect(0);
        b bVar = this.b;
        if (bVar != null) {
            bVar.a();
        }
    }

    @VisibleForTesting
    public Rect getCloseBounds() {
        return this.j;
    }

    public boolean h(int i, int i2, int i3) {
        Rect rect = this.j;
        if (i >= rect.left - i3 && i2 >= rect.top - i3 && i < rect.right + i3 && i2 < rect.bottom + i3) {
            return true;
        }
        return false;
    }

    public boolean i() {
        if (!this.m && !this.c.isVisible()) {
            return false;
        }
        return true;
    }

    @Override // android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() != 0) {
            return false;
        }
        return h((int) motionEvent.getX(), (int) motionEvent.getY(), 0);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.h = true;
    }

    @Override // android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (h((int) motionEvent.getX(), (int) motionEvent.getY(), this.a) && i()) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action != 1) {
                    if (action == 3) {
                        setClosePressed(false);
                    }
                } else if (e()) {
                    if (this.n == null) {
                        this.n = new c();
                    }
                    postDelayed(this.n, ViewConfiguration.getPressedStateDuration());
                    g();
                }
            } else {
                setClosePressed(true);
            }
            return true;
        }
        setClosePressed(false);
        super.onTouchEvent(motionEvent);
        return false;
    }

    public void setCloseAlwaysInteractable(boolean z) {
        this.m = z;
    }

    @VisibleForTesting
    public void setCloseBoundChanged(boolean z) {
        this.h = z;
    }

    @VisibleForTesting
    public void setCloseBounds(Rect rect) {
        this.j.set(rect);
    }

    public void setClosePosition(ClosePosition closePosition) {
        if (closePosition == null) {
            return;
        }
        this.d = closePosition;
        this.h = true;
        invalidate();
    }

    public void setCloseVisible(boolean z) {
        if (this.c.setVisible(z, false)) {
            invalidate(this.j);
        }
    }

    public void setOnCloseListener(@Nullable b bVar) {
        this.b = bVar;
    }

    public CloseableLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public CloseableLayout(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        this.i = new Rect();
        this.j = new Rect();
        this.k = new Rect();
        this.l = new Rect();
        StateListDrawable stateListDrawable = new StateListDrawable();
        this.c = stateListDrawable;
        this.d = ClosePosition.TOP_RIGHT;
        stateListDrawable.addState(FrameLayout.SELECTED_STATE_SET, Drawables.INTERSTITIAL_CLOSE_BUTTON_PRESSED.createDrawable(context));
        int[] iArr = FrameLayout.EMPTY_STATE_SET;
        stateListDrawable.addState(iArr, Drawables.INTERSTITIAL_CLOSE_BUTTON_NORMAL.createDrawable(context));
        stateListDrawable.setState(iArr);
        stateListDrawable.setCallback(this);
        this.a = ViewConfiguration.get(context).getScaledTouchSlop();
        this.e = nm1.b(50.0f, context);
        this.f = nm1.b(30.0f, context);
        this.g = nm1.b(8.0f, context);
        setWillNotDraw(false);
        this.m = true;
    }
}
