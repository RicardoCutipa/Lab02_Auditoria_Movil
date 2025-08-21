package com.snaptube.media;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.media.MediaMetadataRetriever;
import android.media.MediaScannerConnection;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.playercommon.exoplayer2.util.MimeTypes;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.media.MediaFileScanner;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.helper.DownloadRestoreHelper;
import com.snaptube.premium.history.DownloadHistoryHelper;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.base.utils.MediaScanUtil;
import com.wandoujia.base.utils.RxBus;
import java.io.File;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Date;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import o.ap7;
import o.di2;
import o.gn6;
import o.hm4;
import o.jn4;
import o.lc3;
import o.mc3;
import o.no5;
import o.o18;
import o.pu2;
import o.q18;
import o.rh2;
import o.v3;
import o.w3;
import o.y23;
import o.yh;
/* loaded from: classes3.dex */
public final class MediaFileScanner implements MediaScannerConnection.OnScanCompletedListener {
    public final Context c;
    public final lc3 d;
    public volatile boolean a = false;
    public volatile boolean b = false;
    public final pu2 e = new d();
    public final pu2 f = new e();

    /* loaded from: classes3.dex */
    public enum From {
        APPLICATION_FIRST_LAUNCH,
        FILES_ACTIVITY_START,
        DAILY_SCHEDULE,
        MEDIA_SCANNER_FINISHED_BROADCAST,
        NEW_SETTING
    }

    /* loaded from: classes3.dex */
    public class a implements w3 {
        public a() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Integer num) {
            ProductionEnv.errorLog("media", "scan media files finished, add " + num + " files");
            MediaFileScanner.this.a = false;
        }
    }

    /* loaded from: classes3.dex */
    public class b implements w3 {
        public b() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.errorLog("media", "Failed to scan media files: " + th);
            MediaFileScanner.this.a = false;
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes3.dex */
    public class c implements w3 {
        public c() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Integer num) {
            MediaFileScanner.this.D();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements pu2 {
        public d() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Set call(Cursor cursor) {
            long j;
            String string;
            boolean z;
            String string2;
            HashSet hashSet = new HashSet(cursor.getCount());
            ArrayList arrayList = new ArrayList();
            try {
                int columnIndexOrThrow = cursor.getColumnIndexOrThrow("_id");
                int columnIndexOrThrow2 = cursor.getColumnIndexOrThrow(MBridgeConstans.DYNAMIC_VIEW_WX_PATH);
                int columnIndexOrThrow3 = cursor.getColumnIndexOrThrow("lock");
                int columnIndexOrThrow4 = cursor.getColumnIndexOrThrow("origin_path");
                while (cursor.moveToNext()) {
                    try {
                        j = cursor.getLong(columnIndexOrThrow);
                        string = cursor.getString(columnIndexOrThrow2);
                        z = true;
                        if (cursor.getInt(columnIndexOrThrow3) != 1) {
                            z = false;
                        }
                        string2 = cursor.getString(columnIndexOrThrow4);
                    } catch (Throwable unused) {
                    }
                    if (!MediaUtil.k(string) || ap7.n().r(string)) {
                        MediaFileScanner mediaFileScanner = MediaFileScanner.this;
                        if (!z) {
                            string2 = string;
                        }
                        if (!mediaFileScanner.v(string2)) {
                            hashSet.add(string);
                        }
                    }
                    arrayList.add(Long.valueOf(j));
                }
                cursor.close();
                gn6.e(MediaFileScanner.this.d.B(arrayList));
                if (!arrayList.isEmpty()) {
                    RxBus.d().f(2);
                }
                return hashSet;
            } catch (Throwable th) {
                cursor.close();
                throw th;
            }
        }
    }

    /* loaded from: classes3.dex */
    public class e implements pu2 {
        public e() {
        }

        public static /* synthetic */ void c(Set set) {
            LockManager.a.X(false, set, false);
        }

        @Override // o.pu2
        /* renamed from: b */
        public rx.c call(final Set set) {
            List<IMediaFile> C = MediaFileScanner.C(MediaFileScanner.this.c, set);
            List<IMediaFile> F = MediaFileScanner.F(MediaFileScanner.this.c, set);
            ProductionEnv.d("MediaFileScanner", "existedFiles " + set.size());
            ArrayList arrayList = new ArrayList();
            if (C != null) {
                ProductionEnv.d("MediaFileScanner", "musicList " + C.size());
                arrayList.addAll(C);
                for (IMediaFile iMediaFile : C) {
                    set.add(iMediaFile.z());
                }
            }
            if (F != null) {
                ProductionEnv.d("MediaFileScanner", "videoList " + F.size());
                arrayList.addAll(F);
                for (IMediaFile iMediaFile2 : F) {
                    set.add(iMediaFile2.z());
                }
            }
            return MediaFileScanner.this.d.o(arrayList).u(new v3() { // from class: o.gm4
                @Override // o.v3
                public final void call() {
                    MediaFileScanner.e.c(set);
                }
            });
        }
    }

    /* loaded from: classes3.dex */
    public static class f {
        public String a;
        public long b;
        public long c;

        public f(String str, long j, long j2) {
            this.a = str;
            this.b = j;
            this.c = j2;
        }
    }

    public MediaFileScanner(Context context, lc3 lc3Var) {
        this.c = context;
        this.d = lc3Var;
    }

    public static List C(Context context, Set set) {
        Cursor query;
        if (!no5.c() || (query = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, "is_music = 1 OR ( is_ringtone = 0 AND is_alarm = 0 AND is_notification = 0)", null, "date_added")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(query.getCount());
        while (query.moveToNext()) {
            try {
                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string) && !set.contains(string) && !MediaUtil.k(string)) {
                    arrayList.add(k(query));
                }
            } finally {
                query.close();
            }
        }
        return arrayList;
    }

    public static List F(Context context, Set set) {
        Cursor query;
        if (!no5.c() || (query = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, null, null, null, "date_added")) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList(query.getCount());
        while (query.moveToNext()) {
            try {
                String string = query.getString(query.getColumnIndexOrThrow("_data"));
                if (!TextUtils.isEmpty(string) && !set.contains(string) && !MediaUtil.k(string)) {
                    arrayList.add(l(query));
                }
            } finally {
                query.close();
            }
        }
        return arrayList;
    }

    public static IMediaFile k(Cursor cursor) {
        hm4 hm4Var = new hm4();
        String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
        String string2 = cursor.getString(cursor.getColumnIndexOrThrow("mime_type"));
        hm4Var.m0(2);
        hm4Var.r0(string2);
        boolean z = true;
        if (!TextUtils.isEmpty(string) && MimeTypes.AUDIO_MP4.equalsIgnoreCase(string2) && string.contains(GlobalConfig.getContentDirName(GlobalConfig.ContentDir.VIDEO)) && MediaScanUtil.d(string) == 1) {
            ProductionEnv.w("MediaFileScanner", "scan audio, ignore system audio/webm mime type!! path: " + string);
            hm4Var.m0(3);
            hm4Var.r0(MediaScanUtil.a(string));
        }
        hm4Var.Y(string);
        hm4Var.s0(cursor.getLong(cursor.getColumnIndexOrThrow("_size")));
        hm4Var.d0(cursor.getString(cursor.getColumnIndexOrThrow("title")));
        hm4Var.setDuration(cursor.getLong(cursor.getColumnIndexOrThrow(IntentUtil.DURATION)) / 1000);
        hm4Var.E(cursor.getString(cursor.getColumnIndexOrThrow("album")));
        hm4Var.R(cursor.getString(cursor.getColumnIndexOrThrow("artist")));
        hm4Var.b0(cursor.getLong(cursor.getColumnIndexOrThrow("year")));
        hm4Var.o0(ContentUris.withAppendedId(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, cursor.getLong(cursor.getColumnIndexOrThrow("_id"))).toString());
        File file = new File(hm4Var.z());
        hm4Var.B(new Date(file.lastModified()));
        hm4Var.l0((file.getParentFile() == null || file.getParentFile().canWrite()) ? false : false);
        ProductionEnv.d("MediaFileScanner", "scan audio path: " + string + "mime type: " + string2);
        m(hm4Var);
        return hm4Var;
    }

    public static IMediaFile l(Cursor cursor) {
        boolean z;
        hm4 hm4Var = new hm4();
        hm4Var.m0(3);
        String string = cursor.getString(cursor.getColumnIndexOrThrow("_data"));
        hm4Var.Y(string);
        hm4Var.s0(cursor.getLong(cursor.getColumnIndexOrThrow("_size")));
        hm4Var.r0(cursor.getString(cursor.getColumnIndexOrThrow("mime_type")));
        if (TextUtils.isEmpty(string)) {
            hm4Var.d0(cursor.getString(cursor.getColumnIndexOrThrow("title")));
        } else {
            hm4Var.d0(di2.E(string));
        }
        hm4Var.setDuration(cursor.getLong(cursor.getColumnIndexOrThrow(IntentUtil.DURATION)) / 1000);
        hm4Var.E(cursor.getString(cursor.getColumnIndexOrThrow("album")));
        hm4Var.R(cursor.getString(cursor.getColumnIndexOrThrow("artist")));
        hm4Var.q0(cursor.getInt(cursor.getColumnIndexOrThrow("width")));
        hm4Var.k0(cursor.getInt(cursor.getColumnIndexOrThrow("height")));
        File file = new File(hm4Var.z());
        hm4Var.B(new Date(file.lastModified()));
        if (file.getParentFile() != null && !file.getParentFile().canWrite()) {
            z = true;
        } else {
            z = false;
        }
        hm4Var.l0(z);
        hm4Var.o0(ContentUris.withAppendedId(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, cursor.getLong(cursor.getColumnIndexOrThrow("_id"))).toString());
        m(hm4Var);
        return hm4Var;
    }

    public static void m(IMediaFile iMediaFile) {
        String z;
        y23 e2;
        if (iMediaFile != null && TextUtils.isEmpty(iMediaFile.L())) {
            if (iMediaFile.t0()) {
                z = iMediaFile.p0();
            } else {
                z = iMediaFile.z();
            }
            if (TextUtils.isEmpty(z)) {
                return;
            }
            boolean contains = z.contains(GlobalConfig.getContentDirName(GlobalConfig.ContentDir.AUDIO));
            boolean contains2 = z.contains(GlobalConfig.getContentDirName(GlobalConfig.ContentDir.VIDEO));
            if ((!contains && !contains2) || (e2 = DownloadHistoryHelper.a.e(z)) == null) {
                return;
            }
            iMediaFile.N(e2.a());
        }
    }

    public static Collection p(Context context, String str) {
        LinkedList linkedList = new LinkedList();
        try {
            IMediaFile s = s(context, str);
            if (s != null) {
                linkedList.add(s);
            }
        } catch (Throwable th) {
            th.printStackTrace();
        }
        try {
            IMediaFile t = t(context, str);
            if (t != null) {
                linkedList.add(t);
            }
        } catch (Throwable th2) {
            th2.printStackTrace();
        }
        return linkedList;
    }

    /* JADX WARN: Not initialized variable reg: 2, insn: 0x0041: MOVE  (r1 I:??[OBJECT, ARRAY]) = (r2 I:??[OBJECT, ARRAY]), block:B:8:0x0041 */
    public static IMediaFile q(String str) {
        MediaMetadataRetriever mediaMetadataRetriever;
        MediaMetadataRetriever mediaMetadataRetriever2;
        hm4 hm4Var = new hm4();
        hm4Var.Y(str);
        MediaMetadataRetriever mediaMetadataRetriever3 = null;
        try {
            try {
                mediaMetadataRetriever = new MediaMetadataRetriever();
                try {
                    mediaMetadataRetriever.setDataSource(str);
                    hm4Var.d0(mediaMetadataRetriever.extractMetadata(7));
                    hm4Var.s0(di2.H(str));
                    hm4Var.r0(mediaMetadataRetriever.extractMetadata(12));
                    String extractMetadata = mediaMetadataRetriever.extractMetadata(9);
                    if (!TextUtils.isEmpty(extractMetadata)) {
                        hm4Var.setDuration(Long.parseLong(extractMetadata) / 1000);
                    }
                    hm4Var.R(mediaMetadataRetriever.extractMetadata(2));
                    boolean z = true;
                    hm4Var.E(mediaMetadataRetriever.extractMetadata(1));
                    if (TextUtils.isEmpty(hm4Var.W())) {
                        hm4Var.m0(mc3.a(MediaScanUtil.d(str)));
                    } else {
                        hm4Var.m0(mc3.a(MediaScanUtil.c(hm4Var.W())));
                    }
                    File file = new File(str);
                    if (file.getParentFile() == null || file.getParentFile().canWrite()) {
                        z = false;
                    }
                    hm4Var.l0(z);
                    hm4Var.B(new Date(file.lastModified()));
                    jn4.u(mediaMetadataRetriever);
                    return hm4Var;
                } catch (Exception e2) {
                    e = e2;
                    e.printStackTrace();
                    jn4.u(mediaMetadataRetriever);
                    return null;
                }
            } catch (Throwable th) {
                th = th;
                mediaMetadataRetriever3 = mediaMetadataRetriever2;
                jn4.u(mediaMetadataRetriever3);
                throw th;
            }
        } catch (Exception e3) {
            e = e3;
            mediaMetadataRetriever = null;
        } catch (Throwable th2) {
            th = th2;
            jn4.u(mediaMetadataRetriever3);
            throw th;
        }
    }

    public static IMediaFile r(String str) {
        boolean z;
        hm4 hm4Var = new hm4();
        hm4Var.Y(str);
        try {
            String G = LockManager.a.G(str);
            hm4Var.d0(rh2.b(G));
            hm4Var.s0(di2.H(str));
            if (TextUtils.isEmpty(hm4Var.W())) {
                int a2 = mc3.a(MediaScanUtil.d(str));
                if (a2 == 0) {
                    a2 = mc3.a(MediaScanUtil.d(G));
                }
                hm4Var.m0(a2);
            } else {
                hm4Var.m0(mc3.a(MediaScanUtil.c(hm4Var.W())));
            }
            File file = new File(str);
            if (file.getParentFile() != null && !file.getParentFile().canWrite()) {
                z = true;
            } else {
                z = false;
            }
            hm4Var.l0(z);
            hm4Var.B(new Date(file.lastModified()));
            return hm4Var;
        } catch (Exception e2) {
            e2.printStackTrace();
            return null;
        }
    }

    public static IMediaFile s(Context context, String str) {
        Cursor query = context.getContentResolver().query(MediaStore.Audio.Media.EXTERNAL_CONTENT_URI, null, "_data = ? AND is_music = 1 OR ( is_ringtone = 0 AND is_alarm = 0 AND is_notification = 0)", new String[]{str}, "date_added");
        IMediaFile iMediaFile = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    iMediaFile = k(query);
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    query.close();
                }
            }
        }
        return iMediaFile;
    }

    public static IMediaFile t(Context context, String str) {
        Cursor query = context.getContentResolver().query(MediaStore.Video.Media.EXTERNAL_CONTENT_URI, null, "_data = ? ", new String[]{str}, "date_added");
        IMediaFile iMediaFile = null;
        if (query != null) {
            try {
                if (query.moveToFirst()) {
                    iMediaFile = l(query);
                }
            } catch (Throwable th) {
                try {
                    th.printStackTrace();
                } finally {
                    query.close();
                }
            }
        }
        return iMediaFile;
    }

    public static /* synthetic */ boolean w(String str, File file, String str2) {
        return str2.toLowerCase().endsWith(str);
    }

    public IMediaFile A(String str, String str2, boolean z) {
        IMediaFile r;
        if (TextUtils.isEmpty(str2)) {
            return null;
        }
        if (!z && MediaScanUtil.d(str2) != 3) {
            r = q(str);
        } else {
            r = r(str);
        }
        if (r == null) {
            return null;
        }
        if (TextUtils.isEmpty(r.getTitle())) {
            r.d0(di2.E(str2));
        }
        r.i0(str2);
        r.G(true);
        m(r);
        return r;
    }

    public synchronized void B(From from) {
        if (this.a) {
            return;
        }
        this.a = true;
        Config.X5(System.currentTimeMillis());
        this.d.v(String.format(Locale.US, "SELECT %s,%s,%s,%s FROM %s WHERE %s IN (%d,%d,%d)", "_id", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "lock", "origin_path", "media_file", "mediaType", 2, 3, 1), new String[0]).x0(q18.b).S(this.e).F(this.f).w(new c()).W(yh.c()).s0(new a(), new b());
    }

    public final void D() {
        if (!no5.c() || this.b || Config.M2()) {
            return;
        }
        this.b = true;
        ArrayList arrayList = new ArrayList();
        for (String str : DownloadRestoreHelper.a.g()) {
            n(arrayList, new File(Environment.getExternalStorageDirectory().getAbsolutePath(), str), "spf");
        }
        u(arrayList);
        Config.h5();
        this.b = false;
    }

    public void E(final File file) {
        o18.h(new Runnable() { // from class: o.cm4
            @Override // java.lang.Runnable
            public final void run() {
                MediaFileScanner.this.z(file);
            }
        });
    }

    public final void G() {
        DownloadRestoreHelper.o();
    }

    public void n(List list, File file, final String str) {
        File[] listFiles;
        if (file != null && file.isDirectory() && (listFiles = file.listFiles(new FilenameFilter() { // from class: o.dm4
            @Override // java.io.FilenameFilter
            public final boolean accept(File file2, String str2) {
                boolean w;
                w = MediaFileScanner.w(str, file2, str2);
                return w;
            }
        })) != null) {
            for (File file2 : listFiles) {
                list.add(new f(file2.getAbsolutePath(), file2.length(), file2.lastModified()));
            }
        }
    }

    public lc3 o() {
        return this.d;
    }

    /* JADX WARN: Code restructure failed: missing block: B:26:0x0085, code lost:
        if (0 == 0) goto L23;
     */
    /* JADX WARN: Code restructure failed: missing block: B:29:0x008c, code lost:
        if (r1.isEmpty() == false) goto L26;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x008e, code lost:
        return;
     */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x0097, code lost:
        if (com.snaptube.util.ProductionEnv.isLoggable() == false) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:33:0x0099, code lost:
        r12 = r1.iterator();
     */
    /* JADX WARN: Code restructure failed: missing block: B:35:0x00a1, code lost:
        if (r12.hasNext() == false) goto L32;
     */
    /* JADX WARN: Code restructure failed: missing block: B:36:0x00a3, code lost:
        com.snaptube.util.ProductionEnv.d("MediaFileScanner", "MediaLibrary", "onScanCompleted add media file " + ((com.snaptube.media.model.IMediaFile) r12.next()));
     */
    /* JADX WARN: Code restructure failed: missing block: B:37:0x00be, code lost:
        com.snaptube.util.ProductionEnv.d("MediaFileScanner", "MediaLibrary", "onScanCompleted: " + r11);
        r10.d.o(r1).x0(o.q18.b).u0(o.ud5.a());
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x00e5, code lost:
        return;
     */
    @Override // android.media.MediaScannerConnection.OnScanCompletedListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void onScanCompleted(java.lang.String r11, android.net.Uri r12) {
        /*
            r10 = this;
            boolean r0 = android.text.TextUtils.isEmpty(r11)
            if (r0 != 0) goto Led
            if (r12 != 0) goto La
            goto Led
        La:
            java.io.File r0 = new java.io.File
            r0.<init>(r11)
            boolean r1 = r0.exists()
            if (r1 != 0) goto L16
            return
        L16:
            java.util.LinkedList r1 = new java.util.LinkedList
            r1.<init>()
            r2 = 0
            android.content.Context r3 = r10.c     // Catch: java.lang.Throwable -> L4d
            android.content.ContentResolver r4 = r3.getContentResolver()     // Catch: java.lang.Throwable -> L4d
            r8 = 0
            r9 = 0
            r6 = 0
            r7 = 0
            r5 = r12
            android.database.Cursor r2 = r4.query(r5, r6, r7, r8, r9)     // Catch: java.lang.Throwable -> L4d
            if (r2 == 0) goto L6c
            boolean r12 = r2.moveToFirst()     // Catch: java.lang.Throwable -> L4d
            if (r12 == 0) goto L6c
            java.lang.String r12 = "mime_type"
            int r12 = r2.getColumnIndexOrThrow(r12)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r12 = r2.getString(r12)     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = "video"
            boolean r3 = r12.startsWith(r3)     // Catch: java.lang.Throwable -> L4d
            if (r3 == 0) goto L4f
            com.snaptube.media.model.IMediaFile r12 = l(r2)     // Catch: java.lang.Throwable -> L4d
            r1.add(r12)     // Catch: java.lang.Throwable -> L4d
            goto L6c
        L4d:
            r12 = move-exception
            goto L72
        L4f:
            java.lang.String r3 = "audio"
            boolean r12 = r12.startsWith(r3)     // Catch: java.lang.Throwable -> L4d
            if (r12 == 0) goto L5f
            com.snaptube.media.model.IMediaFile r12 = k(r2)     // Catch: java.lang.Throwable -> L4d
            r1.add(r12)     // Catch: java.lang.Throwable -> L4d
            goto L6c
        L5f:
            android.content.Context r12 = r10.c     // Catch: java.lang.Throwable -> L4d
            java.lang.String r3 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> L4d
            java.util.Collection r12 = p(r12, r3)     // Catch: java.lang.Throwable -> L4d
            r1.addAll(r12)     // Catch: java.lang.Throwable -> L4d
        L6c:
            if (r2 == 0) goto L88
        L6e:
            r2.close()
            goto L88
        L72:
            r12.printStackTrace()     // Catch: java.lang.Throwable -> Le6
            r1.clear()     // Catch: java.lang.Throwable -> Le6
            android.content.Context r12 = r10.c     // Catch: java.lang.Throwable -> Le6
            java.lang.String r0 = r0.getAbsolutePath()     // Catch: java.lang.Throwable -> Le6
            java.util.Collection r12 = p(r12, r0)     // Catch: java.lang.Throwable -> Le6
            r1.addAll(r12)     // Catch: java.lang.Throwable -> Le6
            if (r2 == 0) goto L88
            goto L6e
        L88:
            boolean r12 = r1.isEmpty()
            if (r12 == 0) goto L8f
            return
        L8f:
            boolean r12 = com.snaptube.util.ProductionEnv.isLoggable()
            java.lang.String r0 = "MediaLibrary"
            java.lang.String r2 = "MediaFileScanner"
            if (r12 == 0) goto Lbe
            java.util.Iterator r12 = r1.iterator()
        L9d:
            boolean r3 = r12.hasNext()
            if (r3 == 0) goto Lbe
            java.lang.Object r3 = r12.next()
            com.snaptube.media.model.IMediaFile r3 = (com.snaptube.media.model.IMediaFile) r3
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            java.lang.String r5 = "onScanCompleted add media file "
            r4.append(r5)
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            com.snaptube.util.ProductionEnv.d(r2, r0, r3)
            goto L9d
        Lbe:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>()
            java.lang.String r3 = "onScanCompleted: "
            r12.append(r3)
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            com.snaptube.util.ProductionEnv.d(r2, r0, r11)
            o.lc3 r11 = r10.d
            rx.c r11 = r11.o(r1)
            rx.d r12 = o.q18.b
            rx.c r11 = r11.x0(r12)
            o.qd5 r12 = o.ud5.a()
            r11.u0(r12)
            return
        Le6:
            r11 = move-exception
            if (r2 == 0) goto Lec
            r2.close()
        Lec:
            throw r11
        Led:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.snaptube.media.MediaFileScanner.onScanCompleted(java.lang.String, android.net.Uri):void");
    }

    public final void u(List list) {
        if (list != null && !list.isEmpty()) {
            ArrayList arrayList = new ArrayList(list.size());
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                f fVar = (f) it2.next();
                hm4 hm4Var = new hm4();
                hm4Var.m0(2);
                hm4Var.Y(fVar.a);
                hm4Var.s0(fVar.b);
                hm4Var.r0(MimeTypes.AUDIO_MPEG);
                hm4Var.d0(di2.E(fVar.a));
                hm4Var.B(new Date(fVar.c * 1000));
                arrayList.add(hm4Var);
            }
            this.d.o(arrayList).x0(q18.b).s0(new w3() { // from class: o.em4
                @Override // o.w3
                public final void call(Object obj) {
                    MediaFileScanner.this.x((Integer) obj);
                }
            }, new w3() { // from class: o.fm4
                @Override // o.w3
                public final void call(Object obj) {
                    MediaFileScanner.this.y((Throwable) obj);
                }
            });
            return;
        }
        G();
    }

    public final boolean v(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        File file = new File(str);
        while (true) {
            file = file.getParentFile();
            File file2 = new File(file, ".nomedia");
            if (file == null || (file2.exists() && !file2.isDirectory())) {
                break;
            }
        }
        if (file == null) {
            return false;
        }
        return true;
    }

    public final /* synthetic */ void x(Integer num) {
        G();
    }

    public final /* synthetic */ void y(Throwable th) {
        G();
    }

    public final /* synthetic */ void z(File file) {
        if (file != null && file.exists()) {
            try {
                MediaScannerConnection.scanFile(this.c, new String[]{file.getAbsolutePath()}, null, this);
            } catch (Exception e2) {
                ProductionEnv.throwExceptForDebugging("ScanFileException", e2);
            }
        }
    }
}
