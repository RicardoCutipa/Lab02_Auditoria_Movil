package o;

import android.widget.ImageView;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.bean.BatteryAppBean;
import com.snaptube.premium.base.ui.R$drawable;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes2.dex */
public class v80 extends BaseQuickAdapter {
    public v80(int i) {
        super(i);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(BaseViewHolder baseViewHolder, BatteryAppBean batteryAppBean) {
        int i;
        BaseViewHolder text = baseViewHolder.setText(R$id.tv_item_fragment_battery_list_title, batteryAppBean.getTitle());
        int i2 = R$id.iv_item_fragment_battery_list_check;
        if (batteryAppBean.isCheck()) {
            i = R$drawable.ic_check;
        } else {
            i = com.dayuwuxian.clean.R$drawable.ic_uncheck;
        }
        text.setImageResource(i2, i);
        com.bumptech.glide.a.v(baseViewHolder.itemView.getContext()).x(batteryAppBean.getIconBean()).H0((ImageView) baseViewHolder.findView(R$id.iv_item_fragment_battery_list_icon));
    }

    public List n() {
        ArrayList arrayList = new ArrayList(getData().size());
        for (BatteryAppBean batteryAppBean : getData()) {
            if (batteryAppBean.isCheck()) {
                arrayList.add(batteryAppBean);
            }
        }
        return arrayList;
    }

    public void o(boolean z) {
        for (BatteryAppBean batteryAppBean : getData()) {
            batteryAppBean.setCheck(z);
        }
        notifyDataSetChanged();
    }
}
