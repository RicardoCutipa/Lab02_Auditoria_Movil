package com.snaptube.taskManager.task.video;

import android.content.Context;
import android.text.TextUtils;
import com.phoenix.download.DownloadRequest;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.CombinTask;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.video.g;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.ArrayList;
import o.cq2;
import o.er8;
import o.gx7;
import o.kg8;
import o.oc3;
import o.ps1;
import o.q99;
import o.ql5;
import o.w13;
import o.wu;
/* loaded from: classes4.dex */
public class f implements g.c {
    public final Context a;
    public final TaskInfo b;
    public final gx7 c;
    public Format[] d;
    public VideoInfo e;
    public File f;
    public w13 g;
    public kg8.b h;
    public er8 i;

    /* loaded from: classes4.dex */
    public class a extends wu.c {
        public a() {
        }

        @Override // o.wu.c
        /* renamed from: c */
        public void b(ql5 ql5Var) {
            Object obj;
            if (ql5Var != null && (obj = ql5Var.b) != null && ((Long) obj).longValue() > 0) {
                f.this.m((String) ql5Var.a, (Long) ql5Var.b);
            }
        }
    }

    public f(Context context, gx7 gx7Var, TaskInfo taskInfo, er8 er8Var) {
        this.a = context;
        this.b = taskInfo;
        this.c = gx7Var;
        this.i = er8Var;
    }

    private void l() {
        Format[] formatArr;
        kg8.b bVar = this.h;
        if (bVar != null) {
            bVar.c();
        }
        ArrayList arrayList = new ArrayList();
        for (Format format : this.d) {
            if (format.getSize() <= 0) {
                arrayList.add(format.getDownloadUrl());
            }
        }
        if (arrayList.size() <= 0) {
            return;
        }
        this.h = new kg8.b(arrayList, this.d[0].getHeaders(), new a());
        PhoenixApplication.B().M().b(this.h);
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        w13 w13Var = this.g;
        if (w13Var != null) {
            w13Var.a();
        } else {
            this.g = new w13();
        }
        this.g.b(this.c, c(1).getPath(), c(0).getPath(), this.b.i(), new oc3.a() { // from class: o.am8
            @Override // o.oc3.a
            public final void a(boolean z, String str) {
                com.snaptube.taskManager.task.video.f.this.k(z, str);
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        String str;
        if (i == 1) {
            str = "audio.tmp";
        } else {
            str = "video.tmp";
        }
        return new File(j(), str);
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        VideoInfo videoInfo = this.e;
        Format format = this.d[i];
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
            this.c.x(TaskError.HD_COMBINE_NOT_SUPPORTED, null);
            return;
        }
        this.e = videoInfo;
        try {
            this.d = this.i.z(format, videoInfo.getFormats());
            q99.h(j());
            FfmpegTaskScheduler.y().E();
            l();
        } catch (Exception e) {
            ProductionEnv.throwExceptForDebugging(e);
            this.c.x(TaskError.RESOLVE_FORMAT_ERROR, "resolveCB: " + cq2.h(format, null, null, videoInfo.getFormats()));
        }
    }

    public File j() {
        if (this.f == null) {
            this.f = new File(ps1.a(this.b.i()), g.r1(this.b));
        }
        return this.f;
    }

    public final /* synthetic */ void k(boolean z, String str) {
        if (z) {
            this.c.m0(100, GlobalConfig.getAppContext().getResources().getString(R.string.converting), true);
            this.c.A();
            return;
        }
        this.c.x(TaskError.HD_FAILED_TO_MUX, str);
    }

    public final void m(String str, Long l) {
        boolean z;
        Format[] formatArr = this.d;
        int length = formatArr.length;
        boolean z2 = false;
        int i = 0;
        while (true) {
            if (i >= length) {
                break;
            }
            Format format = formatArr[i];
            if (TextUtils.equals(format.getDownloadUrl(), str)) {
                if (format.getSize() <= 0) {
                    format.setSize(l.longValue());
                    z = true;
                }
            } else {
                i++;
            }
        }
        z = false;
        Format[] formatArr2 = this.d;
        int length2 = formatArr2.length;
        long j = 0;
        int i2 = 0;
        while (true) {
            if (i2 < length2) {
                Format format2 = formatArr2[i2];
                if (format2 == null || format2.getSize() <= 0) {
                    break;
                }
                j += format2.getSize();
                i2++;
            } else {
                z2 = z;
                break;
            }
        }
        if (z2 && this.b.d < j) {
            this.c.d0(j);
            gx7 gx7Var = this.c;
            TaskInfo taskInfo = this.b;
            long j2 = taskInfo.c;
            long j3 = taskInfo.e;
            if (j3 <= 0) {
                j3 = 1;
            }
            gx7Var.k0(j2, j3, j, true);
        }
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        w13 w13Var = this.g;
        if (w13Var != null) {
            w13Var.a();
        }
        kg8.b bVar = this.h;
        if (bVar != null) {
            bVar.c();
        }
    }
}
