package r2;

import android.annotation.SuppressLint;
import android.content.Context;
import android.content.IntentFilter;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.os.Build;
import android.os.PowerManager;
import android.util.Log;
import java.io.IOException;
/* compiled from: com.google.firebase:firebase-messaging@@20.1.6 */
/* loaded from: classes.dex */
public final class p implements Runnable {

    /* renamed from: f  reason: collision with root package name */
    public static final Object f4298f = new Object();

    /* renamed from: g  reason: collision with root package name */
    public static Boolean f4299g;

    /* renamed from: h  reason: collision with root package name */
    public static Boolean f4300h;

    /* renamed from: a  reason: collision with root package name */
    public final Context f4301a;

    /* renamed from: b  reason: collision with root package name */
    public final j2.k f4302b;

    /* renamed from: c  reason: collision with root package name */
    public final PowerManager.WakeLock f4303c;

    /* renamed from: d  reason: collision with root package name */
    public final m f4304d;
    public final long e;

    public p(m mVar, Context context, j2.k kVar, long j6) {
        this.f4304d = mVar;
        this.f4301a = context;
        this.e = j6;
        this.f4302b = kVar;
        this.f4303c = ((PowerManager) context.getSystemService("power")).newWakeLock(1, "wake:com.google.firebase.messaging");
    }

    public static boolean a(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f4298f) {
            Boolean bool = f4299g;
            if (bool == null) {
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else {
                    if (context.checkCallingOrSelfPermission("android.permission.WAKE_LOCK") == 0) {
                        booleanValue = true;
                    } else {
                        booleanValue = false;
                    }
                    if (!booleanValue) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                }
            } else {
                booleanValue = bool.booleanValue();
            }
            Boolean valueOf = Boolean.valueOf(booleanValue);
            f4299g = valueOf;
            booleanValue2 = valueOf.booleanValue();
        }
        return booleanValue2;
    }

    public static boolean c(Context context) {
        boolean booleanValue;
        boolean booleanValue2;
        synchronized (f4298f) {
            Boolean bool = f4300h;
            if (bool == null) {
                if (bool != null) {
                    booleanValue = bool.booleanValue();
                } else {
                    if (context.checkCallingOrSelfPermission("android.permission.ACCESS_NETWORK_STATE") == 0) {
                        booleanValue = true;
                    } else {
                        booleanValue = false;
                    }
                    if (!booleanValue) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                }
            } else {
                booleanValue = bool.booleanValue();
            }
            Boolean valueOf = Boolean.valueOf(booleanValue);
            f4300h = valueOf;
            booleanValue2 = valueOf.booleanValue();
        }
        return booleanValue2;
    }

    public final synchronized boolean b() {
        NetworkInfo networkInfo;
        boolean z5;
        ConnectivityManager connectivityManager = (ConnectivityManager) this.f4301a.getSystemService("connectivity");
        if (connectivityManager != null) {
            networkInfo = connectivityManager.getActiveNetworkInfo();
        } else {
            networkInfo = null;
        }
        if (networkInfo != null) {
            if (networkInfo.isConnected()) {
                z5 = true;
            }
        }
        z5 = false;
        return z5;
    }

    @Override // java.lang.Runnable
    @SuppressLint({"Wakelock"})
    public final void run() {
        String str;
        boolean z5;
        boolean a6;
        if (a(this.f4301a)) {
            this.f4303c.acquire(g.f4277a);
        }
        try {
            try {
                m mVar = this.f4304d;
                synchronized (mVar) {
                    z5 = true;
                    mVar.f4292f = true;
                }
                if (this.f4302b.c() == 0) {
                    z5 = false;
                }
                if (!z5) {
                    m mVar2 = this.f4304d;
                    synchronized (mVar2) {
                        mVar2.f4292f = false;
                    }
                    if (a(this.f4301a)) {
                        try {
                            this.f4303c.release();
                        } catch (RuntimeException unused) {
                        }
                    }
                } else if (c(this.f4301a) && !b()) {
                    o oVar = new o(this, this);
                    if (!Log.isLoggable("FirebaseMessaging", 3) && Build.VERSION.SDK_INT == 23) {
                        Log.isLoggable("FirebaseMessaging", 3);
                    }
                    this.f4301a.registerReceiver(oVar, new IntentFilter("android.net.conn.CONNECTIVITY_CHANGE"));
                    if (a(this.f4301a)) {
                        try {
                            this.f4303c.release();
                        } catch (RuntimeException unused2) {
                        }
                    }
                } else {
                    if (this.f4304d.c()) {
                        m mVar3 = this.f4304d;
                        synchronized (mVar3) {
                            mVar3.f4292f = false;
                        }
                    } else {
                        this.f4304d.b(this.e);
                    }
                    if (a6) {
                        try {
                            this.f4303c.release();
                        } catch (RuntimeException unused3) {
                        }
                    }
                }
            } catch (IOException e) {
                String valueOf = String.valueOf(e.getMessage());
                if (valueOf.length() != 0) {
                    str = "Failed to sync topics. Won't retry sync. ".concat(valueOf);
                } else {
                    str = new String("Failed to sync topics. Won't retry sync. ");
                }
                Log.e("FirebaseMessaging", str);
                m mVar4 = this.f4304d;
                synchronized (mVar4) {
                    mVar4.f4292f = false;
                    if (a(this.f4301a)) {
                        try {
                            this.f4303c.release();
                        } catch (RuntimeException unused4) {
                        }
                    }
                }
            }
        } finally {
            if (a(this.f4301a)) {
                try {
                    this.f4303c.release();
                } catch (RuntimeException unused5) {
                }
            }
        }
    }
}
