package o;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.support.v4.media.MediaMetadataCompat;
import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import android.webkit.URLUtil;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.phoenix.download.DownloadInfo;
import com.phoenix.slog.SnapTubeLogger;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.extractor.pluginlib.models.VideoInfo;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.mixed_list.model.VideoInfo;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.download.storage.DownloadRootDirStore;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.net.URLDecoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import o.wr1;
import o.zr1;
import retrofit2.Response;
import rx.Emitter;
/* loaded from: classes4.dex */
public class q99 {
    public static final Pattern a = Pattern.compile("[a-zA-Z0-9_\\-\\./]+");
    public static int b = 1;
    public static int c = 2;
    public static int d = 3;

    /* loaded from: classes4.dex */
    public class a implements w3 {
        public final /* synthetic */ TaskInfo a;
        public final /* synthetic */ Format b;
        public final /* synthetic */ String c;
        public final /* synthetic */ String d;

        public a(TaskInfo taskInfo, Format format, String str, String str2) {
            this.a = taskInfo;
            this.b = format;
            this.c = str;
            this.d = str2;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            TaskInfoDBUtils.k(this.a, this.b, this.c, this.d);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements w3 {
        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public class c implements w3 {
        public final /* synthetic */ TaskInfo a;

        public c(TaskInfo taskInfo) {
            this.a = taskInfo;
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Emitter emitter) {
            TaskInfo N0 = TaskInfoDBUtils.N0(this.a.w);
            if (N0 == null) {
                emitter.onNext(Boolean.FALSE);
                return;
            }
            TaskInfoDBUtils.m0(N0.a);
            emitter.onNext(Boolean.valueOf(new File(N0.i()).delete()));
        }
    }

    /* loaded from: classes4.dex */
    public class d implements pu2 {
        public final /* synthetic */ MediaMetadataCompat a;
        public final /* synthetic */ VideoInfo b;
        public final /* synthetic */ String c;

        public d(MediaMetadataCompat mediaMetadataCompat, VideoInfo videoInfo, String str) {
            this.a = mediaMetadataCompat;
            this.b = videoInfo;
            this.c = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(String str) {
            return rx.c.O(q99.q(this.a, this.b, str, this.c));
        }
    }

    /* loaded from: classes4.dex */
    public class e implements si6 {
        public final /* synthetic */ Exception[] a;

        public e(Exception[] excArr) {
            this.a = excArr;
        }

        @Override // o.si6
        /* renamed from: a */
        public boolean d(Bitmap bitmap, Object obj, ax7 ax7Var, DataSource dataSource, boolean z) {
            return false;
        }

        @Override // o.si6
        public boolean c(GlideException glideException, Object obj, ax7 ax7Var, boolean z) {
            this.a[0] = glideException;
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public class f extends ub7 {
        public final /* synthetic */ String d;
        public final /* synthetic */ MediaMetadataCompat.Builder e;
        public final /* synthetic */ CountDownLatch f;
        public final /* synthetic */ VideoInfo g;
        public final /* synthetic */ Exception[] h;

        public f(String str, MediaMetadataCompat.Builder builder, CountDownLatch countDownLatch, VideoInfo videoInfo, Exception[] excArr) {
            this.d = str;
            this.e = builder;
            this.f = countDownLatch;
            this.g = videoInfo;
            this.h = excArr;
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Bitmap bitmap, d88 d88Var) {
            int i;
            ProductionEnv.d("YoutubeDownloadUtil", "succeed to write meta image:" + this.d + ", " + bitmap.getWidth() + "*" + bitmap.getHeight());
            if (hb9.s(this.d) && bitmap.getWidth() < 1280 && bitmap.getWidth() / bitmap.getHeight() < 1.7777777777777777d) {
                bitmap = ta0.e(bitmap, bitmap.getWidth(), (int) (bitmap.getWidth() * 0.5538462f));
            }
            double width = bitmap.getWidth() / bitmap.getHeight();
            if (bitmap.getConfig() == Bitmap.Config.ARGB_8888) {
                i = 4;
            } else {
                i = 2;
            }
            if (width > 1.0d) {
                double d = width * 720.0d;
                if (bitmap.getAllocationByteCount() > ((long) Math.ceil(720.0d * d * i))) {
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) d, 720, true);
                    ProductionEnv.d("YoutubeDownloadUtil", "origin size too big and after cut:" + bitmap.getWidth() + "*" + bitmap.getHeight() + ", all:" + bitmap.getAllocationByteCount());
                }
            } else {
                double d2 = 720.0d / width;
                if (bitmap.getAllocationByteCount() > ((long) Math.ceil(720.0d * d2 * i))) {
                    bitmap = Bitmap.createScaledBitmap(bitmap, 720, (int) d2, true);
                    ProductionEnv.d("YoutubeDownloadUtil", "origin size too big and after cut:" + bitmap.getWidth() + "*" + bitmap.getHeight() + ", all:" + bitmap.getAllocationByteCount());
                }
            }
            this.e.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, bitmap);
            this.f.countDown();
        }

        @Override // o.j70, o.ax7
        public void s(Drawable drawable) {
            String str;
            VideoInfo videoInfo = this.g;
            String str2 = this.d;
            int i = q99.b;
            Exception exc = this.h[0];
            if (exc != null) {
                str = exc.getMessage();
            } else {
                str = "GlideException is null";
            }
            q99.W(videoInfo, str2, i, str);
            this.f.countDown();
        }
    }

    /* loaded from: classes4.dex */
    public class g implements pu2 {
        public final /* synthetic */ String a;

        public g(String str) {
            this.a = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public rx.c call(String str) {
            String str2 = null;
            if (!hb9.B(this.a)) {
                return rx.c.O(null);
            }
            String a = rk1.a(PhoenixApplication.y());
            if (a != null) {
                String H = hb9.H(this.a);
                if (!TextUtils.isEmpty(H)) {
                    try {
                        Response<com.snaptube.mixed_list.model.VideoInfo> execute = ((com.snaptube.premium.app.a) fb1.a(PhoenixApplication.y())).V().a("snippet", H, a).execute();
                        if (execute.body() != null && execute.body().getItems().size() > 0) {
                            for (VideoInfo.Item item : execute.body().getItems()) {
                                if (item.getSnippet() != null && item.getSnippet().getChannelTitle() != null) {
                                    str2 = item.getSnippet().getChannelTitle();
                                }
                            }
                        }
                    } catch (IOException e) {
                        SnapTubeLogger.w("YoutubeDownloadUtil", ProductionEnv.getStackTraceString(e));
                    }
                }
            }
            return rx.c.O(str2);
        }
    }

    /* loaded from: classes4.dex */
    public static /* synthetic */ class h {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MediaUtil.MediaType.values().length];
            a = iArr;
            try {
                iArr[MediaUtil.MediaType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[MediaUtil.MediaType.AUDIO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[MediaUtil.MediaType.VIDEO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[MediaUtil.MediaType.MOVIE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                a[MediaUtil.MediaType.UNKNOWN.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
        }
    }

    public static String A(String str, String str2, Format format) {
        String B = B(format);
        String str3 = "";
        if (!TextUtils.isEmpty(B) && !str.contains(B)) {
            str3 = "" + B;
        }
        if (!TextUtils.isEmpty(str2)) {
            str3 = str3 + str2;
        }
        String str4 = str3 + "." + format.getExt();
        return P(i(O(Q(str, format)), 170 - (str4.getBytes().length + ".download".getBytes().length)) + str4);
    }

    public static String B(Format format) {
        if (TextUtils.isEmpty(format.getAlias())) {
            return "";
        }
        return "(" + format.getAlias().trim().replaceAll("\\s", "_") + ")";
    }

    public static String C() {
        Date date = new Date();
        return String.format(Locale.getDefault(), "Media_Download_%tF_%tT", date, date);
    }

    public static String D(String str) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        return str.replace("Unconfirmed_download_", "");
    }

    public static GlobalConfig.ContentDir E(String str) {
        int i = h.a[MediaUtil.s(str).ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 4) {
                        return null;
                    }
                    return GlobalConfig.ContentDir.MOVIE;
                }
                return GlobalConfig.ContentDir.VIDEO;
            }
            return GlobalConfig.ContentDir.AUDIO;
        }
        return GlobalConfig.ContentDir.IMAGE;
    }

    public static String F(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo) {
        if (videoInfo.getThumbnails() != null && !videoInfo.getThumbnails().isEmpty()) {
            for (g28 g28Var : videoInfo.getThumbnails()) {
                if (g28Var.b() == 5 && URLUtil.isValidUrl(g28Var.c())) {
                    return g28Var.c();
                }
            }
            return videoInfo.getThumbnailUrl();
        }
        return videoInfo.getThumbnailUrl();
    }

    public static rx.c G(String str) {
        return rx.c.O(str).F(new g(str));
    }

    public static boolean H(String[] strArr, String str) {
        try {
            String host = new URL(str).getHost();
            for (String str2 : strArr) {
                if (host.endsWith(str2)) {
                    return true;
                }
            }
            return false;
        } catch (Exception e2) {
            e2.printStackTrace();
            return false;
        }
    }

    public static boolean I(String str) {
        if (str != null && str.startsWith("_direct_download-")) {
            return true;
        }
        return false;
    }

    public static boolean J(String str) {
        if (str != null && str.startsWith("Unconfirmed_download_")) {
            return true;
        }
        return false;
    }

    public static void L(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                di2.T(str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
    }

    public static String M(String str) {
        byte[] digest = MessageDigest.getInstance(SameMD5.TAG).digest(str.getBytes());
        StringBuilder sb = new StringBuilder();
        for (byte b2 : digest) {
            sb.append(Integer.toHexString((b2 & 240) >> 4));
            sb.append(Integer.toHexString(b2 & 15));
        }
        return sb.toString();
    }

    public static String N(String str) {
        try {
            return M(str);
        } catch (NoSuchAlgorithmException unused) {
            return String.valueOf(str.hashCode());
        }
    }

    public static String O(String str) {
        try {
            try {
                str = URLDecoder.decode(str, "UTF-8");
            } catch (Exception unused) {
            }
        } catch (Exception unused2) {
            str = URLDecoder.decode(str);
        }
        if (DownloadRootDirStore.a.y()) {
            str = rh2.a(str, '-');
        }
        return rh2.l(rh2.k(str));
    }

    public static String P(String str) {
        return O(str);
    }

    public static String Q(String str, Format format) {
        if (!TextUtils.isEmpty(format.getExt()) && str.trim().toLowerCase().endsWith(format.getExt().toLowerCase())) {
            return str.substring(0, str.trim().length() - format.getExt().length());
        }
        return str;
    }

    public static DownloadInfo.ContentType R(String str) {
        return S(di2.C(str));
    }

    public static DownloadInfo.ContentType S(String str) {
        if (MediaUtil.d(str)) {
            return DownloadInfo.ContentType.AUDIO;
        }
        if (MediaUtil.e(str)) {
            return DownloadInfo.ContentType.IMAGE;
        }
        return DownloadInfo.ContentType.VIDEO_YOUTUBE;
    }

    public static File T(String str) {
        String E = di2.E(str);
        String C = di2.C(str);
        if (!TextUtils.isEmpty(C)) {
            C = "." + C;
        }
        return new File(x(MimeTypeMap.getSingleton().getMimeTypeFromExtension(C)), rh2.l(i(O(E), 170 - C.length())) + C);
    }

    public static File U(String str, String str2, String str3, Format format) {
        String A = A(str2, str3, format);
        if (TextUtils.isEmpty(str)) {
            str = x(format.getMime());
        }
        return new File(str, A);
    }

    public static void V(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo) {
        if (videoInfo == null) {
            return;
        }
        if (!TextUtils.isEmpty(videoInfo.getArtist())) {
            bo6.K().g(new ReportPropertyBuilder().setEventName("Task").setAction("fill_artist_ok").setProperty("video_duration", Long.valueOf(videoInfo.getDurationInSecond())).setProperty("content_url", videoInfo.getSource()));
        } else {
            bo6.K().g(new ReportPropertyBuilder().setEventName("Task").setAction("fill_artist_fail").setProperty("video_duration", Long.valueOf(videoInfo.getDurationInSecond())).setProperty("content_url", videoInfo.getSource()));
        }
    }

    public static void W(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, String str, int i, String str2) {
        ReportPropertyBuilder reportPropertyBuilder = new ReportPropertyBuilder();
        reportPropertyBuilder.setEventName("AppError").setAction("thumbnail_download").setProperty("refer_url", videoInfo.getSource()).setProperty("base_url", videoInfo.getThumbnailUrl()).setProperty("url", str).setProperty("error_no", Integer.valueOf(i)).setProperty("error", str2);
        bo6.K().g(reportPropertyBuilder);
    }

    public static void c(MediaMetadataCompat.Builder builder, com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo) {
        String str;
        ax7 ax7Var = null;
        try {
            str = F(videoInfo);
        } catch (Exception e2) {
            e = e2;
            str = null;
        }
        try {
            CountDownLatch countDownLatch = new CountDownLatch(1);
            Exception[] excArr = new Exception[1];
            ax7Var = kj3.i(GlobalConfig.getAppContext(), str, new e(excArr), null, new f(str, builder, countDownLatch, videoInfo, excArr));
            countDownLatch.await(30L, TimeUnit.SECONDS);
        } catch (Exception e3) {
            e = e3;
            com.bumptech.glide.a.v(GlobalConfig.getAppContext()).j(ax7Var);
            SnapTubeLogger.w("YoutubeDownloadUtil", ProductionEnv.getStackTraceString(e));
            W(videoInfo, str, d, e.getMessage());
        }
    }

    public static TaskInfo d(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, Format format, zr1 zr1Var, Map map) {
        wh4 wh4Var = new wh4(map);
        String d2 = wh4Var.d(wr1.b.a, "");
        boolean d3 = zr1Var.d();
        TaskInfo.b f2 = f(videoInfo, format, d2, zr1Var.b());
        if (d3) {
            f2.j(format.getTag(), true);
        }
        TaskInfo a2 = f2.a();
        if (zr1Var.e()) {
            a2.G = true;
            a2.H = System.currentTimeMillis();
        }
        a2.S = zr1Var.f();
        a2.W = zr1Var.g();
        a2.Y = wh4Var.d(wr1.b.b, "");
        a2.V = wh4Var.d(wr1.b.g, "");
        a2.a0 = wh4Var.d(wr1.b.c, "");
        a2.b0 = wh4Var.d(wr1.b.d, "");
        a2.d0 = wh4Var.d(wr1.b.f, "");
        String str = wr1.b.j;
        Boolean bool = Boolean.FALSE;
        a2.c0 = wh4Var.b(str, bool).booleanValue();
        a2.f0 = wh4Var.b(wr1.b.h, bool).booleanValue();
        a2.e0 = wh4Var.b(wr1.b.i, bool).booleanValue();
        a2.R((Map) wh4Var.c(wr1.b.k));
        a2.l0 = wh4Var.d(wr1.b.e, "");
        a2.L(Format.Fields.ORIGIN_TAG, format.getOriginTag() + "");
        a2.M(videoInfo.getReportData());
        if (!TextUtils.isEmpty(videoInfo.getSource())) {
            j58.a(az7.a.get(videoInfo.getSource()));
        }
        if (format.getSize() > 0) {
            a2.d = format.getSize();
        }
        return a2;
    }

    public static TaskInfo.b e(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, Format format, String str) {
        return f(videoInfo, format, str, null);
    }

    public static TaskInfo.b f(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, Format format, String str, String str2) {
        String str3;
        String P;
        TaskInfo.b bVar = new TaskInfo.b();
        if (format != null) {
            str3 = format.getThumbnail();
        } else {
            str3 = null;
        }
        TaskInfo.b i = bVar.c(str).o(videoInfo.getSource()).i(format);
        if (TextUtils.isEmpty(str2)) {
            P = P(videoInfo.getTitle());
        } else {
            P = P(str2);
        }
        TaskInfo.b t = i.t(P);
        if (TextUtils.isEmpty(str3)) {
            str3 = h28.b(videoInfo);
        }
        return t.s(str3).m(videoInfo.getDurationInSecond()).n(videoInfo.getMetaKey()).g(videoInfo.getExtractorType());
    }

    public static com.snaptube.extractor.pluginlib.models.VideoInfo g(String str, String str2, String str3, String str4, String str5) {
        if (TextUtils.isEmpty(str3)) {
            str3 = MimeTypeMap.getSingleton().getMimeTypeFromExtension(p73.d(str2));
            if (MediaUtil.s(str3) == MediaUtil.MediaType.UNKNOWN) {
                str3 = null;
            }
        }
        if (TextUtils.isEmpty(str) || TextUtils.isEmpty(str2) || TextUtils.isEmpty(str3)) {
            return null;
        }
        String host = Uri.parse(str).getHost();
        if (TextUtils.isEmpty(host)) {
            ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("fail to create video info: cannot parse url host, source = " + str + ", downloadUrl = " + str2 + ", title = " + str4 + ", mine = " + str3 + ", thumbnailUrl = " + str5));
            host = "unknown";
        }
        String N = N(str2);
        if (TextUtils.isEmpty(str4)) {
            str4 = host + "-" + N;
        }
        com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo = new com.snaptube.extractor.pluginlib.models.VideoInfo();
        videoInfo.setSource(str);
        videoInfo.setTitle(str4);
        videoInfo.setThumbnailUrl(str5);
        ArrayList arrayList = new ArrayList(1);
        Format format = new Format();
        format.setAlias(MediaUtil.q(str3));
        format.setTag(r(N));
        format.setDownloadUrl(str2);
        format.setMime(str3);
        arrayList.add(format);
        videoInfo.setFormats(arrayList);
        return videoInfo;
    }

    public static void h(File file) {
        if (!file.isDirectory()) {
            return;
        }
        file.mkdirs();
        try {
            new File(file, ".nomedia").createNewFile();
        } catch (IOException e2) {
            e2.printStackTrace();
        }
    }

    public static String i(String str, int i) {
        return e08.d(str, i);
    }

    public static void j(ek1 ek1Var, String str) {
        boolean z;
        com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo = new com.snaptube.extractor.pluginlib.models.VideoInfo();
        videoInfo.setSource(ek1Var.f());
        videoInfo.setTitle(ek1Var.m());
        videoInfo.setDurationInSecond(ek1Var.g());
        videoInfo.setThumbnailUrl(ek1Var.a());
        Format format = new Format();
        format.setTag(ek1Var.i());
        format.setExt(rh2.c(ek1Var.b()));
        format.setMime(MediaUtil.b(format.getExt()));
        format.setDownloadUrl(ek1Var.f());
        String v = v(ek1Var.e(), format);
        String K = Config.K();
        zr1.a k = new zr1.a().l(v).k(K);
        if (ek1Var.c() == 1) {
            z = true;
        } else {
            z = false;
        }
        zr1 i = k.n(z).o(System.currentTimeMillis()).p(true).i();
        HashMap hashMap = new HashMap();
        hashMap.put(wr1.b.g, str);
        hashMap.put(wr1.b.f, "non_browser_inside");
        n(d(videoInfo, format, i, hashMap), format, K, v, false);
    }

    public static TaskInfo k(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, Format format, zr1 zr1Var, Map map) {
        c94.a(videoInfo.getSource());
        TaskInfo d2 = d(videoInfo, format, zr1Var, map);
        n(d2, format, zr1Var.a(), zr1Var.b(), zr1Var.c());
        return d2;
    }

    public static void l(TaskInfo taskInfo, Format format, String str, String str2, boolean z) {
        if (taskInfo != null) {
            if (!z) {
                TaskInfoDBUtils.k(taskInfo, format, str, str2);
            } else {
                rx.c.l(new c(taskInfo), Emitter.BackpressureMode.BUFFER).x0(q18.b).s0(new a(taskInfo, format, str, str2), new b());
            }
        }
    }

    public static void m(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, Format format, String str, String str2, String str3, boolean z, String str4) {
        TaskInfo a2 = e(videoInfo, format, str3).a();
        a2.x = false;
        a2.V = str4;
        a2.d0 = "non_browser_inside";
        a2.R(videoInfo.getReportData());
        n(a2, format, str, str2, z);
    }

    public static void n(TaskInfo taskInfo, Format format, String str, String str2, boolean z) {
        l(taskInfo, format, y(str, E(format.getMime())), str2, z);
    }

    public static MediaMetadataCompat o(MediaMetadataCompat mediaMetadataCompat, String str, String str2, long j, String str3, String str4) {
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder(mediaMetadataCompat);
        if (TextUtils.isEmpty(mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_TITLE))) {
            builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, str);
        }
        if (TextUtils.isEmpty(mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM))) {
            builder.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, jn4.e(str));
        }
        if (j > 0 && mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION) <= 0) {
            builder.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, j);
        }
        if (!TextUtils.isEmpty(str4) && URLUtil.isNetworkUrl(str4) && TextUtils.isEmpty(mediaMetadataCompat.getString("com.snaptube.metadata.REFERRER_URL"))) {
            builder.putString("com.snaptube.metadata.REFERRER_URL", str4);
        }
        if (TextUtils.isEmpty(mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI)) && URLUtil.isValidUrl(str2)) {
            builder.putString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, str2);
        }
        if (mediaMetadataCompat.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART) == null) {
            Bitmap bitmap = null;
            try {
                if (URLUtil.isValidUrl(str2)) {
                    bitmap = hj3.d(str2);
                }
            } catch (Exception e2) {
                ProductionEnv.errorLog("YoutubeDownloadUtil", ProductionEnv.getStackTraceString(e2));
            }
            if (bitmap == null) {
                try {
                    bitmap = hj3.j(str3);
                } catch (Exception e3) {
                    ProductionEnv.errorLog("YoutubeDownloadUtil", ProductionEnv.getStackTraceString(e3));
                }
            }
            if (bitmap != null) {
                try {
                    builder.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, bitmap);
                } catch (Exception e4) {
                    ProductionEnv.errorLog("YoutubeDownloadUtil", ProductionEnv.getStackTraceString(e4));
                }
            }
        }
        return builder.build();
    }

    public static rx.c p(MediaMetadataCompat mediaMetadataCompat, com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, String str) {
        V(videoInfo);
        if (!TextUtils.isEmpty(videoInfo.getArtist())) {
            return rx.c.O(q(mediaMetadataCompat, videoInfo, videoInfo.getArtist(), str));
        }
        return G(videoInfo.getSource()).F(new d(mediaMetadataCompat, videoInfo, str));
    }

    public static MediaMetadataCompat q(MediaMetadataCompat mediaMetadataCompat, com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, String str, String str2) {
        MediaMetadataCompat.Builder builder = new MediaMetadataCompat.Builder(mediaMetadataCompat);
        if (TextUtils.isEmpty(mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_TITLE))) {
            builder.putString(MediaMetadataCompat.METADATA_KEY_TITLE, videoInfo.getTitle());
        }
        if (TextUtils.isEmpty(mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM))) {
            builder.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, jn4.e(str));
        }
        if (videoInfo.getDurationInSecond() > 0 && mediaMetadataCompat.getLong(MediaMetadataCompat.METADATA_KEY_DURATION) <= 0) {
            builder.putLong(MediaMetadataCompat.METADATA_KEY_DURATION, videoInfo.getDurationInSecond());
        }
        if (!TextUtils.isEmpty(str) && TextUtils.isEmpty(mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ARTIST))) {
            builder.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, str);
        }
        if (!TextUtils.isEmpty(str2) && TextUtils.isEmpty(mediaMetadataCompat.getString("com.snaptube.metadata.REFERRER_URL"))) {
            builder.putString("com.snaptube.metadata.REFERRER_URL", str2);
        }
        if (TextUtils.isEmpty(mediaMetadataCompat.getString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI)) && URLUtil.isValidUrl(videoInfo.getThumbnailUrl())) {
            builder.putString(MediaMetadataCompat.METADATA_KEY_ALBUM_ART_URI, videoInfo.getThumbnailUrl());
        }
        if (mediaMetadataCompat.getBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART) == null && URLUtil.isValidUrl(videoInfo.getThumbnailUrl())) {
            c(builder, videoInfo);
        }
        return builder.build();
    }

    public static String r(String str) {
        return "_direct_download-" + str;
    }

    public static String s(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, Format format, boolean z) {
        if (z) {
            try {
                return M(videoInfo.getSource() + format.getTag() + ".audio-of-video");
            } catch (NoSuchAlgorithmException unused) {
                return videoInfo.getSource().hashCode() + "-" + format.getTag().hashCode() + "-1027745994";
            }
        }
        try {
            return M(videoInfo.getSource() + format.getTag());
        } catch (NoSuchAlgorithmException unused2) {
            return videoInfo.getSource().hashCode() + "-" + format.getTag().hashCode();
        }
    }

    public static String t(com.snaptube.extractor.pluginlib.models.VideoInfo videoInfo, Format format) {
        try {
            return M(videoInfo.getSource() + format.getTag() + false);
        } catch (NoSuchAlgorithmException unused) {
            return videoInfo.getSource().hashCode() + "-" + format.getTag().hashCode() + "-false";
        }
    }

    public static String u(String str, String str2) {
        if (!TextUtils.isEmpty(str)) {
            return str;
        }
        return z(str2);
    }

    public static String v(String str, Format format) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        String B = B(format);
        int length = B.getBytes().length + ".download".getBytes().length;
        String O = O(Q(str, format));
        if (!O.contains(B)) {
            O = i(O, 170 - length) + B;
        }
        return P(O);
    }

    public static String w(GlobalConfig.ContentDir contentDir) {
        return y(null, contentDir);
    }

    public static String x(String str) {
        return w(E(str));
    }

    public static String y(String str, GlobalConfig.ContentDir contentDir) {
        String b2 = os1.b(str);
        if (contentDir != null) {
            String str2 = GlobalConfig.CONTENT_DIRS[contentDir.ordinal()];
            if (!b2.endsWith(str2)) {
                StringBuilder sb = new StringBuilder();
                sb.append(str2);
                String str3 = File.separator;
                sb.append(str3);
                if (!b2.endsWith(sb.toString())) {
                    b2 = b2 + str3 + str2;
                }
            }
        }
        L(b2);
        return b2;
    }

    public static String z(String str) {
        String str2;
        if (!TextUtils.isEmpty(str)) {
            int indexOf = str.indexOf("?");
            if (indexOf == -1) {
                indexOf = str.indexOf("#");
            }
            if (indexOf == -1) {
                indexOf = str.length();
            }
            str2 = str.substring(0, indexOf);
        } else {
            str2 = "";
        }
        return "Unconfirmed_download_" + str2;
    }

    public static void K(String str, Format format) {
    }
}
