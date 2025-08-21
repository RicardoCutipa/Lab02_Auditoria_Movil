package o;

import android.app.Activity;
import android.graphics.Bitmap;
import android.view.View;
import android.widget.ImageView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.mixed_list.view.card.BatchAnimViewHolderDelegate;
import com.trello.rxlifecycle.components.RxFragment;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class hd9 extends kq4 implements ca3 {
    public final View C;
    public final /* synthetic */ BatchAnimViewHolderDelegate D;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hd9(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.C = view;
        j24 viewLifecycleOwner = rxFragment.getViewLifecycleOwner();
        cr3.e(viewLifecycleOwner, "fragment.viewLifecycleOwner");
        this.D = new BatchAnimViewHolderDelegate(viewLifecycleOwner, view, 0, 4, null);
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, f70 f70Var) {
        cr3.f(activity, "activity");
        cr3.f(imageView, "startView");
        cr3.f(view, "endView");
        cr3.f(str, "coverUrl");
        cr3.f(f70Var, "downloadEvent");
        this.D.o(activity, imageView, view, str, bitmap, f70Var);
    }

    @Override // o.ca3
    public ImageView v() {
        return this.D.v();
    }
}
