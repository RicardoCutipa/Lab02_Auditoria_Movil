package com.wandoujia.base.view;

import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.wandoujia.base.view.a;
import com.wandoujia.base.view.c;
import o.i24;
import o.n24;
import o.vv7;
/* loaded from: classes4.dex */
public class EventSimpleMaterialDesignDialog extends c implements i24, a.c {
    public com.wandoujia.base.view.a s;
    public boolean t;

    /* loaded from: classes4.dex */
    public static class a extends c.e {
        public boolean c;

        public a(Context context) {
            super(context);
        }

        @Override // com.wandoujia.base.view.c.e
        public c a() {
            EventSimpleMaterialDesignDialog eventSimpleMaterialDesignDialog = new EventSimpleMaterialDesignDialog(this.a);
            b(eventSimpleMaterialDesignDialog);
            eventSimpleMaterialDesignDialog.X(this.c);
            return eventSimpleMaterialDesignDialog;
        }

        @Override // com.wandoujia.base.view.c.e
        public c p() {
            c a = a();
            if (vv7.U(this.a)) {
                a.show();
            }
            return a;
        }

        public a q(boolean z) {
            this.c = z;
            return this;
        }
    }

    public EventSimpleMaterialDesignDialog(Context context) {
        super(context);
        n24.a(context, this);
    }

    public void X(boolean z) {
        this.t = z;
    }

    @Override // com.wandoujia.base.view.a.c
    public void close() {
        if (this.t) {
            dismiss();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destroy() {
        com.wandoujia.base.view.a.f(this.s);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing() && vv7.U(getContext())) {
            super.dismiss();
        }
        com.wandoujia.base.view.a.f(this.s);
    }

    @Override // com.wandoujia.base.view.c, android.app.Dialog
    public void show() {
        if (!vv7.U(getContext())) {
            return;
        }
        super.show();
        if (this.t) {
            this.s = com.wandoujia.base.view.a.c(this.s, this);
        }
    }
}
