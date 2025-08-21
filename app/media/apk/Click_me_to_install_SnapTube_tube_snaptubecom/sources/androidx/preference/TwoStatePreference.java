package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.util.AttributeSet;
import androidx.preference.Preference;
import o.r26;
/* loaded from: classes.dex */
public abstract class TwoStatePreference extends Preference {
    private CharSequence M;
    private CharSequence N;
    protected boolean O;
    private boolean P;
    private boolean Q;

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    public boolean D0() {
        return this.O;
    }

    public void E0(boolean z) {
        boolean z2;
        if (this.O != z) {
            z2 = true;
        } else {
            z2 = false;
        }
        if (z2 || !this.P) {
            this.O = z;
            this.P = true;
            d0(z);
            if (z2) {
                K(y0());
                J();
            }
        }
    }

    public void F0(boolean z) {
        this.Q = z;
    }

    public void G0(CharSequence charSequence) {
        this.N = charSequence;
        if (!D0()) {
            J();
        }
    }

    public void H0(CharSequence charSequence) {
        this.M = charSequence;
        if (D0()) {
            J();
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0030  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0041  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    @androidx.annotation.RestrictTo({androidx.annotation.RestrictTo.Scope.LIBRARY_GROUP})
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void I0(android.view.View r5) {
        /*
            r4 = this;
            boolean r0 = r5 instanceof android.widget.TextView
            if (r0 != 0) goto L5
            return
        L5:
            android.widget.TextView r5 = (android.widget.TextView) r5
            boolean r0 = r4.O
            r1 = 0
            if (r0 == 0) goto L1b
            java.lang.CharSequence r0 = r4.M
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L1b
            java.lang.CharSequence r0 = r4.M
            r5.setText(r0)
        L19:
            r0 = 0
            goto L2e
        L1b:
            boolean r0 = r4.O
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.N
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L2d
            java.lang.CharSequence r0 = r4.N
            r5.setText(r0)
            goto L19
        L2d:
            r0 = 1
        L2e:
            if (r0 == 0) goto L3e
            java.lang.CharSequence r2 = r4.B()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 != 0) goto L3e
            r5.setText(r2)
            r0 = 0
        L3e:
            if (r0 != 0) goto L41
            goto L43
        L41:
            r1 = 8
        L43:
            int r0 = r5.getVisibility()
            if (r1 == r0) goto L4c
            r5.setVisibility(r1)
        L4c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.preference.TwoStatePreference.I0(android.view.View):void");
    }

    public void J0(r26 r26Var) {
        I0(r26Var.O(16908304));
    }

    @Override // androidx.preference.Preference
    public void Q() {
        super.Q();
        boolean z = !D0();
        if (b(Boolean.valueOf(z))) {
            E0(z);
        }
    }

    @Override // androidx.preference.Preference
    public Object T(TypedArray typedArray, int i) {
        return Boolean.valueOf(typedArray.getBoolean(i, false));
    }

    @Override // androidx.preference.Preference
    public void X(Parcelable parcelable) {
        if (parcelable != null && parcelable.getClass().equals(SavedState.class)) {
            SavedState savedState = (SavedState) parcelable;
            super.X(savedState.getSuperState());
            E0(savedState.a);
            return;
        }
        super.X(parcelable);
    }

    @Override // androidx.preference.Preference
    public Parcelable Y() {
        Parcelable Y = super.Y();
        if (G()) {
            return Y;
        }
        SavedState savedState = new SavedState(Y);
        savedState.a = D0();
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void Z(Object obj) {
        if (obj == null) {
            obj = Boolean.FALSE;
        }
        E0(t(((Boolean) obj).booleanValue()));
    }

    @Override // androidx.preference.Preference
    public boolean y0() {
        boolean z;
        if (this.Q) {
            z = this.O;
        } else if (!this.O) {
            z = true;
        } else {
            z = false;
        }
        if (!z && !super.y0()) {
            return false;
        }
        return true;
    }

    /* loaded from: classes.dex */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public boolean a;

        /* loaded from: classes.dex */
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

        public SavedState(Parcel parcel) {
            super(parcel);
            this.a = parcel.readInt() == 1;
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a ? 1 : 0);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public TwoStatePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
