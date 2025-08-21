package snap.clean.boost.fast.security.master.data;

import androidx.annotation.Keep;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;
import androidx.room.Update;
import com.mbridge.msdk.MBridgeConstans;
import java.util.List;
import kotlin.Metadata;
import o.ax3;
import o.io2;
import o.oo2;
import o.ox0;
import org.jetbrains.annotations.NotNull;
@Dao
@Keep
@Metadata(d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\r\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001b\u0010\u0007\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u0006H'¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\u000b\u001a\u00020\n2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u0003H'¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0011\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u0003H'¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0014\u001a\u00020\u0013H'¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u0002H'¢\u0006\u0004\b\u0019\u0010\u0005J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0002H'¢\u0006\u0004\b\u001b\u0010\u0005J\u001d\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00180\u00022\u0006\u0010\u001c\u001a\u00020\u0013H'¢\u0006\u0004\b\u001d\u0010\u001eJ\u001d\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00022\u0006\u0010\u001c\u001a\u00020\u0013H'¢\u0006\u0004\b\u001f\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b \u0010\u0005J\u0015\u0010!\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b!\u0010\u0005J\u0015\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002H'¢\u0006\u0004\b\"\u0010\u0005J\u0015\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b#\u0010\u0005J\u0015\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002H'¢\u0006\u0004\b$\u0010\u0005J\u0017\u0010&\u001a\u00020\u00152\u0006\u0010%\u001a\u00020\u0003H'¢\u0006\u0004\b&\u0010'J\u001d\u0010(\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b(\u0010)J\u001d\u0010*\u001a\u00020\u00152\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b*\u0010)J\u000f\u0010+\u001a\u00020\u0015H'¢\u0006\u0004\b+\u0010,J\u000f\u0010-\u001a\u00020\u0015H'¢\u0006\u0004\b-\u0010,J\u0015\u00100\u001a\b\u0012\u0004\u0012\u00020/0.H'¢\u0006\u0004\b0\u00101J#\u00103\u001a\b\u0012\u0004\u0012\u00020/0.2\f\u00102\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002H'¢\u0006\u0004\b3\u00104J%\u00107\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020/H'¢\u0006\u0004\b7\u00108J%\u00109\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00022\u0006\u00105\u001a\u00020/2\u0006\u00106\u001a\u00020/H'¢\u0006\u0004\b9\u00108J\u001d\u0010;\u001a\u00020\u00152\f\u0010:\u001a\b\u0012\u0004\u0012\u00020\u00130\u0002H'¢\u0006\u0004\b;\u0010)¨\u0006<"}, d2 = {"Lsnap/clean/boost/fast/security/master/data/JunkInfoDao;", "", "", "Lsnap/clean/boost/fast/security/master/data/JunkInfo;", "getAll", "()Ljava/util/List;", "Lo/oo2;", "getAlAsync", "()Lo/oo2;", "junks", "Lo/ox0;", "insertAll", "(Ljava/util/List;)Lo/ox0;", "junk", "", "insert", "(Lsnap/clean/boost/fast/security/master/data/JunkInfo;)J", "insertAsync", "(Lsnap/clean/boost/fast/security/master/data/JunkInfo;)Lo/ox0;", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "Lo/dd8;", "delete", "(Ljava/lang/String;)V", "Lo/ax3;", "getJunkInfoWithChildren", "Lsnap/clean/boost/fast/security/master/data/JunkSizeInfo;", "getJunkSizeInfo", "junkType", "getLargeJunkInfoByType", "(Ljava/lang/String;)Ljava/util/List;", "getJunkSizeInfoByType", "getAllJunkInfo", "getAllLargeJunkInfo", "getAllApkPath", "getAllApkInfo", "getAllTrashPath", "junkInfo", "updateJunkInfo", "(Lsnap/clean/boost/fast/security/master/data/JunkInfo;)V", "updateJunkInfoList", "(Ljava/util/List;)V", "deleteJunkInfoList", "deleteAllJunkInfo", "()V", "deleteAllLargeJunkInfo", "Lo/io2;", "", "getTotalDataCountFlow", "()Lo/io2;", "filterValues", "getDataCountByTypeFlow", "(Ljava/util/List;)Lo/io2;", "limit", "offset", "getAllPaging", "(II)Ljava/util/List;", "getAllSizePaging", "paths", "deleteByPathList", "lib-core_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes5.dex */
public interface JunkInfoDao {
    @Query("delete from JUNK_INFO where path=:path")
    void delete(@NotNull String str);

    @Query("DELETE FROM junk_info WHERE junk_type != 'large_file'")
    void deleteAllJunkInfo();

    @Query("DELETE FROM junk_info WHERE junk_type == 'large_file'")
    void deleteAllLargeJunkInfo();

    @Query("delete from JUNK_INFO where path IN (:paths)")
    void deleteByPathList(@NotNull List<String> list);

    @Delete
    void deleteJunkInfoList(@NotNull List<JunkInfo> list);

    @Query("SELECT * FROM JUNK_INFO")
    @NotNull
    oo2 getAlAsync();

    @Query("SELECT * FROM JUNK_INFO")
    @NotNull
    List<JunkInfo> getAll();

    @Query("SELECT * FROM JUNK_INFO WHERE junk_type = 'apk_files'")
    @Transaction
    @NotNull
    List<JunkInfo> getAllApkInfo();

    @Query("SELECT path FROM JUNK_INFO WHERE junk_type = 'apk_files'")
    @Transaction
    @NotNull
    List<String> getAllApkPath();

    @Query("SELECT * FROM JUNK_INFO WHERE junk_type != 'large_file'")
    @Deprecated
    @NotNull
    List<JunkInfo> getAllJunkInfo();

    @Query("SELECT * FROM JUNK_INFO WHERE junk_type == 'large_file'")
    @Deprecated
    @NotNull
    List<JunkInfo> getAllLargeJunkInfo();

    @Query("SELECT * FROM JUNK_INFO LIMIT :limit OFFSET :offset")
    @NotNull
    List<JunkInfo> getAllPaging(int i, int i2);

    @Query("SELECT junk_size, path, junk_type, is_check FROM JUNK_INFO WHERE is_child == 1 LIMIT :limit OFFSET :offset")
    @NotNull
    List<JunkSizeInfo> getAllSizePaging(int i, int i2);

    @Query("SELECT path FROM JUNK_INFO WHERE junk_type = 'trash'")
    @Transaction
    @NotNull
    List<String> getAllTrashPath();

    @Query("SELECT COUNT(*) FROM JUNK_INFO WHERE junk_type IN (:filterValues)")
    @NotNull
    io2 getDataCountByTypeFlow(@NotNull List<String> list);

    @Query("SELECT * FROM JUNK_INFO WHERE junk_type != 'large_file'")
    @Transaction
    @NotNull
    List<ax3> getJunkInfoWithChildren();

    @Query("SELECT junk_size, path, junk_type FROM JUNK_INFO WHERE junk_type != 'large_file' AND is_child == 1")
    @NotNull
    List<JunkSizeInfo> getJunkSizeInfo();

    @Query("SELECT junk_size, path, junk_type FROM JUNK_INFO WHERE junk_type = :junkType AND is_child == 1")
    @NotNull
    List<JunkSizeInfo> getJunkSizeInfoByType(@NotNull String str);

    @Query("SELECT * FROM JUNK_INFO WHERE junk_type = :junkType")
    @Transaction
    @NotNull
    List<ax3> getLargeJunkInfoByType(@NotNull String str);

    @Query("SELECT COUNT(*) FROM JUNK_INFO")
    @NotNull
    io2 getTotalDataCountFlow();

    @Insert(onConflict = 1)
    long insert(@NotNull JunkInfo junkInfo);

    @Insert(onConflict = 1)
    @NotNull
    ox0 insertAll(@NotNull List<JunkInfo> list);

    @Insert(onConflict = 1)
    @NotNull
    ox0 insertAsync(@NotNull JunkInfo junkInfo);

    @Update
    void updateJunkInfo(@NotNull JunkInfo junkInfo);

    @Update
    void updateJunkInfoList(@NotNull List<JunkInfo> list);
}
