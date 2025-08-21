package com.snaptube.taskManager.datasets;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.text.TextUtils;
import androidx.core.app.NotificationCompat;
import com.mbridge.msdk.foundation.download.database.DownloadModel;
import com.phoenix.download.DownloadInfo;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.history.model.HistoryError;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.LocalVideoEpisodeInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoCover;
import com.snaptube.premium.model.VideoType;
import com.snaptube.premium.utils.GsonUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import net.pubnative.mediation.config.model.RequestTimeModel;
import o.d03;
import o.dd2;
import o.di2;
import o.hb9;
import o.kd1;
import o.lc5;
import o.lp4;
import o.ml3;
import o.mt;
import o.og8;
import o.q99;
import o.rh2;
import o.vv7;
import org.json.JSONException;
import org.json.JSONObject;
/* loaded from: classes4.dex */
public class TaskInfo {
    public String A;
    public ContentType B;
    public int C;
    public String D;
    public int E;
    public String F;
    public boolean G;
    public long H;
    public String I;
    public String J;
    public MetaSource K;
    public String L;
    public String M;
    public long N;
    public long O;
    public long P;
    public int Q;
    public String R;
    public boolean S;
    public boolean T;
    public boolean U;
    public String V;
    public boolean W;
    public String X;
    public String Y;
    public boolean Z;
    public final long a;
    public String a0;
    public final TaskType b;
    public String b0;
    public int c;
    public boolean c0;
    public long d;
    public String d0;
    public long e;
    public boolean e0;
    public long f;
    public boolean f0;
    public String g;
    public int g0;
    public String h;
    public long h0;
    public TaskStatus i;
    public boolean i0;
    public String j;
    public boolean j0;
    public String k;
    public Map k0;
    public String l;
    public String l0;
    public long m;
    public long m0;
    public String n;
    public String n0;

    /* renamed from: o  reason: collision with root package name */
    public String f487o;
    public boolean o0;
    public String p;
    public FailReason p0;
    public String q;
    public String q0;
    public DownloadInfo.ContentType r;
    public long s;
    public boolean t;
    public long u;
    public String v;
    public String w;
    public boolean x;
    public String y;
    public boolean z;

    /* loaded from: classes4.dex */
    public enum ContentType {
        VIDEO,
        AUDIO,
        IMAGE,
        APK,
        SELF_UPGRADE_APK,
        PLUGIN,
        UNKNOWN,
        PATCH,
        EXTENSION,
        LYRIC,
        SUBTITLE
    }

    /* loaded from: classes4.dex */
    public enum FailReason {
        UNDEFINED(0),
        EXTRACT_TIMEOUT(-1),
        EXTRACT_UNPLAYABLE(-2),
        EXTRACT_STATUS_ERROR(-3),
        EXTRACT_LOGIN_REQUIRED(-4),
        EXTRACT_LIVE_STREAM_OFFLINE(-5),
        EXTRACT_HTTP_UNAUTHORIZED(-6),
        EXTRACT_MEDIA_UNAVAILABLE(-7),
        DOWNLOAD_TIMEOUT(HistoryError.ERROR_UPLOAD_INTERVAL),
        DOWNLOAD_NO_SPACE(HistoryError.ERROR_NETWORK_ERROR),
        DOWNLOAD_403(HistoryError.ERROR_NO_NETWORK),
        DOWNLOAD_491(HistoryError.ERROR_COMMON_ERROR),
        DOWNLOAD_492(-105),
        DOWNLOAD_498(-106),
        DOWNLOAD_501(-107),
        DOWNLOAD_CONVERT(-108);
        
        private final int code;

        FailReason(int i) {
            this.code = i;
        }

        public static FailReason getByCode(int i) {
            FailReason[] values;
            for (FailReason failReason : values()) {
                if (failReason.code == i) {
                    return failReason;
                }
            }
            return null;
        }
    }

    /* loaded from: classes4.dex */
    public enum MetaSource {
        OTHER(0),
        SONG_LIBRARY(1);
        
        private final int code;

        MetaSource(int i) {
            this.code = i;
        }
    }

    /* loaded from: classes4.dex */
    public enum TaskStatus {
        RUNNING,
        PENDING,
        ERROR,
        PAUSED,
        FINISH,
        DELETED,
        WARNING;

        public boolean isFinishedStatus() {
            if (this != FINISH && this != ERROR) {
                return false;
            }
            return true;
        }
    }

    /* loaded from: classes4.dex */
    public enum TaskType {
        UNKNOWN,
        TASK_DIRECT_DOWNLOAD,
        TASK_VIDEO,
        TASK_1080P,
        TASK_APK,
        TASK_MP3,
        TASK_M4A,
        TASK_PLUGIN,
        TASK_PATCH,
        TASK_WEBM,
        TASK_WEBM_MP3,
        TASK_EXTRACT_AUDIO,
        TASK_WHATSAPP,
        TASK_BT,
        TASK_LYRIC,
        TASK_BLOB,
        TASK_SUBTITLE
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[TaskType.values().length];
            a = iArr;
            try {
                iArr[TaskType.TASK_DIRECT_DOWNLOAD.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[TaskType.TASK_VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[TaskType.TASK_1080P.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[TaskType.TASK_WEBM.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[TaskType.TASK_WEBM_MP3.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                a[TaskType.TASK_MP3.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                a[TaskType.TASK_M4A.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[TaskType.TASK_PLUGIN.ordinal()] = 8;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[TaskType.TASK_EXTRACT_AUDIO.ordinal()] = 9;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                a[TaskType.TASK_WHATSAPP.ordinal()] = 10;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                a[TaskType.TASK_LYRIC.ordinal()] = 11;
            } catch (NoSuchFieldError unused11) {
            }
            try {
                a[TaskType.TASK_SUBTITLE.ordinal()] = 12;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                a[TaskType.TASK_BLOB.ordinal()] = 13;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                a[TaskType.TASK_APK.ordinal()] = 14;
            } catch (NoSuchFieldError unused14) {
            }
            try {
                a[TaskType.TASK_PATCH.ordinal()] = 15;
            } catch (NoSuchFieldError unused15) {
            }
            try {
                a[TaskType.TASK_BT.ordinal()] = 16;
            } catch (NoSuchFieldError unused16) {
            }
        }
    }

    /* loaded from: classes4.dex */
    public static class b {
        public TaskType a;
        public String b;
        public String c;
        public String d;
        public String e;
        public String f;
        public Format g;
        public String h;
        public String i;
        public long j;
        public String k;
        public String l;
        public String m;
        public boolean n;

        /* renamed from: o  reason: collision with root package name */
        public long f488o = 0;
        public String p = "";
        public String q = "";
        public String r = "";
        public String s = "";
        public DownloadInfo.ContentType t = DownloadInfo.ContentType.UNKNOWN;
        public ContentType u = ContentType.UNKNOWN;
        public int v;
        public long w;

        public TaskInfo a() {
            ContentType K;
            Format format = this.g;
            if (format != null) {
                if (this.h == null) {
                    this.h = format.getTag();
                    this.i = this.g.getTag();
                }
                if (this.f == null) {
                    this.f = this.g.getDownloadUrl();
                }
            }
            if (this.t == DownloadInfo.ContentType.UNKNOWN) {
                String b = b();
                if (!TextUtils.isEmpty(b)) {
                    this.t = q99.S(b);
                }
            }
            ContentType contentType = ContentType.VIDEO;
            if (this.t == DownloadInfo.ContentType.IMAGE) {
                this.a = TaskType.TASK_VIDEO;
                K = ContentType.IMAGE;
            } else if (YoutubeCodec.isYoutubeHDTag(this.h)) {
                this.a = TaskType.TASK_1080P;
                K = ContentType.VIDEO;
            } else if (YoutubeCodec.isYoutubeWebMTag(this.h)) {
                this.a = TaskType.TASK_WEBM;
                K = ContentType.VIDEO;
            } else if (YoutubeCodec.isMp3Tag(this.h)) {
                this.a = TaskType.TASK_MP3;
                K = ContentType.AUDIO;
            } else if (YoutubeCodec.isWebM2Mp3Tag(this.h)) {
                this.a = TaskType.TASK_WEBM_MP3;
                K = ContentType.AUDIO;
            } else if (YoutubeCodec.isM4aTag(this.h)) {
                this.a = TaskType.TASK_M4A;
                K = ContentType.AUDIO;
            } else if (q99.I(this.h)) {
                this.a = TaskType.TASK_DIRECT_DOWNLOAD;
                K = ContentType.UNKNOWN;
            } else {
                this.a = TaskType.TASK_VIDEO;
                Format format2 = this.g;
                if (format2 == null) {
                    K = ContentType.VIDEO;
                } else {
                    K = TaskInfo.K(format2.getMime());
                }
            }
            ContentType contentType2 = this.u;
            ContentType contentType3 = ContentType.UNKNOWN;
            if (contentType2 == contentType3) {
                this.u = K;
            }
            if (this.u == contentType3) {
                String b2 = b();
                if (!TextUtils.isEmpty(b2)) {
                    this.u = TaskInfo.J(b2);
                }
            }
            if (TextUtils.isEmpty(this.c)) {
                Format format3 = this.g;
                if (format3 != null) {
                    q99.K(this.b, format3);
                }
                String j = og8.j(this.b);
                StringBuilder sb = new StringBuilder();
                if (TextUtils.isEmpty(j)) {
                    j = PhoenixApplication.y().getString(R.string.unknown);
                }
                sb.append(j);
                sb.append(" - ");
                sb.append(System.currentTimeMillis());
                this.c = sb.toString();
            }
            if (this.a != null) {
                if ((!TextUtils.isEmpty(this.f) || !TextUtils.isEmpty(this.b)) && this.t != null && this.u != null) {
                    TaskInfo taskInfo = new TaskInfo(this.a);
                    taskInfo.k = this.c;
                    taskInfo.l = this.d;
                    taskInfo.P(this.e);
                    taskInfo.p = this.h;
                    taskInfo.q = this.i;
                    taskInfo.Q(this.b);
                    taskInfo.f487o = this.f;
                    taskInfo.s = this.j;
                    taskInfo.w = this.k;
                    taskInfo.y = this.l;
                    taskInfo.r = this.t;
                    taskInfo.B = this.u;
                    taskInfo.C = this.v;
                    taskInfo.h = this.m;
                    taskInfo.G = this.n;
                    taskInfo.M = this.p;
                    taskInfo.H = this.f488o;
                    taskInfo.V = this.r;
                    taskInfo.d = this.w;
                    taskInfo.l0 = this.s;
                    if (TextUtils.isEmpty(this.k)) {
                        this.k = TaskInfo.r(taskInfo);
                    }
                    taskInfo.w = this.k;
                    return taskInfo;
                }
                return null;
            }
            return null;
        }

        public final String b() {
            if (!TextUtils.isEmpty(this.e)) {
                return di2.C(this.e);
            }
            Format format = this.g;
            if (format != null) {
                return format.getExt();
            }
            return null;
        }

        public b c(String str) {
            this.m = str;
            return this;
        }

        public b d(DownloadInfo.ContentType contentType) {
            this.t = contentType;
            return this;
        }

        public b e(ContentType contentType) {
            this.u = contentType;
            return this;
        }

        public b f(String str) {
            this.r = str;
            return this;
        }

        public b g(String str) {
            this.q = str;
            return this;
        }

        public b h(String str) {
            this.e = str;
            return this;
        }

        public b i(Format format) {
            this.g = format;
            return this;
        }

        public b j(String str, boolean z) {
            this.h = str;
            if (!z) {
                this.i = str;
            }
            return this;
        }

        public b k(String str) {
            this.k = str;
            return this;
        }

        public b l(boolean z) {
            this.n = z;
            return this;
        }

        public b m(long j) {
            this.j = j;
            return this;
        }

        public b n(String str) {
            this.l = str;
            return this;
        }

        public b o(String str) {
            this.b = str;
            return this;
        }

        public b p(String str) {
            this.s = str;
            return this;
        }

        public b q(String str) {
            this.f = str;
            return this;
        }

        public b r(int i) {
            this.v = i;
            return this;
        }

        public b s(String str) {
            this.d = str;
            return this;
        }

        public b t(String str) {
            this.c = str;
            return this;
        }

        public b u(long j) {
            this.w = j;
            return this;
        }
    }

    /* loaded from: classes4.dex */
    public static class c extends kd1 {

        /* loaded from: classes4.dex */
        public static class a {
            public static final String[] a = {".mp3", ".m4a", ".mp4", ".3gp", ".avi"};

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Removed duplicated region for block: B:64:0x0162  */
            /* JADX WARN: Removed duplicated region for block: B:66:0x0167  */
            /* JADX WARN: Removed duplicated region for block: B:70:0x016e  */
            /* JADX WARN: Removed duplicated region for block: B:72:0x0173  */
            /* JADX WARN: Removed duplicated region for block: B:98:? A[RETURN, SYNTHETIC] */
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public static void a(android.content.Context r18, android.database.sqlite.SQLiteDatabase r19) {
                /*
                    Method dump skipped, instructions count: 375
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: com.snaptube.taskManager.datasets.TaskInfo.c.a.a(android.content.Context, android.database.sqlite.SQLiteDatabase):void");
            }

            public static boolean b(String str) {
                if (str == null) {
                    return false;
                }
                String lowerCase = str.toLowerCase();
                for (String str2 : a) {
                    if (lowerCase.endsWith(str2)) {
                        return true;
                    }
                }
                return false;
            }
        }

        @Override // o.jd1
        public String c() {
            return "taskinfo";
        }

        @Override // o.kd1, o.jd1
        public void e(Context context, SQLiteDatabase sQLiteDatabase) {
            super.e(context, sQLiteDatabase);
            try {
                a.a(context, sQLiteDatabase);
            } catch (Throwable th) {
                th.printStackTrace();
            }
        }

        @Override // o.kd1, o.jd1
        public void f(Context context, SQLiteDatabase sQLiteDatabase, int i, int i2) {
            if (i < 7) {
                try {
                    kd1.i(sQLiteDatabase, c(), "visible", "INTEGER DEFAULT 1");
                } catch (Throwable th) {
                    ProductionEnv.logException("UpgradeDbException", th);
                    super.f(context, sQLiteDatabase, i, i2);
                    return;
                }
            }
            if (i < 8) {
                kd1.i(sQLiteDatabase, c(), "meta_key", "TEXT");
                kd1.i(sQLiteDatabase, c(), "has_mp3_meta", "INTEGER DEFAULT 0");
            }
            if (i < 9) {
                kd1.i(sQLiteDatabase, c(), "app_version", "TEXT");
            }
            if (i < 10) {
                kd1.i(sQLiteDatabase, c(), "content_type2", "TEXT");
            }
            if (i < 11) {
                kd1.i(sQLiteDatabase, c(), "finalFormatTag", "TEXT");
                sQLiteDatabase.execSQL("UPDATE " + c() + " SET finalFormatTag = formatTag");
            }
            if (i < 12) {
                kd1.i(sQLiteDatabase, c(), "task_fail_times", "INTEGER DEFAULT 0");
            }
            if (i < 13) {
                kd1.i(sQLiteDatabase, c(), "ad_pos_name", "TEXT");
            }
            if (i < 14) {
                kd1.i(sQLiteDatabase, c(), "category", "TEXT");
            }
            if (i < 15) {
                kd1.i(sQLiteDatabase, c(), "lock", "INTEGER DEFAULT 0");
                kd1.i(sQLiteDatabase, c(), "originPath", "TEXT");
                kd1.i(sQLiteDatabase, c(), "app_guide_home_install_times", "INTEGER DEFAULT 0");
                kd1.i(sQLiteDatabase, c(), "lockTime", "INTEGER DEFAULT 0");
            }
            if (i < 16) {
                kd1.i(sQLiteDatabase, c(), "notification_send_status", "INTEGER DEFAULT 1");
            }
            if (i < 17) {
                kd1.i(sQLiteDatabase, c(), "start_times", "INTEGER DEFAULT 0");
            }
            if (i < 18) {
                kd1.i(sQLiteDatabase, c(), "has_auto_retry", "INTEGER DEFAULT 0");
                kd1.i(sQLiteDatabase, c(), "has_manual_retry", "INTEGER DEFAULT 0");
            }
            if (i < 19) {
                kd1.i(sQLiteDatabase, c(), "plugin_message", "TEXT");
            }
            if (i < 20) {
                kd1.i(sQLiteDatabase, c(), "finishedTime", "INTEGER DEFAULT 0");
            }
        }

        @Override // o.kd1
        public Map j() {
            Map j = super.j();
            j.put("type", "TEXT");
            j.put(NotificationCompat.CATEGORY_PROGRESS, "INTEGER");
            j.put(DownloadModel.TOTAL_BYTES, "INTEGER");
            j.put("download_speed", "INTEGER");
            j.put("current_bytes", "INTEGER");
            j.put("referer", "TEXT");
            j.put("status", "TEXT");
            j.put("runningDescription", "TEXT");
            j.put("title", "TEXT");
            j.put("thumbnailUrl", "TEXT");
            j.put("createdTime", "TEXT");
            j.put("filePath", "INTEGER");
            j.put("requestUrl", "TEXT");
            j.put("formatTag", "TEXT");
            j.put("finalFormatTag", "TEXT");
            j.put("contentType", "TEXT");
            j.put("media_duration", "INTEGER");
            j.put("unread", "INTEGER");
            j.put("current_download_id", "INTEGER");
            j.put("md5", "TEXT");
            j.put("extra", "TEXT");
            j.put("identity", "TEXT");
            j.put("visible", "INTEGER DEFAULT 1");
            j.put("meta_key", "TEXT");
            j.put("has_mp3_meta", "INTEGER");
            j.put("app_version", "TEXT");
            j.put("content_type2", "TEXT");
            j.put("task_fail_times", "INTEGER");
            j.put("ad_pos_name", "TEXT");
            j.put("category", "TEXT");
            j.put("lock", "INTEGER DEFAULT 0");
            j.put("originPath", "TEXT");
            j.put("app_guide_home_install_times", "INTEGER");
            j.put("lockTime", "INTEGER");
            j.put("notification_send_status", "INTEGER");
            j.put("start_times", "INTEGER");
            j.put("finishedTime", "INTEGER");
            j.put("has_auto_retry", "INTEGER");
            j.put("has_manual_retry", "INTEGER");
            j.put("plugin_message", "TEXT");
            return j;
        }

        @Override // o.kd1
        public String k() {
            return null;
        }
    }

    public TaskInfo(TaskType taskType) {
        this(taskType, -1L);
    }

    public static ContentType J(String str) {
        if (TextUtils.isEmpty(str)) {
            return ContentType.UNKNOWN;
        }
        MediaUtil.MediaType r = MediaUtil.r(str);
        if (r == MediaUtil.MediaType.AUDIO) {
            return ContentType.AUDIO;
        }
        if (r == MediaUtil.MediaType.VIDEO) {
            return ContentType.VIDEO;
        }
        if (r == MediaUtil.MediaType.IMAGE) {
            return ContentType.IMAGE;
        }
        if (str.toLowerCase().equals(".apk")) {
            return ContentType.APK;
        }
        return ContentType.UNKNOWN;
    }

    public static ContentType K(String str) {
        if (TextUtils.isEmpty(str)) {
            return ContentType.UNKNOWN;
        }
        MediaUtil.MediaType s = MediaUtil.s(str);
        if (s == MediaUtil.MediaType.AUDIO) {
            return ContentType.AUDIO;
        }
        if (s == MediaUtil.MediaType.VIDEO) {
            return ContentType.VIDEO;
        }
        if (s == MediaUtil.MediaType.IMAGE) {
            return ContentType.IMAGE;
        }
        if (s == MediaUtil.MediaType.MOVIE) {
            return ContentType.VIDEO;
        }
        return ContentType.UNKNOWN;
    }

    public static String r(TaskInfo taskInfo) {
        if (taskInfo == null) {
            return "";
        }
        switch (a.a[taskInfo.b.ordinal()]) {
            case 1:
                return String.valueOf(taskInfo.f487o.hashCode());
            case 2:
            case 3:
            case 4:
            case 5:
            case 6:
            case 7:
                try {
                    return q99.M(taskInfo.g + taskInfo.p + taskInfo.G);
                } catch (NoSuchAlgorithmException unused) {
                    return String.valueOf(taskInfo.g.hashCode()) + "-" + String.valueOf(taskInfo.p.hashCode()) + "-" + taskInfo.G;
                }
            case 8:
            case 11:
            case 12:
            case 13:
            default:
                return taskInfo.f487o;
            case 9:
            case 10:
                try {
                    return q99.M(taskInfo.f487o);
                } catch (NoSuchAlgorithmException e) {
                    ProductionEnv.throwExceptForDebugging(e);
                    return taskInfo.f487o;
                }
            case 14:
                if (!(taskInfo instanceof com.snaptube.taskManager.datasets.a)) {
                    return "";
                }
                com.snaptube.taskManager.datasets.a aVar = (com.snaptube.taskManager.datasets.a) taskInfo;
                return "apktask_" + aVar.getPackageName() + aVar.getVersion();
            case 15:
                throw new IllegalArgumentException("Use IncrementalTaskInfo#getTaskIdentity() for self-upgrade patch task");
            case 16:
                return taskInfo.w;
        }
    }

    public static TaskInfo s(Cursor cursor) {
        TaskInfo taskInfo;
        int columnIndex = cursor.getColumnIndex("_id");
        int columnIndex2 = cursor.getColumnIndex("type");
        if (columnIndex != -1 && columnIndex2 != -1) {
            long j = cursor.getInt(columnIndex);
            TaskType valueOf = TaskType.valueOf(cursor.getString(columnIndex2));
            taskInfo = null;
            switch (a.a[valueOf.ordinal()]) {
                case 1:
                case 2:
                case 3:
                case 4:
                case 5:
                case 6:
                case 7:
                case 8:
                case 9:
                case 10:
                case 11:
                case 12:
                case 13:
                    taskInfo = new TaskInfo(valueOf, j);
                    break;
                case 14:
                    taskInfo = new com.snaptube.taskManager.datasets.a(j);
                    break;
                case 15:
                    taskInfo = new ml3(j);
                    break;
                case 16:
                    break;
                default:
                    return null;
            }
        } else {
            taskInfo = new TaskInfo(TaskType.UNKNOWN);
        }
        taskInfo.F(cursor);
        return taskInfo;
    }

    public boolean A() {
        if (!YoutubeCodec.isWebM2Mp3Tag(this.q) && !YoutubeCodec.isYoutubeWebMTag(this.q) && !YoutubeCodec.isMp3Tag(this.q) && !YoutubeCodec.isM4aTag(this.q) && !MediaUtil.p(this.q) && !dd2.j(this.q)) {
            return false;
        }
        return true;
    }

    public boolean B() {
        TaskType taskType = this.b;
        if (taskType != TaskType.TASK_EXTRACT_AUDIO && taskType != TaskType.TASK_WHATSAPP) {
            return false;
        }
        return true;
    }

    public boolean C() {
        FailReason failReason = this.p0;
        if (failReason != FailReason.EXTRACT_TIMEOUT && failReason != FailReason.DOWNLOAD_TIMEOUT) {
            return false;
        }
        return true;
    }

    public boolean D() {
        if (!TextUtils.isEmpty(this.Y) && !TextUtils.equals(this.Y, GlobalConfig.getAppContext().getPackageName())) {
            return false;
        }
        return true;
    }

    public final boolean E() {
        TaskType taskType = this.b;
        if (taskType != TaskType.TASK_VIDEO && taskType != TaskType.TASK_1080P && taskType != TaskType.TASK_WEBM && taskType != TaskType.TASK_WEBM_MP3 && taskType != TaskType.TASK_MP3 && taskType != TaskType.TASK_M4A && taskType != TaskType.TASK_DIRECT_DOWNLOAD && taskType != TaskType.TASK_EXTRACT_AUDIO && taskType != TaskType.TASK_WHATSAPP && taskType != TaskType.TASK_BT && taskType != TaskType.TASK_LYRIC && taskType != TaskType.TASK_BLOB && taskType != TaskType.TASK_APK && taskType != TaskType.TASK_PATCH) {
            return false;
        }
        return true;
    }

    public void F(Cursor cursor) {
        boolean z;
        boolean z2;
        boolean z3;
        boolean z4;
        boolean z5;
        boolean z6;
        int columnIndex = cursor.getColumnIndex(NotificationCompat.CATEGORY_PROGRESS);
        if (columnIndex != -1) {
            this.c = cursor.getInt(columnIndex);
        }
        int columnIndex2 = cursor.getColumnIndex(DownloadModel.TOTAL_BYTES);
        if (columnIndex2 != -1) {
            this.d = cursor.getLong(columnIndex2);
        }
        int columnIndex3 = cursor.getColumnIndex("current_bytes");
        if (columnIndex3 != -1) {
            this.e = cursor.getLong(columnIndex3);
        }
        int columnIndex4 = cursor.getColumnIndex("download_speed");
        if (columnIndex4 != -1) {
            this.f = cursor.getLong(columnIndex4);
        }
        int columnIndex5 = cursor.getColumnIndex("referer");
        if (columnIndex5 != -1) {
            this.g = cursor.getString(columnIndex5);
        }
        int columnIndex6 = cursor.getColumnIndex("status");
        if (columnIndex6 != -1) {
            this.i = TaskStatus.valueOf(cursor.getString(columnIndex6));
        }
        int columnIndex7 = cursor.getColumnIndex("runningDescription");
        if (columnIndex7 != -1) {
            this.j = cursor.getString(columnIndex7);
        }
        int columnIndex8 = cursor.getColumnIndex("title");
        if (columnIndex8 != -1) {
            this.k = cursor.getString(columnIndex8);
        }
        int columnIndex9 = cursor.getColumnIndex("thumbnailUrl");
        if (columnIndex9 != -1) {
            this.l = cursor.getString(columnIndex9);
        }
        int columnIndex10 = cursor.getColumnIndex("createdTime");
        if (columnIndex10 != -1) {
            this.m = cursor.getLong(columnIndex10);
        }
        int columnIndex11 = cursor.getColumnIndex("filePath");
        if (columnIndex11 != -1) {
            this.n = cursor.getString(columnIndex11);
        }
        int columnIndex12 = cursor.getColumnIndex("requestUrl");
        if (columnIndex12 != -1) {
            this.f487o = cursor.getString(columnIndex12);
        }
        int columnIndex13 = cursor.getColumnIndex("formatTag");
        if (columnIndex13 != -1) {
            this.p = cursor.getString(columnIndex13);
        }
        int columnIndex14 = cursor.getColumnIndex("finalFormatTag");
        if (columnIndex14 != -1) {
            this.q = cursor.getString(columnIndex14);
        }
        int columnIndex15 = cursor.getColumnIndex("contentType");
        if (columnIndex15 != -1) {
            this.r = DownloadInfo.ContentType.valueOf(cursor.getString(columnIndex15));
        }
        int columnIndex16 = cursor.getColumnIndex("media_duration");
        if (columnIndex16 != -1) {
            this.s = cursor.getLong(columnIndex16);
        }
        int columnIndex17 = cursor.getColumnIndex("unread");
        boolean z7 = false;
        if (columnIndex17 != -1) {
            if (cursor.getInt(columnIndex17) == 1) {
                z6 = true;
            } else {
                z6 = false;
            }
            this.t = z6;
        }
        int columnIndex18 = cursor.getColumnIndex("current_download_id");
        if (columnIndex18 != -1) {
            this.u = cursor.getLong(columnIndex18);
        }
        int columnIndex19 = cursor.getColumnIndex("md5");
        if (columnIndex19 != -1) {
            this.v = cursor.getString(columnIndex19);
        }
        int columnIndex20 = cursor.getColumnIndex("identity");
        if (columnIndex20 != -1) {
            this.w = cursor.getString(columnIndex20);
        }
        int columnIndex21 = cursor.getColumnIndex("visible");
        if (columnIndex21 != -1) {
            if (cursor.getInt(columnIndex21) != -1) {
                z5 = true;
            } else {
                z5 = false;
            }
            this.x = z5;
        }
        int columnIndex22 = cursor.getColumnIndex("meta_key");
        if (columnIndex22 != -1) {
            this.y = cursor.getString(columnIndex22);
        }
        int columnIndex23 = cursor.getColumnIndex("has_mp3_meta");
        if (columnIndex23 != -1) {
            if (cursor.getInt(columnIndex23) == 1) {
                z4 = true;
            } else {
                z4 = false;
            }
            this.z = z4;
        }
        int columnIndex24 = cursor.getColumnIndex("app_version");
        if (columnIndex24 != -1) {
            this.A = cursor.getString(columnIndex24);
        }
        int columnIndex25 = cursor.getColumnIndex("ad_pos_name");
        if (columnIndex25 != -1) {
            this.D = cursor.getString(columnIndex25);
        }
        int columnIndex26 = cursor.getColumnIndex("category");
        if (columnIndex26 != -1) {
            this.h = cursor.getString(columnIndex26);
        }
        int columnIndex27 = cursor.getColumnIndex("lock");
        if (columnIndex27 != -1) {
            if (cursor.getInt(columnIndex27) == 1) {
                z3 = true;
            } else {
                z3 = false;
            }
            this.G = z3;
        }
        int columnIndex28 = cursor.getColumnIndex("originPath");
        if (columnIndex28 != -1) {
            this.M = cursor.getString(columnIndex28);
        }
        int columnIndex29 = cursor.getColumnIndex("lockTime");
        if (columnIndex29 != -1) {
            this.H = cursor.getLong(columnIndex29);
        }
        try {
            int columnIndex30 = cursor.getColumnIndex("content_type2");
            if (columnIndex30 != -1) {
                this.B = ContentType.valueOf(cursor.getString(columnIndex30));
            }
        } catch (IllegalArgumentException | NullPointerException unused) {
            this.B = ContentType.UNKNOWN;
        }
        int columnIndex31 = cursor.getColumnIndex("task_fail_times");
        if (columnIndex31 != -1) {
            this.C = cursor.getInt(columnIndex31);
        }
        int columnIndex32 = cursor.getColumnIndex("app_guide_home_install_times");
        if (columnIndex32 != -1) {
            this.E = cursor.getInt(columnIndex32);
        }
        int columnIndex33 = cursor.getColumnIndex("notification_send_status");
        if (columnIndex33 != -1) {
            if (cursor.getInt(columnIndex33) == 1) {
                z2 = true;
            } else {
                z2 = false;
            }
            this.Z = z2;
        }
        int columnIndex34 = cursor.getColumnIndex("start_times");
        if (columnIndex34 != -1) {
            this.g0 = cursor.getInt(columnIndex34);
        }
        int columnIndex35 = cursor.getColumnIndex("finishedTime");
        if (columnIndex35 != -1) {
            this.h0 = cursor.getLong(columnIndex35);
        }
        int columnIndex36 = cursor.getColumnIndex("has_auto_retry");
        if (columnIndex36 != -1) {
            if (cursor.getInt(columnIndex36) == 1) {
                z = true;
            } else {
                z = false;
            }
            this.i0 = z;
        }
        int columnIndex37 = cursor.getColumnIndex("has_manual_retry");
        if (columnIndex37 != -1) {
            if (cursor.getInt(columnIndex37) == 1) {
                z7 = true;
            }
            this.j0 = z7;
        }
        N(cursor);
    }

    public void G(Map map) {
        this.N = lc5.e((String) map.get("extract_duration"));
        this.O = lc5.e((String) map.get("download_duration"));
        this.P = lc5.e((String) map.get("process_duration"));
        this.Q = lc5.c((String) map.get("extract_count"));
        this.R = (String) map.get("extract_from");
        this.S = Boolean.valueOf((String) map.get("extra_download_only_wifi")).booleanValue();
        this.T = Boolean.valueOf((String) map.get("visible_when_finish")).booleanValue();
        this.U = Boolean.parseBoolean((String) map.get("allowMobileDownload"));
        this.V = (String) map.get("downloadFrom");
        this.W = Boolean.parseBoolean((String) map.get("resetTaskInfoIfNeed"));
        this.X = (String) map.get("extractor_type");
        this.Y = (String) map.get("pkg_referrer");
        this.a0 = (String) map.get("playlistTitle");
        this.b0 = (String) map.get("playlistUrl");
        this.c0 = Boolean.parseBoolean((String) map.get("isPlaylistBatchDown"));
        this.e0 = Boolean.parseBoolean((String) map.get("isFastDownload"));
        this.f0 = Boolean.parseBoolean((String) map.get("isBatchDownload"));
        this.d0 = (String) map.get("scenes");
        String str = (String) map.get("extra_data");
        if (!TextUtils.isEmpty(str)) {
            try {
                R(GsonUtils.a(str));
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
        this.l0 = (String) map.get("reportMeta");
        this.m0 = lc5.e((String) map.get("background_duration"));
        this.o0 = Boolean.parseBoolean((String) map.get("isLocalCovert"));
        this.p0 = FailReason.getByCode(lc5.c((String) map.get("fail_reason")));
        this.q0 = (String) map.get("fail_message");
    }

    public Map H() {
        mt mtVar = new mt();
        mtVar.put("extract_duration", String.valueOf(this.N));
        mtVar.put("download_duration", String.valueOf(this.O));
        mtVar.put("process_duration", String.valueOf(this.P));
        mtVar.put("extract_count", String.valueOf(this.Q));
        mtVar.put("extract_from", this.R);
        mtVar.put("extra_download_only_wifi", String.valueOf(this.S));
        mtVar.put("visible_when_finish", String.valueOf(this.T));
        mtVar.put("allowMobileDownload", String.valueOf(this.U));
        mtVar.put("downloadFrom", String.valueOf(this.V));
        mtVar.put("resetTaskInfoIfNeed", String.valueOf(this.W));
        mtVar.put("extractor_type", this.X);
        mtVar.put("pkg_referrer", this.Y);
        mtVar.put("playlistTitle", this.a0);
        mtVar.put("playlistUrl", this.b0);
        mtVar.put("isPlaylistBatchDown", String.valueOf(this.c0));
        mtVar.put("isBatchDownload", String.valueOf(this.f0));
        mtVar.put("isFastDownload", String.valueOf(this.e0));
        mtVar.put("scenes", this.d0);
        Map map = this.k0;
        if (map != null) {
            mtVar.put("extra_data", d03.h(map));
        }
        mtVar.put("reportMeta", this.l0);
        mtVar.put("background_duration", String.valueOf(this.m0));
        mtVar.put("isLocalCovert", String.valueOf(this.o0));
        FailReason failReason = this.p0;
        if (failReason != null) {
            mtVar.put("fail_reason", String.valueOf(failReason.code));
        }
        mtVar.put("fail_message", this.q0);
        return mtVar;
    }

    public void I(ContentValues contentValues) {
        int i;
        contentValues.put("type", this.b.name());
        contentValues.put(NotificationCompat.CATEGORY_PROGRESS, Integer.valueOf(this.c));
        contentValues.put(DownloadModel.TOTAL_BYTES, Long.valueOf(this.d));
        contentValues.put("current_bytes", Long.valueOf(this.e));
        contentValues.put("download_speed", Long.valueOf(this.f));
        contentValues.put("referer", this.g);
        contentValues.put("status", this.i.name());
        contentValues.put("runningDescription", this.j);
        contentValues.put("title", this.k);
        contentValues.put("thumbnailUrl", this.l);
        contentValues.put("createdTime", Long.valueOf(this.m));
        contentValues.put("filePath", i());
        contentValues.put("requestUrl", this.f487o);
        contentValues.put("formatTag", this.p);
        contentValues.put("finalFormatTag", this.q);
        contentValues.put("contentType", this.r.name());
        contentValues.put("media_duration", Long.valueOf(this.s));
        contentValues.put("unread", Integer.valueOf(this.t ? 1 : 0));
        contentValues.put("current_download_id", Long.valueOf(this.u));
        contentValues.put("md5", this.v);
        contentValues.put("identity", this.w);
        if (this.x) {
            i = 1;
        } else {
            i = -1;
        }
        contentValues.put("visible", Integer.valueOf(i));
        contentValues.put("meta_key", this.y);
        contentValues.put("has_mp3_meta", Integer.valueOf(this.z ? 1 : 0));
        contentValues.put("app_version", this.A);
        contentValues.put("content_type2", this.B.name());
        contentValues.put("task_fail_times", Integer.valueOf(this.C));
        contentValues.put("ad_pos_name", this.D);
        contentValues.put("category", this.h);
        contentValues.put("lock", Integer.valueOf(this.G ? 1 : 0));
        contentValues.put("originPath", this.M);
        contentValues.put("app_guide_home_install_times", Integer.valueOf(this.E));
        contentValues.put("lockTime", Long.valueOf(this.H));
        contentValues.put("notification_send_status", Integer.valueOf(this.Z ? 1 : 0));
        contentValues.put("start_times", Integer.valueOf(this.g0));
        contentValues.put("finishedTime", Long.valueOf(this.h0));
        contentValues.put("has_auto_retry", Integer.valueOf(this.i0 ? 1 : 0));
        contentValues.put("has_manual_retry", Integer.valueOf(this.j0 ? 1 : 0));
        try {
            contentValues.put("extra", h());
        } catch (JSONException unused) {
        }
    }

    public void L(String str, Object obj) {
        if (str != null && obj != null) {
            O().put(str, obj);
        }
    }

    public void M(Map map) {
        if (map != null && !map.isEmpty()) {
            for (Map.Entry entry : map.entrySet()) {
                L((String) entry.getKey(), entry.getValue());
            }
        }
    }

    public void N(Cursor cursor) {
        int columnIndex = cursor.getColumnIndex("extra");
        if (columnIndex == -1) {
            return;
        }
        String string = cursor.getString(columnIndex);
        if (TextUtils.isEmpty(string)) {
            return;
        }
        try {
            JSONObject jSONObject = new JSONObject(string);
            Iterator<String> keys = jSONObject.keys();
            mt mtVar = new mt();
            while (keys.hasNext()) {
                String next = keys.next();
                mtVar.put(next, jSONObject.getString(next));
            }
            G(mtVar);
        } catch (JSONException unused) {
        }
    }

    public final synchronized Map O() {
        try {
            if (this.k0 == null) {
                this.k0 = new ConcurrentHashMap();
            }
        } catch (Throwable th) {
            throw th;
        }
        return this.k0;
    }

    public void P(String str) {
        this.n = str;
    }

    public void Q(String str) {
        this.g = str;
    }

    public void R(Map map) {
        M(map);
    }

    public LocalVideoAlbumInfo S() {
        boolean z;
        if (!E()) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LocalVideoEpisodeInfo(this.k, i(), this.t));
        LocalVideoAlbumInfo localVideoAlbumInfo = new LocalVideoAlbumInfo(this.a, i(), arrayList, this.r.name());
        localVideoAlbumInfo.setLock(this.G);
        localVideoAlbumInfo.setTaskInfo(this);
        File parentFile = new File(i()).getParentFile();
        if (parentFile != null && !parentFile.canWrite()) {
            z = true;
        } else {
            z = false;
        }
        localVideoAlbumInfo.setSystemFile(z);
        localVideoAlbumInfo.setNetVideoInfo(T());
        localVideoAlbumInfo.setCreateTime(this.m * 1000);
        localVideoAlbumInfo.setFinishTime(this.h0);
        return localVideoAlbumInfo;
    }

    public NetVideoInfo T() {
        if (!E()) {
            return null;
        }
        NetVideoInfo netVideoInfo = new NetVideoInfo();
        netVideoInfo.setTitle(this.k);
        netVideoInfo.setId(this.a);
        netVideoInfo.setSource(this.g);
        netVideoInfo.setFormat(this.p);
        netVideoInfo.setDownloadIdentify(this.w);
        netVideoInfo.setDuration(k());
        netVideoInfo.setCtime(this.m);
        netVideoInfo.setHasMediaMeta(this.z);
        VideoCover videoCover = new VideoCover();
        videoCover.setS(this.l);
        videoCover.setL(this.l);
        netVideoInfo.setCover(videoCover);
        if (this.b == TaskType.TASK_BT) {
            netVideoInfo.setType(VideoType.BT_MOVIE.getType());
        } else {
            netVideoInfo.setType(VideoType.MOVIE.getType());
        }
        netVideoInfo.setTotalEpisodesNum(1);
        ArrayList arrayList = new ArrayList(1);
        arrayList.add(og8.j(this.g));
        netVideoInfo.setProviderNames(arrayList);
        return netVideoInfo;
    }

    public b d() {
        return new b().s(this.l).h(this.n).d(this.r).j(this.p, false).o(n()).q(this.f487o).m(this.s).k(this.w).n(this.y).e(this.B).r(this.C).t(this.k).c(this.h).f(this.V).p(this.l0);
    }

    public String e() {
        return this.h;
    }

    public ContentValues f() {
        ContentValues contentValues = new ContentValues();
        I(contentValues);
        return contentValues;
    }

    public String g() {
        if (this.G) {
            if (!TextUtils.isEmpty(this.k)) {
                return this.k;
            }
            return rh2.b(l());
        } else if (TextUtils.isEmpty(i())) {
            return this.k;
        } else {
            return rh2.b(i());
        }
    }

    public String h() {
        Map H = H();
        if (H == null) {
            return "";
        }
        JSONObject jSONObject = new JSONObject();
        for (String str : H.keySet()) {
            jSONObject.put(str, H.get(str));
        }
        return jSONObject.toString();
    }

    public String i() {
        String str = this.n;
        if (str == null) {
            return "";
        }
        return str;
    }

    public String j() {
        return this.p;
    }

    public long k() {
        long j = this.s;
        if (j != 0) {
            return j;
        }
        return lp4.b(this.n);
    }

    public String l() {
        if (TextUtils.isEmpty(this.M)) {
            return this.k;
        }
        return rh2.b(this.M);
    }

    public String m() {
        return hb9.g(this.b0);
    }

    public String n() {
        if (!TextUtils.isEmpty(this.g)) {
            return this.g;
        }
        return this.f487o;
    }

    public Map o() {
        return this.k0;
    }

    public String p() {
        return this.i0 + RequestTimeModel.DELIMITER + this.j0;
    }

    public String q() {
        return this.d0;
    }

    public String t() {
        return this.k;
    }

    public String toString() {
        return "TaskInfo{id=" + this.a + ", type=" + this.b + ", progress=" + this.c + ", totalBytes=" + this.d + ", currentBytes=" + this.e + ", downloadSpeed=" + this.f + ", referrer='" + this.g + "', category='" + this.h + "', status=" + this.i + ", runningDescription='" + this.j + "', title='" + this.k + "', thumbnailUrl='" + this.l + "', createdTime=" + this.m + ", filePath='" + this.n + "', requestUrl='" + this.f487o + "', formatTag='" + this.p + "', finalFormatTag='" + this.q + "', contentType=" + this.r + ", mediaDuration=" + this.s + ", unread=" + this.t + ", currentDownloadId=" + this.u + ", md5='" + this.v + "', identity='" + this.w + "', visible=" + this.x + ", metaKey='" + this.y + "', hasMP3Meta=" + this.z + ", appVersion='" + this.A + "', contentType2=" + this.B + ", taskFailedTimes=" + this.C + ", adPosName='" + this.D + "', appInstallHomeGuideCount=" + this.E + ", pluginName='" + this.F + "', lock=" + this.G + ", lockTime=" + this.H + ", contentSource='" + this.I + "', videoSource='" + this.J + "', guideAppPackageName='" + this.L + "', originPath='" + this.M + "', extractDuration=" + this.N + ", downloadDuration=" + this.O + ", processDuration=" + this.P + ", extractCount=" + this.Q + ", extractFrom='" + this.R + "', downloadOnlyWifi=" + this.S + ", visibleWhenFinish=" + this.T + ", allowMobileDownload=" + this.U + ", downloadFrom='" + this.V + "', resetTaskInfoIfNeed=" + this.W + ", extractorType='" + this.X + "', pkgReferrer='" + this.Y + "', hasSendFinishNotification=" + this.Z + ", playlistTitle='" + this.a0 + "', playlistUrl='" + this.b0 + "', isPlaylistBatchDown=" + this.c0 + ", scenes='" + this.d0 + "', isFastDownload=" + this.e0 + ", isBatchDownload=" + this.f0 + ", taskStartTimes=" + this.g0 + ", taskFinishTimes=" + this.h0 + ", hasAutoRetry=" + this.i0 + ", hasManualRetry=" + this.j0 + '}';
    }

    public boolean u() {
        if (!"extract_audio".equals(this.p)) {
            long j = this.d;
            if (j <= 0 || j != this.e || !A()) {
                return false;
            }
        }
        return true;
    }

    public boolean v() {
        if (this.i == TaskStatus.RUNNING && u()) {
            return true;
        }
        return false;
    }

    public boolean w() {
        if (this.p0 == FailReason.EXTRACT_HTTP_UNAUTHORIZED) {
            return true;
        }
        return false;
    }

    public boolean x() {
        if (this.p0 == FailReason.EXTRACT_LOGIN_REQUIRED) {
            return true;
        }
        return false;
    }

    public boolean y() {
        if (this.p0 == FailReason.EXTRACT_MEDIA_UNAVAILABLE) {
            return true;
        }
        return false;
    }

    public boolean z() {
        if (this.K == MetaSource.SONG_LIBRARY) {
            return true;
        }
        return false;
    }

    public TaskInfo(TaskType taskType, long j) {
        this.c = 0;
        this.d = 0L;
        this.e = 0L;
        this.f = 0L;
        this.g = "";
        this.h = "";
        this.i = TaskStatus.PENDING;
        this.j = "";
        this.k = "";
        this.l = "";
        this.m = System.currentTimeMillis() / 1000;
        this.n = "";
        this.f487o = "";
        this.p = "";
        this.q = "";
        this.r = DownloadInfo.ContentType.UNKNOWN;
        this.s = 0L;
        this.t = true;
        this.u = -1L;
        this.v = "";
        this.w = "";
        this.x = true;
        this.y = "";
        this.z = false;
        this.A = "";
        this.B = ContentType.UNKNOWN;
        this.C = 0;
        this.D = "";
        this.E = 0;
        this.G = false;
        this.H = 0L;
        this.K = MetaSource.OTHER;
        this.M = "";
        this.N = 0L;
        this.O = 0L;
        this.P = 0L;
        this.Q = 0;
        this.S = false;
        this.T = false;
        this.U = false;
        this.W = false;
        this.X = "";
        this.d0 = "non_browser_inside";
        this.g0 = 0;
        this.h0 = 0L;
        this.i0 = false;
        this.j0 = false;
        this.b = taskType;
        this.a = j;
        this.A = vv7.Q(PhoenixApplication.y());
    }
}
