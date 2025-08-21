package com.snaptube.mixed_list.view.card;

import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import o.iu;
import o.ri0;
import o.vc3;
import o.y55;
/* loaded from: classes3.dex */
public class a extends iu {
    public long K;
    public long L;
    public ImageView M;
    public TextView N;
    public ImageView O;
    public TextView P;
    public View Q;
    public long R;

    public a(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    public void A1(View view) {
        onClick(view);
    }

    public boolean B1() {
        D1();
        return true;
    }

    public final void C1() {
        this.M.setVisibility(0);
        this.N.setVisibility(0);
    }

    public final void D1() {
        this.P.setVisibility(0);
        this.O.setVisibility(0);
    }

    public final void E1() {
        CardAnnotation c = ri0.c(this.r, 10008);
        if (c != null && c.longValue.longValue() > 0) {
            this.R = c.longValue.longValue();
            C1();
            return;
        }
        u1();
    }

    @Override // o.iu, o.km8, o.kq4, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        E1();
        x1();
        p1();
    }

    public final void p1() {
        CardAnnotation s0 = s0(20034);
        CardAnnotation s02 = s0(20035);
        if (s0 != null && s02 != null && s0.longValue.longValue() >= 0 && s02.longValue.longValue() > s0.longValue.longValue()) {
            this.K = s0.longValue.longValue();
            this.L = s02.longValue.longValue();
        }
    }

    @Override // o.iu, o.kq4, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.M = (ImageView) this.itemView.findViewById(R$id.love);
        this.N = (TextView) this.itemView.findViewById(R$id.favorite_count);
        this.O = (ImageView) this.itemView.findViewById(R$id.iv_cover_not_interested);
        this.P = (TextView) this.itemView.findViewById(R$id.tv_not_interested);
        this.Q = this.itemView.findViewById(R$id.cover_container);
        this.P.setOnClickListener(new View.OnClickListener() { // from class: o.gx4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.snaptube.mixed_list.view.card.a.this.y1(view2);
            }
        });
        this.Q.setOnClickListener(new View.OnClickListener() { // from class: o.hx4
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                com.snaptube.mixed_list.view.card.a.this.A1(view2);
            }
        });
        this.Q.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.ix4
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                boolean z1;
                z1 = com.snaptube.mixed_list.view.card.a.this.z1(view2);
                return z1;
            }
        });
    }

    public void t1() {
        y55.d(this.r, this.itemView);
    }

    public final void u1() {
        this.M.setVisibility(8);
        this.N.setVisibility(8);
    }

    public void x1() {
        this.O.setVisibility(8);
        this.P.setVisibility(8);
    }

    @Override // o.iu, o.km8, o.bw0
    public Intent y0(Intent intent) {
        intent.putExtra("love_count", this.R);
        intent.putExtra("start_position", this.K);
        intent.putExtra("end_position", this.L);
        return super.y0(intent);
    }

    public final /* synthetic */ void y1(View view) {
        t1();
    }

    public final /* synthetic */ boolean z1(View view) {
        return B1();
    }
}
