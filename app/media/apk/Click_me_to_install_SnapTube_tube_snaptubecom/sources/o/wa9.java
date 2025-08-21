package o;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.firebase.remoteconfig.RemoteConfigConstants$ResponseFieldKey;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class wa9 extends h53 implements la3, s25 {
    public final View J;
    public final int K;
    public final TextView L;

    /* loaded from: classes4.dex */
    public static final class a extends RecyclerView.l {
        public final /* synthetic */ boolean a;
        public final /* synthetic */ wa9 b;

        public a(boolean z, wa9 wa9Var) {
            this.a = z;
            this.b = wa9Var;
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
                rect.left = this.b.t1();
            } else {
                rect.right = this.b.t1();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public wa9(@NotNull RxFragment rxFragment, @NotNull View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var, Integer.MAX_VALUE);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.J = view;
        o1(true);
        this.K = jk1.a(GlobalConfig.getAppContext(), 16.0f);
        View findViewById = view.findViewById(R.id.title);
        cr3.e(findViewById, "view.findViewById(R.id.title)");
        this.L = (TextView) findViewById;
    }

    public static final void s1(wa9 wa9Var, View view, View view2) {
        String str;
        cr3.f(wa9Var, "this$0");
        Card card = wa9Var.r;
        if (card != null) {
            str = card.action;
        } else {
            str = null;
        }
        if (str != null && !wq7.A(str)) {
            Context context = view.getContext();
            Card card2 = wa9Var.r;
            wa9Var.S(context, wa9Var, card2, card2.action);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final int t1() {
        return this.K;
    }

    private final int u1() {
        return this.K;
    }

    @Override // o.s25
    public RecyclerView.LayoutManager J() {
        RecyclerView recyclerView = this.I;
        if (recyclerView != null) {
            return recyclerView.getLayoutManager();
        }
        return null;
    }

    @Override // o.wu4
    public String Y(Card card) {
        Card card2;
        List<Card> list;
        if (card != null && (list = card.subcard) != null) {
            card2 = (Card) CollectionsKt___CollectionsKt.b0(list, 0);
        } else {
            card2 = null;
        }
        return super.Y(card2);
    }

    @Override // o.s25
    public String getId() {
        return String.valueOf(getItemId());
    }

    @Override // o.h53, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        CardAnnotation a2;
        boolean z;
        super.m(card);
        String str = null;
        Object obj = null;
        str = null;
        int i = 0;
        boolean z2 = true;
        if (card != null && (a2 = li0.a(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE)) != null) {
            ex3 b = ve6.b(String.class);
            if (cr3.a(b, ve6.b(Boolean.TYPE))) {
                Integer num = a2.intValue;
                if (num != null && num.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                obj = Boolean.valueOf(z);
            } else if (cr3.a(b, ve6.b(Integer.class))) {
                obj = a2.intValue;
            } else if (cr3.a(b, ve6.b(String.class))) {
                obj = a2.stringValue;
            } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                obj = a2.doubleValue;
            } else if (cr3.a(b, ve6.b(Long.TYPE))) {
                obj = a2.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + String.class));
            }
            str = (String) obj;
        }
        TextView textView = this.L;
        if (str != null && str.length() != 0) {
            z2 = false;
        }
        if (z2) {
            i = 8;
        }
        textView.setVisibility(i);
        this.L.setText(str);
    }

    @Override // o.h53, o.bw0, o.xc3
    public void s(int i, final View view) {
        RecyclerView recyclerView;
        boolean z;
        Context context;
        Resources resources;
        super.s(i, view);
        if (view != null) {
            recyclerView = (RecyclerView) view.findViewById(R.id.horizontal_sliding_card);
        } else {
            recyclerView = null;
        }
        int u1 = u1();
        if (recyclerView != null) {
            recyclerView.setPadding(u1, recyclerView.getPaddingTop(), u1, recyclerView.getPaddingBottom());
        }
        if (view != null && (context = view.getContext()) != null && (resources = context.getResources()) != null) {
            z = resources.getBoolean(R.bool.is_right_to_left);
        } else {
            z = false;
        }
        if (recyclerView != null) {
            recyclerView.addItemDecoration(new a(z, this));
        }
        if (view != null) {
            view.setOnClickListener(new View.OnClickListener() { // from class: o.va9
                @Override // android.view.View.OnClickListener
                public final void onClick(View view2) {
                    wa9.s1(wa9.this, view, view2);
                }
            });
        }
    }

    @Override // o.bw0
    public int x0() {
        return getAdapterPosition();
    }
}
