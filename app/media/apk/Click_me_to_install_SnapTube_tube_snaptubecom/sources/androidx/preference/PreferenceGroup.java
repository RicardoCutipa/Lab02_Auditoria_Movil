package androidx.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.os.Handler;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Log;
import androidx.preference.Preference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import o.na8;
import o.xa7;
/* loaded from: classes.dex */
public abstract class PreferenceGroup extends Preference {
    public List M;
    public boolean N;
    public int O;
    public boolean P;
    public int Q;
    public final xa7 R;
    public final Handler S;
    public final Runnable T;

    /* loaded from: classes.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (this) {
                PreferenceGroup.this.R.clear();
            }
        }
    }

    /* loaded from: classes.dex */
    public interface b {
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.N = true;
        this.O = 0;
        this.P = false;
        this.Q = Integer.MAX_VALUE;
        this.R = new xa7();
        this.S = new Handler();
        this.T = new a();
        this.M = new ArrayList();
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.PreferenceGroup, i, i2);
        int i3 = R$styleable.PreferenceGroup_orderingFromXml;
        this.N = na8.b(obtainStyledAttributes, i3, i3, true);
        int i4 = R$styleable.PreferenceGroup_initialExpandedChildrenCount;
        if (obtainStyledAttributes.hasValue(i4)) {
            O0(na8.d(obtainStyledAttributes, i4, i4, Integer.MAX_VALUE));
        }
        obtainStyledAttributes.recycle();
    }

    public void D0(Preference preference) {
        E0(preference);
    }

    public boolean E0(Preference preference) {
        long d;
        if (this.M.contains(preference)) {
            return true;
        }
        if (preference.p() != null) {
            PreferenceGroup preferenceGroup = this;
            while (preferenceGroup.s() != null) {
                preferenceGroup = preferenceGroup.s();
            }
            String p = preference.p();
            if (preferenceGroup.F0(p) != null) {
                Log.e("PreferenceGroup", "Found duplicated key: \"" + p + "\". This can cause unintended behaviour, please use unique keys for every preference.");
            }
        }
        if (preference.r() == Integer.MAX_VALUE) {
            if (this.N) {
                int i = this.O;
                this.O = i + 1;
                preference.s0(i);
            }
            if (preference instanceof PreferenceGroup) {
                ((PreferenceGroup) preference).P0(this.N);
            }
        }
        int binarySearch = Collections.binarySearch(this.M, preference);
        if (binarySearch < 0) {
            binarySearch = (binarySearch * (-1)) - 1;
        }
        if (!L0(preference)) {
            return false;
        }
        synchronized (this) {
            this.M.add(binarySearch, preference);
        }
        c y = y();
        String p2 = preference.p();
        if (p2 != null && this.R.containsKey(p2)) {
            d = ((Long) this.R.get(p2)).longValue();
            this.R.remove(p2);
        } else {
            d = y.d();
        }
        preference.O(y, d);
        preference.a(this);
        if (this.P) {
            preference.M();
        }
        L();
        return true;
    }

    public Preference F0(CharSequence charSequence) {
        Preference F0;
        if (TextUtils.equals(p(), charSequence)) {
            return this;
        }
        int J0 = J0();
        for (int i = 0; i < J0; i++) {
            Preference I0 = I0(i);
            String p = I0.p();
            if (p != null && p.equals(charSequence)) {
                return I0;
            }
            if ((I0 instanceof PreferenceGroup) && (F0 = ((PreferenceGroup) I0).F0(charSequence)) != null) {
                return F0;
            }
        }
        return null;
    }

    public int G0() {
        return this.Q;
    }

    public b H0() {
        return null;
    }

    public Preference I0(int i) {
        return (Preference) this.M.get(i);
    }

    public int J0() {
        return this.M.size();
    }

    @Override // androidx.preference.Preference
    public void K(boolean z) {
        super.K(z);
        int J0 = J0();
        for (int i = 0; i < J0; i++) {
            I0(i).V(this, z);
        }
    }

    public boolean K0() {
        return true;
    }

    public boolean L0(Preference preference) {
        preference.V(this, y0());
        return true;
    }

    @Override // androidx.preference.Preference
    public void M() {
        super.M();
        this.P = true;
        int J0 = J0();
        for (int i = 0; i < J0; i++) {
            I0(i).M();
        }
    }

    public boolean M0(Preference preference) {
        boolean N0 = N0(preference);
        L();
        return N0;
    }

    public final boolean N0(Preference preference) {
        boolean remove;
        synchronized (this) {
            try {
                preference.W();
                if (preference.s() == this) {
                    preference.a(null);
                }
                remove = this.M.remove(preference);
                if (remove) {
                    String p = preference.p();
                    if (p != null) {
                        this.R.put(p, Long.valueOf(preference.n()));
                        this.S.removeCallbacks(this.T);
                        this.S.post(this.T);
                    }
                    if (this.P) {
                        preference.S();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return remove;
    }

    public void O0(int i) {
        if (i != Integer.MAX_VALUE && !E()) {
            Log.e("PreferenceGroup", getClass().getSimpleName() + " should have a key defined if it contains an expandable preference");
        }
        this.Q = i;
    }

    public void P0(boolean z) {
        this.N = z;
    }

    public void Q0() {
        synchronized (this) {
            Collections.sort(this.M);
        }
    }

    @Override // androidx.preference.Preference
    public void S() {
        super.S();
        this.P = false;
        int J0 = J0();
        for (int i = 0; i < J0; i++) {
            I0(i).S();
        }
    }

    @Override // androidx.preference.Preference
    public void X(Parcelable parcelable) {
        if (parcelable != null && parcelable.getClass().equals(SavedState.class)) {
            SavedState savedState = (SavedState) parcelable;
            this.Q = savedState.a;
            super.X(savedState.getSuperState());
            return;
        }
        super.X(parcelable);
    }

    @Override // androidx.preference.Preference
    public Parcelable Y() {
        return new SavedState(super.Y(), this.Q);
    }

    @Override // androidx.preference.Preference
    public void f(Bundle bundle) {
        super.f(bundle);
        int J0 = J0();
        for (int i = 0; i < J0; i++) {
            I0(i).f(bundle);
        }
    }

    @Override // androidx.preference.Preference
    public void g(Bundle bundle) {
        super.g(bundle);
        int J0 = J0();
        for (int i = 0; i < J0; i++) {
            I0(i).g(bundle);
        }
    }

    /* loaded from: classes.dex */
    public static class SavedState extends Preference.BaseSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new a();
        public int a;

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
            this.a = parcel.readInt();
        }

        @Override // android.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i) {
            super.writeToParcel(parcel, i);
            parcel.writeInt(this.a);
        }

        public SavedState(Parcelable parcelable, int i) {
            super(parcelable);
            this.a = i;
        }
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceGroup(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
