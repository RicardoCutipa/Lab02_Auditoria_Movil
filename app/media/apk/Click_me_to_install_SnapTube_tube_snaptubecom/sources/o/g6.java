package o;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
/* loaded from: classes4.dex */
public final class g6 implements Application.ActivityLifecycleCallbacks {
    public static WeakReference b;
    public static WeakReference d;
    public static final g6 a = new g6();
    public static final List c = new ArrayList();

    public static final Activity a() {
        WeakReference weakReference = b;
        if (weakReference == null) {
            weakReference = d;
        }
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public static final List b() {
        List<WeakReference> list = c;
        ArrayList arrayList = new ArrayList(wu0.t(list, 10));
        for (WeakReference weakReference : list) {
            arrayList.add((Activity) weakReference.get());
        }
        return CollectionsKt___CollectionsKt.U(arrayList);
    }

    public static final FragmentActivity c(Context context) {
        FragmentActivity fragmentActivity;
        Activity i = vv7.i(context);
        FragmentActivity fragmentActivity2 = null;
        if (i instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) i;
        } else {
            fragmentActivity = null;
        }
        if (fragmentActivity == null) {
            Activity d2 = d();
            if (d2 instanceof FragmentActivity) {
                fragmentActivity2 = (FragmentActivity) d2;
            }
            return fragmentActivity2;
        }
        return fragmentActivity;
    }

    public static final Activity d() {
        WeakReference weakReference = b;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public static final Activity e() {
        WeakReference weakReference = d;
        if (weakReference != null) {
            return (Activity) weakReference.get();
        }
        return null;
    }

    public static final Activity f() {
        Object obj;
        List b2 = b();
        ListIterator listIterator = b2.listIterator(b2.size());
        while (true) {
            if (listIterator.hasPrevious()) {
                obj = listIterator.previous();
                Activity activity = (Activity) obj;
                if (!activity.isFinishing() && !activity.isDestroyed()) {
                    break;
                }
            } else {
                obj = null;
                break;
            }
        }
        return (Activity) obj;
    }

    public static final void g(Application application) {
        cr3.f(application, MimeTypes.BASE_TYPE_APPLICATION);
        application.registerActivityLifecycleCallbacks(a);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityCreated(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        c.add(new WeakReference(activity));
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityDestroyed(Activity activity) {
        cr3.f(activity, "activity");
        Iterator it2 = c.iterator();
        while (it2.hasNext()) {
            if (cr3.a(((WeakReference) it2.next()).get(), activity)) {
                it2.remove();
            }
        }
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityPaused(Activity activity) {
        cr3.f(activity, "activity");
        b = null;
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityResumed(Activity activity) {
        cr3.f(activity, "activity");
        b = new WeakReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        cr3.f(activity, "activity");
        cr3.f(bundle, "outState");
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStarted(Activity activity) {
        cr3.f(activity, "activity");
        d = new WeakReference(activity);
    }

    @Override // android.app.Application.ActivityLifecycleCallbacks
    public void onActivityStopped(Activity activity) {
        cr3.f(activity, "activity");
        d = null;
    }
}
