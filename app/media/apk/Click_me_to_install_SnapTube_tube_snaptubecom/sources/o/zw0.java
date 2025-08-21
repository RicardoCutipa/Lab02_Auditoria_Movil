package o;

import android.view.View;
import androidx.lifecycle.Lifecycle;
import androidx.recyclerview.widget.RecyclerView;
/* loaded from: classes4.dex */
public class zw0 extends RecyclerView.a0 implements j24 {
    public final int a;
    public final androidx.lifecycle.h b;

    /* loaded from: classes4.dex */
    public static final class a implements View.OnAttachStateChangeListener {
        public a() {
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(View view) {
            cr3.f(view, "p0");
            zw0.this.O().i(Lifecycle.Event.ON_RESUME);
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, "p0");
            zw0.this.O().i(Lifecycle.Event.ON_PAUSE);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public zw0(View view, int i) {
        super(view);
        cr3.f(view, "itemView");
        this.a = i;
        androidx.lifecycle.h hVar = new androidx.lifecycle.h(this);
        this.b = hVar;
        hVar.i(Lifecycle.Event.ON_CREATE);
        view.addOnAttachStateChangeListener(new a());
    }

    public final androidx.lifecycle.h O() {
        return this.b;
    }

    public final int P() {
        return this.a;
    }

    @Override // o.j24
    public Lifecycle getLifecycle() {
        return this.b;
    }
}
