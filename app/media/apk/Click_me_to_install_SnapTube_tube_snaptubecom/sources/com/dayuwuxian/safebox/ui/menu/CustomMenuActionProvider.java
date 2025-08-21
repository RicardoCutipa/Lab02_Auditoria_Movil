package com.dayuwuxian.safebox.ui.menu;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.dayuwuxian.safebox.R$layout;
import com.dayuwuxian.safebox.ui.menu.CustomMenuActionProvider;
import kotlin.b;
import o.cr3;
import o.i14;
import o.ln;
import o.n4;
import o.tu2;
import o.zw1;
/* loaded from: classes2.dex */
public final class CustomMenuActionProvider extends n4 {
    public final i14 a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomMenuActionProvider(final Context context) {
        super(context);
        cr3.f(context, "context");
        this.a = b.b(new tu2() { // from class: com.dayuwuxian.safebox.ui.menu.CustomMenuActionProvider$actionView$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            @Override // o.tu2
            public final View invoke() {
                return LayoutInflater.from(context).inflate(R$layout.action_menu_custom, (ViewGroup) null);
            }
        });
    }

    public static final void d(tu2 tu2Var, View view) {
        cr3.f(tu2Var, "$action");
        tu2Var.invoke();
    }

    public final View b() {
        return (View) this.a.getValue();
    }

    public final CustomMenuActionProvider c(final tu2 tu2Var) {
        cr3.f(tu2Var, "action");
        b().setOnClickListener(new View.OnClickListener() { // from class: o.d91
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CustomMenuActionProvider.d(tu2.this, view);
            }
        });
        return this;
    }

    public final CustomMenuActionProvider e(int i, int i2) {
        Drawable b = ln.b(getContext(), i);
        ImageView imageView = null;
        if (i2 == 0) {
            View b2 = b();
            cr3.e(b2, "actionView");
            if (b2 instanceof ImageView) {
                imageView = b2;
            }
            ImageView imageView2 = (ImageView) imageView;
            if (imageView2 != null) {
                imageView2.setImageDrawable(b);
            }
            return this;
        }
        Drawable a = zw1.a(getContext(), b, i2);
        if (a != null) {
            View b3 = b();
            cr3.e(b3, "actionView");
            if (b3 instanceof ImageView) {
                imageView = b3;
            }
            ImageView imageView3 = imageView;
            if (imageView3 != null) {
                imageView3.setImageDrawable(a);
            }
        }
        return this;
    }

    @Override // o.n4
    public View onCreateActionView() {
        View b = b();
        cr3.e(b, "actionView");
        return b;
    }
}
