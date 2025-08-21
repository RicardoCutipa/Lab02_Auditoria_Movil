package o;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.mixed_list.R$layout;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import java.lang.reflect.Constructor;
import java.util.HashMap;
import java.util.Map;
/* loaded from: classes3.dex */
public final class w32 implements hm6 {
    public final hm6 a;
    public final Map b;
    public final vc3 c;
    public jv2 d;

    /* loaded from: classes3.dex */
    public static abstract class a implements c {
        public final int a;
        public final int b;
        public final int c;

        public a(int i, int i2, int i3) {
            this.a = i;
            this.b = i2;
            this.c = i3;
        }

        public final int b() {
            return this.a;
        }

        public final int c() {
            return this.c;
        }

        public final int d() {
            return this.b;
        }
    }

    /* loaded from: classes3.dex */
    public static final class b {
        public hm6 a;
        public final Map b = new HashMap();
        public vc3 c;
        public jv2 d;

        /* loaded from: classes3.dex */
        public static final class a extends a {
            public final /* synthetic */ lv2 d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public a(int i, int i2, lv2 lv2Var) {
                super(i, i, i2);
                this.d = lv2Var;
            }

            @Override // o.w32.c
            public wu4 a(RxFragment rxFragment, View view, gu4 gu4Var, vc3 vc3Var) {
                cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
                cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
                return (wu4) this.d.invoke(rxFragment, view, gu4Var);
            }
        }

        public final w32 a() {
            vc3 vc3Var = this.c;
            if (vc3Var != null) {
                hm6 hm6Var = this.a;
                cr3.c(vc3Var);
                w32 w32Var = new w32(hm6Var, vc3Var, this.b, null);
                w32Var.d = this.d;
                w32Var.getClass();
                return w32Var;
            }
            throw new IllegalStateException("IMixedListDelegate should not be null");
        }

        public final b b(int i, int i2, Class cls) {
            cr3.f(cls, "clazz");
            this.b.put(Integer.valueOf(i), new d(i, i, i2, cls));
            return this;
        }

        public final b c(int i, int i2, lv2 lv2Var) {
            cr3.f(lv2Var, "generator");
            this.b.put(Integer.valueOf(i), new a(i, i2, lv2Var));
            return this;
        }

        public final b d(hm6 hm6Var) {
            cr3.f(hm6Var, "baseFactory");
            this.a = hm6Var;
            return this;
        }

        public final b e(vc3 vc3Var) {
            cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.c = vc3Var;
            return this;
        }
    }

    /* loaded from: classes3.dex */
    public interface c {
        wu4 a(RxFragment rxFragment, View view, gu4 gu4Var, vc3 vc3Var);
    }

    /* loaded from: classes3.dex */
    public static final class d extends a {
        public final Class d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(int i, int i2, int i3, Class cls) {
            super(i, i2, i3);
            cr3.f(cls, "clazz");
            this.d = cls;
        }

        @Override // o.w32.c
        public wu4 a(RxFragment rxFragment, View view, gu4 gu4Var, vc3 vc3Var) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(vc3Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            Constructor constructor = this.d.getConstructor(RxFragment.class, View.class, vc3.class);
            cr3.e(constructor, "clazz.getConstructor(\n  …tionListener::class.java)");
            Object newInstance = constructor.newInstance(rxFragment, view, vc3Var);
            cr3.e(newInstance, "constructor.newInstance(fragment, view, listener)");
            return (wu4) newInstance;
        }
    }

    /* loaded from: classes3.dex */
    public interface e {
    }

    public /* synthetic */ w32(hm6 hm6Var, vc3 vc3Var, Map map, nf1 nf1Var) {
        this(hm6Var, vc3Var, map);
    }

    @Override // o.hm6
    public RecyclerView.a0 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        RecyclerView.a0 a0Var;
        jv2 jv2Var;
        cr3.f(viewGroup, "parent");
        a aVar = (a) this.b.get(Integer.valueOf(i));
        w32 w32Var = null;
        if (aVar == null || (a0Var = d(aVar, rxFragment, viewGroup, gu4Var, this.c)) == null) {
            hm6 hm6Var = this.a;
            if (hm6Var != null) {
                a0Var = hm6Var.W1(rxFragment, viewGroup, i, gu4Var);
            } else {
                a0Var = null;
            }
            if (a0Var == null) {
                a0Var = c(i, rxFragment, viewGroup, this.c);
            }
        }
        jv2 jv2Var2 = this.d;
        if (jv2Var2 != null) {
            jv2Var2.invoke(Integer.valueOf(i), a0Var);
        }
        hm6 hm6Var2 = this.a;
        if (hm6Var2 instanceof w32) {
            w32Var = (w32) hm6Var2;
        }
        if (w32Var != null && (jv2Var = w32Var.d) != null) {
            jv2Var.invoke(Integer.valueOf(i), a0Var);
        }
        return a0Var;
    }

    public final b32 c(int i, RxFragment rxFragment, ViewGroup viewGroup, vc3 vc3Var) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R$layout.card_empty, viewGroup, false);
        b32 b32Var = new b32(rxFragment, inflate, vc3Var);
        b32Var.s(i, inflate);
        return b32Var;
    }

    public final RecyclerView.a0 d(a aVar, RxFragment rxFragment, ViewGroup viewGroup, gu4 gu4Var, vc3 vc3Var) {
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(aVar.c(), viewGroup, false);
        cr3.e(inflate, "from(parent.context).inf…layoutRes, parent, false)");
        wu4 a2 = aVar.a(rxFragment, inflate, gu4Var, vc3Var);
        a2.s(aVar.b(), inflate);
        ee1.f(inflate, aVar.c());
        return a2;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        Integer num;
        if (card != null) {
            num = card.cardId;
        } else {
            num = null;
        }
        if (num == null) {
            return -1;
        }
        a aVar = (a) this.b.get(card.cardId);
        if (aVar != null) {
            return aVar.d();
        }
        hm6 hm6Var = this.a;
        if (hm6Var == null) {
            return -1;
        }
        return hm6Var.x0(i, card);
    }

    public w32(hm6 hm6Var, vc3 vc3Var, Map map) {
        this.a = hm6Var;
        this.b = map;
        this.c = vc3Var;
    }
}
