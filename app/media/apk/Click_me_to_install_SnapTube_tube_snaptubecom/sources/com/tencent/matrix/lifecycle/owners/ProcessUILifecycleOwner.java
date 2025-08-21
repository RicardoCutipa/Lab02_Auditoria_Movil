package com.tencent.matrix.lifecycle.owners;

import android.app.ActivityManager;
import android.content.ComponentName;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.os.Build;
import android.os.Handler;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.matrix.lifecycle.MatrixLifecycleThread;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.WeakHashMap;
import o.ab3;
import o.cr3;
import o.hj4;
import o.i14;
import o.t83;
import o.tu2;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class ProcessUILifecycleOwner {
    public static String a;
    public static String b;
    public static ActivityManager c;
    public static ActivityInfo[] d;
    public static volatile boolean t;
    public static String v;
    public static final ProcessUILifecycleOwner y = new ProcessUILifecycleOwner();
    public static final Handler e = MatrixLifecycleThread.f.h();
    public static final Object f = new Object();
    public static final WeakHashMap g = new WeakHashMap();
    public static final WeakHashMap h = new WeakHashMap();
    public static final WeakHashMap i = new WeakHashMap();
    public static final WeakHashMap j = new WeakHashMap();
    public static boolean k = true;
    public static boolean l = true;
    public static final ab3 m = new CreatedStateOwner();
    public static final ab3 n = new a();

    /* renamed from: o  reason: collision with root package name */
    public static final ab3 f497o = new a();
    public static String p = "";
    public static final Runnable q = c.a;
    public static final i14 r = kotlin.b.b(new tu2() { // from class: com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner$componentToProcess$2
        @Override // o.tu2
        @NotNull
        public final HashMap<String, String> invoke() {
            return new HashMap<>();
        }
    });
    public static final HashSet s = new HashSet();
    public static String u = "default";
    public static boolean w = true;
    public static final List x = new ArrayList();

    /* loaded from: classes4.dex */
    public static final class CreatedStateOwner extends a {
        @Override // com.tencent.matrix.lifecycle.a, o.og3
        public boolean f() {
            if (super.f()) {
                ProcessUILifecycleOwner processUILifecycleOwner = ProcessUILifecycleOwner.y;
                if (((Boolean) processUILifecycleOwner.t(ProcessUILifecycleOwner.c(processUILifecycleOwner), new vu2() { // from class: com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner$CreatedStateOwner$active$1
                    @Override // o.vu2
                    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
                        return Boolean.valueOf(invoke((WeakHashMap) obj));
                    }

                    /* JADX WARN: Removed duplicated region for block: B:8:0x001b  */
                    /*
                        Code decompiled incorrectly, please refer to instructions dump.
                        To view partially-correct add '--show-bad-code' argument
                    */
                    public final boolean invoke(@org.jetbrains.annotations.NotNull java.util.WeakHashMap<android.app.Activity, java.lang.Object> r3) {
                        /*
                            r2 = this;
                            java.lang.String r0 = "$receiver"
                            o.cr3.f(r3, r0)
                            boolean r0 = r3.isEmpty()
                            r1 = 1
                            if (r0 == 0) goto Ld
                            goto L31
                        Ld:
                            java.util.Set r3 = r3.entrySet()
                            java.util.Iterator r3 = r3.iterator()
                        L15:
                            boolean r0 = r3.hasNext()
                            if (r0 == 0) goto L31
                            java.lang.Object r0 = r3.next()
                            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
                            java.lang.Object r0 = r0.getKey()
                            android.app.Activity r0 = (android.app.Activity) r0
                            if (r0 == 0) goto L30
                            boolean r0 = r0.isFinishing()
                            if (r0 != 0) goto L30
                            goto L15
                        L30:
                            r1 = 0
                        L31:
                            return r1
                        */
                        throw new UnsupportedOperationException("Method not decompiled: com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner$CreatedStateOwner$active$1.invoke(java.util.WeakHashMap):boolean");
                    }
                })).booleanValue()) {
                    return true;
                }
            }
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public static class a extends com.tencent.matrix.lifecycle.a implements ab3 {
        public a() {
            super(false, 1, null);
        }

        public void r() {
            n();
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
    }

    /* loaded from: classes4.dex */
    public static final class c implements Runnable {
        public static final c a = new c();

        @Override // java.lang.Runnable
        public final void run() {
            ProcessUILifecycleOwner processUILifecycleOwner = ProcessUILifecycleOwner.y;
            processUILifecycleOwner.g();
            processUILifecycleOwner.h();
        }
    }

    public static final /* synthetic */ WeakHashMap c(ProcessUILifecycleOwner processUILifecycleOwner) {
        return g;
    }

    /* JADX WARN: Code restructure failed: missing block: B:30:0x00c5, code lost:
        if (r4 > 0) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:31:0x00c7, code lost:
        r4 = true;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x00c9, code lost:
        r4 = false;
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00d5, code lost:
        if (r4.getTaskInfo().id == (-1)) goto L41;
     */
    /* JADX WARN: Code restructure failed: missing block: B:54:0x00d8, code lost:
        continue;
     */
    /* JADX WARN: Code restructure failed: missing block: B:55:0x00d8, code lost:
        continue;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final boolean n() {
        /*
            java.lang.String r0 = "Matrix.ProcessLifecycle"
            android.app.ActivityManager r1 = com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.c
            if (r1 == 0) goto Le3
            r1 = 1
            r2 = 0
            android.app.ActivityManager r3 = com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.c     // Catch: java.lang.Throwable -> L48
            o.cr3.c(r3)     // Catch: java.lang.Throwable -> L48
            java.util.List r3 = r3.getAppTasks()     // Catch: java.lang.Throwable -> L48
            java.lang.String r4 = "activityManager!!.appTasks"
            o.cr3.e(r3, r4)     // Catch: java.lang.Throwable -> L48
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch: java.lang.Throwable -> L48
            r4.<init>()     // Catch: java.lang.Throwable -> L48
            java.util.Iterator r3 = r3.iterator()     // Catch: java.lang.Throwable -> L48
        L1f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L48
            java.lang.String r6 = "it.taskInfo"
            java.lang.String r7 = "it"
            if (r5 == 0) goto L4b
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L48
            r8 = r5
            android.app.ActivityManager$AppTask r8 = (android.app.ActivityManager.AppTask) r8     // Catch: java.lang.Throwable -> L48
            com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner r9 = com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.y     // Catch: java.lang.Throwable -> L48
            o.cr3.e(r8, r7)     // Catch: java.lang.Throwable -> L48
            android.app.ActivityManager$RecentTaskInfo r7 = r8.getTaskInfo()     // Catch: java.lang.Throwable -> L48
            o.cr3.e(r7, r6)     // Catch: java.lang.Throwable -> L48
            java.lang.String r6 = com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.a     // Catch: java.lang.Throwable -> L48
            boolean r6 = r9.f(r7, r6)     // Catch: java.lang.Throwable -> L48
            if (r6 == 0) goto L1f
            r4.add(r5)     // Catch: java.lang.Throwable -> L48
            goto L1f
        L48:
            r3 = move-exception
            goto Ldb
        L4b:
            java.util.Iterator r3 = r4.iterator()     // Catch: java.lang.Throwable -> L48
        L4f:
            boolean r5 = r3.hasNext()     // Catch: java.lang.Throwable -> L48
            if (r5 == 0) goto L85
            java.lang.Object r5 = r3.next()     // Catch: java.lang.Throwable -> L48
            android.app.ActivityManager$AppTask r5 = (android.app.ActivityManager.AppTask) r5     // Catch: java.lang.Throwable -> L48
            java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch: java.lang.Throwable -> L48
            r8.<init>()     // Catch: java.lang.Throwable -> L48
            java.lang.String r9 = com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.a     // Catch: java.lang.Throwable -> L48
            r8.append(r9)     // Catch: java.lang.Throwable -> L48
            java.lang.String r9 = " task: "
            r8.append(r9)     // Catch: java.lang.Throwable -> L48
            o.cr3.e(r5, r7)     // Catch: java.lang.Throwable -> L48
            android.app.ActivityManager$RecentTaskInfo r5 = r5.getTaskInfo()     // Catch: java.lang.Throwable -> L48
            o.cr3.e(r5, r6)     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = o.jd6.a(r5)     // Catch: java.lang.Throwable -> L48
            r8.append(r5)     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = r8.toString()     // Catch: java.lang.Throwable -> L48
            java.lang.Object[] r8 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L48
            o.hj4.c(r0, r5, r8)     // Catch: java.lang.Throwable -> L48
            goto L4f
        L85:
            boolean r3 = r4.isEmpty()     // Catch: java.lang.Throwable -> L48
            if (r3 == 0) goto L8d
        L8b:
            r1 = 0
            goto Le2
        L8d:
            java.util.Iterator r3 = r4.iterator()     // Catch: java.lang.Throwable -> L48
        L91:
            boolean r4 = r3.hasNext()     // Catch: java.lang.Throwable -> L48
            if (r4 == 0) goto L8b
            java.lang.Object r4 = r3.next()     // Catch: java.lang.Throwable -> L48
            android.app.ActivityManager$AppTask r4 = (android.app.ActivityManager.AppTask) r4     // Catch: java.lang.Throwable -> L48
            java.lang.String r5 = "hasRunningAppTask run any"
            java.lang.Object[] r6 = new java.lang.Object[r2]     // Catch: java.lang.Throwable -> L48
            o.hj4.a(r0, r5, r6)     // Catch: java.lang.Throwable -> L48
            int r5 = android.os.Build.VERSION.SDK_INT     // Catch: java.lang.Throwable -> L48
            r6 = 29
            if (r5 < r6) goto Lb6
            o.cr3.e(r4, r7)     // Catch: java.lang.Throwable -> L48
            android.app.ActivityManager$RecentTaskInfo r4 = r4.getTaskInfo()     // Catch: java.lang.Throwable -> L48
            boolean r4 = o.i46.a(r4)     // Catch: java.lang.Throwable -> L48
            goto Ld8
        Lb6:
            r6 = 23
            if (r5 < r6) goto Lcb
            o.cr3.e(r4, r7)     // Catch: java.lang.Throwable -> L48
            android.app.ActivityManager$RecentTaskInfo r4 = r4.getTaskInfo()     // Catch: java.lang.Throwable -> L48
            int r4 = o.j46.a(r4)     // Catch: java.lang.Throwable -> L48
            if (r4 <= 0) goto Lc9
        Lc7:
            r4 = 1
            goto Ld8
        Lc9:
            r4 = 0
            goto Ld8
        Lcb:
            o.cr3.e(r4, r7)     // Catch: java.lang.Throwable -> L48
            android.app.ActivityManager$RecentTaskInfo r4 = r4.getTaskInfo()     // Catch: java.lang.Throwable -> L48
            int r4 = r4.id     // Catch: java.lang.Throwable -> L48
            r5 = -1
            if (r4 != r5) goto Lc9
            goto Lc7
        Ld8:
            if (r4 == 0) goto L91
            goto Le2
        Ldb:
            java.lang.Object[] r2 = new java.lang.Object[r2]
            java.lang.String r4 = ""
            o.hj4.d(r0, r3, r4, r2)
        Le2:
            return r1
        Le3:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "NOT initialized yet"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.n():boolean");
    }

    public final void e(t83 t83Var) {
        cr3.f(t83Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        HashSet hashSet = s;
        synchronized (hashSet) {
            hashSet.add(t83Var);
        }
    }

    public final boolean f(ActivityManager.RecentTaskInfo recentTaskInfo, String str) {
        Intent intent;
        ComponentName componentName;
        boolean z;
        boolean z2;
        ComponentName componentName2;
        ComponentName componentName3;
        int i2 = Build.VERSION.SDK_INT;
        intent = recentTaskInfo.baseIntent;
        cr3.e(intent, "this.baseIntent");
        boolean o2 = o(intent.getComponent(), str);
        componentName = recentTaskInfo.origActivity;
        boolean o3 = o(componentName, str);
        if (i2 >= 23) {
            componentName3 = recentTaskInfo.baseActivity;
            z = o(componentName3, str);
        } else {
            z = false;
        }
        if (i2 >= 23) {
            componentName2 = recentTaskInfo.topActivity;
            z2 = o(componentName2, str);
        } else {
            z2 = false;
        }
        if (!o2 && !o3 && !z && !z2) {
            return false;
        }
        return true;
    }

    public final void g() {
        if (h.isEmpty()) {
            k = true;
            ab3 ab3Var = n;
            if (ab3Var != null) {
                ((a) ab3Var).r();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
        }
    }

    public final void h() {
        if (i.isEmpty() && k) {
            l = true;
            ab3 ab3Var = f497o;
            if (ab3Var != null) {
                ((a) ab3Var).r();
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.tencent.matrix.lifecycle.owners.ProcessUILifecycleOwner.AsyncOwner");
        }
    }

    public final HashMap i() {
        return (HashMap) r.getValue();
    }

    public final ab3 j() {
        return m;
    }

    public final String k() {
        return v;
    }

    public final ab3 l() {
        return f497o;
    }

    public final String m() {
        return u;
    }

    public final boolean o(ComponentName componentName, String str) {
        ActivityInfo activityInfo;
        String str2;
        if (componentName == null || (!cr3.a(componentName.getPackageName(), b))) {
            return false;
        }
        if (d == null) {
            return true;
        }
        HashMap i2 = i();
        String className = componentName.getClassName();
        cr3.e(className, "component.className");
        Object obj = i2.get(className);
        if (obj == null) {
            ActivityInfo[] activityInfoArr = d;
            cr3.c(activityInfoArr);
            int length = activityInfoArr.length;
            int i3 = 0;
            while (true) {
                if (i3 < length) {
                    activityInfo = activityInfoArr[i3];
                    if (cr3.a(activityInfo.name, componentName.getClassName())) {
                        break;
                    }
                    i3++;
                } else {
                    activityInfo = null;
                    break;
                }
            }
            if (activityInfo == null) {
                hj4.b("Matrix.ProcessLifecycle", "got task info not appeared in package manager " + activityInfo, new Object[0]);
                str2 = b;
                cr3.c(str2);
            } else {
                str2 = activityInfo.processName;
            }
            obj = str2;
            cr3.e(obj, "if (info == null) {\n    …processName\n            }");
            i2.put(className, obj);
        }
        return cr3.a(str, (String) obj);
    }

    public final boolean p() {
        return t;
    }

    public final void q(b bVar) {
        cr3.f(bVar, "frontBackgroundStatusCallback");
        List list = x;
        if (!list.contains(bVar)) {
            list.add(bVar);
        }
    }

    public final void r(t83 t83Var) {
        cr3.f(t83Var, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        HashSet hashSet = s;
        synchronized (hashSet) {
            hashSet.remove(t83Var);
        }
    }

    public final void s(String str) {
        hj4.c("Matrix.ProcessLifecycle", "[setCurrentFragmentName] fragmentName: " + str, new Object[0]);
        v = str;
        if (str != null) {
            u(str);
        } else {
            u("?");
        }
    }

    public final Object t(WeakHashMap weakHashMap, vu2 vu2Var) {
        Object invoke;
        synchronized (weakHashMap) {
            invoke = vu2Var.invoke(weakHashMap);
        }
        return invoke;
    }

    public final void u(String str) {
        u = str;
    }
}
