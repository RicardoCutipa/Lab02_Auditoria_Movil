package com.snaptube.premium.views;

import android.content.Context;
import android.os.AsyncTask;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.widget.ListAdapter;
import android.widget.ListView;
import android.widget.TextView;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.phoenix.view.CardHeaderView;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.wandoujia.base.view.a;
import com.wandoujia.mvc.BaseView;
import o.bv8;
import o.i24;
import o.j40;
import o.k40;
import o.n24;
import o.nn8;
import o.r06;
import o.xn8;
import o.y30;
import o.yn8;
/* loaded from: classes4.dex */
public class DetailPopupView extends ListView implements BaseView, i24, a.c {
    public com.wandoujia.base.view.a a;
    public CardHeaderView b;
    public TextView c;
    public View d;

    /* loaded from: classes4.dex */
    public abstract class a extends AsyncTask {
        public k40 a;
        public j40 b;

        public abstract y30 a();

        public abstract j40 b();

        public abstract k40 c();

        @Override // android.os.AsyncTask
        /* renamed from: d */
        public Void doInBackground(Void... voidArr) {
            this.a = c();
            a();
            return null;
        }

        @Override // android.os.AsyncTask
        /* renamed from: e */
        public void onPostExecute(Void r3) {
            boolean z;
            if (this.a != null) {
                DetailPopupView detailPopupView = DetailPopupView.this;
                detailPopupView.addHeaderView(detailPopupView.b);
                j40 b = b();
                this.b = b;
                b.bind(DetailPopupView.this.b, this.a);
                z = false;
            } else {
                z = true;
            }
            if (z) {
                DetailPopupView.this.y();
            } else {
                DetailPopupView.this.setAdapter((ListAdapter) null);
            }
        }

        public a() {
        }
    }

    /* loaded from: classes4.dex */
    public class b extends a {
        public final LocalVideoAlbumInfo d;
        public final NetVideoInfo e;

        @Override // com.snaptube.premium.views.DetailPopupView.a
        public /* bridge */ /* synthetic */ y30 a() {
            f();
            return null;
        }

        @Override // com.snaptube.premium.views.DetailPopupView.a
        public j40 b() {
            return new xn8();
        }

        public nn8 f() {
            return null;
        }

        @Override // com.snaptube.premium.views.DetailPopupView.a
        /* renamed from: g */
        public yn8 c() {
            NetVideoInfo netVideoInfo = this.e;
            if (netVideoInfo != null && netVideoInfo.getCover() != null) {
                return r06.c(this.d, this.e);
            }
            return null;
        }

        public b(LocalVideoAlbumInfo localVideoAlbumInfo, NetVideoInfo netVideoInfo) {
            super();
            this.d = localVideoAlbumInfo;
            this.e = netVideoInfo;
        }
    }

    public DetailPopupView(Context context) {
        super(context);
        n24.a(context, this);
    }

    public static DetailPopupView C(ViewGroup viewGroup, LocalVideoAlbumInfo localVideoAlbumInfo) {
        DetailPopupView detailPopupView = (DetailPopupView) bv8.c(viewGroup, R.layout.p4_detail_pop_view);
        detailPopupView.N(localVideoAlbumInfo, localVideoAlbumInfo.getNetVideoInfo());
        return detailPopupView;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void y() {
        ViewParent viewParent = this;
        while (true) {
            viewParent = viewParent.getParent();
            if (viewParent != null) {
                if (viewParent instanceof CommonPopupView) {
                    ((CommonPopupView) viewParent).t();
                }
            } else {
                return;
            }
        }
    }

    public final void N(LocalVideoAlbumInfo localVideoAlbumInfo, NetVideoInfo netVideoInfo) {
        new b(localVideoAlbumInfo, netVideoInfo).execute(new Void[0]);
    }

    @Override // com.wandoujia.base.view.a.c
    public void close() {
        if (Config.Y3(getContext())) {
            y();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destroy() {
        com.wandoujia.base.view.a.f(this.a);
    }

    public ListView getListView() {
        return this;
    }

    public TextView getTitleView() {
        return this.c;
    }

    @Override // com.wandoujia.mvc.BaseView
    public View getView() {
        return this;
    }

    @Override // android.widget.AbsListView, android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        if (Config.Y3(getContext())) {
            this.a = com.wandoujia.base.view.a.c(this.a, this);
        }
    }

    @Override // android.widget.ListView, android.widget.AbsListView, android.widget.AdapterView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        n24.b(getContext(), this);
        com.wandoujia.base.view.a.f(this.a);
    }

    @Override // android.widget.ListView, android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        this.b = (CardHeaderView) bv8.c(this, R.layout.p4_pop_detail_card_header);
        this.c = (TextView) bv8.c(this, R.layout.p4_popup_detail_footer_label);
        this.d = bv8.c(this, R.layout.p4_popup_detail_footer_divider);
    }

    public DetailPopupView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        n24.a(context, this);
    }
}
