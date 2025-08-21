package androidx.preference;

import android.content.Context;
import android.os.Build;
import android.util.AttributeSet;
import o.e3;
import o.na8;
import o.r26;
/* loaded from: classes.dex */
public class PreferenceCategory extends PreferenceGroup {
    public PreferenceCategory(Context context, AttributeSet attributeSet, int i, int i2) {
        super(context, attributeSet, i, i2);
    }

    @Override // androidx.preference.Preference
    public boolean F() {
        return false;
    }

    @Override // androidx.preference.Preference
    public void P(r26 r26Var) {
        super.P(r26Var);
        if (Build.VERSION.SDK_INT >= 28) {
            r26Var.itemView.setAccessibilityHeading(true);
        }
    }

    @Override // androidx.preference.Preference
    public void U(e3 e3Var) {
        e3.c r;
        super.U(e3Var);
        if (Build.VERSION.SDK_INT >= 28 || (r = e3Var.r()) == null) {
            return;
        }
        e3Var.h0(e3.c.f(r.c(), r.d(), r.a(), r.b(), true, r.e()));
    }

    @Override // androidx.preference.Preference
    public boolean y0() {
        return !super.F();
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet, int i) {
        this(context, attributeSet, i, 0);
    }

    public PreferenceCategory(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, na8.a(context, R$attr.preferenceCategoryStyle, 16842892));
    }
}
