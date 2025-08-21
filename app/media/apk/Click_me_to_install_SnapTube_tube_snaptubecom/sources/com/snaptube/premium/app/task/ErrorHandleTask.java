package com.snaptube.premium.app.task;

import android.os.AsyncTask;
import com.mobiuspace.framework.launchconductor.Policy;
import com.snaptube.premium.MyAppGlideModule;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.app.task.ErrorHandleTask;
import io.reactivex.exceptions.UndeliverableException;
import java.io.IOException;
import java.lang.Thread;
import java.net.SocketException;
import o.bn6;
import o.cp5;
import o.cr3;
import o.dd8;
import o.jh4;
import o.l31;
import o.o18;
import o.vu2;
/* loaded from: classes4.dex */
public final class ErrorHandleTask implements jh4 {
    public static final void d() {
        final ErrorHandleTask$dealRxjava2Exceptions$1$1 errorHandleTask$dealRxjava2Exceptions$1$1 = new vu2() { // from class: com.snaptube.premium.app.task.ErrorHandleTask$dealRxjava2Exceptions$1$1
            @Override // o.vu2
            public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                invoke((Throwable) obj);
                return dd8.a;
            }

            public final void invoke(Throwable th) {
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler;
                if ((th instanceof UndeliverableException) || (th instanceof IOException) || (th instanceof SocketException) || (th instanceof InterruptedException)) {
                    return;
                }
                if (!(th instanceof NullPointerException) && !(th instanceof IllegalArgumentException)) {
                    if (!(th instanceof IllegalStateException) || (uncaughtExceptionHandler = Thread.currentThread().getUncaughtExceptionHandler()) == null) {
                        return;
                    }
                    uncaughtExceptionHandler.uncaughtException(Thread.currentThread(), th);
                    return;
                }
                Thread.UncaughtExceptionHandler uncaughtExceptionHandler2 = Thread.currentThread().getUncaughtExceptionHandler();
                if (uncaughtExceptionHandler2 != null) {
                    uncaughtExceptionHandler2.uncaughtException(Thread.currentThread(), th);
                }
            }
        };
        bn6.y(new l31() { // from class: o.h42
            @Override // o.l31
            public final void accept(Object obj) {
                ErrorHandleTask.e(vu2.this, obj);
            }
        });
    }

    public static final void e(vu2 vu2Var, Object obj) {
        cr3.f(vu2Var, "$tmp0");
        vu2Var.invoke(obj);
    }

    public final void c() {
        o18.h(new Runnable() { // from class: o.g42
            @Override // java.lang.Runnable
            public final void run() {
                ErrorHandleTask.d();
            }
        });
    }

    @Override // java.lang.Runnable
    public void run() {
        MyAppGlideModule.class.hashCode();
        AsyncTask.class.hashCode();
        Thread.setDefaultUncaughtExceptionHandler(new cp5(PhoenixApplication.y()));
        c();
    }

    @Override // o.vg3
    public String tag() {
        return "ErrorHandleTask";
    }

    @Override // o.vg3
    public Policy x() {
        return jh4.a.a(this);
    }
}
