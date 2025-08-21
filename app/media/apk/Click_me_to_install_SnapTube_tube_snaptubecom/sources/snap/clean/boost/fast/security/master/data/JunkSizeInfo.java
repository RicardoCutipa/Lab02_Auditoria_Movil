package snap.clean.boost.fast.security.master.data;

import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.TypeConverters;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@TypeConverters({GarbageType.a.class})
@Keep
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001e\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR \u0010\t\u001a\u0004\u0018\u00010\n8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, d2 = {"Lsnap/clean/boost/fast/security/master/data/JunkSizeInfo;", "", "()V", "junkSize", "", "getJunkSize", "()J", "setJunkSize", "(J)V", "junkType", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "getJunkType", "()Lsnap/clean/boost/fast/security/master/data/GarbageType;", "setJunkType", "(Lsnap/clean/boost/fast/security/master/data/GarbageType;)V", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "lib-core_release"}, k = 1, mv = {1, 7, 1}, xi = 48)
/* loaded from: classes5.dex */
public final class JunkSizeInfo {
    @ColumnInfo(name = "junk_size")
    private long junkSize;
    @ColumnInfo(name = "junk_type")
    @Nullable
    private GarbageType junkType;
    @ColumnInfo(name = MBridgeConstans.DYNAMIC_VIEW_WX_PATH)
    @Nullable
    private String path;

    public final long getJunkSize() {
        return this.junkSize;
    }

    @Nullable
    public final GarbageType getJunkType() {
        return this.junkType;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    public final void setJunkSize(long j) {
        this.junkSize = j;
    }

    public final void setJunkType(@Nullable GarbageType garbageType) {
        this.junkType = garbageType;
    }

    public final void setPath(@Nullable String str) {
        this.path = str;
    }
}
