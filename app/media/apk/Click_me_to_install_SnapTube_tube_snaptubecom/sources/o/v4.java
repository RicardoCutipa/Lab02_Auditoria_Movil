package o;

import com.snaptube.premium.activate.model.ActivateAppList;
import retrofit2.http.GET;
import retrofit2.http.Query;
/* loaded from: classes3.dex */
public interface v4 {
    @GET("/thirdparty-traffic-weight/active")
    rx.c<ActivateAppList> a(@Query("appActiveData") String str);
}
