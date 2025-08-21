package com.wandoujia.zendesk.history;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.ui.library.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.R$string;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.em.common.protomodel.CardData;
import com.wandoujia.feedback.R$id;
import java.util.List;
import java.util.Locale;
import kotlin.b;
import o.bw0;
import o.cp4;
import o.cr3;
import o.dd8;
import o.ex3;
import o.i14;
import o.li0;
import o.nf1;
import o.rd1;
import o.tu2;
import o.v33;
import o.vc3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class HistoryFeedbackDetailCardViewHolder extends bw0 {
    public static final a E = new a(null);
    public final i14 A;
    public final i14 B;
    public final i14 C;
    public final i14 D;
    public final i14 y;
    public final i14 z;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryFeedbackDetailCardViewHolder(@NotNull RxFragment rxFragment, @NotNull final View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.y = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailCardViewHolder$ivAvatar$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final ImageView invoke() {
                return (ImageView) view.findViewById(R$id.iv_avatar);
            }
        });
        this.z = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailCardViewHolder$tvName$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final TextView invoke() {
                return (TextView) view.findViewById(R$id.tv_name);
            }
        });
        this.A = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailCardViewHolder$tvTime$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final TextView invoke() {
                return (TextView) view.findViewById(R$id.tv_time);
            }
        });
        this.B = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailCardViewHolder$tvTitle$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final TextView invoke() {
                return (TextView) view.findViewById(R$id.tv_title);
            }
        });
        this.C = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailCardViewHolder$rvMediaThumbnail$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final RecyclerView invoke() {
                return (RecyclerView) view.findViewById(R$id.rv_list);
            }
        });
        this.D = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailCardViewHolder$adapter$2
            @Override // o.tu2
            @NotNull
            public final cp4 invoke() {
                return new cp4();
            }
        });
    }

    private final TextView e1() {
        Object value = this.A.getValue();
        cr3.e(value, "<get-tvTime>(...)");
        return (TextView) value;
    }

    private final TextView f1() {
        Object value = this.B.getValue();
        cr3.e(value, "<get-tvTitle>(...)");
        return (TextView) value;
    }

    public final cp4 Z0() {
        return (cp4) this.D.getValue();
    }

    public final ImageView a1() {
        Object value = this.y.getValue();
        cr3.e(value, "<get-ivAvatar>(...)");
        return (ImageView) value;
    }

    public final RecyclerView b1() {
        Object value = this.C.getValue();
        cr3.e(value, "<get-rvMediaThumbnail>(...)");
        return (RecyclerView) value;
    }

    public final TextView d1() {
        Object value = this.z.getValue();
        cr3.e(value, "<get-tvName>(...)");
        return (TextView) value;
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        String str;
        Long l;
        long j;
        String str2;
        Boolean bool;
        int i;
        Context V;
        int i2;
        Object obj;
        Object obj2;
        boolean z;
        Object obj3;
        boolean z2;
        Object obj4;
        boolean z3;
        if (card == null) {
            return;
        }
        TextView d1 = d1();
        CardAnnotation a2 = li0.a(card, 20005);
        boolean z4 = true;
        List list = null;
        if (a2 != null) {
            ex3 b = ve6.b(String.class);
            if (cr3.a(b, ve6.b(Boolean.TYPE))) {
                Integer num = a2.intValue;
                if (num != null && num.intValue() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                obj4 = Boolean.valueOf(z3);
            } else if (cr3.a(b, ve6.b(Integer.class))) {
                obj4 = a2.intValue;
            } else if (cr3.a(b, ve6.b(String.class))) {
                obj4 = a2.stringValue;
            } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                obj4 = a2.doubleValue;
            } else if (cr3.a(b, ve6.b(Long.TYPE))) {
                obj4 = a2.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + String.class));
                obj4 = null;
            }
            str = (String) obj4;
        } else {
            str = null;
        }
        String str3 = "";
        if (str == null) {
            str = "";
        }
        d1.setText(str);
        TextView e1 = e1();
        CardAnnotation a3 = li0.a(card, 11);
        if (a3 != null) {
            ex3 b2 = ve6.b(Long.class);
            if (cr3.a(b2, ve6.b(Boolean.TYPE))) {
                Integer num2 = a3.intValue;
                if (num2 != null && num2.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                obj3 = Boolean.valueOf(z2);
            } else if (cr3.a(b2, ve6.b(Integer.class))) {
                obj3 = a3.intValue;
            } else if (cr3.a(b2, ve6.b(String.class))) {
                obj3 = a3.stringValue;
            } else if (cr3.a(b2, ve6.b(Double.TYPE))) {
                obj3 = a3.doubleValue;
            } else if (cr3.a(b2, ve6.b(Long.TYPE))) {
                obj3 = a3.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Long.class));
                obj3 = null;
            }
            l = (Long) obj3;
        } else {
            l = null;
        }
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        e1.setText(rd1.j(j, Locale.US));
        TextView f1 = f1();
        CardAnnotation a4 = li0.a(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
        if (a4 != null) {
            ex3 b3 = ve6.b(String.class);
            if (cr3.a(b3, ve6.b(Boolean.TYPE))) {
                Integer num3 = a4.intValue;
                if (num3 != null && num3.intValue() == 1) {
                    z = true;
                } else {
                    z = false;
                }
                obj2 = Boolean.valueOf(z);
            } else if (cr3.a(b3, ve6.b(Integer.class))) {
                obj2 = a4.intValue;
            } else if (cr3.a(b3, ve6.b(String.class))) {
                obj2 = a4.stringValue;
            } else if (cr3.a(b3, ve6.b(Double.TYPE))) {
                obj2 = a4.doubleValue;
            } else if (cr3.a(b3, ve6.b(Long.TYPE))) {
                obj2 = a4.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + String.class));
                obj2 = null;
            }
            str2 = (String) obj2;
        } else {
            str2 = null;
        }
        if (str2 != null) {
            str3 = str2;
        }
        f1.setText(str3);
        CardAnnotation a5 = li0.a(card, 20063);
        if (a5 != null) {
            ex3 b4 = ve6.b(Boolean.class);
            if (cr3.a(b4, ve6.b(Boolean.TYPE))) {
                Integer num4 = a5.intValue;
                obj = Boolean.valueOf((num4 == null || num4.intValue() != 1) ? false : false);
            } else if (cr3.a(b4, ve6.b(Integer.class))) {
                obj = a5.intValue;
            } else if (cr3.a(b4, ve6.b(String.class))) {
                obj = a5.stringValue;
            } else if (cr3.a(b4, ve6.b(Double.TYPE))) {
                obj = a5.doubleValue;
            } else if (cr3.a(b4, ve6.b(Long.TYPE))) {
                obj = a5.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Boolean.class));
                obj = null;
            }
            bool = (Boolean) obj;
        } else {
            bool = null;
        }
        if (bool != null) {
            boolean booleanValue = bool.booleanValue();
            ImageView a1 = a1();
            if (booleanValue) {
                i = R$drawable.ic_user_colored;
            } else {
                i = R$drawable.ic_snaptube_colored;
            }
            a1.setImageResource(i);
            TextView d12 = d1();
            if (booleanValue) {
                V = V();
                i2 = R$string.me;
            } else {
                V = V();
                i2 = R$string.snaptube;
            }
            d12.setText(V.getString(i2));
        } else {
            HistoryFeedbackDetailCardViewHolder$updateFields$3 historyFeedbackDetailCardViewHolder$updateFields$3 = new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackDetailCardViewHolder$updateFields$3
                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m372invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m372invoke() {
                    ProductionEnv.throwExceptForDebugging("UnExpectedException", new IllegalStateException("ANNOTATION_IS_OWNER cannot be null"));
                }
            };
        }
        CardData cardData = card.data;
        if (cardData != null) {
            if (!(cardData instanceof v33)) {
                cardData = null;
            }
            v33 v33Var = (v33) cardData;
            if (v33Var != null) {
                list = v33Var.c();
            }
        }
        if (list != null && !list.isEmpty()) {
            b1().setVisibility(0);
            Z0().setList(list);
            return;
        }
        b1().setVisibility(8);
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        b1().setLayoutManager(new StaggeredGridLayoutManager(4, 1));
        b1().setAdapter(Z0());
    }
}
