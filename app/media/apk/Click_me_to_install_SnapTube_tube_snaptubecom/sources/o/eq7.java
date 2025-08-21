package o;

import android.text.Editable;
/* loaded from: classes2.dex */
public abstract class eq7 {
    public static final Editable a(String str) {
        cr3.f(str, "<this>");
        Editable newEditable = Editable.Factory.getInstance().newEditable(str);
        cr3.e(newEditable, "getInstance().newEditable(this)");
        return newEditable;
    }
}
