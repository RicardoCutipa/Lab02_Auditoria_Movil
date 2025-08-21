package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.viewpager.widget.ViewPager;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.mixed_list.widget.AdaptiveViewPager;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
/* loaded from: classes3.dex */
public class ej7 extends wu4 implements ViewPager.i, View.OnClickListener, AdaptiveViewPager.c {
    public Card m;
    public AdaptiveViewPager n;

    /* renamed from: o  reason: collision with root package name */
    public LinearLayout f556o;
    public int p;
    public int q;

    public ej7(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.p = 0;
        this.q = -1;
    }

    public final View f0(ViewGroup viewGroup, Card card) {
        View inflate = LayoutInflater.from(this.itemView.getContext()).inflate(R$layout.view_snaplist_sliding_list_item, viewGroup, false);
        TextView textView = (TextView) inflate.findViewById(R$id.name);
        ImageView imageView = (ImageView) inflate.findViewById(R$id.icon);
        for (CardAnnotation cardAnnotation : card.annotation) {
            int intValue = cardAnnotation.annotationId.intValue();
            if (intValue != 20005) {
                if (intValue == 20006) {
                    this.f.d(W()).o(cardAnnotation.stringValue).j(R$drawable.bg_layer).g(imageView);
                }
            } else {
                textView.setText(cardAnnotation.stringValue);
            }
        }
        inflate.setTag(card);
        inflate.setOnClickListener(this);
        return inflate;
    }

    public final void g0(int i) {
        this.f556o.removeAllViews();
        this.n.removeOnPageChangeListener(this);
        if (i <= 1) {
            this.f556o.setVisibility(8);
            return;
        }
        this.f556o.setVisibility(0);
        int b = jk1.b(this.itemView.getContext(), 4);
        int i2 = (b / 2) * 3;
        for (int i3 = 0; i3 < i; i3++) {
            ImageView imageView = new ImageView(this.itemView.getContext());
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i2, i2);
            layoutParams.setMargins(b, 0, b, 0);
            imageView.setLayoutParams(layoutParams);
            imageView.setImageResource(R$drawable.selector_snaplist_sliding_list);
            this.f556o.addView(imageView);
        }
        this.f556o.getChildAt(0).setSelected(true);
        this.n.addOnPageChangeListener(this);
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        Card card2 = this.m;
        if (card2 != null && card2 == card) {
            return;
        }
        this.m = card;
        this.n.setSupportUnlimitedSliding(true);
        this.n.setChildren(this.m.subcard.size(), this);
    }

    @Override // com.snaptube.mixed_list.widget.AdaptiveViewPager.c
    public View n(ViewGroup viewGroup, int i) {
        return f0(viewGroup, this.m.subcard.get(i));
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        Card card = (Card) view.getTag();
        if (card == null) {
            return;
        }
        S(this.itemView.getContext(), this, card, card.action);
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void onPageScrollStateChanged(int i) {
        int i2;
        if (i == 0 && (i2 = this.q) != -1) {
            this.n.setCurrentItem(i2, false);
        }
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void onPageSelected(int i) {
        if (this.p <= 1) {
            return;
        }
        this.q = i;
        int f = this.n.f(i);
        if (i == 0) {
            this.q = this.p;
        } else if (i == this.p + 1) {
            this.q = 1;
        } else {
            this.q = -1;
        }
        for (int i2 = 0; i2 < this.f556o.getChildCount(); i2++) {
            if (i2 == f) {
                this.f556o.getChildAt(i2).setSelected(true);
            } else {
                this.f556o.getChildAt(i2).setSelected(false);
            }
        }
    }

    @Override // com.snaptube.mixed_list.widget.AdaptiveViewPager.c
    public void p(int i) {
        this.q = -1;
        this.p = i;
        g0(i);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        this.n = (AdaptiveViewPager) view.findViewById(R$id.view_pager);
        this.f556o = (LinearLayout) view.findViewById(R$id.dots_group);
    }

    @Override // androidx.viewpager.widget.ViewPager.i
    public void onPageScrolled(int i, float f, int i2) {
    }
}
