package com.google.android.material.badge;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.annotation.RestrictTo;
import androidx.core.view.ViewCompat;
import com.google.android.material.R$attr;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$plurals;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.R$styleable;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.ref.WeakReference;
import java.text.NumberFormat;
import o.hz7;
import o.nz7;
import o.t08;
import o.xi4;
/* loaded from: classes2.dex */
public class BadgeDrawable extends Drawable implements nz7.b {
    public static final int q = R$style.Widget_MaterialComponents_Badge;
    public static final int r = R$attr.badgeStyle;
    public final WeakReference a;
    public final MaterialShapeDrawable b;
    public final nz7 c;
    public final Rect d;
    public final float e;
    public final float f;
    public final float g;
    public final SavedState h;
    public float i;
    public float j;
    public int k;
    public float l;
    public float m;
    public float n;

    /* renamed from: o  reason: collision with root package name */
    public WeakReference f236o;
    public WeakReference p;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface BadgeGravity {
    }

    /* loaded from: classes2.dex */
    public class a implements Runnable {
        public final /* synthetic */ View a;
        public final /* synthetic */ FrameLayout b;

        public a(View view, FrameLayout frameLayout) {
            this.a = view;
            this.b = frameLayout;
        }

        @Override // java.lang.Runnable
        public void run() {
            BadgeDrawable.this.F(this.a, this.b);
        }
    }

    public BadgeDrawable(Context context) {
        this.a = new WeakReference(context);
        t08.c(context);
        Resources resources = context.getResources();
        this.d = new Rect();
        this.b = new MaterialShapeDrawable();
        this.e = resources.getDimensionPixelSize(R$dimen.mtrl_badge_radius);
        this.g = resources.getDimensionPixelSize(R$dimen.mtrl_badge_long_text_horizontal_padding);
        this.f = resources.getDimensionPixelSize(R$dimen.mtrl_badge_with_text_radius);
        nz7 nz7Var = new nz7(this);
        this.c = nz7Var;
        nz7Var.e().setTextAlign(Paint.Align.CENTER);
        this.h = new SavedState(context);
        A(R$style.TextAppearance_MaterialComponents_Badge);
    }

    private void A(int i) {
        Context context = (Context) this.a.get();
        if (context == null) {
            return;
        }
        z(new hz7(context, i));
    }

    public static void E(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        viewGroup.setClipChildren(false);
        viewGroup.setClipToPadding(false);
    }

    public static BadgeDrawable c(Context context) {
        return d(context, null, r, q);
    }

    public static BadgeDrawable d(Context context, AttributeSet attributeSet, int i, int i2) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.o(context, attributeSet, i, i2);
        return badgeDrawable;
    }

    public static BadgeDrawable e(Context context, SavedState savedState) {
        BadgeDrawable badgeDrawable = new BadgeDrawable(context);
        badgeDrawable.q(savedState);
        return badgeDrawable;
    }

    private void f(Canvas canvas) {
        Rect rect = new Rect();
        String g = g();
        this.c.e().getTextBounds(g, 0, g.length(), rect);
        canvas.drawText(g, this.i, this.j + (rect.height() / 2), this.c.e());
    }

    public static int p(Context context, TypedArray typedArray, int i) {
        return xi4.a(context, typedArray, i).getDefaultColor();
    }

    private void z(hz7 hz7Var) {
        Context context;
        if (this.c.d() == hz7Var || (context = (Context) this.a.get()) == null) {
            return;
        }
        this.c.h(hz7Var, context);
        G();
    }

    public void B(int i) {
        this.h.l = i;
        G();
    }

    public void C(boolean z) {
        setVisible(z, false);
        this.h.j = z;
        if (com.google.android.material.badge.a.a && i() != null && !z) {
            ((ViewGroup) i().getParent()).invalidate();
        }
    }

    public final void D(View view) {
        ViewGroup viewGroup = (ViewGroup) view.getParent();
        if (viewGroup == null || viewGroup.getId() != R$id.mtrl_anchor_parent) {
            WeakReference weakReference = this.p;
            if (weakReference != null && weakReference.get() == viewGroup) {
                return;
            }
            E(view);
            FrameLayout frameLayout = new FrameLayout(view.getContext());
            frameLayout.setId(R$id.mtrl_anchor_parent);
            frameLayout.setClipChildren(false);
            frameLayout.setClipToPadding(false);
            frameLayout.setLayoutParams(view.getLayoutParams());
            frameLayout.setMinimumWidth(view.getWidth());
            frameLayout.setMinimumHeight(view.getHeight());
            int indexOfChild = viewGroup.indexOfChild(view);
            viewGroup.removeViewAt(indexOfChild);
            view.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
            frameLayout.addView(view);
            viewGroup.addView(frameLayout, indexOfChild);
            this.p = new WeakReference(frameLayout);
            frameLayout.post(new a(view, frameLayout));
        }
    }

    public void F(View view, FrameLayout frameLayout) {
        this.f236o = new WeakReference(view);
        boolean z = com.google.android.material.badge.a.a;
        if (z && frameLayout == null) {
            D(view);
        } else {
            this.p = new WeakReference(frameLayout);
        }
        if (!z) {
            E(view);
        }
        G();
        invalidateSelf();
    }

    public final void G() {
        View view;
        Context context = (Context) this.a.get();
        WeakReference weakReference = this.f236o;
        ViewGroup viewGroup = null;
        if (weakReference != null) {
            view = (View) weakReference.get();
        } else {
            view = null;
        }
        if (context != null && view != null) {
            Rect rect = new Rect();
            rect.set(this.d);
            Rect rect2 = new Rect();
            view.getDrawingRect(rect2);
            WeakReference weakReference2 = this.p;
            if (weakReference2 != null) {
                viewGroup = (FrameLayout) weakReference2.get();
            }
            if (viewGroup != null || com.google.android.material.badge.a.a) {
                if (viewGroup == null) {
                    viewGroup = (ViewGroup) view.getParent();
                }
                viewGroup.offsetDescendantRectToMyCoords(view, rect2);
            }
            b(context, rect2, view);
            com.google.android.material.badge.a.f(this.d, this.i, this.j, this.m, this.n);
            this.b.X(this.l);
            if (!rect.equals(this.d)) {
                this.b.setBounds(this.d);
            }
        }
    }

    public final void H() {
        this.k = ((int) Math.pow(10.0d, k() - 1.0d)) - 1;
    }

    @Override // o.nz7.b
    public void a() {
        invalidateSelf();
    }

    public final void b(Context context, Rect rect, View view) {
        int i;
        float f;
        float f2;
        float f3;
        int i2 = this.h.l + this.h.n;
        int i3 = this.h.i;
        if (i3 != 8388691 && i3 != 8388693) {
            this.j = rect.top + i2;
        } else {
            this.j = rect.bottom - i2;
        }
        if (l() <= 9) {
            if (!n()) {
                f3 = this.e;
            } else {
                f3 = this.f;
            }
            this.l = f3;
            this.n = f3;
            this.m = f3;
        } else {
            float f4 = this.f;
            this.l = f4;
            this.n = f4;
            this.m = (this.c.f(g()) / 2.0f) + this.g;
        }
        Resources resources = context.getResources();
        if (n()) {
            i = R$dimen.mtrl_badge_text_horizontal_edge_offset;
        } else {
            i = R$dimen.mtrl_badge_horizontal_edge_offset;
        }
        int dimensionPixelSize = resources.getDimensionPixelSize(i);
        int i4 = this.h.k + this.h.m;
        int i5 = this.h.i;
        if (i5 != 8388659 && i5 != 8388691) {
            if (ViewCompat.getLayoutDirection(view) == 0) {
                f2 = ((rect.right + this.m) - dimensionPixelSize) - i4;
            } else {
                f2 = (rect.left - this.m) + dimensionPixelSize + i4;
            }
            this.i = f2;
            return;
        }
        if (ViewCompat.getLayoutDirection(view) == 0) {
            f = (rect.left - this.m) + dimensionPixelSize + i4;
        } else {
            f = ((rect.right + this.m) - dimensionPixelSize) - i4;
        }
        this.i = f;
    }

    @Override // android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        if (!getBounds().isEmpty() && getAlpha() != 0 && isVisible()) {
            this.b.draw(canvas);
            if (n()) {
                f(canvas);
            }
        }
    }

    public final String g() {
        if (l() <= this.k) {
            return NumberFormat.getInstance().format(l());
        }
        Context context = (Context) this.a.get();
        if (context == null) {
            return "";
        }
        return context.getString(R$string.mtrl_exceed_max_badge_number_suffix, Integer.valueOf(this.k), "+");
    }

    @Override // android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.h.c;
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicHeight() {
        return this.d.height();
    }

    @Override // android.graphics.drawable.Drawable
    public int getIntrinsicWidth() {
        return this.d.width();
    }

    @Override // android.graphics.drawable.Drawable
    public int getOpacity() {
        return -3;
    }

    public CharSequence h() {
        Context context;
        if (!isVisible()) {
            return null;
        }
        if (!n()) {
            return this.h.f;
        }
        if (this.h.g <= 0 || (context = (Context) this.a.get()) == null) {
            return null;
        }
        if (l() <= this.k) {
            return context.getResources().getQuantityString(this.h.g, l(), Integer.valueOf(l()));
        }
        return context.getString(this.h.h, Integer.valueOf(this.k));
    }

    public FrameLayout i() {
        WeakReference weakReference = this.p;
        if (weakReference != null) {
            return (FrameLayout) weakReference.get();
        }
        return null;
    }

    @Override // android.graphics.drawable.Drawable
    public boolean isStateful() {
        return false;
    }

    public int j() {
        return this.h.k;
    }

    public int k() {
        return this.h.e;
    }

    public int l() {
        if (n()) {
            return this.h.d;
        }
        return 0;
    }

    public SavedState m() {
        return this.h;
    }

    public boolean n() {
        if (this.h.d != -1) {
            return true;
        }
        return false;
    }

    public final void o(Context context, AttributeSet attributeSet, int i, int i2) {
        TypedArray h = t08.h(context, attributeSet, R$styleable.Badge, i, i2, new int[0]);
        x(h.getInt(R$styleable.Badge_maxCharacterCount, 4));
        int i3 = R$styleable.Badge_number;
        if (h.hasValue(i3)) {
            y(h.getInt(i3, 0));
        }
        t(p(context, h, R$styleable.Badge_backgroundColor));
        int i4 = R$styleable.Badge_badgeTextColor;
        if (h.hasValue(i4)) {
            v(p(context, h, i4));
        }
        u(h.getInt(R$styleable.Badge_badgeGravity, 8388661));
        w(h.getDimensionPixelOffset(R$styleable.Badge_horizontalOffset, 0));
        B(h.getDimensionPixelOffset(R$styleable.Badge_verticalOffset, 0));
        h.recycle();
    }

    @Override // android.graphics.drawable.Drawable, o.nz7.b
    public boolean onStateChange(int[] iArr) {
        return super.onStateChange(iArr);
    }

    public final void q(SavedState savedState) {
        x(savedState.e);
        if (savedState.d != -1) {
            y(savedState.d);
        }
        t(savedState.a);
        v(savedState.b);
        u(savedState.i);
        w(savedState.k);
        B(savedState.l);
        r(savedState.m);
        s(savedState.n);
        C(savedState.j);
    }

    public void r(int i) {
        this.h.m = i;
        G();
    }

    public void s(int i) {
        this.h.n = i;
        G();
    }

    @Override // android.graphics.drawable.Drawable
    public void setAlpha(int i) {
        this.h.c = i;
        this.c.e().setAlpha(i);
        invalidateSelf();
    }

    @Override // android.graphics.drawable.Drawable
    public void setColorFilter(ColorFilter colorFilter) {
    }

    public void t(int i) {
        this.h.a = i;
        ColorStateList valueOf = ColorStateList.valueOf(i);
        if (this.b.x() != valueOf) {
            this.b.a0(valueOf);
            invalidateSelf();
        }
    }

    public void u(int i) {
        FrameLayout frameLayout;
        if (this.h.i != i) {
            this.h.i = i;
            WeakReference weakReference = this.f236o;
            if (weakReference != null && weakReference.get() != null) {
                View view = (View) this.f236o.get();
                WeakReference weakReference2 = this.p;
                if (weakReference2 != null) {
                    frameLayout = (FrameLayout) weakReference2.get();
                } else {
                    frameLayout = null;
                }
                F(view, frameLayout);
            }
        }
    }

    public void v(int i) {
        this.h.b = i;
        if (this.c.e().getColor() != i) {
            this.c.e().setColor(i);
            invalidateSelf();
        }
    }

    public void w(int i) {
        this.h.k = i;
        G();
    }

    public void x(int i) {
        if (this.h.e != i) {
            this.h.e = i;
            H();
            this.c.i(true);
            G();
            invalidateSelf();
        }
    }

    public void y(int i) {
        int max = Math.max(0, i);
        if (this.h.d != max) {
            this.h.d = max;
            this.c.i(true);
            G();
            invalidateSelf();
        }
    }

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public static final class SavedState implements Parcelable {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;
        public int b;
        public int c;
        public int d;
        public int e;
        public CharSequence f;
        public int g;
        public int h;
        public int i;
        public boolean j;
        public int k;
        public int l;
        public int m;
        public int n;

        /* loaded from: classes2.dex */
        public static class a implements Parcelable.Creator {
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

        public SavedState(Context context) {
            this.c = 255;
            this.d = -1;
            this.b = new hz7(context, R$style.TextAppearance_MaterialComponents_Badge).a.getDefaultColor();
            this.f = context.getString(R$string.mtrl_badge_numberless_content_description);
            this.g = R$plurals.mtrl_badge_content_description;
            this.h = R$string.mtrl_exceed_max_badge_number_content_description;
            this.j = true;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            parcel.writeInt(this.a);
            parcel.writeInt(this.b);
            parcel.writeInt(this.c);
            parcel.writeInt(this.d);
            parcel.writeInt(this.e);
            parcel.writeString(this.f.toString());
            parcel.writeInt(this.g);
            parcel.writeInt(this.i);
            parcel.writeInt(this.k);
            parcel.writeInt(this.l);
            parcel.writeInt(this.m);
            parcel.writeInt(this.n);
            parcel.writeInt(this.j ? 1 : 0);
        }

        public SavedState(Parcel parcel) {
            this.c = 255;
            this.d = -1;
            this.a = parcel.readInt();
            this.b = parcel.readInt();
            this.c = parcel.readInt();
            this.d = parcel.readInt();
            this.e = parcel.readInt();
            this.f = parcel.readString();
            this.g = parcel.readInt();
            this.i = parcel.readInt();
            this.k = parcel.readInt();
            this.l = parcel.readInt();
            this.m = parcel.readInt();
            this.n = parcel.readInt();
            this.j = parcel.readInt() != 0;
        }
    }
}
