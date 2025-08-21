package o;

import android.graphics.Bitmap;
import android.view.View;
import coil.memory.ViewTargetRequestDelegate;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.UUID;
import o.ek3;
import o.it3;
/* loaded from: classes.dex */
public final class pu8 implements View.OnAttachStateChangeListener {
    public ViewTargetRequestDelegate a;
    public volatile UUID b;
    public volatile it3 c;
    public volatile ek3.a d;
    public volatile it3 e;
    public boolean f;
    public boolean g = true;
    public final xa7 h = new xa7();

    public final UUID a() {
        UUID uuid = this.b;
        if (uuid != null && this.f && f.j()) {
            return uuid;
        }
        UUID randomUUID = UUID.randomUUID();
        cr3.e(randomUUID, "randomUUID()");
        return randomUUID;
    }

    public final Bitmap b(Object obj, Bitmap bitmap) {
        cr3.f(obj, Format.Fields.TAG);
        if (bitmap != null) {
            return (Bitmap) this.h.put(obj, bitmap);
        }
        return (Bitmap) this.h.remove(obj);
    }

    public final void c(ViewTargetRequestDelegate viewTargetRequestDelegate) {
        if (this.f) {
            this.f = false;
        } else {
            it3 it3Var = this.e;
            if (it3Var != null) {
                it3.a.a(it3Var, null, 1, null);
            }
            this.e = null;
        }
        ViewTargetRequestDelegate viewTargetRequestDelegate2 = this.a;
        if (viewTargetRequestDelegate2 != null) {
            viewTargetRequestDelegate2.c();
        }
        this.a = viewTargetRequestDelegate;
        this.g = true;
    }

    public final UUID d(it3 it3Var) {
        cr3.f(it3Var, "job");
        UUID a = a();
        this.b = a;
        this.c = it3Var;
        return a;
    }

    public final void e(ek3.a aVar) {
        this.d = aVar;
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        cr3.f(view, "v");
        if (this.g) {
            this.g = false;
            return;
        }
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.a;
        if (viewTargetRequestDelegate != null) {
            this.f = true;
            viewTargetRequestDelegate.d();
        }
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        cr3.f(view, "v");
        this.g = false;
        ViewTargetRequestDelegate viewTargetRequestDelegate = this.a;
        if (viewTargetRequestDelegate != null) {
            viewTargetRequestDelegate.c();
        }
    }
}
