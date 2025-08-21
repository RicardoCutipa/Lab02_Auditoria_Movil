package o;

import com.dayuwuxian.em.api.proto.FixedIconPagedList;
import com.dayuwuxian.em.api.proto.MiniBannerPagedList;
import com.dayuwuxian.em.api.proto.PresetWordPagedList;
import com.dayuwuxian.em.api.proto.TagPagedList;
import com.snaptube.ad.guardian.GuardianManager;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.GET;
import retrofit2.http.Query;
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J)\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\b\b\u0003\u0010\u0005\u001a\u00020\u0004H'¢\u0006\u0004\b\b\u0010\tJ\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u000b\u0010\fJ-\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u00062\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00022\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u000eH'¢\u0006\u0004\b\u0011\u0010\u0012J\u0015\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\u0006H'¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, d2 = {"Lo/k66;", "", "", "category", "", GuardianManager.COUNT, "Lrx/c;", "Lcom/dayuwuxian/em/api/proto/MiniBannerPagedList;", "e", "(Ljava/lang/String;I)Lrx/c;", "Lcom/dayuwuxian/em/api/proto/FixedIconPagedList;", com.snaptube.player_guide.c.a, "(Ljava/lang/String;)Lrx/c;", "query", "", "tagId", "Lcom/dayuwuxian/em/api/proto/TagPagedList;", "d", "(Ljava/lang/String;Ljava/lang/Long;)Lrx/c;", "Lcom/dayuwuxian/em/api/proto/PresetWordPagedList;", "b", "()Lrx/c;", "mixed_list_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public interface k66 {
    @GET("em-rosario-ops/presetWord")
    @NotNull
    rx.c<PresetWordPagedList> b();

    @GET("/em-rosario-ops/fixedIcon")
    @NotNull
    rx.c<FixedIconPagedList> c(@NotNull @Query("category") String str);

    @GET("/em-rosario-ops/tags/related")
    @NotNull
    rx.c<TagPagedList> d(@Nullable @Query("query") String str, @Nullable @Query("tagId") Long l);

    @GET("/em-rosario-ops/miniBanner")
    @NotNull
    rx.c<MiniBannerPagedList> e(@NotNull @Query("category") String str, @Query("count") int i);
}
