package o;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewParent;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.mixed_list.R$drawable;
import com.snaptube.mixed_list.api.AnnotationEntry;
import com.snaptube.mixed_list.imageload.ImageLoaderWrapper;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import java.lang.ref.WeakReference;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import javax.inject.Named;
/* loaded from: classes3.dex */
public abstract class wu4 extends ln6 implements xc3 {
    public final WeakReference c;
    public final WeakReference d;
    public final WeakReference e;
    public ImageLoaderWrapper f;
    @Inject
    @Named("user")
    public ee5 g;
    @Inject
    public zf3 h;
    @Inject
    public od3 i;
    @Inject
    public uu5 j;
    @Inject
    public bj2 k;
    public boolean l;

    /* loaded from: classes3.dex */
    public interface a {
        void a(wu4 wu4Var);
    }

    public wu4(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(view);
        this.l = false;
        this.d = new WeakReference(rxFragment);
        this.c = new WeakReference(rxFragment.getContext());
        this.e = new WeakReference(vc3Var);
        ((a) fb1.c(view.getContext())).a(this);
        this.f = ImageLoaderWrapper.c();
    }

    public void H(Card card, List list) {
        this.l = false;
    }

    @Override // o.ln6
    public void P() {
        super.P();
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.d("ViewHolder", yj.a(this) + ": onViewAttachedToWindow");
        }
    }

    @Override // o.ln6
    public void Q() {
        super.Q();
        if (ProductionEnv.isLoggable()) {
            ProductionEnv.d("ViewHolder", yj.a(this) + ": onViewDetachedFromWindow");
        }
    }

    public boolean R(Context context, wu4 wu4Var, Card card, Intent intent) {
        if (this.e.get() == null) {
            return false;
        }
        if (intent == null) {
            ProductionEnv.errorLog("ViewHolder", "intent is empty");
            return false;
        } else if (!((vc3) this.e.get()).g0(context, card, intent)) {
            ProductionEnv.errorLog("ViewHolder", "Failed to handle intent=" + intent.toString());
            return false;
        } else {
            return true;
        }
    }

    public boolean S(Context context, wu4 wu4Var, Card card, String str) {
        Intent b;
        if (TextUtils.isEmpty(str) || (b = dq3.b(str)) == null) {
            return false;
        }
        c0(b);
        return R(context, wu4Var, card, b);
    }

    public vc3 U() {
        return (vc3) this.e.get();
    }

    public Context V() {
        return (Context) this.c.get();
    }

    public RxFragment W() {
        return (RxFragment) this.d.get();
    }

    public RecyclerView X() {
        View view = this.itemView;
        while (view != null) {
            ViewParent parent = view.getParent();
            if (parent instanceof RecyclerView) {
                return (RecyclerView) parent;
            }
            if (parent instanceof View) {
                view = (View) parent;
            } else {
                return null;
            }
        }
        return null;
    }

    public String Y(Card card) {
        Intent intent = new Intent("snaptube.intent.action.GET_SHARE_POS");
        intent.setData(Uri.parse("/getSharePos"));
        R(V(), this, card, intent);
        return intent.getStringExtra(IntentUtil.POS);
    }

    public String Z() {
        return ((RxFragment) this.d.get()).getClass().getName() + "#" + hashCode();
    }

    public boolean a0() {
        return this.l;
    }

    public void b0() {
        this.l = true;
        ProductionEnv.debugLog("ViewHolder", this + " onViewRecycled");
    }

    public void d0(Card card, Map map) {
        Object annotationValue;
        if (card != null && map != null && map.size() != 0) {
            for (View view : map.keySet()) {
                AnnotationEntry annotationEntry = (AnnotationEntry) map.get(view);
                CardAnnotation c = ri0.c(card, annotationEntry.c);
                if (c != null && (annotationValue = annotationEntry.d.getAnnotationValue(c)) != null) {
                    try {
                        if (view instanceof TextView) {
                            ((TextView) view).setText((String) annotationValue);
                        } else if (view instanceof ImageView) {
                            this.f.d(W()).o((String) annotationValue).j(R$drawable.bg_layer).g((ImageView) view);
                        }
                    } catch (Throwable th) {
                        th.printStackTrace();
                    }
                }
            }
        }
    }

    public void m(Card card) {
        this.l = false;
    }

    public void c0(Intent intent) {
    }
}
