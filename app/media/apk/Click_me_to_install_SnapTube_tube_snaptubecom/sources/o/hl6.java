package o;

import android.content.Context;
import android.content.DialogInterface;
import android.graphics.PorterDuff;
import android.graphics.drawable.Drawable;
import android.os.Environment;
import android.text.TextUtils;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.activity.VaultActivity;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskTrace;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.io.File;
import o.tm0;
import o.ut7;
/* loaded from: classes3.dex */
public class hl6 implements u3 {
    public Context a;
    public TaskInfo b;

    /* loaded from: classes3.dex */
    public class a implements ut7.c {
        public final /* synthetic */ ut7 a;
        public final /* synthetic */ Context b;

        /* renamed from: o.hl6$a$a  reason: collision with other inner class name */
        /* loaded from: classes3.dex */
        public class C0527a implements tm0.a {
            public final /* synthetic */ tm0 a;

            public C0527a(tm0 tm0Var) {
                this.a = tm0Var;
            }

            @Override // o.tm0.a
            public void a() {
                this.a.dismiss();
            }

            @Override // o.tm0.a
            public void b(String str) {
                Config.t5(true);
                DownloadRootDirStore.a.s(str, false);
                hl6 hl6Var = hl6.this;
                hl6Var.g(hl6Var.b, str);
                this.a.dismiss();
            }
        }

        public a(ut7 ut7Var, Context context) {
            this.a = ut7Var;
            this.b = context;
        }

        @Override // o.ut7.c
        public void a() {
            this.a.dismiss();
            NavigationManager.W(this.b, "clean_from_download");
        }

        @Override // o.ut7.c
        public void b(String str, int i) {
            this.a.dismiss();
            if (i == 1) {
                tm0 tm0Var = new tm0(this.b, str, "myfiles_download");
                tm0Var.i(new C0527a(tm0Var));
                tm0Var.show();
                return;
            }
            Config.t5(true);
            DownloadRootDirStore.a.s(str, false);
            hl6 hl6Var = hl6.this;
            hl6Var.g(hl6Var.b, str);
        }
    }

    public hl6(Context context, TaskInfo taskInfo) {
        this.a = context;
        this.b = taskInfo;
    }

    public final void c(Context context) {
        ut7 ut7Var = new ut7(context, this.b.d, "myfiles_download");
        ut7Var.i(new a(ut7Var, context));
        ut7Var.show();
    }

    public final void d(Context context) {
        if (xp0.R("clean_from_download")) {
            aq0 aq0Var = new aq0(context);
            aq0Var.e(R.string.no_enough_space_clean_message).g(R.string.retry).i(R.string.clean_clean_up).c(false).h(new DialogInterface.OnClickListener() { // from class: o.gl6
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    hl6.this.e(dialogInterface, i);
                }
            });
            Drawable drawable = ContextCompat.getDrawable(context, R.drawable.shape_corner_4dp_bg);
            if (drawable != null && (vv7.i(context) instanceof VaultActivity)) {
                drawable.setColorFilter(ContextCompat.getColor(context, R.color.vault_dialog_bg_color), PorterDuff.Mode.SRC_ATOP);
            }
            aq0Var.l(drawable);
            aq0Var.show();
            ir0.A("install_fail_lead");
        }
    }

    public final /* synthetic */ void e(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (i == -2) {
            f();
            return;
        }
        NavigationManager.W(this.a, "clean_from_download");
        ir0.v("install_fail_lead");
    }

    @Override // o.u3
    public void execute() {
        if (m03.a0(this.b)) {
            m03.d0(this.a, ((com.snaptube.taskManager.datasets.a) this.b).getPackageName(), R.string.download_failed);
        } else if (!no5.g()) {
            lo5.d(this.a, "retry_task");
        } else if (!TextUtils.isEmpty(this.b.i()) && !com.phoenix.download.b.e(ps1.c(new File(this.b.i()).getParentFile()), this.b.d)) {
            String d = ps1.d(this.b.d);
            if (com.phoenix.download.b.e(d, this.b.d) && (Config.t4() || h(this.b.i()))) {
                g(this.b, d);
                TaskTrace.reportDownloadLog(String.valueOf(this.b.a), this.b.n());
                return;
            }
            i();
        } else {
            f();
        }
    }

    public void f() {
        xp0.l0(false);
        TaskInfoDBUtils.t(this.b.a, TaskInfo.TaskStatus.PENDING);
        if (com.snaptube.taskManager.d.p(this.b)) {
            dq1.b(PhoenixApplication.y(), this.b.n());
        }
        TaskTrace.reportDownloadLog(String.valueOf(this.b.a), this.b.n());
    }

    public final void g(TaskInfo taskInfo, String str) {
        String b = ps1.b(str, taskInfo.i());
        if (TextUtils.isEmpty(b)) {
            return;
        }
        TaskInfoDBUtils.h(taskInfo.a);
        TaskInfo a2 = taskInfo.d().h(b).r(0).a();
        a2.d0 = taskInfo.d0;
        a2.a0 = taskInfo.a0;
        a2.b0 = taskInfo.b0;
        a2.c0 = taskInfo.c0;
        a2.f0 = taskInfo.f0;
        a2.e0 = taskInfo.e0;
        a2.j0 = true;
        TaskInfoDBUtils.j(a2, null);
        es1.k(a2);
    }

    public final boolean h(String str) {
        File externalStorageDirectory;
        if (TextUtils.isEmpty(str) || !"unmounted".equals(d42.a(new File(str))) || (externalStorageDirectory = Environment.getExternalStorageDirectory()) == null || str.startsWith(externalStorageDirectory.getAbsolutePath())) {
            return false;
        }
        return true;
    }

    public final void i() {
        Context i;
        Context context = this.a;
        if (context != null && (i = e7.i(context)) != null) {
            xp0.p0(Config.y());
            if (Config.D4()) {
                d(i);
            } else {
                c(i);
            }
        }
    }
}
