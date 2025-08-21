package o;

import android.app.Activity;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.base.OutlineProviderReceiver;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.views.viewanimator.DestinationType;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public class m09 extends bw0 {
    public ImageView A;
    public View B;
    public TextView C;
    public String D;
    public k19 E;
    public ImageView y;
    public ImageView z;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ Card a;

        public a(Card card) {
            this.a = card;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (m09.this.U() != null) {
                Intent intent = new Intent("play");
                intent.putExtra("key_position", m09.this.getLayoutPosition());
                m09.this.U().g0(m09.this.V(), this.a, intent);
            }
            new ReportPropertyBuilder().setEventName("Click").setAction("whatsapp_page").setProperty("extra_info", "click to preview whatsapp media").setProperty("card_id", 3002).reportEvent();
        }
    }

    public m09(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        if (rxFragment instanceof com.snaptube.premium.batch_download.a) {
            this.E = new k19(((com.snaptube.premium.batch_download.a) rxFragment).V1());
        }
    }

    public final void d1() {
        final View e1;
        Activity i = vv7.i(V());
        if ((i instanceof uo2) && (e1 = ((uo2) i).e1(DestinationType.DOWNLOAD)) != null) {
            e1.post(new Runnable() { // from class: o.l09
                @Override // java.lang.Runnable
                public final void run() {
                    m09.this.e1(e1);
                }
            });
        }
    }

    public final /* synthetic */ void e1(View view) {
        Bitmap bitmap;
        String n = ri0.n(this.r);
        ImageView imageView = this.z;
        if (imageView != null && n != null) {
            if (imageView.getDrawable() instanceof BitmapDrawable) {
                bitmap = ta0.a(((BitmapDrawable) this.z.getDrawable()).getBitmap());
            } else {
                bitmap = null;
            }
            ViewAnimatorHelper.n(this.z, view, n, bitmap, null);
        }
    }

    public final /* synthetic */ void f1(Card card, View view) {
        if (z19.h(card)) {
            q48.l(V(), R.string.toast_file_exist);
            return;
        }
        if (U() != null) {
            U().g0(V(), card, new Intent(NativeAdPresenter.DOWNLOAD));
        }
        RxBus.d().g(1085, z19.b(this.z));
        if (ri0.e(card, 20137)) {
            d1();
        }
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(final Card card) {
        super.m(card);
        if (z19.h(card)) {
            ik3.b(this.y, R.drawable.ic_finish, R.color.content_soft);
        } else {
            ik3.b(this.y, R.drawable.ic_download, R.color.content_main);
        }
        this.E.b(card);
        int k = z19.k(card);
        ImageView imageView = this.A;
        if (imageView != null) {
            if (k == 2) {
                imageView.setVisibility(8);
                this.C.setText(z19.f(card));
                this.B.setVisibility(0);
            } else {
                imageView.setVisibility(0);
                this.B.setVisibility(8);
            }
        }
        this.itemView.setOnClickListener(new a(card));
        ImageView imageView2 = this.y;
        if (imageView2 != null) {
            imageView2.setOnClickListener(new View.OnClickListener() { // from class: o.k09
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    m09.this.f1(card, view);
                }
            });
        }
        String d = z19.d(card);
        if (!TextUtils.isEmpty(this.D) && TextUtils.equals(this.D, d)) {
            return;
        }
        this.D = d;
        int k2 = ri0.k(getLayoutPosition());
        if (this.z != null) {
            if (TextUtils.isEmpty(d)) {
                this.z.setImageResource(k2);
            } else if (k == 1) {
                this.f.d(W()).o(d).f(k2).j(k2).g(this.z);
            } else if (k == 2) {
                this.f.d(W()).o(d).n(true).f(k2).j(k2).g(this.z);
            } else {
                this.z.setImageResource(k2);
            }
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.A = (ImageView) this.itemView.findViewById(R.id.iv_img_hint);
        this.itemView.findViewById(R.id.cover_container).setOutlineProvider(OutlineProviderReceiver.a.a());
        this.z = (ImageView) this.itemView.findViewById(R.id.cover_image);
        this.y = (ImageView) this.itemView.findViewById(R.id.down_image);
        this.B = this.itemView.findViewById(R.id.ll_duration);
        this.C = (TextView) this.itemView.findViewById(R.id.duration_tv);
        this.E.f(view);
        this.D = "";
    }
}
