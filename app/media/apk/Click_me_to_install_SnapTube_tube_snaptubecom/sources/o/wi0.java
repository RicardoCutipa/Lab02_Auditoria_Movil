package o;

import android.view.View;
import com.phoenix.card.models.CardViewModel;
import java.util.List;
/* loaded from: classes3.dex */
public abstract /* synthetic */ class wi0 {
    public static boolean a(CardViewModel cardViewModel, View view) {
        List d = cardViewModel.d(view);
        if (d != null && !d.isEmpty()) {
            return true;
        }
        return false;
    }
}
