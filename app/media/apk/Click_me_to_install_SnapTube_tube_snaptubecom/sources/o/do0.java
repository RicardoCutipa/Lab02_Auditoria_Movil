package o;

import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.plugin.extension.nonlifecycle.root.ChooseFormatViewModel;
import com.snaptube.premium.activity.ChooseFormatActivity;
/* loaded from: classes3.dex */
public abstract class do0 {
    public static final void a(ChooseFormatViewModel chooseFormatViewModel, Context context, boolean z) {
        if (chooseFormatViewModel == null) {
            FragmentActivity c = g6.c(context);
            if (c instanceof ChooseFormatActivity) {
                ((ChooseFormatActivity) c).finish();
            }
        } else if (chooseFormatViewModel.I()) {
        } else {
            if (z) {
                chooseFormatViewModel.x();
            } else {
                chooseFormatViewModel.v();
            }
        }
    }
}
