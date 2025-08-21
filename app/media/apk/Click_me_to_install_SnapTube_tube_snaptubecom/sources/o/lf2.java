package o;

import com.snaptube.ads.feedback.data.AdFeedbackMediaPostData;
import java.util.List;
import o.jy4;
import retrofit2.http.Body;
import retrofit2.http.Multipart;
import retrofit2.http.POST;
import retrofit2.http.Part;
import retrofit2.http.Query;
/* loaded from: classes3.dex */
public interface lf2 {
    @POST("report")
    rx.c<hk6> a(@Body fi6 fi6Var);

    @POST("upload")
    @Multipart
    rx.c<List<AdFeedbackMediaPostData>> b(@Query("formats") String str, @Part List<jy4.c> list);
}
