package com.dayuwuxian.clean.guide.view;

import android.content.Context;
import android.os.Bundle;
import android.view.WindowManager;
import com.dayuwuxian.clean.guide.view.c;
import java.util.List;
import o.cr3;
import o.dd8;
import o.j36;
import o.nf1;
import o.u55;
import o.vu0;
/* loaded from: classes2.dex */
public final class b implements c {
    public static final a g = new a(null);
    public static final List h = vu0.m(1, 0, 2);
    public final Context a;
    public final String b;
    public final int c;
    public final WindowManager.LayoutParams d;
    public final Bundle e;
    public c f;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public b(Context context, String str, int i, WindowManager.LayoutParams layoutParams, Bundle bundle) {
        cr3.f(context, "context");
        cr3.f(str, "title");
        cr3.f(layoutParams, "layoutParam");
        this.a = context;
        this.b = str;
        this.c = i;
        this.d = layoutParams;
        this.e = bundle;
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public boolean a() {
        c cVar = this.f;
        if (cVar != null) {
            cVar.dismiss();
        }
        for (Number number : h) {
            c c = c(number.intValue());
            if (c != null && c.b() && c.a()) {
                this.f = c;
                return true;
            }
        }
        return false;
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public boolean b() {
        return c.a.a(this);
    }

    public final c c(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    return null;
                }
                Context context = this.a;
                String str = this.b;
                int i2 = this.c;
                WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams();
                layoutParams.copyFrom(this.d);
                dd8 dd8Var = dd8.a;
                return new com.dayuwuxian.clean.guide.view.a(context, str, i2, layoutParams, this.e);
            }
            Context context2 = this.a;
            String str2 = this.b;
            int i3 = this.c;
            WindowManager.LayoutParams layoutParams2 = new WindowManager.LayoutParams();
            layoutParams2.copyFrom(this.d);
            dd8 dd8Var2 = dd8.a;
            return new j36(context2, str2, i3, layoutParams2, this.e);
        }
        Context context3 = this.a;
        String str3 = this.b;
        int i4 = this.c;
        WindowManager.LayoutParams layoutParams3 = new WindowManager.LayoutParams();
        layoutParams3.copyFrom(this.d);
        dd8 dd8Var3 = dd8.a;
        return new u55(context3, str3, i4, layoutParams3, this.e);
    }

    @Override // com.dayuwuxian.clean.guide.view.c
    public void dismiss() {
        c cVar = this.f;
        if (cVar != null) {
            cVar.dismiss();
        }
        this.f = null;
    }
}
