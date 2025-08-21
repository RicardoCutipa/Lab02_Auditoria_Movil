package o;

import android.content.Context;
import com.google.android.material.internal.CheckableImageButton;
import com.google.android.material.textfield.TextInputLayout;
/* loaded from: classes2.dex */
public abstract class n32 {
    public TextInputLayout a;
    public Context b;
    public CheckableImageButton c;

    public n32(TextInputLayout textInputLayout) {
        this.a = textInputLayout;
        this.b = textInputLayout.getContext();
        this.c = textInputLayout.getEndIconView();
    }

    public abstract void a();

    public boolean b(int i) {
        return true;
    }

    public boolean d() {
        return false;
    }

    public void c(boolean z) {
    }
}
