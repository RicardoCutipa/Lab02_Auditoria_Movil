package com.snaptube.taskManager.task.video;

import android.content.Context;
import android.os.Handler;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.R;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.video.g;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.util.concurrent.Callable;
import o.di2;
import o.gn6;
import o.jn4;
import o.o18;
import o.ps1;
import o.pu6;
import o.q48;
import o.q99;
import o.qs1;
import o.w3;
import o.yh;
import o.yx7;
/* loaded from: classes4.dex */
public class b implements g.c {
    public final Context a;
    public final qs1 b;
    public final TaskInfo c;
    public File d;
    public long e = -1;
    public Handler f = new Handler(yx7.d());

    /* loaded from: classes4.dex */
    public class a implements FfmpegTaskScheduler.f {
        public final /* synthetic */ File a;

        /* renamed from: com.snaptube.taskManager.task.video.b$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0458a implements Runnable {
            public final /* synthetic */ FfmpegTaskScheduler.Status a;
            public final /* synthetic */ String b;

            /* renamed from: com.snaptube.taskManager.task.video.b$a$a$a  reason: collision with other inner class name */
            /* loaded from: classes4.dex */
            public class C0459a implements qs1.g {
                public C0459a() {
                }

                @Override // o.qs1.g
                public void onSuccess(String str) {
                    b.this.o(str);
                }
            }

            public RunnableC0458a(FfmpegTaskScheduler.Status status, String str) {
                this.a = status;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (e.a[this.a.ordinal()]) {
                    case 1:
                        b.this.b.m0(0, b.this.a.getResources().getString(R.string.converting), true);
                        return;
                    case 2:
                        b.this.b.l0(b.this.a.getResources().getString(R.string.downloading_codec_plugin), true);
                        return;
                    case 3:
                        b.this.b.l0(b.this.a.getResources().getString(R.string.converting), true);
                        return;
                    case 4:
                        TaskInfoDBUtils.t(b.this.c.a, TaskInfo.TaskStatus.PAUSED);
                        return;
                    case 5:
                        b.this.b.B();
                        q48.m(b.this.a, b.this.a.getResources().getString(R.string.convert_media_file_warning));
                        return;
                    case 6:
                        b.this.b.B0(a.this.a, new File(b.this.c.i()), "extract audio", TaskError.MP3_RENAME_FILE_FAILED, new C0459a());
                        return;
                    case 7:
                        b.this.b.l0(b.this.a.getResources().getString(R.string.failed), false);
                        b.this.b.x(TaskError.MP3_extract_FAILED, this.b);
                        return;
                    case 8:
                        if (TextUtils.isEmpty(this.b)) {
                            return;
                        }
                        try {
                            b.this.b.g0(Integer.parseInt(this.b));
                            return;
                        } catch (Exception unused) {
                            return;
                        }
                    default:
                        return;
                }
            }
        }

        /* renamed from: com.snaptube.taskManager.task.video.b$a$b  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0460b implements Runnable {
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public RunnableC0460b(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                b.this.b.m0(this.a, this.b, true);
            }
        }

        public a(File file) {
            this.a = file;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void a(int i) {
            b.this.f.post(new RunnableC0460b(i, b.this.a.getResources().getString(R.string.converting)));
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public TaskInfo b() {
            return b.this.c;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void c(FfmpegTaskScheduler.Status status, String str) {
            b.this.f.post(new RunnableC0458a(status, str));
        }
    }

    /* renamed from: com.snaptube.taskManager.task.video.b$b  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public class C0461b implements w3 {
        public final /* synthetic */ String a;

        public C0461b(String str) {
            this.a = str;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(MediaMetadataCompat mediaMetadataCompat) {
            TaskInfoDBUtils.u(b.this.c.a, b.this.c.l);
            b.this.b.K0(this.a);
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
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
            TaskInfoDBUtils.u(b.this.c.a, b.this.c.l);
            qs1 qs1Var = b.this.b;
            qs1Var.K0(this.a + "|error:" + th);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements Callable {
        public d() {
        }

        @Override // java.util.concurrent.Callable
        /* renamed from: a */
        public MediaMetadataCompat call() {
            gn6.g("task_1");
            MediaMetadataCompat k = jn4.k(b.this.c.f487o);
            if (k == null) {
                k = new MediaMetadataCompat.Builder().build();
            }
            MediaMetadataCompat mediaMetadataCompat = k;
            if (MediaUtil.n(di2.C(b.this.c.l))) {
                b.this.c.l = b.this.c.i();
            }
            MediaMetadataCompat o2 = q99.o(mediaMetadataCompat, b.this.c.g(), b.this.c.l, b.this.c.s, b.this.c.f487o, b.this.c.n());
            jn4.v(o2, b.this.c.i());
            return o2;
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class e {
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

    public b(Context context, qs1 qs1Var, TaskInfo taskInfo) {
        this.a = context;
        this.b = qs1Var;
        this.c = taskInfo;
    }

    private File q() {
        if (this.d == null) {
            this.d = new File(ps1.a(this.c.i()), g.r1(this.c));
        }
        return this.d;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        n();
        File r = r();
        this.e = FfmpegTaskScheduler.y().r(p(), r.getPath(), new a(r));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
        o18.i(new Runnable() { // from class: o.fa2
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.taskManager.task.video.b.this.s();
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        return new File(q(), "audio.tmp");
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        return null;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void e() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public int f() {
        return 1;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void g(VideoInfo videoInfo, Format format) {
        File q = q();
        if (!q.exists()) {
            q.mkdirs();
        }
        FfmpegTaskScheduler.y().E();
    }

    public final void n() {
        if (this.e > 0) {
            FfmpegTaskScheduler.y().n(this.e);
            this.e = -1L;
        }
    }

    public final synchronized void o(String str) {
        this.b.l0(this.a.getResources().getString(R.string.processing_mp3_meta), true);
        rx.c.K(new d()).x0(pu6.d()).W(yh.c()).s0(new C0461b(str), new c(str));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        n();
    }

    public String p() {
        return this.c.f487o;
    }

    public final File r() {
        return new File(q(), "result.tmp");
    }

    public final /* synthetic */ void s() {
        di2.q(q());
    }
}
