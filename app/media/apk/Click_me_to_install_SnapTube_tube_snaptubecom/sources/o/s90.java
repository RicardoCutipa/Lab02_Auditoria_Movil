package o;

import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.batch_download.BatchVideoSelectManager;
/* loaded from: classes3.dex */
public class s90 extends x17 {
    public s90(BatchVideoSelectManager batchVideoSelectManager, wu4 wu4Var) {
        super(batchVideoSelectManager, wu4Var);
    }

    @Override // o.x17
    public void f(View view, boolean z) {
        if (view != null) {
            if (z) {
                view.setBackgroundColor(view.getContext().getResources().getColor(R.color.background_block_selected_color));
            } else {
                view.setBackgroundDrawable(view.getContext().getResources().getDrawable(R.drawable.selector_card_background));
            }
        }
    }
}
