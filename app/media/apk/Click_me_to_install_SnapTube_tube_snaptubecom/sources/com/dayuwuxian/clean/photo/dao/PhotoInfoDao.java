package com.dayuwuxian.clean.photo.dao;

import androidx.annotation.Keep;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;
import com.dayuwuxian.clean.bean.PhotoInfo;
import com.dayuwuxian.clean.bean.PhotoSizeInfo;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import kotlin.Metadata;
import o.io2;
import org.jetbrains.annotations.NotNull;
@Dao
@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\bg\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0003\u0010\u0004J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\n\u0010\u000bJ\u0015\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\fH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\r0\fH'¢\u0006\u0004\b\u0010\u0010\u000fJ\u001d\u0010\u0013\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH'¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\rH'¢\u0006\u0004\b\u0016\u0010\u0017J\u0017\u0010\u0019\u001a\u00020\u00122\u0006\u0010\u0018\u001a\u00020\u0005H'¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH'¢\u0006\u0004\b\u001b\u0010\u0014J\u0017\u0010\u001c\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\rH'¢\u0006\u0004\b\u001c\u0010\u0017J\u001d\u0010\u001d\u001a\u00020\u00122\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\r0\fH'¢\u0006\u0004\b\u001d\u0010\u0014J\u0015\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0007H'¢\u0006\u0004\b\u001e\u0010\u001fJ%\u0010#\u001a\b\u0012\u0004\u0012\u00020\"0\f2\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H'¢\u0006\u0004\b#\u0010$J-\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\u0002H'¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b'\u0010\u000bJ\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020\r0\fH'¢\u0006\u0004\b(\u0010\u000f¨\u0006)"}, d2 = {"Lcom/dayuwuxian/clean/photo/dao/PhotoInfoDao;", "", "", "getCount", "()I", "", "type", "Lo/io2;", "getCountByTypeFlow", "(Ljava/lang/String;)Lo/io2;", "getCountByType", "(Ljava/lang/String;)I", "", "Lcom/dayuwuxian/clean/bean/PhotoInfo;", "getAllWithoutScreenShot", "()Ljava/util/List;", "getAllScreenShot", "photos", "Lo/dd8;", "insertAll", "(Ljava/util/List;)V", "photo", "insert", "(Lcom/dayuwuxian/clean/bean/PhotoInfo;)V", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "delete", "(Ljava/lang/String;)V", "deletePhotoInfoList", "updatePhotoInfo", "updatePhotoInfoList", "getDataCountFlow", "()Lo/io2;", "limit", "offset", "Lcom/dayuwuxian/clean/bean/PhotoSizeInfo;", "getAllSizePaging", "(II)Ljava/util/List;", "getPagedPhotoInfos", "(Ljava/lang/String;II)Ljava/util/List;", "getAllPhotosInHome", "getAllKeepPhotos", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public interface PhotoInfoDao {
    @Query("DELETE from PHOTO_INFO WHERE path=:path")
    void delete(@NotNull String str);

    @Delete
    void deletePhotoInfoList(@NotNull List<PhotoInfo> list);

    @Query("SELECT * FROM PHOTO_INFO WHERE attribute & 240 == 48 OR attribute & 240 == 64 ORDER BY last_keep_time DESC")
    @NotNull
    List<PhotoInfo> getAllKeepPhotos();

    @Query("SELECT COUNT(*) FROM PHOTO_INFO WHERE type=:type AND (attribute & 240 == 16 OR attribute & 240 == 32)")
    int getAllPhotosInHome(@NotNull String str);

    @Query("SELECT * FROM PHOTO_INFO WHERE type == 'screenshots_junk'")
    @NotNull
    List<PhotoInfo> getAllScreenShot();

    @Query("SELECT path, attribute, type, size, uuid FROM PHOTO_INFO LIMIT :limit OFFSET :offset")
    @NotNull
    List<PhotoSizeInfo> getAllSizePaging(int i, int i2);

    @Query("SELECT * FROM PHOTO_INFO WHERE type != 'screenshots_junk'")
    @NotNull
    List<PhotoInfo> getAllWithoutScreenShot();

    @Query("SELECT COUNT(id) FROM PHOTO_INFO")
    int getCount();

    @Query("SELECT COUNT(id) FROM PHOTO_INFO WHERE type=:type")
    int getCountByType(@NotNull String str);

    @Query("SELECT COUNT(id) FROM PHOTO_INFO WHERE type=:type")
    @NotNull
    io2 getCountByTypeFlow(@NotNull String str);

    @Query("SELECT COUNT(*) FROM PHOTO_INFO")
    @NotNull
    io2 getDataCountFlow();

    @Query("SELECT * FROM PHOTO_INFO WHERE type=:type ORDER BY group_id DESC, last_modified DESC, uuid DESC LIMIT :limit OFFSET :offset")
    @NotNull
    List<PhotoInfo> getPagedPhotoInfos(@NotNull String str, int i, int i2);

    @Insert(onConflict = 1)
    void insert(@NotNull PhotoInfo photoInfo);

    @Insert(onConflict = 1)
    void insertAll(@NotNull List<PhotoInfo> list);

    @Update
    void updatePhotoInfo(@NotNull PhotoInfo photoInfo);

    @Update
    void updatePhotoInfoList(@NotNull List<PhotoInfo> list);
}
