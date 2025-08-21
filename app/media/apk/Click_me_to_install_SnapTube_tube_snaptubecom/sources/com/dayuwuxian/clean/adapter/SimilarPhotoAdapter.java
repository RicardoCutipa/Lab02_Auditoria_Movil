package com.dayuwuxian.clean.adapter;

import android.content.Context;
import android.gesture.GestureOverlayView;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import androidx.constraintlayout.utils.widget.ImageFilterView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.n;
import androidx.viewpager2.widget.ViewPager2;
import com.dayuwuxian.clean.R$drawable;
import com.dayuwuxian.clean.adapter.SimilarPhotoAdapter;
import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.wandoujia.base.R$string;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import o.cq5;
import o.cr3;
import o.dd8;
import o.es3;
import o.he9;
import o.hi6;
import o.la7;
import o.r92;
import o.sp5;
import o.tb6;
import o.tu2;
import o.zp7;
import o.zx2;
/* loaded from: classes2.dex */
public final class SimilarPhotoAdapter extends n {
    public final a c;
    public final HashMap d;
    public final HashMap e;

    /* loaded from: classes2.dex */
    public interface a {
        void a(int i, PhotoInfo photoInfo);

        void b(int i, PhotoInfo photoInfo);

        void c(int i, PhotoHeader photoHeader);

        void d(int i, PhotoHeader photoHeader);

        void e(int i, PhotoHeader photoHeader, int i2);
    }

    /* loaded from: classes2.dex */
    public final class b extends RecyclerView.a0 {
        public final Context a;
        public final es3 b;
        public final /* synthetic */ SimilarPhotoAdapter c;

        /* loaded from: classes2.dex */
        public static final class a implements GestureOverlayView.OnGestureListener {
            public final /* synthetic */ PhotoHeader a;
            public final /* synthetic */ b b;

            public a(PhotoHeader photoHeader, b bVar) {
                this.a = photoHeader;
                this.b = bVar;
            }

            @Override // android.gesture.GestureOverlayView.OnGestureListener
            public void onGesture(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
                if (motionEvent != null && motionEvent.getAction() == 0) {
                    cq5.l(this.a.getType());
                }
                ViewPager2 viewPager2 = this.b.b.n;
                cr3.e(viewPager2, "binding.vpPhotoIndicator");
                r92.b(viewPager2, motionEvent, 0, 2, null);
            }

            @Override // android.gesture.GestureOverlayView.OnGestureListener
            public void onGestureCancelled(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
                ViewPager2 viewPager2 = this.b.b.n;
                cr3.e(viewPager2, "binding.vpPhotoIndicator");
                r92.b(viewPager2, motionEvent, 0, 2, null);
            }

            @Override // android.gesture.GestureOverlayView.OnGestureListener
            public void onGestureEnded(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
                ViewPager2 viewPager2 = this.b.b.n;
                cr3.e(viewPager2, "binding.vpPhotoIndicator");
                r92.b(viewPager2, motionEvent, 0, 2, null);
            }

            @Override // android.gesture.GestureOverlayView.OnGestureListener
            public void onGestureStarted(GestureOverlayView gestureOverlayView, MotionEvent motionEvent) {
                if (motionEvent != null && motionEvent.getAction() == 0) {
                    cq5.l(this.a.getType());
                    CheckBox checkBox = this.b.b.e;
                    cr3.e(checkBox, "binding.cbBottom");
                    checkBox.setVisibility(8);
                    this.b.b.f.setImageBitmap(null);
                }
                ViewPager2 viewPager2 = this.b.b.n;
                cr3.e(viewPager2, "binding.vpPhotoIndicator");
                r92.b(viewPager2, motionEvent, 0, 2, null);
            }
        }

        /* renamed from: com.dayuwuxian.clean.adapter.SimilarPhotoAdapter$b$b  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0191b extends ViewPager2.i {
            public final /* synthetic */ SimilarPhotoAdapter b;
            public final /* synthetic */ PhotoHeader c;

            public C0191b(SimilarPhotoAdapter similarPhotoAdapter, PhotoHeader photoHeader) {
                this.b = similarPhotoAdapter;
                this.c = photoHeader;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void a(int i) {
                super.a(i);
                if (i == 0) {
                    int currentItem = b.this.b.l.getCurrentItem();
                    this.b.p().e(b.this.getAdapterPosition(), this.c, currentItem);
                    this.b.s(b.this.b, this.b.q(this.c, currentItem));
                    return;
                }
                CheckBox checkBox = b.this.b.e;
                cr3.e(checkBox, "binding.cbBottom");
                checkBox.setVisibility(8);
                b.this.b.f.setImageBitmap(null);
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void c(int i) {
                if (i != b.this.b.l.getCurrentItem() && !b.this.b.l.f()) {
                    b.this.b.l.setCurrentItem(i, false);
                }
            }
        }

        /* loaded from: classes2.dex */
        public static final class c extends ViewPager2.i {
            public final /* synthetic */ int b;

            public c(int i) {
                this.b = i;
            }

            @Override // androidx.viewpager2.widget.ViewPager2.i
            public void c(int i) {
                TextView textView = b.this.b.i;
                zp7 zp7Var = zp7.a;
                String format = String.format(Locale.getDefault(), "%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1), Integer.valueOf(this.b)}, 2));
                cr3.e(format, "format(...)");
                textView.setText(format);
                if (i != b.this.b.n.getCurrentItem() && !b.this.b.n.f()) {
                    b.this.b.n.setCurrentItem(i);
                }
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SimilarPhotoAdapter similarPhotoAdapter, Context context, es3 es3Var) {
            super(es3Var.b());
            cr3.f(context, "context");
            cr3.f(es3Var, "binding");
            this.c = similarPhotoAdapter;
            this.a = context;
            this.b = es3Var;
        }

        public static final void U(b bVar) {
            cr3.f(bVar, "this$0");
            View childAt = bVar.b.n.getChildAt(0);
            cr3.d(childAt, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            ((RecyclerView) childAt).scrollBy(-1, 0);
            View childAt2 = bVar.b.n.getChildAt(0);
            cr3.d(childAt2, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
            ((RecyclerView) childAt2).scrollBy(1, 0);
        }

        public static final void V(SimilarPhotoAdapter similarPhotoAdapter, b bVar, PhotoHeader photoHeader, View view) {
            cr3.f(similarPhotoAdapter, "this$0");
            cr3.f(bVar, "this$1");
            similarPhotoAdapter.p().d(bVar.getAdapterPosition(), photoHeader);
        }

        public static final void W(SimilarPhotoAdapter similarPhotoAdapter, b bVar, PhotoHeader photoHeader, View view) {
            cr3.f(similarPhotoAdapter, "this$0");
            cr3.f(bVar, "this$1");
            similarPhotoAdapter.p().c(bVar.getAdapterPosition(), photoHeader);
        }

        public final void S(final PhotoHeader photoHeader) {
            boolean z;
            boolean z2;
            int g;
            if (photoHeader == null) {
                return;
            }
            int size = photoHeader.getChild().size();
            if (this.b.l.getAdapter() == null) {
                com.dayuwuxian.clean.adapter.a aVar = new com.dayuwuxian.clean.adapter.a(this.c.p());
                la7 la7Var = new la7();
                aVar.k(photoHeader.getChild());
                la7Var.k(photoHeader.getChild());
                this.b.l.setAdapter(aVar);
                ViewPager2 viewPager2 = this.b.n;
                viewPager2.setUserInputEnabled(false);
                if (size == 1) {
                    g = -1;
                } else {
                    g = tb6.g(size, 5);
                }
                viewPager2.setOffscreenPageLimit(g);
                viewPager2.setAdapter(la7Var);
                viewPager2.setPageTransformer(new he9());
                this.b.m.removeAllOnGestureListeners();
                this.b.m.addOnGestureListener(new a(photoHeader, this));
            } else {
                RecyclerView.Adapter adapter = this.b.l.getAdapter();
                cr3.d(adapter, "null cannot be cast to non-null type androidx.recyclerview.widget.ListAdapter<com.dayuwuxian.clean.bean.PhotoInfo, androidx.recyclerview.widget.RecyclerView.ViewHolder>");
                ((n) adapter).k(photoHeader.getChild());
                RecyclerView.Adapter adapter2 = this.b.n.getAdapter();
                cr3.d(adapter2, "null cannot be cast to non-null type androidx.recyclerview.widget.ListAdapter<com.dayuwuxian.clean.bean.PhotoInfo, androidx.recyclerview.widget.RecyclerView.ViewHolder>");
                ((n) adapter2).k(photoHeader.getChild());
            }
            ViewPager2.i iVar = (ViewPager2.i) this.c.r().get(photoHeader.getTag());
            if (iVar != null) {
                this.b.l.q(iVar);
            }
            ViewPager2.i iVar2 = (ViewPager2.i) this.c.o().get(photoHeader.getTag());
            if (iVar2 != null) {
                this.b.n.q(iVar2);
            }
            c cVar = new c(size);
            C0191b c0191b = new C0191b(this.c, photoHeader);
            this.c.r().put(photoHeader.getTag(), cVar);
            this.c.o().put(photoHeader.getTag(), c0191b);
            this.b.l.j(cVar);
            this.b.n.j(c0191b);
            int j = tb6.j(photoHeader.getChildIndex(), 0, photoHeader.getChild().size() - 1);
            if (j != this.b.l.getCurrentItem()) {
                ViewPager2 viewPager22 = this.b.l;
                cr3.e(viewPager22, "binding.vpPhoto");
                r92.h(viewPager22, j, false);
                ViewPager2 viewPager23 = this.b.n;
                cr3.e(viewPager23, "binding.vpPhotoIndicator");
                r92.h(viewPager23, j, false);
                this.b.n.postDelayed(new Runnable() { // from class: o.ia7
                    @Override // java.lang.Runnable
                    public final void run() {
                        SimilarPhotoAdapter.b.U(SimilarPhotoAdapter.b.this);
                    }
                }, 50L);
            }
            SimilarPhotoAdapter similarPhotoAdapter = this.c;
            similarPhotoAdapter.s(this.b, similarPhotoAdapter.q(photoHeader, j));
            TextView textView = this.b.i;
            zp7 zp7Var = zp7.a;
            String format = String.format(Locale.getDefault(), "%d/%d", Arrays.copyOf(new Object[]{Integer.valueOf(this.b.l.getCurrentItem() + 1), Integer.valueOf(size)}, 2));
            cr3.e(format, "format(...)");
            textView.setText(format);
            es3 es3Var = this.b;
            final SimilarPhotoAdapter similarPhotoAdapter2 = this.c;
            es3Var.d.setOnClickListener(new View.OnClickListener() { // from class: o.ja7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SimilarPhotoAdapter.b.V(SimilarPhotoAdapter.this, this, photoHeader, view);
                }
            });
            es3Var.c.setOnClickListener(new View.OnClickListener() { // from class: o.ka7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    SimilarPhotoAdapter.b.W(SimilarPhotoAdapter.this, this, photoHeader, view);
                }
            });
            TextView textView2 = es3Var.c;
            if (photoHeader.getSelectAmount() > 0) {
                z = true;
            } else {
                z = false;
            }
            textView2.setEnabled(z);
            View view = es3Var.j;
            if (photoHeader.getSelectAmount() > 0) {
                z2 = true;
            } else {
                z2 = false;
            }
            view.setEnabled(z2);
            String m = r92.m(photoHeader.getSelectAmount());
            es3Var.c.setText(this.b.b().getContext().getString(R$string.delete_count, "(" + m + ")"));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SimilarPhotoAdapter(a aVar) {
        super(new sp5());
        cr3.f(aVar, "callback");
        this.c = aVar;
        this.d = new HashMap();
        this.e = new HashMap();
    }

    public final HashMap o() {
        return this.e;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        cr3.f(a0Var, "holder");
        PhotoHeader photoHeader = (PhotoHeader) getItem(i);
        if (a0Var instanceof b) {
            cr3.d(photoHeader, "null cannot be cast to non-null type com.dayuwuxian.clean.bean.PhotoHeader");
            ((b) a0Var).S(photoHeader);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        es3 c = es3.c(LayoutInflater.from(viewGroup.getContext()), viewGroup, false);
        cr3.e(c, "inflate(LayoutInflater.f….context), parent, false)");
        Context context = viewGroup.getContext();
        cr3.e(context, "parent.context");
        return new b(this, context, c);
    }

    public final a p() {
        return this.c;
    }

    public final PhotoInfo q(PhotoHeader photoHeader, int i) {
        List<PhotoInfo> child = photoHeader.getChild();
        if (i >= 0 && i < child.size()) {
            return child.get(i);
        }
        return null;
    }

    public final HashMap r() {
        return this.d;
    }

    public final void s(final es3 es3Var, PhotoInfo photoInfo) {
        int i;
        if (photoInfo != null) {
            ImageFilterView imageFilterView = es3Var.f;
            cr3.e(imageFilterView, "binding.ivPhoto");
            ((hi6) ((hi6) com.bumptech.glide.a.w(es3Var.b()).y(photoInfo.getPhotoPath()).m(R$drawable.ic_photo_failed)).J0(new zx2(imageFilterView, photoInfo.getPhotoPath())).c()).H0(es3Var.f);
            boolean isChecked = photoInfo.isChecked();
            CheckBox checkBox = es3Var.e;
            cr3.e(checkBox, "binding.cbBottom");
            if (isChecked) {
                i = 0;
            } else {
                i = 8;
            }
            checkBox.setVisibility(i);
            es3Var.e.setChecked(isChecked);
            dd8 dd8Var = dd8.a;
            return;
        }
        new tu2() { // from class: com.dayuwuxian.clean.adapter.SimilarPhotoAdapter$setCenterIndicatorView$2
            {
                super(0);
            }

            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m19invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m19invoke() {
                CheckBox checkBox2 = es3.this.e;
                cr3.e(checkBox2, "binding.cbBottom");
                checkBox2.setVisibility(8);
                es3.this.f.setImageBitmap(null);
            }
        };
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        cr3.f(a0Var, "holder");
        cr3.f(list, "payloads");
        PhotoHeader photoHeader = (PhotoHeader) getItem(i);
        if (a0Var instanceof b) {
            ((b) a0Var).S(photoHeader);
        }
    }
}
