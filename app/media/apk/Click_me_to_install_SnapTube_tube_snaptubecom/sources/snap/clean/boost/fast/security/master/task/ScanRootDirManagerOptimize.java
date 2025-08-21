package snap.clean.boost.fast.security.master.task;

import android.os.Build;
import android.os.Environment;
import android.text.TextUtils;
import android.util.Log;
import java.io.File;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.nio.file.FileVisitResult;
import java.nio.file.FileVisitor;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.BasicFileAttributes;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.RejectedExecutionHandler;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import o.b56;
import o.c29;
import o.gi2;
import o.hr0;
import o.rv6;
import o.tf3;
import o.xr6;
import o.xs4;
import snap.clean.boost.fast.security.master.util.WhatsAppStatusScanUtil;
/* loaded from: classes5.dex */
public class ScanRootDirManagerOptimize {
    public static ScanRootDirManagerOptimize e;
    public static final int f;
    public static final int g;
    public static final int h;
    public static final ThreadPoolExecutor i;
    public static final String j;
    public volatile boolean b;
    public volatile boolean a = false;
    public Map c = new ConcurrentHashMap();
    public final List d = Collections.synchronizedList(new ArrayList());

    /* loaded from: classes5.dex */
    public enum SCAN_TYPE {
        LAUNCH_APP("LAUNCH_APP", false, false),
        JUNK_SCAN("JUNK_SCAN", false, false),
        JUNK_WORK_SCAN("JUNK_WORK_SCAN", false, false);
        
        private volatile boolean isCanceled;
        private volatile boolean isScanning;
        private final String name;

        SCAN_TYPE(String str, boolean z, boolean z2) {
            this.name = str;
            this.isScanning = z;
            this.isCanceled = z2;
        }

        public String getName() {
            return this.name;
        }

        public boolean isCanceled() {
            return this.isCanceled;
        }

        public boolean isScanning() {
            return this.isScanning;
        }

        public void setCanceled(boolean z) {
            this.isCanceled = z;
        }

        public void setScanning(boolean z) {
            this.isScanning = z;
        }
    }

    /* loaded from: classes5.dex */
    public class a implements ThreadFactory {
        public final AtomicInteger a = new AtomicInteger(1);

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, "ScanTask #" + this.a.getAndIncrement());
        }
    }

    /* loaded from: classes5.dex */
    public class b implements RejectedExecutionHandler {
        @Override // java.util.concurrent.RejectedExecutionHandler
        public void rejectedExecution(Runnable runnable, ThreadPoolExecutor threadPoolExecutor) {
            try {
                threadPoolExecutor.getQueue().put(runnable);
            } catch (InterruptedException unused) {
                Thread.currentThread().interrupt();
            }
        }
    }

    /* loaded from: classes5.dex */
    public class c extends e {
        public final /* synthetic */ WeakReference c;
        public final /* synthetic */ SCAN_TYPE d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(List list, CountDownLatch countDownLatch, WeakReference weakReference, SCAN_TYPE scan_type) {
            super(list, countDownLatch);
            this.c = weakReference;
            this.d = scan_type;
        }

        @Override // snap.clean.boost.fast.security.master.task.ScanRootDirManagerOptimize.e
        public void a(List list, CountDownLatch countDownLatch) {
            try {
                try {
                    ScanRootDirManagerOptimize.this.c.put(Long.valueOf(Thread.currentThread().getId()), Boolean.FALSE);
                    List list2 = (List) this.c.get();
                    if (list2 != null) {
                        if (Build.VERSION.SDK_INT >= 26) {
                            ScanRootDirManagerOptimize.this.l(list, this.d, list2);
                        } else {
                            ScanRootDirManagerOptimize.this.o(list, this.d, list2);
                        }
                    }
                } catch (OutOfMemoryError e) {
                    System.gc();
                    b56.c(e);
                }
                countDownLatch.countDown();
            } catch (Throwable th) {
                countDownLatch.countDown();
                throw th;
            }
        }
    }

    /* loaded from: classes5.dex */
    public class d implements FileVisitor {
        public final WeakReference a;
        public final SCAN_TYPE b;
        public boolean c = false;
        public String d = null;
        public BasicFileAttributes e = null;

        public d(List list, SCAN_TYPE scan_type) {
            this.a = new WeakReference(list);
            this.b = scan_type;
        }

        public FileVisitResult a(Path path, IOException iOException) {
            FileVisitResult fileVisitResult;
            String str;
            String path2;
            FileVisitResult fileVisitResult2;
            if (this.b.isCanceled) {
                fileVisitResult2 = FileVisitResult.TERMINATE;
                return fileVisitResult2;
            }
            List list = (List) this.a.get();
            if (!this.c && (str = this.d) != null) {
                path2 = path.toString();
                if (str.equals(path2) && list != null) {
                    ScanRootDirManagerOptimize.this.m(list, path, this.e, true);
                    this.d = null;
                    this.e = null;
                }
            }
            fileVisitResult = FileVisitResult.CONTINUE;
            return fileVisitResult;
        }

        public FileVisitResult b(Path path, BasicFileAttributes basicFileAttributes) {
            FileVisitResult fileVisitResult;
            String path2;
            FileVisitResult fileVisitResult2;
            FileVisitResult fileVisitResult3;
            FileVisitResult fileVisitResult4;
            this.c = false;
            if (this.b.isCanceled) {
                fileVisitResult4 = FileVisitResult.TERMINATE;
                return fileVisitResult4;
            } else if (c(this.b, path)) {
                path2 = path.toString();
                this.d = path2;
                this.e = basicFileAttributes;
                String lowerCase = path2.toLowerCase();
                List list = (List) this.a.get();
                if (list == null || (!xs4.g(lowerCase) && !xs4.h(lowerCase))) {
                    fileVisitResult2 = FileVisitResult.CONTINUE;
                    return fileVisitResult2;
                }
                ScanRootDirManagerOptimize.this.m(list, path, basicFileAttributes, false);
                fileVisitResult3 = FileVisitResult.SKIP_SUBTREE;
                return fileVisitResult3;
            } else {
                fileVisitResult = FileVisitResult.SKIP_SUBTREE;
                return fileVisitResult;
            }
        }

        public final boolean c(SCAN_TYPE scan_type, Path path) {
            String path2;
            path2 = path.toString();
            if (path2.contains(xr6.a)) {
                hr0.c(path2);
                return false;
            }
            WhatsAppStatusScanUtil.a.b(path2);
            return !ScanRootDirManagerOptimize.this.s(scan_type, path);
        }

        public FileVisitResult d(Path path, BasicFileAttributes basicFileAttributes) {
            FileVisitResult fileVisitResult;
            FileVisitResult fileVisitResult2;
            this.c = true;
            if (this.b.isCanceled) {
                fileVisitResult2 = FileVisitResult.TERMINATE;
                return fileVisitResult2;
            }
            List list = (List) this.a.get();
            if (list != null) {
                ScanRootDirManagerOptimize.this.n(list, path, basicFileAttributes);
            }
            fileVisitResult = FileVisitResult.CONTINUE;
            return fileVisitResult;
        }

        public FileVisitResult e(Path path, IOException iOException) {
            FileVisitResult fileVisitResult;
            FileVisitResult fileVisitResult2;
            this.c = true;
            if (this.b.isCanceled) {
                fileVisitResult2 = FileVisitResult.TERMINATE;
                return fileVisitResult2;
            }
            fileVisitResult = FileVisitResult.CONTINUE;
            return fileVisitResult;
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult postVisitDirectory(Object obj, IOException iOException) {
            return a(rv6.a(obj), iOException);
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult preVisitDirectory(Object obj, BasicFileAttributes basicFileAttributes) {
            return b(rv6.a(obj), basicFileAttributes);
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFile(Object obj, BasicFileAttributes basicFileAttributes) {
            return d(rv6.a(obj), basicFileAttributes);
        }

        @Override // java.nio.file.FileVisitor
        public /* bridge */ /* synthetic */ FileVisitResult visitFileFailed(Object obj, IOException iOException) {
            return e(rv6.a(obj), iOException);
        }
    }

    /* loaded from: classes5.dex */
    public static abstract class e implements Runnable {
        public final List a;
        public final CountDownLatch b;

        public e(List list, CountDownLatch countDownLatch) {
            this.a = list;
            this.b = countDownLatch;
        }

        public abstract void a(List list, CountDownLatch countDownLatch);

        @Override // java.lang.Runnable
        public void run() {
            a(this.a, this.b);
        }
    }

    static {
        int availableProcessors = Runtime.getRuntime().availableProcessors();
        f = availableProcessors;
        int max = Math.max(2, Math.min(availableProcessors - 1, 4));
        g = max;
        h = max;
        j = Environment.getExternalStorageDirectory().getAbsolutePath() + "/android/data/";
        i = new ThreadPoolExecutor(max, max, 5L, TimeUnit.SECONDS, new LinkedBlockingQueue(128), new a(), new b());
    }

    public static ScanRootDirManagerOptimize j() {
        if (e == null) {
            synchronized (ScanRootDirManagerOptimize.class) {
                try {
                    if (e == null) {
                        e = new ScanRootDirManagerOptimize();
                    }
                } finally {
                }
            }
        }
        return e;
    }

    public void g(List list) {
        if (list != null && !list.isEmpty()) {
            this.d.addAll(list);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0042 A[Catch: all -> 0x0019, TryCatch #0 {all -> 0x0019, blocks: (B:4:0x0003, B:5:0x0007, B:7:0x000d, B:9:0x0015, B:12:0x001b, B:14:0x001f, B:15:0x003c, B:17:0x0042, B:19:0x004e, B:24:0x005e, B:25:0x0062, B:27:0x0068, B:29:0x0070), top: B:35:0x0003 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final synchronized void h(java.util.List r4, boolean r5) {
        /*
            r3 = this;
            monitor-enter(r3)
            if (r4 == 0) goto L1b
            java.util.Iterator r0 = r4.iterator()     // Catch: java.lang.Throwable -> L19
        L7:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L1b
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L19
            o.tf3 r1 = (o.tf3) r1     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L7
            r1.f(r5)     // Catch: java.lang.Throwable -> L19
            goto L7
        L19:
            r4 = move-exception
            goto L76
        L1b:
            boolean r0 = r3.b     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L5c
            java.util.Map r0 = r3.c     // Catch: java.lang.Throwable -> L19
            java.lang.Thread r1 = java.lang.Thread.currentThread()     // Catch: java.lang.Throwable -> L19
            long r1 = r1.getId()     // Catch: java.lang.Throwable -> L19
            java.lang.Long r1 = java.lang.Long.valueOf(r1)     // Catch: java.lang.Throwable -> L19
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch: java.lang.Throwable -> L19
            r0.put(r1, r2)     // Catch: java.lang.Throwable -> L19
            java.util.Map r0 = r3.c     // Catch: java.lang.Throwable -> L19
            java.util.Set r0 = r0.entrySet()     // Catch: java.lang.Throwable -> L19
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Throwable -> L19
        L3c:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Throwable -> L19
            if (r1 == 0) goto L5c
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Throwable -> L19
            java.util.Map$Entry r1 = (java.util.Map.Entry) r1     // Catch: java.lang.Throwable -> L19
            java.lang.Object r2 = r1.getValue()     // Catch: java.lang.Throwable -> L19
            if (r2 == 0) goto L5a
            java.lang.Object r1 = r1.getValue()     // Catch: java.lang.Throwable -> L19
            java.lang.Boolean r1 = (java.lang.Boolean) r1     // Catch: java.lang.Throwable -> L19
            boolean r1 = r1.booleanValue()     // Catch: java.lang.Throwable -> L19
            if (r1 != 0) goto L3c
        L5a:
            monitor-exit(r3)
            return
        L5c:
            if (r4 == 0) goto L74
            java.util.Iterator r4 = r4.iterator()     // Catch: java.lang.Throwable -> L19
        L62:
            boolean r0 = r4.hasNext()     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L74
            java.lang.Object r0 = r4.next()     // Catch: java.lang.Throwable -> L19
            o.tf3 r0 = (o.tf3) r0     // Catch: java.lang.Throwable -> L19
            if (r0 == 0) goto L62
            r0.e(r5)     // Catch: java.lang.Throwable -> L19
            goto L62
        L74:
            monitor-exit(r3)
            return
        L76:
            monitor-exit(r3)     // Catch: java.lang.Throwable -> L19
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: snap.clean.boost.fast.security.master.task.ScanRootDirManagerOptimize.h(java.util.List, boolean):void");
    }

    public void i(SCAN_TYPE scan_type, List list, boolean z) {
        int i2;
        if (!scan_type.isScanning && list != null && !list.isEmpty()) {
            this.b = z;
            File[] listFiles = Environment.getExternalStorageDirectory().listFiles();
            int i3 = 0;
            if (listFiles != null && listFiles.length != 0) {
                ArrayList arrayList = new ArrayList(Arrays.asList(listFiles));
                if (z) {
                    StringBuilder sb = new StringBuilder();
                    sb.append("fullScanRootDirFile: core ");
                    int i4 = g;
                    sb.append(i4);
                    Log.e("fullScanRootDirFile", sb.toString());
                    int size = arrayList.size();
                    int i5 = size / i4;
                    int i6 = size % i4;
                    CountDownLatch countDownLatch = new CountDownLatch(i4);
                    this.c.clear();
                    int i7 = 0;
                    while (true) {
                        int i8 = g;
                        if (i7 < i8) {
                            if (i7 == i8 - 1) {
                                i2 = size;
                            } else {
                                i2 = i3 + i5;
                            }
                            i.execute(new c(new ArrayList(arrayList.subList(i3, i2)), countDownLatch, new WeakReference(list), scan_type));
                            i7++;
                            size = size;
                            i3 = i2;
                        } else {
                            try {
                                countDownLatch.await(5L, TimeUnit.MINUTES);
                                return;
                            } catch (InterruptedException e2) {
                                Thread.currentThread().interrupt();
                                b56.c(e2);
                                return;
                            }
                        }
                    }
                } else {
                    try {
                        if (Build.VERSION.SDK_INT >= 26) {
                            l(arrayList, scan_type, list);
                        } else {
                            o(arrayList, scan_type, list);
                        }
                    } catch (OutOfMemoryError e3) {
                        System.gc();
                        b56.c(e3);
                        h(list, true);
                    }
                }
            } else {
                h(list, false);
            }
        }
    }

    public final boolean k(SCAN_TYPE scan_type, String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (scan_type == SCAN_TYPE.LAUNCH_APP) {
            if (gi2.b(str + File.separator + ".nomedia")) {
                return true;
            }
        }
        if (Build.VERSION.SDK_INT >= 30) {
            return false;
        }
        String str2 = j;
        if (!str.regionMatches(true, 0, str2, 0, str2.length())) {
            return false;
        }
        if (!str.endsWith("/cache") && !gi2.h(str)) {
            return false;
        }
        return true;
    }

    public final void l(List list, SCAN_TYPE scan_type, List list2) {
        Path path;
        scan_type.setScanning(true);
        scan_type.setCanceled(false);
        g(list2);
        t(list2);
        try {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                File file = (File) it2.next();
                if (scan_type.isCanceled) {
                    break;
                }
                try {
                    path = Paths.get(file.getAbsolutePath(), new String[0]);
                    Files.walkFileTree(path, new d(list2, scan_type));
                    if (Runtime.getRuntime().freeMemory() < Runtime.getRuntime().totalMemory() * 0.2d) {
                        System.gc();
                    }
                } catch (Exception e2) {
                    b56.c(e2);
                }
            }
        } finally {
            h(list2, scan_type.isCanceled);
            scan_type.setScanning(false);
        }
    }

    public final void m(List list, Path path, BasicFileAttributes basicFileAttributes, boolean z) {
        if (list != null && path != null && basicFileAttributes != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                tf3 tf3Var = (tf3) it2.next();
                if (tf3Var != null) {
                    tf3Var.g(path, basicFileAttributes, z);
                }
            }
        }
    }

    public final void n(List list, Path path, BasicFileAttributes basicFileAttributes) {
        if (list != null && path != null && basicFileAttributes != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                tf3 tf3Var = (tf3) it2.next();
                if (tf3Var != null) {
                    tf3Var.d(path, basicFileAttributes);
                }
            }
        }
    }

    /* JADX WARN: Type inference failed for: r11v19 */
    /* JADX WARN: Type inference failed for: r11v21 */
    /* JADX WARN: Type inference failed for: r11v22, types: [java.util.Deque] */
    public final void o(List list, SCAN_TYPE scan_type, List list2) {
        ArrayDeque arrayDeque;
        ArrayDeque arrayDeque2;
        String canonicalPath;
        ArrayDeque arrayDeque3;
        String[] strArr;
        long j2;
        scan_type.setScanning(true);
        boolean z = false;
        scan_type.setCanceled(false);
        g(list2);
        ArrayDeque arrayDeque4 = new ArrayDeque();
        HashSet hashSet = new HashSet();
        c29 c29Var = new c29();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayDeque4.push(((File) it2.next()).getAbsolutePath());
        }
        t(list2);
        int i2 = 0;
        while (!arrayDeque4.isEmpty() && !scan_type.isCanceled) {
            try {
                try {
                    String str = (String) arrayDeque4.pop();
                    File file = new File(str);
                    try {
                        canonicalPath = file.getCanonicalPath();
                    } catch (IOException e2) {
                        arrayDeque2 = arrayDeque4;
                        b56.c(e2);
                    }
                    if (!hashSet.contains(canonicalPath)) {
                        if (canonicalPath != null) {
                            try {
                                hashSet.add(canonicalPath);
                            } catch (Throwable th) {
                                th = th;
                                arrayDeque = arrayDeque4;
                                h(list2, scan_type.isCanceled);
                                scan_type.setScanning(z);
                                hashSet.clear();
                                arrayDeque.clear();
                                throw th;
                            }
                        }
                        if (!file.isDirectory() || !r(scan_type, file)) {
                            q(list2, file);
                            i2++;
                            long j3 = 4596373779694328218L;
                            if (i2 % 200 == 0) {
                                try {
                                    arrayDeque3 = arrayDeque4;
                                } catch (OutOfMemoryError e3) {
                                    e = e3;
                                    arrayDeque3 = arrayDeque4;
                                    arrayDeque = arrayDeque3;
                                    System.gc();
                                    b56.c(e);
                                    h(list2, scan_type.isCanceled);
                                    scan_type.setScanning(false);
                                    hashSet.clear();
                                    arrayDeque.clear();
                                } catch (Throwable th2) {
                                    th = th2;
                                    arrayDeque3 = arrayDeque4;
                                    arrayDeque = arrayDeque3;
                                    z = false;
                                    h(list2, scan_type.isCanceled);
                                    scan_type.setScanning(z);
                                    hashSet.clear();
                                    arrayDeque.clear();
                                    throw th;
                                }
                                try {
                                    if (Runtime.getRuntime().freeMemory() < Runtime.getRuntime().totalMemory() * 0.2d) {
                                        System.gc();
                                    }
                                } catch (OutOfMemoryError e4) {
                                    e = e4;
                                    arrayDeque = arrayDeque3;
                                    System.gc();
                                    b56.c(e);
                                    h(list2, scan_type.isCanceled);
                                    scan_type.setScanning(false);
                                    hashSet.clear();
                                    arrayDeque.clear();
                                } catch (Throwable th3) {
                                    th = th3;
                                    arrayDeque = arrayDeque3;
                                    z = false;
                                    h(list2, scan_type.isCanceled);
                                    scan_type.setScanning(z);
                                    hashSet.clear();
                                    arrayDeque.clear();
                                    throw th;
                                }
                            } else {
                                arrayDeque3 = arrayDeque4;
                            }
                            if (file.exists() && file.isDirectory()) {
                                try {
                                    strArr = file.list(c29Var);
                                } catch (Exception e5) {
                                    b56.c(e5);
                                    strArr = null;
                                }
                                if (strArr != null && strArr.length > 0) {
                                    int length = strArr.length;
                                    int i3 = 0;
                                    while (i3 < length) {
                                        if (scan_type.isCanceled) {
                                            h(list2, scan_type.isCanceled);
                                            scan_type.setScanning(false);
                                            hashSet.clear();
                                            arrayDeque3.clear();
                                            return;
                                        }
                                        if (i3 > 0 && i3 % 200 == 0) {
                                            j2 = 4596373779694328218L;
                                            if (Runtime.getRuntime().freeMemory() < Runtime.getRuntime().totalMemory() * 0.2d) {
                                                System.gc();
                                            }
                                        } else {
                                            j2 = j3;
                                        }
                                        File file2 = new File(str, strArr[i3]);
                                        q(list2, file2);
                                        if (file2.isDirectory()) {
                                            String absolutePath = file2.getAbsolutePath();
                                            arrayDeque = arrayDeque3;
                                            try {
                                                try {
                                                    arrayDeque.push(absolutePath);
                                                    continue;
                                                } catch (OutOfMemoryError e6) {
                                                    e = e6;
                                                    arrayDeque = arrayDeque;
                                                    System.gc();
                                                    b56.c(e);
                                                    h(list2, scan_type.isCanceled);
                                                    scan_type.setScanning(false);
                                                    hashSet.clear();
                                                    arrayDeque.clear();
                                                }
                                            } catch (Throwable th4) {
                                                th = th4;
                                                z = false;
                                                h(list2, scan_type.isCanceled);
                                                scan_type.setScanning(z);
                                                hashSet.clear();
                                                arrayDeque.clear();
                                                throw th;
                                            }
                                        } else {
                                            arrayDeque = arrayDeque3;
                                            continue;
                                        }
                                        i3++;
                                        arrayDeque3 = arrayDeque;
                                        arrayDeque = j2;
                                        j3 = arrayDeque;
                                    }
                                }
                            }
                            arrayDeque2 = arrayDeque3;
                            arrayDeque4 = arrayDeque2;
                            z = false;
                        }
                    }
                    arrayDeque2 = arrayDeque4;
                    arrayDeque4 = arrayDeque2;
                    z = false;
                } catch (Throwable th5) {
                    th = th5;
                    arrayDeque = arrayDeque4;
                }
            } catch (OutOfMemoryError e7) {
                e = e7;
                arrayDeque = arrayDeque4;
            }
        }
        arrayDeque = arrayDeque4;
        h(list2, scan_type.isCanceled);
        scan_type.setScanning(false);
        hashSet.clear();
        arrayDeque.clear();
    }

    public void p(tf3 tf3Var) {
        if (tf3Var != null) {
            this.d.remove(tf3Var);
        }
    }

    public final void q(List list, File file) {
        if (list != null && file != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                tf3 tf3Var = (tf3) it2.next();
                if (tf3Var != null) {
                    tf3Var.c(file);
                }
            }
        }
    }

    public final boolean r(SCAN_TYPE scan_type, File file) {
        if (file == null) {
            return true;
        }
        return k(scan_type, file.getAbsolutePath());
    }

    public final boolean s(SCAN_TYPE scan_type, Path path) {
        Path absolutePath;
        String path2;
        if (path != null) {
            absolutePath = path.toAbsolutePath();
            path2 = absolutePath.toString();
            return k(scan_type, path2);
        }
        return true;
    }

    public final void t(List list) {
        if (list != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                tf3 tf3Var = (tf3) it2.next();
                if (tf3Var != null) {
                    tf3Var.b();
                }
            }
        }
    }
}
