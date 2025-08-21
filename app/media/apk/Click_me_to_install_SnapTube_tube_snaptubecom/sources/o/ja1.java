package o;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.Window;
import android.view.WindowManager;
import com.snaptube.premium.R;
import kotlin.jvm.internal.Ref$IntRef;
/* loaded from: classes3.dex */
public final class ja1 extends Dialog {
    public final Context a;
    public k03 b;

    /* loaded from: classes3.dex */
    public static final class a implements Runnable {
        public final /* synthetic */ Ref$IntRef a;
        public final /* synthetic */ ja1 b;
        public final /* synthetic */ tu2 c;

        public a(Ref$IntRef ref$IntRef, ja1 ja1Var, tu2 tu2Var) {
            this.a = ref$IntRef;
            this.b = ja1Var;
            this.c = tu2Var;
        }

        @Override // java.lang.Runnable
        public void run() {
            Ref$IntRef ref$IntRef = this.a;
            int i = ref$IntRef.element - 1;
            ref$IntRef.element = i;
            if (i > 0) {
                k03 k03Var = this.b.b;
                k03 k03Var2 = null;
                if (k03Var == null) {
                    cr3.w("viewBinding");
                    k03Var = null;
                }
                k03Var.d.setText(String.valueOf(this.a.element));
                k03 k03Var3 = this.b.b;
                if (k03Var3 == null) {
                    cr3.w("viewBinding");
                } else {
                    k03Var2 = k03Var3;
                }
                k03Var2.d.postDelayed(this, 1000L);
                return;
            }
            this.b.dismiss();
            this.c.invoke();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ja1(Context context) {
        super(context);
        cr3.f(context, "context");
        this.a = context;
    }

    public static final void f(ja1 ja1Var, tu2 tu2Var, View view) {
        cr3.f(ja1Var, "this$0");
        cr3.f(tu2Var, "$launchGP");
        ja1Var.dismiss();
        tu2Var.invoke();
    }

    public static final void i(ja1 ja1Var, boolean z, tu2 tu2Var, View view) {
        cr3.f(ja1Var, "this$0");
        cr3.f(tu2Var, "$nextAction");
        ja1Var.dismiss();
        if (!z) {
            tu2Var.invoke();
        }
    }

    public final ja1 d(String str) {
        hi6 a2 = com.bumptech.glide.a.v(getContext()).y(str).a(new xi6().e0(R.drawable.pic_downloaded_head_larkbrowser));
        k03 k03Var = this.b;
        if (k03Var == null) {
            cr3.w("viewBinding");
            k03Var = null;
        }
        a2.H0(k03Var.h);
        return this;
    }

    public final ja1 e(CharSequence charSequence, final tu2 tu2Var) {
        cr3.f(tu2Var, "launchGP");
        k03 k03Var = this.b;
        k03 k03Var2 = null;
        if (k03Var == null) {
            cr3.w("viewBinding");
            k03Var = null;
        }
        k03Var.b.setText(charSequence);
        k03 k03Var3 = this.b;
        if (k03Var3 == null) {
            cr3.w("viewBinding");
        } else {
            k03Var2 = k03Var3;
        }
        k03Var2.b.setOnClickListener(new View.OnClickListener() { // from class: o.ha1
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ja1.f(ja1.this, tu2Var, view);
            }
        });
        return this;
    }

    public final ja1 g(CharSequence charSequence) {
        k03 k03Var = null;
        if (charSequence == null || wq7.A(charSequence)) {
            k03 k03Var2 = this.b;
            if (k03Var2 == null) {
                cr3.w("viewBinding");
                k03Var2 = null;
            }
            k03Var2.g.setVisibility(8);
        }
        k03 k03Var3 = this.b;
        if (k03Var3 == null) {
            cr3.w("viewBinding");
        } else {
            k03Var = k03Var3;
        }
        k03Var.g.setText(charSequence);
        return this;
    }

    public final ja1 h(final boolean z, int i, tu2 tu2Var, final tu2 tu2Var2) {
        cr3.f(tu2Var, "launchGP");
        cr3.f(tu2Var2, "nextAction");
        k03 k03Var = null;
        if (z && i <= 0) {
            dismiss();
            tu2Var.invoke();
            return null;
        }
        setCancelable(false);
        setCanceledOnTouchOutside(false);
        if (z && i < 100) {
            k03 k03Var2 = this.b;
            if (k03Var2 == null) {
                cr3.w("viewBinding");
                k03Var2 = null;
            }
            k03Var2.d.setVisibility(0);
            Ref$IntRef ref$IntRef = new Ref$IntRef();
            ref$IntRef.element = i;
            k03 k03Var3 = this.b;
            if (k03Var3 == null) {
                cr3.w("viewBinding");
                k03Var3 = null;
            }
            k03Var3.d.setText(String.valueOf(ref$IntRef.element));
            k03 k03Var4 = this.b;
            if (k03Var4 == null) {
                cr3.w("viewBinding");
            } else {
                k03Var = k03Var4;
            }
            k03Var.d.postDelayed(new a(ref$IntRef, this, tu2Var), 1000L);
        } else {
            k03 k03Var5 = this.b;
            if (k03Var5 == null) {
                cr3.w("viewBinding");
                k03Var5 = null;
            }
            k03Var5.c.setVisibility(0);
            k03 k03Var6 = this.b;
            if (k03Var6 == null) {
                cr3.w("viewBinding");
            } else {
                k03Var = k03Var6;
            }
            k03Var.c.setOnClickListener(new View.OnClickListener() { // from class: o.ia1
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    ja1.i(ja1.this, z, tu2Var2, view);
                }
            });
        }
        return this;
    }

    public final ja1 j(String str) {
        hi6 a2 = com.bumptech.glide.a.v(getContext()).y(str).a(new xi6().e0(R.drawable.ic_downloaded_popup_larkbrowser));
        k03 k03Var = this.b;
        if (k03Var == null) {
            cr3.w("viewBinding");
            k03Var = null;
        }
        a2.H0(k03Var.e);
        return this;
    }

    public final ja1 k(CharSequence charSequence) {
        k03 k03Var = null;
        if (charSequence == null || wq7.A(charSequence)) {
            k03 k03Var2 = this.b;
            if (k03Var2 == null) {
                cr3.w("viewBinding");
                k03Var2 = null;
            }
            k03Var2.f.setVisibility(8);
        }
        k03 k03Var3 = this.b;
        if (k03Var3 == null) {
            cr3.w("viewBinding");
        } else {
            k03Var = k03Var3;
        }
        k03Var.f.setText(charSequence);
        return this;
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        WindowManager.LayoutParams layoutParams;
        WindowManager.LayoutParams layoutParams2;
        super.onCreate(bundle);
        k03 k03Var = null;
        if (!(this.a instanceof Activity)) {
            if (ai.k()) {
                Window window = getWindow();
                if (window != null) {
                    layoutParams2 = window.getAttributes();
                } else {
                    layoutParams2 = null;
                }
                if (layoutParams2 != null) {
                    layoutParams2.type = 2038;
                }
            } else {
                Window window2 = getWindow();
                if (window2 != null) {
                    layoutParams = window2.getAttributes();
                } else {
                    layoutParams = null;
                }
                if (layoutParams != null) {
                    layoutParams.type = 2003;
                }
            }
        }
        Window window3 = getWindow();
        if (window3 != null) {
            window3.setBackgroundDrawableResource(17170445);
        }
        Window window4 = getWindow();
        if (window4 != null) {
            window4.setSoftInputMode(3);
        }
        Window window5 = getWindow();
        if (window5 != null) {
            window5.setWindowAnimations(R.style.DialogBottomAnim);
        }
        k03 c = k03.c(LayoutInflater.from(getContext()));
        cr3.e(c, "inflate(LayoutInflater.from(context))");
        this.b = c;
        if (c == null) {
            cr3.w("viewBinding");
        } else {
            k03Var = c;
        }
        setContentView(k03Var.b());
    }
}
