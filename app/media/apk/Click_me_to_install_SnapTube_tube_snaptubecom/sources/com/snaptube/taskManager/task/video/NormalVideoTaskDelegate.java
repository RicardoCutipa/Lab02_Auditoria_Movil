package com.snaptube.taskManager.task.video;

import android.content.Context;
import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.video.g;
import java.io.File;
import o.cr3;
import o.dd8;
import o.jv2;
import o.nf1;
import o.tu2;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class NormalVideoTaskDelegate implements g.c {
    public static final a g = new a(null);
    public final g a;
    public final File b;
    public VideoInfo c;
    public Format d;
    public VideoMetaInfoHelper e;
    public final Context f;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public NormalVideoTaskDelegate(g gVar, File file) {
        cr3.f(gVar, "task");
        cr3.f(file, "destFilePath");
        this.a = gVar;
        this.b = file;
        this.f = PhoenixApplication.y();
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        VideoMetaInfoHelper videoMetaInfoHelper = this.e;
        if (videoMetaInfoHelper == null) {
            k();
        } else if (videoMetaInfoHelper != null) {
            videoMetaInfoHelper.E(new tu2() { // from class: com.snaptube.taskManager.task.video.NormalVideoTaskDelegate$onPostDownload$1
                {
                    super(0);
                }

                @Override // o.tu2
                public /* bridge */ /* synthetic */ Object invoke() {
                    m210invoke();
                    return dd8.a;
                }

                /* renamed from: invoke  reason: collision with other method in class */
                public final void m210invoke() {
                    g gVar;
                    Context context;
                    gVar = NormalVideoTaskDelegate.this.a;
                    context = NormalVideoTaskDelegate.this.f;
                    gVar.l0(context.getResources().getString(R.string.converting), true);
                }
            }, new jv2() { // from class: com.snaptube.taskManager.task.video.NormalVideoTaskDelegate$onPostDownload$2
                {
                    super(2);
                }

                @Override // o.jv2
                public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
                    invoke(((Boolean) obj).booleanValue(), (Throwable) obj2);
                    return dd8.a;
                }

                public final void invoke(boolean z, @Nullable Throwable th) {
                    NormalVideoTaskDelegate.this.k();
                }
            });
        }
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        return this.b;
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        DownloadRequest k1 = g.k1(this.c, this.d);
        cr3.e(k1, "createDownloadRequest(videoInfo, format)");
        return k1;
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
        this.c = videoInfo;
        this.d = format;
        if (videoInfo != null && format != null && format.isVideo()) {
            TaskInfo I = this.a.I();
            cr3.e(I, "task.taskInfo");
            VideoMetaInfoHelper videoMetaInfoHelper = new VideoMetaInfoHelper(I, videoInfo, format);
            this.e = videoMetaInfoHelper;
            videoMetaInfoHelper.J();
        }
    }

    public final void k() {
        this.a.J0();
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
    }
}
