package com.snaptube.taskManager.notification;

import android.content.BroadcastReceiver;
import android.content.ContentUris;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.text.TextUtils;
import com.snaptube.player_guide.IPlayerGuide;
import com.snaptube.player_guide.PlayerGuideAdPos;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.mything.MyThingItem;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.notification.TaskReceiver;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import java.util.concurrent.Callable;
import o.ai;
import o.az3;
import o.es1;
import o.gn6;
import o.ho3;
import o.lp4;
import o.m03;
import o.ny7;
import o.pu6;
import o.w3;
import o.yh;
import rx.c;
/* loaded from: classes4.dex */
public class TaskReceiver extends BroadcastReceiver {

    /* loaded from: classes4.dex */
    public class a implements Runnable {
        public final /* synthetic */ long a;
        public final /* synthetic */ Context b;

        public a(long j, Context context) {
            this.a = j;
            this.b = context;
        }

        @Override // java.lang.Runnable
        public void run() {
            TaskInfo x0 = TaskInfoDBUtils.x0(this.a);
            if (x0 != null) {
                TaskReceiver.this.n(this.b, this.a, x0.i);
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
                iArr[TaskInfo.TaskStatus.RUNNING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskInfo.TaskStatus.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskStatus.FINISH.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public static /* synthetic */ void j(long j, Context context, Intent intent) {
        TaskInfo x0 = TaskInfoDBUtils.x0(j);
        if (x0 == null) {
            return;
        }
        int d = lp4.d(x0.i());
        if (x0.G) {
            NavigationManager.C0(context, x0.i(), "notification", d);
        } else if (d == 2) {
            String i = x0.i();
            if (!TextUtils.isEmpty(i)) {
                IPlayerGuide b0 = m03.b0();
                PlayerGuideAdPos playerGuideAdPos = PlayerGuideAdPos.AD_POS_LOCAL_PLAY_AUDIO_GP;
                if (b0.b(playerGuideAdPos)) {
                    m03.b0().w(playerGuideAdPos, az3.a.k(playerGuideAdPos, i, 0L));
                }
            }
            NavigationManager.R(context, 3, (String) gn6.e(PhoenixApplication.B().C().Y(x0.i())), false, null, null, "download_ok_notification", null);
        } else {
            OpenMediaFileAction a2 = OpenMediaFileAction.a(x0.i(), x0.r.name(), OpenMediaFileAction.From.NOTIFICATION);
            a2.g = true;
            a2.execute();
        }
        if (intent.getBooleanExtra("extra.report_download_success", false)) {
            es1.h("click_task_ok_notification", x0.G);
        }
    }

    public static /* synthetic */ void l(Context context, TaskInfo taskInfo) {
        if (!ai.d()) {
            context.sendBroadcast(new Intent("android.intent.action.CLOSE_SYSTEM_DIALOGS"));
        }
        if (taskInfo instanceof com.snaptube.taskManager.datasets.a) {
            String i = taskInfo.i();
            com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
            ho3.i(i, aVar.U(), aVar, "manually_install");
            return;
        }
        ho3.g(taskInfo.i());
    }

    public final String f(TaskInfo.TaskStatus taskStatus) {
        if (taskStatus == null) {
            return "download_other_status_notification";
        }
        int i = b.a[taskStatus.ordinal()];
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return "download_other_status_notification";
                }
                return "download_error_notification";
            }
            return "download_finish_notification";
        }
        return "downloading_notification";
    }

    public final void g(Context context, Uri uri) {
        long parseId = ContentUris.parseId(uri);
        if (parseId == -1) {
            n(context, parseId, null);
        } else {
            TaskInfoDBUtils.A().execute(new a(parseId, context));
        }
    }

    public final void h(final Context context, Uri uri, ny7 ny7Var, final Intent intent) {
        if (uri == null) {
            return;
        }
        final long parseId = ContentUris.parseId(uri);
        TaskInfoDBUtils.A().execute(new Runnable() { // from class: o.xy7
            @Override // java.lang.Runnable
            public final void run() {
                TaskReceiver.j(parseId, context, intent);
            }
        });
        ny7Var.U(parseId);
    }

    public final void i(final Context context, Intent intent) {
        String action = intent.getAction();
        Uri data = intent.getData();
        if (action == null) {
            return;
        }
        ny7 K = PhoenixApplication.B().K();
        char c = 65535;
        switch (action.hashCode()) {
            case -2055077100:
                if (action.equals("phoenix.intent.action.ACTION_INSTALL_APK")) {
                    c = 0;
                    break;
                }
                break;
            case -1954223886:
                if (action.equals("phoenix.intent.action.ACTION_PAUSE_TASK")) {
                    c = 1;
                    break;
                }
                break;
            case -1446995450:
                if (action.equals("phoenix.intent.action.ACTION_CANCEL_TASK")) {
                    c = 2;
                    break;
                }
                break;
            case -1428766943:
                if (action.equals("phoenix.intent.action.ACTION_HIDE_APK_TASK")) {
                    c = 3;
                    break;
                }
                break;
            case -244312812:
                if (action.equals("phoenix.intent.action.DOWNLOAD_HIDE")) {
                    c = 4;
                    break;
                }
                break;
            case -244193168:
                if (action.equals("phoenix.intent.action.DOWNLOAD_LIST")) {
                    c = 5;
                    break;
                }
                break;
            case -244097508:
                if (action.equals("phoenix.intent.action.DOWNLOAD_OPEN")) {
                    c = 6;
                    break;
                }
                break;
            case -168137807:
                if (action.equals("phoenix.intent.action.DOWNLOAD_LIST_HIDE")) {
                    c = 7;
                    break;
                }
                break;
            case 45619251:
                if (action.equals("phoenix.intent.action.ACTION_RESUME_TASK")) {
                    c = '\b';
                    break;
                }
                break;
            case 1349388425:
                if (action.equals("phoenix.intent.action.DOWNLOAD_OPEN_SELF_UPGRADE_APK")) {
                    c = '\t';
                    break;
                }
                break;
            case 1685144685:
                if (action.equals("phoenix.intent.action.ACTION_HIDE_OTHER_TASK")) {
                    c = '\n';
                    break;
                }
                break;
        }
        switch (c) {
            case 0:
                final long longExtra = intent.getLongExtra("extra.L.task_id", -1L);
                if (longExtra > 0) {
                    c.K(new Callable() { // from class: o.uy7
                        @Override // java.util.concurrent.Callable
                        public final Object call() {
                            TaskInfo x0;
                            x0 = TaskInfoDBUtils.x0(longExtra);
                            return x0;
                        }
                    }).x0(pu6.d()).W(yh.c()).s0(new w3() { // from class: o.vy7
                        @Override // o.w3
                        public final void call(Object obj) {
                            TaskReceiver.l(context, (TaskInfo) obj);
                        }
                    }, new w3() { // from class: o.wy7
                        @Override // o.w3
                        public final void call(Object obj) {
                            ProductionEnv.printStacktrace((Throwable) obj);
                        }
                    });
                    return;
                }
                return;
            case 1:
                long longExtra2 = intent.getLongExtra("extra.L.task_id", -1L);
                if (longExtra2 > 0) {
                    TaskInfoDBUtils.t(longExtra2, TaskInfo.TaskStatus.PAUSED);
                    return;
                }
                return;
            case 2:
                long longExtra3 = intent.getLongExtra("extra.L.task_id", -1L);
                if (longExtra3 > 0) {
                    TaskInfoDBUtils.t(longExtra3, TaskInfo.TaskStatus.DELETED);
                    return;
                }
                return;
            case 3:
                long longExtra4 = intent.getLongExtra("extra.L.task_id", -1L);
                if (longExtra4 > 0) {
                    K.U(longExtra4);
                    return;
                }
                return;
            case 4:
                K.T(intent.getIntExtra("extra.notification_id", 0));
                return;
            case 5:
            case 7:
                g(context, data);
                return;
            case 6:
            case '\t':
                h(context, data, K, intent);
                return;
            case '\b':
                long longExtra5 = intent.getLongExtra("extra.L.task_id", -1L);
                if (longExtra5 > 0) {
                    TaskInfoDBUtils.t(longExtra5, TaskInfo.TaskStatus.PENDING);
                    return;
                }
                return;
            case '\n':
                K.U(intent.getLongExtra("extra.L.task_id", 0L));
                return;
            default:
                return;
        }
    }

    public final void n(Context context, long j, TaskInfo.TaskStatus taskStatus) {
        Intent o2 = NavigationManager.o(context, MyThingItem.DOWNLOAD, f(taskStatus));
        o2.putExtra("launch_from", "notification_download");
        if (j != -1) {
            o2.putExtra("extra.L.task_id", j);
        }
        if (taskStatus != null) {
            o2.putExtra("extra.L.task_status", taskStatus);
        }
        NavigationManager.q1(context, o2);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:48:0x0093, code lost:
        if (r2.equals("phoenix.intent.action.ACTION_PAUSE_TASK") == false) goto L10;
     */
    @Override // android.content.BroadcastReceiver
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onReceive(android.content.Context r6, android.content.Intent r7) {
        /*
            r5 = this;
            r0 = 1
            java.lang.String r1 = "phoenix.intent.action.DOWNLOAD_OPEN_SELF_UPGRADE_APK"
            java.lang.String r2 = r7.getAction()
            boolean r3 = android.text.TextUtils.isEmpty(r2)
            if (r3 == 0) goto Le
            return
        Le:
            boolean r3 = r1.equals(r2)
            if (r3 == 0) goto L19
            java.lang.String r3 = "notification"
            com.snaptube.premium.selfupgrade.CheckSelfUpgradeManager.S(r3, r0)
        L19:
            r2.hashCode()
            r3 = -1
            int r4 = r2.hashCode()
            switch(r4) {
                case -2055077100: goto L96;
                case -1954223886: goto L8d;
                case -1446995450: goto L82;
                case -1428766943: goto L77;
                case -244312812: goto L6c;
                case -244193168: goto L61;
                case -244097508: goto L56;
                case -168137807: goto L4b;
                case 45619251: goto L3f;
                case 1349388425: goto L34;
                case 1685144685: goto L27;
                default: goto L24;
            }
        L24:
            r0 = -1
            goto La0
        L27:
            java.lang.String r0 = "phoenix.intent.action.ACTION_HIDE_OTHER_TASK"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L30
            goto L24
        L30:
            r0 = 10
            goto La0
        L34:
            boolean r0 = r2.equals(r1)
            if (r0 != 0) goto L3b
            goto L24
        L3b:
            r0 = 9
            goto La0
        L3f:
            java.lang.String r0 = "phoenix.intent.action.ACTION_RESUME_TASK"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L48
            goto L24
        L48:
            r0 = 8
            goto La0
        L4b:
            java.lang.String r0 = "phoenix.intent.action.DOWNLOAD_LIST_HIDE"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L54
            goto L24
        L54:
            r0 = 7
            goto La0
        L56:
            java.lang.String r0 = "phoenix.intent.action.DOWNLOAD_OPEN"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L5f
            goto L24
        L5f:
            r0 = 6
            goto La0
        L61:
            java.lang.String r0 = "phoenix.intent.action.DOWNLOAD_LIST"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L6a
            goto L24
        L6a:
            r0 = 5
            goto La0
        L6c:
            java.lang.String r0 = "phoenix.intent.action.DOWNLOAD_HIDE"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L75
            goto L24
        L75:
            r0 = 4
            goto La0
        L77:
            java.lang.String r0 = "phoenix.intent.action.ACTION_HIDE_APK_TASK"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L80
            goto L24
        L80:
            r0 = 3
            goto La0
        L82:
            java.lang.String r0 = "phoenix.intent.action.ACTION_CANCEL_TASK"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L8b
            goto L24
        L8b:
            r0 = 2
            goto La0
        L8d:
            java.lang.String r1 = "phoenix.intent.action.ACTION_PAUSE_TASK"
            boolean r1 = r2.equals(r1)
            if (r1 != 0) goto La0
            goto L24
        L96:
            java.lang.String r0 = "phoenix.intent.action.ACTION_INSTALL_APK"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L9f
            goto L24
        L9f:
            r0 = 0
        La0:
            switch(r0) {
                case 0: goto La4;
                case 1: goto La4;
                case 2: goto La4;
                case 3: goto La4;
                case 4: goto La4;
                case 5: goto La4;
                case 6: goto La4;
                case 7: goto La4;
                case 8: goto La4;
                case 9: goto La4;
                case 10: goto La4;
                default: goto La3;
            }
        La3:
            goto La7
        La4:
            r5.i(r6, r7)
        La7:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.taskManager.notification.TaskReceiver.onReceive(android.content.Context, android.content.Intent):void");
    }
}
