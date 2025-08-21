package com.google.android.material.textfield;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.util.AttributeSet;
import android.util.Log;
import android.util.SparseArray;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStructure;
import android.view.autofill.AutofillId;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.annotation.ColorRes;
import androidx.annotation.DimenRes;
import androidx.annotation.DrawableRes;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.annotation.Px;
import androidx.annotation.RestrictTo;
import androidx.annotation.StringRes;
import androidx.annotation.StyleRes;
import androidx.annotation.VisibleForTesting;
import androidx.appcompat.widget.AppCompatTextView;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.widget.TextViewCompat;
import androidx.customview.view.AbsSavedState;
import com.google.android.material.R$attr;
import com.google.android.material.R$color;
import com.google.android.material.R$dimen;
import com.google.android.material.R$id;
import com.google.android.material.R$string;
import com.google.android.material.R$style;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.shape.MaterialShapeDrawable;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.util.Arrays;
import java.util.Iterator;
import java.util.LinkedHashSet;
import o.ba1;
import o.e3;
import o.fx1;
import o.gi4;
import o.hw1;
import o.jn;
import o.ln;
import o.n32;
import o.nj;
import o.r90;
import o.sk1;
import o.tl3;
import o.vi4;
import o.xi4;
/* loaded from: classes2.dex */
public class TextInputLayout extends LinearLayout {
    public static final int g1 = R$style.Widget_Design_TextInputLayout;
    public boolean A;
    public final SparseArray A0;
    public CharSequence B;
    public final CheckableImageButton B0;
    public boolean C;
    public final LinkedHashSet C0;
    public MaterialShapeDrawable D;
    public ColorStateList D0;
    public MaterialShapeDrawable E;
    public boolean E0;
    public com.google.android.material.shape.a F;
    public PorterDuff.Mode F0;
    public final int G;
    public boolean G0;
    public int H;
    public Drawable H0;
    public int I;
    public int I0;
    public int J;
    public Drawable J0;
    public int K;
    public View.OnLongClickListener K0;
    public int L;
    public View.OnLongClickListener L0;
    public int M;
    public final CheckableImageButton M0;
    public int N;
    public ColorStateList N0;
    public int O;
    public ColorStateList O0;
    public final Rect P;
    public ColorStateList P0;
    public final Rect Q;
    public int Q0;
    public final RectF R;
    public int R0;
    public Typeface S;
    public int S0;
    public final CheckableImageButton T;
    public ColorStateList T0;
    public ColorStateList U;
    public int U0;
    public boolean V;
    public int V0;
    public PorterDuff.Mode W;
    public int W0;
    public int X0;
    public int Y0;
    public boolean Z0;
    public final FrameLayout a;
    public final com.google.android.material.internal.a a1;
    public final LinearLayout b;
    public boolean b1;
    public final LinearLayout c;
    public boolean c1;
    public final FrameLayout d;
    public ValueAnimator d1;
    public EditText e;
    public boolean e1;
    public CharSequence f;
    public boolean f0;
    public boolean f1;
    public int g;
    public int h;
    public final tl3 i;
    public boolean j;
    public int k;
    public boolean l;
    public TextView m;
    public int n;

    /* renamed from: o  reason: collision with root package name */
    public int f257o;
    public CharSequence p;
    public boolean q;
    public TextView r;
    public ColorStateList s;
    public int t;
    public ColorStateList u;
    public ColorStateList v;
    public Drawable v0;
    public CharSequence w;
    public int w0;
    public final TextView x;
    public View.OnLongClickListener x0;
    public CharSequence y;
    public final LinkedHashSet y0;
    public final TextView z;
    public int z0;

    @Retention(RetentionPolicy.SOURCE)
    /* loaded from: classes2.dex */
    public @interface BoxBackgroundMode {
    }

    @Retention(RetentionPolicy.SOURCE)
    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    /* loaded from: classes2.dex */
    public @interface EndIconMode {
    }

    /* loaded from: classes2.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public CharSequence c;
        public boolean d;
        public CharSequence e;
        public CharSequence f;
        public CharSequence g;

        /* loaded from: classes2.dex */
        public static class a implements Parcelable.ClassLoaderCreator {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a */
            public SavedState createFromParcel(Parcel parcel) {
                return new SavedState(parcel, null);
            }

            @Override // android.os.Parcelable.ClassLoaderCreator
            /* renamed from: b */
            public SavedState createFromParcel(Parcel parcel, ClassLoader classLoader) {
                return new SavedState(parcel, classLoader);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: c */
            public SavedState[] newArray(int i) {
                return new SavedState[i];
            }
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }

        public String toString() {
            return "TextInputLayout.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " error=" + ((Object) this.c) + " hint=" + ((Object) this.e) + " helperText=" + ((Object) this.f) + " placeholderText=" + ((Object) this.g) + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            TextUtils.writeToParcel(this.c, parcel, i);
            parcel.writeInt(this.d ? 1 : 0);
            TextUtils.writeToParcel(this.e, parcel, i);
            TextUtils.writeToParcel(this.f, parcel, i);
            TextUtils.writeToParcel(this.g, parcel, i);
        }

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            Parcelable.Creator creator = TextUtils.CHAR_SEQUENCE_CREATOR;
            this.c = (CharSequence) creator.createFromParcel(parcel);
            this.d = parcel.readInt() == 1;
            this.e = (CharSequence) creator.createFromParcel(parcel);
            this.f = (CharSequence) creator.createFromParcel(parcel);
            this.g = (CharSequence) creator.createFromParcel(parcel);
        }
    }

    /* loaded from: classes2.dex */
    public class a implements TextWatcher {
        public a() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            TextInputLayout textInputLayout = TextInputLayout.this;
            textInputLayout.v0(!textInputLayout.f1);
            TextInputLayout textInputLayout2 = TextInputLayout.this;
            if (textInputLayout2.j) {
                textInputLayout2.n0(editable.length());
            }
            if (TextInputLayout.this.q) {
                TextInputLayout.this.z0(editable.length());
            }
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes2.dex */
    public class b implements Runnable {
        public b() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.B0.performClick();
            TextInputLayout.this.B0.jumpDrawablesToCurrentState();
        }
    }

    /* loaded from: classes2.dex */
    public class c implements Runnable {
        public c() {
        }

        @Override // java.lang.Runnable
        public void run() {
            TextInputLayout.this.e.requestLayout();
        }
    }

    /* loaded from: classes2.dex */
    public class d implements ValueAnimator.AnimatorUpdateListener {
        public d() {
        }

        @Override // android.animation.ValueAnimator.AnimatorUpdateListener
        public void onAnimationUpdate(ValueAnimator valueAnimator) {
            TextInputLayout.this.a1.p0(((Float) valueAnimator.getAnimatedValue()).floatValue());
        }
    }

    /* loaded from: classes2.dex */
    public static class e extends androidx.core.view.a {
        public final TextInputLayout d;

        public e(TextInputLayout textInputLayout) {
            this.d = textInputLayout;
        }

        @Override // androidx.core.view.a
        public void g(View view, e3 e3Var) {
            CharSequence charSequence;
            String str;
            super.g(view, e3Var);
            EditText editText = this.d.getEditText();
            if (editText != null) {
                charSequence = editText.getText();
            } else {
                charSequence = null;
            }
            CharSequence hint = this.d.getHint();
            CharSequence error = this.d.getError();
            CharSequence placeholderText = this.d.getPlaceholderText();
            int counterMaxLength = this.d.getCounterMaxLength();
            CharSequence counterOverflowDescription = this.d.getCounterOverflowDescription();
            boolean isEmpty = TextUtils.isEmpty(charSequence);
            boolean z = !isEmpty;
            boolean z2 = true;
            boolean z3 = !TextUtils.isEmpty(hint);
            boolean z4 = !this.d.N();
            boolean z5 = !TextUtils.isEmpty(error);
            if (!z5 && TextUtils.isEmpty(counterOverflowDescription)) {
                z2 = false;
            }
            if (z3) {
                str = hint.toString();
            } else {
                str = "";
            }
            if (z) {
                e3Var.G0(charSequence);
            } else if (!TextUtils.isEmpty(str)) {
                e3Var.G0(str);
                if (z4 && placeholderText != null) {
                    e3Var.G0(str + ", " + ((Object) placeholderText));
                }
            } else if (placeholderText != null) {
                e3Var.G0(placeholderText);
            }
            if (!TextUtils.isEmpty(str)) {
                if (Build.VERSION.SDK_INT >= 26) {
                    e3Var.p0(str);
                } else {
                    if (z) {
                        str = ((Object) charSequence) + ", " + str;
                    }
                    e3Var.G0(str);
                }
                e3Var.C0(isEmpty);
            }
            e3Var.r0((charSequence == null || charSequence.length() != counterMaxLength) ? -1 : -1);
            if (z2) {
                if (!z5) {
                    error = counterOverflowDescription;
                }
                e3Var.l0(error);
            }
            if (editText != null) {
                editText.setLabelFor(R$id.textinput_helper_text);
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface f {
        void a(TextInputLayout textInputLayout);
    }

    /* loaded from: classes2.dex */
    public interface g {
        void a(TextInputLayout textInputLayout, int i);
    }

    public TextInputLayout(@NonNull Context context) {
        this(context, null);
    }

    public static void U(ViewGroup viewGroup, boolean z) {
        int childCount = viewGroup.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = viewGroup.getChildAt(i);
            childAt.setEnabled(z);
            if (childAt instanceof ViewGroup) {
                U((ViewGroup) childAt, z);
            }
        }
    }

    public static void b0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        boolean z;
        boolean hasOnClickListeners = ViewCompat.hasOnClickListeners(checkableImageButton);
        boolean z2 = false;
        int i = 1;
        if (onLongClickListener != null) {
            z = true;
        } else {
            z = false;
        }
        z2 = (hasOnClickListeners || z) ? true : true;
        checkableImageButton.setFocusable(z2);
        checkableImageButton.setClickable(hasOnClickListeners);
        checkableImageButton.setPressable(hasOnClickListeners);
        checkableImageButton.setLongClickable(z);
        if (!z2) {
            i = 2;
        }
        ViewCompat.setImportantForAccessibility(checkableImageButton, i);
    }

    public static void c0(CheckableImageButton checkableImageButton, View.OnClickListener onClickListener, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnClickListener(onClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    public static void d0(CheckableImageButton checkableImageButton, View.OnLongClickListener onLongClickListener) {
        checkableImageButton.setOnLongClickListener(onLongClickListener);
        b0(checkableImageButton, onLongClickListener);
    }

    private n32 getEndIconDelegate() {
        n32 n32Var = (n32) this.A0.get(this.z0);
        if (n32Var == null) {
            return (n32) this.A0.get(0);
        }
        return n32Var;
    }

    @Nullable
    private CheckableImageButton getEndIconToUpdateDummyDrawable() {
        if (this.M0.getVisibility() == 0) {
            return this.M0;
        }
        if (I() && K()) {
            return this.B0;
        }
        return null;
    }

    public static void o0(Context context, TextView textView, int i, int i2, boolean z) {
        int i3;
        if (z) {
            i3 = R$string.character_counter_overflowed_content_description;
        } else {
            i3 = R$string.character_counter_content_description;
        }
        textView.setContentDescription(context.getString(i3, Integer.valueOf(i), Integer.valueOf(i2)));
    }

    private void setEditText(EditText editText) {
        if (this.e == null) {
            if (this.z0 != 3 && !(editText instanceof TextInputEditText)) {
                Log.i("TextInputLayout", "EditText added is not a TextInputEditText. Please switch to using that class instead.");
            }
            this.e = editText;
            setMinWidth(this.g);
            setMaxWidth(this.h);
            S();
            setTextInputAccessibilityDelegate(new e(this));
            this.a1.C0(this.e.getTypeface());
            this.a1.m0(this.e.getTextSize());
            int gravity = this.e.getGravity();
            this.a1.c0((gravity & (-113)) | 48);
            this.a1.l0(gravity);
            this.e.addTextChangedListener(new a());
            if (this.O0 == null) {
                this.O0 = this.e.getHintTextColors();
            }
            if (this.A) {
                if (TextUtils.isEmpty(this.B)) {
                    CharSequence hint = this.e.getHint();
                    this.f = hint;
                    setHint(hint);
                    this.e.setHint((CharSequence) null);
                }
                this.C = true;
            }
            if (this.m != null) {
                n0(this.e.getText().length());
            }
            s0();
            this.i.e();
            this.b.bringToFront();
            this.c.bringToFront();
            this.d.bringToFront();
            this.M0.bringToFront();
            B();
            A0();
            D0();
            if (!isEnabled()) {
                editText.setEnabled(false);
            }
            w0(false, true);
            return;
        }
        throw new IllegalArgumentException("We already have an EditText, can only have one");
    }

    private void setErrorIconVisible(boolean z) {
        int i;
        CheckableImageButton checkableImageButton = this.M0;
        int i2 = 8;
        if (z) {
            i = 0;
        } else {
            i = 8;
        }
        checkableImageButton.setVisibility(i);
        FrameLayout frameLayout = this.d;
        if (!z) {
            i2 = 0;
        }
        frameLayout.setVisibility(i2);
        D0();
        if (!I()) {
            r0();
        }
    }

    private void setHintInternal(CharSequence charSequence) {
        if (!TextUtils.equals(charSequence, this.B)) {
            this.B = charSequence;
            this.a1.A0(charSequence);
            if (!this.Z0) {
                T();
            }
        }
    }

    private void setPlaceholderTextEnabled(boolean z) {
        if (this.q == z) {
            return;
        }
        if (z) {
            AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
            this.r = appCompatTextView;
            appCompatTextView.setId(R$id.textinput_placeholder);
            ViewCompat.setAccessibilityLiveRegion(this.r, 1);
            setPlaceholderTextAppearance(this.t);
            setPlaceholderTextColor(this.s);
            g();
        } else {
            Z();
            this.r = null;
        }
        this.q = z;
    }

    public final boolean A() {
        if (this.A && !TextUtils.isEmpty(this.B) && (this.D instanceof ba1)) {
            return true;
        }
        return false;
    }

    public final void A0() {
        int paddingStart;
        if (this.e == null) {
            return;
        }
        if (Q()) {
            paddingStart = 0;
        } else {
            paddingStart = ViewCompat.getPaddingStart(this.e);
        }
        ViewCompat.setPaddingRelative(this.x, paddingStart, this.e.getCompoundPaddingTop(), getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.e.getCompoundPaddingBottom());
    }

    public final void B() {
        Iterator it2 = this.y0.iterator();
        while (it2.hasNext()) {
            ((f) it2.next()).a(this);
        }
    }

    public final void B0() {
        int i;
        TextView textView = this.x;
        if (this.w != null && !N()) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        r0();
    }

    public final void C(int i) {
        Iterator it2 = this.C0.iterator();
        while (it2.hasNext()) {
            ((g) it2.next()).a(this, i);
        }
    }

    public final void C0(boolean z, boolean z2) {
        int defaultColor = this.T0.getDefaultColor();
        int colorForState = this.T0.getColorForState(new int[]{16843623, 16842910}, defaultColor);
        int colorForState2 = this.T0.getColorForState(new int[]{16843518, 16842910}, defaultColor);
        if (z) {
            this.N = colorForState2;
        } else if (z2) {
            this.N = colorForState;
        } else {
            this.N = defaultColor;
        }
    }

    public final void D(Canvas canvas) {
        MaterialShapeDrawable materialShapeDrawable = this.E;
        if (materialShapeDrawable != null) {
            Rect bounds = materialShapeDrawable.getBounds();
            bounds.top = bounds.bottom - this.K;
            this.E.draw(canvas);
        }
    }

    public final void D0() {
        int i;
        if (this.e == null) {
            return;
        }
        if (!K() && !L()) {
            i = ViewCompat.getPaddingEnd(this.e);
        } else {
            i = 0;
        }
        ViewCompat.setPaddingRelative(this.z, getContext().getResources().getDimensionPixelSize(R$dimen.material_input_text_to_prefix_suffix_padding), this.e.getPaddingTop(), i, this.e.getPaddingBottom());
    }

    public final void E(Canvas canvas) {
        if (this.A) {
            this.a1.m(canvas);
        }
    }

    public final void E0() {
        boolean z;
        int visibility = this.z.getVisibility();
        int i = 0;
        if (this.y != null && !N()) {
            z = true;
        } else {
            z = false;
        }
        TextView textView = this.z;
        if (!z) {
            i = 8;
        }
        textView.setVisibility(i);
        if (visibility != this.z.getVisibility()) {
            getEndIconDelegate().c(z);
        }
        r0();
    }

    public final void F(boolean z) {
        ValueAnimator valueAnimator = this.d1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.d1.cancel();
        }
        if (z && this.c1) {
            i(0.0f);
        } else {
            this.a1.p0(0.0f);
        }
        if (A() && ((ba1) this.D).p0()) {
            y();
        }
        this.Z0 = true;
        J();
        B0();
        E0();
    }

    public void F0() {
        boolean z;
        boolean z2;
        TextView textView;
        EditText editText;
        EditText editText2;
        if (this.D != null && this.I != 0) {
            boolean z3 = false;
            if (!isFocused() && ((editText2 = this.e) == null || !editText2.hasFocus())) {
                z = false;
            } else {
                z = true;
            }
            if (!isHovered() && ((editText = this.e) == null || !editText.isHovered())) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!isEnabled()) {
                this.N = this.Y0;
            } else if (this.i.k()) {
                if (this.T0 != null) {
                    C0(z, z2);
                } else {
                    this.N = this.i.o();
                }
            } else if (this.l && (textView = this.m) != null) {
                if (this.T0 != null) {
                    C0(z, z2);
                } else {
                    this.N = textView.getCurrentTextColor();
                }
            } else if (z) {
                this.N = this.S0;
            } else if (z2) {
                this.N = this.R0;
            } else {
                this.N = this.Q0;
            }
            if (getErrorIconDrawable() != null && this.i.x() && this.i.k()) {
                z3 = true;
            }
            setErrorIconVisible(z3);
            W();
            Y();
            V();
            if (getEndIconDelegate().d()) {
                j0(this.i.k());
            }
            if (z && isEnabled()) {
                this.K = this.M;
            } else {
                this.K = this.L;
            }
            if (this.I == 2) {
                q0();
            }
            if (this.I == 1) {
                if (!isEnabled()) {
                    this.O = this.V0;
                } else if (z2 && !z) {
                    this.O = this.X0;
                } else if (z) {
                    this.O = this.W0;
                } else {
                    this.O = this.U0;
                }
            }
            j();
        }
    }

    public final int G(int i, boolean z) {
        int compoundPaddingLeft = i + this.e.getCompoundPaddingLeft();
        if (this.w != null && !z) {
            return (compoundPaddingLeft - this.x.getMeasuredWidth()) + this.x.getPaddingLeft();
        }
        return compoundPaddingLeft;
    }

    public final int H(int i, boolean z) {
        int compoundPaddingRight = i - this.e.getCompoundPaddingRight();
        if (this.w != null && z) {
            return compoundPaddingRight + (this.x.getMeasuredWidth() - this.x.getPaddingRight());
        }
        return compoundPaddingRight;
    }

    public final boolean I() {
        if (this.z0 != 0) {
            return true;
        }
        return false;
    }

    public final void J() {
        TextView textView = this.r;
        if (textView != null && this.q) {
            textView.setText((CharSequence) null);
            this.r.setVisibility(4);
        }
    }

    public boolean K() {
        if (this.d.getVisibility() == 0 && this.B0.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final boolean L() {
        if (this.M0.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public boolean M() {
        return this.i.y();
    }

    public final boolean N() {
        return this.Z0;
    }

    public boolean O() {
        return this.C;
    }

    public final boolean P() {
        if (this.I == 1 && this.e.getMinLines() <= 1) {
            return true;
        }
        return false;
    }

    public boolean Q() {
        if (this.T.getVisibility() == 0) {
            return true;
        }
        return false;
    }

    public final int[] R(CheckableImageButton checkableImageButton) {
        int[] drawableState = getDrawableState();
        int[] drawableState2 = checkableImageButton.getDrawableState();
        int length = drawableState.length;
        int[] copyOf = Arrays.copyOf(drawableState, drawableState.length + drawableState2.length);
        System.arraycopy(drawableState2, 0, copyOf, length, drawableState2.length);
        return copyOf;
    }

    public final void S() {
        p();
        a0();
        F0();
        k0();
        h();
        if (this.I != 0) {
            u0();
        }
    }

    public final void T() {
        if (!A()) {
            return;
        }
        RectF rectF = this.R;
        this.a1.p(rectF, this.e.getWidth(), this.e.getGravity());
        l(rectF);
        int i = this.K;
        this.H = i;
        rectF.top = 0.0f;
        rectF.bottom = i;
        rectF.offset(-getPaddingLeft(), 0.0f);
        ((ba1) this.D).v0(rectF);
    }

    public void V() {
        X(this.B0, this.D0);
    }

    public void W() {
        X(this.M0, this.N0);
    }

    public final void X(CheckableImageButton checkableImageButton, ColorStateList colorStateList) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (checkableImageButton.getDrawable() != null && colorStateList != null && colorStateList.isStateful()) {
            int colorForState = colorStateList.getColorForState(R(checkableImageButton), colorStateList.getDefaultColor());
            Drawable mutate = hw1.r(drawable).mutate();
            hw1.o(mutate, ColorStateList.valueOf(colorForState));
            checkableImageButton.setImageDrawable(mutate);
        }
    }

    public void Y() {
        X(this.T, this.U);
    }

    public final void Z() {
        TextView textView = this.r;
        if (textView != null) {
            textView.setVisibility(8);
        }
    }

    public final void a0() {
        if (h0()) {
            ViewCompat.setBackground(this.e, this.D);
        }
    }

    @Override // android.view.ViewGroup
    public void addView(View view, int i, ViewGroup.LayoutParams layoutParams) {
        if (view instanceof EditText) {
            FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(layoutParams);
            layoutParams2.gravity = (layoutParams2.gravity & (-113)) | 16;
            this.a.addView(view, layoutParams2);
            this.a.setLayoutParams(layoutParams);
            u0();
            setEditText((EditText) view);
            return;
        }
        super.addView(view, i, layoutParams);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchProvideAutofillStructure(ViewStructure viewStructure, int i) {
        AutofillId autofillId;
        ViewStructure newChild;
        EditText editText = this.e;
        if (editText == null) {
            super.dispatchProvideAutofillStructure(viewStructure, i);
            return;
        }
        if (this.f == null) {
            autofillId = getAutofillId();
            viewStructure.setAutofillId(autofillId);
            onProvideAutofillStructure(viewStructure, i);
            onProvideAutofillVirtualStructure(viewStructure, i);
            viewStructure.setChildCount(this.a.getChildCount());
            for (int i2 = 0; i2 < this.a.getChildCount(); i2++) {
                View childAt = this.a.getChildAt(i2);
                newChild = viewStructure.newChild(i2);
                childAt.dispatchProvideAutofillStructure(newChild, i);
                if (childAt == this.e) {
                    newChild.setHint(getHint());
                }
            }
            return;
        }
        boolean z = this.C;
        this.C = false;
        CharSequence hint = editText.getHint();
        this.e.setHint(this.f);
        try {
            super.dispatchProvideAutofillStructure(viewStructure, i);
        } finally {
            this.e.setHint(hint);
            this.C = z;
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchRestoreInstanceState(SparseArray sparseArray) {
        this.f1 = true;
        super.dispatchRestoreInstanceState(sparseArray);
        this.f1 = false;
    }

    @Override // android.view.View
    public void draw(Canvas canvas) {
        super.draw(canvas);
        E(canvas);
        D(canvas);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void drawableStateChanged() {
        boolean z;
        if (this.e1) {
            return;
        }
        boolean z2 = true;
        this.e1 = true;
        super.drawableStateChanged();
        int[] drawableState = getDrawableState();
        com.google.android.material.internal.a aVar = this.a1;
        if (aVar != null) {
            z = aVar.z0(drawableState);
        } else {
            z = false;
        }
        if (this.e != null) {
            v0((ViewCompat.isLaidOut(this) && isEnabled()) ? false : false);
        }
        s0();
        F0();
        if (z) {
            invalidate();
        }
        this.e1 = false;
    }

    public void e(f fVar) {
        this.y0.add(fVar);
        if (this.e != null) {
            fVar.a(this);
        }
    }

    public void e0(TextView textView, int i) {
        try {
            TextViewCompat.o(textView, i);
        } catch (Exception unused) {
        }
        if (Build.VERSION.SDK_INT >= 23) {
            if (textView.getTextColors().getDefaultColor() != -65281) {
                return;
            }
            TextViewCompat.o(textView, R$style.TextAppearance_AppCompat_Caption);
            textView.setTextColor(ContextCompat.getColor(getContext(), R$color.design_error));
        }
    }

    public void f(g gVar) {
        this.C0.add(gVar);
    }

    public final boolean f0() {
        if ((this.M0.getVisibility() == 0 || ((I() && K()) || this.y != null)) && this.c.getMeasuredWidth() > 0) {
            return true;
        }
        return false;
    }

    public final void g() {
        TextView textView = this.r;
        if (textView != null) {
            this.a.addView(textView);
            this.r.setVisibility(0);
        }
    }

    public final boolean g0() {
        if ((getStartIconDrawable() != null || this.w != null) && this.b.getMeasuredWidth() > 0) {
            return true;
        }
        return false;
    }

    @Override // android.widget.LinearLayout, android.view.View
    public int getBaseline() {
        EditText editText = this.e;
        if (editText != null) {
            return editText.getBaseline() + getPaddingTop() + v();
        }
        return super.getBaseline();
    }

    @NonNull
    public MaterialShapeDrawable getBoxBackground() {
        int i = this.I;
        if (i != 1 && i != 2) {
            throw new IllegalStateException();
        }
        return this.D;
    }

    public int getBoxBackgroundColor() {
        return this.O;
    }

    public int getBoxBackgroundMode() {
        return this.I;
    }

    public float getBoxCornerRadiusBottomEnd() {
        return this.D.s();
    }

    public float getBoxCornerRadiusBottomStart() {
        return this.D.t();
    }

    public float getBoxCornerRadiusTopEnd() {
        return this.D.J();
    }

    public float getBoxCornerRadiusTopStart() {
        return this.D.I();
    }

    public int getBoxStrokeColor() {
        return this.S0;
    }

    @Nullable
    public ColorStateList getBoxStrokeErrorColor() {
        return this.T0;
    }

    public int getBoxStrokeWidth() {
        return this.L;
    }

    public int getBoxStrokeWidthFocused() {
        return this.M;
    }

    public int getCounterMaxLength() {
        return this.k;
    }

    @Nullable
    public CharSequence getCounterOverflowDescription() {
        TextView textView;
        if (this.j && this.l && (textView = this.m) != null) {
            return textView.getContentDescription();
        }
        return null;
    }

    @Nullable
    public ColorStateList getCounterOverflowTextColor() {
        return this.u;
    }

    @Nullable
    public ColorStateList getCounterTextColor() {
        return this.u;
    }

    @Nullable
    public ColorStateList getDefaultHintTextColor() {
        return this.O0;
    }

    @Nullable
    public EditText getEditText() {
        return this.e;
    }

    @Nullable
    public CharSequence getEndIconContentDescription() {
        return this.B0.getContentDescription();
    }

    @Nullable
    public Drawable getEndIconDrawable() {
        return this.B0.getDrawable();
    }

    public int getEndIconMode() {
        return this.z0;
    }

    @NonNull
    public CheckableImageButton getEndIconView() {
        return this.B0;
    }

    @Nullable
    public CharSequence getError() {
        if (this.i.x()) {
            return this.i.n();
        }
        return null;
    }

    @Nullable
    public CharSequence getErrorContentDescription() {
        return this.i.m();
    }

    @ColorInt
    public int getErrorCurrentTextColors() {
        return this.i.o();
    }

    @Nullable
    public Drawable getErrorIconDrawable() {
        return this.M0.getDrawable();
    }

    @VisibleForTesting
    public final int getErrorTextCurrentColor() {
        return this.i.o();
    }

    @Nullable
    public CharSequence getHelperText() {
        if (this.i.y()) {
            return this.i.q();
        }
        return null;
    }

    @ColorInt
    public int getHelperTextCurrentTextColor() {
        return this.i.r();
    }

    @Nullable
    public CharSequence getHint() {
        if (this.A) {
            return this.B;
        }
        return null;
    }

    @VisibleForTesting
    public final float getHintCollapsedTextHeight() {
        return this.a1.s();
    }

    @VisibleForTesting
    public final int getHintCurrentCollapsedTextColor() {
        return this.a1.w();
    }

    @Nullable
    public ColorStateList getHintTextColor() {
        return this.P0;
    }

    @Px
    public int getMaxWidth() {
        return this.h;
    }

    @Px
    public int getMinWidth() {
        return this.g;
    }

    @Nullable
    @Deprecated
    public CharSequence getPasswordVisibilityToggleContentDescription() {
        return this.B0.getContentDescription();
    }

    @Nullable
    @Deprecated
    public Drawable getPasswordVisibilityToggleDrawable() {
        return this.B0.getDrawable();
    }

    @Nullable
    public CharSequence getPlaceholderText() {
        if (this.q) {
            return this.p;
        }
        return null;
    }

    @StyleRes
    public int getPlaceholderTextAppearance() {
        return this.t;
    }

    @Nullable
    public ColorStateList getPlaceholderTextColor() {
        return this.s;
    }

    @Nullable
    public CharSequence getPrefixText() {
        return this.w;
    }

    @Nullable
    public ColorStateList getPrefixTextColor() {
        return this.x.getTextColors();
    }

    @NonNull
    public TextView getPrefixTextView() {
        return this.x;
    }

    @Nullable
    public CharSequence getStartIconContentDescription() {
        return this.T.getContentDescription();
    }

    @Nullable
    public Drawable getStartIconDrawable() {
        return this.T.getDrawable();
    }

    @Nullable
    public CharSequence getSuffixText() {
        return this.y;
    }

    @Nullable
    public ColorStateList getSuffixTextColor() {
        return this.z.getTextColors();
    }

    @NonNull
    public TextView getSuffixTextView() {
        return this.z;
    }

    @Nullable
    public Typeface getTypeface() {
        return this.S;
    }

    public final void h() {
        if (this.e != null && this.I == 1) {
            if (xi4.h(getContext())) {
                EditText editText = this.e;
                ViewCompat.setPaddingRelative(editText, ViewCompat.getPaddingStart(editText), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_top), ViewCompat.getPaddingEnd(this.e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_2_0_padding_bottom));
            } else if (xi4.g(getContext())) {
                EditText editText2 = this.e;
                ViewCompat.setPaddingRelative(editText2, ViewCompat.getPaddingStart(editText2), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_top), ViewCompat.getPaddingEnd(this.e), getResources().getDimensionPixelSize(R$dimen.material_filled_edittext_font_1_3_padding_bottom));
            }
        }
    }

    public final boolean h0() {
        EditText editText = this.e;
        if (editText != null && this.D != null && editText.getBackground() == null && this.I != 0) {
            return true;
        }
        return false;
    }

    public void i(float f2) {
        if (this.a1.D() == f2) {
            return;
        }
        if (this.d1 == null) {
            ValueAnimator valueAnimator = new ValueAnimator();
            this.d1 = valueAnimator;
            valueAnimator.setInterpolator(nj.b);
            this.d1.setDuration(167L);
            this.d1.addUpdateListener(new d());
        }
        this.d1.setFloatValues(this.a1.D(), f2);
        this.d1.start();
    }

    public final void i0() {
        TextView textView = this.r;
        if (textView != null && this.q) {
            textView.setText(this.p);
            this.r.setVisibility(0);
            this.r.bringToFront();
        }
    }

    public final void j() {
        MaterialShapeDrawable materialShapeDrawable = this.D;
        if (materialShapeDrawable == null) {
            return;
        }
        materialShapeDrawable.setShapeAppearanceModel(this.F);
        if (w()) {
            this.D.i0(this.K, this.N);
        }
        int q = q();
        this.O = q;
        this.D.a0(ColorStateList.valueOf(q));
        if (this.z0 == 3) {
            this.e.getBackground().invalidateSelf();
        }
        k();
        invalidate();
    }

    public final void j0(boolean z) {
        if (z && getEndIconDrawable() != null) {
            Drawable mutate = hw1.r(getEndIconDrawable()).mutate();
            hw1.n(mutate, this.i.o());
            this.B0.setImageDrawable(mutate);
            return;
        }
        m();
    }

    public final void k() {
        if (this.E == null) {
            return;
        }
        if (x()) {
            this.E.a0(ColorStateList.valueOf(this.N));
        }
        invalidate();
    }

    public final void k0() {
        if (this.I == 1) {
            if (xi4.h(getContext())) {
                this.J = getResources().getDimensionPixelSize(R$dimen.material_font_2_0_box_collapsed_padding_top);
            } else if (xi4.g(getContext())) {
                this.J = getResources().getDimensionPixelSize(R$dimen.material_font_1_3_box_collapsed_padding_top);
            }
        }
    }

    public final void l(RectF rectF) {
        float f2 = rectF.left;
        int i = this.G;
        rectF.left = f2 - i;
        rectF.right += i;
    }

    public final void l0(Rect rect) {
        MaterialShapeDrawable materialShapeDrawable = this.E;
        if (materialShapeDrawable != null) {
            int i = rect.bottom;
            materialShapeDrawable.setBounds(rect.left, i - this.M, rect.right, i);
        }
    }

    public final void m() {
        n(this.B0, this.E0, this.D0, this.G0, this.F0);
    }

    public final void m0() {
        int length;
        if (this.m != null) {
            EditText editText = this.e;
            if (editText == null) {
                length = 0;
            } else {
                length = editText.getText().length();
            }
            n0(length);
        }
    }

    public final void n(CheckableImageButton checkableImageButton, boolean z, ColorStateList colorStateList, boolean z2, PorterDuff.Mode mode) {
        Drawable drawable = checkableImageButton.getDrawable();
        if (drawable != null && (z || z2)) {
            drawable = hw1.r(drawable).mutate();
            if (z) {
                hw1.o(drawable, colorStateList);
            }
            if (z2) {
                hw1.p(drawable, mode);
            }
        }
        if (checkableImageButton.getDrawable() != drawable) {
            checkableImageButton.setImageDrawable(drawable);
        }
    }

    public void n0(int i) {
        boolean z;
        boolean z2 = this.l;
        int i2 = this.k;
        if (i2 == -1) {
            this.m.setText(String.valueOf(i));
            this.m.setContentDescription(null);
            this.l = false;
        } else {
            if (i > i2) {
                z = true;
            } else {
                z = false;
            }
            this.l = z;
            o0(getContext(), this.m, i, this.k, this.l);
            if (z2 != this.l) {
                p0();
            }
            this.m.setText(r90.c().j(getContext().getString(R$string.character_counter_pattern, Integer.valueOf(i), Integer.valueOf(this.k))));
        }
        if (this.e != null && z2 != this.l) {
            v0(false);
            F0();
            s0();
        }
    }

    public final void o() {
        n(this.T, this.V, this.U, this.f0, this.W);
    }

    @Override // android.widget.LinearLayout, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z, int i, int i2, int i3, int i4) {
        super.onLayout(z, i, i2, i3, i4);
        EditText editText = this.e;
        if (editText != null) {
            Rect rect = this.P;
            sk1.a(this, editText, rect);
            l0(rect);
            if (this.A) {
                this.a1.m0(this.e.getTextSize());
                int gravity = this.e.getGravity();
                this.a1.c0((gravity & (-113)) | 48);
                this.a1.l0(gravity);
                this.a1.Y(r(rect));
                this.a1.h0(u(rect));
                this.a1.U();
                if (A() && !this.Z0) {
                    T();
                }
            }
        }
    }

    @Override // android.widget.LinearLayout, android.view.View
    public void onMeasure(int i, int i2) {
        super.onMeasure(i, i2);
        boolean t0 = t0();
        boolean r0 = r0();
        if (t0 || r0) {
            this.e.post(new c());
        }
        x0();
        A0();
        D0();
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.a());
        setError(savedState.c);
        if (savedState.d) {
            this.B0.post(new b());
        }
        setHint(savedState.e);
        setHelperText(savedState.f);
        setPlaceholderText(savedState.g);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        boolean z;
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        if (this.i.k()) {
            savedState.c = getError();
        }
        if (I() && this.B0.isChecked()) {
            z = true;
        } else {
            z = false;
        }
        savedState.d = z;
        savedState.e = getHint();
        savedState.f = getHelperText();
        savedState.g = getPlaceholderText();
        return savedState;
    }

    public final void p() {
        int i = this.I;
        if (i != 0) {
            if (i != 1) {
                if (i == 2) {
                    if (this.A && !(this.D instanceof ba1)) {
                        this.D = new ba1(this.F);
                    } else {
                        this.D = new MaterialShapeDrawable(this.F);
                    }
                    this.E = null;
                    return;
                }
                throw new IllegalArgumentException(this.I + " is illegal; only @BoxBackgroundMode constants are supported.");
            }
            this.D = new MaterialShapeDrawable(this.F);
            this.E = new MaterialShapeDrawable();
            return;
        }
        this.D = null;
        this.E = null;
    }

    public final void p0() {
        int i;
        ColorStateList colorStateList;
        ColorStateList colorStateList2;
        TextView textView = this.m;
        if (textView != null) {
            if (this.l) {
                i = this.n;
            } else {
                i = this.f257o;
            }
            e0(textView, i);
            if (!this.l && (colorStateList2 = this.u) != null) {
                this.m.setTextColor(colorStateList2);
            }
            if (this.l && (colorStateList = this.v) != null) {
                this.m.setTextColor(colorStateList);
            }
        }
    }

    public final int q() {
        int i = this.O;
        if (this.I == 1) {
            return vi4.g(vi4.e(this, R$attr.colorSurface, 0), this.O);
        }
        return i;
    }

    public final void q0() {
        if (A() && !this.Z0 && this.H != this.K) {
            y();
            T();
        }
    }

    public final Rect r(Rect rect) {
        boolean z;
        if (this.e != null) {
            Rect rect2 = this.Q;
            if (ViewCompat.getLayoutDirection(this) == 1) {
                z = true;
            } else {
                z = false;
            }
            rect2.bottom = rect.bottom;
            int i = this.I;
            if (i != 1) {
                if (i != 2) {
                    rect2.left = G(rect.left, z);
                    rect2.top = getPaddingTop();
                    rect2.right = H(rect.right, z);
                    return rect2;
                }
                rect2.left = rect.left + this.e.getPaddingLeft();
                rect2.top = rect.top - v();
                rect2.right = rect.right - this.e.getPaddingRight();
                return rect2;
            }
            rect2.left = G(rect.left, z);
            rect2.top = rect.top + this.J;
            rect2.right = H(rect.right, z);
            return rect2;
        }
        throw new IllegalStateException();
    }

    public final boolean r0() {
        boolean z;
        if (this.e == null) {
            return false;
        }
        boolean z2 = true;
        if (g0()) {
            int measuredWidth = this.b.getMeasuredWidth() - this.e.getPaddingLeft();
            if (this.v0 == null || this.w0 != measuredWidth) {
                ColorDrawable colorDrawable = new ColorDrawable();
                this.v0 = colorDrawable;
                this.w0 = measuredWidth;
                colorDrawable.setBounds(0, 0, measuredWidth, 1);
            }
            Drawable[] a2 = TextViewCompat.a(this.e);
            Drawable drawable = a2[0];
            Drawable drawable2 = this.v0;
            if (drawable != drawable2) {
                TextViewCompat.j(this.e, drawable2, a2[1], a2[2], a2[3]);
                z = true;
            }
            z = false;
        } else {
            if (this.v0 != null) {
                Drawable[] a3 = TextViewCompat.a(this.e);
                TextViewCompat.j(this.e, null, a3[1], a3[2], a3[3]);
                this.v0 = null;
                z = true;
            }
            z = false;
        }
        if (f0()) {
            int measuredWidth2 = this.z.getMeasuredWidth() - this.e.getPaddingRight();
            CheckableImageButton endIconToUpdateDummyDrawable = getEndIconToUpdateDummyDrawable();
            if (endIconToUpdateDummyDrawable != null) {
                measuredWidth2 = measuredWidth2 + endIconToUpdateDummyDrawable.getMeasuredWidth() + gi4.b((ViewGroup.MarginLayoutParams) endIconToUpdateDummyDrawable.getLayoutParams());
            }
            Drawable[] a4 = TextViewCompat.a(this.e);
            Drawable drawable3 = this.H0;
            if (drawable3 != null && this.I0 != measuredWidth2) {
                this.I0 = measuredWidth2;
                drawable3.setBounds(0, 0, measuredWidth2, 1);
                TextViewCompat.j(this.e, a4[0], a4[1], this.H0, a4[3]);
            } else {
                if (drawable3 == null) {
                    ColorDrawable colorDrawable2 = new ColorDrawable();
                    this.H0 = colorDrawable2;
                    this.I0 = measuredWidth2;
                    colorDrawable2.setBounds(0, 0, measuredWidth2, 1);
                }
                Drawable drawable4 = a4[2];
                Drawable drawable5 = this.H0;
                if (drawable4 != drawable5) {
                    this.J0 = drawable4;
                    TextViewCompat.j(this.e, a4[0], a4[1], drawable5, a4[3]);
                } else {
                    z2 = z;
                }
            }
        } else if (this.H0 != null) {
            Drawable[] a5 = TextViewCompat.a(this.e);
            if (a5[2] == this.H0) {
                TextViewCompat.j(this.e, a5[0], a5[1], this.J0, a5[3]);
            } else {
                z2 = z;
            }
            this.H0 = null;
        } else {
            return z;
        }
        return z2;
    }

    public final int s(Rect rect, Rect rect2, float f2) {
        if (P()) {
            return (int) (rect2.top + f2);
        }
        return rect.bottom - this.e.getCompoundPaddingBottom();
    }

    public void s0() {
        Drawable background;
        TextView textView;
        EditText editText = this.e;
        if (editText == null || this.I != 0 || (background = editText.getBackground()) == null) {
            return;
        }
        if (fx1.a(background)) {
            background = background.mutate();
        }
        if (this.i.k()) {
            background.setColorFilter(jn.e(this.i.o(), PorterDuff.Mode.SRC_IN));
        } else if (this.l && (textView = this.m) != null) {
            background.setColorFilter(jn.e(textView.getCurrentTextColor(), PorterDuff.Mode.SRC_IN));
        } else {
            hw1.c(background);
            this.e.refreshDrawableState();
        }
    }

    public void setBoxBackgroundColor(@ColorInt int i) {
        if (this.O != i) {
            this.O = i;
            this.U0 = i;
            this.W0 = i;
            this.X0 = i;
            j();
        }
    }

    public void setBoxBackgroundColorResource(@ColorRes int i) {
        setBoxBackgroundColor(ContextCompat.getColor(getContext(), i));
    }

    public void setBoxBackgroundColorStateList(@NonNull ColorStateList colorStateList) {
        int defaultColor = colorStateList.getDefaultColor();
        this.U0 = defaultColor;
        this.O = defaultColor;
        this.V0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
        this.W0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        this.X0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
        j();
    }

    public void setBoxBackgroundMode(int i) {
        if (i == this.I) {
            return;
        }
        this.I = i;
        if (this.e != null) {
            S();
        }
    }

    public void setBoxCornerRadii(float f2, float f3, float f4, float f5) {
        MaterialShapeDrawable materialShapeDrawable = this.D;
        if (materialShapeDrawable == null || materialShapeDrawable.I() != f2 || this.D.J() != f3 || this.D.t() != f5 || this.D.s() != f4) {
            this.F = this.F.v().E(f2).I(f3).z(f5).v(f4).m();
            j();
        }
    }

    public void setBoxCornerRadiiResources(@DimenRes int i, @DimenRes int i2, @DimenRes int i3, @DimenRes int i4) {
        setBoxCornerRadii(getContext().getResources().getDimension(i), getContext().getResources().getDimension(i2), getContext().getResources().getDimension(i4), getContext().getResources().getDimension(i3));
    }

    public void setBoxStrokeColor(@ColorInt int i) {
        if (this.S0 != i) {
            this.S0 = i;
            F0();
        }
    }

    public void setBoxStrokeColorStateList(@NonNull ColorStateList colorStateList) {
        if (colorStateList.isStateful()) {
            this.Q0 = colorStateList.getDefaultColor();
            this.Y0 = colorStateList.getColorForState(new int[]{-16842910}, -1);
            this.R0 = colorStateList.getColorForState(new int[]{16843623, 16842910}, -1);
            this.S0 = colorStateList.getColorForState(new int[]{16842908, 16842910}, -1);
        } else if (this.S0 != colorStateList.getDefaultColor()) {
            this.S0 = colorStateList.getDefaultColor();
        }
        F0();
    }

    public void setBoxStrokeErrorColor(@Nullable ColorStateList colorStateList) {
        if (this.T0 != colorStateList) {
            this.T0 = colorStateList;
            F0();
        }
    }

    public void setBoxStrokeWidth(int i) {
        this.L = i;
        F0();
    }

    public void setBoxStrokeWidthFocused(int i) {
        this.M = i;
        F0();
    }

    public void setBoxStrokeWidthFocusedResource(@DimenRes int i) {
        setBoxStrokeWidthFocused(getResources().getDimensionPixelSize(i));
    }

    public void setBoxStrokeWidthResource(@DimenRes int i) {
        setBoxStrokeWidth(getResources().getDimensionPixelSize(i));
    }

    public void setCounterEnabled(boolean z) {
        if (this.j != z) {
            if (z) {
                AppCompatTextView appCompatTextView = new AppCompatTextView(getContext());
                this.m = appCompatTextView;
                appCompatTextView.setId(R$id.textinput_counter);
                Typeface typeface = this.S;
                if (typeface != null) {
                    this.m.setTypeface(typeface);
                }
                this.m.setMaxLines(1);
                this.i.d(this.m, 2);
                gi4.d((ViewGroup.MarginLayoutParams) this.m.getLayoutParams(), getResources().getDimensionPixelOffset(R$dimen.mtrl_textinput_counter_margin_start));
                p0();
                m0();
            } else {
                this.i.z(this.m, 2);
                this.m = null;
            }
            this.j = z;
        }
    }

    public void setCounterMaxLength(int i) {
        if (this.k != i) {
            if (i > 0) {
                this.k = i;
            } else {
                this.k = -1;
            }
            if (this.j) {
                m0();
            }
        }
    }

    public void setCounterOverflowTextAppearance(int i) {
        if (this.n != i) {
            this.n = i;
            p0();
        }
    }

    public void setCounterOverflowTextColor(@Nullable ColorStateList colorStateList) {
        if (this.v != colorStateList) {
            this.v = colorStateList;
            p0();
        }
    }

    public void setCounterTextAppearance(int i) {
        if (this.f257o != i) {
            this.f257o = i;
            p0();
        }
    }

    public void setCounterTextColor(@Nullable ColorStateList colorStateList) {
        if (this.u != colorStateList) {
            this.u = colorStateList;
            p0();
        }
    }

    public void setDefaultHintTextColor(@Nullable ColorStateList colorStateList) {
        this.O0 = colorStateList;
        this.P0 = colorStateList;
        if (this.e != null) {
            v0(false);
        }
    }

    @Override // android.view.View
    public void setEnabled(boolean z) {
        U(this, z);
        super.setEnabled(z);
    }

    public void setEndIconActivated(boolean z) {
        this.B0.setActivated(z);
    }

    public void setEndIconCheckable(boolean z) {
        this.B0.setCheckable(z);
    }

    public void setEndIconContentDescription(@StringRes int i) {
        setEndIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setEndIconDrawable(@DrawableRes int i) {
        setEndIconDrawable(i != 0 ? ln.b(getContext(), i) : null);
    }

    public void setEndIconMode(int i) {
        boolean z;
        int i2 = this.z0;
        this.z0 = i;
        C(i2);
        if (i != 0) {
            z = true;
        } else {
            z = false;
        }
        setEndIconVisible(z);
        if (getEndIconDelegate().b(this.I)) {
            getEndIconDelegate().a();
            m();
            return;
        }
        throw new IllegalStateException("The current box background mode " + this.I + " is not supported by the end icon mode " + i);
    }

    public void setEndIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        c0(this.B0, onClickListener, this.K0);
    }

    public void setEndIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.K0 = onLongClickListener;
        d0(this.B0, onLongClickListener);
    }

    public void setEndIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.D0 != colorStateList) {
            this.D0 = colorStateList;
            this.E0 = true;
            m();
        }
    }

    public void setEndIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.F0 != mode) {
            this.F0 = mode;
            this.G0 = true;
            m();
        }
    }

    public void setEndIconVisible(boolean z) {
        int i;
        if (K() != z) {
            CheckableImageButton checkableImageButton = this.B0;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            checkableImageButton.setVisibility(i);
            D0();
            r0();
        }
    }

    public void setError(@Nullable CharSequence charSequence) {
        if (!this.i.x()) {
            if (TextUtils.isEmpty(charSequence)) {
                return;
            }
            setErrorEnabled(true);
        }
        if (!TextUtils.isEmpty(charSequence)) {
            this.i.M(charSequence);
        } else {
            this.i.t();
        }
    }

    public void setErrorContentDescription(@Nullable CharSequence charSequence) {
        this.i.B(charSequence);
    }

    public void setErrorEnabled(boolean z) {
        this.i.C(z);
    }

    public void setErrorIconDrawable(@DrawableRes int i) {
        setErrorIconDrawable(i != 0 ? ln.b(getContext(), i) : null);
        W();
    }

    public void setErrorIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        c0(this.M0, onClickListener, this.L0);
    }

    public void setErrorIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.L0 = onLongClickListener;
        d0(this.M0, onLongClickListener);
    }

    public void setErrorIconTintList(@Nullable ColorStateList colorStateList) {
        this.N0 = colorStateList;
        Drawable drawable = this.M0.getDrawable();
        if (drawable != null) {
            drawable = hw1.r(drawable).mutate();
            hw1.o(drawable, colorStateList);
        }
        if (this.M0.getDrawable() != drawable) {
            this.M0.setImageDrawable(drawable);
        }
    }

    public void setErrorIconTintMode(@Nullable PorterDuff.Mode mode) {
        Drawable drawable = this.M0.getDrawable();
        if (drawable != null) {
            drawable = hw1.r(drawable).mutate();
            hw1.p(drawable, mode);
        }
        if (this.M0.getDrawable() != drawable) {
            this.M0.setImageDrawable(drawable);
        }
    }

    public void setErrorTextAppearance(@StyleRes int i) {
        this.i.D(i);
    }

    public void setErrorTextColor(@Nullable ColorStateList colorStateList) {
        this.i.E(colorStateList);
    }

    public void setExpandedHintEnabled(boolean z) {
        if (this.b1 != z) {
            this.b1 = z;
            v0(false);
        }
    }

    public void setHelperText(@Nullable CharSequence charSequence) {
        if (TextUtils.isEmpty(charSequence)) {
            if (M()) {
                setHelperTextEnabled(false);
                return;
            }
            return;
        }
        if (!M()) {
            setHelperTextEnabled(true);
        }
        this.i.N(charSequence);
    }

    public void setHelperTextColor(@Nullable ColorStateList colorStateList) {
        this.i.H(colorStateList);
    }

    public void setHelperTextEnabled(boolean z) {
        this.i.G(z);
    }

    public void setHelperTextTextAppearance(@StyleRes int i) {
        this.i.F(i);
    }

    public void setHint(@Nullable CharSequence charSequence) {
        if (this.A) {
            setHintInternal(charSequence);
            sendAccessibilityEvent(2048);
        }
    }

    public void setHintAnimationEnabled(boolean z) {
        this.c1 = z;
    }

    public void setHintEnabled(boolean z) {
        if (z != this.A) {
            this.A = z;
            if (!z) {
                this.C = false;
                if (!TextUtils.isEmpty(this.B) && TextUtils.isEmpty(this.e.getHint())) {
                    this.e.setHint(this.B);
                }
                setHintInternal(null);
            } else {
                CharSequence hint = this.e.getHint();
                if (!TextUtils.isEmpty(hint)) {
                    if (TextUtils.isEmpty(this.B)) {
                        setHint(hint);
                    }
                    this.e.setHint((CharSequence) null);
                }
                this.C = true;
            }
            if (this.e != null) {
                u0();
            }
        }
    }

    public void setHintTextAppearance(@StyleRes int i) {
        this.a1.Z(i);
        this.P0 = this.a1.q();
        if (this.e != null) {
            v0(false);
            u0();
        }
    }

    public void setHintTextColor(@Nullable ColorStateList colorStateList) {
        if (this.P0 != colorStateList) {
            if (this.O0 == null) {
                this.a1.b0(colorStateList);
            }
            this.P0 = colorStateList;
            if (this.e != null) {
                v0(false);
            }
        }
    }

    public void setMaxWidth(@Px int i) {
        this.h = i;
        EditText editText = this.e;
        if (editText != null && i != -1) {
            editText.setMaxWidth(i);
        }
    }

    public void setMaxWidthResource(@DimenRes int i) {
        setMaxWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    public void setMinWidth(@Px int i) {
        this.g = i;
        EditText editText = this.e;
        if (editText != null && i != -1) {
            editText.setMinWidth(i);
        }
    }

    public void setMinWidthResource(@DimenRes int i) {
        setMinWidth(getContext().getResources().getDimensionPixelSize(i));
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@StringRes int i) {
        setPasswordVisibilityToggleContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@DrawableRes int i) {
        setPasswordVisibilityToggleDrawable(i != 0 ? ln.b(getContext(), i) : null);
    }

    @Deprecated
    public void setPasswordVisibilityToggleEnabled(boolean z) {
        if (z && this.z0 != 1) {
            setEndIconMode(1);
        } else if (!z) {
            setEndIconMode(0);
        }
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintList(@Nullable ColorStateList colorStateList) {
        this.D0 = colorStateList;
        this.E0 = true;
        m();
    }

    @Deprecated
    public void setPasswordVisibilityToggleTintMode(@Nullable PorterDuff.Mode mode) {
        this.F0 = mode;
        this.G0 = true;
        m();
    }

    public void setPlaceholderText(@Nullable CharSequence charSequence) {
        if (this.q && TextUtils.isEmpty(charSequence)) {
            setPlaceholderTextEnabled(false);
        } else {
            if (!this.q) {
                setPlaceholderTextEnabled(true);
            }
            this.p = charSequence;
        }
        y0();
    }

    public void setPlaceholderTextAppearance(@StyleRes int i) {
        this.t = i;
        TextView textView = this.r;
        if (textView != null) {
            TextViewCompat.o(textView, i);
        }
    }

    public void setPlaceholderTextColor(@Nullable ColorStateList colorStateList) {
        if (this.s != colorStateList) {
            this.s = colorStateList;
            TextView textView = this.r;
            if (textView != null && colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
        }
    }

    public void setPrefixText(@Nullable CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        this.w = charSequence2;
        this.x.setText(charSequence);
        B0();
    }

    public void setPrefixTextAppearance(@StyleRes int i) {
        TextViewCompat.o(this.x, i);
    }

    public void setPrefixTextColor(@NonNull ColorStateList colorStateList) {
        this.x.setTextColor(colorStateList);
    }

    public void setStartIconCheckable(boolean z) {
        this.T.setCheckable(z);
    }

    public void setStartIconContentDescription(@StringRes int i) {
        setStartIconContentDescription(i != 0 ? getResources().getText(i) : null);
    }

    public void setStartIconDrawable(@DrawableRes int i) {
        setStartIconDrawable(i != 0 ? ln.b(getContext(), i) : null);
    }

    public void setStartIconOnClickListener(@Nullable View.OnClickListener onClickListener) {
        c0(this.T, onClickListener, this.x0);
    }

    public void setStartIconOnLongClickListener(@Nullable View.OnLongClickListener onLongClickListener) {
        this.x0 = onLongClickListener;
        d0(this.T, onLongClickListener);
    }

    public void setStartIconTintList(@Nullable ColorStateList colorStateList) {
        if (this.U != colorStateList) {
            this.U = colorStateList;
            this.V = true;
            o();
        }
    }

    public void setStartIconTintMode(@Nullable PorterDuff.Mode mode) {
        if (this.W != mode) {
            this.W = mode;
            this.f0 = true;
            o();
        }
    }

    public void setStartIconVisible(boolean z) {
        int i;
        if (Q() != z) {
            CheckableImageButton checkableImageButton = this.T;
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            checkableImageButton.setVisibility(i);
            A0();
            r0();
        }
    }

    public void setSuffixText(@Nullable CharSequence charSequence) {
        CharSequence charSequence2;
        if (TextUtils.isEmpty(charSequence)) {
            charSequence2 = null;
        } else {
            charSequence2 = charSequence;
        }
        this.y = charSequence2;
        this.z.setText(charSequence);
        E0();
    }

    public void setSuffixTextAppearance(@StyleRes int i) {
        TextViewCompat.o(this.z, i);
    }

    public void setSuffixTextColor(@NonNull ColorStateList colorStateList) {
        this.z.setTextColor(colorStateList);
    }

    public void setTextInputAccessibilityDelegate(@Nullable e eVar) {
        EditText editText = this.e;
        if (editText != null) {
            ViewCompat.setAccessibilityDelegate(editText, eVar);
        }
    }

    public void setTypeface(@Nullable Typeface typeface) {
        if (typeface != this.S) {
            this.S = typeface;
            this.a1.C0(typeface);
            this.i.J(typeface);
            TextView textView = this.m;
            if (textView != null) {
                textView.setTypeface(typeface);
            }
        }
    }

    public final int t(Rect rect, float f2) {
        if (P()) {
            return (int) (rect.centerY() - (f2 / 2.0f));
        }
        return rect.top + this.e.getCompoundPaddingTop();
    }

    public final boolean t0() {
        int max;
        if (this.e == null || this.e.getMeasuredHeight() >= (max = Math.max(this.c.getMeasuredHeight(), this.b.getMeasuredHeight()))) {
            return false;
        }
        this.e.setMinimumHeight(max);
        return true;
    }

    public final Rect u(Rect rect) {
        if (this.e != null) {
            Rect rect2 = this.Q;
            float B = this.a1.B();
            rect2.left = rect.left + this.e.getCompoundPaddingLeft();
            rect2.top = t(rect, B);
            rect2.right = rect.right - this.e.getCompoundPaddingRight();
            rect2.bottom = s(rect, rect2, B);
            return rect2;
        }
        throw new IllegalStateException();
    }

    public final void u0() {
        if (this.I != 1) {
            LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) this.a.getLayoutParams();
            int v = v();
            if (v != layoutParams.topMargin) {
                layoutParams.topMargin = v;
                this.a.requestLayout();
            }
        }
    }

    public final int v() {
        float s;
        if (!this.A) {
            return 0;
        }
        int i = this.I;
        if (i != 0 && i != 1) {
            if (i != 2) {
                return 0;
            }
            s = this.a1.s() / 2.0f;
        } else {
            s = this.a1.s();
        }
        return (int) s;
    }

    public void v0(boolean z) {
        w0(z, false);
    }

    public final boolean w() {
        if (this.I == 2 && x()) {
            return true;
        }
        return false;
    }

    public final void w0(boolean z, boolean z2) {
        boolean z3;
        ColorStateList colorStateList;
        TextView textView;
        int i;
        boolean isEnabled = isEnabled();
        EditText editText = this.e;
        boolean z4 = false;
        if (editText != null && !TextUtils.isEmpty(editText.getText())) {
            z3 = true;
        } else {
            z3 = false;
        }
        EditText editText2 = this.e;
        if (editText2 != null && editText2.hasFocus()) {
            z4 = true;
        }
        boolean k = this.i.k();
        ColorStateList colorStateList2 = this.O0;
        if (colorStateList2 != null) {
            this.a1.b0(colorStateList2);
            this.a1.k0(this.O0);
        }
        if (!isEnabled) {
            ColorStateList colorStateList3 = this.O0;
            if (colorStateList3 != null) {
                i = colorStateList3.getColorForState(new int[]{-16842910}, this.Y0);
            } else {
                i = this.Y0;
            }
            this.a1.b0(ColorStateList.valueOf(i));
            this.a1.k0(ColorStateList.valueOf(i));
        } else if (k) {
            this.a1.b0(this.i.p());
        } else if (this.l && (textView = this.m) != null) {
            this.a1.b0(textView.getTextColors());
        } else if (z4 && (colorStateList = this.P0) != null) {
            this.a1.b0(colorStateList);
        }
        if (!z3 && this.b1 && (!isEnabled() || !z4)) {
            if (z2 || !this.Z0) {
                F(z);
            }
        } else if (z2 || this.Z0) {
            z(z);
        }
    }

    public final boolean x() {
        if (this.K > -1 && this.N != 0) {
            return true;
        }
        return false;
    }

    public final void x0() {
        EditText editText;
        if (this.r != null && (editText = this.e) != null) {
            this.r.setGravity(editText.getGravity());
            this.r.setPadding(this.e.getCompoundPaddingLeft(), this.e.getCompoundPaddingTop(), this.e.getCompoundPaddingRight(), this.e.getCompoundPaddingBottom());
        }
    }

    public final void y() {
        if (A()) {
            ((ba1) this.D).s0();
        }
    }

    public final void y0() {
        int length;
        EditText editText = this.e;
        if (editText == null) {
            length = 0;
        } else {
            length = editText.getText().length();
        }
        z0(length);
    }

    public final void z(boolean z) {
        ValueAnimator valueAnimator = this.d1;
        if (valueAnimator != null && valueAnimator.isRunning()) {
            this.d1.cancel();
        }
        if (z && this.c1) {
            i(1.0f);
        } else {
            this.a1.p0(1.0f);
        }
        this.Z0 = false;
        if (A()) {
            T();
        }
        y0();
        B0();
        E0();
    }

    public final void z0(int i) {
        if (i == 0 && !this.Z0) {
            i0();
        } else {
            J();
        }
    }

    public TextInputLayout(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.textInputStyle);
    }

    public void setEndIconContentDescription(@Nullable CharSequence charSequence) {
        if (getEndIconContentDescription() != charSequence) {
            this.B0.setContentDescription(charSequence);
        }
    }

    public void setEndIconDrawable(@Nullable Drawable drawable) {
        this.B0.setImageDrawable(drawable);
        V();
    }

    public void setStartIconContentDescription(@Nullable CharSequence charSequence) {
        if (getStartIconContentDescription() != charSequence) {
            this.T.setContentDescription(charSequence);
        }
    }

    public void setStartIconDrawable(@Nullable Drawable drawable) {
        this.T.setImageDrawable(drawable);
        if (drawable != null) {
            setStartIconVisible(true);
            Y();
            return;
        }
        setStartIconVisible(false);
        setStartIconOnClickListener(null);
        setStartIconOnLongClickListener(null);
        setStartIconContentDescription((CharSequence) null);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v47 */
    /* JADX WARN: Type inference failed for: r2v48, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r2v90 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public TextInputLayout(@androidx.annotation.NonNull android.content.Context r28, @androidx.annotation.Nullable android.util.AttributeSet r29, int r30) {
        /*
            Method dump skipped, instructions count: 1537
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.material.textfield.TextInputLayout.<init>(android.content.Context, android.util.AttributeSet, int):void");
    }

    public void setErrorIconDrawable(@Nullable Drawable drawable) {
        this.M0.setImageDrawable(drawable);
        setErrorIconVisible(drawable != null && this.i.x());
    }

    @Deprecated
    public void setPasswordVisibilityToggleContentDescription(@Nullable CharSequence charSequence) {
        this.B0.setContentDescription(charSequence);
    }

    @Deprecated
    public void setPasswordVisibilityToggleDrawable(@Nullable Drawable drawable) {
        this.B0.setImageDrawable(drawable);
    }

    public void setHint(@StringRes int i) {
        setHint(i != 0 ? getResources().getText(i) : null);
    }
}
