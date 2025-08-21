package o;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Stack;
/* loaded from: classes4.dex */
public abstract class x6 {
    public static final a a = new a();

    /* loaded from: classes4.dex */
    public static final class a implements Application.ActivityLifecycleCallbacks {
        public final Stack a;
        public int b;
        public int c;
        public boolean d;

        public Stack a() {
            return this.a;
        }

        public Activity b() {
            Activity activity;
            synchronized (this.a) {
                try {
                    if (!this.a.isEmpty()) {
                        activity = (Activity) this.a.peek();
                    } else {
                        activity = null;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
            return activity;
        }

        public final void c(Activity activity) {
            this.a.remove(activity);
        }

        public final void d(Activity activity) {
            synchronized (this.a) {
                try {
                    if (!this.a.contains(activity)) {
                        this.a.push(activity);
                    } else if (!((Activity) this.a.peek()).equals(activity)) {
                        this.a.remove(activity);
                        this.a.push(activity);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityCreated(Activity activity, Bundle bundle) {
            d(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityDestroyed(Activity activity) {
            c(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityResumed(Activity activity) {
            d(activity);
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStarted(Activity activity) {
            if (!this.d) {
                d(activity);
            }
            int i = this.c;
            if (i > 0) {
                this.c = i - 1;
            } else {
                this.b++;
            }
            if (this.d) {
                this.d = false;
            }
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityStopped(Activity activity) {
            if (activity.isChangingConfigurations()) {
                this.c++;
                return;
            }
            int i = this.b - 1;
            this.b = i;
            if (i <= 0) {
                this.d = true;
            }
        }

        public a() {
            this.a = new Stack();
            this.b = 0;
            this.c = 0;
            this.d = false;
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivityPaused(Activity activity) {
        }

        @Override // android.app.Application.ActivityLifecycleCallbacks
        public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        }
    }

    public static Stack a() {
        return a.a();
    }

    public static Activity b(Class cls) {
        Iterator it2 = a().iterator();
        while (it2.hasNext()) {
            Activity activity = (Activity) it2.next();
            if (activity.getClass().equals(cls)) {
                return activity;
            }
        }
        return null;
    }

    public static Activity c() {
        return a.b();
    }

    public static boolean d(Class cls) {
        Iterator it2 = a().iterator();
        while (it2.hasNext()) {
            if (((Activity) it2.next()).getClass().equals(cls)) {
                return true;
            }
        }
        return false;
    }

    public static void e(Application application) {
        application.registerActivityLifecycleCallbacks(a);
    }
}
