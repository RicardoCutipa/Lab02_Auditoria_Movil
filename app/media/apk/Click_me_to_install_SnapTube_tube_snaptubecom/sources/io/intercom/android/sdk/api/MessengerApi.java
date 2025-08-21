package io.intercom.android.sdk.api;

import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponse;
import io.intercom.android.sdk.models.Conversation;
import io.intercom.android.sdk.models.ConversationsResponse;
import io.intercom.android.sdk.models.GifResponse;
import io.intercom.android.sdk.models.HomeCardsResponse;
import io.intercom.android.sdk.models.LinkResponse;
import io.intercom.android.sdk.models.LogEventResponse;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.Sheet;
import io.intercom.android.sdk.models.UpdateUserResponse;
import io.intercom.android.sdk.models.Upload;
import io.intercom.android.sdk.models.UsersResponse;
import io.intercom.android.sdk.models.carousel.CarouselResponse;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o.fi6;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.Call;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.PUT;
import retrofit2.http.Path;
@Metadata(d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\b`\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007J)\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\r\u0010\fJ)\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000f\u0010\fJ)\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0010\u0010\fJ\u001f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0011\u0010\u0007J)\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0012\u0010\fJ\u001f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0014\u0010\u0007J\u001f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0016\u0010\u0007J)\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0017\u0010\fJ)\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0018\u0010\fJ)\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0019\u0010\fJ)\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001a\u0010\fJ)\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u000e0\u00042\b\b\u0001\u0010\t\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001b\u0010\fJ\u001f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001d\u0010\u0007J\u001f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u001f\u0010\u0007J\u001f\u0010!\u001a\b\u0012\u0004\u0012\u00020 0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b!\u0010\u0007J\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\"\u0010\u0007J\u001f\u0010#\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b#\u0010\u0007J\u001f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b$\u0010\u0007J)\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u00042\b\b\u0001\u0010%\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b'\u0010\fJ)\u0010(\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010%\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b(\u0010\fJ\u001f\u0010*\u001a\b\u0012\u0004\u0012\u00020)0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b*\u0010\u0007J\u001f\u0010+\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b+\u0010\u0007J\u001f\u0010-\u001a\b\u0012\u0004\u0012\u00020,0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b-\u0010\u0007J\u001f\u0010.\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b.\u0010\u0007J\u001f\u00100\u001a\b\u0012\u0004\u0012\u00020/0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b0\u0010\u0007J#\u00102\u001a\b\u0012\u0004\u0012\u00020/012\b\b\u0003\u0010\u0003\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b2\u00103J\u001f\u00104\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b4\u0010\u0007J\u001f\u00105\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b5\u0010\u0007J\u001f\u00106\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b6\u0010\u0007J\u001f\u00107\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b7\u0010\u0007J\u001f\u00108\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b8\u0010\u0007J\u001f\u00109\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b9\u0010\u0007J\u001f\u0010:\u001a\b\u0012\u0004\u0012\u00020\n0\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b:\u0010\u0007J)\u0010=\u001a\b\u0012\u0004\u0012\u00020<0\u00042\b\b\u0001\u0010;\u001a\u00020\b2\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b=\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006>"}, d2 = {"Lio/intercom/android/sdk/api/MessengerApi;", "", "Lo/fi6;", "options", "Lretrofit2/Call;", "Lio/intercom/android/sdk/models/Conversation$Builder;", "startNewConversation", "(Lo/fi6;)Lretrofit2/Call;", "", "conversationId", "Ljava/lang/Void;", "reactToConversation", "(Ljava/lang/String;Lo/fi6;)Lretrofit2/Call;", "submitForm", "Lio/intercom/android/sdk/models/Part$Builder;", "replyToConversation", "markAsRead", "markAsDismissed", "recordInteractions", "Lio/intercom/android/sdk/models/ConversationsResponse$Builder;", "getConversations", "Lio/intercom/android/sdk/models/UsersResponse$Builder;", "getUnreadConversations", "getConversation", "satisfyCondition", "rateConversation", "addConversationRatingRemark", "addConversationQuickReply", "Lio/intercom/android/sdk/models/UpdateUserResponse$Builder;", "updateUser", "Lio/intercom/android/sdk/models/LogEventResponse$Builder;", "logEvent", "Lio/intercom/android/sdk/models/Upload$Builder;", "uploadFile", "setDeviceToken", "deleteDeviceToken", "sendMetrics", "articleId", "Lio/intercom/android/sdk/models/LinkResponse$Builder;", "getLink", "reactToLink", "Lio/intercom/android/sdk/models/GifResponse;", "getGifs", "reportError", "Lio/intercom/android/sdk/models/Sheet$Builder;", "getSheet", "submitSheet", "Lio/intercom/android/sdk/models/HomeCardsResponse$Builder;", "getHomeCards", "Lio/intercom/android/sdk/helpcenter/utils/networking/NetworkResponse;", "getHomeCardsSuspend", "(Lo/fi6;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "triggerInboundConversation", "markPushAsOpened", "markCarouselAsDismissed", "markCarouselAsCompleted", "markCarouselScreenViewed", "markPermissionGranted", "markCarouselActionButtonTapped", "carouselId", "Lio/intercom/android/sdk/models/carousel/CarouselResponse$Builder;", "getCarousel", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public interface MessengerApi {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        public static /* synthetic */ Object getHomeCardsSuspend$default(MessengerApi messengerApi, fi6 fi6Var, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 1) != 0) {
                    fi6Var = MessengerApiHelper.INSTANCE.getDefaultRequestBody$intercom_sdk_base_release();
                }
                return messengerApi.getHomeCardsSuspend(fi6Var, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getHomeCardsSuspend");
        }
    }

    @POST("conversations/{conversationId}/quick_reply")
    @NotNull
    Call<Part.Builder> addConversationQuickReply(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/remark")
    @NotNull
    Call<Void> addConversationRatingRemark(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @PUT("device_tokens")
    @NotNull
    Call<Void> deleteDeviceToken(@Body @NotNull fi6 fi6Var);

    @POST("carousels/{carouselId}/fetch")
    @NotNull
    Call<CarouselResponse.Builder> getCarousel(@Path("carouselId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}")
    @NotNull
    Call<Conversation.Builder> getConversation(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("conversations/inbox")
    @NotNull
    Call<ConversationsResponse.Builder> getConversations(@Body @NotNull fi6 fi6Var);

    @POST("gifs")
    @NotNull
    Call<GifResponse> getGifs(@Body @NotNull fi6 fi6Var);

    @POST("home_cards")
    @NotNull
    Call<HomeCardsResponse.Builder> getHomeCards(@Body @NotNull fi6 fi6Var);

    @POST("home_cards")
    @Nullable
    Object getHomeCardsSuspend(@Body @NotNull fi6 fi6Var, @NotNull Continuation<? super NetworkResponse<? extends HomeCardsResponse.Builder>> continuation);

    @POST("articles/{articleId}")
    @NotNull
    Call<LinkResponse.Builder> getLink(@Path("articleId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("sheets/open")
    @NotNull
    Call<Sheet.Builder> getSheet(@Body @NotNull fi6 fi6Var);

    @POST("conversations/unread")
    @NotNull
    Call<UsersResponse.Builder> getUnreadConversations(@Body @NotNull fi6 fi6Var);

    @POST(DbParams.TABLE_EVENTS)
    @NotNull
    Call<LogEventResponse.Builder> logEvent(@Body @NotNull fi6 fi6Var);

    @POST("conversations/dismiss")
    @NotNull
    Call<Void> markAsDismissed(@Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/read")
    @NotNull
    Call<Void> markAsRead(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("stats_system/carousel_button_action_tapped")
    @NotNull
    Call<Void> markCarouselActionButtonTapped(@Body @NotNull fi6 fi6Var);

    @POST("stats_system/carousel_completed")
    @NotNull
    Call<Void> markCarouselAsCompleted(@Body @NotNull fi6 fi6Var);

    @POST("stats_system/carousel_dismissed")
    @NotNull
    Call<Void> markCarouselAsDismissed(@Body @NotNull fi6 fi6Var);

    @POST("stats_system/carousel_screen_viewed")
    @NotNull
    Call<Void> markCarouselScreenViewed(@Body @NotNull fi6 fi6Var);

    @POST("stats_system/carousel_permission_granted")
    @NotNull
    Call<Void> markPermissionGranted(@Body @NotNull fi6 fi6Var);

    @POST("stats_system/push_opened")
    @NotNull
    Call<Void> markPushAsOpened(@Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/rate")
    @NotNull
    Call<Void> rateConversation(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/react")
    @NotNull
    Call<Void> reactToConversation(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("articles/{articleId}/react")
    @NotNull
    Call<Void> reactToLink(@Path("articleId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/record_interactions")
    @NotNull
    Call<Void> recordInteractions(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/reply")
    @NotNull
    Call<Part.Builder> replyToConversation(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("error_reports")
    @NotNull
    Call<Void> reportError(@Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/conditions_satisfied")
    @NotNull
    Call<Void> satisfyCondition(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("metrics")
    @NotNull
    Call<Void> sendMetrics(@Body @NotNull fi6 fi6Var);

    @POST("device_tokens")
    @NotNull
    Call<Void> setDeviceToken(@Body @NotNull fi6 fi6Var);

    @POST("conversations")
    @NotNull
    Call<Conversation.Builder> startNewConversation(@Body @NotNull fi6 fi6Var);

    @POST("conversations/{conversationId}/form")
    @NotNull
    Call<Conversation.Builder> submitForm(@Path("conversationId") @NotNull String str, @Body @NotNull fi6 fi6Var);

    @POST("sheets/submit")
    @NotNull
    Call<Void> submitSheet(@Body @NotNull fi6 fi6Var);

    @POST("custom_bots/trigger_inbound_conversation")
    @NotNull
    Call<Conversation.Builder> triggerInboundConversation(@Body @NotNull fi6 fi6Var);

    @POST("users")
    @NotNull
    Call<UpdateUserResponse.Builder> updateUser(@Body @NotNull fi6 fi6Var);

    @POST("uploads")
    @NotNull
    Call<Upload.Builder> uploadFile(@Body @NotNull fi6 fi6Var);
}
