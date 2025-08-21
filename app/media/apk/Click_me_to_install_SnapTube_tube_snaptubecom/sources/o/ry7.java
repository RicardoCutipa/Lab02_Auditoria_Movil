package o;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.LoginState;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.mvc.BaseController;
import java.util.List;
/* loaded from: classes3.dex */
public class ry7 implements BaseController {
    public l70 a;
    public ay7 b;
    public mg5 c;
    public TaskMessageCenter.d d = new a();

    /* loaded from: classes3.dex */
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
                a[TaskInfo.TaskStatus.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskInfo.TaskStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskInfo.TaskStatus.WARNING.ordinal()] = 4;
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
            try {
                a[TaskInfo.TaskStatus.DELETED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: c */
    public void bind(l70 l70Var, ay7 ay7Var) {
        if (l70Var != null && ay7Var != null) {
            this.a = l70Var;
            this.b = ay7Var;
            n(ay7Var.b());
            PhoenixApplication.J().x(this.d);
            return;
        }
        o(false);
    }

    public void d(mg5 mg5Var) {
        this.c = mg5Var;
    }

    public final void e() {
        if (this.a.getProgressView() != null) {
            this.a.getProgressView().setProgress(0);
        }
    }

    public final void f(TaskInfo taskInfo) {
        TaskInfo.TaskStatus taskStatus;
        String str;
        int i;
        g(taskInfo);
        if (this.a.getSpeedView() != null) {
            TaskInfo.TaskStatus taskStatus2 = taskInfo.i;
            TaskInfo.TaskStatus taskStatus3 = TaskInfo.TaskStatus.PENDING;
            int i2 = R.color.content_soft;
            if (taskStatus2 == taskStatus3) {
                if (k(taskInfo)) {
                    i = R.string.converting;
                } else {
                    boolean G = z35.G(h());
                    i2 = R.color.system_main;
                    if (!G && t57.n()) {
                        i = R.string.status_pending_for_wifi;
                    } else {
                        i = R.string.status_pending;
                    }
                }
                this.a.getSpeedView().setText(fi0.b(h().getString(i), h().getResources().getColor(i2)));
            } else if (taskStatus2 == TaskInfo.TaskStatus.PAUSED) {
                this.a.getSpeedView().setText(fi0.b(h().getString(R.string.paused), h().getResources().getColor(R.color.content_soft)));
            } else if (taskStatus2 == TaskInfo.TaskStatus.WARNING) {
                this.a.getSpeedView().setText(fi0.b(h().getString(R.string.convert_media_file_warning), h().getResources().getColor(R.color.card_warning_text_color)));
            } else if (taskStatus2 == TaskInfo.TaskStatus.ERROR) {
                if (TextUtils.isEmpty(taskInfo.j)) {
                    str = h().getString(i(taskInfo));
                } else {
                    str = taskInfo.j;
                }
                this.a.getSpeedView().setText(fi0.b(str, h().getResources().getColor(R.color.card_warning_text_color)));
            } else if (!TextUtils.isEmpty(taskInfo.j) && !TextUtils.equals(h().getString(R.string.failed), taskInfo.j) && !TextUtils.equals(h().getString(R.string.status_failed), taskInfo.j) && !TextUtils.equals(h().getString(R.string.status_failed_no_enough_space), taskInfo.j) && !TextUtils.equals(h().getString(R.string.network_error), taskInfo.j)) {
                if (!k(taskInfo)) {
                    i2 = R.color.card_warning_text_color;
                }
                this.a.getSpeedView().setText(fi0.b(taskInfo.j, h().getResources().getColor(i2)));
            } else {
                this.a.getSpeedView().setText(dd1.a(taskInfo.f));
            }
        }
        if (this.a.getSizeView() != null) {
            if (l(taskInfo)) {
                this.a.getSizeView().setVisibility(0);
                this.a.getSizeView().setText(e08.l(Math.min(taskInfo.c, 100)));
            } else if (taskInfo.d > 0 && (taskStatus = taskInfo.i) != TaskInfo.TaskStatus.WARNING && (taskStatus != TaskInfo.TaskStatus.RUNNING || TextUtils.isEmpty(taskInfo.j))) {
                this.a.getSizeView().setVisibility(0);
                this.a.getSizeView().setText(e08.l(Math.min((taskInfo.e / taskInfo.d) * 100.0d, 100.0d)));
            } else {
                this.a.getSizeView().setVisibility(4);
            }
        }
    }

    public final void g(TaskInfo taskInfo) {
        int i = b.a[taskInfo.i.ordinal()];
        int i2 = R.drawable.bg_progress_bar_download_paused;
        if (i != 1 && i != 2) {
            if (i != 3) {
                if (i != 4 && i != 5) {
                    if (this.a.getProgressView() != null) {
                        this.a.getProgressView().setVisibility(0);
                    }
                    if (this.a.getDownloadIconView() != null) {
                        this.a.getDownloadIconView().setVisibility(8);
                    }
                    mg5 mg5Var = this.c;
                    if (mg5Var != null) {
                        mg5Var.n(taskInfo);
                        return;
                    }
                    return;
                }
                if (this.a.getProgressView() != null) {
                    this.a.getProgressView().setVisibility(0);
                    this.a.getProgressView().setSecondaryProgress(taskInfo.c);
                    this.a.getProgressView().setProgressDrawable(ContextCompat.getDrawable(this.a.getProgressView().getContext(), R.drawable.bg_progress_bar_download_failed));
                }
                if (this.a.getDownloadIconView() != null) {
                    ik3.b(this.a.getDownloadIconView(), R.drawable.ic_refresh, R.color.content_main);
                    this.a.getDownloadIconView().setVisibility(0);
                    return;
                }
                return;
            }
            if (this.a.getProgressView() != null) {
                this.a.getProgressView().setVisibility(0);
                this.a.getProgressView().setSecondaryProgress(taskInfo.c);
                e();
                this.a.getProgressView().setProgressDrawable(ContextCompat.getDrawable(this.a.getProgressView().getContext(), R.drawable.bg_progress_bar_download_paused));
            }
            if (this.a.getDownloadIconView() != null) {
                if (k(taskInfo)) {
                    ik3.b(this.a.getDownloadIconView(), R.drawable.ic_convert, R.color.content_weak);
                } else {
                    ik3.b(this.a.getDownloadIconView(), R.drawable.ic_myfiles, R.color.content_main);
                }
                this.a.getDownloadIconView().setVisibility(0);
                return;
            }
            return;
        }
        if (this.a.getProgressView() != null) {
            this.a.getProgressView().setVisibility(0);
            this.a.getProgressView().setSecondaryProgress(taskInfo.c);
            if (!k(taskInfo)) {
                i2 = R.drawable.bg_progress_bar_downloading;
            }
            this.a.getProgressView().setProgressDrawable(ContextCompat.getDrawable(this.a.getProgressView().getContext(), i2));
        }
        if (this.a.getDownloadIconView() != null) {
            if (k(taskInfo)) {
                ik3.b(this.a.getDownloadIconView(), R.drawable.ic_convert, R.color.content_weak);
            } else {
                ik3.b(this.a.getDownloadIconView(), R.drawable.ic_pause, R.color.content_main);
            }
            this.a.getDownloadIconView().setVisibility(0);
        }
    }

    public final Context h() {
        Activity c = x6.c();
        if (vv7.U(c)) {
            return c;
        }
        return PhoenixApplication.y();
    }

    public final int i(TaskInfo taskInfo) {
        String K = Config.K();
        if (com.phoenix.download.b.e(K, taskInfo.d) && vv7.e0(K)) {
            TaskInfo.FailReason failReason = taskInfo.p0;
            if (failReason == TaskInfo.FailReason.EXTRACT_LOGIN_REQUIRED) {
                return R.string.login_required;
            }
            if (failReason == TaskInfo.FailReason.EXTRACT_HTTP_UNAUTHORIZED) {
                if (YtbLoginStatusHelper.a.b() != LoginState.LOGIN) {
                    return R.string.login_required;
                }
            } else if (taskInfo.C()) {
                return R.string.network_error;
            } else {
                if (taskInfo.y()) {
                    return R.string.unavailable;
                }
            }
            return R.string.failed;
        }
        return R.string.status_failed_no_enough_space;
    }

    public CharSequence j(TaskInfo taskInfo) {
        int i;
        TaskInfo.TaskStatus taskStatus = taskInfo.i;
        if (taskStatus == TaskInfo.TaskStatus.RUNNING) {
            return taskInfo.j;
        }
        int i2 = b.a[taskStatus.ordinal()];
        if (i2 != 1) {
            if (i2 != 3) {
                if (i2 != 5) {
                    if (i2 != 6) {
                        if (i2 != 7) {
                            return null;
                        }
                        return "";
                    } else if (!(taskInfo instanceof com.snaptube.taskManager.datasets.a) && !(taskInfo instanceof ml3)) {
                        return h().getString(R.string.status_success);
                    } else {
                        return h().getString(R.string.app_download_status_success);
                    }
                }
                if (xp0.V()) {
                    i = R.string.retry_download;
                } else {
                    i = i(taskInfo);
                }
                return fi0.b(h().getString(i), h().getResources().getColor(R.color.card_warning_text_color));
            }
            return h().getString(R.string.status_paused);
        } else if (!z35.G(h()) && t57.n()) {
            return h().getString(R.string.status_pending_for_wifi);
        } else {
            return h().getString(R.string.status_pending);
        }
    }

    public final boolean k(TaskInfo taskInfo) {
        if (!taskInfo.u() && !TextUtils.equals(h().getString(R.string.converting), taskInfo.j)) {
            return false;
        }
        return true;
    }

    public final boolean l(TaskInfo taskInfo) {
        if (!taskInfo.u() && (!TextUtils.equals(h().getString(R.string.converting), taskInfo.j) || taskInfo.c <= 0)) {
            return false;
        }
        return true;
    }

    public boolean m(TaskInfo taskInfo) {
        TaskInfo.TaskStatus taskStatus;
        if (taskInfo != null && ((taskStatus = taskInfo.i) == TaskInfo.TaskStatus.RUNNING || taskStatus == TaskInfo.TaskStatus.PENDING || taskStatus == TaskInfo.TaskStatus.PAUSED || taskStatus == TaskInfo.TaskStatus.WARNING || taskStatus == TaskInfo.TaskStatus.ERROR)) {
            return true;
        }
        return false;
    }

    public final void n(TaskInfo taskInfo) {
        if (m(taskInfo)) {
            o(true);
            int i = b.a[taskInfo.i.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            if (i == 5) {
                                p(true, taskInfo);
                                return;
                            }
                            return;
                        }
                        p(true, taskInfo);
                        return;
                    }
                    p(true, taskInfo);
                    return;
                }
                p(true, taskInfo);
                return;
            }
            p(true, taskInfo);
            return;
        }
        o(false);
        g(taskInfo);
    }

    public final void o(boolean z) {
        if (z) {
            if (this.a.getSizeView() != null) {
                this.a.getSizeView().setVisibility(0);
            }
            if (this.a.getSpeedView() != null) {
                this.a.getSpeedView().setVisibility(0);
            }
            if (this.a.getProgressView() != null) {
                this.a.getProgressView().setVisibility(0);
            }
            if (this.a.getStatusView() != null) {
                this.a.getStatusView().setVisibility(0);
            }
            if (this.a.getAnchorView() != null) {
                this.a.getAnchorView().setVisibility(8);
                return;
            }
            return;
        }
        if (this.a.getSizeView() != null) {
            this.a.getSizeView().setVisibility(4);
        }
        if (this.a.getSpeedView() != null) {
            this.a.getSpeedView().setVisibility(8);
        }
        if (this.a.getProgressView() != null) {
            this.a.getProgressView().setVisibility(4);
        }
        if (this.a.getStatusView() != null) {
            this.a.getStatusView().setVisibility(8);
        }
        if (this.a.getAnchorView() != null) {
            View anchorView = this.a.getAnchorView();
            if (anchorView instanceof TextView) {
                ((TextView) anchorView).setText(j(this.b.b()));
            }
            anchorView.setVisibility(0);
        }
    }

    public final void p(boolean z, TaskInfo taskInfo) {
        if (z) {
            if (this.a.getSizeView() != null) {
                this.a.getSizeView().setVisibility(0);
            }
            if (this.a.getSpeedView() != null) {
                this.a.getSpeedView().setVisibility(0);
            }
            if (this.a.getProgressView() != null) {
                this.a.getProgressView().setVisibility(0);
            }
            if (this.a.getStatusView() != null) {
                this.a.getStatusView().setVisibility(8);
            }
            if (this.a.getAnchorView() != null) {
                this.a.getAnchorView().setVisibility(8);
            }
            f(taskInfo);
            return;
        }
        if (this.a.getSizeView() != null) {
            this.a.getSizeView().setVisibility(4);
        }
        if (this.a.getSpeedView() != null) {
            this.a.getSpeedView().setVisibility(8);
        }
        if (this.a.getProgressView() != null) {
            this.a.getProgressView().setVisibility(4);
        }
        if (this.a.getStatusView() != null) {
            this.a.getStatusView().setVisibility(0);
            this.a.getStatusView().setText(taskInfo.j);
        }
        if (this.a.getAnchorView() != null) {
            this.a.getAnchorView().setVisibility(8);
        }
    }

    /* loaded from: classes3.dex */
    public class a extends TaskMessageCenter.d {
        public a() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
            k(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            k(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
            if (ry7.this.b.b().a == taskInfo.a) {
                ry7.this.b.b().x = taskInfo.x;
            }
        }

        public void k(TaskInfo taskInfo) {
            if (ry7.this.b.b().a != taskInfo.a) {
                return;
            }
            TaskInfo b = ry7.this.b.b();
            TaskInfo.TaskStatus taskStatus = b.i;
            TaskInfo.TaskStatus taskStatus2 = TaskInfo.TaskStatus.RUNNING;
            if (taskStatus == taskStatus2 || taskInfo.i == taskStatus2) {
                b.c = taskInfo.c;
                b.d = taskInfo.d;
                b.e = taskInfo.e;
                b.f = taskInfo.f;
                b.j = taskInfo.j;
            }
            b.i = taskInfo.i;
            ry7 ry7Var = ry7.this;
            ry7Var.n(ry7Var.b.b());
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }
    }
}
