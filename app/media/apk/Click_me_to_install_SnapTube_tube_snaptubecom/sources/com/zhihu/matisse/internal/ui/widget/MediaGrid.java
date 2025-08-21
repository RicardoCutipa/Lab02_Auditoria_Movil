package com.zhihu.matisse.internal.ui.widget;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.format.DateUtils;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.zhihu.matisse.R$id;
import com.zhihu.matisse.R$layout;
import com.zhihu.matisse.internal.entity.Item;
import com.zhihu.matisse.internal.loader.VideoSizeLoader;
import o.c27;
import o.dj3;
import o.mp4;
import o.w3;
import o.xq8;
import o.yh;
/* loaded from: classes5.dex */
public class MediaGrid extends SquareFrameLayout implements View.OnClickListener {
    public long a;
    public ImageView b;
    public CheckView c;
    public ImageView d;
    public TextView e;
    public View f;
    public Item g;
    public d h;
    public c i;
    public ImageView j;

    /* loaded from: classes5.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(xq8 xq8Var) {
            boolean z;
            if (MediaGrid.this.isAttachedToWindow() && MediaGrid.this.f != null && MediaGrid.this.g != null && MediaGrid.this.g.a == xq8Var.a) {
                MediaGrid.this.g.f = xq8Var.b;
                MediaGrid.this.g.g = xq8Var.c;
                int i = 0;
                if (MediaGrid.this.g.e < c27.b().x) {
                    z = true;
                } else {
                    z = false;
                }
                boolean b = z | mp4.b(c27.b().y, MediaGrid.this.g.f, MediaGrid.this.g.g);
                View view = MediaGrid.this.f;
                if (!b) {
                    i = 8;
                }
                view.setVisibility(i);
            }
        }
    }

    /* loaded from: classes5.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    /* loaded from: classes5.dex */
    public interface c {
        void b(ImageView imageView, Item item, RecyclerView.a0 a0Var);

        void d(ImageView imageView, Item item, RecyclerView.a0 a0Var);

        void h(CheckView checkView, Item item, RecyclerView.a0 a0Var);
    }

    /* loaded from: classes5.dex */
    public static class d {
        public int a;
        public Drawable b;
        public boolean c;
        public RecyclerView.a0 d;

        public d(int i, Drawable drawable, boolean z, RecyclerView.a0 a0Var) {
            this.a = i;
            this.b = drawable;
            this.c = z;
            this.d = a0Var;
        }
    }

    public MediaGrid(Context context) {
        super(context);
        this.a = 0L;
        d(context);
    }

    public void c(Item item, boolean z) {
        int i;
        this.g = item;
        h();
        e();
        i();
        k();
        j();
        CheckView checkView = this.c;
        int i2 = 0;
        if (z) {
            i = 8;
        } else {
            i = 0;
        }
        checkView.setVisibility(i);
        ImageView imageView = this.j;
        if (z) {
            i2 = 8;
        }
        imageView.setVisibility(i2);
    }

    public final void d(Context context) {
        LayoutInflater.from(context).inflate(R$layout.media_grid_content, (ViewGroup) this, true);
        this.b = (ImageView) findViewById(R$id.media_thumbnail);
        this.c = (CheckView) findViewById(R$id.check_view);
        this.d = (ImageView) findViewById(R$id.gif);
        this.e = (TextView) findViewById(R$id.video_duration);
        this.f = findViewById(R$id.media_mask);
        this.j = (ImageView) findViewById(R$id.iv_zoom);
        this.b.setOnClickListener(this);
        this.c.setOnClickListener(this);
        this.j.setOnClickListener(this);
    }

    public final void e() {
        this.c.setCountable(this.h.c);
    }

    public final void f() {
        Context context = getContext();
        Item item = this.g;
        VideoSizeLoader.b(context, item.a, item.c).W(yh.c()).s0(new a(), new b());
    }

    public void g(d dVar) {
        this.h = dVar;
    }

    public Item getMedia() {
        return this.g;
    }

    public final void h() {
        int i;
        ImageView imageView = this.d;
        if (this.g.c()) {
            i = 0;
        } else {
            i = 8;
        }
        imageView.setVisibility(i);
    }

    public final void i() {
        if (this.g.c()) {
            dj3 dj3Var = c27.b().f540o;
            Context context = getContext();
            d dVar = this.h;
            dj3Var.d(context, dVar.a, dVar.b, this.b, this.g.a());
            return;
        }
        dj3 dj3Var2 = c27.b().f540o;
        Context context2 = getContext();
        d dVar2 = this.h;
        dj3Var2.b(context2, dVar2.a, dVar2.b, this.b, this.g.a());
    }

    public final void j() {
        boolean z;
        int i = 0;
        if (this.g.e()) {
            if (this.g.e < c27.b().x) {
                z = true;
            } else {
                z = false;
            }
            if (!z) {
                Item item = this.g;
                if (item.f > 0 && item.g > 0) {
                    long j = c27.b().y;
                    Item item2 = this.g;
                    z = mp4.b(j, item2.f, item2.g);
                } else {
                    f();
                }
            }
        } else {
            z = false;
        }
        View view = this.f;
        if (!z) {
            i = 8;
        }
        view.setVisibility(i);
    }

    public final void k() {
        if (this.g.e()) {
            this.e.setVisibility(0);
            this.e.setText(DateUtils.formatElapsedTime(this.g.e / 1000));
            return;
        }
        this.e.setVisibility(8);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        c cVar;
        if (System.currentTimeMillis() - this.a > 500 && (cVar = this.i) != null) {
            ImageView imageView = this.b;
            if (view == imageView) {
                cVar.b(imageView, this.g, this.h.d);
            } else {
                CheckView checkView = this.c;
                if (view == checkView) {
                    cVar.h(checkView, this.g, this.h.d);
                } else {
                    ImageView imageView2 = this.j;
                    if (view == imageView2) {
                        cVar.d(imageView2, this.g, this.h.d);
                    }
                }
            }
        }
        this.a = System.currentTimeMillis();
    }

    public void setCheckEnabled(boolean z) {
        this.c.setEnabled(z);
    }

    public void setChecked(boolean z) {
        this.c.setChecked(z);
    }

    public void setCheckedNum(int i) {
        this.c.setCheckedNum(i);
    }

    public void setOnMediaGridClickListener(c cVar) {
        this.i = cVar;
    }

    public MediaGrid(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.a = 0L;
        d(context);
    }
}
