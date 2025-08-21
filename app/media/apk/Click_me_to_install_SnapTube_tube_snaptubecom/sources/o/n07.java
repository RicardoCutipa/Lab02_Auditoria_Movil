package o;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.multiselect.MultiSelectDownloadFragment;
import com.snaptube.premium.R;
import com.snaptube.premium.views.viewanimator.ViewAnimatorHelper;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public class n07 extends qz6 implements ca3 {
    public View A;
    public TextView B;
    public TextView C;
    public ImageView D;
    public x17 z;

    /* loaded from: classes4.dex */
    public class a implements tu2 {
        public final /* synthetic */ f70 a;

        public a(f70 f70Var) {
            this.a = f70Var;
        }

        @Override // o.tu2
        /* renamed from: a */
        public dd8 invoke() {
            this.a.c((j24) n07.this.d.get());
            return null;
        }
    }

    public n07(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        if (rxFragment instanceof com.snaptube.premium.batch_download.a) {
            this.z = new x17(((com.snaptube.premium.batch_download.a) rxFragment).V1(), this);
        }
        this.D = (ImageView) view.findViewById(R.id.cover);
    }

    @Override // o.wu4
    public boolean S(Context context, wu4 wu4Var, Card card, String str) {
        Intent b;
        if (TextUtils.isEmpty(str) || (b = dq3.b(str)) == null) {
            return false;
        }
        b.putExtra("card_absolute_pos", getAdapterPosition());
        if ("snaptube.intent.action.DOWNLOAD".equals(b.getAction())) {
            b.putExtra("from", Z());
        }
        return R(context, wu4Var, card, b);
    }

    @Override // o.qz6
    public List a1() {
        return Collections.emptyList();
    }

    public boolean f1() {
        return hb9.p(V());
    }

    public boolean g1(Card card) {
        if (card.cardId.intValue() == 9) {
            return true;
        }
        return false;
    }

    public final List h1() {
        ArrayList arrayList = new ArrayList();
        LinkedList linkedList = new LinkedList(((MixedListFragment) this.d.get()).o3().t());
        while (!linkedList.isEmpty()) {
            Card card = (Card) linkedList.poll();
            if (card != null) {
                if (g1(card)) {
                    arrayList.add(card);
                }
                if (!ru0.c(card.subcard)) {
                    linkedList.addAll(0, card.subcard);
                }
            }
        }
        return arrayList;
    }

    @Override // o.qz6, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        String str;
        super.m(card);
        x17 x17Var = this.z;
        if (x17Var != null) {
            x17Var.c(card);
        }
        CardAnnotation s0 = s0(20008);
        String str2 = "";
        if (s0 == null) {
            str = "";
        } else {
            str = s0.stringValue;
        }
        if (TextUtils.isEmpty(str)) {
            this.B.setText("");
            CardAnnotation s02 = s0(20003);
            if (s02 != null) {
                str2 = s02.stringValue;
            }
            this.C.setText(str2);
        }
    }

    @Override // o.ca3
    public void o(Activity activity, ImageView imageView, View view, String str, Bitmap bitmap, f70 f70Var) {
        ViewAnimatorHelper.n(imageView, view, str, bitmap, new a(f70Var));
    }

    @Override // o.bw0, android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        FragmentActivity activity = ((RxFragment) this.d.get()).getActivity();
        if (activity != null && oq2.a(activity) && f1()) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.r);
            MultiSelectDownloadFragment.c3(activity.getSupportFragmentManager(), h1(), arrayList, "search_all");
            return true;
        }
        return true;
    }

    @Override // o.qz6, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        x17 x17Var = this.z;
        if (x17Var != null) {
            x17Var.h(view);
        }
        this.A = view.findViewById(R.id.download_image);
        this.B = (TextView) view.findViewById(R.id.description);
        this.C = (TextView) view.findViewById(R.id.sub_title);
    }

    public ImageView v() {
        return this.D;
    }
}
