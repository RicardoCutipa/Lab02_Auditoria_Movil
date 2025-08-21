package o;

import android.content.Context;
import android.view.View;
import com.snaptube.ads.nativead.ClickReportHelper;
/* loaded from: classes3.dex */
public final class ob extends ta {
    public boolean d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ob(Context context) {
        super(context);
        cr3.f(context, "context");
    }

    public final void g(boolean z) {
        this.d = z;
    }

    @Override // o.ta, android.view.View.OnClickListener
    public void onClick(View view) {
        if (this.d && !ClickReportHelper.a.j(view)) {
            d(view);
        } else {
            super.onClick(view);
        }
    }
}
