package o;

import com.snaptube.premium.share.request.SharelinkResponse;
import retrofit2.http.GET;
import retrofit2.http.Query;
/* loaded from: classes4.dex */
public interface d87 {
    @GET("sharelink")
    rx.c<SharelinkResponse> a(@Query("udid") String str, @Query("type") String str2, @Query("userId") String str3, @Query("position") String str4, @Query("linkType") String str5, @Query("shareType") String str6);

    @GET("sharelink")
    rx.c<SharelinkResponse> b(@Query("type") String str, @Query("udid") String str2, @Query("originUrl") String str3, @Query("title") String str4, @Query("duration") int i, @Query("position") String str5, @Query("videoId") String str6, @Query("feedSourceId") String str7, @Query("specialId") String str8, @Query("linkType") String str9, @Query("viewCount") String str10, @Query("channel") String str11, @Query("shareType") String str12, @Query("campaign") String str13);
}
