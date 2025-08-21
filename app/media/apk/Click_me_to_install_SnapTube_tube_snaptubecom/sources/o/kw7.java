package o;

import android.app.Activity;
import android.graphics.Color;
import android.graphics.drawable.ColorDrawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import o.kw7;
/* loaded from: classes4.dex */
public final class kw7 extends RecyclerView.Adapter {
    public final Activity a;
    public final boolean b;

    /* loaded from: classes4.dex */
    public final class a extends RecyclerView.a0 {
        public final View a;
        public final ImageView b;
        public final View c;
        public final TextView d;
        public final ImageView e;
        public final ImageView f;
        public final /* synthetic */ kw7 g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(kw7 kw7Var, View view) {
            super(view);
            cr3.f(view, "itemView");
            this.g = kw7Var;
            View findViewById = view.findViewById(R.id.body);
            cr3.c(findViewById);
            this.a = findViewById;
            View findViewById2 = view.findViewById(R.id.icon);
            cr3.c(findViewById2);
            this.b = (ImageView) findViewById2;
            View findViewById3 = view.findViewById(R.id.divider);
            cr3.c(findViewById3);
            this.c = findViewById3;
            View findViewById4 = view.findViewById(R.id.title);
            cr3.c(findViewById4);
            this.d = (TextView) findViewById4;
            View findViewById5 = view.findViewById(R.id.close);
            cr3.c(findViewById5);
            this.e = (ImageView) findViewById5;
            View findViewById6 = view.findViewById(R.id.thumbnail);
            cr3.c(findViewById6);
            this.f = (ImageView) findViewById6;
        }

        public static final void R(tw7 tw7Var, kw7 kw7Var, View view) {
            cr3.f(tw7Var, "$tabView");
            cr3.f(kw7Var, "this$0");
            ad0.p();
            i70.a.J(tw7Var);
            kw7Var.notifyDataSetChanged();
            ActivityCompat.finishAfterTransition(kw7Var.i());
        }

        public static final void S(tw7 tw7Var, kw7 kw7Var, View view) {
            cr3.f(tw7Var, "$tabView");
            cr3.f(kw7Var, "this$0");
            i70.a.D(tw7Var);
            kw7Var.notifyDataSetChanged();
        }

        public final void Q(int i) {
            hw7 s;
            int i2;
            if (this.g.j()) {
                s = i70.a.r(i);
            } else {
                s = i70.a.s(i);
            }
            final tw7 tw7Var = (tw7) s;
            if (tw7Var == null) {
                return;
            }
            U(tw7Var.D1());
            this.d.setText(tw7Var.e());
            if (tw7Var.b() != null) {
                this.f.setBackground(null);
            }
            this.f.setImageBitmap(tw7Var.b());
            if (tw7Var.D1()) {
                i2 = R.drawable.ic_document_white;
            } else {
                i2 = R.drawable.ic_document_old;
            }
            nd0.a.e(tw7Var.m(), i2, this.b);
            View view = this.itemView;
            final kw7 kw7Var = this.g;
            view.setOnClickListener(new View.OnClickListener() { // from class: o.iw7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    kw7.a.R(tw7.this, kw7Var, view2);
                }
            });
            ImageView imageView = this.e;
            final kw7 kw7Var2 = this.g;
            imageView.setOnClickListener(new View.OnClickListener() { // from class: o.jw7
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    kw7.a.S(tw7.this, kw7Var2, view2);
                }
            });
            if (cr3.a(tw7Var, i70.a.m())) {
                this.itemView.setBackgroundResource(R.drawable.bg_tab_selected);
            } else {
                this.itemView.setBackground(null);
            }
        }

        public final void U(boolean z) {
            if (z) {
                this.a.setBackground(new ColorDrawable(androidx.core.content.res.a.d(this.itemView.getResources(), R.color.browser_tabs_incognito_thumb_bg, null)));
                this.c.setBackground(new ColorDrawable(androidx.core.content.res.a.d(this.itemView.getResources(), R.color.browser_tabs_incognito_thumb_divider_bg, null)));
                this.d.setTextColor(androidx.core.content.res.a.d(this.itemView.getResources(), R.color.pure_white, null));
                return;
            }
            this.a.setBackground(new ColorDrawable(androidx.core.content.res.a.d(this.itemView.getResources(), R.color.browser_tabs_normal_thumb_bg, null)));
            this.c.setBackground(new ColorDrawable(androidx.core.content.res.a.d(this.itemView.getResources(), R.color.browser_tabs_normal_thumb_divider_bg, null)));
            this.c.setBackgroundColor(Color.parseColor("#FFEFEFEF"));
            this.d.setTextColor(androidx.core.content.res.a.d(this.itemView.getResources(), R.color.text_primary_color, null));
        }
    }

    public kw7(Activity activity, boolean z) {
        cr3.f(activity, "activity");
        this.a = activity;
        this.b = z;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        if (this.b) {
            return i70.a.w();
        }
        return i70.a.A();
    }

    public final Activity i() {
        return this.a;
    }

    public final boolean j() {
        return this.b;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: k */
    public void onBindViewHolder(a aVar, int i) {
        cr3.f(aVar, "holder");
        aVar.Q(i);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: l */
    public a onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_web_tab_thumbnail, viewGroup, false);
        cr3.e(inflate, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        return new a(this, inflate);
    }
}
