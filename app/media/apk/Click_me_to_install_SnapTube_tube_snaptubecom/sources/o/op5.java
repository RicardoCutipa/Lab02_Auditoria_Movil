package o;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoItemData;
import com.dayuwuxian.clean.util.AppUtil;
import com.dywx.design.R$attr;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.config.GlobalConfig;
import java.math.BigDecimal;
import java.util.List;
import o.op5;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class op5 extends androidx.recyclerview.widget.n {
    public static final a e = new a(null);
    public static final int f = -1;
    public static final int g = 1;
    public static final int h = 2;
    public final b c;
    public int d;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public final int a() {
            return op5.g;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i, PhotoInfo photoInfo);

        void b(int i, PhotoInfo photoInfo);

        void c(int i, PhotoHeader photoHeader);
    }

    /* loaded from: classes2.dex */
    public final class c extends RecyclerView.a0 {
        public final as3 a;
        public final /* synthetic */ op5 b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(final op5 op5Var, as3 as3Var) {
            super(as3Var.q());
            cr3.f(as3Var, "binding");
            this.b = op5Var;
            this.a = as3Var;
            as3Var.y.setOnClickListener(new View.OnClickListener() { // from class: o.pp5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    op5.c.P(op5.c.this, op5Var, view);
                }
            });
        }

        public static final void P(c cVar, op5 op5Var, View view) {
            cr3.f(cVar, "this$0");
            cr3.f(op5Var, "this$1");
            PhotoHeader I = cVar.a.I();
            if (I != null && view.isPressed()) {
                op5Var.o().c(cVar.getAdapterPosition(), I);
            }
        }

        public final void Q(PhotoHeader photoHeader) {
            if (photoHeader == null) {
                return;
            }
            as3 as3Var = this.a;
            op5 op5Var = this.b;
            as3Var.L(photoHeader);
            as3Var.A.setText(photoHeader.getTag());
            as3Var.z.setText(AppUtil.m(new BigDecimal(photoHeader.getAllSize())));
            as3Var.y.setImageResource(op5Var.p(photoHeader));
        }
    }

    /* loaded from: classes2.dex */
    public final class d extends RecyclerView.a0 {
        public final Context a;
        public final yr3 b;
        public final /* synthetic */ op5 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final op5 op5Var, Context context, yr3 yr3Var) {
            super(yr3Var.q());
            cr3.f(context, "context");
            cr3.f(yr3Var, "binding");
            this.c = op5Var;
            this.a = context;
            this.b = yr3Var;
            ib8.b(yr3Var.y, jk1.b(GlobalConfig.getAppContext(), 8));
            yr3Var.y.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.qp5
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    op5.d.Q(op5.d.this, op5Var, compoundButton, z);
                }
            });
            yr3Var.q().setOnClickListener(new View.OnClickListener() { // from class: o.rp5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    op5.d.R(op5.d.this, op5Var, view);
                }
            });
        }

        public static final void Q(d dVar, op5 op5Var, CompoundButton compoundButton, boolean z) {
            cr3.f(dVar, "this$0");
            cr3.f(op5Var, "this$1");
            PhotoInfo I = dVar.b.I();
            if (I != null && compoundButton.isPressed()) {
                op5Var.o().a(dVar.getAdapterPosition(), I);
            }
        }

        public static final void R(d dVar, op5 op5Var, View view) {
            cr3.f(dVar, "this$0");
            cr3.f(op5Var, "this$1");
            PhotoInfo I = dVar.b.I();
            if (I != null) {
                op5Var.o().b(dVar.getAdapterPosition(), I);
            }
        }

        public final void S(PhotoInfo photoInfo) {
            boolean z;
            if (photoInfo == null) {
                return;
            }
            yr3 yr3Var = this.b;
            yr3Var.L(photoInfo);
            Uri parse = Uri.parse(photoInfo.getUri());
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            ((hi6) ((hi6) com.bumptech.glide.a.w(this.b.q()).u(parse).f0(new ColorDrawable(ry1.b(appContext, R$attr.grayWeakColor, R$color.gray_weak)))).m(R$drawable.ic_photo_failed)).H0(yr3Var.A);
            yr3Var.y.setChecked(photoInfo.isChecked());
            yr3Var.B.setText(AppUtil.m(new BigDecimal(photoInfo.getPhotoSize())));
            TextView textView = yr3Var.z;
            cr3.e(textView, "label");
            int i = 0;
            if (photoInfo.isBest() && photoInfo.getPhotoType() == GarbageType.TYPE_DUPLICATE_PHOTO_JUNK) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                i = 8;
            }
            textView.setVisibility(i);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public op5(b bVar) {
        super(new xp5());
        cr3.f(bVar, "callback");
        this.c = bVar;
        this.d = -1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        if (i == -1) {
            return f;
        }
        if (i >= 0 && i < getItemCount()) {
            if (((PhotoItemData) getItem(i)).getData() instanceof PhotoHeader) {
                return g;
            }
            return h;
        }
        return f;
    }

    public final b o() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        PhotoItemData photoItemData = (PhotoItemData) getItem(i);
        if (a0Var instanceof c) {
            Object data = photoItemData.getData();
            cr3.d(data, "null cannot be cast to non-null type com.dayuwuxian.clean.bean.PhotoHeader");
            ((c) a0Var).Q((PhotoHeader) data);
        } else if (a0Var instanceof d) {
            Object data2 = photoItemData.getData();
            cr3.d(data2, "null cannot be cast to non-null type com.dayuwuxian.clean.bean.PhotoInfo");
            ((d) a0Var).S((PhotoInfo) data2);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        if (i == g) {
            as3 J = as3.J(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
            cr3.e(J, "inflate(LayoutInflater.f….context), parent, false)");
            return new c(this, J);
        }
        yr3 J2 = yr3.J(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(J2, "inflate(LayoutInflater.f….context), parent, false)");
        ViewGroup.LayoutParams layoutParams = J2.q().getLayoutParams();
        int b2 = jk1.b(viewGroup.getContext(), 4);
        int b3 = jk1.b(viewGroup.getContext(), 8);
        Context context = viewGroup.getContext();
        cr3.e(context, "parent.context");
        int d2 = ((r92.d(context) - (b2 * 2)) - (b3 * 2)) / 3;
        layoutParams.width = d2;
        layoutParams.height = d2;
        J2.q().setLayoutParams(layoutParams);
        Context context2 = viewGroup.getContext();
        cr3.e(context2, "parent.context");
        return new d(this, context2, J2);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.a0 a0Var) {
        int adapterPosition;
        cr3.f(a0Var, "holder");
        super.onViewAttachedToWindow(a0Var);
        if ((a0Var instanceof c) && (adapterPosition = ((c) a0Var).getAdapterPosition()) == this.d) {
            bindViewHolder(a0Var, adapterPosition);
        }
    }

    public final int p(PhotoHeader photoHeader) {
        if (photoHeader.isSelectAll()) {
            return com.snaptube.premium.base.ui.R$drawable.ic_check;
        }
        if (photoHeader.getSelectAmount() <= 0) {
            return com.snaptube.premium.base.ui.R$drawable.ic_check_unselected;
        }
        return R$drawable.ic_part_selected;
    }

    public final int q(int i) {
        if (i < 0 || i >= getItemCount() - 1) {
            return -1;
        }
        int i2 = i + 1;
        while (getItemViewType(i2) != g) {
            i2++;
            if (i2 == getItemCount()) {
                return -1;
            }
        }
        return i2;
    }

    public final int r(int i) {
        if (i < 0 || i >= getItemCount()) {
            return -1;
        }
        while (getItemViewType(i) != g) {
            i--;
            if (i < 0) {
                return -1;
            }
        }
        return i;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        cr3.f(a0Var, "holder");
        cr3.f(list, "payloads");
        PhotoItemData photoItemData = (PhotoItemData) getItem(i);
        if (a0Var instanceof c) {
            c cVar = (c) a0Var;
            Object data = photoItemData.getData();
            cVar.Q(data instanceof PhotoHeader ? (PhotoHeader) data : null);
        } else if (a0Var instanceof d) {
            d dVar = (d) a0Var;
            Object data2 = photoItemData.getData();
            dVar.S(data2 instanceof PhotoInfo ? (PhotoInfo) data2 : null);
        }
    }
}
