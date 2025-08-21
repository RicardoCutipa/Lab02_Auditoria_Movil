package com.snaptube.premium.views;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.phoenix.view.button.StatefulButton;
import com.phoenix.view.button.StatefulImageView;
import com.phoenix.view.button.SubActionButton;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.wandoujia.mvc.BaseView;
import o.b20;
import o.l70;
import o.m40;
import o.x10;
/* loaded from: classes4.dex */
public class ContentCardView extends RelativeLayout implements BaseView {
    public TextView a;
    public TextView b;
    public ImageView c;
    public ImageView d;
    public TextView e;
    public TextView f;
    public ImageView g;
    public StatefulButton h;
    public SubActionButton i;
    public StatefulImageView j;
    public TextView k;
    public TextView l;
    public ImageView m;
    public TextView n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f476o;
    public TextView p;
    public ProgressBar q;
    public View r;
    public View s;
    public View t;
    public int u;

    /* loaded from: classes4.dex */
    public class a implements b20 {
        public a() {
        }

        @Override // o.b20
        public TextView a() {
            return ContentCardView.this.f476o;
        }

        @Override // o.b20
        public View c() {
            return ContentCardView.this.s;
        }

        @Override // o.b20
        public TextView d() {
            return ContentCardView.this.e;
        }

        @Override // o.b20
        public ImageView e() {
            return ContentCardView.this.g;
        }

        @Override // o.b20
        public View f() {
            return ContentCardView.this.r;
        }

        @Override // o.b20
        public ImageView g() {
            return ContentCardView.this.c;
        }

        @Override // o.b20
        public TextView getSubTitleView() {
            return ContentCardView.this.b;
        }

        @Override // o.b20
        public TextView getTitleView() {
            return ContentCardView.this.a;
        }

        @Override // com.wandoujia.mvc.BaseView
        public View getView() {
            return ContentCardView.this;
        }

        @Override // o.b20
        public TextView h() {
            return ContentCardView.this.p;
        }

        @Override // o.b20
        public TextView i() {
            return ContentCardView.this.f;
        }

        @Override // o.b20
        public View o() {
            return ContentCardView.this.t;
        }

        @Override // o.b20
        public SubActionButton r() {
            return ContentCardView.this.i;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements x10 {
        public b() {
        }

        @Override // com.wandoujia.mvc.BaseView
        public View getView() {
            return ContentCardView.this;
        }

        @Override // o.x10
        public StatefulButton s() {
            return ContentCardView.this.h;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements m40 {
        public c() {
        }

        @Override // o.m40
        public StatefulImageView getImageView() {
            return ContentCardView.this.j;
        }

        @Override // com.wandoujia.mvc.BaseView
        public View getView() {
            return ContentCardView.this;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements l70 {
        public d() {
        }

        @Override // o.l70
        public View getAnchorView() {
            ContentCardView contentCardView = ContentCardView.this;
            return contentCardView.findViewById(contentCardView.u);
        }

        @Override // o.l70
        public ImageView getDownloadIconView() {
            return ContentCardView.this.m;
        }

        @Override // o.l70
        public ProgressBar getProgressView() {
            return ContentCardView.this.q;
        }

        @Override // o.l70
        public TextView getSizeView() {
            return ContentCardView.this.n;
        }

        @Override // o.l70
        public TextView getSpeedView() {
            return ContentCardView.this.k;
        }

        @Override // o.l70
        public TextView getStatusView() {
            return ContentCardView.this.l;
        }

        @Override // com.wandoujia.mvc.BaseView
        public View getView() {
            return ContentCardView.this;
        }
    }

    public ContentCardView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R$styleable.DownloadableProgressView, 0, 0);
        this.u = obtainStyledAttributes.getResourceId(0, 0);
        obtainStyledAttributes.recycle();
    }

    @Override // android.view.ViewGroup, android.view.View
    public void dispatchSetPressed(boolean z) {
        int childCount = getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = getChildAt(i);
            if (!z || (!childAt.isClickable() && !childAt.isLongClickable())) {
                childAt.setPressed(z);
            }
        }
    }

    public x10 getButton() {
        return new b();
    }

    public b20 getCardView() {
        return new a();
    }

    public l70 getDownloadProgress() {
        return new d();
    }

    public m40 getImageView() {
        return new c();
    }

    @Override // com.wandoujia.mvc.BaseView
    public View getView() {
        return this;
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.a = (TextView) findViewById(R.id.title);
        this.b = (TextView) findViewById(R.id.sub_title);
        this.c = (ImageView) findViewById(R.id.media_icon);
        this.r = findViewById(R.id.layout_shadow);
        this.d = (ImageView) findViewById(R.id.icon);
        this.f476o = (TextView) findViewById(R.id.duration);
        this.g = (ImageView) findViewById(R.id.badge);
        this.i = (SubActionButton) findViewById(R.id.sub_action_button);
        this.j = (StatefulImageView) findViewById(R.id.action_imageview);
        this.k = (TextView) findViewById(R.id.download_speed);
        this.n = (TextView) findViewById(R.id.download_size);
        this.q = (ProgressBar) findViewById(R.id.download_progress);
        this.e = (TextView) findViewById(R.id.description);
    }
}
