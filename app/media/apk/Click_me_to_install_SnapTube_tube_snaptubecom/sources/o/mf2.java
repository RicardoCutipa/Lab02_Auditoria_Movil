package o;

import com.mbridge.msdk.MBridgeConstans;
import com.wandoujia.feedback.model.FeedbackCreateResponse;
import com.wandoujia.feedback.model.FeedbackCreateUpdateRequest;
import com.wandoujia.feedback.model.FeedbackGetCommentResponse;
import com.wandoujia.feedback.model.FeedbackSearchResponse;
import com.wandoujia.feedback.model.FeedbackUnReadResponse;
import com.wandoujia.feedback.model.FeedbackUpdateResponse;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.Body;
import retrofit2.http.GET;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Query;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u00022\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\t\u0010\nJ3\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\u000eJ)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0010\u001a\u00020\u000fH'¢\u0006\u0004\b\u0012\u0010\u0013J3\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00140\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u000b\u001a\u00020\u000f2\b\b\u0001\u0010\u0006\u001a\u00020\u0005H'¢\u0006\u0004\b\u0015\u0010\u0016J)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00072\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0001\u0010\u0004\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, d2 = {"Lo/mf2;", "", "", MBridgeConstans.DYNAMIC_VIEW_WX_APP, "udid", "Lcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;", "body", "Lrx/c;", "Lcom/wandoujia/feedback/model/FeedbackCreateResponse;", com.snaptube.player_guide.c.a, "(Ljava/lang/String;Ljava/lang/String;Lcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;)Lrx/c;", "query", "Lcom/wandoujia/feedback/model/FeedbackSearchResponse;", "d", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lrx/c;", "", "ticketId", "Lcom/wandoujia/feedback/model/FeedbackGetCommentResponse;", "e", "(Ljava/lang/String;J)Lrx/c;", "Lcom/wandoujia/feedback/model/FeedbackUpdateResponse;", "a", "(Ljava/lang/String;JLcom/wandoujia/feedback/model/FeedbackCreateUpdateRequest;)Lrx/c;", "Lcom/wandoujia/feedback/model/FeedbackUnReadResponse;", "b", "(Ljava/lang/String;Ljava/lang/String;)Lrx/c;", "feedback_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public interface mf2 {
    @PUT("/bc-user-growth-ops-server/api/ticket/update")
    @NotNull
    rx.c<FeedbackUpdateResponse> a(@NotNull @Query("app") String str, @Query("ticketId") long j, @Body @NotNull FeedbackCreateUpdateRequest feedbackCreateUpdateRequest);

    @GET("/bc-user-growth-ops-server/api/ticket/unread")
    @NotNull
    rx.c<FeedbackUnReadResponse> b(@NotNull @Query("app") String str, @NotNull @Query("u") String str2);

    @POST("/bc-user-growth-ops-server/api/ticket/create")
    @NotNull
    rx.c<FeedbackCreateResponse> c(@NotNull @Query("app") String str, @NotNull @Query("u") String str2, @Body @NotNull FeedbackCreateUpdateRequest feedbackCreateUpdateRequest);

    @GET("/bc-user-growth-ops-server/api/ticket/search")
    @NotNull
    rx.c<FeedbackSearchResponse> d(@NotNull @Query("app") String str, @NotNull @Query("query") String str2, @NotNull @Query("u") String str3);

    @GET("/bc-user-growth-ops-server/api/ticket/comment/get")
    @NotNull
    rx.c<FeedbackGetCommentResponse> e(@NotNull @Query("app") String str, @Query("ticketId") long j);
}
