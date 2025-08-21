package com.snaptube.ui.scrollview;

import android.content.Context;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ScrollView;
import java.util.ArrayList;
import java.util.List;
import o.md5;
/* loaded from: classes4.dex */
public class ObservableScrollView extends ScrollView {
    public int a;
    public int b;
    public md5 c;
    public List d;
    public ScrollState e;
    public boolean f;
    public boolean g;
    public boolean h;
    public MotionEvent i;
    public ViewGroup j;

    /* loaded from: classes4.dex */
    public static class SavedState extends View.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;

        /* loaded from: classes4.dex */
        public class a implements Parcelable.Creator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        @Override // android.view.View.BaseSavedState, android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt();
            this.b = parcel.readInt();
        }
    }

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ ViewGroup a;
        public final /* synthetic */ MotionEvent b;

        public a(ViewGroup viewGroup, MotionEvent motionEvent) {
            this.a = viewGroup;
            this.b = motionEvent;
        }

        @Override // java.lang.Runnable
        public void run() {
            this.a.dispatchTouchEvent(this.b);
        }
    }

    public ObservableScrollView(Context context) {
        super(context);
    }

    public void a(md5 md5Var) {
        if (this.d == null) {
            this.d = new ArrayList();
        }
        this.d.add(md5Var);
    }

    public final void b() {
        md5 md5Var = this.c;
        if (md5Var != null) {
            md5Var.c();
        }
        if (this.d != null) {
            for (int i = 0; i < this.d.size(); i++) {
                ((md5) this.d.get(i)).c();
            }
        }
    }

    public final void c(int i, boolean z, boolean z2) {
        md5 md5Var = this.c;
        if (md5Var != null) {
            md5Var.b(i, z, z2);
        }
        if (this.d != null) {
            for (int i2 = 0; i2 < this.d.size(); i2++) {
                ((md5) this.d.get(i2)).b(i, z, z2);
            }
        }
    }

    public final void d(ScrollState scrollState) {
        md5 md5Var = this.c;
        if (md5Var != null) {
            md5Var.a(scrollState);
        }
        if (this.d != null) {
            for (int i = 0; i < this.d.size(); i++) {
                ((md5) this.d.get(i)).a(scrollState);
            }
        }
    }

    public final boolean e() {
        if (this.c == null && this.d == null) {
            return true;
        }
        return false;
    }

    public void f(md5 md5Var) {
        List list = this.d;
        if (list != null) {
            list.remove(md5Var);
        }
    }

    public int getCurrentScrollY() {
        return this.b;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup
    public boolean onInterceptTouchEvent(MotionEvent motionEvent) {
        if (e()) {
            return super.onInterceptTouchEvent(motionEvent);
        }
        if (motionEvent.getActionMasked() == 0) {
            this.g = true;
            this.f = true;
            b();
        }
        return super.onInterceptTouchEvent(motionEvent);
    }

    @Override // android.widget.ScrollView, android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        SavedState savedState = (SavedState) parcelable;
        this.a = savedState.a;
        this.b = savedState.b;
        super.onRestoreInstanceState(savedState.getSuperState());
    }

    @Override // android.widget.ScrollView, android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.a = this.a;
        savedState.b = this.b;
        return savedState;
    }

    @Override // android.view.View
    public void onScrollChanged(int i, int i2, int i3, int i4) {
        super.onScrollChanged(i, i2, i3, i4);
        if (e()) {
            return;
        }
        this.b = i2;
        c(i2, this.f, this.g);
        if (this.f) {
            this.f = false;
        }
        int i5 = this.a;
        if (i5 < i2) {
            this.e = ScrollState.UP;
        } else if (i2 < i5) {
            this.e = ScrollState.DOWN;
        }
        this.a = i2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x0017, code lost:
        if (r0 != 3) goto L12;
     */
    @Override // android.widget.ScrollView, android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public boolean onTouchEvent(android.view.MotionEvent r9) {
        /*
            r8 = this;
            boolean r0 = r8.e()
            if (r0 == 0) goto Lb
            boolean r9 = super.onTouchEvent(r9)
            return r9
        Lb:
            int r0 = r9.getActionMasked()
            r1 = 1
            r2 = 0
            if (r0 == r1) goto L8f
            r3 = 2
            if (r0 == r3) goto L1b
            r1 = 3
            if (r0 == r1) goto L8f
            goto L98
        L1b:
            android.view.MotionEvent r0 = r8.i
            if (r0 != 0) goto L21
            r8.i = r9
        L21:
            float r0 = r9.getY()
            android.view.MotionEvent r3 = r8.i
            float r3 = r3.getY()
            float r0 = r0 - r3
            android.view.MotionEvent r3 = android.view.MotionEvent.obtainNoHistory(r9)
            r8.i = r3
            int r3 = r8.getCurrentScrollY()
            float r3 = (float) r3
            float r3 = r3 - r0
            r0 = 0
            int r3 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r3 > 0) goto L98
            boolean r3 = r8.h
            if (r3 == 0) goto L42
            return r2
        L42:
            android.view.ViewGroup r3 = r8.j
            if (r3 != 0) goto L4c
            android.view.ViewParent r3 = r8.getParent()
            android.view.ViewGroup r3 = (android.view.ViewGroup) r3
        L4c:
            r4 = 0
            r5 = r8
        L4e:
            if (r5 == 0) goto L6f
            if (r5 == r3) goto L6f
            int r6 = r5.getLeft()
            int r7 = r5.getScrollX()
            int r6 = r6 - r7
            float r6 = (float) r6
            float r0 = r0 + r6
            int r6 = r5.getTop()
            int r7 = r5.getScrollY()
            int r6 = r6 - r7
            float r6 = (float) r6
            float r4 = r4 + r6
            android.view.ViewParent r5 = r5.getParent()
            android.view.View r5 = (android.view.View) r5
            goto L4e
        L6f:
            android.view.MotionEvent r5 = android.view.MotionEvent.obtainNoHistory(r9)
            r5.offsetLocation(r0, r4)
            boolean r0 = r3.onInterceptTouchEvent(r5)
            if (r0 == 0) goto L8a
            r8.h = r1
            r5.setAction(r2)
            com.snaptube.ui.scrollview.ObservableScrollView$a r9 = new com.snaptube.ui.scrollview.ObservableScrollView$a
            r9.<init>(r3, r5)
            r8.post(r9)
            return r2
        L8a:
            boolean r9 = super.onTouchEvent(r9)
            return r9
        L8f:
            r8.h = r2
            r8.g = r2
            com.snaptube.ui.scrollview.ScrollState r0 = r8.e
            r8.d(r0)
        L98:
            boolean r9 = super.onTouchEvent(r9)
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.ui.scrollview.ObservableScrollView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    public void setScrollViewCallbacks(md5 md5Var) {
        this.c = md5Var;
    }

    public void setTouchInterceptionViewGroup(ViewGroup viewGroup) {
        this.j = viewGroup;
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public ObservableScrollView(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
