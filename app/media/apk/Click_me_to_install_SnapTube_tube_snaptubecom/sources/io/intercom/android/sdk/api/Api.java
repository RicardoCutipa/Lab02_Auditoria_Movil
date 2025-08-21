package io.intercom.android.sdk.api;

import android.content.Context;
import android.text.TextUtils;
import androidx.annotation.Nullable;
import androidx.annotation.VisibleForTesting;
import androidx.core.app.NotificationCompat;
import com.intercom.input.gallery.GalleryImage;
import com.intercom.twig.Twig;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.sensorsdata.analytics.android.sdk.data.adapter.DbParams;
import io.intercom.android.sdk.Provider;
import io.intercom.android.sdk.actions.Actions;
import io.intercom.android.sdk.blocks.UploadingImageCache;
import io.intercom.android.sdk.blocks.lib.models.Block;
import io.intercom.android.sdk.conversation.UploadProgressListener;
import io.intercom.android.sdk.errorreporting.ErrorReport;
import io.intercom.android.sdk.helpcenter.articles.ArticleStatsArguments;
import io.intercom.android.sdk.helpcenter.utils.ConstantsKt;
import io.intercom.android.sdk.identity.AppConfig;
import io.intercom.android.sdk.identity.AppIdentity;
import io.intercom.android.sdk.identity.UserIdentity;
import io.intercom.android.sdk.logger.LumberMill;
import io.intercom.android.sdk.metrics.MetricObject;
import io.intercom.android.sdk.metrics.MetricTracker;
import io.intercom.android.sdk.metrics.ops.OpsMetricObject;
import io.intercom.android.sdk.metrics.ops.OpsMetricTracker;
import io.intercom.android.sdk.models.GifResponse;
import io.intercom.android.sdk.models.LinkResponse;
import io.intercom.android.sdk.models.Part;
import io.intercom.android.sdk.models.Sheet;
import io.intercom.android.sdk.models.Suggestion;
import io.intercom.android.sdk.models.UpdateUserResponse;
import io.intercom.android.sdk.models.Upload;
import io.intercom.android.sdk.models.carousel.Carousel;
import io.intercom.android.sdk.models.events.UploadEvent;
import io.intercom.android.sdk.models.events.failure.UploadFailedEvent;
import io.intercom.android.sdk.state.OverlayState;
import io.intercom.android.sdk.state.State;
import io.intercom.android.sdk.store.Selectors;
import io.intercom.android.sdk.store.Store;
import io.intercom.android.sdk.user.DeviceData;
import java.io.IOException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import o.b03;
import o.di6;
import o.ee5;
import o.fe0;
import o.fp4;
import o.gk6;
import o.ig0;
import o.jy4;
import o.kg0;
import o.ln1;
import org.json.JSONObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
/* loaded from: classes5.dex */
public class Api {
    private static final String CAROUSEL_AUTOMATIC = "shown_automatically";
    private static final String CAROUSEL_CREATED_VIA = "created_via";
    private static final String CAROUSEL_PROGRAMMATIC = "triggered_from_code";
    private static final String CAROUSEL_VISIBLE = "carousel_visible";
    private static final String DATA = "data";
    private static final String DEVICE_DATA = "device_data";
    private static final String DEVICE_TOKEN = "device_token";
    private static final String HMAC = "hmac";
    private static final String INSTANCE_ID = "instance_id";
    private static final String NEW_SESSION = "new_session";
    private static final String SCREEN_ID = "screen_id";
    private static final String SENT_FROM_BACKGROUND = "sent_from_background";
    private static final Twig TWIG = LumberMill.getLogger();
    private static final String UPLOAD = "upload";
    private static final String USER = "user";
    private static final String USER_ATTRIBUTES = "user_attributes";
    private final ee5 apiHttpClient;
    private final Provider<AppConfig> appConfigProvider;
    private final AppIdentity appIdentity;
    final fe0 bus;
    final CallbackHolder callbacks;
    private final Context context;
    private final int defaultOkHttpMaxRequests;
    private b03 gson;
    private final MessengerApi messengerApi;
    private OpsMetricTracker opsMetricTracker;
    private final RateLimiter rateLimiter;
    private final Store<State> store;
    final UserIdentity userIdentity;
    final ee5 httpClient = new ee5();
    private final Callback<Void> emptyCallback = new Callback<Void>() { // from class: io.intercom.android.sdk.api.Api.4
        @Override // retrofit2.Callback
        public void onFailure(Call<Void> call, Throwable th) {
        }

        @Override // retrofit2.Callback
        public void onResponse(Call<Void> call, Response<Void> response) {
        }
    };

    public Api(Context context, AppIdentity appIdentity, UserIdentity userIdentity, fe0 fe0Var, ee5 ee5Var, MessengerApi messengerApi, CallbackHolder callbackHolder, RateLimiter rateLimiter, Store<State> store, Provider<AppConfig> provider, b03 b03Var, OpsMetricTracker opsMetricTracker) {
        this.context = context;
        this.appIdentity = appIdentity;
        this.userIdentity = userIdentity;
        this.bus = fe0Var;
        this.messengerApi = messengerApi;
        this.callbacks = callbackHolder;
        this.rateLimiter = rateLimiter;
        this.store = store;
        this.appConfigProvider = provider;
        this.gson = b03Var;
        this.opsMetricTracker = opsMetricTracker;
        this.apiHttpClient = ee5Var;
        this.defaultOkHttpMaxRequests = ee5Var.o().i();
        updateMaxRequests();
    }

    private void addCarouselCreatedViaParam(Map<String, Object> map, boolean z) {
        String str;
        if (z) {
            str = CAROUSEL_PROGRAMMATIC;
        } else {
            str = CAROUSEL_AUTOMATIC;
        }
        map.put(CAROUSEL_CREATED_VIA, str);
    }

    private Map<String, Object> baseNewConversationParams() {
        HashMap hashMap = new HashMap();
        hashMap.put("app_id", this.appIdentity.appId());
        hashMap.put(USER, this.userIdentity.toMap());
        addSecureHash(hashMap);
        return hashMap;
    }

    private Map<String, Object> createBaseReplyParams() {
        HashMap hashMap = new HashMap();
        hashMap.put("app_id", this.appIdentity.appId());
        hashMap.put("type", USER);
        hashMap.put("message_type", "comment");
        hashMap.put(USER, this.userIdentity.toMap());
        addSecureHash(hashMap);
        return hashMap;
    }

    private Map<String, Object> generateUpdateUserParams(UserUpdateRequest userUpdateRequest) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put(DEVICE_DATA, DeviceData.generateDeviceData(this.context));
        hashMap.put(NEW_SESSION, Boolean.valueOf(userUpdateRequest.isNewSession()));
        hashMap.put(SENT_FROM_BACKGROUND, Boolean.valueOf(userUpdateRequest.isSentFromBackground()));
        hashMap.put(USER_ATTRIBUTES, userUpdateRequest.getAttributes());
        hashMap.put(CAROUSEL_VISIBLE, Boolean.valueOf(isCarouselVisible()));
        addSecureHash(hashMap);
        return hashMap;
    }

    private boolean isCarouselVisible() {
        return !Carousel.NULL.equals(((OverlayState) this.store.select(Selectors.OVERLAY)).carousel());
    }

    public static boolean isUserNotFound(ErrorObject errorObject, Map map) {
        if (errorObject.hasErrorBody() && errorObject.getStatusCode() == 404 && map != null && map.get(UserIdentity.INTERCOM_ID) != null && map.size() > 1) {
            try {
                if (new JSONObject(errorObject.getErrorBody()).getJSONArray("errors").getJSONObject(0).getString("code").equals("not_found")) {
                    return true;
                }
            } catch (Exception unused) {
                TWIG.internal("Could not parse error response");
            }
        }
        return false;
    }

    private void logBackgroundDisabledError() {
        TWIG.e("Your request was not sent because the app is in the background. Please contact Intercom to enable background requests.", new Object[0]);
    }

    private boolean shouldStopBackgroundRequest(boolean z) {
        if (z && this.appConfigProvider.get().backgroundRequestsDisabled()) {
            return true;
        }
        return false;
    }

    private Map<String, Object> statsSystemParams(String str, String str2) {
        Map<String, Object> statsSystemParams = statsSystemParams(str);
        statsSystemParams.put(SCREEN_ID, str2);
        return statsSystemParams;
    }

    public void addConversationQuickReply(String str, Part part, String str2, int i, String str3) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        String id = part.getId();
        if (!part.isInitialMessage()) {
            hashMap.put("quick_reply_part_id", id);
        }
        hashMap.put("reply_option_uuid", str2);
        addSecureHash(hashMap);
        this.messengerApi.addConversationQuickReply(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.callbacks.replyCallback(i, false, str3, str));
    }

    public void addConversationRatingRemark(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("remark", str2);
        addSecureHash(hashMap);
        this.messengerApi.addConversationRatingRemark(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.callbacks.loggingCallback("adding remark to conversation"));
    }

    public void addSecureHash(Map<String, Object> map) {
        String hmac = this.userIdentity.getHmac();
        if (!TextUtils.isEmpty(hmac)) {
            map.put(HMAC, hmac);
        }
    }

    public void fetchCarousel(String str) {
        Map<String, ? extends Object> map = this.userIdentity.toMap();
        addSecureHash(map);
        this.messengerApi.getCarousel(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(this.callbacks.getCarouselCallback(str));
    }

    public void fetchDefaultGifs(Callback<GifResponse> callback) {
        this.messengerApi.getGifs(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(Collections.emptyMap())).enqueue(callback);
    }

    public void fetchGifs(String str, Callback<GifResponse> callback) {
        this.messengerApi.getGifs(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(Collections.singletonMap("query", str))).enqueue(callback);
    }

    public void fetchSheet(HashMap<String, Object> hashMap, Callback<Sheet.Builder> callback) {
        HashMap hashMap2 = new HashMap();
        hashMap2.put(USER, this.userIdentity.toMap());
        addSecureHash(hashMap2);
        hashMap2.putAll(hashMap);
        this.messengerApi.getSheet(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap2)).enqueue(callback);
    }

    public void getConversation(String str, String str2) {
        Map<String, ? extends Object> map = this.userIdentity.toMap();
        addSecureHash(map);
        this.messengerApi.getConversation(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(this.callbacks.conversationCallback(str2));
    }

    public void getInbox() {
        Map<String, ? extends Object> map = this.userIdentity.toMap();
        map.put("per_page", "20");
        addSecureHash(map);
        this.messengerApi.getConversations(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(this.callbacks.inboxCallback());
    }

    public void getInboxBefore(long j) {
        Map<String, ? extends Object> map = this.userIdentity.toMap();
        map.put("before", String.valueOf(j));
        map.put("per_page", "20");
        addSecureHash(map);
        this.messengerApi.getConversations(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(this.callbacks.inboxCallback());
    }

    public void getLink(String str, Callback<LinkResponse.Builder> callback) {
        Map<String, ? extends Object> map = this.userIdentity.toMap();
        addSecureHash(map);
        this.messengerApi.getLink(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(callback);
    }

    public void getUnreadConversations() {
        Map<String, ? extends Object> map = this.userIdentity.toMap();
        map.put("per_page", "20");
        addSecureHash(map);
        this.messengerApi.getUnreadConversations(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(this.callbacks.unreadCallback());
    }

    public void getVideo(String str, kg0 kg0Var) {
        this.httpClient.a(new di6.a().s(str).b()).d(kg0Var);
    }

    public void hitTrackingUrl(String str) {
        this.httpClient.a(new di6.a().s(str).b()).d(new kg0() { // from class: io.intercom.android.sdk.api.Api.3
            @Override // o.kg0
            public void onFailure(ig0 ig0Var, IOException iOException) {
                Api.TWIG.internal("Tracking Url", "Failed tracking url request");
            }

            @Override // o.kg0
            public void onResponse(ig0 ig0Var, gk6 gk6Var) {
                Api.TWIG.internal("Tracking Url", "success");
                gk6Var.a().close();
            }
        });
    }

    @VisibleForTesting
    public boolean isIdle() {
        if (this.apiHttpClient.o().l() == 0) {
            return true;
        }
        return false;
    }

    @VisibleForTesting
    public boolean isSynchronous() {
        if (this.apiHttpClient.o().i() == 1) {
            return true;
        }
        return false;
    }

    public void logEvent(String str, Map<String, ?> map) {
        if (this.rateLimiter.isLimited()) {
            this.rateLimiter.logError();
            return;
        }
        Boolean bool = (Boolean) this.store.select(Selectors.APP_IS_BACKGROUNDED);
        if (shouldStopBackgroundRequest(bool.booleanValue())) {
            logBackgroundDisabledError();
            return;
        }
        this.rateLimiter.recordRequest();
        HashMap hashMap = new HashMap();
        hashMap.put(DbParams.KEY_CHANNEL_EVENT_NAME, str);
        if (!map.isEmpty()) {
            hashMap.put(TtmlNode.TAG_METADATA, map);
        }
        Map<String, Object> hashMap2 = new HashMap<>();
        hashMap2.put(NotificationCompat.CATEGORY_EVENT, hashMap);
        hashMap2.put(SENT_FROM_BACKGROUND, bool);
        hashMap2.put(USER, this.userIdentity.toMap());
        hashMap2.put(CAROUSEL_VISIBLE, Boolean.valueOf(isCarouselVisible()));
        addSecureHash(hashMap2);
        this.messengerApi.logEvent(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap2)).enqueue(this.callbacks.logEventCallback());
    }

    public void markCarouselActionButtonTapped(String str, String str2, boolean z) {
        Map<String, ? extends Object> statsSystemParams = statsSystemParams(str, str2);
        addCarouselCreatedViaParam(statsSystemParams, z);
        this.messengerApi.markCarouselActionButtonTapped(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(statsSystemParams)).enqueue(this.emptyCallback);
    }

    public void markCarouselAsCompleted(String str, boolean z) {
        Map<String, ? extends Object> statsSystemParams = statsSystemParams(str);
        addCarouselCreatedViaParam(statsSystemParams, z);
        this.messengerApi.markCarouselAsCompleted(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(statsSystemParams)).enqueue(this.emptyCallback);
    }

    public void markCarouselAsDismissed(String str, boolean z) {
        Map<String, ? extends Object> statsSystemParams = statsSystemParams(str);
        addCarouselCreatedViaParam(statsSystemParams, z);
        this.messengerApi.markCarouselAsDismissed(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(statsSystemParams)).enqueue(this.emptyCallback);
    }

    public void markCarouselScreenViewed(String str, String str2, boolean z) {
        Map<String, ? extends Object> statsSystemParams = statsSystemParams(str, str2);
        addCarouselCreatedViaParam(statsSystemParams, z);
        this.messengerApi.markCarouselScreenViewed(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(statsSystemParams)).enqueue(this.emptyCallback);
    }

    public void markConversationAsDismissed(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("conversation_ids", new String[]{str});
        addSecureHash(hashMap);
        this.messengerApi.markAsDismissed(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.emptyCallback);
    }

    public void markConversationAsRead(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put("app_id", this.appIdentity.appId());
        hashMap.put(USER, this.userIdentity.toMap());
        addSecureHash(hashMap);
        this.messengerApi.markAsRead(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.emptyCallback);
    }

    public void markPermissionGranted(String str, String str2, boolean z) {
        Map<String, ? extends Object> statsSystemParams = statsSystemParams(str, str2);
        addCarouselCreatedViaParam(statsSystemParams, z);
        this.messengerApi.markPermissionGranted(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(statsSystemParams)).enqueue(this.emptyCallback);
    }

    public void markPushAsOpened(String str) {
        this.messengerApi.markPushAsOpened(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(statsSystemParams(str))).enqueue(this.emptyCallback);
    }

    public void rateConversation(String str, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("rating_index", Integer.valueOf(i));
        addSecureHash(hashMap);
        this.messengerApi.rateConversation(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.callbacks.loggingCallback("conversation rating"));
    }

    public void reactToConversation(String str, int i) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("reaction_index", Integer.valueOf(i));
        addSecureHash(hashMap);
        this.messengerApi.reactToConversation(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.callbacks.loggingCallback("add reaction to conversation"));
    }

    public void reactToLink(String str, @Nullable String str2, int i, boolean z) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("article_content_id", str2);
        hashMap.put("reaction_index", Integer.valueOf(i));
        hashMap.put("allow_auto_responses", Boolean.valueOf(z));
        addSecureHash(hashMap);
        this.messengerApi.reactToLink(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.callbacks.loggingCallback("add reaction to link"));
    }

    public void recordInteractions(String str, String[] strArr) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("interactions", strArr);
        addSecureHash(hashMap);
        this.messengerApi.recordInteractions(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.emptyCallback);
    }

    public void removeDeviceToken(String str, UserIdentity userIdentity) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, userIdentity.toMap());
        hashMap.put(DEVICE_TOKEN, str);
        addSecureHash(hashMap);
        this.messengerApi.deleteDeviceToken(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.emptyCallback);
    }

    public void replyToConversation(String str, List<Block.Builder> list, int i, String str2, boolean z) {
        Map<String, ? extends Object> createBaseReplyParams = createBaseReplyParams();
        createBaseReplyParams.put("blocks", list);
        this.messengerApi.replyToConversation(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(createBaseReplyParams)).enqueue(this.callbacks.replyCallback(i, z, str2, str));
    }

    @VisibleForTesting
    public void retriableUpdateUser(Map<String, Object> map) {
        retriableUpdateUser(map, this.userIdentity.getFingerprint());
    }

    public void satisfyOperatorCondition(String str, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("transition_id", str2);
        addSecureHash(hashMap);
        this.messengerApi.satisfyCondition(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.emptyCallback);
    }

    public void sendErrorReport(ErrorReport errorReport) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("error_report", errorReport);
        addSecureHash(hashMap);
        this.messengerApi.reportError(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.callbacks.loggingCallback("report error"));
    }

    public void sendMetrics(List<MetricObject> list, List<OpsMetricObject> list2, Callback<Void> callback) {
        HashMap hashMap = new HashMap();
        hashMap.put("metrics", list);
        hashMap.put("op_metrics", list2);
        this.messengerApi.sendMetrics(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(callback);
    }

    public void setDeviceToken(String str) {
        Map<String, Object> generateDeviceData = DeviceData.generateDeviceData(this.context);
        generateDeviceData.put(DEVICE_TOKEN, str);
        Map<String, Object> hashMap = new HashMap<>();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put(DEVICE_DATA, generateDeviceData);
        addSecureHash(hashMap);
        this.messengerApi.setDeviceToken(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.emptyCallback);
    }

    @VisibleForTesting
    public void setIdleCallback(Runnable runnable) {
        this.apiHttpClient.o().m(runnable);
    }

    public void startNewConversation(List<Block.Builder> list, int i, String str, List<Suggestion> list2, @Nullable String str2, ArticleStatsArguments articleStatsArguments) {
        Map<String, ? extends Object> baseNewConversationParams = baseNewConversationParams();
        baseNewConversationParams.put("blocks", list);
        baseNewConversationParams.put(MetricTracker.Object.COMPOSER_SUGGESTIONS, this.gson.x(list2));
        if (str2 != null) {
            baseNewConversationParams.put("bot_intro", str2);
        }
        if (!articleStatsArguments.getArticleId().isEmpty()) {
            baseNewConversationParams.put("article_id", articleStatsArguments.getArticleId());
        }
        if (articleStatsArguments.isFromSearchBrowse()) {
            baseNewConversationParams.put(ConstantsKt.KEY_ARTICLE_SOURCE, "search_browse");
        }
        this.messengerApi.startNewConversation(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(baseNewConversationParams)).enqueue(this.callbacks.newConversationCallback(i, str));
    }

    public void submitForm(String str, String str2, String str3, Object obj, String str4) {
        Map<String, Object> map = this.userIdentity.toMap();
        addSecureHash(map);
        HashMap hashMap = new HashMap();
        hashMap.put("conversation_part_id", str2);
        hashMap.put("identifier", str3);
        hashMap.put("value", obj);
        hashMap.put("type", str4);
        map.put("form_params", hashMap);
        this.messengerApi.submitForm(str, MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(this.callbacks.submitFormCallback(str2, str3));
    }

    public void submitSheet(String str, Map<String, Object> map, Callback<Void> callback) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        addSecureHash(hashMap);
        hashMap.put("uri", str);
        hashMap.put("sheet_values", map);
        this.messengerApi.submitSheet(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(callback);
    }

    public void triggerInboundCustomBot(Part part, String str, int i, String str2) {
        HashMap hashMap = new HashMap();
        hashMap.put(USER, this.userIdentity.toMap());
        hashMap.put("id", str);
        hashMap.put("client_assigned_uuid", str2);
        addSecureHash(hashMap);
        this.messengerApi.triggerInboundConversation(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(this.callbacks.triggeredInboundBotCallback(i, part.getId()));
    }

    public void updateMaxRequests() {
        int i;
        if (this.userIdentity.hasIntercomId()) {
            i = this.defaultOkHttpMaxRequests;
        } else {
            i = 1;
        }
        ln1 o2 = this.apiHttpClient.o();
        if (o2.i() != i) {
            o2.n(i);
        }
    }

    public void updateUser(UserUpdateRequest userUpdateRequest) {
        if (!userUpdateRequest.isInternalUpdate()) {
            if (this.rateLimiter.isLimited()) {
                this.rateLimiter.logError();
                return;
            } else if (shouldStopBackgroundRequest(userUpdateRequest.isSentFromBackground())) {
                logBackgroundDisabledError();
                return;
            } else {
                this.rateLimiter.recordRequest();
            }
        }
        retriableUpdateUser(generateUpdateUserParams(userUpdateRequest));
    }

    public void uploadFile(final GalleryImage galleryImage, final int i, final String str, final UploadingImageCache uploadingImageCache, final UploadProgressListener uploadProgressListener, final Context context) {
        final String fileName = galleryImage.getFileName();
        final String mimeType = galleryImage.getMimeType();
        Map<String, Object> hashMap = new HashMap<>();
        HashMap hashMap2 = new HashMap();
        hashMap2.put("original_filename", fileName);
        hashMap2.put("size_in_bytes", Integer.valueOf(galleryImage.getFileSize()));
        hashMap2.put("content_type", mimeType);
        hashMap2.put("width", Integer.valueOf(galleryImage.getImageWidth()));
        hashMap2.put("height", Integer.valueOf(galleryImage.getImageHeight()));
        hashMap.put(UPLOAD, hashMap2);
        hashMap.put(USER, this.userIdentity.toMap());
        addSecureHash(hashMap);
        this.messengerApi.uploadFile(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(hashMap)).enqueue(new BaseCallback<Upload.Builder>() { // from class: io.intercom.android.sdk.api.Api.2
            @Override // io.intercom.android.sdk.api.BaseCallback
            public void logFailure(String str2, ErrorObject errorObject) {
                super.logFailure("Upload failed", errorObject);
            }

            @Override // io.intercom.android.sdk.api.BaseCallback
            public void onError(ErrorObject errorObject) {
                Api.this.bus.post(new UploadFailedEvent(i, str));
            }

            @Override // io.intercom.android.sdk.api.BaseCallback
            public void onSuccess(Upload.Builder builder) {
                final Upload build = builder.build();
                uploadingImageCache.put(build.getPublicUrl(), galleryImage);
                Api.this.httpClient.a(new di6.a().s(build.getUploadDestination()).k(new jy4.a().f(jy4.k).a("key", build.getKey()).a("acl", build.getAcl()).a("Content-Type", build.getContentType()).a("AWSAccessKeyId", build.getAwsAccessKey()).a("policy", build.getPolicy()).a("signature", build.getSignature()).a("success_action_status", build.getSuccessActionStatus()).b("file", fileName, new ProgressRequestBody(fp4.h(mimeType), galleryImage, context.getContentResolver(), uploadProgressListener)).e()).b()).d(new kg0() { // from class: io.intercom.android.sdk.api.Api.2.1
                    @Override // o.kg0
                    public void onFailure(ig0 ig0Var, IOException iOException) {
                        Twig twig = Api.TWIG;
                        twig.e("Upload failed: " + iOException.getMessage(), new Object[0]);
                        AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                        Api.this.bus.post(new UploadFailedEvent(i, str));
                    }

                    @Override // o.kg0
                    public void onResponse(ig0 ig0Var, gk6 gk6Var) {
                        Api.TWIG.internal("API Success", "Successfully uploaded");
                        if (!gk6Var.isSuccessful()) {
                            Api.TWIG.e("Upload failed: request body " + gk6Var.a(), new Object[0]);
                            AnonymousClass2 anonymousClass2 = AnonymousClass2.this;
                            Api.this.bus.post(new UploadFailedEvent(i, str));
                        } else {
                            AnonymousClass2 anonymousClass22 = AnonymousClass2.this;
                            fe0 fe0Var = Api.this.bus;
                            Upload upload = build;
                            long fileSize = galleryImage.getFileSize();
                            AnonymousClass2 anonymousClass23 = AnonymousClass2.this;
                            fe0Var.post(new UploadEvent(upload, fileSize, i, str));
                        }
                        gk6Var.a().close();
                    }
                });
                Api.TWIG.internal("API Success", "Successfully uploaded");
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void retriableUpdateUser(final Map<String, Object> map, final String str) {
        this.messengerApi.updateUser(MessengerApiHelper.INSTANCE.optionsMapToRequestBody(map)).enqueue(new BaseCallback<UpdateUserResponse.Builder>() { // from class: io.intercom.android.sdk.api.Api.1
            @Override // io.intercom.android.sdk.api.BaseCallback
            public void logFailure(String str2, ErrorObject errorObject) {
                super.logFailure("Failed to register or update user", errorObject);
            }

            @Override // io.intercom.android.sdk.api.BaseCallback
            public void onError(ErrorObject errorObject) {
                Map map2 = (Map) map.get(Api.USER);
                if (Api.isUserNotFound(errorObject, map2)) {
                    map2.remove(UserIdentity.INTERCOM_ID);
                    map.put(Api.USER, map2);
                    Api.this.retriableUpdateUser(map, str);
                }
            }

            @Override // io.intercom.android.sdk.api.BaseCallback
            public void onSuccess(UpdateUserResponse.Builder builder) {
                if (str.equals(Api.this.userIdentity.getFingerprint())) {
                    Api.TWIG.i("Successfully registered or updated user", new Object[0]);
                    Api.this.callbacks.unreadCallback().onSuccess(builder);
                    UpdateUserResponse build = builder.build();
                    Api.this.store.dispatch(Actions.teamPresenceUpdated(build.getTeamPresence()));
                    Api.this.store.dispatch(Actions.composerSuggestionsUpdated(build.getComposerSuggestions()));
                    Api.this.store.dispatch(Actions.carouselUpdated(build.getCarousel()));
                    Api.this.store.dispatch(Actions.botIntroUpdated(build.getBotIntro()));
                    Api.this.opsMetricTracker.trackEvent(OpsMetricTracker.FINISH, OpsMetricTracker.TIME_TO_COMPLETE_PING);
                }
            }
        });
    }

    private Map<String, Object> statsSystemParams(String str) {
        HashMap hashMap = new HashMap();
        hashMap.put(INSTANCE_ID, str);
        hashMap.put(USER, this.userIdentity.toMap());
        addSecureHash(hashMap);
        return hashMap;
    }
}
