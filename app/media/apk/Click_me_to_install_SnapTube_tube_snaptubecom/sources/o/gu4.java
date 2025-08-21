package o;

import android.os.Looper;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class gu4 extends RecyclerView.Adapter {
    public static final Card g = new Card.Builder().cardId(1).build();
    public final WeakReference a;
    public List b;
    public boolean c = false;
    public boolean d = false;
    public boolean e = false;
    public hm6 f;

    /* loaded from: classes3.dex */
    public class a implements Runnable {
        public final /* synthetic */ boolean a;

        public a(boolean z) {
            this.a = z;
        }

        @Override // java.lang.Runnable
        public void run() {
            gu4.this.c = this.a;
            gu4.this.d = this.a;
            gu4.this.notifyDataSetChanged();
        }
    }

    /* loaded from: classes3.dex */
    public class b extends g.b {
        public final /* synthetic */ List a;
        public final /* synthetic */ List b;

        public b(List list, List list2) {
            this.a = list;
            this.b = list2;
        }

        public final boolean a(int i, int i2) {
            return ((Card) this.a.get(i)).equals((Card) this.b.get(i2));
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areContentsTheSame(int i, int i2) {
            return a(i, i2);
        }

        @Override // androidx.recyclerview.widget.g.b
        public boolean areItemsTheSame(int i, int i2) {
            return a(i, i2);
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getNewListSize() {
            List list = this.b;
            if (list != null) {
                return list.size();
            }
            return 0;
        }

        @Override // androidx.recyclerview.widget.g.b
        public int getOldListSize() {
            List list = this.a;
            if (list != null) {
                return list.size();
            }
            return 0;
        }
    }

    public gu4(RxFragment rxFragment) {
        this.a = new WeakReference(rxFragment);
    }

    public void A(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                z((Card) it2.next());
            }
        }
    }

    public boolean B(Card card, Card card2, List list, int i) {
        if (ru0.c(list) || i >= list.size()) {
            return false;
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        Iterator it2 = this.b.iterator();
        int i2 = -1;
        while (true) {
            if (it2.hasNext()) {
                i2++;
                if (((Card) it2.next()) == card) {
                    break;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 == -1) {
            return false;
        }
        this.b.set(i2, card2);
        notifyItemChanged(i2);
        int i3 = i2 - 1;
        int f = ri0.f(card, 20072);
        for (int size = (list.size() - i) - 1; i3 >= 0 && size >= 0 && f == ((Card) this.b.get(i3)).cardId.intValue(); size--) {
            this.b.remove(i3);
            i3--;
        }
        int i4 = i3 + 1;
        notifyItemRangeRemoved(i4, i2 - i4);
        return true;
    }

    public final void C(boolean z) {
        this.e = z;
    }

    public void D(hm6 hm6Var) {
        this.f = hm6Var;
    }

    public final boolean E() {
        if (this.c && v()) {
            return true;
        }
        return false;
    }

    public void F(boolean z) {
        List list = this.b;
        if (list != null && !list.isEmpty()) {
            int size = list.size() - 1;
            Card card = (Card) list.get(size);
            if (card.cardId.equals(2)) {
                list.remove(card);
                notifyItemRemoved(size);
            }
            r(true, z);
        }
    }

    public void G() {
        this.c = true;
        this.e = true;
        this.d = true;
        notifyDataSetChanged();
    }

    public void H(int i, List list, boolean z) {
        List emptyList;
        C(z);
        List list2 = this.b;
        if (list2 != null) {
            emptyList = list2.subList(0, i);
        } else {
            emptyList = Collections.emptyList();
        }
        if (list == null && i == 0) {
            this.b = null;
        } else if (list == null && i > 0) {
            this.b = new ArrayList(emptyList);
        } else if (list != null) {
            ArrayList arrayList = new ArrayList(emptyList);
            this.b = arrayList;
            arrayList.addAll(list);
        }
        this.d = E();
        notifyDataSetChanged();
    }

    public void I(List list) {
        J(list, false);
    }

    public void J(List list, boolean z) {
        H(0, list, z);
    }

    public final void K(boolean z) {
        q18.a.post(new a(z));
    }

    public void L(int i, Card card) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        if (i >= 0 && i < this.b.size()) {
            this.b.set(i, card);
            notifyItemChanged(i);
        }
    }

    public void M(Card card, Card card2) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        int i = 0;
        while (true) {
            if (i < this.b.size()) {
                if (this.b.get(i) == card) {
                    break;
                }
                i++;
            } else {
                i = -1;
                break;
            }
        }
        if (i != -1) {
            this.b.set(i, card2);
            notifyItemChanged(i);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemCount() {
        List list = this.b;
        if (list == null) {
            return 0;
        }
        boolean z = this.d;
        int size = list.size();
        if (z) {
            return size + 1;
        }
        return size;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public long getItemId(int i) {
        Card s = s(i);
        if (s == null) {
            return -1L;
        }
        Long l = s.listId;
        if (l != null) {
            return l.longValue();
        }
        Long valueOf = Long.valueOf(Card.generateListId());
        s.listId = valueOf;
        return valueOf.longValue();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public int getItemViewType(int i) {
        Card s = s(i);
        if (s != null && s.isIndependentContainer) {
            return (i << 16) | s.cardId.intValue();
        }
        return this.f.x0(i, s);
    }

    public void k(int i, Card card) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(i, card);
        notifyItemInserted(i);
    }

    public void l(Card card) {
        if (this.b == null) {
            this.b = new ArrayList();
        }
        this.b.add(card);
        notifyItemInserted(this.b.size());
    }

    public boolean m(Card card, Card card2, List list, int i) {
        if (ru0.c(list) || i >= list.size()) {
            return false;
        }
        if (this.b == null) {
            this.b = new ArrayList();
        }
        Iterator it2 = this.b.iterator();
        int i2 = -1;
        while (true) {
            if (it2.hasNext()) {
                i2++;
                if (((Card) it2.next()) == card) {
                    break;
                }
            } else {
                i2 = -1;
                break;
            }
        }
        if (i2 == -1) {
            return false;
        }
        this.b.set(i2, card2);
        for (int size = list.size() - 1; size >= i; size--) {
            this.b.add(i2, (Card) list.get(size));
        }
        notifyItemRangeInserted(i2, list.size() - i);
        notifyItemChanged((i2 + list.size()) - i);
        return true;
    }

    public void n(int i, List list) {
        o(i, list, this.e);
    }

    public void o(int i, List list, boolean z) {
        int size;
        List list2 = this.b;
        if (list2 == null) {
            size = 0;
        } else {
            size = list2.size();
        }
        if (i < 0) {
            i = size;
        }
        List list3 = this.b;
        if (list3 == null) {
            this.b = new ArrayList(list);
        } else {
            list3.addAll(i, list);
        }
        int size2 = list.size();
        boolean w = w();
        C(z);
        if (w) {
            notifyItemRemoved(size);
        }
        this.d = E();
        notifyItemRangeInserted(i, size2);
        if (this.d) {
            notifyItemInserted(this.b.size());
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i) {
        x(a0Var, i, null);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public RecyclerView.a0 onCreateViewHolder(ViewGroup viewGroup, int i) {
        RecyclerView.a0 W1 = this.f.W1((RxFragment) this.a.get(), viewGroup, 65535 & i, this);
        if (W1.itemView.getParent() != null) {
            ProductionEnv.logException("RecycleViewIllegalStateException", new IllegalStateException("item view attached parent view, view type is: " + i + " ,viewGroup is" + W1.itemView.getParent() + " , fragment is " + this.a.get() + " ,activity is " + ((RxFragment) this.a.get()).getActivity()));
            av8.a(W1.itemView);
        }
        return W1;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewAttachedToWindow(RecyclerView.a0 a0Var) {
        super.onViewAttachedToWindow(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewDetachedFromWindow(RecyclerView.a0 a0Var) {
        super.onViewDetachedFromWindow(a0Var);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onViewRecycled(RecyclerView.a0 a0Var) {
        super.onViewRecycled(a0Var);
        if (a0Var instanceof wu4) {
            ((wu4) a0Var).b0();
        }
    }

    public void p(List list, boolean z) {
        o(-1, list, z);
    }

    public void q(List list) {
        List list2;
        g.e c = androidx.recyclerview.widget.g.c(new b(t(), list), true);
        this.b = list;
        c.c(this);
        if (w() && (list2 = this.b) != null) {
            notifyItemChanged(list2.size());
        }
    }

    public void r(boolean z, boolean z2) {
        if (this.c == z) {
            return;
        }
        if (Looper.getMainLooper() != Looper.myLooper()) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("not in main thread, check notifyDataSetChanged"));
        }
        if (z2) {
            K(z);
            return;
        }
        this.c = z;
        this.d = z;
        notifyDataSetChanged();
    }

    public Card s(int i) {
        int size;
        List list = this.b;
        if (list != null && i >= 0) {
            if (i >= list.size()) {
                return g;
            }
            return (Card) this.b.get(i);
        }
        StringBuilder sb = new StringBuilder();
        sb.append("invalid card position: position=");
        sb.append(i);
        sb.append(", size=");
        List list2 = this.b;
        if (list2 == null) {
            size = -1;
        } else {
            size = list2.size();
        }
        sb.append(size);
        ProductionEnv.d("list", sb.toString());
        return null;
    }

    public List t() {
        return this.b;
    }

    public boolean u() {
        return ru0.c(this.b);
    }

    public boolean v() {
        return this.e;
    }

    public final boolean w() {
        if (this.c && this.d) {
            return true;
        }
        return false;
    }

    public final void x(RecyclerView.a0 a0Var, int i, List list) {
        Card s = s(i);
        if (a0Var instanceof xc3) {
            if (list != null && !list.isEmpty()) {
                ((xc3) a0Var).H(s, list);
            } else {
                ((xc3) a0Var).m(s);
            }
        }
    }

    public void y(int i) {
        List list = this.b;
        if (list != null && !list.isEmpty() && i >= 0 && i < this.b.size()) {
            this.b.remove(i);
            notifyItemRemoved(i);
        }
    }

    public void z(Card card) {
        List list;
        if (card != null && (list = this.b) != null && !list.isEmpty()) {
            int i = 0;
            while (true) {
                if (i < this.b.size()) {
                    Card card2 = (Card) this.b.get(i);
                    if (card2 != null && card2.toString().equals(card.toString())) {
                        break;
                    }
                    i++;
                } else {
                    i = -1;
                    break;
                }
            }
            if (i != -1) {
                this.b.remove(card);
                notifyItemRemoved(i);
            }
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public void onBindViewHolder(RecyclerView.a0 a0Var, int i, List list) {
        x(a0Var, i, list);
    }
}
