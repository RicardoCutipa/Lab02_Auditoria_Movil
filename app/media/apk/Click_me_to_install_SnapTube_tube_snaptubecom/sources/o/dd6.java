package o;

import android.view.View;
import androidx.appcompat.widget.AppCompatImageButton;
/* loaded from: classes4.dex */
public final class dd6 implements es8 {
    public final AppCompatImageButton a;

    public dd6(AppCompatImageButton appCompatImageButton) {
        this.a = appCompatImageButton;
    }

    public static dd6 a(View view) {
        if (view != null) {
            return new dd6((AppCompatImageButton) view);
        }
        throw new NullPointerException("rootView");
    }

    public AppCompatImageButton b() {
        return this.a;
    }
}
