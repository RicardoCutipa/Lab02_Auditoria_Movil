package com.snaptube.taskManager.task.video;

import android.content.Context;
import android.os.Handler;
import android.text.TextUtils;
import com.snaptube.premium.R;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.video.TTImageAudioCombineTaskDelegate;
import com.snaptube.taskManager.task.video.TTImageAudioCombineTaskDelegate$onPostDownload$1;
import java.io.File;
import kotlin.collections.ArraysKt___ArraysKt;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.cr3;
import o.gx7;
import o.kd2;
import o.q48;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class TTImageAudioCombineTaskDelegate$onPostDownload$1 implements FfmpegTaskScheduler.f {
    public int a;
    public final /* synthetic */ TTImageAudioCombineTaskDelegate b;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[FfmpegTaskScheduler.Status.values().length];
            try {
                iArr[FfmpegTaskScheduler.Status.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FfmpegTaskScheduler.Status.WAITING_FOR_CODEC_PLUGIN.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[FfmpegTaskScheduler.Status.RUNNING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[FfmpegTaskScheduler.Status.PAUSE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[FfmpegTaskScheduler.Status.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[FfmpegTaskScheduler.Status.SUCCESS.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr[FfmpegTaskScheduler.Status.FAILED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr[FfmpegTaskScheduler.Status.CANCELED.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            a = iArr;
        }
    }

    public TTImageAudioCombineTaskDelegate$onPostDownload$1(TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate) {
        this.b = tTImageAudioCombineTaskDelegate;
    }

    public static final void f(TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate, TTImageAudioCombineTaskDelegate$onPostDownload$1 tTImageAudioCombineTaskDelegate$onPostDownload$1, String str) {
        gx7 gx7Var;
        cr3.f(tTImageAudioCombineTaskDelegate, "this$0");
        cr3.f(tTImageAudioCombineTaskDelegate$onPostDownload$1, "this$1");
        cr3.f(str, "$desc");
        gx7Var = tTImageAudioCombineTaskDelegate.b;
        gx7Var.m0(tTImageAudioCombineTaskDelegate$onPostDownload$1.a, str, true);
    }

    public static final void g(FfmpegTaskScheduler.Status status, TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate, TTImageAudioCombineTaskDelegate$onPostDownload$1 tTImageAudioCombineTaskDelegate$onPostDownload$1, String str) {
        gx7 gx7Var;
        Context context;
        gx7 gx7Var2;
        Context context2;
        gx7 gx7Var3;
        Context context3;
        gx7 gx7Var4;
        Context context4;
        Context context5;
        gx7 gx7Var5;
        File w;
        File w2;
        gx7 gx7Var6;
        File[] listFiles;
        gx7 gx7Var7;
        cr3.f(status, "$status");
        cr3.f(tTImageAudioCombineTaskDelegate, "this$0");
        cr3.f(tTImageAudioCombineTaskDelegate$onPostDownload$1, "this$1");
        switch (a.a[status.ordinal()]) {
            case 1:
                gx7Var = tTImageAudioCombineTaskDelegate.b;
                context = tTImageAudioCombineTaskDelegate.a;
                gx7Var.l0(context.getResources().getString(R.string.wait_muxing), true);
                return;
            case 2:
                gx7Var2 = tTImageAudioCombineTaskDelegate.b;
                context2 = tTImageAudioCombineTaskDelegate.a;
                gx7Var2.l0(context2.getResources().getString(R.string.downloading_codec_plugin), true);
                return;
            case 3:
                gx7Var3 = tTImageAudioCombineTaskDelegate.b;
                context3 = tTImageAudioCombineTaskDelegate.a;
                gx7Var3.l0(context3.getResources().getString(R.string.converting), true);
                return;
            case 4:
                TaskInfoDBUtils.t(tTImageAudioCombineTaskDelegate$onPostDownload$1.b().a, TaskInfo.TaskStatus.PAUSED);
                return;
            case 5:
                gx7Var4 = tTImageAudioCombineTaskDelegate.b;
                gx7Var4.B();
                context4 = tTImageAudioCombineTaskDelegate.a;
                String string = context4.getResources().getString(R.string.convert_media_file_warning);
                cr3.e(string, "context.resources.getStr…nvert_media_file_warning)");
                context5 = tTImageAudioCombineTaskDelegate.a;
                q48.m(context5, string);
                return;
            case 6:
                gx7Var5 = tTImageAudioCombineTaskDelegate.b;
                gx7Var5.A();
                return;
            case 7:
                w = tTImageAudioCombineTaskDelegate.w();
                String str2 = "||tempDir:" + w.getPath() + ",Files:";
                w2 = tTImageAudioCombineTaskDelegate.w();
                if (w2.isDirectory() && (listFiles = w2.listFiles()) != null) {
                    str2 = str2 + ArraysKt___ArraysKt.M(listFiles, RequestTimeModel.DELIMITER, null, null, 0, null, new vu2() { // from class: com.snaptube.taskManager.task.video.TTImageAudioCombineTaskDelegate$onPostDownload$1$onStatusChanged$1$1
                        @Override // o.vu2
                        @NotNull
                        public final CharSequence invoke(File file) {
                            String name = file.getName();
                            cr3.e(name, "it.name");
                            return name;
                        }
                    }, 30, null);
                }
                gx7Var6 = tTImageAudioCombineTaskDelegate.b;
                gx7Var6.x(TaskError.MP4_PHOTO_VIDEO, str + str2);
                return;
            case 8:
                if (!TextUtils.isEmpty(str)) {
                    try {
                        gx7Var7 = tTImageAudioCombineTaskDelegate.b;
                        cr3.c(str);
                        gx7Var7.g0(Integer.parseInt(str));
                        return;
                    } catch (Throwable unused) {
                        return;
                    }
                }
                return;
            default:
                return;
        }
    }

    @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
    public void a(int i) {
        Context context;
        Handler handler;
        context = this.b.a;
        final String string = context.getResources().getString(R.string.converting);
        cr3.e(string, "context.resources.getStr…base.R.string.converting)");
        this.a = kd2.b(0, this.a);
        handler = this.b.d;
        final TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate = this.b;
        handler.post(new Runnable() { // from class: o.dw7
            @Override // java.lang.Runnable
            public final void run() {
                TTImageAudioCombineTaskDelegate$onPostDownload$1.f(TTImageAudioCombineTaskDelegate.this, this, string);
            }
        });
    }

    @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
    public TaskInfo b() {
        TaskInfo taskInfo;
        taskInfo = this.b.c;
        return taskInfo;
    }

    @Override // com.snaptube.taskManager.FfmpegTaskScheduler.f
    public void c(final FfmpegTaskScheduler.Status status, final String str) {
        Handler handler;
        cr3.f(status, "status");
        handler = this.b.d;
        final TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate = this.b;
        handler.post(new Runnable() { // from class: o.cw7
            @Override // java.lang.Runnable
            public final void run() {
                TTImageAudioCombineTaskDelegate$onPostDownload$1.g(FfmpegTaskScheduler.Status.this, tTImageAudioCombineTaskDelegate, this, str);
            }
        });
    }
}
