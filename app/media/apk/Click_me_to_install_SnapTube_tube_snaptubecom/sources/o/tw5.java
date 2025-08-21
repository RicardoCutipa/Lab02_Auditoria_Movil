package o;

import com.dayuwuxian.em.api.proto.PluginQueryResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import retrofit2.http.POST;
import retrofit2.http.Query;
@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u001f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Lo/tw5;", "", "", "currentPluginData", "Lrx/c;", "Lcom/dayuwuxian/em/api/proto/PluginQueryResult;", "a", "(Ljava/lang/String;)Lrx/c;", "mixed_list_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface tw5 {
    @POST("/v2/plugins/latest")
    @NotNull
    rx.c<PluginQueryResult> a(@NotNull @Query("data") String str);
}
