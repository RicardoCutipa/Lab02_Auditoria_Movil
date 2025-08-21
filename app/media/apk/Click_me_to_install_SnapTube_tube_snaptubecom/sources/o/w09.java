package o;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseSectionQuickAdapter;
import com.dayuwuxian.clean.R$color;
import com.dayuwuxian.clean.R$id;
import com.dayuwuxian.clean.bean.SpecialItem;
import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.premium.base.ui.R$drawable;
import com.wandoujia.base.config.GlobalConfig;
import java.math.BigDecimal;
import java.util.List;
/* loaded from: classes2.dex */
public class w09 extends BaseSectionQuickAdapter<x09, BaseViewHolder> {
    public boolean a;
    public ColorDrawable b;

    public w09(int i, int i2, List list) {
        super(i, i2, list);
        this.b = new ColorDrawable(ContextCompat.getColor(GlobalConfig.getAppContext(), R$color.place_holder_whats_app));
        addChildClickViewIds(R$id.ll_check_container);
        addChildClickViewIds(R$id.ll_header_check_container);
        addChildClickViewIds(R$id.iv_list_check);
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(BaseViewHolder baseViewHolder, x09 x09Var) {
        int i;
        int i2;
        if (this.a) {
            BaseViewHolder text = baseViewHolder.setVisible(R$id.iv_item_list_flag, TextUtils.equals(((SpecialItem) x09Var.e().a()).getType(), "Video")).setText(R$id.tv_item_list_size, AppUtil.m(new BigDecimal(((SpecialItem) x09Var.e().a()).getSize())));
            int i3 = R$id.iv_list_check;
            if (x09Var.e().b()) {
                i2 = R$drawable.ic_check;
            } else {
                i2 = com.dayuwuxian.clean.R$drawable.ic_uncheck;
            }
            text.setImageResource(i3, i2);
            com.bumptech.glide.a.v(baseViewHolder.itemView.getContext()).y(((SpecialItem) x09Var.e().a()).getPath()).a(xi6.A0(this.b).f0(this.b)).H0((ImageView) baseViewHolder.getView(R$id.iv_list_image));
            return;
        }
        BaseViewHolder text2 = baseViewHolder.setText(R$id.tv_list_size, AppUtil.m(new BigDecimal(((SpecialItem) x09Var.e().a()).getSize()))).setText(R$id.tv_list_title, di2.D(((SpecialItem) x09Var.e().a()).getPath()));
        int i4 = R$id.iv_list_check;
        if (x09Var.e().b()) {
            i = R$drawable.ic_check;
        } else {
            i = com.dayuwuxian.clean.R$drawable.ic_uncheck;
        }
        text2.setImageResource(i4, i);
        com.bumptech.glide.a.v(baseViewHolder.itemView.getContext()).w(Integer.valueOf(q(((SpecialItem) x09Var.e().a()).getType()))).a(xi6.A0(this.b).f0(this.b)).H0((ImageView) baseViewHolder.getView(R$id.iv_list_icon));
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: n */
    public void convert(BaseViewHolder baseViewHolder, x09 x09Var, List list) {
        int i;
        super.convert(baseViewHolder, x09Var, list);
        int i2 = R$id.iv_list_check;
        if (x09Var.e().b()) {
            i = R$drawable.ic_check;
        } else {
            i = com.dayuwuxian.clean.R$drawable.ic_uncheck;
        }
        baseViewHolder.setImageResource(i2, i);
    }

    @Override // com.chad.library.adapter.base.BaseSectionQuickAdapter
    /* renamed from: o */
    public void convertHeader(BaseViewHolder baseViewHolder, x09 x09Var) {
        int i;
        int i2;
        RecyclerView.m mVar = (RecyclerView.m) baseViewHolder.itemView.getLayoutParams();
        Context context = baseViewHolder.itemView.getContext();
        int i3 = 16;
        int i4 = 8;
        if (this.a) {
            i = 8;
        } else {
            i = 16;
        }
        ((ViewGroup.MarginLayoutParams) mVar).rightMargin = jk1.b(context, i);
        RecyclerView.m mVar2 = (RecyclerView.m) baseViewHolder.itemView.getLayoutParams();
        Context context2 = baseViewHolder.itemView.getContext();
        if (this.a) {
            i3 = 8;
        }
        ((ViewGroup.MarginLayoutParams) mVar2).topMargin = jk1.b(context2, i3);
        RecyclerView.m mVar3 = (RecyclerView.m) baseViewHolder.itemView.getLayoutParams();
        Context context3 = baseViewHolder.itemView.getContext();
        if (!this.a) {
            i4 = 0;
        }
        ((ViewGroup.MarginLayoutParams) mVar3).bottomMargin = jk1.b(context3, i4);
        BaseViewHolder text = baseViewHolder.setText(R$id.tv_header_date, x09Var.b()).setText(R$id.tv_header_size, AppUtil.m(new BigDecimal(x09Var.d())));
        int i5 = R$id.iv_header_check;
        if (x09Var.f()) {
            i2 = R$drawable.ic_check;
        } else {
            i2 = com.dayuwuxian.clean.R$drawable.ic_uncheck;
        }
        text.setImageResource(i5, i2);
        baseViewHolder.itemView.requestLayout();
    }

    @Override // com.chad.library.adapter.base.BaseSectionQuickAdapter
    /* renamed from: p */
    public void convertHeader(BaseViewHolder baseViewHolder, x09 x09Var, List list) {
        int i;
        super.convertHeader(baseViewHolder, x09Var, list);
        int i2 = R$id.iv_header_check;
        if (x09Var.f()) {
            i = R$drawable.ic_check;
        } else {
            i = com.dayuwuxian.clean.R$drawable.ic_uncheck;
        }
        baseViewHolder.setImageResource(i2, i);
    }

    public final int q(String str) {
        if (TextUtils.equals(str, "Audio")) {
            return com.dayuwuxian.clean.R$drawable.ic_music_special;
        }
        if (TextUtils.equals(str, "Video")) {
            return com.dayuwuxian.clean.R$drawable.ic_video_special;
        }
        if (TextUtils.equals(str, "Documents")) {
            return com.dayuwuxian.clean.R$drawable.ic_document_special;
        }
        if (TextUtils.equals(str, "Images")) {
            return com.dayuwuxian.clean.R$drawable.ic_photo_special;
        }
        if (TextUtils.equals(str, "Stickers")) {
            return com.dayuwuxian.clean.R$drawable.ic_sticker_special;
        }
        if (TextUtils.equals(str, "VoiceNotes")) {
            return com.dayuwuxian.clean.R$drawable.ic_voice_note_special;
        }
        return com.dayuwuxian.clean.R$drawable.ic_voice_note_special;
    }

    public void r(boolean z) {
        this.a = z;
    }
}
