package com.dayuwuxian.clean.photo.scan;

import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.work.ExistingWorkPolicy;
import androidx.work.b;
import androidx.work.c;
import androidx.work.e;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.PhotoGroupUtilsKt;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.a59;
import o.bu0;
import o.ca8;
import o.cr3;
import o.dd8;
import o.h31;
import o.mt;
import o.no5;
import o.qd1;
import o.qv6;
import o.rv6;
import o.vu0;
import o.wp5;
import o.wu0;
import o.xd0;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class ScreenShotsScanManager {
    public static final ScreenShotsScanManager a = new ScreenShotsScanManager();
    public static final PhotoInfoRepository b;
    public static final mt c;
    public static PhotoScanManager.a d;
    public static boolean e;
    public static final Set f;

    static {
        SCCleanDatabase.a aVar = SCCleanDatabase.a;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        b = new PhotoInfoRepository(aVar.b(appContext).k());
        c = new mt();
        e = true;
        f = new LinkedHashSet();
    }

    public final void d(Context context) {
        cr3.f(context, "context");
        if (!e) {
            return;
        }
        e = false;
        h31 a2 = new h31.a().a();
        cr3.e(a2, "Builder()\n      .build()");
        Pair[] pairArr = {ca8.a("from", "normal")};
        b.a aVar = new b.a();
        Pair pair = pairArr[0];
        aVar.b((String) pair.getFirst(), pair.getSecond());
        b a3 = aVar.a();
        cr3.e(a3, "dataBuilder.build()");
        e b2 = ((c.a) ((c.a) new c.a(ScreenShotsScanWorker.class).e(a2)).f(a3)).b();
        cr3.e(b2, "OneTimeWorkRequestBuilde…NORMAL))\n        .build()");
        a59.h(context).a("screen_shot_scan", ExistingWorkPolicy.KEEP, (c) b2).a();
    }

    public final boolean e(PhotoInfo photoInfo) {
        String[] list;
        Path path;
        boolean exists;
        DirectoryStream newDirectoryStream;
        Path absolutePath;
        if (f.isEmpty()) {
            try {
                if (Build.VERSION.SDK_INT >= 26) {
                    path = Paths.get(PhotoScanManager.a.j(), new String[0]);
                    exists = Files.exists(path, new LinkOption[0]);
                    if (exists) {
                        newDirectoryStream = Files.newDirectoryStream(path);
                        DirectoryStream<Object> a2 = qv6.a(newDirectoryStream);
                        cr3.e(a2, "it");
                        for (Object obj : a2) {
                            Path a3 = rv6.a(obj);
                            Set set = f;
                            absolutePath = a3.toAbsolutePath();
                            set.add(absolutePath.toString());
                        }
                        dd8 dd8Var = dd8.a;
                        bu0.a(newDirectoryStream, null);
                    }
                } else {
                    File file = new File(PhotoScanManager.a.j());
                    if (file.exists() && file.isDirectory() && (list = file.list()) != null) {
                        for (String str : list) {
                            Set set2 = f;
                            cr3.e(str, "it");
                            set2.add(str);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (CollectionsKt___CollectionsKt.P(f, photoInfo.getPhotoPath()) || wp5.a(photoInfo, false)) {
            return true;
        }
        return false;
    }

    public final List f() {
        List<PhotoInfo> k = b.k();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (PhotoInfo photoInfo : k) {
            if (e(photoInfo)) {
                arrayList2.add(photoInfo);
            } else {
                arrayList.add(photoInfo);
            }
        }
        PhotoInfoRepository.d(b, arrayList, null, 2, null);
        f.clear();
        return arrayList2;
    }

    public final PhotoScanManager.a g() {
        return d;
    }

    public final void h(List list, long j, String str) {
        PhotoScanManager.a aVar = d;
        if (aVar != null) {
            aVar.f(GarbageType.TYPE_SCREENSHOTS_JUNK);
        }
        List<PhotoInfo> f2 = f();
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (PhotoInfo photoInfo : f2) {
            linkedHashMap.put(photoInfo.getUri(), photoInfo);
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (!linkedHashMap.containsKey(((PhotoInfo) obj).getUri())) {
                arrayList.add(obj);
            }
        }
        PhotoGroupUtilsKt.f(arrayList, linkedHashMap);
        b.q(arrayList);
        List<PhotoInfo> r0 = CollectionsKt___CollectionsKt.r0(f2, arrayList);
        ArrayList arrayList2 = new ArrayList(wu0.t(r0, 10));
        for (PhotoInfo photoInfo2 : r0) {
            arrayList2.add(photoInfo2.convert2SizeInfo());
        }
        i(arrayList2, j, str);
    }

    public final void i(List list, long j, String str) {
        xd0.f(null, new ScreenShotsScanManager$onScreenShotScanFinish$1(list, j, str, null), 1, null);
    }

    public final void j() {
        d = null;
    }

    public final List k(Context context) {
        Long valueOf;
        String string;
        Long valueOf2;
        long j;
        Long valueOf3;
        if (!no5.c()) {
            return vu0.j();
        }
        ArrayList arrayList = new ArrayList();
        PhotoScanManager photoScanManager = PhotoScanManager.a;
        Set e2 = photoScanManager.e();
        try {
            Cursor query = context.getContentResolver().query(photoScanManager.h(), photoScanManager.l(), photoScanManager.m(), photoScanManager.n(), null);
            if (query != null) {
                if (query.moveToFirst()) {
                    int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                    int columnIndexOrThrow2 = query.getColumnIndexOrThrow("_data");
                    int columnIndexOrThrow3 = query.getColumnIndexOrThrow("_size");
                    int columnIndexOrThrow4 = query.getColumnIndexOrThrow("date_modified");
                    while (query.moveToNext()) {
                        if (query.isNull(columnIndexOrThrow)) {
                            valueOf = null;
                        } else {
                            valueOf = Long.valueOf(query.getLong(columnIndexOrThrow));
                        }
                        if (query.isNull(columnIndexOrThrow2)) {
                            string = null;
                        } else {
                            string = query.getString(columnIndexOrThrow2);
                        }
                        if (query.isNull(columnIndexOrThrow3)) {
                            valueOf2 = null;
                        } else {
                            valueOf2 = Long.valueOf(query.getLong(columnIndexOrThrow3));
                        }
                        long j2 = 0;
                        if (valueOf2 != null) {
                            j = valueOf2.longValue();
                        } else {
                            j = 0;
                        }
                        if (query.isNull(columnIndexOrThrow4)) {
                            valueOf3 = null;
                        } else {
                            valueOf3 = Long.valueOf(query.getLong(columnIndexOrThrow4));
                        }
                        if (valueOf3 != null) {
                            j2 = valueOf3.longValue();
                        }
                        long j3 = j2;
                        if (valueOf != null) {
                            PhotoScanManager photoScanManager2 = PhotoScanManager.a;
                            if (photoScanManager2.q(string)) {
                                int i = columnIndexOrThrow2;
                                Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, valueOf.longValue());
                                cr3.e(withAppendedId, "withAppendedId(\n        …                        )");
                                if (photoScanManager2.p(e2, string)) {
                                    String uri = withAppendedId.toString();
                                    cr3.e(uri, "contentUri.toString()");
                                    PhotoInfo d2 = photoScanManager2.d(uri, GarbageType.TYPE_SCREENSHOTS_JUNK, j3, string, j);
                                    d2.setPhotoUUID(qd1.a(j3 * 1000));
                                    d2.setGroupId(j3);
                                    arrayList.add(d2);
                                }
                                columnIndexOrThrow2 = i;
                            }
                        }
                    }
                }
                dd8 dd8Var = dd8.a;
                bu0.a(query, null);
            }
        } catch (Exception unused) {
        }
        return arrayList;
    }

    public final void l(PhotoScanManager.a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        d = aVar;
    }

    public final void m(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "from");
        e = false;
        long currentTimeMillis = System.currentTimeMillis();
        c.clear();
        PhotoScanManager.a.v("photo_scan_screenshot_start", str);
        h(k(context), System.currentTimeMillis() - currentTimeMillis, str);
    }
}
