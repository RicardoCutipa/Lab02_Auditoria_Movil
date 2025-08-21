package o;

import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.dayuwuxian.clean.photo.PhotoGroupUtilsKt;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Pair;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class iy2 {
    public static final iy2 a = new iy2();
    public static final CopyOnWriteArrayList b = new CopyOnWriteArrayList();
    public static final CopyOnWriteArrayList c = new CopyOnWriteArrayList();
    public static final CopyOnWriteArrayList d = new CopyOnWriteArrayList();
    public static Map e = new LinkedHashMap();
    public static Map f = new LinkedHashMap();
    public static boolean g;
    public static boolean h;
    public static boolean i;
    public static boolean j;
    public static boolean k;

    /* loaded from: classes2.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GarbageType.values().length];
            try {
                iArr[GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GarbageType.TYPE_SIMILAR_PHOTO_JUNK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GarbageType.TYPE_SCREENSHOTS_JUNK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public final void a(List list) {
        cr3.f(list, "photoInfos");
        ArrayList arrayList = new ArrayList();
        new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) it2.next();
            if (photoSizeInfo.canShowInHome() && photoSizeInfo.getPhotoType() == GarbageType.TYPE_DUPLICATE_PHOTO_JUNK && photoSizeInfo.isNormal()) {
                arrayList.add(photoSizeInfo);
            }
        }
        GarbageType garbageType = GarbageType.TYPE_DUPLICATE_PHOTO_JUNK;
        Pair d2 = PhotoGroupUtilsKt.d(arrayList, garbageType);
        e.put(garbageType, d2.getFirst());
        n(garbageType, (List) d2.getSecond());
    }

    public final void b(List list) {
        cr3.f(list, "photoInfos");
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        ArrayList arrayList3 = new ArrayList();
        Iterator it2 = list.iterator();
        boolean z = false;
        while (it2.hasNext()) {
            PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) it2.next();
            z = (photoSizeInfo.isKeep() || photoSizeInfo.isAutoKeep()) ? true : true;
            if (photoSizeInfo.canShowInHome()) {
                int i2 = a.a[photoSizeInfo.getPhotoType().ordinal()];
                if (i2 != 1) {
                    if (i2 != 2) {
                        if (i2 == 3 && photoSizeInfo.isNormal()) {
                            arrayList3.add(photoSizeInfo);
                        }
                    } else if (photoSizeInfo.isNormal()) {
                        arrayList2.add(photoSizeInfo);
                    }
                } else if (photoSizeInfo.isNormal()) {
                    arrayList.add(photoSizeInfo);
                }
            }
        }
        GarbageType garbageType = GarbageType.TYPE_SCREENSHOTS_JUNK;
        Pair d2 = PhotoGroupUtilsKt.d(arrayList3, garbageType);
        e.put(garbageType, d2.getFirst());
        n(garbageType, (List) d2.getSecond());
        k = z;
        GarbageType garbageType2 = GarbageType.TYPE_DUPLICATE_PHOTO_JUNK;
        Pair d3 = PhotoGroupUtilsKt.d(arrayList, garbageType2);
        GarbageType garbageType3 = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
        Pair d4 = PhotoGroupUtilsKt.d(arrayList2, garbageType3);
        e.put(garbageType2, d3.getFirst());
        e.put(garbageType3, d4.getFirst());
        n(garbageType2, (List) d3.getSecond());
        n(garbageType3, (List) d4.getSecond());
    }

    public final void c(List list) {
        cr3.f(list, "photoInfos");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) it2.next();
            if (photoSizeInfo.canShowInHome() && photoSizeInfo.getPhotoType() == GarbageType.TYPE_SCREENSHOTS_JUNK && photoSizeInfo.isNormal()) {
                arrayList.add(photoSizeInfo);
            }
        }
        GarbageType garbageType = GarbageType.TYPE_SCREENSHOTS_JUNK;
        Pair d2 = PhotoGroupUtilsKt.d(arrayList, garbageType);
        e.put(garbageType, d2.getFirst());
        n(garbageType, (List) d2.getSecond());
    }

    public final void d(List list) {
        cr3.f(list, "photoInfos");
        ArrayList arrayList = new ArrayList();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            PhotoSizeInfo photoSizeInfo = (PhotoSizeInfo) it2.next();
            if (photoSizeInfo.canShowInHome() && photoSizeInfo.getPhotoType() == GarbageType.TYPE_SIMILAR_PHOTO_JUNK && photoSizeInfo.isNormal()) {
                arrayList.add(photoSizeInfo);
            }
        }
        GarbageType garbageType = GarbageType.TYPE_SIMILAR_PHOTO_JUNK;
        Pair d2 = PhotoGroupUtilsKt.d(arrayList, garbageType);
        e.put(garbageType, d2.getFirst());
        n(garbageType, (List) d2.getSecond());
    }

    public final Pair e(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        t68 t68Var = (t68) f.get(garbageType);
        if (t68Var != null) {
            return new Pair(t68Var.a().getSecond(), t68Var.a().getFirst());
        }
        return new Pair(0, 0L);
    }

    public final List f(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        int i2 = a.a[garbageType.ordinal()];
        if (i2 != 1) {
            if (i2 != 3) {
                return c;
            }
            return d;
        }
        return b;
    }

    public final boolean g() {
        return h;
    }

    public final boolean h() {
        return i;
    }

    public final void i(boolean z) {
        h = z;
    }

    public final void j(boolean z) {
        g = z;
    }

    public final void k(boolean z) {
        j = z;
    }

    public final void l(boolean z) {
        i = z;
    }

    public final void m(List list, GarbageType garbageType) {
        cr3.f(list, "list");
        cr3.f(garbageType, "type");
        int i2 = a.a[garbageType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    CopyOnWriteArrayList copyOnWriteArrayList = d;
                    copyOnWriteArrayList.clear();
                    copyOnWriteArrayList.addAll(list);
                    return;
                }
                return;
            }
            CopyOnWriteArrayList copyOnWriteArrayList2 = c;
            copyOnWriteArrayList2.clear();
            copyOnWriteArrayList2.addAll(list);
            return;
        }
        CopyOnWriteArrayList copyOnWriteArrayList3 = b;
        copyOnWriteArrayList3.clear();
        copyOnWriteArrayList3.addAll(list);
    }

    public final void n(GarbageType garbageType, List list) {
        t68 t68Var = new t68(garbageType);
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            t68Var.c(((PhotoSizeInfo) it2.next()).getPhotoSize());
        }
        f.put(garbageType, t68Var);
    }
}
