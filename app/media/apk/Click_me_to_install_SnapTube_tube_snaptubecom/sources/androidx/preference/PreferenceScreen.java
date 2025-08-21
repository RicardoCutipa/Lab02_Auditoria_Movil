package androidx.preference;

import android.content.Context;
import android.util.AttributeSet;
import androidx.annotation.RestrictTo;
import androidx.preference.c;
import o.na8;
/* loaded from: classes.dex */
public final class PreferenceScreen extends PreferenceGroup {
    public boolean U;

    @RestrictTo({RestrictTo.Scope.LIBRARY_GROUP})
    public PreferenceScreen(Context context, AttributeSet attributeSet) {
        super(context, attributeSet, na8.a(context, R$attr.preferenceScreenStyle, 16842891));
        this.U = true;
    }

    @Override // androidx.preference.PreferenceGroup
    public boolean K0() {
        return false;
    }

    @Override // androidx.preference.Preference
    public void Q() {
        c.b e;
        if (o() == null && m() == null && J0() != 0 && (e = y().e()) != null) {
            e.O0(this);
        }
    }

    public boolean R0() {
        return this.U;
    }
}
