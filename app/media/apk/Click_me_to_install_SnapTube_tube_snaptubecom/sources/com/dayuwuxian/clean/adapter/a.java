package com.dayuwuxian.clean.adapter;

import android.content.Context;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.adapter.SimilarPhotoAdapter;
import com.dayuwuxian.clean.adapter.a;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dywx.design.R$attr;
import com.google.android.material.imageview.ShapeableImageView;
import com.snaptube.ui.library.R$color;
import com.wandoujia.base.config.GlobalConfig;
import java.util.List;
import o.cr3;
import o.gs3;
import o.hi6;
import o.r92;
import o.ry1;
import o.up5;
import o.zx2;
/* loaded from: classes2.dex */
public final class a extends n {
    public final SimilarPhotoAdapter.a c;

    /* renamed from: com.dayuwuxian.clean.adapter.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public final class C0192a extends RecyclerView.a0 {
        public final Context a;
        public final gs3 b;
        public final /* synthetic */ a c;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0192a(a aVar, Context context, gs3 gs3Var) {
            super(gs3Var.b());
            cr3.f(context, "context");
            cr3.f(gs3Var, "binding");
            this.c = aVar;
            this.a = context;
            this.b = gs3Var;
        }

        public static final void R(a aVar, C0192a c0192a, PhotoInfo photoInfo, View view) {
            cr3.f(aVar, "this$0");
            cr3.f(c0192a, "this$1");
            aVar.m().b(c0192a.getAdapterPosition(), photoInfo);
        }

        public static final void S(a aVar, C0192a c0192a, PhotoInfo photoInfo, CompoundButton compoundButton, boolean z) {
            cr3.f(aVar, "this$0");
            cr3.f(c0192a, "this$1");
            if (compoundButton.isPressed()) {
                aVar.m().a(c0192a.getAdapterPosition(), photoInfo);
            }
        }

        public final void Q(final PhotoInfo photoInfo) {
            int i;
            if (photoInfo == null) {
                return;
            }
            ShapeableImageView shapeableImageView = this.b.c;
            final a aVar = this.c;
            shapeableImageView.setOnClickListener(new View.OnClickListener() { // from class: o.na7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    a.C0192a.R(com.dayuwuxian.clean.adapter.a.this, this, photoInfo, view);
                }
            });
            CheckBox checkBox = this.b.b;
            final a aVar2 = this.c;
            checkBox.setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: o.oa7
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z) {
                    a.C0192a.S(com.dayuwuxian.clean.adapter.a.this, this, photoInfo, compoundButton, z);
                }
            });
            LinearLayout linearLayout = this.b.d;
            cr3.e(linearLayout, "binding.layoutBest");
            if (photoInfo.isBest()) {
                i = 0;
            } else {
                i = 8;
            }
            linearLayout.setVisibility(i);
            this.b.b.setChecked(photoInfo.isChecked());
            Context appContext = GlobalConfig.getAppContext();
            cr3.e(appContext, "getAppContext()");
            ColorDrawable colorDrawable = new ColorDrawable(ry1.b(appContext, R$attr.grayWeakColor, R$color.gray_weak));
            ShapeableImageView shapeableImageView2 = this.b.c;
            cr3.e(shapeableImageView2, "binding.ivPhoto");
            ((hi6) ((hi6) ((hi6) com.bumptech.glide.a.w(this.b.b()).y(photoInfo.getPhotoPath()).f0(colorDrawable)).m(R$drawable.ic_photo_failed)).J0(new zx2(shapeableImageView2, photoInfo.getPhotoPath())).c()).H0(this.b.c);
            ShapeableImageView shapeableImageView3 = this.b.c;
            cr3.e(shapeableImageView3, "binding.ivPhoto");
            r92.k(shapeableImageView3, 12.0f);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(SimilarPhotoAdapter.a aVar) {
        super(new up5());
        cr3.f(aVar, "callback");
        this.c = aVar;
    }

    public final SimilarPhotoAdapter.a m() {
        return this.c;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        PhotoInfo photoInfo = (PhotoInfo) getItem(i);
        if (a0Var instanceof C0192a) {
            ((C0192a) a0Var).Q(photoInfo);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        gs3 c = gs3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(c, "inflate(LayoutInflater.f….context), parent, false)");
        Context context = viewGroup.getContext();
        cr3.e(context, "parent.context");
        return new C0192a(this, context, c);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        cr3.f(a0Var, "holder");
        cr3.f(list, "payloads");
        PhotoInfo photoInfo = (PhotoInfo) getItem(i);
        if (a0Var instanceof C0192a) {
            ((C0192a) a0Var).Q(photoInfo);
        }
    }
}
