package o;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.CheckBox;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dywx.design.R$attr;
import com.google.android.material.imageview.ShapeableImageView;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
/* loaded from: classes2.dex */
public final class la7 extends androidx.recyclerview.widget.n {

    /* loaded from: classes2.dex */
    public final class a extends RecyclerView.a0 {
        public final Context a;
        public final fs3 b;
        public final /* synthetic */ la7 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(la7 la7Var, Context context, fs3 fs3Var) {
            super(fs3Var.b());
            cr3.f(context, "context");
            cr3.f(fs3Var, "binding");
            this.c = la7Var;
            this.a = context;
            this.b = fs3Var;
        }

        public final void O(PhotoInfo photoInfo) {
            int i;
            if (photoInfo == null) {
                return;
            }
            CheckBox checkBox = this.b.b;
            cr3.e(checkBox, "binding.cbBottom");
            if (photoInfo.isChecked()) {
                i = 0;
            } else {
                i = 8;
            }
            checkBox.setVisibility(i);
            this.b.b.setChecked(photoInfo.isChecked());
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            ColorDrawable colorDrawable = new ColorDrawable(ry1.b(appContext, R$attr.grayWeakColor, R$color.gray_weak));
            ShapeableImageView shapeableImageView = this.b.c;
            cr3.e(shapeableImageView, "binding.ivPhotoBottom");
            ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(this.b.b()).y(photoInfo.getPhotoPath()).f0(colorDrawable)).m(R$drawable.ic_photo_failed)).J0(new zx2(shapeableImageView, photoInfo.getPhotoPath())).c()).H0(this.b.c);
            int adapterPosition = getAdapterPosition();
            if (adapterPosition == 0) {
                ShapeableImageView shapeableImageView2 = this.b.c;
                cr3.e(shapeableImageView2, "binding.ivPhotoBottom");
                r92.j(shapeableImageView2);
            } else if (adapterPosition == this.c.getItemCount() - 1) {
                ShapeableImageView shapeableImageView3 = this.b.c;
                cr3.e(shapeableImageView3, "binding.ivPhotoBottom");
                r92.i(shapeableImageView3);
            } else if (Math.abs(this.b.c.getScaleX() - 0.85f) <= 0.01f) {
                ShapeableImageView shapeableImageView4 = this.b.c;
                cr3.e(shapeableImageView4, "binding.ivPhotoBottom");
                r92.f(shapeableImageView4);
            }
        }
    }

    public la7() {
        super(new up5());
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        PhotoInfo photoInfo = (PhotoInfo) getItem(i);
        if (a0Var instanceof a) {
            ((a) a0Var).O(photoInfo);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        fs3 c = fs3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(c, "inflate(LayoutInflater.f….context), parent, false)");
        Context context = viewGroup.getContext();
        cr3.e(context, "parent.context");
        return new a(this, context, c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        cr3.f(a0Var, "holder");
        cr3.f(list, "payloads");
        PhotoInfo photoInfo = (PhotoInfo) getItem(i);
        if (a0Var instanceof a) {
            ((a) a0Var).O(photoInfo);
        }
    }
}
