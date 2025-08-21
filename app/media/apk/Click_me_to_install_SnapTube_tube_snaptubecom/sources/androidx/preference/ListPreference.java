package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import androidx.preference.Preference;
import o.na8;
/* loaded from: classes.dex */
public class ListPreference extends DialogPreference {
    public CharSequence[] S;
    public CharSequence[] T;
    public String U;
    public String V;
    public boolean W;

    public ListPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.ListPreference, i, i2);
        this.S = na8.q(obtainStyledAttributes, R$styleable.ListPreference_entries, R$styleable.ListPreference_android_entries);
        this.T = na8.q(obtainStyledAttributes, R$styleable.ListPreference_entryValues, R$styleable.ListPreference_android_entryValues);
        obtainStyledAttributes.recycle();
        TypedArray obtainStyledAttributes2 = context.obtainStyledAttributes(attributeSet, R$styleable.Preference, i, i2);
        this.V = na8.o(obtainStyledAttributes2, R$styleable.Preference_summary, R$styleable.Preference_android_summary);
        obtainStyledAttributes2.recycle();
    }

    @Override // androidx.preference.Preference
    public CharSequence B() {
        CharSequence L0 = L0();
        String str = this.V;
        if (str == null) {
            return super.B();
        }
        if (L0 == null) {
            L0 = "";
        }
        return String.format(str, L0);
    }

    public int J0(String str) {
        CharSequence[] charSequenceArr;
        if (str != null && (charSequenceArr = this.T) != null) {
            for (int length = charSequenceArr.length - 1; length >= 0; length--) {
                if (this.T[length].equals(str)) {
                    return length;
                }
            }
            return -1;
        }
        return -1;
    }

    public CharSequence[] K0() {
        return this.S;
    }

    public CharSequence L0() {
        CharSequence[] charSequenceArr;
        int O0 = O0();
        if (O0 >= 0 && (charSequenceArr = this.S) != null) {
            return charSequenceArr[O0];
        }
        return null;
    }

    public CharSequence[] M0() {
        return this.T;
    }

    public String N0() {
        return this.U;
    }

    public final int O0() {
        return J0(this.U);
    }

    public void P0(String str) {
        boolean z = !TextUtils.equals(this.U, str);
        if (z || !this.W) {
            this.U = str;
            this.W = true;
            f0(str);
            if (z) {
                J();
            }
        }
    }

    @Override // androidx.preference.Preference
    public Object T(TypedArray typedArray, int i) {
        return typedArray.getString(i);
    }

    @Override // androidx.preference.Preference
    public void X(Parcelable parcelable) {
        if (parcelable != null && parcelable.getClass().equals(SavedState.class)) {
            SavedState savedState = (SavedState) parcelable;
            super.X(savedState.getSuperState());
            P0(savedState.a);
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
        savedState.a = N0();
        return savedState;
    }

    @Override // androidx.preference.Preference
    public void Z(Object obj) {
        P0(v((String) obj));
    }

    @Override // androidx.preference.Preference
    public void u0(CharSequence charSequence) {
        super.u0(charSequence);
        if (charSequence == null && this.V != null) {
            this.V = null;
        } else if (charSequence != null && !charSequence.equals(this.V)) {
            this.V = charSequence.toString();
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public String a;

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
            this.a = parcel.readString();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeString(this.a);
        }

        public SavedState(Parcelable parcelable) {
            super(parcelable);
        }
    }

    public ListPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public ListPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, na8.a(context, R$attr.dialogPreferenceStyle, 16842897));
    }
}
