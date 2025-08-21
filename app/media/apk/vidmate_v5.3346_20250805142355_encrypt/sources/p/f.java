package p;

import android.content.ContentResolver;
import android.content.Context;
import android.content.Intent;
import android.database.Cursor;
import android.net.Uri;
import android.os.IBinder;
import android.os.Messenger;
import android.os.RemoteException;
import android.util.Log;
import android.util.Pair;
import j2.b0;
import j2.z;
import java.io.File;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.lang.ref.ReferenceQueue;
import java.nio.channels.FileChannel;
import java.nio.channels.FileLock;
import java.nio.channels.OverlappingFileLockException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.concurrent.ConcurrentHashMap;
import n1.a1;
import n1.c1;
import n1.i1;
import p1.n6;
import t0.b;
/* compiled from: InvalidationLiveDataContainer.java */
/* loaded from: classes.dex */
public final class f implements u3.b, b.a, s1.a, s1.c {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f3346a;

    /* renamed from: b  reason: collision with root package name */
    public Object f3347b;

    /* renamed from: c  reason: collision with root package name */
    public final Object f3348c;

    public /* synthetic */ f(int i6, Object obj, Object obj2) {
        this.f3346a = i6;
        this.f3347b = obj;
        this.f3348c = obj2;
    }

    public static f a(Context context) {
        FileChannel fileChannel;
        FileLock fileLock;
        try {
            fileChannel = new RandomAccessFile(new File(context.getFilesDir(), "generatefid.lock"), "rw").getChannel();
            try {
                fileLock = fileChannel.lock();
            } catch (IOException | Error | OverlappingFileLockException unused) {
                fileLock = null;
            }
        } catch (IOException | Error | OverlappingFileLockException unused2) {
            fileChannel = null;
            fileLock = null;
        }
        try {
            return new f(10, fileChannel, fileLock);
        } catch (IOException | Error | OverlappingFileLockException unused3) {
            if (fileLock != null) {
                try {
                    fileLock.release();
                } catch (IOException unused4) {
                }
            }
            if (fileChannel != null) {
                try {
                    fileChannel.close();
                } catch (IOException unused5) {
                }
            }
            return null;
        }
    }

    @Override // t0.b.a
    public final Object b() {
        return ((r0.j) this.f3347b).f4240c.f((o0.j) this.f3348c);
    }

    public final void c() {
        try {
            ((FileLock) this.f3348c).release();
            ((FileChannel) this.f3347b).close();
        } catch (IOException unused) {
        }
    }

    @Override // s1.c
    public final void d(s1.h hVar) {
        ((r2.h) this.f3347b).e((Intent) this.f3348c);
    }

    public final Object e() {
        String str;
        Cursor query;
        String str2 = (String) this.f3348c;
        ContentResolver contentResolver = ((i1) this.f3347b).f2869a.getContentResolver();
        Uri uri = a1.f2701a;
        synchronized (a1.class) {
            str = null;
            if (a1.f2705f == null) {
                a1.e.set(false);
                a1.f2705f = new HashMap<>();
                a1.f2710k = new Object();
                a1.f2711l = false;
                contentResolver.registerContentObserver(a1.f2701a, true, new c1(0));
            } else if (a1.e.getAndSet(false)) {
                a1.f2705f.clear();
                a1.f2706g.clear();
                a1.f2707h.clear();
                a1.f2708i.clear();
                a1.f2709j.clear();
                a1.f2710k = new Object();
                a1.f2711l = false;
            }
            Object obj = a1.f2710k;
            if (a1.f2705f.containsKey(str2)) {
                String str3 = a1.f2705f.get(str2);
                if (str3 != null) {
                    str = str3;
                }
            } else {
                String[] strArr = a1.f2712m;
                int length = strArr.length;
                int i6 = 0;
                while (true) {
                    if (i6 < length) {
                        if (str2.startsWith(strArr[i6])) {
                            if (!a1.f2711l || a1.f2705f.isEmpty()) {
                                String[] strArr2 = a1.f2712m;
                                HashMap<String, String> hashMap = a1.f2705f;
                                query = contentResolver.query(a1.f2702b, null, null, strArr2, null);
                                TreeMap treeMap = new TreeMap();
                                if (query != null) {
                                    while (query.moveToNext()) {
                                        treeMap.put(query.getString(0), query.getString(1));
                                    }
                                }
                                hashMap.putAll(treeMap);
                                a1.f2711l = true;
                                if (a1.f2705f.containsKey(str2)) {
                                    String str4 = a1.f2705f.get(str2);
                                    if (str4 != null) {
                                        str = str4;
                                    }
                                }
                            }
                        } else {
                            i6++;
                        }
                    } else {
                        query = contentResolver.query(a1.f2701a, null, null, new String[]{str2}, null);
                        if (query == null) {
                            if (query != null) {
                            }
                        } else {
                            try {
                                if (!query.moveToFirst()) {
                                    synchronized (a1.class) {
                                        if (obj == a1.f2710k) {
                                            a1.f2705f.put(str2, null);
                                        }
                                    }
                                } else {
                                    String string = query.getString(1);
                                    if (string != null && string.equals(null)) {
                                        string = null;
                                    }
                                    synchronized (a1.class) {
                                        if (obj == a1.f2710k) {
                                            a1.f2705f.put(str2, string);
                                        }
                                    }
                                    if (string != null) {
                                        str = string;
                                    }
                                }
                            } finally {
                                query.close();
                            }
                        }
                    }
                }
            }
        }
        return str;
    }

    @Override // p4.a
    public final Object get() {
        return new p0.k((Context) ((p4.a) this.f3347b).get(), (p0.i) ((p4.a) this.f3348c).get());
    }

    @Override // s1.a
    public final Object then(s1.h hVar) {
        switch (this.f3346a) {
            case 8:
                j2.m mVar = (j2.m) this.f3347b;
                Pair pair = (Pair) this.f3348c;
                synchronized (mVar) {
                    mVar.f2042b.remove(pair);
                }
                return hVar;
            default:
                Context context = (Context) this.f3347b;
                Intent intent = (Intent) this.f3348c;
                Object obj = j2.b.f1993c;
                if (e1.e.a() && ((Integer) hVar.j()).intValue() == 402) {
                    return j2.b.b(context, intent).f(z.f2076a, u1.a.e);
                }
                return hVar;
        }
    }

    public f() {
        this.f3346a = 4;
        this.f3347b = new ConcurrentHashMap(16, 0.75f, 10);
        this.f3348c = new ReferenceQueue();
    }

    public f(IBinder iBinder) {
        this.f3346a = 7;
        String interfaceDescriptor = iBinder.getInterfaceDescriptor();
        if ("android.os.IMessenger".equals(interfaceDescriptor)) {
            this.f3347b = new Messenger(iBinder);
            this.f3348c = null;
        } else if ("com.google.android.gms.iid.IMessengerCompat".equals(interfaceDescriptor)) {
            this.f3348c = new b0(iBinder);
            this.f3347b = null;
        } else {
            String valueOf = String.valueOf(interfaceDescriptor);
            Log.w("MessengerIpcClient", valueOf.length() != 0 ? "Invalid interface descriptor: ".concat(valueOf) : new String("Invalid interface descriptor: "));
            throw new RemoteException();
        }
    }

    public f(n6 n6Var) {
        this.f3346a = 6;
        this.f3348c = n6Var;
    }
}
