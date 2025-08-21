package com.wandoujia.base.view;

import android.content.Context;
import android.widget.PopupWindow;
import androidx.appcompat.widget.o;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.wandoujia.base.R$style;
import com.wandoujia.base.view.a;
import o.i24;
import o.n24;
import o.vv7;
/* loaded from: classes4.dex */
public class EventListPopupWindow extends o implements i24, a.c {
    public com.wandoujia.base.view.a J;
    public boolean K;
    public boolean L;
    public PopupWindow.OnDismissListener M;
    public Context N;
    public PopupWindow.OnDismissListener O;

    /* loaded from: classes4.dex */
    public class a implements PopupWindow.OnDismissListener {
        public a() {
        }

        @Override // android.widget.PopupWindow.OnDismissListener
        public void onDismiss() {
            n24.b(EventListPopupWindow.this.N, EventListPopupWindow.this);
            com.wandoujia.base.view.a.f(EventListPopupWindow.this.J);
            if (EventListPopupWindow.this.M != null) {
                EventListPopupWindow.this.M.onDismiss();
            }
        }
    }

    public EventListPopupWindow(Context context) {
        super(context);
        this.O = new a();
        this.N = context;
    }

    public void C0(boolean z) {
        this.L = z;
    }

    public void D0(boolean z) {
        this.K = z;
    }

    @Override // androidx.appcompat.widget.o, o.ba7
    public void a() {
        if (!vv7.U(this.N)) {
            return;
        }
        l0(R$style.AppAnimationDialog);
        n24.a(this.N, this);
        if (!vv7.U(this.N)) {
            return;
        }
        super.a();
        super.s0(this.O);
        if (this.K || this.L) {
            this.J = com.wandoujia.base.view.a.c(this.J, this);
        }
    }

    @Override // com.wandoujia.base.view.a.c
    public void close() {
        if (this.K || this.L) {
            dismiss();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destroy() {
        com.wandoujia.base.view.a.f(this.J);
    }

    @Override // androidx.appcompat.widget.o, o.ba7
    public void dismiss() {
        super.dismiss();
        com.wandoujia.base.view.a.f(this.J);
    }

    @Override // androidx.appcompat.widget.o
    public void s0(PopupWindow.OnDismissListener onDismissListener) {
        this.M = onDismissListener;
    }
}
