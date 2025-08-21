package n1;

import android.annotation.TargetApi;
import android.app.job.JobScheduler;
import java.lang.reflect.Method;
/* compiled from: com.google.android.gms:play-services-measurement@@17.4.0 */
@TargetApi(24)
/* loaded from: classes.dex */
public final class a5 {

    /* renamed from: b  reason: collision with root package name */
    public static final Method f2715b;

    /* renamed from: c  reason: collision with root package name */
    public static final Method f2716c;

    /* renamed from: a  reason: collision with root package name */
    public final JobScheduler f2717a;

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    static {
        /*
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            int r1 = android.os.Build.VERSION.SDK_INT
            java.lang.String r2 = "JobSchedulerCompat"
            r3 = 6
            r4 = 0
            r5 = 24
            if (r1 < r5) goto L2b
            java.lang.Class<android.app.job.JobScheduler> r1 = android.app.job.JobScheduler.class
            java.lang.String r6 = "scheduleAsPackage"
            r7 = 4
            java.lang.Class[] r7 = new java.lang.Class[r7]     // Catch: java.lang.NoSuchMethodException -> L28
            r8 = 0
            java.lang.Class<android.app.job.JobInfo> r9 = android.app.job.JobInfo.class
            r7[r8] = r9     // Catch: java.lang.NoSuchMethodException -> L28
            r8 = 1
            r7[r8] = r0     // Catch: java.lang.NoSuchMethodException -> L28
            r8 = 2
            java.lang.Class r9 = java.lang.Integer.TYPE     // Catch: java.lang.NoSuchMethodException -> L28
            r7[r8] = r9     // Catch: java.lang.NoSuchMethodException -> L28
            r8 = 3
            r7[r8] = r0     // Catch: java.lang.NoSuchMethodException -> L28
            java.lang.reflect.Method r0 = r1.getDeclaredMethod(r6, r7)     // Catch: java.lang.NoSuchMethodException -> L28
            goto L2c
        L28:
            android.util.Log.isLoggable(r2, r3)
        L2b:
            r0 = r4
        L2c:
            n1.a5.f2715b = r0
            int r0 = android.os.Build.VERSION.SDK_INT
            if (r0 < r5) goto L3e
            java.lang.Class<android.os.UserHandle> r0 = android.os.UserHandle.class
            java.lang.String r1 = "myUserId"
            java.lang.reflect.Method r4 = r0.getDeclaredMethod(r1, r4)     // Catch: java.lang.NoSuchMethodException -> L3b
            goto L3e
        L3b:
            android.util.Log.isLoggable(r2, r3)
        L3e:
            n1.a5.f2716c = r4
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.a5.<clinit>():void");
    }

    public a5(JobScheduler jobScheduler) {
        this.f2717a = jobScheduler;
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x003c A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void a(android.content.Context r7, android.app.job.JobInfo r8) {
        /*
            java.lang.String r0 = "com.google.android.gms"
            java.lang.String r1 = "UploadAlarm"
            java.lang.String r2 = "jobscheduler"
            java.lang.Object r2 = r7.getSystemService(r2)
            android.app.job.JobScheduler r2 = (android.app.job.JobScheduler) r2
            java.lang.reflect.Method r3 = n1.a5.f2715b
            if (r3 == 0) goto L60
            java.lang.String r3 = "android.permission.UPDATE_DEVICE_STATS"
            int r7 = r7.checkSelfPermission(r3)
            if (r7 == 0) goto L19
            goto L60
        L19:
            n1.a5 r7 = new n1.a5
            r7.<init>(r2)
            java.lang.reflect.Method r2 = n1.a5.f2716c
            r3 = 0
            if (r2 == 0) goto L37
            r4 = 0
            java.lang.Object[] r5 = new java.lang.Object[r3]     // Catch: java.lang.Throwable -> L31
            java.lang.Object r2 = r2.invoke(r4, r5)     // Catch: java.lang.Throwable -> L31
            java.lang.Integer r2 = (java.lang.Integer) r2     // Catch: java.lang.Throwable -> L31
            int r2 = r2.intValue()     // Catch: java.lang.Throwable -> L31
            goto L38
        L31:
            r2 = 6
            java.lang.String r4 = "JobSchedulerCompat"
            android.util.Log.isLoggable(r4, r2)
        L37:
            r2 = 0
        L38:
            java.lang.reflect.Method r4 = n1.a5.f2715b
            if (r4 == 0) goto L5a
            android.app.job.JobScheduler r5 = r7.f2717a     // Catch: java.lang.Throwable -> L5a
            r6 = 4
            java.lang.Object[] r6 = new java.lang.Object[r6]     // Catch: java.lang.Throwable -> L5a
            r6[r3] = r8     // Catch: java.lang.Throwable -> L5a
            r3 = 1
            r6[r3] = r0     // Catch: java.lang.Throwable -> L5a
            r0 = 2
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch: java.lang.Throwable -> L5a
            r6[r0] = r2     // Catch: java.lang.Throwable -> L5a
            r0 = 3
            r6[r0] = r1     // Catch: java.lang.Throwable -> L5a
            java.lang.Object r0 = r4.invoke(r5, r6)     // Catch: java.lang.Throwable -> L5a
            java.lang.Integer r0 = (java.lang.Integer) r0     // Catch: java.lang.Throwable -> L5a
            r0.intValue()     // Catch: java.lang.Throwable -> L5a
            goto L5f
        L5a:
            android.app.job.JobScheduler r7 = r7.f2717a
            r7.schedule(r8)
        L5f:
            return
        L60:
            r2.schedule(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: n1.a5.a(android.content.Context, android.app.job.JobInfo):void");
    }
}
