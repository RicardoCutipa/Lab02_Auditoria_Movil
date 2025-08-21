package z0;

import a1.m;
import a1.n;
import android.app.ActivityManager;
import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.bytedance.boost_multidex.Constants;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.google.firebase.crashlytics.internal.common.CommonUtils;
import d.e;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;
import javax.annotation.concurrent.GuardedBy;
/* loaded from: classes.dex */
public final class b implements Handler.Callback {

    /* renamed from: g  reason: collision with root package name */
    public static final Object f4822g;
    @GuardedBy("lock")

    /* renamed from: h  reason: collision with root package name */
    public static b f4823h;

    /* renamed from: a  reason: collision with root package name */
    public long f4824a = 10000;

    /* renamed from: b  reason: collision with root package name */
    public final Context f4825b;

    /* renamed from: c  reason: collision with root package name */
    public final x0.e f4826c;

    /* renamed from: d  reason: collision with root package name */
    public final ConcurrentHashMap f4827d;
    public final d.d e;

    /* renamed from: f  reason: collision with root package name */
    public final k1.b f4828f;

    /* loaded from: classes.dex */
    public class a<O> {
        public a() {
            throw null;
        }
    }

    /* renamed from: z0.b$b  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static class C0069b {
        public C0069b() {
            throw null;
        }

        public final boolean equals(Object obj) {
            if (obj != null && (obj instanceof C0069b)) {
                C0069b c0069b = (C0069b) obj;
                if (a1.m.a(null, null) && a1.m.a(null, null)) {
                    return true;
                }
                return false;
            }
            return false;
        }

        public final int hashCode() {
            return Arrays.hashCode(new Object[]{null, null});
        }

        public final String toString() {
            m.a aVar = new m.a(this);
            aVar.a(null, "key");
            aVar.a(null, "feature");
            return aVar.toString();
        }
    }

    static {
        new Status(4, "Sign-out occurred while this API call was in progress.");
        new Status(4, "The user must be signed in to make this API call.");
        f4822g = new Object();
    }

    public b(Context context, Looper looper, x0.e eVar) {
        new AtomicInteger(1);
        new AtomicInteger(0);
        this.f4827d = new ConcurrentHashMap(5, 0.75f, 1);
        new d.d();
        this.e = new d.d();
        this.f4825b = context;
        k1.b bVar = new k1.b(looper, this);
        this.f4828f = bVar;
        this.f4826c = eVar;
        new n(eVar);
        bVar.sendMessage(bVar.obtainMessage(6));
    }

    public final boolean a(x0.b bVar, int i6) {
        boolean z5;
        PendingIntent activity;
        x0.e eVar = this.f4826c;
        Context context = this.f4825b;
        eVar.getClass();
        int i7 = bVar.f4636b;
        if (i7 != 0 && bVar.f4637c != null) {
            z5 = true;
        } else {
            z5 = false;
        }
        if (z5) {
            activity = bVar.f4637c;
        } else {
            Intent a6 = eVar.a(i7, context, null);
            if (a6 == null) {
                activity = null;
            } else {
                activity = PendingIntent.getActivity(context, 0, a6, 134217728);
            }
        }
        if (activity != null) {
            int i8 = bVar.f4636b;
            int i9 = GoogleApiActivity.f407b;
            Intent intent = new Intent(context, GoogleApiActivity.class);
            intent.putExtra("pending_intent", activity);
            intent.putExtra("failing_client_id", i6);
            intent.putExtra("notify_manager", true);
            eVar.e(context, i8, PendingIntent.getActivity(context, 0, intent, 134217728));
            return true;
        }
        return false;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        a aVar;
        int i6 = message.what;
        long j6 = 300000;
        switch (i6) {
            case 1:
                if (((Boolean) message.obj).booleanValue()) {
                    j6 = 10000;
                }
                this.f4824a = j6;
                this.f4828f.removeMessages(12);
                for (l lVar : this.f4827d.keySet()) {
                    k1.b bVar = this.f4828f;
                    bVar.sendMessageDelayed(bVar.obtainMessage(12, lVar), this.f4824a);
                }
                break;
            case 2:
                ((m) message.obj).getClass();
                throw null;
            case 3:
                Iterator it = this.f4827d.values().iterator();
                if (it.hasNext()) {
                    ((a) it.next()).getClass();
                    throw null;
                }
                break;
            case 4:
            case 8:
            case ModuleDescriptor.MODULE_VERSION /* 13 */:
                ((h) message.obj).getClass();
                throw null;
            case 5:
                int i7 = message.arg1;
                x0.b bVar2 = (x0.b) message.obj;
                Iterator it2 = this.f4827d.values().iterator();
                while (true) {
                    if (it2.hasNext()) {
                        aVar = (a) it2.next();
                        aVar.getClass();
                        if (i7 == 0) {
                        }
                    } else {
                        aVar = null;
                    }
                }
                if (aVar == null) {
                    StringBuilder sb = new StringBuilder(76);
                    sb.append("Could not find API instance ");
                    sb.append(i7);
                    sb.append(" while trying to fail enqueued calls.");
                    Log.wtf("GoogleApiManager", sb.toString(), new Exception());
                    break;
                } else {
                    x0.e eVar = this.f4826c;
                    int i8 = bVar2.f4636b;
                    eVar.getClass();
                    boolean z5 = x0.i.f4650a;
                    String h6 = x0.b.h(i8);
                    String str = bVar2.f4638d;
                    StringBuilder sb2 = new StringBuilder(k3.e.c(str, k3.e.c(h6, 69)));
                    sb2.append("Error resolution was canceled by the user, original error message: ");
                    sb2.append(h6);
                    sb2.append(": ");
                    sb2.append(str);
                    new Status(17, sb2.toString());
                    throw null;
                }
            case 6:
                if (this.f4825b.getApplicationContext() instanceof Application) {
                    Application application = (Application) this.f4825b.getApplicationContext();
                    z0.a aVar2 = z0.a.e;
                    synchronized (aVar2) {
                        if (!aVar2.f4821d) {
                            application.registerActivityLifecycleCallbacks(aVar2);
                            application.registerComponentCallbacks(aVar2);
                            aVar2.f4821d = true;
                        }
                    }
                    g gVar = new g(this);
                    aVar2.getClass();
                    synchronized (aVar2) {
                        aVar2.f4820c.add(gVar);
                    }
                    if (!aVar2.f4819b.get()) {
                        ActivityManager.RunningAppProcessInfo runningAppProcessInfo = new ActivityManager.RunningAppProcessInfo();
                        ActivityManager.getMyMemoryState(runningAppProcessInfo);
                        if (!aVar2.f4819b.getAndSet(true) && runningAppProcessInfo.importance > 100) {
                            aVar2.f4818a.set(true);
                        }
                    }
                    if (!aVar2.f4818a.get()) {
                        this.f4824a = 300000L;
                        break;
                    }
                }
                break;
            case 7:
                ((y0.a) message.obj).getClass();
                if (((a) this.f4827d.get(null)) == null) {
                    new LinkedList();
                    new HashSet();
                    new HashMap();
                    new ArrayList();
                    this.f4828f.getLooper();
                    new d.d().addAll(Collections.emptySet());
                    throw null;
                }
                throw null;
            case 9:
                if (this.f4827d.containsKey(message.obj)) {
                    ((a) this.f4827d.get(message.obj)).getClass();
                    throw null;
                }
                break;
            case 10:
                e.a aVar3 = (e.a) this.e.iterator();
                if (!aVar3.hasNext()) {
                    this.e.clear();
                    break;
                } else {
                    ((a) this.f4827d.remove((l) aVar3.next())).getClass();
                    throw null;
                }
            case 11:
                if (this.f4827d.containsKey(message.obj)) {
                    ((a) this.f4827d.get(message.obj)).getClass();
                    throw null;
                }
                break;
            case 12:
                if (this.f4827d.containsKey(message.obj)) {
                    ((a) this.f4827d.get(message.obj)).getClass();
                    throw null;
                }
                break;
            case Constants.MIN_SDK_VERSION /* 14 */:
                ((f) message.obj).getClass();
                if (!this.f4827d.containsKey(null)) {
                    throw null;
                }
                ((a) this.f4827d.get(null)).getClass();
                throw null;
            case 15:
                ConcurrentHashMap concurrentHashMap = this.f4827d;
                ((C0069b) message.obj).getClass();
                if (concurrentHashMap.containsKey(null)) {
                    ((a) this.f4827d.get(null)).getClass();
                    throw null;
                }
                break;
            case CommonUtils.DEVICE_STATE_VENDORINTERNAL /* 16 */:
                ConcurrentHashMap concurrentHashMap2 = this.f4827d;
                ((C0069b) message.obj).getClass();
                if (concurrentHashMap2.containsKey(null)) {
                    ((a) this.f4827d.get(null)).getClass();
                    throw null;
                }
                break;
            default:
                StringBuilder sb3 = new StringBuilder(31);
                sb3.append("Unknown message id: ");
                sb3.append(i6);
                Log.w("GoogleApiManager", sb3.toString());
                return false;
        }
        return true;
    }
}
