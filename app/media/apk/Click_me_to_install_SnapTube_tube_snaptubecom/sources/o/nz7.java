package o;

import android.content.Context;
import android.graphics.Typeface;
import android.text.TextPaint;
import java.lang.ref.WeakReference;
/* loaded from: classes2.dex */
public class nz7 {
    public float c;
    public hz7 f;
    public final TextPaint a = new TextPaint(1);
    public final jz7 b = new a();
    public boolean d = true;
    public WeakReference e = new WeakReference(null);

    /* loaded from: classes2.dex */
    public class a extends jz7 {
        public a() {
        }

        @Override // o.jz7
        public void a(int i) {
            nz7.this.d = true;
            b bVar = (b) nz7.this.e.get();
            if (bVar != null) {
                bVar.a();
            }
        }

        @Override // o.jz7
        public void b(Typeface typeface, boolean z) {
            if (!z) {
                nz7.this.d = true;
                b bVar = (b) nz7.this.e.get();
                if (bVar != null) {
                    bVar.a();
                }
            }
        }
    }

    /* loaded from: classes2.dex */
    public interface b {
        void a();

        int[] getState();

        boolean onStateChange(int[] iArr);
    }

    public nz7(b bVar) {
        g(bVar);
    }

    public final float c(CharSequence charSequence) {
        if (charSequence == null) {
            return 0.0f;
        }
        return this.a.measureText(charSequence, 0, charSequence.length());
    }

    public hz7 d() {
        return this.f;
    }

    public TextPaint e() {
        return this.a;
    }

    public float f(String str) {
        if (!this.d) {
            return this.c;
        }
        float c = c(str);
        this.c = c;
        this.d = false;
        return c;
    }

    public void g(b bVar) {
        this.e = new WeakReference(bVar);
    }

    public void h(hz7 hz7Var, Context context) {
        if (this.f != hz7Var) {
            this.f = hz7Var;
            if (hz7Var != null) {
                hz7Var.k(context, this.a, this.b);
                b bVar = (b) this.e.get();
                if (bVar != null) {
                    this.a.drawableState = bVar.getState();
                }
                hz7Var.j(context, this.a, this.b);
                this.d = true;
            }
            b bVar2 = (b) this.e.get();
            if (bVar2 != null) {
                bVar2.a();
                bVar2.onStateChange(bVar2.getState());
            }
        }
    }

    public void i(boolean z) {
        this.d = z;
    }

    public void j(Context context) {
        this.f.j(context, this.a, this.b);
    }
}
