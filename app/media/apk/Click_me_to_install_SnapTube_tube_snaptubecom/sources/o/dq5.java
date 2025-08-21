package o;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoResultModel$PhotoItem;
import com.dywx.design.R$attr;
import com.google.android.material.imageview.ShapeableImageView;
import com.snaptube.ktx.view.ViewKt;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.config.GlobalConfig;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import o.dq5;
import o.fd6;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class dq5 extends androidx.recyclerview.widget.n {
    public static final a e = new a(null);
    public b c;
    public final Map d;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a(int i, PhotoResultModel$PhotoItem photoResultModel$PhotoItem);
    }

    /* loaded from: classes2.dex */
    public static final class c extends g.f {
        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: a */
        public boolean areContentsTheSame(PhotoResultModel$PhotoItem photoResultModel$PhotoItem, PhotoResultModel$PhotoItem photoResultModel$PhotoItem2) {
            cr3.f(photoResultModel$PhotoItem, "oldItem");
            cr3.f(photoResultModel$PhotoItem2, "newItem");
            return photoResultModel$PhotoItem.isSameContent(photoResultModel$PhotoItem2);
        }

        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: b */
        public boolean areItemsTheSame(PhotoResultModel$PhotoItem photoResultModel$PhotoItem, PhotoResultModel$PhotoItem photoResultModel$PhotoItem2) {
            cr3.f(photoResultModel$PhotoItem, "oldItem");
            cr3.f(photoResultModel$PhotoItem2, "newItem");
            if (photoResultModel$PhotoItem.getPhotoType() == photoResultModel$PhotoItem2.getPhotoType()) {
                return true;
            }
            return false;
        }
    }

    /* loaded from: classes2.dex */
    public final class d extends RecyclerView.a0 {
        public final cs3 a;
        public final List b;
        public final /* synthetic */ dq5 c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(final dq5 dq5Var, cs3 cs3Var) {
            super(cs3Var.q());
            cr3.f(cs3Var, "binding");
            this.c = dq5Var;
            this.a = cs3Var;
            this.b = vu0.m(cs3Var.A, cs3Var.B, cs3Var.C, cs3Var.D);
            cs3Var.q().setOnClickListener(new View.OnClickListener() { // from class: o.eq5
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    dq5.d.P(dq5.d.this, dq5Var, view);
                }
            });
        }

        public static final void P(d dVar, dq5 dq5Var, View view) {
            b m;
            cr3.f(dVar, "this$0");
            cr3.f(dq5Var, "this$1");
            PhotoResultModel$PhotoItem I = dVar.a.I();
            if (I != null && (m = dq5Var.m()) != null) {
                m.a(dVar.getAdapterPosition(), I);
            }
        }

        public final void Q(PhotoResultModel$PhotoItem photoResultModel$PhotoItem) {
            cr3.f(photoResultModel$PhotoItem, "info");
            this.a.L(photoResultModel$PhotoItem);
            cs3 cs3Var = this.a;
            cs3Var.G.setText(cs3Var.q().getContext().getString(photoResultModel$PhotoItem.getPhotoType().getTitleStrId()));
            this.a.z.setImageResource(photoResultModel$PhotoItem.getPhotoType().getIconId());
            cs3 cs3Var2 = this.a;
            ImageView imageView = cs3Var2.z;
            Context context = cs3Var2.q().getContext();
            cr3.e(context, "binding.root.context");
            imageView.setColorFilter(ry1.b(context, R$attr.contentSoftColor, R$color.content_soft));
            if (photoResultModel$PhotoItem.getScanStatus() == 2) {
                if (photoResultModel$PhotoItem.isEmpty()) {
                    R(photoResultModel$PhotoItem);
                    return;
                } else {
                    S(photoResultModel$PhotoItem);
                    return;
                }
            }
            U(photoResultModel$PhotoItem);
        }

        public final void R(PhotoResultModel$PhotoItem photoResultModel$PhotoItem) {
            X(16);
            Z(false);
            this.a.F.setText(r92.m(photoResultModel$PhotoItem.getContentInfo().getFirst().intValue()));
        }

        public final void S(PhotoResultModel$PhotoItem photoResultModel$PhotoItem) {
            X(16);
            Z(true);
            W(photoResultModel$PhotoItem, true, photoResultModel$PhotoItem.getPhotoType().getType());
            this.a.F.setText(r92.m(photoResultModel$PhotoItem.getContentInfo().getFirst().intValue()));
        }

        public final void U(PhotoResultModel$PhotoItem photoResultModel$PhotoItem) {
            X(1);
            W(photoResultModel$PhotoItem, false, photoResultModel$PhotoItem.getPhotoType().getType());
            TextView textView = this.a.F;
            cr3.e(textView, "binding.photoSizeTv");
            textView.setVisibility(8);
            ImageView imageView = this.a.y;
            cr3.e(imageView, "binding.arrowIv");
            imageView.setVisibility(8);
        }

        public final boolean V(int i, int i2) {
            if ((i & i2) != 0) {
                return true;
            }
            return false;
        }

        public final void W(PhotoResultModel$PhotoItem photoResultModel$PhotoItem, boolean z, GarbageType garbageType) {
            List<PhotoInfo> previewList = photoResultModel$PhotoItem.getPreviewList();
            int i = 0;
            if (previewList.isEmpty() && z) {
                Z(false);
                return;
            }
            Z(true);
            Y(previewList.size(), z);
            for (Object obj : previewList) {
                int i2 = i + 1;
                if (i < 0) {
                    vu0.s();
                }
                Context appContext = GlobalConfig.getAppContext();
                cr3.e(appContext, "getAppContext()");
                ((hi6) ((hi6) com.bumptech.glide.a.w(this.a.q()).y(((PhotoInfo) obj).getPhotoPath()).f0(new ColorDrawable(ry1.b(appContext, R$attr.grayWeakColor, R$color.gray_weak)))).m(R$drawable.ic_photo_failed)).H0((ImageView) this.b.get(i));
                Object obj2 = this.b.get(i);
                cr3.e(obj2, "imageViewList[index]");
                r92.f((ShapeableImageView) obj2);
                if (i == previewList.size() - 1) {
                    Object obj3 = this.b.get(i);
                    cr3.e(obj3, "imageViewList[index]");
                    r92.i((ShapeableImageView) obj3);
                }
                if (i == 0) {
                    Object obj4 = this.b.get(i);
                    cr3.e(obj4, "imageViewList[index]");
                    r92.j((ShapeableImageView) obj4);
                }
                i = i2;
            }
        }

        public final void X(int i) {
            int i2;
            int i3;
            ProgressBar progressBar = this.a.E;
            cr3.e(progressBar, "binding.photoPb");
            int i4 = 8;
            if (V(i, 1)) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            progressBar.setVisibility(i2);
            TextView textView = this.a.F;
            cr3.e(textView, "binding.photoSizeTv");
            if (V(i, 16)) {
                i3 = 0;
            } else {
                i3 = 8;
            }
            textView.setVisibility(i3);
            ImageView imageView = this.a.y;
            cr3.e(imageView, "binding.arrowIv");
            if (V(i, 16)) {
                i4 = 0;
            }
            imageView.setVisibility(i4);
        }

        public final void Y(int i, boolean z) {
            float f;
            int i2 = 0;
            for (Object obj : this.b) {
                int i3 = i2 + 1;
                if (i2 < 0) {
                    vu0.s();
                }
                ShapeableImageView shapeableImageView = (ShapeableImageView) obj;
                if (!z && i2 >= i) {
                    shapeableImageView.setImageBitmap(null);
                    Context context = this.a.q().getContext();
                    cr3.e(context, "binding.root.context");
                    shapeableImageView.setBackgroundColor(ry1.b(context, R$attr.grayWeakColor, R$color.gray_weak));
                }
                if (i2 == this.b.size() - 1) {
                    Object obj2 = this.b.get(i2);
                    cr3.e(obj2, "imageViewList[index]");
                    r92.i((ShapeableImageView) obj2);
                }
                if (i2 == 0) {
                    Object obj3 = this.b.get(i2);
                    cr3.e(obj3, "imageViewList[index]");
                    r92.j((ShapeableImageView) obj3);
                }
                if (z && i2 >= i) {
                    shapeableImageView.setImageBitmap(null);
                    shapeableImageView.setBackgroundColor(0);
                }
                cr3.e(shapeableImageView, "imageView");
                if (z) {
                    f = 0.0f;
                } else {
                    f = 2.0f;
                }
                ViewKt.l(shapeableImageView, bj4.b(r92.c(f)));
                i2 = i3;
            }
        }

        public final void Z(boolean z) {
            int i;
            for (ShapeableImageView shapeableImageView : this.b) {
                cr3.e(shapeableImageView, "it");
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                shapeableImageView.setVisibility(i);
            }
        }
    }

    public dq5() {
        super(new c());
        this.d = new LinkedHashMap();
    }

    public final b m() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: n */
    public void onBindViewHolder(d dVar, int i) {
        cr3.f(dVar, "holder");
        Object item = getItem(i);
        cr3.e(item, "getItem(position)");
        dVar.Q((PhotoResultModel$PhotoItem) item);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: o */
    public d onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        cs3 J = cs3.J(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        J.G(ViewTreeLifecycleOwner.a(viewGroup));
        cr3.e(J, "inflate(\n        LayoutI…eLifecycleOwner()\n      }");
        return new d(this, J);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        cr3.f(recyclerView, "recyclerView");
        super.onDetachedFromRecyclerView(recyclerView);
        for (Map.Entry entry : this.d.entrySet()) {
            fd6.a.a((fd6) entry.getValue(), null, 1, null);
        }
    }

    public final void p(b bVar) {
        this.c = bVar;
    }
}
