package com.snaptube.taskManager.task.video;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.premium.R;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.TaskException;
import com.snaptube.taskManager.task.video.g;
import java.io.File;
import o.di2;
import o.o18;
import o.ps1;
import o.q48;
import o.q99;
import o.yx7;
/* loaded from: classes4.dex */
public class j implements g.c {
    public final Context a;
    public final g b;
    public final TaskInfo c;
    public VideoInfo d;
    public Format e;
    public File f;
    public long g = -1;
    public Handler h = new Handler(yx7.d());

    /* loaded from: classes4.dex */
    public class a implements FfmpegTaskScheduler.f {
        public final /* synthetic */ File a;

        /* renamed from: com.snaptube.taskManager.task.video.j$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class RunnableC0463a implements Runnable {
            public final /* synthetic */ FfmpegTaskScheduler.Status a;
            public final /* synthetic */ String b;

            public RunnableC0463a(FfmpegTaskScheduler.Status status, String str) {
                this.a = status;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                switch (b.a[this.a.ordinal()]) {
                    case 1:
                        j.this.b.m0(0, j.this.a.getResources().getString(R.string.converting), true);
                        return;
                    case 2:
                        j.this.b.l0(j.this.a.getResources().getString(R.string.downloading_codec_plugin), true);
                        return;
                    case 3:
                        j.this.b.l0(j.this.a.getResources().getString(R.string.converting), true);
                        return;
                    case 4:
                        TaskInfoDBUtils.t(j.this.c.a, TaskInfo.TaskStatus.PAUSED);
                        return;
                    case 5:
                        j.this.b.B();
                        q48.m(j.this.a, j.this.a.getResources().getString(R.string.convert_media_file_warning));
                        return;
                    case 6:
                        j.this.b.P1(a.this.a, new File(j.this.c.i()), "webm2mp3task", TaskError.MP3_RENAME_FILE_FAILED);
                        return;
                    case 7:
                        j.this.b.x(TaskError.MP3_CONVERT_WEBM_FAILED, this.b);
                        return;
                    case 8:
                        if (TextUtils.isEmpty(this.b)) {
                            return;
                        }
                        try {
                            j.this.b.g0(Integer.parseInt(this.b));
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
            public final /* synthetic */ int a;
            public final /* synthetic */ String b;

            public b(int i, String str) {
                this.a = i;
                this.b = str;
            }

            @Override // java.lang.Runnable
            public void run() {
                j.this.b.m0(this.a, this.b, true);
            }
        }

        public a(File file) {
            this.a = file;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void a(int i) {
            j.this.h.post(new b(i, j.this.a.getResources().getString(R.string.converting)));
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public TaskInfo b() {
            return j.this.c;
        }

        @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
        public void c(FfmpegTaskScheduler.Status status, String str) {
            j.this.h.post(new RunnableC0463a(status, str));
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

    public j(Context context, g gVar, TaskInfo taskInfo) {
        this.a = context;
        this.b = gVar;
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

    private File o() {
        return new File(n(), "result.tmp");
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void p() {
        di2.q(n());
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        m();
        File o2 = o();
        this.g = FfmpegTaskScheduler.y().q(c(0).getPath(), o2.getPath(), YoutubeCodec.getMp3Bitrate(this.e.getAlias(), 128) * 1000, new a(o2));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
        o18.i(new Runnable() { // from class: o.ob9
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.taskManager.task.video.j.this.p();
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        return new File(n(), "audio.tmp");
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        return g.k1(this.d, this.e);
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
        if (YoutubeCodec.isWebM2Mp3Tag(format.getTag())) {
            this.d = videoInfo;
            this.e = format;
            q99.h(n());
            FfmpegTaskScheduler.y().E();
            return;
        }
        TaskError taskError = TaskError.UNKNOWN_FORMAT;
        throw new TaskException(taskError, "YoutubeWebM2Mp3Task: " + format.getTag());
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        m();
    }
}
