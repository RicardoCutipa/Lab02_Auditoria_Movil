package com.dayuwuxian.clean.bean;

import androidx.annotation.Keep;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import kotlin.Metadata;
import o.io2;
import o.oo2;
import o.ox0;
import org.jetbrains.annotations.NotNull;
@Dao
@Keep
@Metadata(d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bg\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\u0002H'¢\u0006\u0004\b\u000b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0002H'¢\u0006\u0004\b\f\u0010\u0006J\u000f\u0010\u000e\u001a\u00020\rH'¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\n\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\u0013J\u001b\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u0014H'¢\u0006\u0004\b\u0015\u0010\u0016J#\u0010\u0017\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00110\u00100\u00142\u0006\u0010\n\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001a\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\u0011H'¢\u0006\u0004\b\u001a\u0010\u001bJ\u001d\u0010\u001d\u001a\u00020\u00042\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00110\u0010H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u0017\u0010\u001f\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H'¢\u0006\u0004\b\u001f\u0010 J\u0017\u0010!\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0011H'¢\u0006\u0004\b!\u0010 J\u000f\u0010\"\u001a\u00020\u0004H'¢\u0006\u0004\b\"\u0010#J\u0015\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0$H'¢\u0006\u0004\b%\u0010&J\u0015\u0010(\u001a\b\u0012\u0004\u0012\u00020'0$H'¢\u0006\u0004\b(\u0010&J%\u0010,\u001a\b\u0012\u0004\u0012\u00020+0\u00102\u0006\u0010)\u001a\u00020'2\u0006\u0010*\u001a\u00020'H'¢\u0006\u0004\b,\u0010-¨\u0006."}, d2 = {"Lcom/dayuwuxian/clean/bean/SpecialItemDao;", "", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "Lo/dd8;", "deleteByPath", "(Ljava/lang/String;)V", "Lo/ox0;", "deleteByPathAsync", "(Ljava/lang/String;)Lo/ox0;", "type", "deleteByTypeAsync", "deleteByTypeSync", "", "getAllDataSize", "()J", "", "Lcom/dayuwuxian/clean/bean/SpecialItem;", "getByType", "(Ljava/lang/String;)Ljava/util/List;", "Lo/oo2;", "getAllAsync", "()Lo/oo2;", "getByTypeAsync", "(Ljava/lang/String;)Lo/oo2;", "item", "delete", "(Lcom/dayuwuxian/clean/bean/SpecialItem;)V", "items", "insertList", "(Ljava/util/List;)V", "deleteAsync", "(Lcom/dayuwuxian/clean/bean/SpecialItem;)Lo/ox0;", "insertAsync", "clearTable", "()V", "Lo/io2;", "getAllDataSizeFlow", "()Lo/io2;", "", "getDataCountFlow", "limit", "offset", "Lcom/dayuwuxian/clean/bean/SpecialSizeInfo;", "getAllSizePaging", "(II)Ljava/util/List;", "clean_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes2.dex */
public interface SpecialItemDao {
    @Query("DELETE FROM special_item")
    void clearTable();

    @Delete
    void delete(@NotNull SpecialItem specialItem);

    @Delete
    @NotNull
    ox0 deleteAsync(@NotNull SpecialItem specialItem);

    @Query("DELETE FROM special_item WHERE path = :path")
    void deleteByPath(@NotNull String str);

    @Query("DELETE FROM special_item WHERE path = :path")
    @NotNull
    ox0 deleteByPathAsync(@NotNull String str);

    @Query("DELETE FROM special_item WHERE type = :type")
    @NotNull
    ox0 deleteByTypeAsync(@NotNull String str);

    @Query("DELETE FROM special_item WHERE type = :type")
    void deleteByTypeSync(@NotNull String str);

    @Query("SELECT * FROM special_item")
    @NotNull
    oo2 getAllAsync();

    @Query("SELECT SUM(size) FROM special_item")
    long getAllDataSize();

    @Query("SELECT SUM(size) FROM special_item")
    @NotNull
    io2 getAllDataSizeFlow();

    @Query("SELECT size, path FROM special_item LIMIT :limit OFFSET :offset")
    @NotNull
    List<SpecialSizeInfo> getAllSizePaging(int i, int i2);

    @Query("SELECT * FROM special_item WHERE type = :type")
    @NotNull
    List<SpecialItem> getByType(@NotNull String str);

    @Query("SELECT * FROM special_item WHERE type = :type")
    @NotNull
    oo2 getByTypeAsync(@NotNull String str);

    @Query("SELECT COUNT(*) FROM special_item")
    @NotNull
    io2 getDataCountFlow();

    @Insert
    @NotNull
    ox0 insertAsync(@NotNull SpecialItem specialItem);

    @Insert(onConflict = 1)
    void insertList(@NotNull List<SpecialItem> list);
}
