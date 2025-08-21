package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$bool;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public class kw6 extends h53 {
    public static final a J = new a(null);
    public static final int K = jk1.a(GlobalConfig.getAppContext(), 16.0f);

    /* loaded from: classes3.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes3.dex */
    public static final class b extends RecyclerView.l {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ kw6 b;

        public b(boolean z, kw6 kw6Var) {
            this.a = z;
            this.b = kw6Var;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.l
        public void getItemOffsets(Rect rect, View view, RecyclerView recyclerView, RecyclerView.x xVar) {
            cr3.f(rect, "outRect");
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(recyclerView, "parent");
            cr3.f(xVar, RemoteConfigConstants$ResponseFieldKey.STATE);
            int childAdapterPosition = recyclerView.getChildAdapterPosition(view);
            RecyclerView.Adapter adapter = recyclerView.getAdapter();
            cr3.c(adapter);
            if (childAdapterPosition == adapter.getItemCount() - 1) {
                if (this.a) {
                    rect.left = 0;
                } else {
                    rect.right = 0;
                }
            } else if (this.a) {
                rect.left = this.b.s1();
            } else {
                rect.right = this.b.s1();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public kw6(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, Integer.MAX_VALUE);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
    }

    public static final void r1(kw6 kw6Var, View view, View view2) {
        String str;
        cr3.f(kw6Var, "this$0");
        Card card = kw6Var.r;
        if (card != null) {
            str = card.action;
        } else {
            str = null;
        }
        if (str != null && !wq7.A(str)) {
            Context context = view.getContext();
            Card card2 = kw6Var.r;
            kw6Var.S(context, kw6Var, card2, card2.action);
        }
    }

    @Override // o.h53, o.bw0, o.xc3
    public void s(int i, final View view) {
        RecyclerView recyclerView;
        boolean z;
        Context context;
        Resources resources;
        super.s(i, view);
        if (view != null) {
            recyclerView = (RecyclerView) view.findViewById(R$id.horizontal_sliding_card);
        } else {
            recyclerView = null;
        }
        int t1 = t1();
        if (recyclerView != null) {
            recyclerView.setPadding(t1, recyclerView.getPaddingTop(), t1, recyclerView.getPaddingBottom());
        }
        if (view != null && (context = view.getContext()) != null && (resources = context.getResources()) != null) {
            z = resources.getBoolean(R$bool.is_right_to_left);
        } else {
            z = false;
        }
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new b(z, this));
        }
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.jw6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    kw6.r1(kw6.this, view, view2);
                }
            });
        }
    }

    public int s1() {
        return K;
    }

    public int t1() {
        return K;
    }
}
