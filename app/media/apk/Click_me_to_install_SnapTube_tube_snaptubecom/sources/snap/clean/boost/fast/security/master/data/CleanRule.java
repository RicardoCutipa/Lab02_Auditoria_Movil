package snap.clean.boost.fast.security.master.data;

import androidx.annotation.Keep;
import com.mbridge.msdk.MBridgeConstans;
import io.intercom.android.sdk.metrics.MetricTracker;
import kotlin.Metadata;
import net.pubnative.library.request.PubnativeAsset;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u0015\u0010\u0003\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0013\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\rX\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\u0013X\u0086D¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000bR\u0015\u0010\u0018\u001a\u0004\u0018\u00010\u0004¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0019\u0010\u0006R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u000b¨\u0006\u001c"}, d2 = {"Lsnap/clean/boost/fast/security/master/data/CleanRule;", "", "()V", "appJunkId", "", "getAppJunkId", "()Ljava/lang/Long;", "Ljava/lang/Long;", PubnativeAsset.DESCRIPTION, "", "getDescription", "()Ljava/lang/String;", "file", "", "getFile", "()Z", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "getPath", "priority", "", "getPriority", "()I", MetricTracker.Object.REACTION, "getReaction", "ruleId", "getRuleId", "type", "getType", "lib-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class CleanRule {
    @Nullable
    private final Long appJunkId;
    @Nullable
    private final String description;
    private final boolean file;
    @Nullable
    private final String path;
    private final int priority;
    @Nullable
    private final String reaction;
    @Nullable
    private final Long ruleId;
    @Nullable
    private final String type;

    @Nullable
    public final Long getAppJunkId() {
        return this.appJunkId;
    }

    @Nullable
    public final String getDescription() {
        return this.description;
    }

    public final boolean getFile() {
        return this.file;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    public final int getPriority() {
        return this.priority;
    }

    @Nullable
    public final String getReaction() {
        return this.reaction;
    }

    @Nullable
    public final Long getRuleId() {
        return this.ruleId;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }
}
