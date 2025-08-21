package com.snaptube.mixed_list.view;

import android.app.Activity;
import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.premium.base.ui.R$drawable;
import com.wandoujia.base.utils.RxBus;
import o.i93;
import o.jk1;
import o.ln;
import o.qr7;
import o.vv7;
import o.w3;
import o.xz0;
import o.yh;
/* loaded from: classes3.dex */
public class FABBatchDownload extends FrameLayout {
    public TextView a;
    public ImageView b;
    public View c;
    public ProgressBar d;
    public xz0 e;
    public int f;
    public String g;
    public View.OnClickListener h;
    public View.OnClickListener i;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            FABBatchDownload.this.f();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    public FABBatchDownload(@NonNull Context context) {
        this(context, null);
    }

    public void b(qr7 qr7Var) {
        if (this.e == null) {
            this.e = new xz0();
        }
        this.e.a(qr7Var);
    }

    public boolean c() {
        if (this.f > 0) {
            return true;
        }
        return false;
    }

    public final void d(Context context, AttributeSet attributeSet) {
        LayoutInflater.from(context).inflate(R$layout.fab_batch_download_layout, this);
        this.a = (TextView) findViewById(R$id.tv_batch_download_count);
        this.b = (ImageView) findViewById(R$id.iv_batch_download_close);
        this.c = findViewById(R$id.ll_batch_download);
        this.d = (ProgressBar) findViewById(R$id.loading_progress);
        ImageView imageView = (ImageView) findViewById(R$id.icon_download);
        this.b.setImageDrawable(ln.b(context, R$drawable.ic_batch_download_close));
        setBackground(ln.b(context, R$drawable.bg_batch_download));
    }

    public final void e() {
        b(RxBus.d().c(1056).W(yh.c()).s0(new a(), new b()));
    }

    public final void f() {
        Activity i = vv7.i(getContext());
        if (i instanceof i93) {
            ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) getLayoutParams();
            marginLayoutParams.bottomMargin = ((i93) i).q() + jk1.b(i, 12);
            setLayoutParams(marginLayoutParams);
        }
    }

    public void g(int i) {
        this.f = i;
    }

    public void h(String str) {
        this.g = str;
        TextView textView = this.a;
        if (textView != null) {
            textView.setText(str);
        }
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        e();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        xz0 xz0Var = this.e;
        if (xz0Var != null) {
            xz0Var.b();
        }
    }

    public void setCloseButtonClickListener(View.OnClickListener onClickListener) {
        ImageView imageView = this.b;
        if (imageView == null) {
            this.i = onClickListener;
        } else {
            imageView.setOnClickListener(onClickListener);
        }
    }

    public void setCloseButtonVisibility(int i) {
        int b2;
        if (this.b == null) {
            d(getContext(), null);
        }
        this.b.setVisibility(i);
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) this.a.getLayoutParams();
        if (i == 8) {
            b2 = jk1.b(getContext(), 20);
        } else {
            b2 = jk1.b(getContext(), 2);
        }
        marginLayoutParams.setMarginEnd(b2);
    }

    public void setDownloadBackground(int i) {
        setBackground(ln.b(getContext(), i));
    }

    public void setDownloadButtonClickListener(View.OnClickListener onClickListener) {
        View view = this.c;
        if (view == null) {
            this.h = onClickListener;
        } else {
            view.setOnClickListener(onClickListener);
        }
    }

    public void setProgressVisibility(int i) {
        if (this.d == null) {
            d(getContext(), null);
        }
        this.d.setVisibility(i);
        if (i == 0) {
            this.c.setVisibility(4);
        } else {
            this.c.setVisibility(0);
        }
    }

    @Override // android.view.View
    public void setVisibility(int i) {
        super.setVisibility(i);
        if (i == 0) {
            f();
            if (this.a == null) {
                d(getContext(), null);
                this.b.setOnClickListener(this.i);
                this.c.setOnClickListener(this.h);
            }
            this.a.setText(this.g);
        }
    }

    public FABBatchDownload(@NonNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public FABBatchDownload(@NonNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        if (getVisibility() == 0) {
            d(context, attributeSet);
        }
    }
}
