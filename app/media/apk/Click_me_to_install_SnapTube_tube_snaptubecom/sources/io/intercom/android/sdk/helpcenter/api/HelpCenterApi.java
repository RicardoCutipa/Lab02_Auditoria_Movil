package io.intercom.android.sdk.helpcenter.api;

import io.intercom.android.sdk.helpcenter.collections.HelpCenterCollection;
import io.intercom.android.sdk.helpcenter.search.HelpCenterArticleSearchResponse;
import io.intercom.android.sdk.helpcenter.sections.HelpCenterCollectionContent;
import io.intercom.android.sdk.helpcenter.utils.networking.NetworkResponse;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import o.dd8;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Path;
import retrofit2.http.Query;
@Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u00002\u00020\u0001J5\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0014\b\u0003\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ9\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00052\b\b\u0001\u0010\n\u001a\u00020\u00032\u0014\b\u0003\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\rJK\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u00060\u00052\b\b\u0001\u0010\u000e\u001a\u00020\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0014\b\u0003\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012Jc\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00052\b\b\u0001\u0010\u0013\u001a\u00020\u00032\b\b\u0001\u0010\u0015\u001a\u00020\u00142\b\b\u0001\u0010\u0016\u001a\u00020\u00032\b\b\u0003\u0010\u0018\u001a\u00020\u00172\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\u0014\b\u0003\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001c"}, d2 = {"Lio/intercom/android/sdk/helpcenter/api/HelpCenterApi;", "", "", "", "options", "Lio/intercom/android/sdk/helpcenter/utils/networking/NetworkResponse;", "", "Lio/intercom/android/sdk/helpcenter/collections/HelpCenterCollection;", "fetchCollectionList", "(Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "id", "Lio/intercom/android/sdk/helpcenter/sections/HelpCenterCollectionContent;", "fetchSectionsList", "(Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "searchPhrase", "articleSource", "Lio/intercom/android/sdk/helpcenter/search/HelpCenterArticleSearchResponse;", "searchForArticles", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "articleId", "", "reactionIndex", "articleContentId", "", "allowAutoResponses", "Lo/dd8;", "reactToArticle", "(Ljava/lang/String;ILjava/lang/String;ZLjava/lang/String;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public interface HelpCenterApi {

    @Metadata(k = 3, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object fetchCollectionList$default(HelpCenterApi helpCenterApi, Map map, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                Map<String, String> map2 = map;
                if ((i & 1) != 0) {
                    map2 = HelpCenterApiHelper.INSTANCE.addDefaultOptions();
                }
                return helpCenterApi.fetchCollectionList(map2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchCollectionList");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object fetchSectionsList$default(HelpCenterApi helpCenterApi, String str, Map map, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                Map<String, String> map2 = map;
                if ((i & 2) != 0) {
                    map2 = HelpCenterApiHelper.INSTANCE.addDefaultOptions();
                }
                return helpCenterApi.fetchSectionsList(str, map2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: fetchSectionsList");
        }

        public static /* synthetic */ Object reactToArticle$default(HelpCenterApi helpCenterApi, String str, int i, String str2, boolean z, String str3, Map map, Continuation continuation, int i2, Object obj) {
            boolean z2;
            String str4;
            Map<String, String> map2;
            if (obj == null) {
                if ((i2 & 8) != 0) {
                    z2 = false;
                } else {
                    z2 = z;
                }
                if ((i2 & 16) != 0) {
                    str4 = null;
                } else {
                    str4 = str3;
                }
                if ((i2 & 32) != 0) {
                    map2 = HelpCenterApiHelper.INSTANCE.addDefaultOptions();
                } else {
                    map2 = map;
                }
                return helpCenterApi.reactToArticle(str, i, str2, z2, str4, map2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: reactToArticle");
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Object searchForArticles$default(HelpCenterApi helpCenterApi, String str, String str2, Map map, Continuation continuation, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    str2 = null;
                }
                Map<String, String> map2 = map;
                if ((i & 4) != 0) {
                    map2 = HelpCenterApiHelper.INSTANCE.addDefaultOptions();
                }
                return helpCenterApi.searchForArticles(str, str2, map2, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: searchForArticles");
        }
    }

    @POST("help_center/collections")
    @Nullable
    Object fetchCollectionList(@Body @NotNull Map<String, String> map, @NotNull Continuation<? super NetworkResponse<? extends List<HelpCenterCollection>>> continuation);

    @POST("help_center/collections/{id}")
    @Nullable
    Object fetchSectionsList(@Path("id") @NotNull String str, @Body @NotNull Map<String, String> map, @NotNull Continuation<? super NetworkResponse<HelpCenterCollectionContent>> continuation);

    @POST("articles/{articleId}/react")
    @Nullable
    Object reactToArticle(@Path("articleId") @NotNull String str, @Query("reaction_index") int i, @NotNull @Query("article_content_id") String str2, @Query("allow_auto_responses") boolean z, @Nullable @Query("article_source") String str3, @Body @NotNull Map<String, String> map, @NotNull Continuation<? super NetworkResponse<dd8>> continuation);

    @POST("help_center/search")
    @Nullable
    Object searchForArticles(@NotNull @Query("phrase") String str, @Nullable @Query("article_source") String str2, @Body @NotNull Map<String, String> map, @NotNull Continuation<? super NetworkResponse<? extends List<HelpCenterArticleSearchResponse>>> continuation);
}
