package com.dayuwuxian.clean.photo.scan;

import android.content.ContentResolver;
import android.content.ContentUris;
import android.content.Context;
import android.database.Cursor;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import android.text.TextUtils;
import androidx.work.ExistingWorkPolicy;
import androidx.work.WorkInfo;
import androidx.work.b;
import androidx.work.c;
import androidx.work.e;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.dao.PhotoInfoRepository;
import com.dayuwuxian.clean.photo.dao.SCCleanDatabase;
import com.dayuwuxian.clean.photo.scan.PhotoScanManager;
import com.dywx.imagehash.ImageHash;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.wandoujia.base.config.GlobalConfig;
import java.io.File;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.d;
import kotlin.sequences.SequencesKt___SequencesKt;
import o.a59;
import o.bu0;
import o.ca8;
import o.cr3;
import o.d37;
import o.dd8;
import o.fx0;
import o.h31;
import o.hq5;
import o.i44;
import o.mt;
import o.no5;
import o.qv6;
import o.rv6;
import o.tb6;
import o.tu2;
import o.vu0;
import o.vu2;
import o.wp5;
import o.yd0;
import org.jetbrains.annotations.NotNull;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class SimilarPhotoScanManager {
    public static PhotoScanManager.a c;
    public static long d;
    public static int g;
    public static final PhotoInfoRepository h;
    public static final Set i;
    public static final Map j;
    public static final Map k;
    public static final Map l;
    public static final SimilarPhotoScanManager a = new SimilarPhotoScanManager();
    public static final mt b = new mt();
    public static boolean e = true;
    public static final int f = 100;

    /* loaded from: classes2.dex */
    public static final class a implements Comparator {
        @Override // java.util.Comparator
        public final int compare(Object obj, Object obj2) {
            return fx0.a(((PhotoInfo) obj2).getPhotoPath(), ((PhotoInfo) obj).getPhotoPath());
        }
    }

    static {
        SCCleanDatabase.a aVar = SCCleanDatabase.a;
        Context appContext = GlobalConfig.getAppContext();
        cr3.e(appContext, "getAppContext()");
        h = new PhotoInfoRepository(aVar.b(appContext).k());
        i = new LinkedHashSet();
        j = new LinkedHashMap();
        k = new LinkedHashMap();
        l = new LinkedHashMap();
    }

    public final void A(PhotoScanManager.a aVar) {
        cr3.f(aVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        c = aVar;
    }

    public final void B(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "from");
        d = 0L;
        e = false;
        PhotoScanManager photoScanManager = PhotoScanManager.a;
        photoScanManager.x(str);
        PhotoScanManager.a aVar = c;
        if (aVar != null) {
            aVar.b();
        }
        try {
            try {
                long currentTimeMillis = System.currentTimeMillis();
                Map z = z(context);
                b.clear();
                photoScanManager.v("photo_scan_similar_start", str);
                photoScanManager.v("photo_scan_duplicated_start", str);
                GarbageType garbageType = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
                List list = (List) z.get(garbageType.getStringValue());
                if (list == null) {
                    list = vu0.j();
                }
                Map h2 = h(context, list);
                long currentTimeMillis2 = System.currentTimeMillis() - currentTimeMillis;
                List list2 = (List) h2.get(GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.getStringValue());
                if (list2 == null) {
                    list2 = vu0.j();
                }
                u(list2, currentTimeMillis2, str);
                List list3 = (List) h2.get(garbageType.getStringValue());
                if (list3 == null) {
                    list3 = vu0.j();
                }
                v(list3, currentTimeMillis2, str);
            } catch (Exception e2) {
                e2.printStackTrace();
            }
            t(str);
        } catch (Throwable th) {
            t(str);
            throw th;
        }
    }

    public final void c(PhotoInfo photoInfo, PhotoInfo photoInfo2, Map map, List list) {
        boolean z;
        PhotoInfo photoInfo3 = (PhotoInfo) map.get(photoInfo.getUri());
        if (photoInfo.getGroupId() == 0) {
            photoInfo.setGroupId(photoInfo.getLastModified());
        }
        photoInfo2.setPhotoUUID(photoInfo.getPhotoUUID());
        photoInfo2.setGroupId(photoInfo.getGroupId());
        String str = photoInfo.getPhotoUUID() + photoInfo.getPhotoType().getStringValue();
        Map map2 = l;
        Boolean bool = (Boolean) map2.get(str);
        if (bool != null) {
            z = bool.booleanValue();
        } else {
            z = false;
        }
        if (!z) {
            photoInfo.setBest(true);
            map2.put(str, Boolean.TRUE);
        }
        if (photoInfo3 == null) {
            map.put(photoInfo.getUri(), photoInfo);
            list.add(photoInfo);
        }
        if (!cr3.a(photoInfo.getUri(), photoInfo2.getUri())) {
            map.put(photoInfo2.getUri(), photoInfo2);
            list.add(photoInfo2);
        }
    }

    public final void d(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "from");
        if (!e) {
            return;
        }
        hq5 hq5Var = (hq5) PhotoScanManager.a.k().get(str);
        if (hq5Var != null) {
            hq5Var.f(hq5.d.a());
        }
        i44 i2 = a59.h(context).i("photo_media_incremental_scan");
        cr3.e(i2, "getInstance(context)\n   …_media_incremental_scan\")");
        List<WorkInfo> list = (List) i2.get();
        if (list != null) {
            for (WorkInfo workInfo : list) {
                if (workInfo.a() == WorkInfo.State.ENQUEUED) {
                    return;
                }
            }
        }
        h31 a2 = new h31.a().a();
        cr3.e(a2, "Builder()\n            .build()");
        Pair[] pairArr = {ca8.a("from", str)};
        b.a aVar = new b.a();
        Pair pair = pairArr[0];
        aVar.b((String) pair.getFirst(), pair.getSecond());
        b a3 = aVar.a();
        cr3.e(a3, "dataBuilder.build()");
        e b2 = ((c.a) ((c.a) new c.a(PhotoMediaStoreScanWorker.class).e(a2)).f(a3)).b();
        cr3.e(b2, "OneTimeWorkRequestBuilde…\n                .build()");
        a59.h(context).a("photo_media_incremental_scan", ExistingWorkPolicy.KEEP, (c) b2).a();
    }

    public final void e(Context context, String str) {
        cr3.f(context, "context");
        cr3.f(str, "from");
        if (!e) {
            return;
        }
        e = false;
        hq5 hq5Var = (hq5) PhotoScanManager.a.k().get(str);
        if (hq5Var != null) {
            hq5Var.f(hq5.d.a());
        }
        h31 a2 = new h31.a().a();
        cr3.e(a2, "Builder()\n            .build()");
        Pair[] pairArr = {ca8.a("from", str)};
        b.a aVar = new b.a();
        Pair pair = pairArr[0];
        aVar.b((String) pair.getFirst(), pair.getSecond());
        b a3 = aVar.a();
        cr3.e(a3, "dataBuilder.build()");
        e b2 = ((c.a) ((c.a) new c.a(PhotoMediaStoreScanWorker.class).e(a2)).f(a3)).b();
        cr3.e(b2, "OneTimeWorkRequestBuilde…\n                .build()");
        a59.h(context).a("photo_media_scan", ExistingWorkPolicy.KEEP, (c) b2).a();
    }

    public final void f(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PhotoInfo photoInfo = (PhotoInfo) it2.next();
            String photoPath = photoInfo.getPhotoPath();
            if (photoPath != null) {
                try {
                    k.put(photoInfo.getUri(), ImageHash.a.c(photoPath));
                    photoInfo.setPhotoUUID(String.valueOf(System.currentTimeMillis()));
                } catch (Exception unused) {
                    new IllegalArgumentException("unsupported" + photoPath).printStackTrace();
                }
            }
        }
    }

    public final boolean g(PhotoInfo photoInfo) {
        String[] list;
        Path path;
        boolean exists;
        DirectoryStream newDirectoryStream;
        Path absolutePath;
        if (i.isEmpty()) {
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
                            Set set = i;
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
                            Set set2 = i;
                            cr3.e(str, "it");
                            set2.add(str);
                        }
                    }
                }
            } catch (Exception e2) {
                e2.printStackTrace();
            }
        }
        if (CollectionsKt___CollectionsKt.P(i, photoInfo.getPhotoPath()) || wp5.a(photoInfo, false)) {
            return true;
        }
        return false;
    }

    public final Map h(Context context, List list) {
        List<PhotoInfo> m = m();
        if (!ImageHash.a.e()) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            for (Object obj : m) {
                GarbageType photoType = ((PhotoInfo) obj).getPhotoType();
                Object obj2 = linkedHashMap2.get(photoType);
                if (obj2 == null) {
                    obj2 = new ArrayList();
                    linkedHashMap2.put(photoType, obj2);
                }
                ((List) obj2).add(obj);
            }
            for (Map.Entry entry : linkedHashMap2.entrySet()) {
                linkedHashMap.put(((GarbageType) entry.getKey()).getStringValue(), entry.getValue());
            }
            return linkedHashMap;
        }
        List q = q(m, list, false);
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        for (PhotoInfo photoInfo : m) {
            linkedHashMap3.put(photoInfo.getUri(), photoInfo);
        }
        ArrayList arrayList = new ArrayList();
        LinkedHashMap linkedHashMap4 = new LinkedHashMap();
        for (Object obj3 : q) {
            Integer valueOf = Integer.valueOf(((PhotoInfo) obj3).getWindowID());
            Object obj4 = linkedHashMap4.get(valueOf);
            if (obj4 == null) {
                obj4 = new ArrayList();
                linkedHashMap4.put(valueOf, obj4);
            }
            ((List) obj4).add(obj3);
        }
        for (Map.Entry entry2 : linkedHashMap4.entrySet()) {
            List list2 = (List) entry2.getValue();
            f(list2);
            arrayList.addAll(i(list2, linkedHashMap3));
            j();
        }
        ArrayList arrayList2 = new ArrayList();
        arrayList2.addAll(m);
        arrayList2.addAll(arrayList);
        LinkedHashMap linkedHashMap5 = new LinkedHashMap();
        LinkedHashMap linkedHashMap6 = new LinkedHashMap();
        for (Object obj5 : arrayList2) {
            GarbageType photoType2 = ((PhotoInfo) obj5).getPhotoType();
            Object obj6 = linkedHashMap6.get(photoType2);
            if (obj6 == null) {
                obj6 = new ArrayList();
                linkedHashMap6.put(photoType2, obj6);
            }
            ((List) obj6).add(obj5);
        }
        for (Map.Entry entry3 : linkedHashMap6.entrySet()) {
            linkedHashMap5.put(((GarbageType) entry3.getKey()).getStringValue(), entry3.getValue());
        }
        return linkedHashMap5;
    }

    public final List i(List list, Map map) {
        List w = w(list, map);
        y(w, list);
        return w;
    }

    public final void j() {
        l.clear();
        j.clear();
        k.clear();
    }

    public final List k(List list, List list2) {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = list.iterator();
        int i2 = -1;
        while (it2.hasNext()) {
            PhotoInfo photoInfo = (PhotoInfo) it2.next();
            linkedHashMap.put(photoInfo.getUri(), photoInfo);
            i2 = tb6.c(i2, photoInfo.getWindowID());
        }
        g = i2 + 1;
        Set e2 = PhotoScanManager.a.e();
        ArrayList arrayList = new ArrayList();
        for (Object obj : list2) {
            PhotoInfo photoInfo2 = (PhotoInfo) obj;
            if (!linkedHashMap.containsKey(photoInfo2.getUri()) && a.s(e2, photoInfo2)) {
                arrayList.add(obj);
            }
        }
        return arrayList;
    }

    public final Pair l(PhotoInfo photoInfo, List list) {
        int size = list.size();
        Pair pair = null;
        for (int i2 = 0; i2 < size; i2++) {
            PhotoInfo photoInfo2 = (PhotoInfo) list.get(i2);
            ImageHash imageHash = ImageHash.a;
            Map map = k;
            double b2 = imageHash.b((int[]) map.get(photoInfo.getUri()), (int[]) map.get(photoInfo2.getUri()));
            if (b2 >= 0.9d) {
                if (pair != null) {
                    if (b2 > ((Number) pair.getSecond()).doubleValue()) {
                        pair = new Pair(photoInfo2, Double.valueOf(b2));
                    }
                } else {
                    pair = new Pair(photoInfo2, Double.valueOf(b2));
                }
            }
        }
        return pair;
    }

    public final List m() {
        List<PhotoInfo> i2 = h.i();
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        for (PhotoInfo photoInfo : i2) {
            if (g(photoInfo)) {
                arrayList2.add(photoInfo);
            } else {
                arrayList.add(photoInfo);
            }
        }
        PhotoInfoRepository.d(h, arrayList, null, 2, null);
        i.clear();
        return arrayList2;
    }

    public final boolean n() {
        return e;
    }

    public final PhotoScanManager.a o() {
        return c;
    }

    public final long p() {
        return d;
    }

    public final List q(List list, List list2, boolean z) {
        List<PhotoInfo> k2;
        if (z) {
            k2 = k(list, CollectionsKt___CollectionsKt.z0(list2, new a()));
        } else {
            k2 = k(list, list2);
        }
        for (PhotoInfo photoInfo : k2) {
            photoInfo.updatePhotoPathPriority();
        }
        List y0 = CollectionsKt___CollectionsKt.y0(k2);
        int i2 = 0;
        for (Object obj : y0) {
            int i3 = i2 + 1;
            if (i2 < 0) {
                vu0.s();
            }
            PhotoInfo photoInfo2 = (PhotoInfo) obj;
            if (i2 != 0 && i2 % f == 0) {
                g++;
            }
            photoInfo2.setWindowID(g);
            i2 = i3;
        }
        return y0;
    }

    public final void r(List list) {
        ArrayList arrayList = new ArrayList();
        int size = list.size();
        for (int i2 = 0; i2 < size; i2++) {
            PhotoInfo photoInfo = (PhotoInfo) list.get(i2);
            Pair l2 = l(photoInfo, arrayList);
            if (l2 != null) {
                photoInfo.setMatchPhoto((PhotoInfo) l2.getFirst());
                photoInfo.setDistance(((Number) l2.getSecond()).doubleValue());
            }
            arrayList.add(photoInfo);
        }
    }

    public final boolean s(Set set, PhotoInfo photoInfo) {
        PhotoScanManager photoScanManager = PhotoScanManager.a;
        if (photoScanManager.q(photoInfo.getPhotoPath()) && !photoScanManager.p(set, photoInfo.getPhotoPath())) {
            return true;
        }
        return false;
    }

    public final void t(String str) {
        PhotoScanManager photoScanManager = PhotoScanManager.a;
        photoScanManager.w(str, b);
        PhotoScanManager.a aVar = c;
        if (aVar != null) {
            aVar.a();
        }
        e = true;
        photoScanManager.f();
    }

    public final void u(List list, long j2, String str) {
        yd0.b(null, new SimilarPhotoScanManager$onSameScanFinish$1(list, j2, str, null), 1, null);
    }

    public final void v(List list, long j2, String str) {
        yd0.b(null, new SimilarPhotoScanManager$onSimilarScanFinish$1(list, j2, str, null), 1, null);
    }

    public final List w(List list, Map map) {
        int i2;
        String photoUUID;
        long groupId;
        String photoUUID2;
        long groupId2;
        String str;
        String photoUUID3;
        long groupId3;
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (k.get(((PhotoInfo) obj).getUri()) != null) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            return vu0.j();
        }
        r(arrayList);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ArrayList arrayList2 = new ArrayList();
        final LinkedHashSet linkedHashSet = new LinkedHashSet();
        ArrayList arrayList3 = new ArrayList();
        for (PhotoInfo photoInfo : SequencesKt___SequencesKt.m(CollectionsKt___CollectionsKt.N(arrayList), new vu2() { // from class: com.dayuwuxian.clean.photo.scan.SimilarPhotoScanManager$realClassify$1
            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull PhotoInfo photoInfo2) {
                cr3.f(photoInfo2, "it");
                return Boolean.valueOf(photoInfo2.getDistance() >= 0.9d);
            }
        })) {
            if (photoInfo.getDistance() >= 1.0d) {
                linkedHashSet.add(photoInfo.getUri());
                PhotoInfo matchPhoto = photoInfo.getMatchPhoto();
                if (matchPhoto != null) {
                    linkedHashSet.add(matchPhoto.getUri());
                    GarbageType garbageType = GarbageType.TYPE_DUPLICATE_PHOTO_JUNK;
                    PhotoInfo copyValue = matchPhoto.copyValue(garbageType);
                    PhotoInfo photoInfo2 = (PhotoInfo) linkedHashMap.get(copyValue.getUri());
                    if (photoInfo2 == null || (photoUUID3 = photoInfo2.getPhotoUUID()) == null) {
                        photoUUID3 = copyValue.getPhotoUUID();
                    }
                    copyValue.setPhotoUUID(photoUUID3);
                    PhotoInfo photoInfo3 = (PhotoInfo) linkedHashMap.get(copyValue.getUri());
                    if (photoInfo3 != null) {
                        groupId3 = photoInfo3.getGroupId();
                    } else {
                        groupId3 = copyValue.getGroupId();
                    }
                    copyValue.setGroupId(groupId3);
                    a.c(copyValue, photoInfo.copyValue(garbageType), linkedHashMap, arrayList2);
                }
                PhotoScanManager.a.r(arrayList2, map, false, new tu2() { // from class: com.dayuwuxian.clean.photo.scan.SimilarPhotoScanManager$realClassify$2$2
                    @Override // o.tu2
                    public /* bridge */ /* synthetic */ Object invoke() {
                        m20invoke();
                        return dd8.a;
                    }

                    /* renamed from: invoke  reason: collision with other method in class */
                    public final void m20invoke() {
                        PhotoScanManager.a aVar;
                        aVar = SimilarPhotoScanManager.c;
                        if (aVar != null) {
                            aVar.f(GarbageType.TYPE_DUPLICATE_PHOTO_JUNK);
                        }
                    }
                });
            } else {
                arrayList3.add(photoInfo);
            }
        }
        d37 m = SequencesKt___SequencesKt.m(CollectionsKt___CollectionsKt.N(arrayList3), new vu2() { // from class: com.dayuwuxian.clean.photo.scan.SimilarPhotoScanManager$realClassify$3
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull PhotoInfo photoInfo4) {
                cr3.f(photoInfo4, "it");
                return Boolean.valueOf(!linkedHashSet.contains(photoInfo4.getUri()));
            }
        });
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        for (Object obj2 : m) {
            PhotoInfo matchPhoto2 = ((PhotoInfo) obj2).getMatchPhoto();
            if (matchPhoto2 != null) {
                str = matchPhoto2.getPhotoUUID();
            } else {
                str = null;
            }
            Object obj3 = linkedHashMap2.get(str);
            if (obj3 == null) {
                obj3 = new ArrayList();
                linkedHashMap2.put(str, obj3);
            }
            ((List) obj3).add(obj2);
        }
        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
        Iterator it2 = linkedHashMap2.entrySet().iterator();
        while (true) {
            i2 = 1;
            if (!it2.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it2.next();
            if (true ^ TextUtils.isEmpty((CharSequence) entry.getKey())) {
                linkedHashMap3.put(entry.getKey(), entry.getValue());
            }
        }
        for (Map.Entry entry2 : linkedHashMap3.entrySet()) {
            if (((List) entry2.getValue()).size() == i2) {
                for (PhotoInfo photoInfo4 : (Iterable) entry2.getValue()) {
                    PhotoInfo matchPhoto3 = photoInfo4.getMatchPhoto();
                    if (matchPhoto3 != null && !linkedHashSet.contains(matchPhoto3.getUri())) {
                        GarbageType garbageType2 = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
                        PhotoInfo copyValue2 = matchPhoto3.copyValue(garbageType2);
                        PhotoInfo photoInfo5 = (PhotoInfo) linkedHashMap.get(copyValue2.getUri());
                        if (photoInfo5 == null || (photoUUID2 = photoInfo5.getPhotoUUID()) == null) {
                            photoUUID2 = copyValue2.getPhotoUUID();
                        }
                        copyValue2.setPhotoUUID(photoUUID2);
                        PhotoInfo photoInfo6 = (PhotoInfo) linkedHashMap.get(copyValue2.getUri());
                        if (photoInfo6 != null) {
                            groupId2 = photoInfo6.getGroupId();
                        } else {
                            groupId2 = copyValue2.getGroupId();
                        }
                        copyValue2.setGroupId(groupId2);
                        a.c(copyValue2, photoInfo4.copyValue(garbageType2), linkedHashMap, arrayList2);
                        PhotoScanManager.a.r(arrayList2, map, false, new tu2() { // from class: com.dayuwuxian.clean.photo.scan.SimilarPhotoScanManager$realClassify$6$1$1$1
                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m21invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m21invoke() {
                                PhotoScanManager.a aVar;
                                aVar = SimilarPhotoScanManager.c;
                                if (aVar != null) {
                                    aVar.f(GarbageType.TYPE_SIMILAR_PHOTO_JUNK);
                                }
                            }
                        });
                    }
                }
            } else {
                for (PhotoInfo photoInfo7 : (Iterable) entry2.getValue()) {
                    PhotoInfo matchPhoto4 = photoInfo7.getMatchPhoto();
                    if (matchPhoto4 != null) {
                        PhotoInfo photoInfo8 = (PhotoInfo) linkedHashMap.get(matchPhoto4.getUri());
                        if (photoInfo8 == null || (photoUUID = photoInfo8.getPhotoUUID()) == null) {
                            photoUUID = matchPhoto4.getPhotoUUID();
                        }
                        PhotoInfo photoInfo9 = (PhotoInfo) linkedHashMap.get(matchPhoto4.getUri());
                        if (photoInfo9 != null) {
                            groupId = photoInfo9.getGroupId();
                        } else {
                            groupId = matchPhoto4.getGroupId();
                        }
                        GarbageType garbageType3 = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
                        PhotoInfo copyValue3 = photoInfo7.copyValue(garbageType3);
                        copyValue3.setPhotoUUID(photoUUID);
                        copyValue3.setGroupId(groupId);
                        if (!linkedHashSet.contains(matchPhoto4.getUri())) {
                            copyValue3 = matchPhoto4.copyValue(garbageType3);
                            copyValue3.setPhotoUUID(photoUUID);
                            copyValue3.setGroupId(groupId);
                        }
                        a.c(copyValue3, photoInfo7.copyValue(garbageType3), linkedHashMap, arrayList2);
                        PhotoScanManager.a.r(arrayList2, map, false, new tu2() { // from class: com.dayuwuxian.clean.photo.scan.SimilarPhotoScanManager$realClassify$6$2$1$2
                            @Override // o.tu2
                            public /* bridge */ /* synthetic */ Object invoke() {
                                m22invoke();
                                return dd8.a;
                            }

                            /* renamed from: invoke  reason: collision with other method in class */
                            public final void m22invoke() {
                                PhotoScanManager.a aVar;
                                aVar = SimilarPhotoScanManager.c;
                                if (aVar != null) {
                                    aVar.f(GarbageType.TYPE_SIMILAR_PHOTO_JUNK);
                                }
                            }
                        });
                    }
                }
            }
            i2 = 1;
        }
        PhotoScanManager.a.r(arrayList2, map, true, new tu2() { // from class: com.dayuwuxian.clean.photo.scan.SimilarPhotoScanManager$realClassify$7
            @Override // o.tu2
            public /* bridge */ /* synthetic */ Object invoke() {
                m23invoke();
                return dd8.a;
            }

            /* renamed from: invoke  reason: collision with other method in class */
            public final void m23invoke() {
                PhotoScanManager.a aVar;
                aVar = SimilarPhotoScanManager.c;
                if (aVar != null) {
                    aVar.f(GarbageType.TYPE_PHOTO);
                }
            }
        });
        ArrayList arrayList4 = new ArrayList(linkedHashMap.size());
        for (Map.Entry entry3 : linkedHashMap.entrySet()) {
            arrayList4.add((PhotoInfo) entry3.getValue());
        }
        return arrayList4;
    }

    public final void x() {
        c = null;
    }

    public final void y(List list, List list2) {
        PhotoInfo copyValue;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PhotoInfo photoInfo = (PhotoInfo) it2.next();
            linkedHashMap.put(photoInfo.getUri(), photoInfo);
        }
        ArrayList arrayList = new ArrayList();
        Iterator it3 = list2.iterator();
        while (it3.hasNext()) {
            PhotoInfo photoInfo2 = (PhotoInfo) it3.next();
            if (linkedHashMap.containsKey(photoInfo2.getUri())) {
                copyValue = null;
            } else {
                copyValue = photoInfo2.copyValue(GarbageType.TYPE_PHOTO);
            }
            if (copyValue != null) {
                arrayList.add(copyValue);
            }
        }
        h.q(arrayList);
    }

    public final Map z(Context context) {
        Throwable th;
        Long valueOf;
        String string;
        Long valueOf2;
        long j2;
        Long valueOf3;
        long j3;
        if (!no5.c()) {
            return new LinkedHashMap();
        }
        ArrayList arrayList = new ArrayList();
        long j4 = 0;
        try {
            ContentResolver contentResolver = context.getContentResolver();
            PhotoScanManager photoScanManager = PhotoScanManager.a;
            Cursor query = contentResolver.query(photoScanManager.h(), photoScanManager.l(), photoScanManager.m(), photoScanManager.n(), null);
            if (query != null) {
                try {
                    if (query.moveToFirst()) {
                        int columnIndexOrThrow = query.getColumnIndexOrThrow("_id");
                        int columnIndexOrThrow2 = query.getColumnIndexOrThrow("_data");
                        int columnIndexOrThrow3 = query.getColumnIndexOrThrow("_size");
                        int columnIndexOrThrow4 = query.getColumnIndexOrThrow("date_modified");
                        long j5 = 0;
                        while (query.moveToNext()) {
                            try {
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
                                if (valueOf2 != null) {
                                    j2 = valueOf2.longValue();
                                } else {
                                    j2 = 0;
                                }
                                if (query.isNull(columnIndexOrThrow4)) {
                                    valueOf3 = null;
                                } else {
                                    valueOf3 = Long.valueOf(query.getLong(columnIndexOrThrow4));
                                }
                                if (valueOf3 != null) {
                                    j3 = valueOf3.longValue();
                                } else {
                                    j3 = 0;
                                }
                                if (valueOf != null) {
                                    Uri withAppendedId = ContentUris.withAppendedId(MediaStore.Images.Media.EXTERNAL_CONTENT_URI, valueOf.longValue());
                                    cr3.e(withAppendedId, "withAppendedId(\n        …                        )");
                                    j5++;
                                    PhotoScanManager photoScanManager2 = PhotoScanManager.a;
                                    String uri = withAppendedId.toString();
                                    cr3.e(uri, "contentUri.toString()");
                                    arrayList.add(photoScanManager2.d(uri, GarbageType.TYPE_SIMILAR_PHOTO_JUNK, j3, string, j2));
                                }
                            } catch (Throwable th2) {
                                th = th2;
                                throw th;
                            }
                        }
                        j4 = j5;
                    }
                    dd8 dd8Var = dd8.a;
                    bu0.a(query, null);
                } catch (Throwable th3) {
                    th = th3;
                }
            }
        } catch (Exception unused) {
        }
        d = j4;
        return d.k(ca8.a(GarbageType.TYPE_SIMILAR_PHOTO_JUNK.getStringValue(), arrayList));
    }
}
