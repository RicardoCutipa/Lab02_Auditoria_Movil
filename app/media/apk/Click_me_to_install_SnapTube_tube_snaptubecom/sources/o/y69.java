package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import java.util.ArrayList;
import java.util.List;
/* loaded from: classes4.dex */
public class y69 extends bw0 {
    public int A;
    public List B;
    public final d C;
    public TextView y;
    public DrawableCompatTextView z;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            y69.this.g1(view);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends BaseAdapter {
        public b() {
        }

        @Override // android.widget.Adapter
        /* renamed from: a */
        public e getItem(int i) {
            return (e) y69.this.B.get(i);
        }

        @Override // android.widget.Adapter
        public int getCount() {
            return y69.this.B.size();
        }

        @Override // android.widget.Adapter
        public long getItemId(int i) {
            return i;
        }

        @Override // android.widget.Adapter
        public View getView(int i, View view, ViewGroup viewGroup) {
            LayoutInflater from = LayoutInflater.from(viewGroup.getContext());
            if (view == null) {
                view = from.inflate(R.layout.p4_dropdown_item_view, viewGroup, false);
            }
            ((TextView) view).setText(getItem(i).b);
            return view;
        }
    }

    /* loaded from: classes4.dex */
    public class c implements AdapterView.OnItemClickListener {
        public final /* synthetic */ androidx.appcompat.widget.o a;

        public c(androidx.appcompat.widget.o oVar) {
            this.a = oVar;
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (i != y69.this.A && i < y69.this.B.size()) {
                y69.this.A = i;
                y69.this.z.setText(((e) y69.this.B.get(y69.this.A)).b);
                if (y69.this.C != null) {
                    y69.this.C.i0(((e) y69.this.B.get(y69.this.A)).c);
                }
            }
            try {
                this.a.dismiss();
            } catch (Throwable unused) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public interface d {
        void i0(String str);

        void i1(int i);
    }

    /* loaded from: classes4.dex */
    public class e {
        public boolean a;
        public String b;
        public String c;

        public e(boolean z, String str, String str2) {
            this.a = z;
            this.b = str;
            this.c = str2;
        }
    }

    public y69(RxFragment rxFragment, View view, vc3 vc3Var, d dVar) {
        super(rxFragment, view, vc3Var);
        this.B = new ArrayList();
        this.C = dVar;
    }

    public final void g1(View view) {
        Context context = view.getContext();
        if (!k49.a(context, view)) {
            return;
        }
        androidx.appcompat.widget.o oVar = new androidx.appcompat.widget.o(context);
        b bVar = new b();
        oVar.y(bVar);
        oVar.y0(ib8.j(context, bVar));
        oVar.k0(this.z);
        oVar.t0(new c(oVar));
        oVar.a();
    }

    public final void h1(Card card) {
        if (card != null && !ru0.c(card.subcard)) {
            this.B.clear();
            int size = card.subcard.size();
            for (int i = 0; i < size; i++) {
                Card card2 = card.subcard.get(i);
                boolean z = true;
                if (ri0.f(card2, 20067) != 1) {
                    z = false;
                }
                String h = ri0.h(card2, 20016);
                this.B.add(new e(z, h, ri0.h(card2, 20061)));
                if (z) {
                    this.A = i;
                    this.z.setText(h);
                }
                d dVar = this.C;
                if (dVar != null) {
                    dVar.i1(this.A);
                }
            }
            this.z.setVisibility(0);
            this.z.setOnClickListener(new a());
            return;
        }
        this.z.setVisibility(8);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        this.y.setText(ri0.h(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE));
        h1(card);
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.y = (TextView) view.findViewById(R.id.tv_title);
        DrawableCompatTextView drawableCompatTextView = (DrawableCompatTextView) view.findViewById(R.id.tv_sort);
        this.z = drawableCompatTextView;
        drawableCompatTextView.setDrawable(R.drawable.ic_list_more, 1);
    }
}
