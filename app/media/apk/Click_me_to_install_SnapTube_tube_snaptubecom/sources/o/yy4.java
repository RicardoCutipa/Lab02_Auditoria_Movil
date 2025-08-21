package o;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.mixed_list.view.card.BatchAnimViewHolderDelegate;
import com.trello.rxlifecycle.components.RxFragment;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class yy4 extends kq4 implements ca3 {
    public final /* synthetic */ BatchAnimViewHolderDelegate C;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public yy4(@NotNull RxFragment rxFragment, @NotNull View view, @Nullable vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        this.C = new BatchAnimViewHolderDelegate(rxFragment, view, 0, 4, null);
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        this.C.o(activity, imageView, view, str, bitmap, f70Var);
    }

    @Override // o.ca3
    public ImageView v() {
        return this.C.v();
    }
}
