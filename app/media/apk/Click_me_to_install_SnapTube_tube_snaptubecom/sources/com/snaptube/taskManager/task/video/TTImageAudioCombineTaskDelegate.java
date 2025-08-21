package com.snaptube.taskManager.task.video;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.support.v4.media.session.PlaybackStateCompat;
import androidx.core.view.ViewCompat;
import com.phoenix.download.DownloadRequest;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.taskManager.FfmpegTaskScheduler;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.task.video.TTImageAudioCombineTaskDelegate;
import com.snaptube.taskManager.task.video.g;
import com.snaptube.util.ProductionEnv;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.bu0;
import o.cr3;
import o.di2;
import o.gx7;
import o.i14;
import o.kg8;
import o.nf1;
import o.o18;
import o.ps1;
import o.q99;
import o.ql5;
import o.tu2;
import o.vu0;
import o.wu;
import o.yx7;
import o.zp7;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class TTImageAudioCombineTaskDelegate implements g.c {
    public static final a l = new a(null);
    public final Context a;
    public final gx7 b;
    public final TaskInfo c;
    public final Handler d;
    public VideoInfo e;
    public Format f;
    public final i14 g;
    public long h;
    public final i14 i;
    public kg8.b j;
    public long k;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public static final class b extends wu.c {
        public b() {
        }

        @Override // o.wu.c
        public void a() {
            TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate = TTImageAudioCombineTaskDelegate.this;
            tTImageAudioCombineTaskDelegate.C(tTImageAudioCombineTaskDelegate.k);
        }

        @Override // o.wu.c
        /* renamed from: c */
        public void b(ql5 ql5Var) {
            Long l;
            long longValue;
            TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate = TTImageAudioCombineTaskDelegate.this;
            long j = tTImageAudioCombineTaskDelegate.k;
            if (ql5Var != null) {
                l = (Long) ql5Var.b;
            } else {
                l = null;
            }
            if (l == null) {
                longValue = 0;
            } else {
                longValue = l.longValue();
            }
            tTImageAudioCombineTaskDelegate.k = j + longValue;
        }
    }

    public TTImageAudioCombineTaskDelegate(Context context, gx7 gx7Var, TaskInfo taskInfo) {
        cr3.f(context, "context");
        cr3.f(gx7Var, "task");
        cr3.f(taskInfo, "taskInfo");
        this.a = context;
        this.b = gx7Var;
        this.c = taskInfo;
        this.d = new Handler(yx7.d());
        this.g = kotlin.b.b(new tu2() { // from class: com.snaptube.taskManager.task.video.TTImageAudioCombineTaskDelegate$formats$2
            @Override // o.tu2
            @NotNull
            public final ArrayList<Format> invoke() {
                return new ArrayList<>();
            }
        });
        this.h = -1L;
        this.i = kotlin.b.b(new tu2() { // from class: com.snaptube.taskManager.task.video.TTImageAudioCombineTaskDelegate$tempDir$2
            {
                super(0);
            }

            @Override // o.tu2
            @NotNull
            public final File invoke() {
                TaskInfo taskInfo2;
                TaskInfo taskInfo3;
                taskInfo2 = TTImageAudioCombineTaskDelegate.this.c;
                String a2 = ps1.a(taskInfo2.i());
                taskInfo3 = TTImageAudioCombineTaskDelegate.this.c;
                return new File(a2, g.r1(taskInfo3));
            }
        });
    }

    private final void r() {
        if (this.h > 0) {
            FfmpegTaskScheduler.y().n(this.h);
            this.h = -1L;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final File w() {
        return (File) this.i.getValue();
    }

    public static final void z(TTImageAudioCombineTaskDelegate tTImageAudioCombineTaskDelegate) {
        cr3.f(tTImageAudioCombineTaskDelegate, "this$0");
        di2.q(tTImageAudioCombineTaskDelegate.w());
    }

    public final void A(String str, int i, int i2) {
        VideoInfo videoInfo;
        VideoInfo videoInfo2;
        char c = 0;
        int i3 = 1;
        int i4 = 1;
        while (true) {
            zp7 zp7Var = zp7.a;
            Locale locale = Locale.US;
            Object[] objArr = new Object[i3];
            objArr[c] = Integer.valueOf(i4);
            String format = String.format(locale, str, Arrays.copyOf(objArr, i3));
            cr3.e(format, "format(...)");
            if (!new File(format).exists()) {
                VideoInfo videoInfo3 = this.e;
                if (videoInfo3 == null) {
                    cr3.w("videoInfo");
                    videoInfo = null;
                } else {
                    videoInfo = videoInfo3;
                }
                throw new IOException("file does not exist:" + format + ", originUrl:" + videoInfo.getSource());
            }
            Bitmap decodeFile = BitmapFactory.decodeFile(format);
            if (decodeFile == null) {
                VideoInfo videoInfo4 = this.e;
                if (videoInfo4 == null) {
                    cr3.w("videoInfo");
                    videoInfo2 = null;
                } else {
                    videoInfo2 = videoInfo4;
                }
                throw new IOException("decodeFile file failed:" + format + ", originUrl:" + videoInfo2.getSource());
            }
            double width = decodeFile.getWidth();
            double height = decodeFile.getHeight();
            double min = Math.min(i / width, i2 / height);
            int i5 = (int) (width * min);
            int i6 = (int) (height * min);
            Bitmap createBitmap = Bitmap.createBitmap(i, i2, Bitmap.Config.RGB_565);
            cr3.e(createBitmap, "createBitmap(targetWidth…t, Bitmap.Config.RGB_565)");
            Canvas canvas = new Canvas(createBitmap);
            Paint paint = new Paint();
            paint.setColor(ViewCompat.MEASURED_STATE_MASK);
            canvas.drawRect(0.0f, 0.0f, i, i2, paint);
            int i7 = (i - i5) / 2;
            int i8 = (i2 - i6) / 2;
            canvas.drawBitmap(decodeFile, (Rect) null, new Rect(i7, i8, i5 + i7, i6 + i8), paint);
            String path = w().getPath();
            String format2 = String.format(locale, "image%03d.jpg", Arrays.copyOf(new Object[]{Integer.valueOf(i4)}, 1));
            cr3.e(format2, "format(...)");
            FileOutputStream fileOutputStream = new FileOutputStream(new File(path + "/" + format2));
            try {
                createBitmap.compress(Bitmap.CompressFormat.JPEG, 30, fileOutputStream);
                bu0.a(fileOutputStream, null);
                decodeFile.recycle();
                createBitmap.recycle();
                i3 = 1;
                i4++;
                c = 0;
            } finally {
            }
        }
    }

    public final void B() {
        long j;
        long j2 = 0;
        for (Format format : v()) {
            if (format.isImage()) {
                j = 174080;
            } else {
                j = PlaybackStateCompat.ACTION_SET_CAPTIONING_ENABLED;
            }
            j2 += j;
        }
        C(j2);
        kg8.b bVar = this.j;
        if (bVar != null) {
            bVar.c();
        }
        this.k = 0L;
        ArrayList arrayList = new ArrayList();
        Iterator it2 = v().iterator();
        while (it2.hasNext()) {
            Format format2 = (Format) it2.next();
            if (format2.getSize() <= 0) {
                arrayList.add(format2.getDownloadUrl());
            } else {
                this.k += format2.getSize();
            }
        }
        if (arrayList.size() <= 0) {
            return;
        }
        Format format3 = this.f;
        if (format3 == null) {
            cr3.w("targetFormat");
            format3 = null;
        }
        this.j = new kg8.b(arrayList, format3.getHeaders(), new b());
        PhoenixApplication.B().M().b(this.j);
    }

    public final void C(long j) {
        if (j > this.c.d) {
            this.b.d0(j);
            gx7 gx7Var = this.b;
            TaskInfo taskInfo = this.c;
            gx7Var.k0(taskInfo.c, taskInfo.e, j, true);
        }
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void a() {
        kg8.b bVar = this.j;
        if (bVar != null) {
            bVar.c();
        }
        r();
        try {
            A(y(), 1080, 1920);
        } catch (Exception e) {
            ProductionEnv.logException("UnExpectedException", e);
        }
        this.h = FfmpegTaskScheduler.y().u(y(), x(), this.c.i(), q(), new TTImageAudioCombineTaskDelegate$onPostDownload$1(this));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void b() {
        o18.i(new Runnable() { // from class: o.bw7
            @Override // java.lang.Runnable
            public final void run() {
                TTImageAudioCombineTaskDelegate.z(TTImageAudioCombineTaskDelegate.this);
            }
        });
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public File c(int i) {
        return new File(w(), u(i));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public DownloadRequest d(int i) {
        Object obj = v().get(i);
        cr3.e(obj, "formats[index]");
        return s((Format) obj, u(i));
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void e() {
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public int f() {
        return v().size();
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void g(VideoInfo videoInfo, Format format) {
        cr3.f(videoInfo, "videoInfo");
        cr3.f(format, "targetFormat");
        this.e = videoInfo;
        this.f = format;
        List<Format> formats = videoInfo.getFormats();
        cr3.e(formats, "videoInfo.formats");
        ArrayList arrayList = new ArrayList();
        for (Object obj : formats) {
            if (((Format) obj).isImage()) {
                arrayList.add(obj);
            }
        }
        List M0 = CollectionsKt___CollectionsKt.M0(arrayList);
        M0.add(format);
        v().addAll(M0);
        q99.h(w());
        FfmpegTaskScheduler.y().E();
        B();
    }

    @Override // com.snaptube.taskManager.task.video.g.c
    public void onDestroy() {
        r();
        kg8.b bVar = this.j;
        if (bVar != null) {
            bVar.c();
        }
    }

    public final long q() {
        ArrayList<Format> v = v();
        int i = 0;
        if (!(v instanceof Collection) || !v.isEmpty()) {
            for (Format format : v) {
                if (format.isImage() && (i = i + 1) < 0) {
                    vu0.r();
                }
            }
        }
        long j = i * 3;
        VideoInfo videoInfo = this.e;
        if (videoInfo == null) {
            cr3.w("videoInfo");
            videoInfo = null;
        }
        return Math.max(j, videoInfo.getDurationInSecond());
    }

    public final DownloadRequest s(Format format, String str) {
        long j;
        DownloadRequest.a a2 = DownloadRequest.a();
        VideoInfo videoInfo = this.e;
        VideoInfo videoInfo2 = null;
        if (videoInfo == null) {
            cr3.w("videoInfo");
            videoInfo = null;
        }
        DownloadRequest.a D = a2.B(videoInfo.getTitle()).D(format.getDownloadUrl());
        VideoInfo videoInfo3 = this.e;
        if (videoInfo3 == null) {
            cr3.w("videoInfo");
            videoInfo3 = null;
        }
        DownloadRequest.a z = D.y(videoInfo3.getThumbnailUrl()).w(q99.S(format.getExt())).z(t(format, str));
        if (format.getSize() > 0) {
            j = format.getSize();
        } else {
            j = -1;
        }
        DownloadRequest.a C = z.C(j);
        VideoInfo videoInfo4 = this.e;
        if (videoInfo4 == null) {
            cr3.w("videoInfo");
            videoInfo4 = null;
        }
        DownloadRequest.a v = C.v(IntentUtil.DURATION, String.valueOf(videoInfo4.getDurationInSecond()));
        VideoInfo videoInfo5 = this.e;
        if (videoInfo5 == null) {
            cr3.w("videoInfo");
            videoInfo5 = null;
        }
        DownloadRequest.a v2 = v.v(Format.Fields.THUMBNAIL, videoInfo5.getThumbnailUrl());
        VideoInfo videoInfo6 = this.e;
        if (videoInfo6 == null) {
            cr3.w("videoInfo");
        } else {
            videoInfo2 = videoInfo6;
        }
        DownloadRequest u = v2.A(videoInfo2.getSource()).x(format.getHeaders()).v(SnaptubeAdModel.KEY_FORMAT, format.getTag()).u();
        cr3.e(u, "newBuilder()\n      .setT…ormat.tag)\n      .build()");
        return u;
    }

    public final String t(Format format, String str) {
        VideoInfo videoInfo = this.e;
        VideoInfo videoInfo2 = null;
        if (videoInfo == null) {
            cr3.w("videoInfo");
            videoInfo = null;
        }
        try {
            String M = q99.M(videoInfo.getSource() + format.getTag() + str);
            cr3.e(M, "{\n      YoutubeDownloadUtil.md5(token)\n    }");
            return M;
        } catch (NoSuchAlgorithmException unused) {
            VideoInfo videoInfo3 = this.e;
            if (videoInfo3 == null) {
                cr3.w("videoInfo");
            } else {
                videoInfo2 = videoInfo3;
            }
            return videoInfo2.getSource().hashCode() + "-" + format.getTag().hashCode() + "-" + str.hashCode();
        }
    }

    public final String u(int i) {
        if (((Format) v().get(i)).isImage()) {
            zp7 zp7Var = zp7.a;
            String format = String.format(Locale.US, "image%03d.jpg", Arrays.copyOf(new Object[]{Integer.valueOf(i + 1)}, 1));
            cr3.e(format, "format(...)");
            return format;
        }
        return "audio.tmp";
    }

    public final ArrayList v() {
        return (ArrayList) this.g.getValue();
    }

    public final String x() {
        String path = w().getPath();
        return path + "/audio.tmp";
    }

    public final String y() {
        String path = w().getPath();
        return path + "/image%03d.jpg";
    }
}
