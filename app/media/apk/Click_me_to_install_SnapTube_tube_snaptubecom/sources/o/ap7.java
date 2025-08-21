package o;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.SharedPreferences;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CopyOnWriteArrayList;
/* loaded from: classes4.dex */
public class ap7 {
    public static volatile ap7 h;
    public static File[] i;
    public static File[] j;
    public final CopyOnWriteArrayList c;
    public String e;
    public c g;
    public CopyOnWriteArrayList a = new CopyOnWriteArrayList();
    public CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public boolean f = false;
    public SharedPreferences d = GlobalConfig.getAppContext().getSharedPreferences("com.wandoujia.phoenix2", 0);

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ap7.this.a = new CopyOnWriteArrayList(ap7.this.g(false));
            ap7.this.d();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ String b;
        public final /* synthetic */ String c;

        public b(List list, String str, String str2) {
            this.a = list;
            this.b = str;
            this.c = str2;
        }

        @Override // java.lang.Runnable
        public void run() {
            Iterator it2 = this.a.iterator();
            if (!it2.hasNext()) {
                return;
            }
            j58.a(it2.next());
            throw null;
        }
    }

    /* loaded from: classes4.dex */
    public class c extends BroadcastReceiver {
        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            String action = intent.getAction();
            if (action != null) {
                if (action.equals("android.intent.action.MEDIA_MOUNTED") || action.equals("android.intent.action.MEDIA_UNMOUNTED")) {
                    ap7.this.c();
                }
            }
        }

        public c() {
        }
    }

    public ap7() {
        u();
        this.c = new CopyOnWriteArrayList();
        this.e = this.d.getString("key_last_used_directory", null);
        c();
    }

    public static void e() {
        i = null;
        j = null;
    }

    public static File[] i() {
        File[] fileArr;
        try {
            fileArr = k();
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging("SystemInvokeException", e);
            fileArr = null;
        }
        if (fileArr != null && fileArr.length > 0) {
            return fileArr;
        }
        try {
            return j();
        } catch (NullPointerException | SecurityException e2) {
            e2.printStackTrace();
            return fileArr;
        }
    }

    public static File[] j() {
        if (j == null) {
            j = GlobalConfig.getAppContext().getExternalFilesDirs(null);
        }
        return j;
    }

    public static File[] k() {
        if (i == null) {
            i = GlobalConfig.getAppContext().getExternalMediaDirs();
        }
        return i;
    }

    public static ap7 n() {
        if (h == null) {
            synchronized (ap7.class) {
                try {
                    if (h == null) {
                        h = new ap7();
                    }
                } finally {
                }
            }
        }
        return h;
    }

    public static List p() {
        Object[] objArr;
        ArrayList arrayList = new ArrayList();
        try {
            Object systemService = GlobalConfig.getAppContext().getSystemService("storage");
            if (systemService != null) {
                Method method = systemService.getClass().getMethod("getVolumeList", null);
                Method method2 = systemService.getClass().getMethod("getVolumeState", String.class);
                if (method != null && (objArr = (Object[]) method.invoke(systemService, null)) != null && objArr.length > 0) {
                    Method method3 = objArr[0].getClass().getMethod("getPath", null);
                    for (Object obj : objArr) {
                        String str = (String) method3.invoke(obj, null);
                        if ("mounted".equals(method2.invoke(systemService, str))) {
                            arrayList.add(str);
                        }
                    }
                }
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        return arrayList;
    }

    public static boolean q(String str) {
        if (!Environment.getExternalStorageState().equals("mounted") || TextUtils.isEmpty(str)) {
            return false;
        }
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (TextUtils.isEmpty(absolutePath) || !str.startsWith(absolutePath)) {
            return false;
        }
        return true;
    }

    public static void v(List list, String str, boolean z) {
        boolean z2;
        if (!TextUtils.isEmpty(str) && !z) {
            ListIterator listIterator = list.listIterator();
            while (true) {
                if (listIterator.hasNext()) {
                    String str2 = (String) listIterator.next();
                    if (str.startsWith(str2) && !rh2.h(str, str2)) {
                        z2 = true;
                        break;
                    }
                } else {
                    z2 = false;
                    break;
                }
            }
            ListIterator listIterator2 = list.listIterator();
            while (listIterator2.hasNext()) {
                String str3 = (String) listIterator2.next();
                if (!z && TextUtils.equals(str, str3) && z2) {
                    listIterator2.remove();
                }
            }
        }
    }

    public void c() {
        o18.i(new a());
    }

    public final void d() {
        if (TextUtils.isEmpty(this.e) || !di2.d(new File(this.e))) {
            String f = f(this.a, 0L);
            this.e = f;
            x(null, f);
        }
    }

    public final String f(List list, long j2) {
        Iterator it2 = list.iterator();
        String str = null;
        long j3 = -1;
        while (it2.hasNext()) {
            String str2 = (String) it2.next();
            long y = di2.y(str2);
            if (y > j3 && y > j2) {
                str = str2;
                j3 = y;
            }
        }
        return str;
    }

    public List g(boolean z) {
        List arrayList = new ArrayList(p());
        String absolutePath = Environment.getExternalStorageDirectory().getAbsolutePath();
        if (!TextUtils.isEmpty(absolutePath) && !arrayList.contains(absolutePath)) {
            arrayList.add(absolutePath);
        }
        String h2 = h();
        if (!TextUtils.isEmpty(h2) && !arrayList.contains(h2)) {
            arrayList.add(h2);
        }
        w(arrayList, h2);
        v(arrayList, h2, z);
        return arrayList;
    }

    public String h() {
        File[] i2 = i();
        String str = null;
        if (i2 != null && i2.length > 0) {
            long j2 = 0;
            for (File file : i2) {
                if (file != null && vv7.a0(file)) {
                    String absolutePath = file.getAbsolutePath();
                    if (!file.exists()) {
                        di2.T(absolutePath);
                    }
                    long y = di2.y(absolutePath);
                    if (j2 < y && di2.d(file)) {
                        str = absolutePath;
                        j2 = y;
                    }
                }
            }
        }
        return str;
    }

    public List l() {
        CopyOnWriteArrayList copyOnWriteArrayList = this.a;
        if (copyOnWriteArrayList == null || copyOnWriteArrayList.isEmpty()) {
            y();
        }
        return this.a;
    }

    public String m(long j2) {
        z();
        if (di2.y(this.e) < 52428800 + j2) {
            String str = this.e;
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = this.a.iterator();
            while (it2.hasNext()) {
                String str2 = (String) it2.next();
                if (TextUtils.isEmpty(this.e) || !this.e.equals(str2)) {
                    if (new File(str2 + "/snaptube/").exists()) {
                        arrayList2.add(str2);
                    } else {
                        arrayList.add(str2);
                    }
                }
            }
            String f = f(arrayList2, j2);
            if (TextUtils.isEmpty(f)) {
                String f2 = f(arrayList, j2);
                if (TextUtils.isEmpty(f2)) {
                    return this.e;
                }
                this.e = f2;
            } else {
                this.e = f;
            }
            x(str, this.e);
        }
        return this.e;
    }

    public List o() {
        return this.b;
    }

    public boolean r(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        CopyOnWriteArrayList copyOnWriteArrayList = this.a;
        if (copyOnWriteArrayList != null) {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                if (str.startsWith((String) it2.next())) {
                    return false;
                }
            }
            return true;
        }
        return true;
    }

    public boolean s(long j2) {
        return !TextUtils.isEmpty(f(this.a, j2));
    }

    public final void t(String str, String str2) {
        ArrayList arrayList = new ArrayList();
        synchronized (this.c) {
            try {
                Iterator it2 = this.c.iterator();
                while (it2.hasNext()) {
                    j58.a(((WeakReference) it2.next()).get());
                    it2.remove();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        new Handler(Looper.getMainLooper()).post(new b(arrayList, str, str2));
    }

    public final void u() {
        if (this.g == null) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.intent.action.MEDIA_MOUNTED");
            intentFilter.addAction("android.intent.action.MEDIA_UNMOUNTED");
            intentFilter.addDataScheme("file");
            this.g = new c();
            try {
                vc0.a(GlobalConfig.getAppContext(), this.g, intentFilter, 2);
            } catch (IllegalArgumentException e) {
                ProductionEnv.errorLog("StorageManager", e);
            }
        }
    }

    /* JADX WARN: Can't wrap try/catch for region: R(7:4|(6:6|(2:8|(1:10))(1:18)|(1:17)|14|15|16)|19|20|22|16|2) */
    /* JADX WARN: Code restructure failed: missing block: B:19:0x0061, code lost:
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0062, code lost:
        r0.printStackTrace();
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void w(java.util.List r5, java.lang.String r6) {
        /*
            r4 = this;
            java.util.concurrent.CopyOnWriteArrayList r0 = r4.b
            r0.clear()
            java.util.ListIterator r5 = r5.listIterator()
        L9:
            boolean r0 = r5.hasNext()
            if (r0 == 0) goto L66
            java.lang.Object r0 = r5.next()
            java.lang.String r0 = (java.lang.String) r0
            java.io.File r1 = new java.io.File
            r1.<init>(r0)
            boolean r1 = o.di2.d(r1)
            if (r1 != 0) goto L54
            boolean r1 = q(r0)
            if (r1 == 0) goto L43
            java.io.File r1 = new java.io.File
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r2.<init>()
            r2.append(r0)
            java.lang.String r3 = "/snaptube/"
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            boolean r1 = o.di2.d(r1)
            if (r1 == 0) goto L43
            goto L54
        L43:
            if (r6 == 0) goto L4b
            boolean r1 = r6.startsWith(r0)
            if (r1 != 0) goto L50
        L4b:
            java.util.concurrent.CopyOnWriteArrayList r1 = r4.b
            r1.add(r0)
        L50:
            r5.remove()
            goto L9
        L54:
            java.io.File r1 = new java.io.File     // Catch: java.io.IOException -> L61
            r1.<init>(r0)     // Catch: java.io.IOException -> L61
            java.lang.String r0 = r1.getCanonicalPath()     // Catch: java.io.IOException -> L61
            r5.set(r0)     // Catch: java.io.IOException -> L61
            goto L9
        L61:
            r0 = move-exception
            r0.printStackTrace()
            goto L9
        L66:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: o.ap7.w(java.util.List, java.lang.String):void");
    }

    public final void x(String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            this.d.edit().putString("key_last_used_directory", str2).apply();
            t(str, str2);
        }
    }

    public void y() {
        this.a = new CopyOnWriteArrayList(g(false));
        d();
        this.f = no5.c();
    }

    public final void z() {
        if (no5.c() && !this.f) {
            y();
        }
    }
}
