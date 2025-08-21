package o;

import com.phoenix.download.DownloadInfo;
import com.phoenix.download.action.MyFilesRetryTaskAction;
import com.phoenix.view.button.StatefulImageView;
import com.phoenix.view.button.a;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoType;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.mvc.BaseController;
import java.util.List;
/* loaded from: classes3.dex */
public class jx7 implements BaseController {
    public StatefulImageView a;
    public TaskInfo b;
    public a.InterfaceC0349a c;
    public TaskMessageCenter.d d = new a();

    /* loaded from: classes3.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[DownloadInfo.ContentType.values().length];
            b = iArr;
            try {
                iArr[DownloadInfo.ContentType.APP.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[DownloadInfo.ContentType.PATCH.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[DownloadInfo.ContentType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[DownloadInfo.ContentType.VIDEO_YOUTUBE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            int[] iArr2 = new int[TaskInfo.TaskStatus.values().length];
            a = iArr2;
            try {
                iArr2[TaskInfo.TaskStatus.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TaskInfo.TaskStatus.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[TaskInfo.TaskStatus.PAUSED.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[TaskInfo.TaskStatus.WARNING.ordinal()] = 4;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[TaskInfo.TaskStatus.ERROR.ordinal()] = 5;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[TaskInfo.TaskStatus.FINISH.ordinal()] = 6;
            } catch (NoSuchFieldError unused10) {
            }
        }
    }

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: e */
    public void bind(m40 m40Var, ay7 ay7Var) {
        this.a = m40Var.getImageView();
        TaskInfo b2 = ay7Var.b();
        this.b = b2;
        t(g(b2));
        PhoenixApplication.J().x(this.d);
    }

    public final com.phoenix.view.button.a f() {
        return new com.phoenix.view.button.a((int) R.attr.state_unHighLight, (int) R.string.pause, (u3) null, false, 4);
    }

    public final com.phoenix.view.button.a g(TaskInfo taskInfo) {
        switch (b.a[taskInfo.i.ordinal()]) {
            case 1:
            case 2:
                if (taskInfo.u()) {
                    if (taskInfo.o0) {
                        return j();
                    }
                    return f();
                }
                return m();
            case 3:
                return n();
            case 4:
                return q();
            case 5:
                return o();
            case 6:
                return p(taskInfo);
            default:
                return null;
        }
    }

    public final com.phoenix.view.button.a h() {
        return new com.phoenix.view.button.a((int) R.attr.state_highLight, (int) R.string.install, (u3) new jo3(this.b), true, 4);
    }

    public final com.phoenix.view.button.a i() {
        return new com.phoenix.view.button.a((int) R.attr.state_highLight, (int) R.string.install, (u3) new m04(this.b), true, 4);
    }

    public final com.phoenix.view.button.a j() {
        return new com.phoenix.view.button.a((int) R.attr.state_unHighLight, (int) R.string.pause, (u3) null, true, 4);
    }

    public final com.phoenix.view.button.a k() {
        NetVideoInfo netVideoInfo = new NetVideoInfo();
        netVideoInfo.setId(this.b.a);
        netVideoInfo.setTitle(this.b.k);
        netVideoInfo.setType(VideoType.getVideoType(this.b.r.name()).name());
        return new com.phoenix.view.button.a(R.attr.state_unHighLight, R.string.play, R.drawable.p4_youtube_play_button, OpenMediaFileAction.a(this.b.i(), this.b.r.name(), OpenMediaFileAction.From.TASK_CARD_BUTTON));
    }

    public final com.phoenix.view.button.a l() {
        String i = this.b.i();
        TaskInfo taskInfo = this.b;
        return new com.phoenix.view.button.a(R.attr.state_unHighLight, R.string.play, R.drawable.p4_youtube_play_button, new zh5(i, taskInfo.k, taskInfo.r.name()));
    }

    public final com.phoenix.view.button.a m() {
        return new com.phoenix.view.button.a(R.attr.state_unHighLight, R.string.pause, R.drawable.p4_youtube_pause_button, new on5(this.b));
    }

    public final com.phoenix.view.button.a n() {
        return new com.phoenix.view.button.a(R.attr.state_highLight, R.string.continue_download, R.drawable.p4_youtube_download_button, new yk6(this.a.getContext(), this.b));
    }

    public final com.phoenix.view.button.a o() {
        return new com.phoenix.view.button.a(R.attr.state_highLight, R.string.retry, R.drawable.p4_youtube_refresh_button, new MyFilesRetryTaskAction(this.a.getContext(), this.b));
    }

    public final com.phoenix.view.button.a p(TaskInfo taskInfo) {
        if (taskInfo != null && taskInfo.i == TaskInfo.TaskStatus.FINISH) {
            int i = b.b[taskInfo.r.ordinal()];
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 4) {
                            return l();
                        }
                        return l();
                    }
                    return k();
                }
                return h();
            }
            return i();
        }
        throw new IllegalStateException("The download info must not be null and the state must be SUCCESS.");
    }

    public final com.phoenix.view.button.a q() {
        return new com.phoenix.view.button.a(R.attr.state_unHighLight, R.string.convert_media_file_warning, R.drawable.p4_youtube_refresh_button, new px8(this.a.getContext(), this.b));
    }

    public void r() {
        if (g(this.b) != null && (g(this.b).a() instanceof MyFilesRetryTaskAction)) {
            ((MyFilesRetryTaskAction) g(this.b).a()).r();
        }
    }

    public void s(a.InterfaceC0349a interfaceC0349a) {
        this.c = interfaceC0349a;
    }

    public final void t(com.phoenix.view.button.a aVar) {
        this.a.setState(aVar);
        this.a.setImageDrawable(null);
        this.a.setActionListener(this.c);
    }

    /* loaded from: classes3.dex */
    public class a extends TaskMessageCenter.d {
        public a() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            if (jx7.this.b.a == taskInfo.a) {
                jx7.this.b = taskInfo;
                jx7 jx7Var = jx7.this;
                jx7Var.t(jx7Var.g(jx7Var.b));
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
            if (jx7.this.b.a == taskInfo.a) {
                jx7.this.b.x = taskInfo.x;
            }
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
        }
    }
}
