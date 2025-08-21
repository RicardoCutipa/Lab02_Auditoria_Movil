package com.phoenix.slog;

import android.os.Build;
import android.os.HandlerThread;
import android.os.Message;
import android.text.TextUtils;
import com.google.android.gms.common.internal.ImagesContract;
import com.phoenix.slog.record.log.ExtractLog;
import com.phoenix.slog.record.log.FeedbackDownloadLog;
import com.phoenix.slog.record.log.FeedbackExtractLog;
import com.phoenix.slog.record.log.FeedbackPlayLog;
import com.phoenix.slog.record.log.ILog;
import com.phoenix.slog.record.log.Logcat;
import com.phoenix.slog.record.log.SearchLog;
import com.phoenix.slog.record.log.YoutubeDataLog;
import com.snaptube.extractor.pluginlib.common.SiteExtractLog;
import com.snaptube.plugin.PluginId;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.wandoujia.base.config.GlobalConfig;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import o.di2;
import o.eb8;
import o.jo6;
import o.jt1;
import o.ko6;
import o.lo6;
import o.no6;
import o.og8;
import o.qd6;
import o.tl0;
import o.vv7;
import o.z28;
import o.zh6;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes3.dex */
public enum SnapTubeLoggerManager {
    Instance;
    
    private ILog.CommonInfo commonInfo;
    private final ko6 dbHelper;
    private final LinkedList<Logcat> logcatBuffer;
    private Logcat.a logcatFactory;
    private qd6 recordHandler;
    private HandlerThread recordHandlerThread;
    private final z28 timeConsumingHandler;
    private final HandlerThread timeConsumingThread;

    SnapTubeLoggerManager() {
        HandlerThread handlerThread = new HandlerThread("slogger-common", 10);
        this.recordHandlerThread = handlerThread;
        handlerThread.start();
        this.recordHandler = new qd6(this.recordHandlerThread.getLooper());
        HandlerThread handlerThread2 = new HandlerThread("slogger-timeConsuming", 10);
        this.timeConsumingThread = handlerThread2;
        handlerThread2.start();
        this.timeConsumingHandler = new z28(handlerThread2.getLooper());
        this.dbHelper = new ko6(PhoenixApplication.y());
        this.logcatFactory = new Logcat.a();
        this.logcatBuffer = new LinkedList<>();
    }

    public final String b(String str, String str2, String str3) {
        JSONObject jSONObject = null;
        try {
            if (TextUtils.isEmpty(str)) {
                jSONObject = new JSONObject();
            } else {
                jSONObject = new JSONObject(str);
            }
            if (!jSONObject.has("subType")) {
                jSONObject.put("subType", str2);
            }
            if (!jSONObject.has(ImagesContract.LOCAL)) {
                jSONObject.put(ImagesContract.LOCAL, vv7.C(GlobalConfig.getAppContext()));
            }
            if (!jSONObject.has("language")) {
                jSONObject.put("language", GlobalConfig.getAppContext().getResources().getConfiguration().locale.getLanguage());
            }
            if (!jSONObject.has("snapVersion")) {
                jSONObject.put("snapVersion", vv7.y());
            }
            if (str3 != null && str3.startsWith("http") && !jSONObject.has(SiteExtractLog.INFO_HOST)) {
                jSONObject.put(SiteExtractLog.INFO_HOST, og8.h(str3, "unknown"));
            }
        } catch (JSONException e) {
            e.printStackTrace();
        }
        return jSONObject.toString();
    }

    public final ILog.CommonInfo c() {
        return ILog.CommonInfo.a().x(eb8.g(GlobalConfig.getAppContext())).q(vv7.u()).y(vv7.y()).v(vv7.C(GlobalConfig.getAppContext())).o(vv7.t()).m(vv7.l()).n(vv7.o()).w(vv7.I()).s(PluginId.SITE_EXTRACTOR.getCurrentVersion()).t(PluginId.VIDEO_SEARCH_ENGINE.getCurrentVersion()).u(PluginId.YOUTUBE_DATA_ADAPTER.getCurrentVersion()).r(Build.DEVICE).p();
    }

    public void checkExtract(String str) {
        this.timeConsumingHandler.sendMessage(Message.obtain(this.recordHandler, 2, str));
    }

    public void checkFeedbackCommonLog() {
        if (jo6.d()) {
            z28 z28Var = this.timeConsumingHandler;
            z28Var.sendMessage(Message.obtain(z28Var, 10, b(null, "fb_common", null)));
        }
    }

    public void checkFeedbackDownloadLog(String str, long j) {
        if (jo6.f()) {
            z28 z28Var = this.timeConsumingHandler;
            z28Var.sendMessageDelayed(Message.obtain(z28Var, 8, str), j);
        }
    }

    public void checkFeedbackExtractorLog(String str, long j) {
        if (jo6.h()) {
            z28 z28Var = this.timeConsumingHandler;
            z28Var.sendMessageDelayed(Message.obtain(z28Var, 7, str), j);
        }
    }

    public void checkFeedbackPlayLog(String str, long j) {
        if (jo6.j()) {
            z28 z28Var = this.timeConsumingHandler;
            z28Var.sendMessageDelayed(Message.obtain(z28Var, 9, str), j);
        }
    }

    public void checkLogcat(long j) {
        z28 z28Var = this.timeConsumingHandler;
        z28Var.sendMessageDelayed(Message.obtain(z28Var, 1), j);
    }

    public void checkSearchData(String str, long j) {
        this.timeConsumingHandler.sendMessageDelayed(Message.obtain(this.recordHandler, 6, str), j);
    }

    public void checkYoutubeData(String str, long j) {
        this.timeConsumingHandler.sendMessageDelayed(Message.obtain(this.recordHandler, 5, str), j);
    }

    public void clear() {
        di2.p(ILog.a0);
        lo6.a();
    }

    public void clearCheckWrapper(tl0 tl0Var) {
        this.dbHelper.f(tl0Var);
    }

    public void clearDownloadUrl() {
        this.dbHelper.g();
    }

    public void clearReportWrapper(zh6 zh6Var) {
        this.dbHelper.k(zh6Var);
    }

    public void clearReportWrapperByTag(String str) {
        this.dbHelper.l(str);
    }

    public List<tl0> getAllCheckWrapper() {
        return this.dbHelper.w();
    }

    public List<zh6> getAllReportWrapper() {
        return this.dbHelper.x();
    }

    public int getBufferSize() {
        return this.logcatBuffer.size();
    }

    public tl0 getCheckWrapper(String str) {
        return this.dbHelper.y(str);
    }

    public tl0 getCheckWrapperByTag(String str) {
        return this.dbHelper.U(str);
    }

    public synchronized ILog.CommonInfo getCommonInfo() {
        try {
            if (this.commonInfo == null) {
                this.commonInfo = c();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.commonInfo;
    }

    public List<String> getRecentDownloadUrls() {
        List<jt1> r0 = this.dbHelper.r0(jo6.b());
        ArrayList arrayList = new ArrayList(r0.size());
        for (jt1 jt1Var : r0) {
            arrayList.add(jt1Var.F());
        }
        return arrayList;
    }

    public zh6 getReportWrapper(String str) {
        return this.dbHelper.Y(str);
    }

    public tl0 getValidCheckWrapper() {
        return this.dbHelper.Z();
    }

    public long insertCheckWrapper(tl0 tl0Var) {
        return this.dbHelper.e0(tl0Var);
    }

    public void insertDownloadWrapper(jt1 jt1Var) {
        this.dbHelper.g0(jt1Var);
    }

    public void insertLogcatCheckWrapper() {
        this.dbHelper.l0();
    }

    public long insertReportWrapper(zh6 zh6Var) {
        return this.dbHelper.n0(zh6Var);
    }

    public void insertToBuffer(Logcat logcat) {
        this.logcatBuffer.offer(logcat);
    }

    public Logcat pollFromBuffer() {
        return this.logcatBuffer.poll();
    }

    public jt1 queryDownloadWrapperByFile(String str) {
        return this.dbHelper.o0(str);
    }

    public jt1 queryDownloadWrapperByUrl(String str) {
        return this.dbHelper.q0(str);
    }

    public void quit() {
        this.recordHandler.a();
        this.recordHandlerThread.quit();
        this.timeConsumingHandler.a();
        this.timeConsumingThread.quit();
    }

    public void recordExtractLog(String str, String str2, String str3) {
        ExtractLog extractLog = new ExtractLog(str, str2, str3);
        qd6 qd6Var = this.recordHandler;
        qd6Var.sendMessage(Message.obtain(qd6Var, 1, extractLog));
    }

    public void recordFeedbackDownloadLog(String str, String str2, String str3) {
        if (jo6.e()) {
            FeedbackDownloadLog feedbackDownloadLog = new FeedbackDownloadLog(str, str2, b(str3, "fb_download", str));
            qd6 qd6Var = this.recordHandler;
            qd6Var.sendMessage(Message.obtain(qd6Var, 1, feedbackDownloadLog));
        }
    }

    public void recordFeedbackExtractLog(String str, Throwable th, String str2) {
        if (jo6.g()) {
            FeedbackExtractLog feedbackExtractLog = new FeedbackExtractLog(str, th, b(str2, "fb_extract", str));
            qd6 qd6Var = this.recordHandler;
            qd6Var.sendMessage(Message.obtain(qd6Var, 1, feedbackExtractLog));
        }
    }

    public void recordFeedbackPlayLog(String str, String str2, String str3) {
        if (jo6.i()) {
            FeedbackPlayLog feedbackPlayLog = new FeedbackPlayLog(str, str2, b(str3, "fb_play", str));
            qd6 qd6Var = this.recordHandler;
            qd6Var.sendMessage(Message.obtain(qd6Var, 1, feedbackPlayLog));
        }
    }

    public void recordLogcat(int i, String str, String str2, Throwable th) {
        if (GlobalConfig.isLogcatReportEnable()) {
            Logcat a2 = this.logcatFactory.a(i, System.currentTimeMillis(), str, str2, th);
            qd6 qd6Var = this.recordHandler;
            qd6Var.sendMessage(Message.obtain(qd6Var, 1, a2));
        }
    }

    public void recordSearchLog(String str, String str2, Throwable th) {
        SearchLog searchLog = new SearchLog(str, str2, th);
        qd6 qd6Var = this.recordHandler;
        qd6Var.sendMessage(Message.obtain(qd6Var, 1, searchLog));
    }

    public void recordYoutubeDataLog(String str, String str2, Throwable th) {
        YoutubeDataLog youtubeDataLog = new YoutubeDataLog(str, str2, th);
        qd6 qd6Var = this.recordHandler;
        qd6Var.sendMessage(Message.obtain(qd6Var, 1, youtubeDataLog));
    }

    public void report(boolean z) {
        z28 z28Var = this.timeConsumingHandler;
        z28Var.sendMessage(Message.obtain(z28Var, 4, Boolean.valueOf(z)));
    }

    public void reportFeedExtractorLog(String str) {
        reportFeedbackLog(no6.c(str), 0L);
    }

    public void reportFeedbackExtractorLog(String str) {
        String Q = Config.Q();
        if (Q != null && Q.equals(str)) {
            if (jo6.h()) {
                z28 z28Var = this.timeConsumingHandler;
                z28Var.sendMessageDelayed(Message.obtain(z28Var, 7, str), 0L);
                return;
            }
            return;
        }
        Config.x5(str);
    }

    public void reportFeedbackLog(String str, long j) {
        z28 z28Var = this.timeConsumingHandler;
        z28Var.sendMessageDelayed(Message.obtain(z28Var, 11, str), j);
    }

    public void reportForce() {
        z28 z28Var = this.timeConsumingHandler;
        z28Var.sendMessage(Message.obtain(z28Var, 3));
    }

    public boolean updateCheckWrapper(tl0 tl0Var) {
        return this.dbHelper.x0(tl0Var);
    }

    public void updateDownloadWrapper(jt1 jt1Var) {
        this.dbHelper.y0(jt1Var);
    }

    public boolean updateLogcatCheckWrapper(tl0 tl0Var) {
        return this.dbHelper.z0(tl0Var);
    }

    public boolean updateReportWrapper(zh6 zh6Var) {
        return this.dbHelper.A0(zh6Var);
    }

    public void checkExtract(String str, long j) {
        this.timeConsumingHandler.sendMessageDelayed(Message.obtain(this.recordHandler, 2, str), j);
    }

    public void clearCheckWrapper(String str) {
        this.dbHelper.d(str);
    }

    public void report(boolean z, long j) {
        z28 z28Var = this.timeConsumingHandler;
        z28Var.sendMessageDelayed(Message.obtain(z28Var, 4, Boolean.valueOf(z)), j);
    }
}
