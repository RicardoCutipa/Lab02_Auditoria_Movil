package o;

import android.app.Activity;
import android.content.Intent;
import java.util.Timer;
import java.util.TimerTask;
import kotlin.jvm.internal.Ref$ObjectRef;
import o.po5;
/* loaded from: classes3.dex */
public final class po5 extends gt8 {
    public Timer a;

    /* loaded from: classes3.dex */
    public static final class a extends TimerTask {
        public final /* synthetic */ Ref$ObjectRef a;
        public final /* synthetic */ tu2 b;
        public final /* synthetic */ Activity c;
        public final /* synthetic */ po5 d;
        public final /* synthetic */ tu2 e;

        public a(Ref$ObjectRef ref$ObjectRef, tu2 tu2Var, Activity activity, po5 po5Var, tu2 tu2Var2) {
            this.a = ref$ObjectRef;
            this.b = tu2Var;
            this.c = activity;
            this.d = po5Var;
            this.e = tu2Var2;
        }

        public static final void b(po5 po5Var, Activity activity, Ref$ObjectRef ref$ObjectRef, tu2 tu2Var) {
            cr3.f(po5Var, "this$0");
            cr3.f(ref$ObjectRef, "$timer");
            po5Var.t(activity, "phoenix.intent.action.CLEAR_TOP");
            Timer timer = (Timer) ref$ObjectRef.element;
            if (timer != null) {
                timer.cancel();
            }
            if (tu2Var != null) {
                tu2Var.invoke();
            }
            ref$ObjectRef.element = null;
        }

        @Override // java.util.TimerTask, java.lang.Runnable
        public void run() {
            if (this.a.element == 0) {
                cancel();
            }
            if (((Boolean) this.b.invoke()).booleanValue()) {
                final Activity activity = this.c;
                final po5 po5Var = this.d;
                final Ref$ObjectRef ref$ObjectRef = this.a;
                final tu2 tu2Var = this.e;
                activity.runOnUiThread(new Runnable() { // from class: o.oo5
                    @Override // java.lang.Runnable
                    public final void run() {
                        po5.a.b(po5.this, activity, ref$ObjectRef, tu2Var);
                    }
                });
            }
        }
    }

    public final void C(Activity activity, String str, String str2, tu2 tu2Var, tu2 tu2Var2) {
        cr3.f(str2, "from");
        cr3.f(tu2Var, "hasPermission");
        cr3.f(tu2Var2, "onPermissionGranted");
        Timer timer = this.a;
        if (timer != null) {
            timer.cancel();
        }
        this.a = null;
        this.a = y(activity, tu2Var2, str, str2, tu2Var);
    }

    public final boolean N(Activity activity) {
        String className = activity.getComponentName().getClassName();
        if (className.hashCode() == 1589121665 && className.equals("com.snaptube.premium.activity.LockFromSendActivity")) {
            return false;
        }
        return true;
    }

    @Override // o.gt8
    public void onCleared() {
        Timer timer = this.a;
        if (timer != null) {
            timer.cancel();
        }
        this.a = null;
        super.onCleared();
    }

    public final void t(Activity activity, String str) {
        if (activity != null) {
            Intent intent = activity.getIntent();
            if (N(activity)) {
                intent.setAction(str);
            }
            intent.addFlags(603979776);
            activity.startActivity(intent);
        }
    }

    /* JADX WARN: Type inference failed for: r11v1, types: [T, java.util.Timer] */
    public final Timer y(Activity activity, tu2 tu2Var, String str, String str2, tu2 tu2Var2) {
        if (activity != null && !((Boolean) tu2Var2.invoke()).booleanValue()) {
            Ref$ObjectRef ref$ObjectRef = new Ref$ObjectRef();
            ?? timer = new Timer();
            ref$ObjectRef.element = timer;
            timer.schedule(new a(ref$ObjectRef, tu2Var2, activity, this, tu2Var), 0L, 500L);
            return (Timer) ref$ObjectRef.element;
        }
        return null;
    }
}
