package com.snaptube.premium.receiver;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.net.Uri;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.receiver.ReceiverMonitor;
import com.snaptube.premium.utils.NetworkMonitor;
import com.snaptube.util.ProductionEnv;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import o.o18;
import o.p44;
import o.rd5;
/* loaded from: classes4.dex */
public class ReceiverMonitor {
    public static ReceiverMonitor e = new ReceiverMonitor();
    public final ArrayList a = new ArrayList();
    public final ArrayList b = new ArrayList();
    public final ArrayList c = new ArrayList();
    public final ArrayList d = new ArrayList();

    /* loaded from: classes4.dex */
    public enum AppActionType {
        REMOVED("android.intent.action.PACKAGE_REMOVED"),
        REPLACED("android.intent.action.PACKAGE_REPLACED"),
        ADDED("android.intent.action.PACKAGE_ADDED"),
        CHANGED("android.intent.action.PACKAGE_CHANGED"),
        READY("android.intent.action.EXTERNAL_APPLICATIONS_AVAILABLE");
        
        private final String action;

        AppActionType(String str) {
            this.action = str;
        }

        public String getActionType() {
            return this.action;
        }
    }

    /* loaded from: classes4.dex */
    public enum MediaState {
        MOUNTED("android.intent.action.MEDIA_MOUNTED"),
        UNMOUNTED("android.intent.action.MEDIA_UNMOUNTED");
        
        private Uri data;
        private final String state;

        MediaState(String str) {
            this.state = str;
        }

        public Uri getData() {
            return this.data;
        }

        public String getMediaState() {
            return this.state;
        }

        public void setData(Uri uri) {
            this.data = uri;
        }
    }

    /* loaded from: classes4.dex */
    public enum ProxyState {
        ON,
        OFF
    }

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Context a;

        /* renamed from: com.snaptube.premium.receiver.ReceiverMonitor$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0430a implements Runnable {
            public final /* synthetic */ NetworkInfo a;

            public RunnableC0430a(NetworkInfo networkInfo) {
                this.a = networkInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                ReceiverMonitor.this.h(this.a);
            }
        }

        public a(Context context) {
            this.a = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            NetworkInfo networkInfo;
            try {
                networkInfo = ((ConnectivityManager) this.a.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
            } catch (Exception e) {
                ProductionEnv.throwExceptForDebugging(e);
                networkInfo = null;
            }
            o18.k(new RunnableC0430a(networkInfo));
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(MediaState mediaState);
    }

    /* loaded from: classes4.dex */
    public interface c {
        void x(NetworkInfo networkInfo);
    }

    public ReceiverMonitor() {
        e();
    }

    public static ReceiverMonitor d() {
        return e;
    }

    public void b(b bVar) {
        if (bVar == null) {
            return;
        }
        synchronized (this.c) {
            try {
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    if (bVar.equals((b) ((WeakReference) it2.next()).get())) {
                        return;
                    }
                }
                this.c.add(new WeakReference(bVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public void c(c cVar) {
        if (cVar == null) {
            return;
        }
        synchronized (this.b) {
            try {
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    if (cVar.equals((c) ((WeakReference) it2.next()).get())) {
                        return;
                    }
                }
                this.b.add(new WeakReference(cVar));
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void e() {
        NetworkMonitor.n(PhoenixApplication.y());
        p44.d(NetworkMonitor.e().f(), new rd5() { // from class: o.id6
            @Override // o.rd5
            public final void onChanged(Object obj) {
                ReceiverMonitor.this.f((Boolean) obj);
            }
        });
    }

    public final /* synthetic */ void f(Boolean bool) {
        j(PhoenixApplication.y());
    }

    public void g(MediaState mediaState) {
        ArrayList<b> arrayList = new ArrayList();
        synchronized (this.c) {
            try {
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    b bVar = (b) ((WeakReference) it2.next()).get();
                    if (bVar != null) {
                        arrayList.add(bVar);
                    } else {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (b bVar2 : arrayList) {
            bVar2.a(mediaState);
        }
    }

    public void h(NetworkInfo networkInfo) {
        ArrayList<c> arrayList = new ArrayList();
        synchronized (this.b) {
            try {
                Iterator it2 = this.b.iterator();
                while (it2.hasNext()) {
                    c cVar = (c) ((WeakReference) it2.next()).get();
                    if (cVar != null) {
                        arrayList.add(cVar);
                    } else {
                        it2.remove();
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        for (c cVar2 : arrayList) {
            cVar2.x(networkInfo);
        }
    }

    public void i(c cVar) {
        if (cVar == null) {
            return;
        }
        synchronized (this.b) {
            for (int i = 0; i < this.b.size(); i++) {
                try {
                    if (cVar.equals((c) ((WeakReference) this.b.get(i)).get())) {
                        this.b.remove(i);
                        return;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public void j(Context context) {
        o18.i(new a(context));
    }
}
