package androidx.preference;

import android.content.Context;
import android.text.TextUtils;
import androidx.preference.Preference;
import androidx.room.RoomDatabase;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import o.r26;
/* loaded from: classes.dex */
public final class a {
    public final androidx.preference.b a;
    public final Context b;
    public boolean c = false;

    /* renamed from: androidx.preference.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0034a implements Preference.c {
        public final /* synthetic */ PreferenceGroup a;

        public C0034a(PreferenceGroup preferenceGroup) {
            this.a = preferenceGroup;
        }

        @Override // androidx.preference.Preference.c
        public boolean a(Preference preference) {
            this.a.O0(Integer.MAX_VALUE);
            a.this.a.f(preference);
            this.a.H0();
            return true;
        }
    }

    /* loaded from: classes.dex */
    public static class b extends Preference {
        public long M;

        public b(Context context, List list, long j) {
            super(context);
            D0();
            E0(list);
            this.M = j + 1000000;
        }

        public final void D0() {
            p0(R$layout.expand_button);
            m0(R$drawable.ic_arrow_down_24dp);
            v0(R$string.expand_button_title);
            s0(RoomDatabase.MAX_BIND_PARAMETER_CNT);
        }

        public final void E0(List list) {
            ArrayList arrayList = new ArrayList();
            Iterator it2 = list.iterator();
            CharSequence charSequence = null;
            while (it2.hasNext()) {
                Preference preference = (Preference) it2.next();
                CharSequence C = preference.C();
                boolean z = preference instanceof PreferenceGroup;
                if (z && !TextUtils.isEmpty(C)) {
                    arrayList.add((PreferenceGroup) preference);
                }
                if (arrayList.contains(preference.s())) {
                    if (z) {
                        arrayList.add((PreferenceGroup) preference);
                    }
                } else if (!TextUtils.isEmpty(C)) {
                    if (charSequence == null) {
                        charSequence = C;
                    } else {
                        charSequence = j().getString(R$string.summary_collapsed_preference_list, charSequence, C);
                    }
                }
            }
            u0(charSequence);
        }

        @Override // androidx.preference.Preference
        public void P(r26 r26Var) {
            super.P(r26Var);
            r26Var.R(false);
        }

        @Override // androidx.preference.Preference
        public long n() {
            return this.M;
        }
    }

    public a(PreferenceGroup preferenceGroup, androidx.preference.b bVar) {
        this.a = bVar;
        this.b = preferenceGroup.j();
    }

    public final b a(PreferenceGroup preferenceGroup, List list) {
        b bVar = new b(this.b, list, preferenceGroup.n());
        bVar.r0(new C0034a(preferenceGroup));
        return bVar;
    }

    public final List b(PreferenceGroup preferenceGroup) {
        boolean z;
        this.c = false;
        if (preferenceGroup.G0() != Integer.MAX_VALUE) {
            z = true;
        } else {
            z = false;
        }
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int J0 = preferenceGroup.J0();
        int i = 0;
        for (int i2 = 0; i2 < J0; i2++) {
            Preference I0 = preferenceGroup.I0(i2);
            if (I0.I()) {
                if (z && i >= preferenceGroup.G0()) {
                    arrayList2.add(I0);
                } else {
                    arrayList.add(I0);
                }
                if (!(I0 instanceof PreferenceGroup)) {
                    i++;
                } else {
                    PreferenceGroup preferenceGroup2 = (PreferenceGroup) I0;
                    if (preferenceGroup2.K0()) {
                        List<Preference> b2 = b(preferenceGroup2);
                        if (z && this.c) {
                            throw new IllegalArgumentException("Nested expand buttons are not supported!");
                        }
                        for (Preference preference : b2) {
                            if (z && i >= preferenceGroup.G0()) {
                                arrayList2.add(preference);
                            } else {
                                arrayList.add(preference);
                            }
                            i++;
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (z && i > preferenceGroup.G0()) {
            arrayList.add(a(preferenceGroup, arrayList2));
        }
        this.c |= z;
        return arrayList;
    }

    public List c(PreferenceGroup preferenceGroup) {
        return b(preferenceGroup);
    }

    public boolean d(Preference preference) {
        if (!(preference instanceof PreferenceGroup) && !this.c) {
            return false;
        }
        this.a.f(preference);
        return true;
    }
}
