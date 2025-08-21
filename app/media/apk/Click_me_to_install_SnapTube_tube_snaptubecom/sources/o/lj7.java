package o;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.bumptech.glide.load.DataSource;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.mixed_list.view.LifecycleImageView;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.sites.SpeedDialUtil;
import com.snaptube.premium.sites.SpeeddialInfo;
/* loaded from: classes4.dex */
public class lj7 extends RecyclerView.a0 implements LifecycleImageView.a {
    public Context a;
    public LifecycleImageView b;
    public ViewGroup c;
    public TextView d;
    public View e;
    public View f;
    public String g;
    public String h;
    public View i;
    public xz0 j;
    public String k;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ SpeeddialInfo a;
        public final /* synthetic */ boolean b;

        public a(SpeeddialInfo speeddialInfo, boolean z) {
            this.a = speeddialInfo;
            this.b = z;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (fj7.a.b(lj7.this.a, this.a)) {
                return;
            }
            if (!this.b) {
                Context context = lj7.this.a;
                SpeeddialInfo speeddialInfo = this.a;
                NavigationManager.M0(context, speeddialInfo, false, lj7.this.X(speeddialInfo), lj7.this.k);
                return;
            }
            NavigationManager.U0(lj7.this.a);
            lj7.this.Z(this.a);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnLongClickListener {
        public b() {
        }

        @Override // android.view.View.OnLongClickListener
        public boolean onLongClick(View view) {
            NavigationManager.U0(lj7.this.a);
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public class d implements View.OnTouchListener {
        public d() {
        }

        @Override // android.view.View.OnTouchListener
        public boolean onTouch(View view, MotionEvent motionEvent) {
            lj7.this.a0(motionEvent);
            return lj7.this.e.onTouchEvent(motionEvent);
        }
    }

    public lj7(View view) {
        super(view);
        this.k = "speeddial_activity";
        this.e = view;
        this.a = view.getContext();
        this.b = (LifecycleImageView) view.findViewById(R.id.icon);
        this.c = (ViewGroup) view.findViewById(R.id.background);
        this.d = (TextView) view.findViewById(R.id.title);
        this.f = view.findViewById(R.id.progress);
        this.i = view.findViewById(R.id.hot_tag_view);
        this.b.setObserver(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public String X(SpeeddialInfo speeddialInfo) {
        if (speeddialInfo == null) {
            return this.k;
        }
        return com.snaptube.premium.share.c.m(com.snaptube.premium.share.c.f(this.k + "_speeddial", speeddialInfo.getTitle()));
    }

    public void W(SpeeddialInfo speeddialInfo) {
        int i;
        String url = speeddialInfo.getUrl();
        View view = this.i;
        if (speeddialInfo.isHot()) {
            i = 0;
        } else {
            i = 8;
        }
        view.setVisibility(i);
        if (TextUtils.isEmpty(url)) {
            this.h = "";
            return;
        }
        this.h = url;
        boolean Y = Y();
        PlayerGuideAdPos b2 = mj7.c().b(this.h);
        if (b2 != null) {
            String x = m03.x(b2);
            if ((this.f instanceof bf3) && !TextUtils.isEmpty(x)) {
                ((com.snaptube.premium.app.a) fb1.a(this.a.getApplicationContext())).D0().c(x, (bf3) this.f);
            }
            this.f.setVisibility(0);
        } else {
            this.f.setVisibility(8);
        }
        a aVar = new a(speeddialInfo, Y);
        b bVar = new b();
        this.b.setVisibility(0);
        if (Y) {
            int b3 = jk1.b(this.b.getContext(), 32);
            ev8.h(this.b, b3, b3);
            this.b.setImageResource(R.drawable.ic_more_colored);
        } else {
            int b4 = jk1.b(this.b.getContext(), 20);
            ev8.h(this.b, b4, b4);
            if (!TextUtils.isEmpty(this.g) && TextUtils.equals(this.g, speeddialInfo.getLargeIconUrl())) {
                this.g = speeddialInfo.getLargeIconUrl();
            }
            int g = SpeedDialUtil.g(speeddialInfo.getUrl());
            if (g > 0) {
                int b5 = jk1.b(this.b.getContext(), 32);
                ev8.h(this.b, b5, b5);
                this.b.setImageResource(g);
            } else {
                ImageLoaderWrapper.c().b(this.a).o(speeddialInfo.getLargeIconUrl()).j(R.drawable.speeddial_icon_placeholder).l(new c(speeddialInfo)).g(this.b);
            }
        }
        int l = ib8.l(speeddialInfo.getBackgroundColor());
        if (l == -1) {
            l = ib8.l("#DDE9F1");
        }
        Drawable background = this.c.getBackground();
        if (background instanceof GradientDrawable) {
            ((GradientDrawable) background).setColor(l);
        } else {
            this.c.setBackgroundColor(l);
        }
        this.e.setOnTouchListener(new d());
        this.e.setOnClickListener(aVar);
        View view2 = this.e;
        if (Y) {
            bVar = null;
        }
        view2.setOnLongClickListener(bVar);
        int i2 = SpeedDialUtil.i(speeddialInfo.getUrl());
        if (i2 > 0) {
            this.d.setText(i2);
        } else {
            this.d.setText(speeddialInfo.getTitle());
        }
    }

    public final boolean Y() {
        return this.h.startsWith("intent://app/speeddial");
    }

    public final void Z(SpeeddialInfo speeddialInfo) {
        new ReportPropertyBuilder().setEventName("Click").setAction("speeddial_view_all_site").setProperty("title", speeddialInfo.getTitle()).setProperty("position_source", this.k).reportEvent();
    }

    public final void a0(MotionEvent motionEvent) {
        if (this.c != null && this.b != null) {
            int action = motionEvent.getAction();
            if (action != 0) {
                if (action == 1 || action == 3) {
                    this.c.setAlpha(1.0f);
                    b0(this.b, false);
                    return;
                }
                return;
            }
            this.c.setAlpha(0.5f);
            b0(this.b, true);
        }
    }

    public final void b0(ImageView imageView, boolean z) {
        int i;
        if (imageView == null) {
            return;
        }
        if (z) {
            i = 127;
        } else {
            i = 255;
        }
        imageView.setImageAlpha(i);
    }

    public void c0(String str) {
        this.k = str;
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onDetachedFromWindow() {
        xz0 xz0Var = this.j;
        if (xz0Var != null) {
            xz0Var.b();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements ri6 {
        public final /* synthetic */ SpeeddialInfo a;

        public c(SpeeddialInfo speeddialInfo) {
            this.a = speeddialInfo;
        }

        @Override // o.ri6
        public void a(DataSource dataSource) {
            lj7.this.g = this.a.getLargeIconUrl();
        }

        @Override // o.ri6
        public void onLoadFailed() {
        }

        @Override // o.ri6
        public void onLoadStart() {
        }
    }

    @Override // com.snaptube.mixed_list.view.LifecycleImageView.a
    public void onAttachedToWindow() {
    }
}
