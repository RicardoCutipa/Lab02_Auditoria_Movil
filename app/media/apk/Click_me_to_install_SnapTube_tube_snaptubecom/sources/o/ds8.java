package o;

import android.os.Bundle;
import android.view.View;
import com.snaptube.util.ViewExtKt;
import com.wandoujia.base.R$id;
import o.ds8;
/* loaded from: classes4.dex */
public final class ds8 {
    public static final b a = new b(null);

    /* loaded from: classes4.dex */
    public static final class a implements View.OnAttachStateChangeListener {
        public static final void c(View view, a aVar) {
            cr3.f(view, "$v");
            cr3.f(aVar, "this$0");
            if (!ViewExtKt.d(view)) {
                return;
            }
            aVar.b(view);
        }

        public final void b(View view) {
            Object obj;
            Bundle bundle = null;
            if (view != null) {
                obj = view.getTag(R$id.view_tag_exposure_data);
            } else {
                obj = null;
            }
            if (obj instanceof Bundle) {
                bundle = (Bundle) obj;
            }
            if (bundle != null) {
                sh6.b(bundle).reportEvent();
            }
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewAttachedToWindow(final View view) {
            cr3.f(view, "v");
            view.post(new Runnable() { // from class: o.cs8
                @Override // java.lang.Runnable
                public final void run() {
                    ds8.a.c(view, this);
                }
            });
        }

        @Override // android.view.View.OnAttachStateChangeListener
        public void onViewDetachedFromWindow(View view) {
            cr3.f(view, "v");
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public final void a(View view, Bundle bundle) {
            cr3.f(view, "exposureView");
            cr3.f(bundle, "bundle");
            view.setTag(R$id.view_tag_exposure_data, bundle);
            view.addOnAttachStateChangeListener(new a());
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }
}
