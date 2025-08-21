package j2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.PowerManager;
import android.util.Log;
import com.google.firebase.iid.FirebaseInstanceId;
import com.google.firebase.iid.FirebaseInstanceIdReceiver;
import java.io.IOException;
/* compiled from: com.google.firebase:firebase-iid@@20.1.6 */
/* loaded from: classes.dex */
public final class u implements Runnable {

    /* renamed from: a  reason: collision with root package name */
    public final long f2062a;

    /* renamed from: b  reason: collision with root package name */
    public final PowerManager.WakeLock f2063b;

    /* renamed from: c  reason: collision with root package name */
    public final FirebaseInstanceId f2064c;

    public u(FirebaseInstanceId firebaseInstanceId, long j6) {
        this.f2064c = firebaseInstanceId;
        this.f2062a = j6;
        PowerManager.WakeLock newWakeLock = ((PowerManager) a().getSystemService("power")).newWakeLock(1, "fiid-sync");
        this.f2063b = newWakeLock;
        newWakeLock.setReferenceCounted(false);
    }

    public final Context a() {
        u1.c cVar = this.f2064c.f989b;
        cVar.a();
        return cVar.f4488a;
    }

    public final boolean b() {
        NetworkInfo networkInfo;
        ConnectivityManager connectivityManager = (ConnectivityManager) a().getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo != null && networkInfo.isConnected()) {
            return true;
        }
        return false;
    }

    public final boolean c() {
        q a6;
        FirebaseInstanceId firebaseInstanceId = this.f2064c;
        String b6 = k.b(firebaseInstanceId.f989b);
        r rVar = FirebaseInstanceId.f985j;
        String k6 = firebaseInstanceId.k();
        synchronized (rVar) {
            a6 = q.a(rVar.f2059a.getString(r.c(k6, b6, "*"), null));
        }
        boolean z5 = true;
        if (!this.f2064c.e(a6)) {
            return true;
        }
        try {
            String f6 = this.f2064c.f();
            if (f6 == null) {
                return false;
            }
            Log.isLoggable("FirebaseInstanceId", 3);
            if (a6 == null || !f6.equals(a6.f2056a)) {
                u1.c cVar = this.f2064c.f989b;
                cVar.a();
                if ("[DEFAULT]".equals(cVar.f4489b)) {
                    if (Log.isLoggable("FirebaseInstanceId", 3)) {
                        u1.c cVar2 = this.f2064c.f989b;
                        cVar2.a();
                        String valueOf = String.valueOf(cVar2.f4489b);
                        if (valueOf.length() != 0) {
                            "Invoking onNewToken for app: ".concat(valueOf);
                        }
                    }
                    Intent intent = new Intent("com.google.firebase.messaging.NEW_TOKEN");
                    intent.putExtra("token", f6);
                    Context a7 = a();
                    Intent intent2 = new Intent(a7, FirebaseInstanceIdReceiver.class);
                    intent2.setAction("com.google.firebase.MESSAGING_EVENT");
                    intent2.putExtra("wrapped_intent", intent);
                    a7.sendBroadcast(intent2);
                }
            }
            return true;
        } catch (IOException e) {
            String message = e.getMessage();
            if (!"SERVICE_NOT_AVAILABLE".equals(message) && !"INTERNAL_SERVER_ERROR".equals(message) && !"InternalServerError".equals(message)) {
                z5 = false;
            }
            if (z5) {
                String message2 = e.getMessage();
                StringBuilder sb = new StringBuilder(k3.e.c(message2, 52));
                sb.append("Token retrieval failed: ");
                sb.append(message2);
                sb.append(". Will retry token retrieval");
                Log.w("FirebaseInstanceId", sb.toString());
                return false;
            } else if (e.getMessage() == null) {
                Log.w("FirebaseInstanceId", "Token retrieval failed without exception message. Will retry token retrieval");
                return false;
            } else {
                throw e;
            }
        } catch (SecurityException unused) {
            Log.w("FirebaseInstanceId", "Token retrieval failed with SecurityException. Will retry token retrieval");
            return false;
        }
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        boolean z5;
        if (o.a().b(a())) {
            this.f2063b.acquire();
        }
        try {
            try {
                FirebaseInstanceId firebaseInstanceId = this.f2064c;
                synchronized (firebaseInstanceId) {
                    z5 = true;
                    firebaseInstanceId.f993g = true;
                }
                if (this.f2064c.f990c.c() == 0) {
                    z5 = false;
                }
                if (!z5) {
                    FirebaseInstanceId firebaseInstanceId2 = this.f2064c;
                    synchronized (firebaseInstanceId2) {
                        firebaseInstanceId2.f993g = false;
                    }
                    if (o.a().b(a())) {
                        this.f2063b.release();
                    }
                } else if (o.a().c(a()) && !b()) {
                    t tVar = new t(this);
                    FirebaseInstanceId.g();
                    tVar.f2061a.a().registerReceiver(tVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    if (o.a().b(a())) {
                        this.f2063b.release();
                    }
                } else {
                    if (c()) {
                        FirebaseInstanceId firebaseInstanceId3 = this.f2064c;
                        synchronized (firebaseInstanceId3) {
                            firebaseInstanceId3.f993g = false;
                        }
                    } else {
                        this.f2064c.c(this.f2062a);
                    }
                }
            } catch (IOException unused) {
                FirebaseInstanceId firebaseInstanceId4 = this.f2064c;
                synchronized (firebaseInstanceId4) {
                    firebaseInstanceId4.f993g = false;
                    if (o.a().b(a())) {
                        this.f2063b.release();
                    }
                }
            }
        } finally {
            if (o.a().b(a())) {
                this.f2063b.release();
            }
        }
    }
}
