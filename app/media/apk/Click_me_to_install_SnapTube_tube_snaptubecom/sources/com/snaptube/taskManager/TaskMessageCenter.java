package com.snaptube.taskManager;

import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.base.utils.RxBus;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import o.fy8;
/* loaded from: classes4.dex */
public class TaskMessageCenter {
    public final fy8 a = new fy8();
    public final Handler b = new Handler(Looper.getMainLooper());

    /* loaded from: classes4.dex */
    public enum NotificationType {
        STATUS_CHANGED,
        PROGRESS_CHANGED,
        VISIBILITY_CHANGED,
        UNREAD_FLAG_CHANGED
    }

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ Uri a;

        public a(Uri uri) {
            this.a = uri;
        }

        @Override // java.lang.Runnable
        public void run() {
            Pair X = TaskInfoDBUtils.X(this.a);
            if (X != null) {
                if (X.second == TaskInfo.TaskStatus.DELETED) {
                    TaskMessageCenter.this.o((List) X.first);
                    return;
                } else {
                    TaskMessageCenter.this.w((List) X.first, NotificationType.STATUS_CHANGED);
                    return;
                }
            }
            Pair Y = TaskInfoDBUtils.Y(this.a);
            if (Y != null) {
                TaskMessageCenter.this.v(((Long) Y.first).longValue(), NotificationType.PROGRESS_CHANGED);
                return;
            }
            Pair a0 = TaskInfoDBUtils.a0(this.a);
            if (a0 != null) {
                TaskMessageCenter.this.v(((Long) a0.first).longValue(), NotificationType.VISIBILITY_CHANGED);
                return;
            }
            Pair Z = TaskInfoDBUtils.Z(this.a);
            if (Z != null) {
                TaskMessageCenter.this.u((String) Z.first, NotificationType.UNREAD_FLAG_CHANGED);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[NotificationType.values().length];
            a = iArr;
            try {
                iArr[NotificationType.STATUS_CHANGED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[NotificationType.PROGRESS_CHANGED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[NotificationType.VISIBILITY_CHANGED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[NotificationType.UNREAD_FLAG_CHANGED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends d {
        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
        }
    }

    /* loaded from: classes4.dex */
    public static abstract class d {
        public Handler a;

        /* loaded from: classes4.dex */
        public class a implements Runnable {
            public final /* synthetic */ TaskInfo a;

            public a(TaskInfo taskInfo) {
                this.a = taskInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.h(this.a);
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Runnable {
            public final /* synthetic */ TaskInfo a;

            public b(TaskInfo taskInfo) {
                this.a = taskInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.i(this.a);
            }
        }

        /* loaded from: classes4.dex */
        public class c implements Runnable {
            public final /* synthetic */ List a;

            public c(List list) {
                this.a = list;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.f(this.a);
            }
        }

        /* renamed from: com.snaptube.taskManager.TaskMessageCenter$d$d  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0456d implements Runnable {
            public final /* synthetic */ TaskInfo a;

            public RunnableC0456d(TaskInfo taskInfo) {
                this.a = taskInfo;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.j(this.a);
            }
        }

        /* loaded from: classes4.dex */
        public class e implements Runnable {
            public final /* synthetic */ long a;

            public e(long j) {
                this.a = j;
            }

            @Override // java.lang.Runnable
            public void run() {
                d.this.g(this.a);
            }
        }

        public d() {
        }

        public void a(TaskInfo taskInfo) {
            Handler handler = this.a;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new b(taskInfo));
        }

        public void b(List list) {
            Handler handler = this.a;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new c(list));
        }

        public void c(long j) {
            Handler handler = this.a;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new e(j));
        }

        public void d(TaskInfo taskInfo) {
            Handler handler = this.a;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new a(taskInfo));
        }

        public void e(TaskInfo taskInfo) {
            Handler handler = this.a;
            if (handler == null) {
                handler = new Handler(Looper.getMainLooper());
            }
            handler.post(new RunnableC0456d(taskInfo));
        }

        public abstract void f(List list);

        public abstract void g(long j);

        public abstract void h(TaskInfo taskInfo);

        public abstract void i(TaskInfo taskInfo);

        public abstract void j(TaskInfo taskInfo);

        public d(Handler handler) {
            this.a = handler;
        }
    }

    public final List i() {
        LinkedList linkedList = new LinkedList();
        synchronized (this) {
            try {
                fy8.b b2 = this.a.b();
                while (true) {
                    d dVar = (d) b2.next();
                    if (dVar != null) {
                        linkedList.add(dVar);
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return linkedList;
    }

    public final void j(TaskInfo taskInfo, NotificationType notificationType) {
        if (taskInfo == null) {
            return;
        }
        int i = b.a[notificationType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i == 4 && !taskInfo.t) {
                        p(taskInfo.a);
                        return;
                    }
                    return;
                }
                s(taskInfo);
                return;
            }
            q(taskInfo);
            return;
        }
        r(taskInfo);
    }

    public final /* synthetic */ void k(List list) {
        for (d dVar : i()) {
            dVar.b(list);
        }
    }

    public final /* synthetic */ void l(String str, NotificationType notificationType) {
        j(TaskInfoDBUtils.v0(str), notificationType);
    }

    public final /* synthetic */ void m(long j, NotificationType notificationType) {
        j(TaskInfoDBUtils.x0(j), notificationType);
    }

    public final /* synthetic */ void n(List list, NotificationType notificationType) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            j(TaskInfoDBUtils.x0(((Long) it2.next()).longValue()), notificationType);
        }
    }

    public final void o(final List list) {
        TaskInfoDBUtils.A().execute(new Runnable() { // from class: o.zx7
            @Override // java.lang.Runnable
            public final void run() {
                TaskMessageCenter.this.k(list);
            }
        });
    }

    public final void p(long j) {
        for (d dVar : i()) {
            dVar.c(j);
        }
    }

    public final void q(TaskInfo taskInfo) {
        for (d dVar : i()) {
            dVar.d(taskInfo);
        }
    }

    public final void r(TaskInfo taskInfo) {
        for (d dVar : i()) {
            dVar.a(taskInfo);
        }
    }

    public final void s(TaskInfo taskInfo) {
        for (d dVar : i()) {
            dVar.e(taskInfo);
        }
        RxBus.d().i(new RxBus.d((int) Sdk.SDKError.Reason.AD_NO_FILL_VALUE, taskInfo));
    }

    public void t(Uri uri) {
        this.b.post(new a(uri));
    }

    public final void u(final String str, final NotificationType notificationType) {
        TaskInfoDBUtils.A().execute(new Runnable() { // from class: com.snaptube.taskManager.c
            @Override // java.lang.Runnable
            public final void run() {
                TaskMessageCenter.this.l(str, notificationType);
            }
        });
    }

    public final void v(final long j, final NotificationType notificationType) {
        TaskInfoDBUtils.A().execute(new Runnable() { // from class: com.snaptube.taskManager.a
            @Override // java.lang.Runnable
            public final void run() {
                TaskMessageCenter.this.m(j, notificationType);
            }
        });
    }

    public final void w(final List list, final NotificationType notificationType) {
        TaskInfoDBUtils.A().execute(new Runnable() { // from class: com.snaptube.taskManager.b
            @Override // java.lang.Runnable
            public final void run() {
                TaskMessageCenter.this.n(list, notificationType);
            }
        });
    }

    public void x(d dVar) {
        synchronized (this) {
            this.a.c(dVar);
        }
    }

    public void y(d dVar) {
        synchronized (this) {
            this.a.d(dVar);
        }
    }
}
