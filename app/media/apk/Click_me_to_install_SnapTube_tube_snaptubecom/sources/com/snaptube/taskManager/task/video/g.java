package com.snaptube.taskManager.task.video;

import android.content.ContentValues;
import android.content.Context;
import android.os.SystemClock;
import android.text.TextUtils;
import android.util.Pair;
import com.dayuwuxian.em.api.proto.PluginInfo;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.phoenix.download.DownloadInfo;
import com.phoenix.download.DownloadRequest;
import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.ads.selfbuild.request.model.SnaptubeAdModel;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.ExtractResult;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.plugin.PluginId;
import com.snaptube.plugin.extension.chooseformat.subtitles.SubtitleManager;
import com.snaptube.premium.LoginState;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.extractor.ExtractorDiskCache;
import com.snaptube.premium.extractor.a;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.lyric.LyricManager;
import com.snaptube.premium.lyric.SongEntity;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.premium.youtube.YtbLoginStatusHelper;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.taskManager.task.TaskError;
import com.snaptube.taskManager.task.TaskException;
import com.snaptube.taskManager.task.TaskTrace;
import com.snaptube.util.ProductionEnv;
import com.snaptube.video.videoextractor.impl.facebook.FacebookCodec;
import com.snaptube.video.videoextractor.impl.tiktok.TikTokCodec;
import com.vungle.ads.internal.presenter.NativeAdPresenter;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import javax.inject.Inject;
import net.pubnative.library.request.PubnativeRequest;
import o.ag4;
import o.bw2;
import o.dd2;
import o.dd8;
import o.dg4;
import o.di2;
import o.er8;
import o.fb1;
import o.gb2;
import o.hb9;
import o.jv2;
import o.kj3;
import o.ko8;
import o.nf3;
import o.nr7;
import o.ny5;
import o.o18;
import o.pu2;
import o.pu6;
import o.q18;
import o.q99;
import o.qr7;
import o.qs1;
import o.r68;
import o.t18;
import o.tu2;
import o.vx7;
import o.w18;
import o.w3;
/* loaded from: classes4.dex */
public class g extends qs1 {
    public VideoInfo n;

    /* renamed from: o  reason: collision with root package name */
    public Format f490o;
    public c p;
    public qr7 q;
    public com.snaptube.taskManager.task.video.a r;
    @Inject
    er8 s;
    public boolean t;

    /* loaded from: classes4.dex */
    public class a extends nr7 {
        public a() {
        }

        @Override // o.qd5
        /* renamed from: c */
        public void onNext(Format format) {
        }

        @Override // o.qd5
        public void onCompleted() {
            if (g.this.n == null || g.this.f490o == null) {
                g.this.u1(null);
                return;
            }
            g.this.w1();
            g.this.r.J();
            g.this.V1();
            g.this.N1();
        }

        @Override // o.qd5
        public void onError(Throwable th) {
            if (g.this.n != null && g.this.f490o == null && VideoInfo.ExtractFrom.CACHE == g.this.n.getExtractFrom()) {
                g.this.T1(true);
            } else if (th instanceof TimeoutException) {
                g.this.u1(new TaskException(TaskError.EXTRACT_VIDEO_INFO_TIME_OUT));
            } else {
                g.this.u1(th);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements Runnable {
        public final /* synthetic */ File a;
        public final /* synthetic */ File b;
        public final /* synthetic */ String c;
        public final /* synthetic */ TaskError d;

        /* loaded from: classes4.dex */
        public class a implements qs1.g {

            /* renamed from: com.snaptube.taskManager.task.video.g$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes4.dex */
            public class RunnableC0462a implements Runnable {
                public final /* synthetic */ String a;

                public RunnableC0462a(String str) {
                    this.a = str;
                }

                @Override // java.lang.Runnable
                public void run() {
                    g.this.i1(this.a);
                }
            }

            public a() {
            }

            @Override // o.qs1.g
            public void onSuccess(String str) {
                o18.k(new RunnableC0462a(str));
            }
        }

        public b(File file, File file2, String str, TaskError taskError) {
            this.a = file;
            this.b = file2;
            this.c = str;
            this.d = taskError;
        }

        @Override // java.lang.Runnable
        public void run() {
            g.this.B0(this.a, this.b, this.c, this.d, new a());
        }
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a();

        void b();

        File c(int i);

        DownloadRequest d(int i);

        void e();

        int f();

        void g(VideoInfo videoInfo, Format format);

        void onDestroy();
    }

    /* loaded from: classes4.dex */
    public interface d {
        void a(g gVar);
    }

    public g(Context context, TaskInfo taskInfo) {
        super(context, taskInfo);
        this.t = false;
        ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).a(this);
    }

    public static /* synthetic */ dd8 A1() {
        return null;
    }

    public static /* synthetic */ void H1(SongEntity songEntity) {
    }

    public static void K1(String str, String str2) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Task").setAction("download_format").setProperty("format_tag", bw2.k(str)).setProperty("download_tag", bw2.k(str2));
        reportPropertyBuilder.reportEvent();
    }

    public static Format R1(VideoInfo videoInfo, String str, String str2) {
        if (!TextUtils.isEmpty(str2)) {
            for (Format format : videoInfo.getFormats()) {
                if (TextUtils.equals(format.getTag(), str2)) {
                    return format;
                }
            }
        }
        Format closestFormat = videoInfo.getClosestFormat(str);
        if (closestFormat == null) {
            return null;
        }
        K1(str2, closestFormat.getTag());
        return closestFormat;
    }

    public static boolean S1(TaskInfo taskInfo) {
        String C = di2.C(taskInfo.i());
        TaskInfo.TaskType taskType = taskInfo.b;
        if (taskType != TaskInfo.TaskType.TASK_M4A && taskType != TaskInfo.TaskType.TASK_MP3 && !MediaUtil.h(C)) {
            return false;
        }
        return true;
    }

    public static DownloadRequest k1(VideoInfo videoInfo, Format format) {
        return l1(videoInfo, format, false);
    }

    public static DownloadRequest l1(VideoInfo videoInfo, Format format, boolean z) {
        long j;
        String str = null;
        if (videoInfo == null) {
            return null;
        }
        DownloadRequest.a z2 = DownloadRequest.a().B(videoInfo.getTitle()).D(format.getDownloadUrl()).y(videoInfo.getThumbnailUrl()).w(q99.S(format.getExt())).z(q99.s(videoInfo, format, z));
        if (format.getSize() > 0) {
            j = format.getSize();
        } else {
            j = -1;
        }
        DownloadRequest.a v = z2.C(j).v(IntentUtil.DURATION, String.valueOf(videoInfo.getDurationInSecond())).v(Format.Fields.THUMBNAIL, videoInfo.getThumbnailUrl()).A(videoInfo.getSource()).x(format.getHeaders()).v(SnaptubeAdModel.KEY_FORMAT, format.getTag());
        if (videoInfo.getYtServerAbrStream() != null) {
            str = videoInfo.getYtServerAbrStream().a;
        }
        return v.v("video_playback_config", str).v(Format.Fields.LAST_MODIFIED, format.getLastModified()).v("itag", String.valueOf(format.getOriginTag())).u();
    }

    public static String r1(TaskInfo taskInfo) {
        return q99.i(q99.O("." + taskInfo.a + "-" + taskInfo.w), org.mozilla.javascript.Context.VERSION_1_7);
    }

    @Override // o.qs1
    public void A0() {
        C0();
        if (this.p != null) {
            this.h = SystemClock.uptimeMillis();
            TaskInfoDBUtils.e1(this.d);
            this.p.a();
        }
    }

    public final /* synthetic */ void B1(Throwable th, RxBus.d dVar) {
        U1();
        int i = dVar.b;
        if (i != 1) {
            if (i == 2) {
                O1(th);
                return;
            }
            return;
        }
        Q1();
        T1(true);
    }

    public final /* synthetic */ void C1(Throwable th, Throwable th2) {
        if (th2 instanceof TimeoutException) {
            ProductionEnv.d(PluginId.SITE_EXTRACTOR.getName(), "time out");
            O1(th);
            return;
        }
        ProductionEnv.logException("RxjavaExecuteException", th2);
    }

    public final /* synthetic */ rx.c D1(Throwable th) {
        String str;
        if (Config.k3() && !TextUtils.isEmpty(this.d.n())) {
            ExtractResult a2 = ExtractorDiskCache.a.a(this.d.n(), false);
            if (ExtractResult.l(a2)) {
                a2.j().setExtractFrom(VideoInfo.ExtractFrom.DISK_CACHE);
                return rx.c.O(a2.j());
            }
        }
        if (!Config.k4()) {
            return rx.c.B(th);
        }
        if (hb9.B(this.d.n())) {
            if (!TextUtils.isEmpty(this.d.q)) {
                str = this.d.q;
            } else {
                str = this.d.p;
            }
            YoutubeCodec queryCodec = YoutubeCodec.queryCodec(str);
            if (queryCodec != null && queryCodec.isNeedNativeMux()) {
                return rx.c.B(th);
            }
        }
        VideoInfo a3 = vx7.a(this.d);
        if (a3 != null && a3.isValid()) {
            return rx.c.O(a3);
        }
        return rx.c.B(th);
    }

    public final /* synthetic */ void E1(VideoInfo videoInfo) {
        if (videoInfo != null) {
            if (TextUtils.isEmpty(videoInfo.getTitle())) {
                videoInfo.setTitle(this.d.k);
            }
            if (TextUtils.isEmpty(videoInfo.getThumbnailUrl())) {
                videoInfo.setThumbnailUrl(this.d.l);
            }
            this.n = videoInfo;
            return;
        }
        throw new TaskException(TaskError.EXTRACT_VIDEO_INFO_FAILED);
    }

    public final /* synthetic */ Format F1(VideoInfo videoInfo) {
        if (this.d.r == DownloadInfo.ContentType.AUDIO && videoInfo.getDurationInSecond() > 900 && !YoutubeCodec.isM4aTag(this.d.p) && GlobalConfig.isNeedFilterM4AInLargeAudio()) {
            String str = this.d.p;
            YoutubeCodec youtubeCodec = YoutubeCodec.M4A_128K;
            if (!TextUtils.equals(str, youtubeCodec.getTag())) {
                this.d.W = true;
            }
            return R1(videoInfo, this.d.p, youtubeCodec.getTag());
        }
        TaskInfo taskInfo = this.d;
        return R1(videoInfo, taskInfo.p, taskInfo.q);
    }

    public final /* synthetic */ void G1(Format format) {
        if (format != null) {
            ProductionEnv.d(PubnativeRequest.Parameters.TEST, "finalFormat = " + format.getTag());
            this.f490o = format;
            X1();
            o1();
            if (format.isAudio()) {
                kj3.l(this.b, q99.F(this.n));
            }
            if (FacebookCodec.d(this.d.q)) {
                TaskInfo taskInfo = this.d;
                taskInfo.P(FacebookCodec.a(taskInfo.i()));
                TaskInfo taskInfo2 = this.d;
                if (taskInfo2.G && !TextUtils.isEmpty(taskInfo2.M)) {
                    TaskInfo taskInfo3 = this.d;
                    taskInfo3.M = FacebookCodec.a(taskInfo3.M);
                }
                TaskInfo taskInfo4 = this.d;
                TaskInfoDBUtils.W0(taskInfo4.a, taskInfo4.p, taskInfo4.q, taskInfo4.i(), this.d.M);
            } else if (!TextUtils.equals(this.d.q, format.getTag())) {
                this.d.q = format.getTag();
                YoutubeCodec queryCodec = YoutubeCodec.queryCodec(this.d.p);
                YoutubeCodec queryCodec2 = YoutubeCodec.queryCodec(format.getTag());
                if (queryCodec != null && queryCodec2 != null && queryCodec.getOriginTag() != queryCodec2.getOriginTag()) {
                    String B = q99.B(new Format.Builder(queryCodec).a());
                    String i = this.d.i();
                    if (i.contains(B)) {
                        this.d.P(i.replace(B, q99.B(format)));
                        this.d.p = format.getTag();
                    }
                    TaskInfo taskInfo5 = this.d;
                    TaskInfoDBUtils.W0(taskInfo5.a, taskInfo5.p, taskInfo5.q, taskInfo5.i(), null);
                } else {
                    TaskInfo taskInfo6 = this.d;
                    TaskInfoDBUtils.U0(taskInfo6.a, taskInfo6.q);
                }
            }
            TaskInfo taskInfo7 = this.d;
            taskInfo7.L(Format.Fields.ORIGIN_TAG, format.getOriginTag() + "");
            return;
        }
        TaskError taskError = TaskError.FORMAT_NOT_FOUND;
        VideoInfo videoInfo = this.n;
        TaskInfo taskInfo8 = this.d;
        throw new TaskException(taskError, r68.g(videoInfo, taskInfo8.p, taskInfo8.q));
    }

    public final /* synthetic */ void J1(Format format) {
        c j1 = j1();
        this.p = j1;
        j1.g(this.n, format);
    }

    public final boolean L1() {
        VideoInfo videoInfo;
        if (this.f490o == null || (videoInfo = this.n) == null || videoInfo.getFormats() == null || !this.s.x(this.f490o)) {
            return false;
        }
        for (Format format : this.s.z(this.f490o, this.n.getFormats())) {
            if (format == null) {
                return false;
            }
        }
        return true;
    }

    public final rx.c M1(boolean z) {
        return t1(z).c0(new pu2() { // from class: o.cn8
            @Override // o.pu2
            public final Object call(Object obj) {
                rx.c D1;
                D1 = com.snaptube.taskManager.task.video.g.this.D1((Throwable) obj);
                return D1;
            }
        }).Q().w(new w3() { // from class: o.dn8
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.taskManager.task.video.g.this.E1((VideoInfo) obj);
            }
        }).S(new pu2() { // from class: o.en8
            @Override // o.pu2
            public final Object call(Object obj) {
                Format F1;
                F1 = com.snaptube.taskManager.task.video.g.this.F1((VideoInfo) obj);
                return F1;
            }
        }).w(new w3() { // from class: o.fn8
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.taskManager.task.video.g.this.G1((Format) obj);
            }
        });
    }

    public final void N1() {
        String str;
        TaskInfo taskInfo = this.d;
        taskInfo.f = 0L;
        if (this.n.getExtractFrom() != null) {
            str = this.n.getExtractFrom().name();
        } else {
            str = "";
        }
        taskInfo.R = str;
        TaskTrace.begin(this.f490o.getDownloadUrl());
        TaskTrace.log(this.f490o.getDownloadUrl(), "source url:", this.d.n(), "\ndownload url:", this.f490o.getDownloadUrl());
        TaskTrace.mapUrl(String.valueOf(this.d.a), this.f490o.getDownloadUrl());
        m1();
        D0();
    }

    @Override // o.gx7
    public void O(nf3 nf3Var) {
        super.O(nf3Var);
        String str = "extractorType:" + q1() + "; extractFrom:" + p1() + "; ";
        if (TextUtils.equals(nf3Var.getAction(), "fail")) {
            nf3Var.setProperty("error", str + ((String) nf3Var.getPropertyMap().get("error")));
        } else {
            nf3Var.setProperty("error", str);
        }
        VideoInfo videoInfo = this.n;
        if (videoInfo != null) {
            nf3Var.setProperty("creator_id", videoInfo.getArtist());
        }
        h1(nf3Var);
        f1(nf3Var);
        g1(nf3Var);
    }

    public final void O1(Throwable th) {
        V1();
        W1(th);
        if (th != null) {
            if (th instanceof TaskException) {
                y(((TaskException) th).getError(), th.getMessage(), t18.c(th));
                return;
            }
            TaskError taskError = TaskError.EXTRACT_VIDEO_INFO_FAILED;
            y(taskError, "unknown:" + th.getMessage(), t18.c(th));
            return;
        }
        x(TaskError.EXTRACT_VIDEO_INFO_FAILED, null);
    }

    public void P1(File file, File file2, String str, TaskError taskError) {
        o18.i(new b(file, file2, str, taskError));
    }

    @Override // o.qs1, o.gx7
    public void Q() {
        super.Q();
        c cVar = this.p;
        if (cVar != null) {
            cVar.e();
        }
    }

    public final void Q1() {
        this.d.N = 0L;
    }

    @Override // o.gx7
    public void R() {
        super.R();
        c cVar = this.p;
        if (cVar != null) {
            cVar.b();
        }
        if (ag4.k(this.d.i())) {
            ag4.d(this.d.i());
        }
    }

    @Override // o.gx7
    public void T() {
        super.T();
        c cVar = this.p;
        if (cVar != null) {
            cVar.onDestroy();
        }
        U1();
    }

    public final void T1(boolean z) {
        M1(z).w(new w3() { // from class: o.wm8
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.taskManager.task.video.g.this.J1((Format) obj);
            }
        }).I0(Config.I(), TimeUnit.SECONDS).M0().g(new a());
    }

    public final void U1() {
        qr7 qr7Var = this.q;
        if (qr7Var != null && !qr7Var.isUnsubscribed()) {
            this.q.unsubscribe();
        }
    }

    @Override // o.qs1, o.gx7
    public void V(DownloadInfo downloadInfo) {
        super.V(downloadInfo);
        if (downloadInfo.getStatus() == DownloadInfo.Status.SUCCESS && (YoutubeCodec.isWebM2Mp3Tag(this.d.q) || YoutubeCodec.isYoutubeWebMTag(this.d.q))) {
            b0();
        }
        if (downloadInfo.d() != null && downloadInfo.d().d() == 3001) {
            this.d.p0 = TaskInfo.FailReason.DOWNLOAD_TIMEOUT;
            f0();
        }
    }

    public final void V1() {
        TaskInfo taskInfo = this.d;
        long j = taskInfo.N;
        if (j > 0) {
            return;
        }
        taskInfo.N = j + (SystemClock.uptimeMillis() - this.g);
    }

    public final void W1(Throwable th) {
        if (th == null) {
            return;
        }
        String message = th.getMessage();
        String string = this.b.getString(R.string.the_video_may_be_unplayable);
        if (gb2.g(message)) {
            TaskInfo taskInfo = this.d;
            taskInfo.p0 = TaskInfo.FailReason.EXTRACT_LOGIN_REQUIRED;
            taskInfo.q0 = w18.h(th, string);
        } else if (gb2.k(message)) {
            TaskInfo taskInfo2 = this.d;
            taskInfo2.p0 = TaskInfo.FailReason.EXTRACT_STATUS_ERROR;
            taskInfo2.q0 = w18.h(th, string);
        } else if (gb2.m(message)) {
            TaskInfo taskInfo3 = this.d;
            taskInfo3.p0 = TaskInfo.FailReason.EXTRACT_UNPLAYABLE;
            taskInfo3.q0 = w18.h(th, string);
        } else if (gb2.l(message)) {
            TaskInfo taskInfo4 = this.d;
            taskInfo4.p0 = TaskInfo.FailReason.EXTRACT_LIVE_STREAM_OFFLINE;
            taskInfo4.q0 = w18.h(th, string);
        } else if (gb2.n(th)) {
            TaskInfo taskInfo5 = this.d;
            taskInfo5.p0 = TaskInfo.FailReason.EXTRACT_HTTP_UNAUTHORIZED;
            taskInfo5.q0 = s1();
        } else if (x1(th)) {
            this.d.p0 = TaskInfo.FailReason.EXTRACT_TIMEOUT;
        } else if (gb2.i(t18.b(th))) {
            TaskInfo taskInfo6 = this.d;
            taskInfo6.p0 = TaskInfo.FailReason.EXTRACT_MEDIA_UNAVAILABLE;
            taskInfo6.q0 = this.b.getString(R.string.the_content_might_be_unavailable);
        } else {
            this.d.p0 = TaskInfo.FailReason.UNDEFINED;
        }
        f0();
    }

    @Override // o.gx7
    public boolean X() {
        super.X();
        T1(true);
        return true;
    }

    public final void X1() {
        int i;
        TaskInfo taskInfo = this.d;
        if (!taskInfo.W) {
            return;
        }
        String str = taskInfo.k;
        if (q99.J(str) || this.d.f0) {
            str = q99.v(this.n.getTitle(), this.f490o);
        }
        TaskInfo a2 = new TaskInfo.b().c(this.d.e()).o(this.n.getSource()).i(this.f490o).t(str).s(this.n.getThumbnailUrl()).m(this.n.getDurationInSecond()).n(this.n.getMetaKey()).u(this.f490o.getSize()).g(this.n.getExtractorType()).a();
        if (TextUtils.isEmpty(str)) {
            str = q99.C();
        }
        ContentValues contentValues = new ContentValues();
        contentValues.put("title", str);
        contentValues.put("thumbnailUrl", a2.l);
        contentValues.put("media_duration", Long.valueOf(a2.s));
        contentValues.put("meta_key", a2.y);
        contentValues.put("referer", a2.n());
        contentValues.put("requestUrl", a2.f487o);
        contentValues.put("formatTag", a2.p);
        contentValues.put("finalFormatTag", a2.q);
        contentValues.put("contentType", a2.r.name());
        contentValues.put("content_type2", a2.B.name());
        contentValues.put("content_type2", a2.B.name());
        if (this.d.x) {
            i = 1;
        } else {
            i = -1;
        }
        contentValues.put("visible", Integer.valueOf(i));
        long j = a2.d;
        if (j > 0) {
            contentValues.put(DownloadModel.TOTAL_BYTES, Long.valueOf(j));
        }
        try {
            TaskInfo taskInfo2 = this.d;
            taskInfo2.W = false;
            taskInfo2.M(this.n.getReportData());
            contentValues.put("extra", this.d.h());
        } catch (Exception e) {
            e.printStackTrace();
        }
        synchronized (g.class) {
            try {
                String n1 = n1(str);
                if (!TextUtils.isEmpty(n1)) {
                    if (!this.d.G) {
                        a2.P(n1);
                    } else {
                        a2.M = n1;
                        a2.P(LockManager.a.D(n1));
                    }
                    contentValues.put("filePath", a2.i());
                    TaskInfoDBUtils.a1(this.d.a, contentValues, true);
                } else {
                    throw new TaskException(TaskError.FILE_PATH_EMPTY);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        TaskInfo M0 = TaskInfoDBUtils.M0(this.d.a);
        if (M0 != null) {
            this.d = M0;
            return;
        }
        throw new TaskException(TaskError.TASK_DELETE);
    }

    @Override // o.qs1, o.gx7
    public void Y() {
        boolean z;
        if (this.d.g0 == 0) {
            z = true;
        } else {
            z = false;
        }
        this.t = z;
        super.Y();
        this.d.Q++;
        T1(false);
        if (hb9.B(this.d.n())) {
            LyricManager.U(this.d, false).x0(pu6.d()).s0(new w3() { // from class: o.zm8
                @Override // o.w3
                public final void call(Object obj) {
                    com.snaptube.taskManager.task.video.g.H1((SongEntity) obj);
                }
            }, new w3() { // from class: o.an8
                @Override // o.w3
                public final void call(Object obj) {
                    ProductionEnv.errorLog("download lyric fail", (Throwable) obj);
                }
            });
        }
    }

    public final void f1(nf3 nf3Var) {
        if (this.d != null && TextUtils.equals(nf3Var.getAction(), "ok")) {
            nf3Var.setProperty("meta_details", MetaInfoHelper.y(this.d.i(), this.d.z()));
        }
    }

    public final void g1(nf3 nf3Var) {
        Format format;
        if (this.d != null && (format = this.f490o) != null && format.isVideo()) {
            nf3Var.setProperty(CampaignEx.JSON_KEY_VIDEO_RESOLUTION, this.f490o.getWidth() + SnapAdConstants.KEY_X + this.f490o.getHeight());
        }
    }

    public final void h1(nf3 nf3Var) {
        Pair pair;
        Format[] z;
        Format format;
        VideoInfo videoInfo = this.n;
        if (videoInfo == null || this.f490o == null || !hb9.B(videoInfo.getSource())) {
            return;
        }
        if (this.f490o.isAudio()) {
            pair = hb9.F(this.f490o.getDownloadUrl());
        } else if (this.s.x(this.f490o) && (z = this.s.z(this.f490o, this.n.getFormats())) != null && z.length > 1 && (format = z[1]) != null) {
            pair = hb9.F(format.getDownloadUrl());
        } else {
            pair = null;
        }
        if (pair == null) {
            return;
        }
        String str = (String) pair.first;
        String str2 = (String) pair.second;
        if (!TextUtils.isEmpty(str)) {
            nf3Var.setProperty("xtags_acont", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            nf3Var.setProperty("xtags_lang", str2);
        }
    }

    public void i1(final String str) {
        if (!S1(this.d)) {
            K0(str);
            return;
        }
        w1();
        o18.i(new Runnable() { // from class: o.bn8
            @Override // java.lang.Runnable
            public final void run() {
                com.snaptube.taskManager.task.video.g.this.z1(str);
            }
        });
    }

    public final c j1() {
        String C = di2.C(this.d.i());
        if (!YoutubeCodec.isMp3Tag(this.d.q) && !dd2.j(this.d.q)) {
            if (YoutubeCodec.isWebM2Mp3Tag(this.d.q)) {
                return new j(this.b, this, this.d);
            }
            if (YoutubeCodec.isYoutubeWebMTag(this.d.q)) {
                return new k(this.b, this, this.d);
            }
            if (YoutubeCodec.isYoutubeHDTag(this.d.q)) {
                return new i(this, this.d);
            }
            if (TikTokCodec.PHOTO_VIDEO.getTag().equals(this.d.q)) {
                return new TTImageAudioCombineTaskDelegate(this.b, this, this.d);
            }
            if (MediaUtil.p(this.d.q)) {
                return new ko8(this.b, this, this.d);
            }
            if (MediaUtil.g(C)) {
                return new e(this, this.d);
            }
            if (!MediaUtil.f(C) && !MediaUtil.o(this.d.q)) {
                if (L1()) {
                    return new f(this.b, this, this.d, this.s);
                }
                return new NormalVideoTaskDelegate(this, new File(this.d.i()));
            }
            return new dg4(this, this.d);
        }
        return new com.snaptube.taskManager.task.video.d(this.b, this, this.d);
    }

    public final void m1() {
        if (this.t) {
            SubtitleManager.z(this.n, this.f490o, this.d);
        }
    }

    public final String n1(String str) {
        String str2;
        String v = q99.v(str, this.f490o);
        String M = di2.M(this.d.i());
        for (int i = 0; i < 9999; i++) {
            if (i > 0) {
                str2 = "_" + i;
            } else {
                str2 = "";
            }
            File U = q99.U(M, v, str2, this.f490o);
            if (U.getPath().equals(this.d.i())) {
                return this.d.i();
            }
            if (!U.exists() && TaskInfoDBUtils.v0(U.getPath()) == null) {
                return U.getPath();
            }
        }
        return null;
    }

    public final void o1() {
        int i;
        if (TextUtils.isEmpty(this.d.l) && !TextUtils.isEmpty(this.n.getThumbnailUrl())) {
            ContentValues contentValues = new ContentValues();
            contentValues.put("thumbnailUrl", this.n.getThumbnailUrl());
            if (this.d.x) {
                i = 1;
            } else {
                i = -1;
            }
            contentValues.put("visible", Integer.valueOf(i));
            TaskInfoDBUtils.a1(this.d.a, contentValues, true);
        }
    }

    public final String p1() {
        VideoInfo videoInfo = this.n;
        if (videoInfo != null) {
            return videoInfo.getExtractFrom().name();
        }
        return this.d.R;
    }

    public final String q1() {
        VideoInfo videoInfo = this.n;
        if (videoInfo != null && !TextUtils.isEmpty(videoInfo.getExtractorType())) {
            return this.n.getExtractorType();
        }
        return this.d.X;
    }

    public final String s1() {
        LoginState b2 = YtbLoginStatusHelper.a.b();
        if (b2 == LoginState.LOGIN_INVALID) {
            return this.b.getString(R.string.sign_in_expired_tip);
        }
        if (b2 == LoginState.NOT_LOGIN) {
            return this.b.getString(R.string.sign_in_required_tip);
        }
        return this.b.getString(R.string.the_video_may_be_unplayable);
    }

    public final rx.c t1(boolean z) {
        return PhoenixApplication.N().s(new a.C0405a(this.d.n(), NativeAdPresenter.DOWNLOAD).c(z).a(), 1);
    }

    public final void u1(Throwable th) {
        PluginInfo v = PhoenixApplication.H().v(PluginId.SITE_EXTRACTOR);
        if (v == null) {
            O1(th);
            return;
        }
        TaskInfo N0 = TaskInfoDBUtils.N0(ny5.h(v.name, v.version));
        if (N0 != null && TaskInfoDBUtils.S(N0)) {
            v1(th);
        } else {
            O1(th);
        }
    }

    public final void v1(final Throwable th) {
        U1();
        rx.c I0 = RxBus.d().c(1167).I0(10L, TimeUnit.SECONDS);
        rx.d dVar = q18.c;
        this.q = I0.x0(dVar).W(dVar).s0(new w3() { // from class: o.gn8
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.taskManager.task.video.g.this.B1(th, (RxBus.d) obj);
            }
        }, new w3() { // from class: o.hn8
            @Override // o.w3
            public final void call(Object obj) {
                com.snaptube.taskManager.task.video.g.this.C1(th, (Throwable) obj);
            }
        });
    }

    public final synchronized void w1() {
        if (this.r == null && this.n != null) {
            this.r = new com.snaptube.taskManager.task.video.a(this.d, this.n, this.f490o);
        }
    }

    @Override // o.qs1
    public DownloadRequest x0(int i) {
        c cVar = this.p;
        if (cVar != null) {
            return cVar.d(i);
        }
        return k1(this.n, this.f490o);
    }

    public final boolean x1(Throwable th) {
        if (!gb2.b(th) && (!(th instanceof TaskException) || ((TaskException) th).getError() != TaskError.EXTRACT_VIDEO_INFO_TIME_OUT)) {
            return false;
        }
        return true;
    }

    @Override // o.qs1
    public File y0(int i) {
        c cVar = this.p;
        if (cVar != null) {
            return cVar.c(i);
        }
        return new File(this.d.i());
    }

    public final /* synthetic */ dd8 y1(String str, Boolean bool, Throwable th) {
        if (bool.booleanValue()) {
            K0(str + "|success:true");
            return null;
        }
        K0(str + "|error:" + th);
        return null;
    }

    @Override // o.qs1
    public int z0() {
        c cVar = this.p;
        if (cVar != null) {
            return cVar.f();
        }
        return 1;
    }

    public final /* synthetic */ void z1(final String str) {
        com.snaptube.taskManager.task.video.a aVar = this.r;
        if (aVar == null) {
            K0(str + "|error:audioMetaInfoHelper = null");
            return;
        }
        aVar.E(new tu2() { // from class: o.xm8
            @Override // o.tu2
            public final Object invoke() {
                dd8 A1;
                A1 = com.snaptube.taskManager.task.video.g.A1();
                return A1;
            }
        }, new jv2() { // from class: o.ym8
            @Override // o.jv2
            public final Object invoke(Object obj, Object obj2) {
                dd8 y1;
                y1 = com.snaptube.taskManager.task.video.g.this.y1(str, (Boolean) obj, (Throwable) obj2);
                return y1;
            }
        });
    }
}
