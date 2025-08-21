package o;

import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.MenuItem;
import android.view.View;
import android.widget.PopupMenu;
import androidx.core.view.ViewCompat;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$menu;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$string;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class kq4 extends bw0 implements c83 {
    public View A;
    public b83 B;
    public PopupMenu y;
    public boolean z;

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(RxBus.d dVar) {
            kq4.this.Z0();
        }
    }

    /* loaded from: classes3.dex */
    public class b implements PopupMenu.OnMenuItemClickListener {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // android.widget.PopupMenu.OnMenuItemClickListener
        public boolean onMenuItemClick(MenuItem menuItem) {
            if (!ViewCompat.isAttachedToWindow(this.a)) {
                return false;
            }
            return kq4.this.h1(this.a, menuItem);
        }
    }

    public kq4(RxFragment rxFragment, View view, vc3 vc3Var) {
        this(rxFragment, view, vc3Var, true);
    }

    @Override // o.c83
    public void F() {
        Intent intent = new Intent("snaptube.intent.action.SHARE");
        intent.setData(Uri.parse(this.r.action));
        CardAnnotation c = ri0.c(this.r, 20036);
        CardAnnotation c2 = ri0.c(this.r, 20009);
        if (c != null && !TextUtils.isEmpty(c.stringValue)) {
            intent.putExtra("playlist_video_count", c.stringValue);
        }
        if (c2 != null && !TextUtils.isEmpty(c2.stringValue)) {
            intent.putExtra("share_channel", c2.stringValue);
        }
        CardAnnotation c3 = ri0.c(this.r, 20008);
        if (c3 != null && !TextUtils.isEmpty(c3.stringValue)) {
            intent.putExtra("channel_subscribers", c3.stringValue);
        }
        CardAnnotation c4 = ri0.c(this.r, 20051);
        if (c4 != null && !TextUtils.isEmpty(c4.stringValue)) {
            intent.putExtra("query", c4.stringValue);
        }
        CardAnnotation c5 = ri0.c(this.r, 20105);
        if (c5 != null && !TextUtils.isEmpty(c5.stringValue)) {
            intent.putExtra("query_from", c5.stringValue);
        }
        intent.putExtra("adapter_position", getAdapterPosition());
        g1(intent);
        R(V(), this, t0(), intent);
    }

    public void Z0() {
        PopupMenu popupMenu = this.y;
        if (popupMenu != null) {
            popupMenu.dismiss();
            this.y = null;
        }
    }

    public void a1() {
        Card card = this.r;
        if (card != null && card.action != null) {
            Intent intent = new Intent("snaptube.intent.action.DOWNLOAD");
            intent.setData(Uri.parse(this.r.action));
            intent.putExtra("card_pos", x0());
            intent.putExtra("from", Z());
            String Y = Y(this.r);
            if (!TextUtils.isEmpty(Y)) {
                intent.putExtra(IntentUtil.POS, Y);
            }
            R(V(), this, t0(), intent);
        }
    }

    public int b1() {
        return R$menu.more_share_menu;
    }

    public final void d1(Card card) {
        boolean z;
        if (card == null) {
            return;
        }
        int i = 0;
        if (!e1() && TextUtils.isEmpty(ri0.h(card, 20036)) && TextUtils.isEmpty(ri0.h(card, 20004)) && TextUtils.isEmpty(ri0.h(card, 20023))) {
            z = false;
        } else {
            z = true;
        }
        i = (this.z && z) ? 8 : 8;
        View view = this.A;
        if (view != null) {
            view.setVisibility(i);
        }
    }

    public boolean e1() {
        return false;
    }

    public void f1(View view) {
        String str;
        Intent b2 = dq3.b(t0().action);
        if (b2 != null) {
            str = b2.getStringExtra(IntentUtil.POS);
        } else {
            str = null;
        }
        Intent intent = new Intent("snaptube.intent.action.LISTEN_ALL");
        String E = ri0.E(t0());
        if (!TextUtils.isEmpty(E)) {
            intent.setData(Uri.parse("https://snaptubeapp.com").buildUpon().path("/list/youtube/playlist").appendQueryParameter("url", E).build());
            intent.putExtra(IntentUtil.POS, str);
            R(V(), this, t0(), intent);
        }
        jw5.c(str);
    }

    public boolean h1(View view, MenuItem menuItem) {
        if (menuItem.getItemId() == R$id.action_share) {
            F();
            return true;
        }
        return false;
    }

    public final void i1() {
        if (this.y.getMenu() != null && this.y.getMenu().findItem(R$id.action_share) != null) {
            k77.a(this.r);
        }
    }

    public void l1(boolean z) {
        int i;
        View view = this.A;
        if (view != null) {
            if (z) {
                i = 0;
            } else {
                i = 8;
            }
            view.setVisibility(i);
            this.z = z;
        }
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        d1(card);
        m1(card);
    }

    public final void m1(Card card) {
        if (ah5.b() && zs7.a(ri0.E(card))) {
            this.B = new op1(this.z, this);
        } else {
            this.B = new v67(false, this);
        }
        this.B.a(this.itemView);
    }

    public void n1(View view) {
        Z0();
        if (!vv7.U(view.getContext())) {
            return;
        }
        PopupMenu popupMenu = new PopupMenu(view.getContext(), view, 8388613);
        this.y = popupMenu;
        popupMenu.getMenuInflater().inflate(b1(), this.y.getMenu());
        this.y.setOnMenuItemClickListener(new b(view));
        this.y.show();
        i1();
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        View findViewById = this.itemView.findViewById(R$id.more_details);
        this.A = findViewById;
        if (findViewById != null) {
            findViewById.setOnClickListener(new View.OnClickListener() { // from class: o.jq4
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    kq4.this.f1(view2);
                }
            });
        }
    }

    @Override // o.c83
    public void x() {
        if (!z35.B(GlobalConfig.getAppContext())) {
            q48.e(GlobalConfig.getAppContext(), R$string.no_network_tips2);
        } else {
            a1();
        }
    }

    public kq4(RxFragment rxFragment, View view, vc3 vc3Var, boolean z) {
        super(rxFragment, view, vc3Var);
        RxBus.d().c(1041).g(W().B2(FragmentEvent.DESTROY_VIEW)).r0(new a());
        l1(!z);
        this.z = z;
    }

    public void g1(Intent intent) {
    }
}
