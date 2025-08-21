package com.snaptube.premium.dialog;

import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import android.view.Window;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.view.EventDialog;
import o.aa3;
import o.d77;
import o.do7;
import o.mu7;
import o.v45;
import o.vv7;
import o.z93;
import o.zw1;
/* loaded from: classes4.dex */
public class SnaptubeDialog extends EventDialog {
    public Activity a;
    public boolean b;
    public boolean c;
    public View d;
    public float e;
    public z93 f;
    public aa3 g;
    public View h;
    public int i;
    public int j;
    public boolean k;
    public View l;
    public DialogInterface.OnDismissListener m;
    public float[] n;

    /* renamed from: o  reason: collision with root package name */
    public int f428o;
    public boolean p;
    public String q;
    public boolean r;
    public boolean s;

    /* loaded from: classes4.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (SnaptubeDialog.this.c && SnaptubeDialog.this.b) {
                SnaptubeDialog.this.dismiss();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnShowListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnShowListener
        public void onShow(DialogInterface dialogInterface) {
            SnaptubeDialog.this.h.setVisibility(0);
            if (SnaptubeDialog.this.f != null) {
                SnaptubeDialog.this.f.a(SnaptubeDialog.this.h, SnaptubeDialog.this.d, SnaptubeDialog.this.l, SnaptubeDialog.this);
            } else {
                SnaptubeDialog.this.n();
            }
        }
    }

    /* loaded from: classes4.dex */
    public static final class c {
        public Context c;
        public float d;
        public z93 e;
        public aa3 f;
        public int g;
        public boolean i;
        public DialogInterface.OnDismissListener j;
        public float[] k;
        public int l;
        public boolean n;

        /* renamed from: o  reason: collision with root package name */
        public String f429o;
        public boolean a = true;
        public boolean b = true;
        public int h = 17;
        public int m = 0;

        public c(Context context) {
            this.c = vv7.i(context);
        }

        public SnaptubeDialog n() {
            SnaptubeDialog snaptubeDialog;
            if (this.m != 0) {
                snaptubeDialog = new SnaptubeDialog(this.c, this.m);
            } else {
                snaptubeDialog = new SnaptubeDialog(this.c);
            }
            snaptubeDialog.o(this);
            if (snaptubeDialog.getWindow() != null) {
                do7.d(snaptubeDialog.getWindow(), v45.b(GlobalConfig.getAppContext()));
            }
            return snaptubeDialog;
        }

        public c o(boolean z) {
            this.a = z;
            return this;
        }

        public c p(boolean z) {
            this.b = z;
            return this;
        }

        public c q(z93 z93Var) {
            this.e = z93Var;
            return this;
        }

        public c r(aa3 aa3Var) {
            this.f = aa3Var;
            return this;
        }

        public c s(int i) {
            this.h = i;
            return this;
        }

        public c t(boolean z) {
            this.n = z;
            return this;
        }

        public c u(DialogInterface.OnDismissListener onDismissListener) {
            this.j = onDismissListener;
            return this;
        }

        public c v(String str) {
            this.f429o = str;
            return this;
        }

        public c w(int i) {
            this.m = i;
            return this;
        }
    }

    @Override // com.wandoujia.base.view.EventDialog, android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        z93 z93Var;
        if (!vv7.U(this.a)) {
            return;
        }
        if (!this.s) {
            this.s = true;
            aa3 aa3Var = this.g;
            if (aa3Var != null) {
                aa3Var.b();
            }
        }
        if (!this.p && (z93Var = this.f) != null) {
            z93Var.b(this.h, this.d, this.l, this);
        } else {
            i();
        }
    }

    public void i() {
        this.g.e();
        super.dismiss();
        this.a = null;
        this.s = false;
    }

    public void n() {
        this.g.f();
    }

    public final void o(c cVar) {
        this.g = cVar.f;
        this.e = cVar.d;
        this.n = cVar.k;
        this.k = cVar.i;
        this.i = cVar.g;
        this.f428o = cVar.l;
        this.f = cVar.e;
        this.j = cVar.h;
        this.b = cVar.a;
        this.c = cVar.b;
        this.m = cVar.j;
        this.q = cVar.f429o;
        setNeedCloseOnStop(cVar.n);
    }

    @Override // android.app.Dialog
    public void onBackPressed() {
        if (!this.r) {
            super.onBackPressed();
        }
    }

    @Override // android.app.Dialog
    public void onCreate(Bundle bundle) {
        Drawable d;
        super.onCreate(bundle);
        aa3 aa3Var = this.g;
        Context context = this.a;
        if (context == null) {
            context = getContext();
        }
        this.h = aa3Var.c(context, this);
        this.l = this.g.d();
        this.d = this.g.a();
        setContentView(this.h);
        if (this.k) {
            float[] fArr = this.n;
            if (fArr != null) {
                d = zw1.e(this.i, this.f428o, fArr);
            } else {
                d = zw1.d(this.i, this.f428o, this.e);
            }
            this.d.setBackground(d);
        }
        this.l.setOnClickListener(new a());
        Window window = getWindow();
        if (window != null) {
            window.setGravity(this.j);
            aa3 aa3Var2 = this.g;
            if (!(aa3Var2 instanceof d77) && !(aa3Var2 instanceof mu7)) {
                window.setLayout(-1, -1);
            } else {
                window.setLayout(-1, -2);
                window.setDimAmount(0.5f);
                window.setFlags(2, 2);
            }
        }
        setCancelable(this.b);
        setCanceledOnTouchOutside(this.c);
        if (this.f != null) {
            this.h.setVisibility(4);
        }
        setOnShowListener(new b());
        DialogInterface.OnDismissListener onDismissListener = this.m;
        if (onDismissListener != null) {
            setOnDismissListener(onDismissListener);
        }
    }

    @Override // com.wandoujia.base.view.EventDialog, android.app.Dialog
    public void show() {
        if (!vv7.U(this.a)) {
            return;
        }
        super.show();
    }

    public String toString() {
        return super.toString() + " mShowName: " + this.q;
    }

    public SnaptubeDialog(Context context) {
        super(context);
        this.b = true;
        this.c = true;
        this.j = 80;
        this.r = false;
        this.s = false;
        if (context instanceof Activity) {
            this.a = (Activity) context;
        }
    }

    public SnaptubeDialog(Context context, int i) {
        super(context, i);
        this.b = true;
        this.c = true;
        this.j = 80;
        this.r = false;
        this.s = false;
        if (context instanceof Activity) {
            this.a = (Activity) context;
        }
    }
}
