package com.snaptube.taskManager.task.video;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.R;
import com.snaptube.taskManager.CombinTask;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.video.g;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import o.cq2;
import o.di2;
import o.gx7;
import o.o18;
import o.ps1;
import o.q48;
import o.q99;
import o.yx7;
/* loaded from: classes4.dex */
public class k implements g.c {
    public Context a;
    public final gx7 b;
    public final TaskInfo c;
    public VideoInfo d;
    public File f;
    public final Format[] e = new Format[2];
    public long g = -1;
    public Handler h = new Handler(yx7.d());

    /* loaded from: classes4.dex */
    public class a implements FfmpegTaskScheduler.f {

        /* renamed from: com.snaptube.taskManager.task.video.k$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0464a implements Runnable {
            public final /* synthetic */ FfmpegTaskScheduler.Status a;
            public final /* synthetic */ String b;

            public RunnableC0464a(FfmpegTaskScheduler.Status status, String str) {
                this.a = status;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (b.a[this.a.ordinal()]) {
                    case 1:
                        k.this.b.l0(k.this.a.getResources().getString(R.string.wait_muxing), true);
                        return;
                    case 2:
                        k.this.b.l0(k.this.a.getResources().getString(R.string.downloading_codec_plugin), true);
                        return;
                    case 3:
                        k.this.b.l0(k.this.a.getResources().getString(R.string.converting), true);
                        return;
                    case 4:
                        TaskInfoDBUtils.t(k.this.c.a, TaskInfo.TaskStatus.PAUSED);
                        return;
                    case 5:
                        k.this.b.B();
                        q48.m(k.this.a, k.this.a.getResources().getString(R.string.convert_media_file_warning));
                        return;
                    case 6:
                        k.this.b.A();
                        return;
                    case 7:
                        k.this.b.x(TaskError.HD_FAILED_TO_MUX, this.b);
                        return;
                    case 8:
                        if (TextUtils.isEmpty(this.b)) {
                            return;
                        }
                        try {
                            k.this.b.g0(Integer.parseInt(this.b));
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    default:
                        return;
                }
            }
        }

        /* loaded from: classes4.dex */
        public class b implements Runnable {
            public final /* synthetic */ String a;

            public b(String str) {
                this.a = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                k.this.b.l0(this.a, true);
            }
        }

        public a() {
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void a(int i) {
            k.this.h.post(new b(k.this.a.getResources().getString(R.string.converting)));
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public TaskInfo b() {
            return k.this.c;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void c(FfmpegTaskScheduler.Status status, String str) {
            k.this.h.post(new RunnableC0464a(status, str));
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class b {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FfmpegTaskScheduler.Status.values().length];
            a = iArr;
            try {
                iArr[FfmpegTaskScheduler.Status.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[FfmpegTaskScheduler.Status.WAITING_FOR_CODEC_PLUGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[FfmpegTaskScheduler.Status.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[FfmpegTaskScheduler.Status.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[FfmpegTaskScheduler.Status.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[FfmpegTaskScheduler.Status.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[FfmpegTaskScheduler.Status.FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[FfmpegTaskScheduler.Status.CANCELED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
        }
    }

    public k(Context context, gx7 gx7Var, TaskInfo taskInfo) {
        this.a = context;
        this.b = gx7Var;
        this.c = taskInfo;
    }

    private void m() {
        if (this.g > 0) {
            FfmpegTaskScheduler.y().n(this.g);
            this.g = -1L;
        }
    }

    private File n() {
        if (this.f == null) {
            this.f = new File(ps1.a(this.c.i()), g.r1(this.c));
        }
        return this.f;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void o() {
        di2.q(n());
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        m();
        this.g = FfmpegTaskScheduler.y().s(c(0).getPath(), c(1).getPath(), this.c.i(), new a());
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
        o18.i(new Runnable() { // from class: o.pb9
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.taskManager.task.video.k.this.o();
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        String str;
        if (i == 1) {
            str = "audio.tmp";
        } else {
            str = "video.tmp";
        }
        return new File(n(), str);
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        VideoInfo videoInfo = this.d;
        Format format = this.e[i];
        boolean z = true;
        if (i != 1) {
            z = false;
        }
        return g.l1(videoInfo, format, z);
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void e() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public int f() {
        return 2;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void g(VideoInfo videoInfo, Format format) {
        if (!CombinTask.isSupported()) {
            this.b.x(TaskError.HD_COMBINE_NOT_SUPPORTED, null);
            return;
        }
        this.d = videoInfo;
        try {
            Format[] l = cq2.l(true, videoInfo.getFormats(), format);
            Format[] formatArr = this.e;
            formatArr[1] = l[1];
            formatArr[0] = l[0];
            q99.h(n());
            FfmpegTaskScheduler.y().E();
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            StringBuilder sb = new StringBuilder();
            sb.append("resolveWebM: ");
            Format[] formatArr2 = this.e;
            sb.append(cq2.h(format, formatArr2[0], formatArr2[1], videoInfo.getFormats()));
            this.b.y(TaskError.RESOLVE_FORMAT_ERROR, "resolveWebM failed", sb.toString());
        }
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        m();
    }
}
