package snap.clean.boost.fast.security.master.data;

import androidx.annotation.Keep;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import java.util.List;
import kotlin.Metadata;
import o.ox0;
import org.jetbrains.annotations.NotNull;
@Dao
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bg\u0018\u00002\u00020\u0001J\u0015\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\u0004\u0010\u0005J\u001d\u0010\b\u001a\u00020\u00072\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H'¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\f\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\nH'¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, d2 = {"Lsnap/clean/boost/fast/security/master/data/AppJunkRuleDao;", "", "", "Lsnap/clean/boost/fast/security/master/data/AppJunkRule;", "getAllSync", "()Ljava/util/List;", "users", "Lo/ox0;", "insertAll", "(Ljava/util/List;)Lo/ox0;", "", "packageName", "getAppJunkRuleByPackageName", "(Ljava/lang/String;)Lsnap/clean/boost/fast/security/master/data/AppJunkRule;", "lib-core_release"}, k = 1, mv = {1, 7, 1})
/* loaded from: classes5.dex */
public interface AppJunkRuleDao {
    @Query("SELECT * FROM APP_JUNK_RULE")
    @NotNull
    List<AppJunkRule> getAllSync();

    @Query("SELECT * FROM APP_JUNK_RULE where package_name Like :packageName")
    @NotNull
    AppJunkRule getAppJunkRuleByPackageName(@NotNull String str);

    @Insert(onConflict = 1)
    @NotNull
    ox0 insertAll(@NotNull List<AppJunkRule> list);
}
