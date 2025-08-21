package com.snaptube.premium.action;

import android.os.Handler;
import android.os.Looper;
import com.snaptube.premium.action.a;
import java.lang.ref.WeakReference;
import o.cr3;
import o.u3;
/* loaded from: classes3.dex */
public abstract class a implements u3 {
    public WeakReference a;
    public Handler b;

    /* renamed from: com.snaptube.premium.action.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0398a {
        void a(Throwable th);

        void onSuccess(Object obj);
    }

    /* loaded from: classes3.dex */
    public static class b implements InterfaceC0398a {
        @Override // com.snaptube.premium.action.a.InterfaceC0398a
        public void a(Throwable th) {
        }

        @Override // com.snaptube.premium.action.a.InterfaceC0398a
        public void onSuccess(Object obj) {
        }
    }

    public static final void f(InterfaceC0398a interfaceC0398a, Throwable th) {
        if (interfaceC0398a != null) {
            interfaceC0398a.a(th);
        }
    }

    public static /* synthetic */ void h(a aVar, Object obj, int i, Object obj2) {
        if (obj2 == null) {
            if ((i & 1) != 0) {
                obj = null;
            }
            aVar.g(obj);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onSuccess");
    }

    public static final void i(InterfaceC0398a interfaceC0398a, Object obj) {
        if (interfaceC0398a != null) {
            interfaceC0398a.onSuccess(obj);
        }
    }

    public final void c(InterfaceC0398a interfaceC0398a) {
        cr3.f(interfaceC0398a, "callback");
        this.a = new WeakReference(interfaceC0398a);
        execute();
    }

    public final Handler d() {
        Handler handler = this.b;
        if (handler == null) {
            Handler handler2 = new Handler(Looper.getMainLooper());
            this.b = handler2;
            return handler2;
        }
        return handler;
    }

    public final void e(final Throwable th) {
        final InterfaceC0398a interfaceC0398a;
        WeakReference weakReference = this.a;
        if (weakReference != null) {
            interfaceC0398a = (InterfaceC0398a) weakReference.get();
        } else {
            interfaceC0398a = null;
        }
        if (cr3.a(Looper.myLooper(), Looper.getMainLooper())) {
            if (interfaceC0398a != null) {
                interfaceC0398a.a(th);
                return;
            }
            return;
        }
        d().post(new Runnable() { // from class: o.z10
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.premium.action.a.f(a.InterfaceC0398a.this, th);
            }
        });
    }

    public final void g(final Object obj) {
        final InterfaceC0398a interfaceC0398a;
        WeakReference weakReference = this.a;
        if (weakReference != null) {
            interfaceC0398a = (InterfaceC0398a) weakReference.get();
        } else {
            interfaceC0398a = null;
        }
        if (cr3.a(Looper.myLooper(), Looper.getMainLooper())) {
            if (interfaceC0398a != null) {
                interfaceC0398a.onSuccess(obj);
                return;
            }
            return;
        }
        d().post(new Runnable() { // from class: o.y10
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.premium.action.a.i(a.InterfaceC0398a.this, obj);
            }
        });
    }
}
