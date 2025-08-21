package o;

import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.snaptube.mixed_list.R$drawable;
import com.wandoujia.feedback.R$id;
import com.wandoujia.feedback.R$layout;
/* loaded from: classes4.dex */
public final class cp4 extends BaseQuickAdapter {
    public cp4() {
        super(R$layout.item_layout_media_thumbnail, null, 2, null);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(BaseViewHolder baseViewHolder, bp4 bp4Var) {
        int i;
        cr3.f(baseViewHolder, "holder");
        cr3.f(bp4Var, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_thumbnail);
        hi6 y = com.bumptech.glide.a.v(imageView.getContext()).y(bp4Var.a());
        int i2 = R$drawable.shape_placeholder_default;
        ((hi6) ((hi6) ((hi6) y.e0(i2)).m(i2)).c()).H0(imageView);
        View view = baseViewHolder.getView(R$id.iv_label);
        if (bp4Var.b()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
    }
}
