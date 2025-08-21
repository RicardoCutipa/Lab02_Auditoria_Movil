package com.wandoujia.zendesk.history;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentViewModelLazyKt;
import androidx.lifecycle.d;
import androidx.lifecycle.n;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.base.ktx.ObservableKt;
import com.snaptube.ui.library.R$color;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import com.wandoujia.feedback.R$id;
import com.wandoujia.zendesk.FeedbackViewModel;
import com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder;
import java.util.Locale;
import kotlin.b;
import o.bw0;
import o.cr3;
import o.ex3;
import o.i14;
import o.li0;
import o.mt8;
import o.nt8;
import o.rd1;
import o.tu2;
import o.vc3;
import o.ve6;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class HistoryFeedbackCardViewHolder extends bw0 {
    public final i14 A;
    public final i14 B;
    public final i14 C;
    public final i14 D;
    public final i14 y;
    public final i14 z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HistoryFeedbackCardViewHolder(@NotNull final RxFragment rxFragment, @NotNull final View view, @NotNull vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.y = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$tvTime$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final TextView invoke() {
                return (TextView) view.findViewById(R$id.tv_time);
            }
        });
        this.z = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$tvTitle$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final TextView invoke() {
                return (TextView) view.findViewById(R$id.tv_title);
            }
        });
        this.A = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$ivRedDot$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final ImageView invoke() {
                return (ImageView) view.findViewById(R$id.iv_dot);
            }
        });
        this.B = b.b(new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$cvContent$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final View invoke() {
                return view.findViewById(R$id.cv_content);
            }
        });
        this.C = FragmentViewModelLazyKt.createViewModelLazy(rxFragment, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$special$$inlined$activityViewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = Fragment.this.requireActivity().getViewModelStore();
                cr3.e(viewModelStore, "requireActivity().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$special$$inlined$activityViewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                n.b defaultViewModelProviderFactory = Fragment.this.requireActivity().getDefaultViewModelProviderFactory();
                cr3.e(defaultViewModelProviderFactory, "requireActivity().defaultViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
        final tu2 tu2Var = new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$special$$inlined$viewModels$default$1
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final Fragment invoke() {
                return Fragment.this;
            }
        };
        this.D = FragmentViewModelLazyKt.createViewModelLazy(rxFragment, ve6.b(FeedbackViewModel.class), new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$special$$inlined$viewModels$default$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final mt8 invoke() {
                mt8 viewModelStore = ((nt8) tu2.this.invoke()).getViewModelStore();
                cr3.e(viewModelStore, "ownerProducer().viewModelStore");
                return viewModelStore;
            }
        }, new tu2() { // from class: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder$special$$inlined$viewModels$default$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final n.b invoke() {
                Object invoke = tu2.this.invoke();
                d dVar = invoke instanceof d ? (d) invoke : null;
                n.b defaultViewModelProviderFactory = dVar != null ? dVar.getDefaultViewModelProviderFactory() : null;
                if (defaultViewModelProviderFactory == null) {
                    defaultViewModelProviderFactory = rxFragment.getDefaultViewModelProviderFactory();
                }
                cr3.e(defaultViewModelProviderFactory, "(ownerProducer() as? Has…tViewModelProviderFactory");
                return defaultViewModelProviderFactory;
            }
        });
    }

    public static final void i1(HistoryFeedbackCardViewHolder historyFeedbackCardViewHolder, boolean z, long j, long j2, String str, long j3, View view) {
        FragmentManager parentFragmentManager;
        cr3.f(historyFeedbackCardViewHolder, "this$0");
        cr3.f(str, "$email");
        RxFragment rxFragment = (RxFragment) historyFeedbackCardViewHolder.d.get();
        if (rxFragment != null && (parentFragmentManager = rxFragment.getParentFragmentManager()) != null) {
            HistoryFeedbackDetailFragment.X.b(parentFragmentManager, j, j2, str, z, "history_feedback_card", j3);
        }
        if (!z) {
            ObservableKt.h(historyFeedbackCardViewHolder.h1().z0(j, j2));
            historyFeedbackCardViewHolder.h1().u0();
            historyFeedbackCardViewHolder.d1().t0(historyFeedbackCardViewHolder.getAdapterPosition());
            historyFeedbackCardViewHolder.l1(true);
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:10:0x0025, code lost:
        if (r6.intValue() == 1) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long a1(com.wandoujia.em.common.protomodel.Card r6) {
        /*
            r5 = this;
            r0 = 20122(0x4e9a, float:2.8197E-41)
            com.wandoujia.em.common.protomodel.CardAnnotation r6 = o.li0.a(r6, r0)
            r0 = 0
            if (r6 == 0) goto L85
            java.lang.Class<java.lang.Long> r1 = java.lang.Long.class
            o.ex3 r2 = o.ve6.b(r1)
            java.lang.Class r3 = java.lang.Boolean.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L2e
            java.lang.Integer r6 = r6.intValue
            if (r6 != 0) goto L20
            goto L28
        L20:
            int r6 = r6.intValue()
            r0 = 1
            if (r6 != r0) goto L28
            goto L29
        L28:
            r0 = 0
        L29:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r0)
            goto L83
        L2e:
            java.lang.Class<java.lang.Integer> r3 = java.lang.Integer.class
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L3d
            java.lang.Integer r0 = r6.intValue
            goto L83
        L3d:
            java.lang.Class<java.lang.String> r3 = java.lang.String.class
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L4c
            java.lang.String r0 = r6.stringValue
            goto L83
        L4c:
            java.lang.Class r3 = java.lang.Double.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r3 = o.cr3.a(r2, r3)
            if (r3 == 0) goto L5b
            java.lang.Double r0 = r6.doubleValue
            goto L83
        L5b:
            java.lang.Class r3 = java.lang.Long.TYPE
            o.ex3 r3 = o.ve6.b(r3)
            boolean r2 = o.cr3.a(r2, r3)
            if (r2 == 0) goto L6a
            java.lang.Long r0 = r6.longValue
            goto L83
        L6a:
            java.lang.IllegalArgumentException r6 = new java.lang.IllegalArgumentException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            java.lang.String r3 = "Unknown class: "
            r2.append(r3)
            r2.append(r1)
            java.lang.String r1 = r2.toString()
            r6.<init>(r1)
            com.snaptube.util.ProductionEnv.throwExceptForDebugging(r6)
        L83:
            java.lang.Long r0 = (java.lang.Long) r0
        L85:
            r1 = 0
            if (r0 == 0) goto L8e
            long r3 = r0.longValue()
            goto L8f
        L8e:
            r3 = r1
        L8f:
            int r6 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r6 != 0) goto La0
            java.lang.Long r6 = com.wandoujia.base.config.GlobalConfig.getFeedbackAuthorId()
            java.lang.String r0 = "getFeedbackAuthorId()"
            o.cr3.e(r6, r0)
            long r3 = r6.longValue()
        La0:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.wandoujia.zendesk.history.HistoryFeedbackCardViewHolder.a1(com.wandoujia.em.common.protomodel.Card):long");
    }

    public final View b1() {
        Object value = this.B.getValue();
        cr3.e(value, "<get-cvContent>(...)");
        return (View) value;
    }

    public final FeedbackViewModel d1() {
        return (FeedbackViewModel) this.D.getValue();
    }

    public final ImageView e1() {
        Object value = this.A.getValue();
        cr3.e(value, "<get-ivRedDot>(...)");
        return (ImageView) value;
    }

    public final TextView f1() {
        Object value = this.y.getValue();
        cr3.e(value, "<get-tvTime>(...)");
        return (TextView) value;
    }

    public final TextView g1() {
        Object value = this.z.getValue();
        cr3.e(value, "<get-tvTitle>(...)");
        return (TextView) value;
    }

    public final FeedbackViewModel h1() {
        return (FeedbackViewModel) this.C.getValue();
    }

    public final void l1(boolean z) {
        int i;
        TextView f1 = f1();
        Context context = f1().getContext();
        if (z) {
            i = R$color.content_soft;
        } else {
            i = R$color.content_main;
        }
        f1.setTextColor(ContextCompat.getColor(context, i));
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        Long l;
        long j;
        String str;
        Boolean bool;
        final boolean z;
        Long l2;
        final long j2;
        Long l3;
        final String str2;
        Boolean bool2;
        boolean z2;
        Boolean bool3;
        boolean z3;
        Boolean bool4;
        boolean z4;
        Boolean bool5;
        boolean z5;
        Boolean bool6;
        boolean z6;
        if (card == null) {
            return;
        }
        TextView f1 = f1();
        CardAnnotation a = li0.a(card, 11);
        int i = 0;
        String str3 = null;
        Object obj = null;
        boolean z7 = true;
        if (a != null) {
            ex3 b = ve6.b(Long.class);
            if (cr3.a(b, ve6.b(Boolean.TYPE))) {
                Integer num = a.intValue;
                if (num != null && num.intValue() == 1) {
                    z6 = true;
                } else {
                    z6 = false;
                }
                bool6 = Boolean.valueOf(z6);
            } else if (cr3.a(b, ve6.b(Integer.class))) {
                bool6 = a.intValue;
            } else if (cr3.a(b, ve6.b(String.class))) {
                bool6 = a.stringValue;
            } else if (cr3.a(b, ve6.b(Double.TYPE))) {
                bool6 = a.doubleValue;
            } else if (cr3.a(b, ve6.b(Long.TYPE))) {
                bool6 = a.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Long.class));
                bool6 = null;
            }
            l = (Long) bool6;
        } else {
            l = null;
        }
        long j3 = 0;
        if (l != null) {
            j = l.longValue();
        } else {
            j = 0;
        }
        f1.setText(rd1.j(j, Locale.US));
        TextView g1 = g1();
        CardAnnotation a2 = li0.a(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
        if (a2 != null) {
            ex3 b2 = ve6.b(String.class);
            if (cr3.a(b2, ve6.b(Boolean.TYPE))) {
                Integer num2 = a2.intValue;
                if (num2 != null && num2.intValue() == 1) {
                    z5 = true;
                } else {
                    z5 = false;
                }
                bool5 = Boolean.valueOf(z5);
            } else if (cr3.a(b2, ve6.b(Integer.class))) {
                bool5 = a2.intValue;
            } else if (cr3.a(b2, ve6.b(String.class))) {
                bool5 = a2.stringValue;
            } else if (cr3.a(b2, ve6.b(Double.TYPE))) {
                bool5 = a2.doubleValue;
            } else if (cr3.a(b2, ve6.b(Long.TYPE))) {
                bool5 = a2.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + String.class));
                bool5 = null;
            }
            str = (String) bool5;
        } else {
            str = null;
        }
        if (str == null) {
            str = "";
        }
        g1.setText(str);
        CardAnnotation a3 = li0.a(card, 20108);
        if (a3 != null) {
            ex3 b3 = ve6.b(Boolean.class);
            if (cr3.a(b3, ve6.b(Boolean.TYPE))) {
                Integer num3 = a3.intValue;
                if (num3 != null && num3.intValue() == 1) {
                    z4 = true;
                } else {
                    z4 = false;
                }
                bool4 = Boolean.valueOf(z4);
            } else if (cr3.a(b3, ve6.b(Integer.class))) {
                bool4 = a3.intValue;
            } else if (cr3.a(b3, ve6.b(String.class))) {
                bool4 = a3.stringValue;
            } else if (cr3.a(b3, ve6.b(Double.TYPE))) {
                bool4 = a3.doubleValue;
            } else if (cr3.a(b3, ve6.b(Long.TYPE))) {
                bool4 = a3.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Boolean.class));
                bool4 = null;
            }
            bool = bool4;
        } else {
            bool = null;
        }
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = true;
        }
        CardAnnotation a4 = li0.a(card, 17);
        if (a4 != null) {
            ex3 b4 = ve6.b(Long.class);
            if (cr3.a(b4, ve6.b(Boolean.TYPE))) {
                Integer num4 = a4.intValue;
                if (num4 != null && num4.intValue() == 1) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                bool3 = Boolean.valueOf(z3);
            } else if (cr3.a(b4, ve6.b(Integer.class))) {
                bool3 = a4.intValue;
            } else if (cr3.a(b4, ve6.b(String.class))) {
                bool3 = a4.stringValue;
            } else if (cr3.a(b4, ve6.b(Double.TYPE))) {
                bool3 = a4.doubleValue;
            } else if (cr3.a(b4, ve6.b(Long.TYPE))) {
                bool3 = a4.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Long.class));
                bool3 = null;
            }
            l2 = (Long) bool3;
        } else {
            l2 = null;
        }
        if (l2 != null) {
            j2 = l2.longValue();
        } else {
            j2 = 0;
        }
        CardAnnotation a5 = li0.a(card, 18);
        if (a5 != null) {
            ex3 b5 = ve6.b(Long.class);
            if (cr3.a(b5, ve6.b(Boolean.TYPE))) {
                Integer num5 = a5.intValue;
                if (num5 != null && num5.intValue() == 1) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                bool2 = Boolean.valueOf(z2);
            } else if (cr3.a(b5, ve6.b(Integer.class))) {
                bool2 = a5.intValue;
            } else if (cr3.a(b5, ve6.b(String.class))) {
                bool2 = a5.stringValue;
            } else if (cr3.a(b5, ve6.b(Double.TYPE))) {
                bool2 = a5.doubleValue;
            } else if (cr3.a(b5, ve6.b(Long.TYPE))) {
                bool2 = a5.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + Long.class));
                bool2 = null;
            }
            l3 = (Long) bool2;
        } else {
            l3 = null;
        }
        if (l3 != null) {
            j3 = l3.longValue();
        }
        final long j4 = j3;
        final long a1 = a1(card);
        CardAnnotation a6 = li0.a(card, 20138);
        if (a6 != null) {
            ex3 b6 = ve6.b(String.class);
            if (cr3.a(b6, ve6.b(Boolean.TYPE))) {
                Integer num6 = a6.intValue;
                obj = Boolean.valueOf((num6 == null || num6.intValue() != 1) ? false : false);
            } else if (cr3.a(b6, ve6.b(Integer.class))) {
                obj = a6.intValue;
            } else if (cr3.a(b6, ve6.b(String.class))) {
                obj = a6.stringValue;
            } else if (cr3.a(b6, ve6.b(Double.TYPE))) {
                obj = a6.doubleValue;
            } else if (cr3.a(b6, ve6.b(Long.TYPE))) {
                obj = a6.longValue;
            } else {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown class: " + String.class));
            }
            str3 = (String) obj;
        }
        if (str3 == null) {
            str2 = "";
        } else {
            str2 = str3;
        }
        l1(z);
        ImageView e1 = e1();
        if (!(!z)) {
            i = 8;
        }
        e1.setVisibility(i);
        b1().setOnClickListener(new View.OnClickListener() { // from class: o.u33
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                HistoryFeedbackCardViewHolder.i1(HistoryFeedbackCardViewHolder.this, z, j2, a1, str2, j4, view);
            }
        });
    }
}
