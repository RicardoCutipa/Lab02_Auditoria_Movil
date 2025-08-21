package o;

import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.search.api.ins.model.InsSearchResult;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.GET;
import retrofit2.http.HeaderMap;
import retrofit2.http.Query;
@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001JQ\u0010\u000b\u001a\u00020\n2\b\b\u0001\u0010\u0003\u001a\u00020\u00022\u0014\b\u0001\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\u00042\b\b\u0003\u0010\u0006\u001a\u00020\u00022\b\b\u0003\u0010\b\u001a\u00020\u00072\b\b\u0003\u0010\t\u001a\u00020\u0002H§@ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"}, d2 = {"Lo/an3;", "", "", "query", "", Format.Fields.HEADERS, "context", "", "includeReel", "searchSurface", "Lcom/snaptube/search/api/ins/model/InsSearchResult;", "a", "(Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public interface an3 {

    /* loaded from: classes4.dex */
    public static final class a {
        public static /* synthetic */ Object a(an3 an3Var, String str, Map map, String str2, boolean z, String str3, Continuation continuation, int i, Object obj) {
            boolean z2;
            if (obj == null) {
                if ((i & 4) != 0) {
                    str2 = "blended";
                }
                String str4 = str2;
                if ((i & 8) != 0) {
                    z2 = true;
                } else {
                    z2 = z;
                }
                if ((i & 16) != 0) {
                    str3 = "web_top_search";
                }
                return an3Var.a(str, map, str4, z2, str3, continuation);
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: search");
        }
    }

    @GET("/api/v1/web/search/topsearch/")
    @Nullable
    Object a(@NotNull @Query("query") String str, @HeaderMap @NotNull Map<String, String> map, @NotNull @Query("context") String str2, @Query("include_reel") boolean z, @NotNull @Query("search_surface") String str3, @NotNull Continuation<? super InsSearchResult> continuation);
}
