package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Spinner;
import android.widget.SpinnerAdapter;
import o.r26;
/* loaded from: classes.dex */
public class DropDownPreference extends ListPreference {
    public final Context X;
    public final ArrayAdapter Y;
    public Spinner Z;
    public final AdapterView.OnItemSelectedListener f0;

    /* loaded from: classes.dex */
    public class a implements AdapterView.OnItemSelectedListener {
        public a() {
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onItemSelected(AdapterView adapterView, View view, int i, long j) {
            if (i >= 0) {
                String charSequence = DropDownPreference.this.M0()[i].toString();
                if (!charSequence.equals(DropDownPreference.this.N0()) && DropDownPreference.this.b(charSequence)) {
                    DropDownPreference.this.P0(charSequence);
                }
            }
        }

        @Override // android.widget.AdapterView.OnItemSelectedListener
        public void onNothingSelected(AdapterView adapterView) {
        }
    }

    public DropDownPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R$attr.dropdownPreferenceStyle);
    }

    @Override // androidx.preference.Preference
    public void J() {
        super.J();
        this.Y.notifyDataSetChanged();
    }

    @Override // androidx.preference.Preference
    public void P(r26 r26Var) {
        Spinner spinner = (Spinner) r26Var.itemView.findViewById(R$id.spinner);
        this.Z = spinner;
        spinner.setAdapter((SpinnerAdapter) this.Y);
        this.Z.setOnItemSelectedListener(this.f0);
        this.Z.setSelection(R0(N0()));
        super.P(r26Var);
    }

    @Override // androidx.preference.DialogPreference, androidx.preference.Preference
    public void Q() {
        this.Z.performClick();
    }

    public ArrayAdapter Q0() {
        return new ArrayAdapter(this.X, 17367049);
    }

    public int R0(String str) {
        CharSequence[] M0 = M0();
        if (str != null && M0 != null) {
            for (int length = M0.length - 1; length >= 0; length--) {
                if (M0[length].equals(str)) {
                    return length;
                }
            }
            return -1;
        }
        return -1;
    }

    public final void S0() {
        this.Y.clear();
        if (K0() != null) {
            for (CharSequence charSequence : K0()) {
                this.Y.add(charSequence.toString());
            }
        }
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public DropDownPreference(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
        this.f0 = new a();
        this.X = context;
        this.Y = Q0();
        S0();
    }
}
