package com.snaptube.premium.dialog;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.fragment.app.DialogFragment;
import androidx.fragment.app.FragmentActivity;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.share.ShareDetailInfo;
import com.snaptube.premium.share.SharePopupFragment;
import com.snaptube.premium.share.model.ShareParamsConfig;
import com.snaptube.premium.share.request.SharelinkResponse;
import com.snaptube.taskManager.TaskMessageCenter;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.util.List;
import javax.inject.Inject;
import o.a00;
import o.ao7;
import o.bb3;
import o.bi2;
import o.bo6;
import o.c87;
import o.di2;
import o.eb8;
import o.f36;
import o.fb1;
import o.hb9;
import o.hq6;
import o.hw1;
import o.jk1;
import o.og8;
import o.q18;
import o.q48;
import o.q54;
import o.q99;
import o.qr7;
import o.vc0;
import o.vv7;
import o.w3;
import o.xw0;
import o.y45;
import o.y77;
import o.yh;
import o.z35;
import rx.Emitter;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes4.dex */
public class DownloadAndSharePopupFragment extends DialogFragment {
    public String A;
    public y77 B;
    @Inject
    a00 D;
    @Inject
    bb3 E;
    public n F;
    public ImageView b;
    public TextView c;
    public TextView d;
    public View e;
    public View f;
    public ProgressBar g;
    public Status h;
    public boolean i;
    public String j;
    public String k;
    public String l;
    public String m;
    public String n;

    /* renamed from: o  reason: collision with root package name */
    public ShareDetailInfo f427o;
    public long p;
    public long q;
    public qr7 r;
    public qr7 s;
    public c87 t;
    public VideoInfo u;
    public Format v;
    public String w;
    public String x;
    public String y;
    public String z;
    public boolean C = true;
    public boolean G = false;
    public TaskMessageCenter.d H = new d();
    public BroadcastReceiver I = new e();

    /* loaded from: classes4.dex */
    public enum Status {
        RESOLVING_URL("resolving"),
        RESOLVE_URL_FAILED("resolve_failed"),
        DOWNLOADING("downloading"),
        DOWNLOAD_FAILED("download_failed");
        
        String key;

        Status(String str) {
            this.key = str;
        }
    }

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(SharelinkResponse sharelinkResponse) {
            String str;
            DownloadAndSharePopupFragment downloadAndSharePopupFragment = DownloadAndSharePopupFragment.this;
            if (TextUtils.isEmpty(sharelinkResponse.shortenUrl)) {
                str = DownloadAndSharePopupFragment.this.n;
            } else {
                str = sharelinkResponse.shortenUrl;
            }
            downloadAndSharePopupFragment.x = str;
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class c {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[TaskInfo.TaskStatus.values().length];
            b = iArr;
            try {
                iArr[TaskInfo.TaskStatus.FINISH.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[TaskInfo.TaskStatus.RUNNING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[TaskInfo.TaskStatus.PENDING.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[TaskInfo.TaskStatus.ERROR.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[TaskInfo.TaskStatus.WARNING.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            int[] iArr2 = new int[Status.values().length];
            a = iArr2;
            try {
                iArr2[Status.RESOLVING_URL.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[Status.RESOLVE_URL_FAILED.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[Status.DOWNLOADING.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[Status.DOWNLOAD_FAILED.ordinal()] = 4;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d extends TaskMessageCenter.d {
        public d() {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void f(List list) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void g(long j) {
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void h(TaskInfo taskInfo) {
            DownloadAndSharePopupFragment.this.l3(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void i(TaskInfo taskInfo) {
            DownloadAndSharePopupFragment.this.l3(taskInfo);
        }

        @Override // com.snaptube.taskManager.TaskMessageCenter.d
        public void j(TaskInfo taskInfo) {
            DownloadAndSharePopupFragment.this.l3(taskInfo);
        }
    }

    /* loaded from: classes4.dex */
    public class e extends BroadcastReceiver {
        public e() {
        }

        @Override // android.content.BroadcastReceiver
        public void onReceive(Context context, Intent intent) {
            if (DownloadAndSharePopupFragment.this.h != null && DownloadAndSharePopupFragment.this.h == Status.DOWNLOADING && !z35.B(context)) {
                DownloadAndSharePopupFragment.this.W2();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f implements View.OnClickListener {
        public f() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadAndSharePopupFragment.this.P2();
        }
    }

    /* loaded from: classes4.dex */
    public class g implements View.OnClickListener {
        public g() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            DownloadAndSharePopupFragment.this.Q2();
        }
    }

    /* loaded from: classes4.dex */
    public class h implements w3 {
        public h() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(TaskInfo taskInfo) {
            TaskInfoDBUtils.m0(taskInfo.a);
            di2.s(taskInfo.i());
        }
    }

    /* loaded from: classes4.dex */
    public class i implements w3 {
        public i() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public class j implements w3 {
        public j() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Emitter emitter) {
            emitter.onNext(TaskInfoDBUtils.N0(DownloadAndSharePopupFragment.this.w));
        }
    }

    /* loaded from: classes4.dex */
    public class k implements w3 {
        public k() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(VideoInfo videoInfo) {
            DownloadAndSharePopupFragment.this.g3(videoInfo);
            if (videoInfo == null) {
                DownloadAndSharePopupFragment.this.f3(Status.RESOLVE_URL_FAILED);
            } else {
                DownloadAndSharePopupFragment.this.S2();
            }
        }
    }

    /* loaded from: classes4.dex */
    public class l implements w3 {
        public l() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            DownloadAndSharePopupFragment.this.g3(null);
            DownloadAndSharePopupFragment.this.f3(Status.RESOLVE_URL_FAILED);
        }
    }

    /* loaded from: classes4.dex */
    public interface m {
        void N0(DownloadAndSharePopupFragment downloadAndSharePopupFragment);
    }

    /* loaded from: classes4.dex */
    public interface n {
        void a();
    }

    public DownloadAndSharePopupFragment() {
        ((m) fb1.a(PhoenixApplication.y())).N0(this);
    }

    private void Y2(String str) {
        String str2;
        String str3;
        y77 y77Var = this.B;
        String str4 = "";
        if (y77Var == null) {
            str2 = "";
        } else {
            str2 = y77Var.d;
        }
        if (y77Var != null) {
            str4 = y77Var.a;
        }
        ShareDetailInfo shareDetailInfo = this.f427o;
        String str5 = null;
        if (shareDetailInfo == null) {
            str3 = null;
        } else {
            str3 = shareDetailInfo.a;
        }
        if (shareDetailInfo != null) {
            str5 = shareDetailInfo.i;
        }
        com.snaptube.premium.share.c.b(str, this.l).u(com.snaptube.premium.share.c.c(this.l, this.n)).e(og8.g(this.n)).f(this.n).t(this.j).p("<no_url>").o(str2).q(str4).h((System.currentTimeMillis() - this.p) / 1000).d(str3).b(str5).w();
    }

    public void L2(VideoInfo videoInfo) {
        if (!TextUtils.isEmpty(this.y)) {
            videoInfo.putReportData("query", this.y);
            videoInfo.putReportData("query_from", this.z);
        }
        videoInfo.putReportData("task_scene", "share");
    }

    public final String M2(String str, String str2) {
        return com.snaptube.premium.share.f.a(str, str2);
    }

    public final long N2(TaskInfo taskInfo) {
        if (taskInfo == null) {
            taskInfo = TaskInfoDBUtils.N0(this.w);
        }
        if (taskInfo == null) {
            return 0L;
        }
        long currentTimeMillis = (System.currentTimeMillis() - this.q) / 1000;
        if (currentTimeMillis == 0) {
            return 0L;
        }
        return (taskInfo.e / PlaybackStateCompat.ACTION_PLAY_FROM_MEDIA_ID) / currentTimeMillis;
    }

    public final void O2() {
        qr7 qr7Var = this.r;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
        }
        qr7 qr7Var2 = this.s;
        if (qr7Var2 != null) {
            qr7Var2.unsubscribe();
        }
        PhoenixApplication.J().y(this.H);
    }

    public final void P2() {
        O2();
        j3("cancel_download_dialog");
        X2("share_download_cancel", N2(null));
        dismissAllowingStateLoss();
        if (this.i && !TextUtils.isEmpty(this.w)) {
            rx.c l2 = rx.c.l(new j(), Emitter.BackpressureMode.BUFFER);
            rx.d dVar = q18.b;
            l2.x0(dVar).W(dVar).s0(new h(), new i());
        }
    }

    public final void Q2() {
        b3();
        j3("retry_download_dialog");
        Y2("share_download_retry");
    }

    public final void R2(String str) {
        String str2;
        dismissAllowingStateLoss();
        FragmentActivity activity = getActivity();
        if (vv7.U(activity) && isAdded()) {
            Intent intent = new Intent("android.intent.action.SEND");
            y77 y77Var = this.B;
            if (y77Var != null && !TextUtils.isEmpty(y77Var.a)) {
                intent.setPackage(this.B.a);
            } else {
                intent.setPackage("com.whatsapp");
            }
            if (TextUtils.equals(intent.getPackage(), "com.whatsapp") && !TextUtils.isEmpty(this.A)) {
                com.snaptube.premium.share.f.b(activity, intent, this.A, str, V2(activity));
            } else {
                com.snaptube.premium.share.f.d(activity, intent, str, V2(activity));
            }
            NavigationManager.q1(activity, intent);
            j3("success");
            if (bi2.a.c(str) == GarbageType.TYPE_LARGE_FILE_AUDIO) {
                str2 = "<no_url>";
            } else {
                str2 = "<url>";
            }
            Z2(str2);
            n nVar = this.F;
            if (nVar != null) {
                nVar.a();
            }
        }
    }

    public final void S2() {
        int i2;
        if (this.v == null) {
            g3(null);
            f3(Status.RESOLVE_URL_FAILED);
            return;
        }
        L2(this.u);
        String K = Config.K();
        String v = q99.v(this.j, this.v);
        File file = new File(K, v);
        if (file.exists()) {
            R2(file.getAbsolutePath());
            return;
        }
        String t = q99.t(this.u, this.v);
        this.w = t;
        TaskInfo N0 = TaskInfoDBUtils.N0(t);
        if (N0 != null && N0.i == TaskInfo.TaskStatus.FINISH && new File(N0.i()).exists()) {
            R2(N0.i());
            return;
        }
        Y2("share_download_start");
        this.q = System.currentTimeMillis();
        if (N0 != null && N0.i == TaskInfo.TaskStatus.RUNNING) {
            f3(Status.DOWNLOADING);
            k3(N0.c);
            PhoenixApplication.J().x(this.H);
            return;
        }
        this.i = true;
        if (i3(this.v, K, v)) {
            f3(Status.DOWNLOADING);
            if (N0 == null) {
                i2 = 0;
            } else {
                i2 = N0.c;
            }
            k3(i2);
            PhoenixApplication.J().x(this.H);
            return;
        }
        f3(Status.DOWNLOAD_FAILED);
    }

    public final Format T2() {
        VideoInfo videoInfo = this.u;
        Format format = null;
        if (videoInfo == null || TextUtils.isEmpty(videoInfo.getSource()) || this.u.getFormatsCount() == 0) {
            return null;
        }
        if (z35.B(PhoenixApplication.y())) {
            format = this.E.a(this.u, this.D);
        }
        if (format == null) {
            return this.u.getFormats().get(this.u.getFormatsCount() - 1);
        }
        return format;
    }

    public final String U2() {
        String str;
        ShareParamsConfig shareParamsConfig = com.snaptube.premium.share.f.h;
        String str2 = null;
        if (shareParamsConfig != null && !TextUtils.isEmpty(shareParamsConfig.getLinkUrl())) {
            str = shareParamsConfig.getLinkUrl();
        } else {
            str = null;
        }
        ShareParamsConfig shareParamsConfig2 = com.snaptube.premium.share.f.i;
        if (shareParamsConfig2 != null && !TextUtils.isEmpty(shareParamsConfig2.getLinkUrl())) {
            str2 = shareParamsConfig2.getLinkUrl();
        }
        if (!TextUtils.isEmpty(this.m)) {
            return str2;
        }
        return str;
    }

    public final String V2(Activity activity) {
        String string;
        String str;
        String str2 = this.x;
        if (TextUtils.isEmpty(str2)) {
            str2 = U2();
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = this.n;
        }
        if (TextUtils.isEmpty(str2)) {
            str2 = hq6.d();
        }
        if (!TextUtils.isEmpty(this.m) && !TextUtils.isEmpty(this.A)) {
            return SharePopupFragment.d3(str2, null, activity.getString(R.string.share_content_install_apk));
        }
        if (!TextUtils.isEmpty(this.k)) {
            string = this.k;
        } else if (TextUtils.isEmpty(this.m)) {
            string = activity.getString(R.string.share_downloaded_video_msg_text);
        } else {
            string = activity.getString(R.string.share_local_video_msg_text);
        }
        y77 y77Var = this.B;
        if (y77Var == null) {
            str = "";
        } else {
            str = y77Var.a;
        }
        return SharePopupFragment.d3(string, null, M2(str, str2));
    }

    public final void W2() {
        PhoenixApplication.J().y(this.H);
        f3(Status.DOWNLOAD_FAILED);
        TaskInfo N0 = TaskInfoDBUtils.N0(this.w);
        if (N0 == null) {
            return;
        }
        TaskInfoDBUtils.t(N0.a, TaskInfo.TaskStatus.PAUSED);
    }

    public final void X2(String str, long j2) {
        String str2;
        String str3;
        y77 y77Var = this.B;
        String str4 = "";
        if (y77Var == null) {
            str2 = "";
        } else {
            str2 = y77Var.d;
        }
        if (y77Var != null) {
            str4 = y77Var.a;
        }
        ShareDetailInfo shareDetailInfo = this.f427o;
        String str5 = null;
        if (shareDetailInfo == null) {
            str3 = null;
        } else {
            str3 = shareDetailInfo.a;
        }
        if (shareDetailInfo != null) {
            str5 = shareDetailInfo.i;
        }
        com.snaptube.premium.share.c.b(str, this.l).u(com.snaptube.premium.share.c.c(this.l, this.n)).e(og8.g(this.n)).f(this.n).t(this.j).p("<no_url>").o(str2).q(str4).h((System.currentTimeMillis() - this.p) / 1000).i(j2).d(str3).b(str5).w();
    }

    public final void Z2(String str) {
        String str2;
        String str3;
        String str4;
        y77 y77Var = this.B;
        String str5 = "";
        if (y77Var == null) {
            str2 = "";
        } else {
            str2 = y77Var.d;
        }
        if (y77Var != null) {
            str5 = y77Var.a;
        }
        if (TextUtils.equals(str5, "system share")) {
            str3 = "click_system_share";
        } else {
            str3 = "share_succeed";
        }
        ShareDetailInfo shareDetailInfo = this.f427o;
        String str6 = null;
        if (shareDetailInfo == null) {
            str4 = null;
        } else {
            str4 = shareDetailInfo.a;
        }
        if (shareDetailInfo != null) {
            str6 = shareDetailInfo.i;
        }
        com.snaptube.premium.share.c.b(str3, this.l).u(com.snaptube.premium.share.c.c(this.l, this.n)).e(og8.g(this.n)).f(this.n).t(this.j).p(str).o(str2).l(this.x).q(str5).h((System.currentTimeMillis() - this.p) / 1000).d(str4).b(str6).w();
    }

    public final void a3() {
        this.s = this.t.a(eb8.g(getContext()), "watch_video", this.n, this.j, (int) this.u.getDurationInSecond(), this.l, this.f427o.a, null, null, "single_downloaded_video").s0(new a(), new b());
    }

    public final void b3() {
        VideoInfo videoInfo = this.u;
        if (videoInfo != null && videoInfo.isValid()) {
            S2();
            return;
        }
        f3(Status.DOWNLOADING);
        Y2("share_resolving");
        this.r = f36.e(null, this.n).W(yh.c()).s0(new k(), new l());
    }

    public void c3(boolean z) {
        this.C = z;
    }

    public void d3(n nVar) {
        this.F = nVar;
    }

    public void e3(y77 y77Var) {
        this.B = y77Var;
    }

    public final void f3(Status status) {
        if (status == this.h) {
            return;
        }
        this.h = status;
        int i2 = c.a[status.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    if (i2 == 4) {
                        this.d.setVisibility(8);
                        this.g.setVisibility(8);
                        this.f.setVisibility(0);
                        this.c.setText(R.string.download_failed);
                        return;
                    }
                    return;
                }
                this.d.setVisibility(0);
                this.g.setVisibility(0);
                this.f.setVisibility(8);
                this.c.setText(R.string.share_video_file_downloading);
                return;
            }
            this.d.setVisibility(8);
            this.g.setVisibility(8);
            this.f.setVisibility(0);
            this.c.setText(R.string.resolve_failed);
            return;
        }
        this.d.setVisibility(8);
        this.g.setVisibility(0);
        this.f.setVisibility(8);
        this.c.setText(R.string.resolve_url);
    }

    public final void g3(VideoInfo videoInfo) {
        h3(videoInfo, null);
    }

    public final void h3(VideoInfo videoInfo, Format format) {
        this.u = videoInfo;
        if (format != null) {
            this.v = format;
        } else {
            this.v = T2();
        }
        if (videoInfo != null) {
            a3();
        }
    }

    public final boolean i3(Format format, String str, String str2) {
        long j2;
        FragmentActivity activity = getActivity();
        if (activity == null || activity.isFinishing()) {
            return false;
        }
        if (!z35.B(activity)) {
            q48.f(activity, R.string.tips_no_notwork, 80, 0, jk1.b(PhoenixApplication.y(), 82));
            return false;
        }
        if (GlobalConfig.isDirectoryExist(str)) {
            j2 = di2.y(str);
        } else {
            j2 = 0;
        }
        long size = format.getSize() + 10485760;
        if (j2 <= size) {
            y45.b(getActivity(), Config.K(), size);
            return false;
        }
        q99.m(this.u, format, str, str2, null, false, this.l);
        ao7.a(format);
        q54.b(PhoenixApplication.y()).d(new Intent("event.download_started"));
        return true;
    }

    public final void j3(String str) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("Share").setAction(str).setProperty("share_type", "video").setProperty("position_source", this.l).setProperty("title", this.j).setProperty("elapsed", Long.valueOf((System.currentTimeMillis() - this.p) / 1000));
        Status status = this.h;
        if (status != null) {
            reportPropertyBuilder.setProperty("share_status", status.key);
        }
        if (!TextUtils.isEmpty(this.n)) {
            reportPropertyBuilder.setProperty("content_url", this.n);
        }
        Format format = this.v;
        if (format != null) {
            reportPropertyBuilder.setProperty("format_tag", format.getAlias());
        }
        ShareDetailInfo shareDetailInfo = this.f427o;
        if (shareDetailInfo != null) {
            reportPropertyBuilder.setProperty("content_id", shareDetailInfo.a).setProperty("snap_list_id", this.f427o.b).setProperty("creator_id", this.f427o.c).setProperty("category", this.f427o.d).setProperty("editor", this.f427o.e).addAllProperties(this.f427o.i);
        }
        bo6.K().g(reportPropertyBuilder);
    }

    public final void k3(int i2) {
        this.d.setText(getString(R.string.percentage, Integer.valueOf(i2)));
        if (i2 > 0) {
            this.g.setIndeterminate(false);
        }
        this.g.setProgress(i2);
    }

    public final void l3(TaskInfo taskInfo) {
        if (taskInfo != null && taskInfo.w.equals(this.w) && vv7.U(getActivity())) {
            int i2 = c.b[taskInfo.i.ordinal()];
            if (i2 != 1) {
                if (i2 != 2 && i2 != 3) {
                    if (i2 != 4 && i2 != 5) {
                        PhoenixApplication.J().y(this.H);
                        f3(Status.DOWNLOAD_FAILED);
                        Y2("share_download_fail");
                        return;
                    }
                    PhoenixApplication.J().y(this.H);
                    f3(Status.DOWNLOAD_FAILED);
                    Y2("share_download_fail");
                    return;
                }
                k3(taskInfo.c);
                f3(Status.DOWNLOADING);
            } else if (!this.G) {
                PhoenixApplication.J().y(this.H);
                X2("share_download_success", N2(taskInfo));
                R2(taskInfo.i());
                this.G = true;
            }
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        this.p = System.currentTimeMillis();
        j3("show_download_dialog");
        Y2("share_download_popup");
        if (bundle != null) {
            VideoInfo videoInfo = (VideoInfo) bundle.getParcelable("key_video_info");
            if (videoInfo != null) {
                h3(videoInfo, (Format) bundle.getParcelable("key_format_info"));
            }
            this.i = bundle.getBoolean("key_need_delete");
        }
        if (!TextUtils.isEmpty(this.m)) {
            if (new File(this.m).exists()) {
                R2(this.m);
                return;
            }
            this.m = null;
        }
        b3();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (this.C) {
            RxBus.d().f(1066);
        }
        setStyle(1, 2131886815);
        setCancelable(false);
        Bundle arguments = getArguments();
        if (arguments == null) {
            dismissAllowingStateLoss();
            return;
        }
        this.m = arguments.getString("local_file_path");
        this.n = arguments.getString("target_url");
        this.x = arguments.getString("share_link");
        this.y = arguments.getString("query");
        this.z = arguments.getString("query_from");
        this.A = arguments.getString("share_apk_path");
        if (TextUtils.isEmpty(this.m) && TextUtils.isEmpty(this.n)) {
            dismissAllowingStateLoss();
        } else if (TextUtils.isEmpty(this.n) || (hb9.B(this.n) && !hb9.p(getActivity()))) {
            dismissAllowingStateLoss();
        }
        this.j = arguments.getString("title");
        this.k = arguments.getString("config_content");
        this.l = arguments.getString(IntentUtil.POS);
        this.f427o = (ShareDetailInfo) arguments.getParcelable("share_detail_info");
        this.t = new xw0();
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            IntentFilter intentFilter = new IntentFilter();
            intentFilter.addAction("android.net.conn.CONNECTIVITY_CHANGE");
            vc0.a(activity, this.I, intentFilter, 2);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        View inflate = layoutInflater.inflate(R.layout.download_and_share_fragment, (ViewGroup) null);
        this.b = (ImageView) inflate.findViewById(R.id.download_and_share_banner_img);
        this.c = (TextView) inflate.findViewById(R.id.download_and_share_title);
        this.d = (TextView) inflate.findViewById(R.id.download_and_share_progress_tv);
        View findViewById = inflate.findViewById(R.id.download_and_share_cancel);
        this.e = findViewById;
        findViewById.setOnClickListener(new f());
        View findViewById2 = inflate.findViewById(R.id.download_and_share_retry);
        this.f = findViewById2;
        findViewById2.setOnClickListener(new g());
        ProgressBar progressBar = (ProgressBar) inflate.findViewById(R.id.download_progress);
        this.g = progressBar;
        Drawable indeterminateDrawable = progressBar.getIndeterminateDrawable();
        if (indeterminateDrawable != null) {
            hw1.n(indeterminateDrawable, getResources().getColor(R.color.text_accent_medium_color));
        }
        y77 y77Var = this.B;
        if (y77Var != null && com.snaptube.premium.share.f.H(y77Var.a)) {
            this.b.setImageResource(R.drawable.share_to_bluetooth_banner);
        } else {
            this.b.setImageResource(R.drawable.share_to_whatsapp_banner);
        }
        return inflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        FragmentActivity activity = getActivity();
        if (activity != null && !activity.isFinishing()) {
            activity.unregisterReceiver(this.I);
        }
        if (this.C) {
            RxBus.d().f(1067);
        }
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDetach() {
        super.onDetach();
        O2();
    }

    @Override // androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onSaveInstanceState(Bundle bundle) {
        super.onSaveInstanceState(bundle);
        bundle.putParcelable("key_video_info", this.u);
        bundle.putParcelable("key_format_info", this.v);
        bundle.putBoolean("key_need_delete", this.i);
    }
}
