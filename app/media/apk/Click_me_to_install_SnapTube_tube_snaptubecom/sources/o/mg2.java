package o;

import com.mbridge.msdk.mbbid.out.BidResponsed;
import com.wandoujia.feedback.model.UploadResult;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import retrofit2.http.Body;
import retrofit2.http.POST;
import retrofit2.http.Query;
@Metadata(d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J5\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\b\b\u0001\u0010\u0003\u001a\u00020\u00022\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u00022\b\b\u0001\u0010\u0005\u001a\u00020\u0002H'¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, d2 = {"Lo/mg2;", "", "", "fileName", BidResponsed.KEY_TOKEN, "filePath", "Lrx/c;", "Lcom/wandoujia/feedback/model/UploadResult;", "a", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lrx/c;", "feedback_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public interface mg2 {
    @POST("/api/v2/uploads.json")
    @NotNull
    rx.c<UploadResult> a(@NotNull @Query("filename") String str, @Nullable @Query("token") String str2, @Body @NotNull String str3);
}
