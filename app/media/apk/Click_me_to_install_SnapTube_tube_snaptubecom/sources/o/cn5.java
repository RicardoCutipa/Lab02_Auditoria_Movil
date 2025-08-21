package o;

import com.snaptube.premium.selfupgrade.incremental_upgrade.UpgradeConfig;
import retrofit2.http.GET;
import retrofit2.http.Query;
/* loaded from: classes4.dex */
public interface cn5 {
    @GET("/v2/upgrade")
    rx.c<UpgradeConfig> a(@Query("manifestDigest") String str, @Query("manifestMd5") String str2, @Query("apkMd5") String str3, @Query("manufacturer") String str4, @Query("model") String str5, @Query("deviceMemory") String str6, @Query("deviceGrade") int i);
}
