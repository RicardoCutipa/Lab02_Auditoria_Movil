package com.dayuwuxian.clean.photo.scan;

import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.os.Environment;
import android.provider.MediaStore;
import android.text.TextUtils;
import com.dayuwuxian.clean.CleanModule;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.dayuwuxian.clean.photo.PhotoGroupUtilsKt;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.text.StringsKt__StringsKt;
import o.cr3;
import o.hq5;
import o.mt;
import o.nf3;
import o.rs;
import o.t68;
import o.tu2;
import o.wq7;
import o.xd0;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class PhotoScanManager {
    public static final PhotoScanManager a = new PhotoScanManager();
    public static final String b;
    public static final hq5 c;
    public static final hq5 d;
    public static final mt e;
    public static boolean f;
    public static final String g;
    public static final Uri h;
    public static final String[] i;
    public static final String j;
    public static final String[] k;
    public static final PhotoInfoRepository l;

    /* loaded from: classes2.dex */
    public interface a {
        void a();

        void b();

        void c(List list);

        void d(List list);

        void e(List list);

        void f(GarbageType garbageType);
    }

    /* loaded from: classes2.dex */
    public interface b extends a {

        /* loaded from: classes2.dex */
        public static final class a {
            public static void a(b bVar, List list) {
                cr3.f(list, "photoInfos");
            }

            public static void b(b bVar, List list) {
                cr3.f(list, "photoInfos");
            }

            public static void c(b bVar, List list) {
                cr3.f(list, "photoInfos");
            }

            public static void d(b bVar) {
            }

            public static void e(b bVar, GarbageType garbageType) {
                cr3.f(garbageType, "type");
            }
        }
    }

    static {
        Uri contentUri;
        String path = Environment.getExternalStorageDirectory().getPath();
        String str = File.separator;
        b = path + str + Environment.DIRECTORY_DCIM + str + "Camera";
        hq5 hq5Var = new hq5("content_observer", -1L, 0);
        c = hq5Var;
        hq5 hq5Var2 = new hq5("normal", -1L, 0);
        d = hq5Var2;
        mt mtVar = new mt();
        e = mtVar;
        mtVar.put("normal", hq5Var2);
        mtVar.put("content_observer", hq5Var);
        g = str + ".secret";
        if (Build.VERSION.SDK_INT >= 29) {
            contentUri = MediaStore.Files.getContentUri("external");
        } else {
            contentUri = MediaStore.Files.getContentUri("external");
        }
        h = contentUri;
        i = new String[]{"_id", "_size", "_data", "date_modified"};
        j = "media_type = ?";
        k = new String[]{"1"};
        SCCleanDatabase.a aVar = SCCleanDatabase.a;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        l = new PhotoInfoRepository(aVar.b(appContext).k());
    }

    public static /* synthetic */ void u(PhotoScanManager photoScanManager, String str, long j2, String str2, Pair pair, String str3, boolean z, int i2, Object obj) {
        boolean z2;
        if ((i2 & 32) != 0) {
            z2 = false;
        } else {
            z2 = z;
        }
        photoScanManager.t(str, j2, str2, pair, str3, z2);
    }

    public final void a(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "from");
        SimilarPhotoScanManager.a.d(context, str);
    }

    public final boolean b(Context context) {
        cr3.f(context, "context");
        SimilarPhotoScanManager.a.e(context, "normal");
        return true;
    }

    public final void c(Context context) {
        cr3.f(context, "context");
        ScreenShotsScanManager.a.d(context);
    }

    public final PhotoInfo d(String str, GarbageType garbageType, long j2, String str2, long j3) {
        cr3.f(str, "uri");
        cr3.f(garbageType, "type");
        PhotoInfo photoInfo = new PhotoInfo(str, garbageType);
        photoInfo.setLastModified(j2);
        photoInfo.setPhotoPath(str2);
        photoInfo.setPhotoSize(j3);
        return photoInfo;
    }

    public final Set e() {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        File file = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES), "Screenshots");
        if (file.exists() && file.isDirectory()) {
            String absolutePath = file.getAbsolutePath();
            cr3.e(absolutePath, "screenShotDir.absolutePath");
            linkedHashSet.add(absolutePath);
        }
        File file2 = new File(Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_DCIM), "Screenshots");
        if (file2.exists() && file2.isDirectory()) {
            String absolutePath2 = file2.getAbsolutePath();
            cr3.e(absolutePath2, "screenShotDir.absolutePath");
            linkedHashSet.add(absolutePath2);
        }
        return linkedHashSet;
    }

    public final void f() {
    }

    public final void g() {
        if (!PhotoMediaStoreScanWorker.g.a()) {
            CleanModule.SCAN_PHOTO.saveLastBackgroundScanTime();
        }
    }

    public final Uri h() {
        return h;
    }

    public final String i() {
        if (f) {
            return "read_cache";
        }
        return "overall_scan";
    }

    public final String j() {
        return b;
    }

    public final mt k() {
        return e;
    }

    public final String[] l() {
        return i;
    }

    public final String m() {
        return j;
    }

    public final String[] n() {
        return k;
    }

    public final boolean o() {
        return SimilarPhotoScanManager.a.n();
    }

    public final boolean p(Set set, String str) {
        Object obj;
        cr3.f(set, "prefix");
        if (set.isEmpty() || TextUtils.isEmpty(str)) {
            return false;
        }
        Iterator it2 = set.iterator();
        while (true) {
            obj = null;
            if (!it2.hasNext()) {
                break;
            }
            Object next = it2.next();
            String str2 = (String) next;
            if (str != null && wq7.M(str, str2, false, 2, null)) {
                obj = next;
                break;
            }
        }
        if (((String) obj) == null) {
            return false;
        }
        return true;
    }

    public final boolean q(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        if (str != null && StringsKt__StringsKt.R(str, g, false, 2, null)) {
            return false;
        }
        File file = new File(str);
        if (file.length() <= 0 || !file.exists()) {
            return false;
        }
        return true;
    }

    public final synchronized void r(List list, Map map, boolean z, tu2 tu2Var) {
        cr3.f(list, "list");
        cr3.f(map, "existsHash");
        cr3.f(tu2Var, "finishCallback");
        if (list.size() > 32 || z) {
            ArrayList arrayList = new ArrayList();
            arrayList.addAll(list);
            PhotoGroupUtilsKt.f(arrayList, map);
            l.q(arrayList);
            list.clear();
            tu2Var.invoke();
        }
    }

    public final void s(a aVar) {
        SimilarPhotoScanManager similarPhotoScanManager = SimilarPhotoScanManager.a;
        if (cr3.a(similarPhotoScanManager.o(), aVar)) {
            similarPhotoScanManager.x();
        }
        ScreenShotsScanManager screenShotsScanManager = ScreenShotsScanManager.a;
        if (cr3.a(screenShotsScanManager.g(), aVar)) {
            screenShotsScanManager.j();
        }
    }

    public final void t(String str, long j2, String str2, Pair pair, String str3, boolean z) {
        String str4;
        cr3.f(str, "action");
        cr3.f(str2, "type");
        cr3.f(pair, "scanInfo");
        cr3.f(str3, "from");
        nf3 property = ReportPropertyBuilder.e().setEventName("Clean").setAction(str).setProperty(IntentUtil.DURATION, Long.valueOf(j2)).setProperty("image_file_size", Float.valueOf(rs.a(((Number) pair.getFirst()).longValue()))).setProperty("image_task_amount", pair.getSecond()).setProperty("from", str3).setProperty("scan_type", str2);
        if (z) {
            str4 = "cache";
        } else {
            str4 = "no_cache";
        }
        property.setProperty("type", str4).reportEvent();
    }

    public final void v(String str, String str2) {
        cr3.f(str, "action");
        cr3.f(str2, "from");
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str).setProperty("from", str2).reportEvent();
    }

    public final synchronized void w(String str, mt mtVar) {
        try {
            cr3.f(str, "from");
            cr3.f(mtVar, "scanTrackInfoMap");
            hq5 hq5Var = (hq5) e.get(str);
            if (hq5Var != null && hq5Var.d() == hq5.d.b()) {
                long currentTimeMillis = System.currentTimeMillis() - hq5Var.c();
                String i2 = a.i();
                long j2 = 0;
                int i3 = 0;
                for (Map.Entry entry : mtVar.entrySet()) {
                    Pair a2 = ((t68) entry.getValue()).a();
                    j2 += ((Number) a2.getFirst()).longValue();
                    i3 += ((Number) a2.getSecond()).intValue();
                }
                xd0.f(null, new PhotoScanManager$reportTotalScanEnd$1$1(currentTimeMillis, i2, new Pair(Long.valueOf(j2), Integer.valueOf(i3)), str, null), 1, null);
                hq5Var.f(hq5.d.a());
            }
        } catch (Throwable th) {
            throw th;
        }
    }

    public final synchronized void x(String str) {
        cr3.f(str, "from");
        hq5 hq5Var = (hq5) e.get(str);
        if (hq5Var != null) {
            int d2 = hq5Var.d();
            hq5.a aVar = hq5.d;
            if (d2 == aVar.a()) {
                a.v("photo_scan_start", str);
                hq5Var.f(aVar.b());
                hq5Var.e(System.currentTimeMillis());
            }
        }
    }

    public final void y(a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        SimilarPhotoScanManager.a.A(aVar);
        ScreenShotsScanManager.a.l(aVar);
    }

    public final void z(mt mtVar, List list) {
        cr3.f(mtVar, "scanTrackInfoMap");
        cr3.f(list, DbParams.KEY_CHANNEL_RESULT);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) it2.next();
            if (((t68) mtVar.get(photoSizeInfo.getPhotoType())) == null) {
                mtVar.put(photoSizeInfo.getPhotoType(), new t68(photoSizeInfo.getPhotoType()));
            }
            t68 t68Var = (t68) mtVar.get(photoSizeInfo.getPhotoType());
            if (t68Var != null) {
                t68Var.c(photoSizeInfo.getPhotoSize());
            }
        }
    }
}
