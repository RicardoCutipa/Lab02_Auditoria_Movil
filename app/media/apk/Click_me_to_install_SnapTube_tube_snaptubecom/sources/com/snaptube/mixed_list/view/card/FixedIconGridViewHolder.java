package com.snaptube.mixed_list.view.card;

import android.content.Context;
import android.view.View;
import androidx.annotation.DimenRes;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$dimen;
import com.snaptube.mixed_list.R$id;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$bool;
import com.wandoujia.em.common.protomodel.Card;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.bw0;
import o.cr3;
import o.gi7;
import o.i14;
import o.ib8;
import o.iu4;
import o.iw0;
import o.jk1;
import o.tu2;
import o.vc3;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes3.dex */
public final class FixedIconGridViewHolder extends bw0 {
    public RecyclerView y;
    public final i14 z;

    /* loaded from: classes3.dex */
    public static final class Template {
        public final Dimension a;
        public int b;
        public int c;

        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u000e\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\nj\u0002\b\u000bj\u0002\b\f¨\u0006\r"}, d2 = {"Lcom/snaptube/mixed_list/view/card/FixedIconGridViewHolder$Template$ContainerPadding;", "", "value", "", "(Ljava/lang/String;II)V", "getValue", "()I", "getPixelSize", "context", "Landroid/content/Context;", "SMALL", "NORMAL", "BIG", "mixed_list_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public enum ContainerPadding {
            SMALL(R$dimen.fixed_icon_container_padding_small),
            NORMAL(R$dimen.fixed_icon_container_padding_normal),
            BIG(R$dimen.fixed_icon_container_padding_big);
            
            private final int value;

            ContainerPadding(@DimenRes int i) {
                this.value = i;
            }

            public final int getPixelSize(@NotNull Context context) {
                cr3.f(context, "context");
                return context.getResources().getDimensionPixelSize(this.value);
            }

            public final int getValue() {
                return this.value;
            }
        }

        /* JADX WARN: Enum visitor error
        jadx.core.utils.exceptions.JadxRuntimeException: Init of enum THREE uses external variables
        	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:444)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByField(EnumVisitor.java:368)
        	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByWrappedInsn(EnumVisitor.java:333)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:318)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:258)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInvoke(EnumVisitor.java:289)
        	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
        	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
        	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
         */
        /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
        @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012¨\u0006\u0013"}, d2 = {"Lcom/snaptube/mixed_list/view/card/FixedIconGridViewHolder$Template$Dimension;", "", "iconCount", "", "spanCount", "containerPadding", "Lcom/snaptube/mixed_list/view/card/FixedIconGridViewHolder$Template$ContainerPadding;", "(Ljava/lang/String;IIILcom/snaptube/mixed_list/view/card/FixedIconGridViewHolder$Template$ContainerPadding;)V", "getContainerPadding", "()Lcom/snaptube/mixed_list/view/card/FixedIconGridViewHolder$Template$ContainerPadding;", "getIconCount", "()I", "getSpanCount", "THREE", "FOUR", "FIVE", "SIX", "EIGHT", "INVALID", "mixed_list_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
        /* loaded from: classes3.dex */
        public static final class Dimension {
            private static final /* synthetic */ Dimension[] $VALUES;
            public static final Dimension EIGHT;
            public static final Dimension FIVE;
            public static final Dimension FOUR;
            public static final Dimension INVALID;
            public static final Dimension SIX;
            public static final Dimension THREE;
            @NotNull
            private final ContainerPadding containerPadding;
            private final int iconCount;
            private final int spanCount;

            static {
                ContainerPadding containerPadding = ContainerPadding.BIG;
                THREE = new Dimension("THREE", 0, 3, 3, containerPadding);
                ContainerPadding containerPadding2 = ContainerPadding.NORMAL;
                FOUR = new Dimension("FOUR", 1, 4, 4, containerPadding2);
                FIVE = new Dimension("FIVE", 2, 5, 5, ContainerPadding.SMALL);
                SIX = new Dimension("SIX", 3, 6, 3, containerPadding);
                EIGHT = new Dimension("EIGHT", 4, 8, 4, containerPadding2);
                INVALID = new Dimension("INVALID", 5, -1, -1, containerPadding2);
                $VALUES = a();
            }

            private Dimension(String str, int i, int i2, int i3, ContainerPadding containerPadding) {
                this.iconCount = i2;
                this.spanCount = i3;
                this.containerPadding = containerPadding;
            }

            public static final /* synthetic */ Dimension[] a() {
                return new Dimension[]{THREE, FOUR, FIVE, SIX, EIGHT, INVALID};
            }

            public static Dimension valueOf(String str) {
                return (Dimension) Enum.valueOf(Dimension.class, str);
            }

            public static Dimension[] values() {
                return (Dimension[]) $VALUES.clone();
            }

            @NotNull
            public final ContainerPadding getContainerPadding() {
                return this.containerPadding;
            }

            public final int getIconCount() {
                return this.iconCount;
            }

            public final int getSpanCount() {
                return this.spanCount;
            }
        }

        public Template(Context context, int i) {
            cr3.f(context, "context");
            Dimension b = b(i);
            this.a = b;
            this.b = d(context, b);
            this.c = jk1.b(context, 8);
        }

        public final Dimension a() {
            return this.a;
        }

        public final Dimension b(int i) {
            switch (i) {
                case 3:
                    return Dimension.THREE;
                case 4:
                    return Dimension.FOUR;
                case 5:
                    return Dimension.FIVE;
                case 6:
                case 7:
                    return Dimension.SIX;
                case 8:
                    return Dimension.EIGHT;
                default:
                    return Dimension.INVALID;
            }
        }

        public final int c() {
            return this.b;
        }

        public final int d(Context context, Dimension dimension) {
            if (dimension == Dimension.INVALID) {
                return 0;
            }
            int d = ((ib8.d(context) - (dimension.getContainerPadding().getPixelSize(context) * 2)) - (dimension.getSpanCount() * context.getResources().getDimensionPixelSize(R$dimen.fixed_icon_width))) / (dimension.getSpanCount() - 1);
            if (d < 0) {
                return 0;
            }
            return d;
        }

        public final int e() {
            return this.c;
        }

        public final boolean f() {
            if (this.a != Dimension.INVALID) {
                return true;
            }
            return false;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FixedIconGridViewHolder(@NotNull final RxFragment rxFragment, @NotNull final View view, @NotNull final vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        cr3.f(rxFragment, "fragment");
        cr3.f(view, "itemView");
        cr3.f(vc3Var, "actionListener");
        this.z = kotlin.b.b(new tu2() { // from class: com.snaptube.mixed_list.view.card.FixedIconGridViewHolder$mAdapter$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final iw0 invoke() {
                return new iw0(RxFragment.this, view.getContext(), vc3Var);
            }
        });
    }

    private final void d1(List list) {
        if (list == null) {
            return;
        }
        Context context = this.itemView.getContext();
        cr3.e(context, "itemView.context");
        Template template = new Template(context, list.size());
        if (!template.f()) {
            return;
        }
        b1(template);
        Z0().I(CollectionsKt___CollectionsKt.C0(list, template.a().getIconCount()));
    }

    public final iu4 Z0() {
        return (iu4) this.z.getValue();
    }

    public final void a1(View view) {
        View findViewById = view.findViewById(R$id.fixed_icon_grid);
        cr3.e(findViewById, "view.findViewById(R.id.fixed_icon_grid)");
        RecyclerView recyclerView = (RecyclerView) findViewById;
        this.y = recyclerView;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            cr3.w("mRecyclerView");
            recyclerView = null;
        }
        recyclerView.setNestedScrollingEnabled(false);
        RecyclerView recyclerView3 = this.y;
        if (recyclerView3 == null) {
            cr3.w("mRecyclerView");
        } else {
            recyclerView2 = recyclerView3;
        }
        recyclerView2.setAdapter(Z0());
    }

    public final void b1(Template template) {
        RecyclerView recyclerView = this.y;
        RecyclerView recyclerView2 = null;
        if (recyclerView == null) {
            cr3.w("mRecyclerView");
            recyclerView = null;
        }
        Template.ContainerPadding containerPadding = template.a().getContainerPadding();
        Context context = this.itemView.getContext();
        cr3.e(context, "itemView.context");
        int pixelSize = containerPadding.getPixelSize(context);
        Template.ContainerPadding containerPadding2 = Template.ContainerPadding.NORMAL;
        Context context2 = this.itemView.getContext();
        cr3.e(context2, "itemView.context");
        int pixelSize2 = containerPadding2.getPixelSize(context2);
        Template.ContainerPadding containerPadding3 = template.a().getContainerPadding();
        Context context3 = this.itemView.getContext();
        cr3.e(context3, "itemView.context");
        int pixelSize3 = containerPadding3.getPixelSize(context3);
        Context context4 = this.itemView.getContext();
        cr3.e(context4, "itemView.context");
        recyclerView.setPadding(pixelSize, pixelSize2, pixelSize3, containerPadding2.getPixelSize(context4));
        RecyclerView recyclerView3 = this.y;
        if (recyclerView3 == null) {
            cr3.w("mRecyclerView");
            recyclerView3 = null;
        }
        recyclerView3.setLayoutManager(new GridLayoutManager(this.itemView.getContext(), template.a().getSpanCount()));
        boolean z = this.itemView.getContext().getResources().getBoolean(R$bool.is_right_to_left);
        RecyclerView recyclerView4 = this.y;
        if (recyclerView4 == null) {
            cr3.w("mRecyclerView");
        } else {
            recyclerView2 = recyclerView4;
        }
        recyclerView2.addItemDecoration(new gi7(template.a().getSpanCount(), template.c(), template.e(), false, true, z));
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        if (card != null && !cr3.a(this.r, card)) {
            super.m(card);
            d1(card.subcard);
        }
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        a1(view);
    }
}
