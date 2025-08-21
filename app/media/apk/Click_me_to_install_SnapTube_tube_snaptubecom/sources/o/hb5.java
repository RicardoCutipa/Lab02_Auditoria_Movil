package o;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Build;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.style.ForegroundColorSpan;
import android.widget.RemoteViews;
import androidx.core.app.NotificationCompat;
import androidx.core.content.ContextCompat;
import com.phoenix.download.DownloadInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.BroadcastDeliverActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.mything.MyThingItem;
import com.snaptube.premium.notification.STNotification;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.notification.NotificationImageLoader;
import com.snaptube.taskManager.notification.TaskReceiver;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import o.ny7;
/* loaded from: classes4.dex */
public class hb5 implements gb5 {
    public final Context a;
    public final uu7 b;
    public final NotificationImageLoader c;
    public Notification d = null;

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ List a;
        public final /* synthetic */ int b;

        public a(List list, int i) {
            this.a = list;
            this.b = i;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (!ac5.h()) {
                return;
            }
            Notification p = hb5.this.p(this.a, this.b);
            hb5.this.d = p;
            if (p != null) {
                hb5.this.b.b(1111, p);
                cv1.a.a(true);
            }
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            a = iArr;
            try {
                iArr[TaskInfo.TaskStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskInfo.TaskStatus.WARNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskStatus.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskStatus.PAUSED.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TaskInfo.TaskStatus.FINISH.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
        }
    }

    public hb5(Context context, uu7 uu7Var) {
        this.a = context;
        this.b = uu7Var;
        this.c = new NotificationImageLoader(context);
    }

    public static String F(String str) {
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if (str.charAt(0) >= 'a' && str.charAt(0) <= 'z') {
            char[] charArray = str.toCharArray();
            charArray[0] = (char) (charArray[0] - ' ');
            return new String(charArray);
        }
        return str;
    }

    public final void A(TaskInfo taskInfo) {
        if (taskInfo != null && !taskInfo.G && !TextUtils.isEmpty(taskInfo.l)) {
            this.c.I(m(taskInfo), taskInfo.l);
        }
    }

    public final void B(RemoteViews remoteViews, int i, TaskInfo taskInfo) {
        Bitmap b2 = wx7.b(taskInfo);
        if (b2 != null) {
            remoteViews.setImageViewBitmap(i, b2);
        } else {
            remoteViews.setImageViewResource(i, wx7.d(taskInfo));
        }
    }

    public void C(NotificationCompat.e eVar) {
        if (!E()) {
            return;
        }
        eVar.w("group_key_download");
        eVar.G("b");
    }

    public final void D(RemoteViews remoteViews) {
        if (!ai.d() || vv7.c0()) {
            remoteViews.setViewPadding(R.id.two_container, jk1.b(this.a, 16), jk1.b(this.a, 8), jk1.b(this.a, 16), jk1.b(this.a, 8));
        }
    }

    public final boolean E() {
        return vv7.R();
    }

    public final void G(List list) {
        if (list != null && !list.isEmpty()) {
            A((TaskInfo) list.get(0));
            if (list.size() > 1) {
                A((TaskInfo) list.get(1));
            }
        }
    }

    @Override // o.gb5
    public void a(int i) {
        this.b.a(i);
    }

    @Override // o.gb5
    public Notification b() {
        Notification notification = this.d;
        if (notification != null) {
            return notification;
        }
        TaskInfo taskInfo = new TaskInfo(TaskInfo.TaskType.UNKNOWN);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(taskInfo);
        return p(arrayList, 0);
    }

    @Override // o.gb5
    public void c(List list) {
        if (list != null && list.size() != 0) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                g((TaskInfo) it2.next());
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // o.gb5
    public void d(TaskInfo taskInfo) {
        String str;
        String t;
        int i;
        Intent t2;
        int m = m(taskInfo);
        g(taskInfo);
        if (!ac5.i()) {
            return;
        }
        ProductionEnv.debugLog("NotificationPosterImpl", "postNotificationForFinishedTask task: " + taskInfo.k + ", status: " + taskInfo.i + ", id: " + taskInfo.a);
        if (taskInfo.i == TaskInfo.TaskStatus.DELETED) {
            return;
        }
        NotificationCompat.e builderWithIcon = STNotification.DOWNLOAD_AND_PLAY.builderWithIcon();
        String u = u(taskInfo);
        if (TextUtils.isEmpty(u)) {
            u = this.a.getString(R.string.download_download_unknown_title);
        }
        String str2 = u;
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        TaskInfo.TaskStatus taskStatus2 = TaskInfo.TaskStatus.ERROR;
        if (taskStatus == taskStatus2) {
            builderWithIcon.F(R.drawable.ic_notification_download_fail).k(ContextCompat.getColor(this.a, R.color.notification_download_fail));
            SpannableString spannableString = new SpannableString(this.a.getString(R.string.notification_title_download_fail));
            spannableString.setSpan(new ForegroundColorSpan(this.a.getResources().getColor(R.color.v5_accent_3_color)), 0, spannableString.length(), 33);
            str = "notification_download_fail";
            t = spannableString;
            i = R.drawable.ic_notification_download_fail;
        } else {
            builderWithIcon.F(R.drawable.ic_notification_download_success).k(ContextCompat.getColor(this.a, R.color.notification_download_success));
            str = "notification_download_ok";
            t = t(taskInfo);
            i = R.drawable.ic_notification_download_success;
        }
        if (taskInfo.i != taskStatus2) {
            t2 = ny7.u(taskInfo.a);
            t2.putExtra("extra.report_download_success", true);
        } else {
            t2 = ny7.t(taskInfo.a);
        }
        t2.putExtra("app_start_pos_new", str);
        Bundle bundle = new Bundle();
        xj7.d(bundle);
        builderWithIcon.h(true).C(true).E(true).n(BroadcastDeliverActivity.q0(this.a, t2, m, bundle)).t(o("phoenix.intent.action.ACTION_HIDE_OTHER_TASK", taskInfo));
        C(builderWithIcon);
        ArrayList arrayList = new ArrayList();
        if (ai.d() && !vv7.c0()) {
            RemoteViews v = v(taskInfo, m, str2, t.toString(), i);
            RemoteViews v2 = v(taskInfo, m, str2, t.toString(), i);
            builderWithIcon.r(v);
            builderWithIcon.q(v2);
            arrayList.add(new Pair(v, Integer.valueOf((int) R.id.first_icon)));
            arrayList.add(new Pair(v2, Integer.valueOf((int) R.id.first_icon)));
        } else {
            RemoteViews v3 = v(taskInfo, m, str2, t.toString(), i);
            builderWithIcon.m(v3);
            arrayList.add(new Pair(v3, Integer.valueOf((int) R.id.first_icon)));
        }
        if (taskInfo.G) {
            this.b.b(m, builderWithIcon.c());
        } else {
            this.c.y(this.b, builderWithIcon, m, arrayList, taskInfo);
        }
        TaskInfoDBUtils.n(taskInfo.a, true);
        es1.h("exposure_task_ok_notification", taskInfo.G);
    }

    @Override // o.gb5
    public void e(List list, int i) {
        o18.i(new a(list, i));
    }

    @Override // o.gb5
    public void f(ny7.g gVar) {
        List list = gVar.a;
        if (list != null && !list.isEmpty()) {
            if (!ac5.h()) {
                n(gVar.a);
            } else {
                y(gVar.b, gVar.a);
            }
        }
    }

    @Override // o.gb5
    public void g(TaskInfo taskInfo) {
        int m = m(taskInfo);
        this.b.a(m);
        this.c.n(m);
    }

    @Override // o.gb5
    public void h(TaskInfo taskInfo) {
        String str;
        int m = m(taskInfo);
        if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
            str = ((com.snaptube.taskManager.datasets.a) taskInfo).getPackageName();
            m = eu5.c(str, m);
        } else {
            str = null;
        }
        if (!ac5.i()) {
            this.b.a(m);
            return;
        }
        NotificationCompat.e t = STNotification.DOWNLOAD_AND_PLAY.builderWithIcon().w("group_key_download").D(0).s(1).M(1).h(true).N(taskInfo.m * 1000).C(true).t(o("phoenix.intent.action.ACTION_HIDE_APK_TASK", taskInfo));
        int i = b.a[taskInfo.i.ordinal()];
        if (i != 5) {
            if (i == 6) {
                PendingIntent o2 = o("phoenix.intent.action.ACTION_INSTALL_APK", taskInfo);
                t.F(R.drawable.ic_notification_download_success).k(ContextCompat.getColor(this.a, R.color.notification_download_success)).p(this.a.getString(R.string.apk_download_succeeded, F(taskInfo.k))).o(this.a.getString(R.string.apk_download_complete)).a(0, this.a.getString(R.string.install), o2).n(o2);
                eu5.a(str, t);
            }
        } else {
            PendingIntent o3 = o("phoenix.intent.action.ACTION_RESUME_TASK", taskInfo);
            t.F(R.drawable.ic_notification_download_fail).k(ContextCompat.getColor(this.a, R.color.notification_download_fail)).p(this.a.getString(R.string.apk_download_failed, F(taskInfo.k))).o(this.a.getString(R.string.click_to_retry).toLowerCase()).a(0, this.a.getString(R.string.Retry), o3).n(o3);
        }
        if (!TextUtils.isEmpty(taskInfo.l)) {
            this.c.D(m, taskInfo.l, t);
        }
        this.b.b(m, t.c());
        TaskInfoDBUtils.n(taskInfo.a, true);
    }

    @Override // o.gb5
    public void i(ny7.g gVar) {
        List list = gVar.a;
        if (list != null && !list.isEmpty()) {
            if (!ac5.h()) {
                n(gVar.a);
                return;
            }
            ny7.f l = l(gVar.a);
            l.k = gVar.c;
            z(gVar.b, l, gVar.a);
        }
    }

    public final ny7.f l(List list) {
        TaskInfo taskInfo = (TaskInfo) list.get(0);
        ny7.f fVar = new ny7.f();
        fVar.a = taskInfo.a;
        fVar.j = list.size();
        fVar.g = taskInfo.e;
        fVar.f = taskInfo.d;
        fVar.h = taskInfo.f;
        fVar.e = taskInfo.l;
        String str = taskInfo.k;
        if (TextUtils.isEmpty(str)) {
            str = this.a.getString(R.string.download_download_unknown_title);
        }
        fVar.c = str;
        fVar.b = taskInfo.c;
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        TaskInfo.TaskStatus taskStatus2 = TaskInfo.TaskStatus.RUNNING;
        if (taskStatus != taskStatus2) {
            if (taskStatus == TaskInfo.TaskStatus.PENDING) {
                fVar.d = this.a.getString(R.string.download_notification_download_pendding);
            } else {
                fVar.d = this.a.getString(R.string.paused);
            }
        } else {
            fVar.d = null;
        }
        if (taskInfo.i == taskStatus2) {
            fVar.i = taskInfo.j;
        }
        return fVar;
    }

    public final int m(TaskInfo taskInfo) {
        return String.valueOf((taskInfo.w.hashCode() << 32) | taskInfo.a).hashCode();
    }

    public final void n(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            g((TaskInfo) it2.next());
        }
    }

    public final PendingIntent o(String str, TaskInfo taskInfo) {
        Intent intent = new Intent(str);
        intent.setClass(this.a, TaskReceiver.class);
        intent.putExtra("extra.L.task_id", taskInfo.a);
        if ("phoenix.intent.action.ACTION_INSTALL_APK".equals(str) || "phoenix.intent.action.ACTION_RESUME_TASK".equals(str)) {
            intent.putExtra("app_start_pos_new", "notification_apk");
        }
        if (ai.d()) {
            return BroadcastDeliverActivity.o0(PhoenixApplication.y(), intent);
        }
        return yn5.f(this.a, m(taskInfo), intent, 134217728);
    }

    public Notification p(List list, int i) {
        TaskInfo.TaskStatus taskStatus = null;
        if (list == null || list.isEmpty()) {
            return null;
        }
        NotificationCompat.e builderWithIcon = STNotification.DOWNLOAD_AND_PLAY.builderWithIcon();
        Intent o2 = NavigationManager.o(this.a, MyThingItem.DOWNLOAD, "downloading_notification");
        TaskInfo taskInfo = (TaskInfo) list.get(0);
        if (taskInfo != null) {
            taskStatus = taskInfo.i;
        }
        o2.putExtra("extra.L.task_status", taskStatus);
        builderWithIcon.C(true).B(true).n(yn5.d(this.a, 0, o2, 134217728));
        builderWithIcon.N(System.currentTimeMillis());
        if (!ai.d()) {
            if (!vv7.c0() && Build.VERSION.SDK_INT > 27) {
                builderWithIcon.m(w(list, builderWithIcon, i));
            } else {
                builderWithIcon.m(x(list, builderWithIcon, i));
            }
        } else {
            RemoteViews w = w(list, builderWithIcon, i);
            builderWithIcon.r(w);
            builderWithIcon.q(w);
            builderWithIcon.v(1);
        }
        G(list);
        return builderWithIcon.c();
    }

    public final String q(double d, double d2) {
        if (d2 == 0.0d) {
            return "";
        }
        return e08.l((d / d2) * 100.0d);
    }

    public final String r(TaskInfo taskInfo) {
        if (taskInfo.v()) {
            return GlobalConfig.getAppContext().getString(R.string.converting_mp3_progress, Integer.valueOf(taskInfo.c));
        }
        return "";
    }

    public final int s(TaskInfo taskInfo) {
        if (taskInfo.A()) {
            if (taskInfo.v()) {
                return (int) ((taskInfo.c * 0.1d) + 90.0d);
            }
            if (taskInfo.i == TaskInfo.TaskStatus.RUNNING && taskInfo.e <= 0) {
                return 10;
            }
            return Math.min((int) ((taskInfo.c * 0.9d) + 10.0d), 90);
        } else if (taskInfo.i == TaskInfo.TaskStatus.RUNNING && taskInfo.e <= 0) {
            return 10;
        } else {
            return Math.min((int) ((taskInfo.c * 0.9d) + 10.0d), 100);
        }
    }

    public final String t(TaskInfo taskInfo) {
        String i = taskInfo.i();
        if (ws4.g(i)) {
            ws4.h(i);
            if (Config.a4() || taskInfo.G) {
                return this.a.getString(R.string.notification_downloaded_play);
            }
        }
        return this.a.getString(R.string.notification_title_download_success);
    }

    public final String u(TaskInfo taskInfo) {
        if (taskInfo.G) {
            return GlobalConfig.getAppContext().getString(R.string.vault_private_download_tittle);
        }
        return taskInfo.g();
    }

    public final RemoteViews v(TaskInfo taskInfo, int i, String str, String str2, int i2) {
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), (int) R.layout.notification_downloaded_layout);
        remoteViews.setTextViewText(R.id.first_title, str);
        remoteViews.setTextViewText(R.id.task_title, str2);
        remoteViews.setTextViewText(R.id.first_message, pd1.c("HH:mm"));
        if (taskInfo.G) {
            remoteViews.setImageViewResource(R.id.first_icon, R.drawable.ic_notification_private_large);
        } else {
            B(remoteViews, R.id.first_icon, taskInfo);
            if (this.c.o(taskInfo.l) != null) {
                remoteViews.setImageViewBitmap(R.id.first_icon, this.c.o(taskInfo.l));
            }
        }
        if (!ai.d()) {
            if (i2 > 0) {
                remoteViews.setViewVisibility(R.id.app_icon, 0);
                remoteViews.setImageViewResource(R.id.app_icon, i2);
            }
            D(remoteViews);
        } else {
            remoteViews.setViewVisibility(R.id.app_icon, 8);
            if (vv7.c0()) {
                D(remoteViews);
            }
        }
        return remoteViews;
    }

    public final RemoteViews w(List list, NotificationCompat.e eVar, int i) {
        String q;
        int i2 = 0;
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), (int) R.layout.notification_downling_layout_one_unfold);
        if (i > 0) {
            remoteViews.setTextViewText(R.id.task_count, this.a.getResources().getQuantityString(R.plurals.downloading_notification, i, Integer.valueOf(i)));
        } else {
            remoteViews.setTextViewText(R.id.task_count, this.a.getResources().getString(R.string.preparing_to_download));
        }
        TaskInfo taskInfo = (TaskInfo) list.get(0);
        if (taskInfo == null) {
            return null;
        }
        remoteViews.setTextViewText(R.id.first_title, u(taskInfo));
        if (!TextUtils.isEmpty(taskInfo.j) && taskInfo.i != TaskInfo.TaskStatus.PAUSED) {
            q = r(taskInfo);
            if (TextUtils.isEmpty(q)) {
                q = taskInfo.j;
            }
        } else if (taskInfo.i == TaskInfo.TaskStatus.PAUSED) {
            q = this.a.getResources().getString(R.string.paused);
        } else {
            q = q(taskInfo.e, taskInfo.d);
        }
        remoteViews.setTextViewText(R.id.first_message, q);
        remoteViews.setProgressBar(R.id.first_progress, 100, s(taskInfo), false);
        if (ai.d()) {
            i2 = 8;
        }
        remoteViews.setViewVisibility(R.id.app_icon, i2);
        D(remoteViews);
        return remoteViews;
    }

    public final RemoteViews x(List list, NotificationCompat.e eVar, int i) {
        String q;
        TaskInfo taskInfo = (TaskInfo) list.get(0);
        if (taskInfo == null) {
            return null;
        }
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), (int) R.layout.notification_downling_layout_fold);
        if (i > 0) {
            remoteViews.setTextViewText(R.id.task_count, this.a.getResources().getQuantityString(R.plurals.downloading_notification, i, Integer.valueOf(i)));
        } else {
            remoteViews.setTextViewText(R.id.task_count, this.a.getResources().getString(R.string.preparing_to_download));
        }
        remoteViews.setTextViewText(R.id.task_title, u(taskInfo));
        if (!TextUtils.isEmpty(taskInfo.j) && taskInfo.i != TaskInfo.TaskStatus.PAUSED) {
            q = r(taskInfo);
            if (TextUtils.isEmpty(q)) {
                q = taskInfo.j;
            }
        } else if (taskInfo.i == TaskInfo.TaskStatus.PAUSED) {
            q = this.a.getResources().getString(R.string.paused);
        } else {
            q = q(taskInfo.e, taskInfo.d);
        }
        remoteViews.setProgressBar(R.id.first_progress, 100, s(taskInfo), false);
        remoteViews.setTextViewText(R.id.first_message, q);
        D(remoteViews);
        return remoteViews;
    }

    public final void y(int i, List list) {
        String str;
        String string;
        String str2;
        String str3;
        Intent t;
        if (!ac5.i()) {
            this.b.a(i);
            return;
        }
        TaskInfo taskInfo = (TaskInfo) list.get(0);
        int size = list.size();
        NotificationCompat.e builderWithIcon = STNotification.DOWNLOAD_AND_PLAY.builderWithIcon();
        RemoteViews remoteViews = new RemoteViews(this.a.getPackageName(), (int) R.layout.download_notification_item);
        builderWithIcon.m(remoteViews);
        builderWithIcon.F(R.drawable.ic_notification_download_success).k(ContextCompat.getColor(this.a, R.color.notification_download_success));
        remoteViews.setViewVisibility(R.id.icon, 0);
        remoteViews.setViewVisibility(R.id.title, 0);
        remoteViews.setViewVisibility(R.id.brand, 0);
        remoteViews.setViewVisibility(R.id.status_text, 0);
        remoteViews.setViewVisibility(R.id.batch_size, 8);
        remoteViews.setViewVisibility(R.id.progress_bar, 8);
        remoteViews.setViewVisibility(R.id.speed, 8);
        remoteViews.setViewVisibility(R.id.size, 8);
        if (taskInfo.G) {
            str = GlobalConfig.getAppContext().getString(R.string.vault_private_download_tittle);
            remoteViews.setImageViewResource(R.id.icon, R.drawable.icon);
        } else {
            String str4 = taskInfo.k;
            ny7.V(list, remoteViews, R.drawable.icon);
            str = str4;
        }
        if (TextUtils.isEmpty(str)) {
            str = this.a.getString(R.string.download_download_unknown_title);
        }
        remoteViews.setTextViewText(R.id.title, str);
        remoteViews.setTextViewText(R.id.brand, this.a.getString(R.string.app_name));
        if (size > 1) {
            remoteViews.setViewVisibility(R.id.batch_size, 0);
            remoteViews.setTextViewText(R.id.batch_size, "+ " + (size - 1));
        } else {
            remoteViews.setViewVisibility(R.id.batch_size, 8);
        }
        if (taskInfo.i == TaskInfo.TaskStatus.ERROR) {
            string = this.a.getString(R.string.notification_download_failed);
            builderWithIcon.F(R.drawable.ic_notification_download_fail).k(ContextCompat.getColor(this.a, R.color.notification_download_fail));
            t = ny7.t(taskInfo.a);
            str3 = "notification_download_fail";
        } else {
            if (taskInfo.r == DownloadInfo.ContentType.APP) {
                string = this.a.getString(R.string.download_notification_app_download_complete);
                str2 = "notification_apk";
            } else {
                string = this.a.getString(R.string.download_notification_resource_download_complete);
                str2 = "notification_download_ok";
            }
            str3 = str2;
            if (taskInfo.G) {
                t = ny7.u(taskInfo.a);
            } else {
                t = ny7.t(taskInfo.a);
            }
        }
        t.putExtra("extra.L.task_status", taskInfo.i);
        t.putExtra("app_start_pos_new", str3);
        remoteViews.setTextViewText(R.id.status_text, string);
        builderWithIcon.n(BroadcastDeliverActivity.p0(this.a, t, i));
        builderWithIcon.t(yn5.f(this.a, i, ny7.s(i), 268435456));
        if (taskInfo.r != DownloadInfo.ContentType.APP) {
            builderWithIcon.h(true);
        }
        builderWithIcon.C(true);
        this.b.b(i, builderWithIcon.c());
    }

    public final void z(int i, ny7.f fVar, List list) {
        RemoteViews remoteViews;
        TaskInfo taskInfo;
        TaskInfo.TaskStatus taskStatus;
        if (!ac5.h()) {
            this.b.a(i);
            return;
        }
        NotificationCompat.e builderWithIcon = STNotification.DOWNLOAD_AND_PLAY.builderWithIcon();
        boolean h = t57.h();
        if (h) {
            remoteViews = new RemoteViews(this.a.getPackageName(), (int) R.layout.multi_thread_download_notification_item);
        } else {
            remoteViews = new RemoteViews(this.a.getPackageName(), (int) R.layout.download_notification_item);
        }
        builderWithIcon.m(remoteViews);
        remoteViews.setViewVisibility(R.id.icon, 0);
        remoteViews.setViewVisibility(R.id.title, 0);
        remoteViews.setViewVisibility(R.id.brand, 0);
        StringBuilder sb = null;
        if (list != null && !list.isEmpty()) {
            taskInfo = (TaskInfo) list.get(0);
        } else {
            taskInfo = null;
        }
        if (taskInfo != null) {
            TaskInfo.TaskStatus taskStatus2 = taskInfo.i;
            if (taskInfo.G) {
                StringBuilder sb2 = new StringBuilder(GlobalConfig.getAppContext().getString(R.string.vault_private_download_tittle));
                remoteViews.setImageViewResource(R.id.icon, R.drawable.icon);
                sb = sb2;
                taskStatus = taskStatus2;
            } else {
                StringBuilder sb3 = new StringBuilder(fVar.c);
                ny7.V(list, remoteViews, R.drawable.icon);
                taskStatus = taskStatus2;
                sb = sb3;
            }
        } else {
            taskStatus = null;
        }
        remoteViews.setTextViewText(R.id.title, sb);
        remoteViews.setTextViewText(R.id.brand, this.a.getString(R.string.app_name));
        builderWithIcon.B(true);
        if (TextUtils.isEmpty(fVar.d) && TextUtils.isEmpty(fVar.i)) {
            remoteViews.setViewVisibility(R.id.status_text, 8);
            remoteViews.setViewVisibility(R.id.speed, 0);
            remoteViews.setViewVisibility(R.id.size, 0);
            remoteViews.setTextViewText(R.id.speed, dd1.a(fVar.h));
            remoteViews.setTextViewText(R.id.size, e08.n(fVar.g, e08.s("0.00")) + "/" + e08.n(fVar.f, e08.s("0.0")));
            if (h) {
                remoteViews.setViewVisibility(R.id.progress_bar_group, 0);
                remoteViews.setProgressBar(R.id.progress_bar1, 100, fVar.b, false);
                remoteViews.setProgressBar(R.id.progress_bar2, 100, fVar.b, false);
                remoteViews.setProgressBar(R.id.progress_bar3, 100, fVar.b, false);
                remoteViews.setProgressBar(R.id.progress_bar4, 100, fVar.b, false);
            } else {
                remoteViews.setViewVisibility(R.id.progress_bar, 0);
                remoteViews.setProgressBar(R.id.progress_bar, 100, fVar.b, false);
            }
        } else {
            remoteViews.setViewVisibility(R.id.status_text, 0);
            remoteViews.setViewVisibility(R.id.speed, 8);
            remoteViews.setViewVisibility(R.id.size, 8);
            if (!TextUtils.isEmpty(fVar.i)) {
                remoteViews.setTextViewText(R.id.status_text, fVar.i);
            } else {
                remoteViews.setTextViewText(R.id.status_text, fVar.d);
            }
            if (h) {
                remoteViews.setViewVisibility(R.id.progress_bar_group, 8);
            } else {
                remoteViews.setViewVisibility(R.id.progress_bar, 8);
            }
        }
        builderWithIcon.N(fVar.k);
        if (fVar.j > 1) {
            remoteViews.setViewVisibility(R.id.batch_size, 0);
            remoteViews.setTextViewText(R.id.batch_size, "+ " + (fVar.j - 1));
        } else {
            remoteViews.setViewVisibility(R.id.batch_size, 8);
        }
        Intent t = ny7.t(fVar.a);
        t.putExtra("extra.L.task_status", taskStatus);
        builderWithIcon.n(yn5.f(this.a, i, t, 268435456));
        builderWithIcon.C(true);
        this.b.b(i, builderWithIcon.c());
    }
}
