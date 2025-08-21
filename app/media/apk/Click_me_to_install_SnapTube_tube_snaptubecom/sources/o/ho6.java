package o;

import com.phoenix.slog.check.CheckResult;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.PUT;
import retrofit2.http.Query;
import retrofit2.http.Url;
/* loaded from: classes3.dex */
public interface ho6 {
    @PUT
    Call<Void> a(@Url String str, @Body fi6 fi6Var);

    @GET("/v2/logReport/signUrl")
    Call<hk6> b(@Query("logType") String str, @Query("udid") String str2, @Query("siteHost") String str3, @Query("content-type") String str4, @Query("zipId") String str5, @Query("extras") String str6);

    @GET("/v2/logReport/check")
    Call<CheckResult> c(@Query("logType") String str, @Query("url") String str2, @Query("extras") String str3);

    @GET("/v2/logReport/signUrlV2")
    Call<hk6> d(@Query("logType") String str, @Query("udid") String str2, @Query("siteHost") String str3, @Query("content-type") String str4, @Query("zipId") String str5, @Query("extras") String str6);
}
