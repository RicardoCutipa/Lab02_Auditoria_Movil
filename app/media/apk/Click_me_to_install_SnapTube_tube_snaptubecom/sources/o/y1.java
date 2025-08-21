package o;

import com.google.gson.annotations.SerializedName;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import java.util.Date;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u001a\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0000H\u0016¢\u0006\u0004\b\u0005\u0010\u0006R\u001a\u0010\t\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0007\u001a\u0004\b\b\u0010\u0004R\"\u0010\u0010\u001a\u00020\n8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lo/y1;", "", "", "toString", "()Ljava/lang/String;", "a", "()Lo/y1;", "Ljava/lang/String;", com.snaptube.player_guide.c.a, BidResponsed.KEY_TOKEN, "Ljava/util/Date;", "b", "Ljava/util/Date;", "()Ljava/util/Date;", "setExpires", "(Ljava/util/Date;)V", "expires", "account_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class y1 implements Cloneable {
    @SerializedName(BidResponsed.KEY_TOKEN)
    @NotNull
    private final String a;
    @SerializedName("expires")
    @NotNull
    private Date b;

    /* renamed from: a */
    public y1 clone() {
        Object clone = super.clone();
        cr3.d(clone, "null cannot be cast to non-null type com.snaptube.account.entity.AccessToken");
        y1 y1Var = (y1) clone;
        y1Var.b = new Date(this.b.getTime());
        return y1Var;
    }

    public final Date b() {
        return this.b;
    }

    public final String c() {
        return this.a;
    }

    public String toString() {
        String str = this.a;
        Date date = this.b;
        return "[token=" + str + ", expiresAt=" + date + "]";
    }
}
