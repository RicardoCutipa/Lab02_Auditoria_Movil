package o;

import android.app.Notification;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.widget.RemoteViews;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.notification.TaskReceiver;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.rpc.DownloadConstants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.TimeUnit;
import rx.subjects.PublishSubject;
/* loaded from: classes4.dex */
public class ny7 {
    public static int i = -1;
    public static final Set j = new HashSet();
    public static final Comparator k = new Comparator() { // from class: o.cy7
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            int L;
            L = ny7.L((TaskInfo) obj, (TaskInfo) obj2);
            return L;
        }
    };
    public final Context a;
    public final uu7 b;
    public final PublishSubject c = PublishSubject.W0();
    public Map d = new mt();
    public Map e = new mt();
    public g[] f = new g[4];
    public gb5 g;
    public final TaskMessageCenter.d h;

    /* loaded from: classes4.dex */
    public class a extends TaskMessageCenter.d {
        public a() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                ny7.this.U(((Long) it2.next()).longValue());
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
            ny7.this.U(j);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
            k(taskInfo, true);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            boolean z;
            TaskInfo.TaskStatus taskStatus = taskInfo.i;
            if (taskStatus != TaskInfo.TaskStatus.PENDING && taskStatus != TaskInfo.TaskStatus.RUNNING) {
                z = false;
            } else {
                z = true;
            }
            k(taskInfo, z);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
            k(taskInfo, taskInfo.x);
        }

        public final void k(TaskInfo taskInfo, boolean z) {
            TaskInfo.TaskStatus taskStatus;
            ProductionEnv.debugLog("TaskNotificationManager", "update task: " + taskInfo.k + ", status: " + taskInfo.i + ", id: " + taskInfo.a + ", visible: " + taskInfo.x);
            if (taskInfo.o0) {
                return;
            }
            if (taskInfo.x && (taskStatus = taskInfo.i) != TaskInfo.TaskStatus.DELETED && taskInfo.t && taskStatus != TaskInfo.TaskStatus.PAUSED) {
                ny7.this.d.put(Long.valueOf(taskInfo.a), taskInfo);
                if (!z) {
                    ny7.this.Q(new ArrayList(ny7.this.d.values()));
                    return;
                } else {
                    ny7.this.c.onNext(Long.valueOf(taskInfo.a));
                    return;
                }
            }
            ny7.this.U(taskInfo.a);
        }
    }

    /* loaded from: classes4.dex */
    public class b extends ub7 {
        public final /* synthetic */ RemoteViews d;
        public final /* synthetic */ int e;

        public b(RemoteViews remoteViews, int i) {
            this.d = remoteViews;
            this.e = i;
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Bitmap bitmap, d88 d88Var) {
            StringBuilder sb = new StringBuilder();
            sb.append("singleIcon bitmap");
            sb.append("bitmap=");
            sb.append(bitmap);
            sb.append("Recycled=");
            sb.append(bitmap.isRecycled());
            try {
                bitmap.getAllocationByteCount();
            } catch (LinkageError unused) {
            }
            if (bitmap.isRecycled()) {
                this.d.setImageViewResource(R.id.icon, this.e);
            } else {
                this.d.setImageViewBitmap(R.id.icon, bitmap);
            }
        }

        @Override // o.j70, o.ax7
        public void s(Drawable drawable) {
            super.s(drawable);
            this.d.setImageViewResource(R.id.icon, this.e);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(List list) {
            Bitmap bitmap;
            Bitmap bitmap2;
            Bitmap bitmap3;
            if (list != null && list.size() >= 2) {
                Bitmap bitmap4 = (Bitmap) list.get(0);
                Bitmap bitmap5 = (Bitmap) list.get(1);
                if (bitmap4 != null && bitmap5 != null) {
                    if (list.size() == 3) {
                        bitmap = (Bitmap) list.get(2);
                    } else {
                        bitmap = null;
                    }
                    if (bitmap == null) {
                        bitmap2 = bitmap5;
                        bitmap3 = null;
                    } else {
                        bitmap2 = bitmap;
                        bitmap3 = bitmap5;
                    }
                    ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).O0().a(this.a, l65.c(bitmap4, bitmap3, bitmap2, bitmap4.getWidth(), bitmap4.getHeight(), ny7.n()));
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements pu2 {
        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(String str) {
            Bitmap bitmap;
            gn6.g("TaskNotification");
            try {
                bitmap = (Bitmap) com.bumptech.glide.a.v(PhoenixApplication.y()).c().Q0(str).W0(128, 128).get();
            } catch (Exception e) {
                e.printStackTrace();
                bitmap = null;
            }
            return rx.c.O(bitmap);
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class e {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            a = iArr;
            try {
                iArr[TaskInfo.TaskStatus.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskStatus.FINISH.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class f {
        public long a;
        public String c;
        public String e;
        public long f;
        public long g;
        public long h;
        public String i;
        public int j;
        public long k;
        public int b = 0;
        public String d = null;
    }

    /* loaded from: classes4.dex */
    public static class g {
        public List a;
        public int b;
        public long c = System.currentTimeMillis();

        public g(int i) {
            this.b = ny7.B(i);
        }
    }

    public ny7(Context context) {
        a aVar = new a();
        this.h = aVar;
        this.a = context;
        wc6 wc6Var = new wc6(context);
        this.b = wc6Var;
        this.g = new hb5(context, wc6Var);
        W();
        PhoenixApplication.J().x(aVar);
    }

    public static int B(int i2) {
        return (i2 + 1) << 8;
    }

    public static boolean C(Collection collection) {
        if (collection != null && !collection.isEmpty()) {
            return false;
        }
        return true;
    }

    public static /* synthetic */ Boolean E(TaskInfo taskInfo) {
        boolean z;
        if (taskInfo != null && taskInfo.x) {
            z = true;
        } else {
            z = false;
        }
        return Boolean.valueOf(z);
    }

    public static /* synthetic */ void F(TaskInfo taskInfo) {
        ProductionEnv.debugLog("TaskNotificationManager", "cancel illegal status task notification");
        TaskInfoDBUtils.n(taskInfo.a, true);
    }

    public static /* synthetic */ void K(Throwable th) {
        ProductionEnv.errorLog("TaskNotificationManager", "Failed to update notifications: " + th);
        ProductionEnv.throwExceptForDebugging("UpdateTaskNotificationFailedException", th);
    }

    public static /* synthetic */ int L(TaskInfo taskInfo, TaskInfo taskInfo2) {
        boolean z = taskInfo instanceof com.snaptube.taskManager.datasets.a;
        if (z && !(taskInfo2 instanceof com.snaptube.taskManager.datasets.a)) {
            return -1;
        }
        if ((taskInfo2 instanceof com.snaptube.taskManager.datasets.a) && !z) {
            return 1;
        }
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        if (taskStatus != taskInfo2.i) {
            return taskStatus.ordinal() - taskInfo2.i.ordinal();
        }
        return (int) (taskInfo2.m - taskInfo.m);
    }

    public static void M(RemoteViews remoteViews, List list, int i2) {
        if (list != null && !list.isEmpty() && list.size() >= 2) {
            String valueOf = String.valueOf(list.toString().hashCode());
            Bitmap b2 = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).O0().b(valueOf);
            if (b2 != null && !b2.isRecycled()) {
                remoteViews.setImageViewBitmap(R.id.icon, b2);
                j.remove(valueOf);
                return;
            }
            remoteViews.setImageViewResource(R.id.icon, i2);
            Set set = j;
            if (set.contains(valueOf)) {
                return;
            }
            set.add(valueOf);
            rx.c.I(list).x0(pu6.d()).F(new d()).b(list.size()).s0(new c(valueOf), new w3() { // from class: o.dy7
                @Override // o.w3
                public final void call(Object obj) {
                    ProductionEnv.logException("LruCacheException", (Throwable) obj);
                }
            });
            return;
        }
        throw new IllegalArgumentException("invalid url array, input 2 urls at least");
    }

    public static void N(String str, RemoteViews remoteViews, int i2) {
        com.bumptech.glide.a.v(PhoenixApplication.y()).c().Q0(str).a((xi6) ((xi6) xi6.C0(i2).c()).d0(128, 128)).E0(new b(remoteViews, i2));
    }

    public static int P(int i2) {
        return (i2 >> 8) - 1;
    }

    public static void V(List list, RemoteViews remoteViews, int i2) {
        String str;
        String str2;
        if (list != null && !list.isEmpty()) {
            String str3 = ((TaskInfo) list.get(0)).l;
            String str4 = null;
            if (list.size() >= 2) {
                str = ((TaskInfo) list.get(1)).l;
            } else {
                str = null;
            }
            if (list.size() >= 3) {
                str2 = ((TaskInfo) list.get(2)).l;
            } else {
                str2 = null;
            }
            if (!TextUtils.isEmpty(str3) && str3.startsWith("http")) {
                if (TextUtils.isEmpty(str) || !str.startsWith("http")) {
                    str = null;
                }
                if (TextUtils.isEmpty(str)) {
                    N(str3, remoteViews, i2);
                    return;
                }
                if (!TextUtils.isEmpty(str2) && str2.startsWith("http")) {
                    str4 = str2;
                }
                ArrayList arrayList = new ArrayList(3);
                arrayList.add(str3);
                arrayList.add(str);
                if (!TextUtils.isEmpty(str4)) {
                    arrayList.add(str4);
                }
                M(remoteViews, arrayList, i2);
                return;
            }
            remoteViews.setImageViewResource(R.id.icon, i2);
        }
    }

    public static /* bridge */ /* synthetic */ int n() {
        return y();
    }

    public static Intent s(int i2) {
        Intent intent = new Intent(PhoenixApplication.y(), TaskReceiver.class);
        intent.setAction("phoenix.intent.action.DOWNLOAD_HIDE");
        intent.putExtra("extra.notification_id", i2);
        return intent;
    }

    public static Intent t(long j2) {
        return v("phoenix.intent.action.DOWNLOAD_LIST", j2);
    }

    public static Intent u(long j2) {
        return v("phoenix.intent.action.DOWNLOAD_OPEN", j2);
    }

    public static Intent v(String str, long j2) {
        Intent intent = new Intent(PhoenixApplication.y(), TaskReceiver.class);
        intent.setAction(str);
        intent.setData(ContentUris.withAppendedId(DownloadConstants.a.a, j2));
        return intent;
    }

    public static int y() {
        if (i == -1) {
            i = GlobalConfig.getAppContext().getResources().getColor(R.color.card_tag_bg_color);
        }
        return i;
    }

    public final void A(ArrayList arrayList) {
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        ArrayList arrayList4 = new ArrayList();
        ArrayList arrayList5 = new ArrayList();
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            TaskInfo taskInfo = (TaskInfo) it2.next();
            if (!taskInfo.x || taskInfo.i == TaskInfo.TaskStatus.DELETED) {
                this.d.remove(Long.valueOf(taskInfo.a));
            }
            int i2 = e.a[taskInfo.i.ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    if (i2 != 3) {
                        if (i2 == 4) {
                            arrayList5.add(taskInfo);
                        }
                    } else {
                        arrayList3.add(taskInfo);
                    }
                } else {
                    arrayList4.add(taskInfo);
                }
            } else {
                arrayList2.add(taskInfo);
            }
        }
        R(0, arrayList2);
        R(1, arrayList3);
        R(2, arrayList4);
        R(3, arrayList5);
    }

    public final /* synthetic */ void G(TaskInfo taskInfo) {
        this.g.g(taskInfo);
    }

    public final /* synthetic */ ArrayList J(Long l) {
        return new ArrayList(this.d.values());
    }

    public final void O(TaskInfo taskInfo) {
        if (taskInfo == null) {
            return;
        }
        taskInfo.i = TaskInfo.TaskStatus.DELETED;
        this.d.put(Long.valueOf(taskInfo.a), taskInfo);
    }

    public final void Q(ArrayList arrayList) {
        if (Y()) {
            A(arrayList);
        } else {
            z(arrayList);
        }
    }

    public final void R(int i2, List list) {
        g gVar = this.f[i2];
        if (i2 != 0 && q(gVar, list) == 0) {
            return;
        }
        if (C(list)) {
            if (gVar != null) {
                this.b.a(gVar.b);
                this.f[i2] = null;
                return;
            }
            return;
        }
        if (gVar == null) {
            gVar = new g(i2);
            this.f[i2] = gVar;
        }
        gVar.a = list;
        if (i2 != 0 && i2 != 1) {
            this.g.f(gVar);
        } else {
            this.g.i(gVar);
        }
    }

    public void S(List list) {
        if (list != null && !list.isEmpty()) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                O((TaskInfo) this.d.get(Long.valueOf(((TaskInfo) it2.next()).a)));
            }
            this.c.onNext(0L);
        }
    }

    public void T(int i2) {
        int P = P(i2);
        if (P >= 0) {
            g[] gVarArr = this.f;
            if (P < gVarArr.length) {
                g gVar = gVarArr[P];
                if (gVar == null) {
                    return;
                }
                gVarArr[P] = null;
                List<TaskInfo> list = gVar.a;
                if (list == null) {
                    return;
                }
                for (TaskInfo taskInfo : list) {
                    O(taskInfo);
                }
                this.c.onNext(0L);
                return;
            }
        }
        ProductionEnv.errorLog("TaskNotificationManager", "invalid notificationId: " + i2);
    }

    public void U(long j2) {
        if (this.d.isEmpty()) {
            this.c.onNext(Long.valueOf(j2));
            return;
        }
        TaskInfo taskInfo = (TaskInfo) this.d.get(Long.valueOf(j2));
        if (taskInfo == null) {
            return;
        }
        ProductionEnv.debugLog("TaskNotificationManager", "remove task: " + taskInfo.k + ", status: " + taskInfo.i + ", id: " + taskInfo.a);
        O(taskInfo);
        this.c.onNext(Long.valueOf(j2));
    }

    public final void W() {
        this.c.H0(500L, TimeUnit.MILLISECONDS, yh.c()).S(new pu2() { // from class: o.ey7
            @Override // o.pu2
            public final Object call(Object obj) {
                ArrayList J;
                J = ny7.this.J((Long) obj);
                return J;
            }
        }).s0(new w3() { // from class: o.fy7
            @Override // o.w3
            public final void call(Object obj) {
                ny7.this.Q((ArrayList) obj);
            }
        }, new w3() { // from class: o.gy7
            @Override // o.w3
            public final void call(Object obj) {
                ny7.K((Throwable) obj);
            }
        });
    }

    public final boolean X(TaskInfo taskInfo, TaskInfo taskInfo2) {
        TaskInfo.TaskStatus taskStatus;
        if (taskInfo2.a != taskInfo.a || (taskStatus = taskInfo2.i) != taskInfo.i || taskStatus == TaskInfo.TaskStatus.DELETED) {
            return true;
        }
        if (taskStatus == TaskInfo.TaskStatus.FINISH || taskStatus == TaskInfo.TaskStatus.ERROR) {
            return false;
        }
        if (taskInfo2.e != taskInfo.e || taskInfo2.d != taskInfo.d || !TextUtils.equals(taskInfo2.j, taskInfo.j) || !TextUtils.equals(taskInfo2.k, taskInfo.k) || !TextUtils.equals(taskInfo2.l, taskInfo.l) || taskInfo2.G != taskInfo.G) {
            return true;
        }
        return false;
    }

    public final boolean Y() {
        return false;
    }

    public final void o() {
        int i2 = 0;
        for (TaskInfo taskInfo : this.d.values()) {
            TaskInfo.TaskStatus taskStatus = taskInfo.i;
            if (taskStatus == TaskInfo.TaskStatus.RUNNING || taskStatus == TaskInfo.TaskStatus.PAUSED || taskStatus == TaskInfo.TaskStatus.ERROR || taskStatus == TaskInfo.TaskStatus.FINISH) {
                i2++;
            }
        }
        if (i2 <= 10) {
            return;
        }
        int i3 = i2 - 10;
        ArrayList arrayList = new ArrayList(i3);
        while (i3 > 0) {
            TaskInfo x = x();
            if (x == null) {
                break;
            }
            arrayList.add(x);
            this.d.remove(Long.valueOf(x.a));
            i3--;
        }
        this.g.c(arrayList);
    }

    public void p() {
        if (!ac5.i()) {
            return;
        }
        rx.c.K(new Callable() { // from class: o.hy7
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return TaskInfoDBUtils.E0();
            }
        }).G(new pu2() { // from class: o.iy7
            @Override // o.pu2
            public final Object call(Object obj) {
                Iterable D;
                D = ny7.D((List) obj);
                return D;
            }
        }).C(new pu2() { // from class: o.jy7
            @Override // o.pu2
            public final Object call(Object obj) {
                Boolean E;
                E = ny7.E((TaskInfo) obj);
                return E;
            }
        }).w(new w3() { // from class: o.ky7
            @Override // o.w3
            public final void call(Object obj) {
                ny7.F((TaskInfo) obj);
            }
        }).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.ly7
            @Override // o.w3
            public final void call(Object obj) {
                ny7.this.G((TaskInfo) obj);
            }
        }, new w3() { // from class: o.my7
            @Override // o.w3
            public final void call(Object obj) {
                ProductionEnv.throwExceptForDebugging("NotificationException", (Throwable) obj);
            }
        });
    }

    public final int q(g gVar, List list) {
        if (gVar != null && !C(gVar.a)) {
            if (C(list)) {
                return -1;
            }
            int size = gVar.a.size();
            int size2 = list.size();
            if (size != size2) {
                return size - size2;
            }
            for (int i2 = 0; i2 < size; i2++) {
                if (((TaskInfo) gVar.a.get(i2)).a != ((TaskInfo) list.get(i2)).a) {
                    return 1;
                }
            }
            return 0;
        }
        return !C(list) ? 1 : 0;
    }

    public Notification r() {
        return this.g.b();
    }

    public final void w(List list, Collection collection) {
        Iterator it2 = collection.iterator();
        TaskInfo taskInfo = null;
        TaskInfo taskInfo2 = null;
        while (it2.hasNext()) {
            TaskInfo taskInfo3 = (TaskInfo) it2.next();
            if (taskInfo != null) {
                if (taskInfo2 == null) {
                    if (k.compare(taskInfo3, taskInfo) < 0) {
                        taskInfo2 = taskInfo;
                    } else {
                        taskInfo2 = taskInfo3;
                    }
                } else {
                    Comparator comparator = k;
                    if (comparator.compare(taskInfo3, taskInfo2) < 0) {
                        if (comparator.compare(taskInfo3, taskInfo) < 0) {
                            taskInfo2 = taskInfo;
                        } else {
                            taskInfo2 = taskInfo3;
                        }
                    }
                }
            }
            taskInfo = taskInfo3;
        }
        if (taskInfo != null) {
            list.add(taskInfo);
            if (taskInfo2 != null) {
                list.add(taskInfo2);
            }
        }
    }

    public final TaskInfo x() {
        ArrayList arrayList = new ArrayList(this.d.values());
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            TaskInfo taskInfo = (TaskInfo) arrayList.get(i2);
            TaskInfo.TaskStatus taskStatus = taskInfo.i;
            if (taskStatus == TaskInfo.TaskStatus.PAUSED || taskStatus == TaskInfo.TaskStatus.FINISH || taskStatus == TaskInfo.TaskStatus.ERROR) {
                return taskInfo;
            }
        }
        return null;
    }

    public final void z(ArrayList arrayList) {
        TaskInfo.TaskStatus taskStatus;
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            TaskInfo taskInfo = (TaskInfo) it2.next();
            TaskInfo taskInfo2 = (TaskInfo) this.e.get(Long.valueOf(taskInfo.a));
            if (taskInfo2 != null && !X(taskInfo2, taskInfo)) {
                it2.remove();
            }
        }
        Iterator it3 = arrayList.iterator();
        while (it3.hasNext()) {
            TaskInfo taskInfo3 = (TaskInfo) it3.next();
            if (!taskInfo3.x || (taskStatus = taskInfo3.i) == TaskInfo.TaskStatus.DELETED || taskStatus == TaskInfo.TaskStatus.PAUSED) {
                this.d.remove(Long.valueOf(taskInfo3.a));
            }
            if (taskInfo3.i.isFinishedStatus()) {
                if (taskInfo3.b == TaskInfo.TaskType.TASK_APK) {
                    this.g.h(taskInfo3);
                } else {
                    this.g.d(taskInfo3);
                }
                this.d.remove(Long.valueOf(taskInfo3.a));
            }
            it3.remove();
        }
        o();
        Iterator it4 = this.d.values().iterator();
        while (it4.hasNext()) {
            if (((TaskInfo) it4.next()).i.isFinishedStatus()) {
                it4.remove();
            }
        }
        ArrayList arrayList2 = new ArrayList();
        if (this.d.size() == 0) {
            this.g.a(1111);
            cv1.a.a(false);
        } else {
            w(arrayList2, this.d.values());
            this.g.e(arrayList2, this.d.size());
        }
        this.e.clear();
        this.e.putAll(this.d);
    }

    public static /* synthetic */ Iterable D(List list) {
        return list;
    }
}
