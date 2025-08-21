package com.wandoujia.base.view;

import android.app.Dialog;
import android.content.Context;
import android.util.Log;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.OnLifecycleEvent;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.view.a;
import o.i24;
import o.n24;
import o.vv7;
/* loaded from: classes4.dex */
public class EventDialog extends Dialog implements i24, a.c {
    private a eventCloseWindowDelegate;
    private boolean needCloseByFinishEvent;

    public EventDialog(Context context) {
        super(context);
        n24.a(context, this);
    }

    @Override // com.wandoujia.base.view.a.c
    public void close() {
        if (this.needCloseByFinishEvent) {
            dismiss();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void destroy() {
        a.f(this.eventCloseWindowDelegate);
    }

    @Override // android.app.Dialog, android.content.DialogInterface
    public void dismiss() {
        if (isShowing() && vv7.U(getContext())) {
            try {
                super.dismiss();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(new Exception("ActivityName: " + vv7.i(getContext()).getClass().getSimpleName() + " params: " + toString() + " Exception: " + Log.getStackTraceString(e)));
            }
        }
        a.f(this.eventCloseWindowDelegate);
    }

    public boolean isNeedCloseByFinishEvent() {
        return this.needCloseByFinishEvent;
    }

    public EventDialog setNeedCloseOnStop(boolean z) {
        this.needCloseByFinishEvent = z;
        return this;
    }

    @Override // android.app.Dialog
    public void show() {
        if (!vv7.U(getContext())) {
            return;
        }
        super.show();
        if (this.needCloseByFinishEvent) {
            this.eventCloseWindowDelegate = a.c(this.eventCloseWindowDelegate, this);
        }
    }

    public EventDialog(Context context, int i) {
        super(context, i);
        n24.a(context, this);
    }
}
