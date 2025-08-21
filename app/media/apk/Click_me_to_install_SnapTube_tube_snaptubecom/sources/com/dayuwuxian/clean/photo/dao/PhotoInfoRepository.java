package com.dayuwuxian.clean.photo.dao;

import com.dayuwuxian.clean.bean.PhotoHeader;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.photo.PhotoGroupUtilsKt;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.Triple;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlinx.coroutines.ExecutorCoroutineDispatcher;
import o.av0;
import o.b18;
import o.cr3;
import o.io2;
import o.it3;
import o.jv2;
import o.mo2;
import o.nf1;
import o.nn1;
import o.oy2;
import o.tu2;
import o.vu0;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public final class PhotoInfoRepository {
    public static final a c = new a(null);
    public static final ExecutorCoroutineDispatcher d = b18.d("DAOContext");
    public final PhotoInfoDao a;
    public tu2 b;

    /* loaded from: classes2.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public PhotoInfoRepository(PhotoInfoDao photoInfoDao) {
        cr3.f(photoInfoDao, "dao");
        this.a = photoInfoDao;
    }

    public static /* synthetic */ void d(PhotoInfoRepository photoInfoRepository, List list, jv2 jv2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            jv2Var = new PhotoInfoRepository$deletePhotoInfoList$1(null);
        }
        photoInfoRepository.c(list, jv2Var);
    }

    public static /* synthetic */ void s(PhotoInfoRepository photoInfoRepository, List list, jv2 jv2Var, int i, Object obj) {
        if ((i & 2) != 0) {
            jv2Var = new PhotoInfoRepository$updatePhotos$1(null);
        }
        photoInfoRepository.r(list, jv2Var);
    }

    public final void c(List list, jv2 jv2Var) {
        cr3.f(list, "photos");
        cr3.f(jv2Var, "finishCallback");
        e(new PhotoInfoRepository$deletePhotoInfoList$2(this, list, jv2Var, null));
    }

    public final it3 e(jv2 jv2Var) {
        it3 d2;
        d2 = zd0.d(oy2.a, d, null, new PhotoInfoRepository$execute$1(jv2Var, null), 2, null);
        return d2;
    }

    public final List f() {
        return this.a.getAllKeepPhotos();
    }

    public final List g(String str) {
        ArrayList arrayList = new ArrayList();
        int countByType = this.a.getCountByType(str);
        int i = 0;
        do {
            arrayList.addAll(this.a.getPagedPhotoInfos(str, 100, i));
            i += 100;
        } while (i < countByType);
        return arrayList;
    }

    public final List h(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        return g(garbageType.getStringValue());
    }

    public final List i() {
        return this.a.getAllWithoutScreenShot();
    }

    public final Pair j(String str, PhotoInfo photoInfo, int i) {
        ArrayList arrayList = new ArrayList();
        int countByType = this.a.getCountByType(str);
        int i2 = i;
        do {
            List<PhotoInfo> pagedPhotoInfos = this.a.getPagedPhotoInfos(str, 20, i2);
            i2 += 20;
            for (PhotoInfo photoInfo2 : pagedPhotoInfos) {
                if (!cr3.a(photoInfo2.getPhotoUUID(), photoInfo.getPhotoUUID())) {
                    break;
                }
                arrayList.add(photoInfo2);
            }
            if (!arrayList.isEmpty()) {
                break;
                break;
            }
            break;
        } while (i2 < countByType);
        return new Pair(Integer.valueOf(i + arrayList.size()), arrayList);
    }

    public final List k() {
        return this.a.getAllScreenShot();
    }

    public final List l(int i) {
        if (i <= 0) {
            return vu0.j();
        }
        ArrayList arrayList = new ArrayList();
        int i2 = i / 100;
        int i3 = 0;
        do {
            arrayList.addAll(this.a.getAllSizePaging(100, i3 * 100));
            i3++;
        } while (i3 < i2);
        int i4 = i % 100;
        if (i4 == 0) {
            return arrayList;
        }
        arrayList.addAll(this.a.getAllSizePaging(i4, i3 * 100));
        return arrayList;
    }

    public final tu2 m() {
        return this.b;
    }

    public final Triple n(final GarbageType garbageType, int i, int i2) {
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        int countByType = this.a.getCountByType(garbageType.getStringValue());
        final vu2 vu2Var = new vu2() { // from class: com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPagedNormalPhotoInfos$postFilter$1
            {
                super(1);
            }

            @Override // o.vu2
            @NotNull
            public final Boolean invoke(@NotNull List<PhotoInfo> list) {
                cr3.f(list, "photoInfos");
                GarbageType garbageType2 = GarbageType.this;
                boolean z = true;
                if ((garbageType2 == GarbageType.TYPE_SIMILAR_PHOTO_JUNK || garbageType2 == GarbageType.TYPE_DUPLICATE_PHOTO_JUNK) && list.size() <= 1) {
                    z = false;
                }
                return Boolean.valueOf(z);
            }
        };
        int i3 = 0;
        do {
            List<PhotoInfo> pagedPhotoInfos = this.a.getPagedPhotoInfos(garbageType.getStringValue(), i, i2);
            i2 += i;
            arrayList.addAll(pagedPhotoInfos);
            PhotoInfo photoInfo = (PhotoInfo) CollectionsKt___CollectionsKt.l0(arrayList);
            if (photoInfo != null) {
                Pair j = j(garbageType.getStringValue(), photoInfo, i2);
                int intValue = ((Number) j.getFirst()).intValue();
                arrayList.addAll((Collection) j.getSecond());
                i2 = intValue;
            }
            List<PhotoHeader> c2 = PhotoGroupUtilsKt.c(arrayList, garbageType, new vu2() { // from class: com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPagedNormalPhotoInfos$normalFilter$1
                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull PhotoInfo photoInfo2) {
                    cr3.f(photoInfo2, "it");
                    return Boolean.valueOf(photoInfo2.isNormal());
                }
            }, new vu2() { // from class: com.dayuwuxian.clean.photo.dao.PhotoInfoRepository$getPagedNormalPhotoInfos$normalFilter$2
                {
                    super(1);
                }

                @Override // o.vu2
                @NotNull
                public final Boolean invoke(@NotNull Map.Entry<String, ? extends List<PhotoInfo>> entry) {
                    cr3.f(entry, "it");
                    return (Boolean) vu2.this.invoke(entry.getValue());
                }
            });
            arrayList2.clear();
            if (c2.size() >= 2 && (garbageType == GarbageType.TYPE_SIMILAR_PHOTO_JUNK || garbageType == GarbageType.TYPE_DUPLICATE_PHOTO_JUNK)) {
                for (PhotoHeader photoHeader : c2) {
                    arrayList2.addAll(CollectionsKt___CollectionsKt.C0(photoHeader.getChild(), 2));
                }
            } else {
                ArrayList arrayList3 = new ArrayList();
                for (PhotoHeader photoHeader2 : c2) {
                    av0.x(arrayList3, photoHeader2.getChild());
                }
                arrayList2.addAll(arrayList3);
            }
            i3 += c2.size();
            if (i3 < i) {
                break;
                break;
            }
            break;
        } while (i2 < countByType);
        return new Triple(Integer.valueOf(i2), arrayList, arrayList2);
    }

    public final List o(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        return CollectionsKt___CollectionsKt.C0((List) n(garbageType, 100, 0).getThird(), 4);
    }

    public final io2 p() {
        return mo2.I(mo2.g(mo2.E(new PhotoInfoRepository$getPhotoSizeInfos$$inlined$transform$1(this.a.getDataCountFlow(), null, this)), new PhotoInfoRepository$getPhotoSizeInfos$2(null)), nn1.b());
    }

    public final void q(List list) {
        cr3.f(list, "photos");
        e(new PhotoInfoRepository$insertPhotos$1(this, list, null));
    }

    public final void r(List list, jv2 jv2Var) {
        cr3.f(list, "photos");
        cr3.f(jv2Var, "finishCallback");
        e(new PhotoInfoRepository$updatePhotos$2(this, list, jv2Var, null));
    }
}
