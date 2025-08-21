package snap.clean.boost.fast.security.master.data;

import android.graphics.drawable.Drawable;
import androidx.annotation.Keep;
import androidx.room.ColumnInfo;
import androidx.room.Entity;
import androidx.room.Ignore;
import androidx.room.Index;
import androidx.room.PrimaryKey;
import androidx.room.TypeConverters;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.snaptube.extractor.pluginlib.models.Format;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import snap.clean.boost.fast.security.master.data.GarbageType;
@TypeConverters({GarbageType.a.class})
@Keep
@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b \n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010!\n\u0002\b\b\b\u0007\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00000\u0001:\u0001ZB\u0007¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0016\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0002\u0010\u0006J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0000H\u0096\u0002¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0000¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0017\u0010\u0018R$\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR$\u0010 \u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010\u0011\"\u0004\b#\u0010$R\"\u0010%\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R$\u0010+\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b+\u0010!\u001a\u0004\b,\u0010\u0011\"\u0004\b-\u0010$R$\u0010.\u001a\u0004\u0018\u00010\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b.\u0010!\u001a\u0004\b/\u0010\u0011\"\u0004\b0\u0010$R\"\u00101\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b1\u00103\"\u0004\b4\u00105R\"\u00106\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b6\u00102\u001a\u0004\b6\u00103\"\u0004\b7\u00105R\"\u00108\u001a\u00020\u00148\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b8\u00102\u001a\u0004\b8\u00103\"\u0004\b9\u00105R$\u0010;\u001a\u0004\u0018\u00010:8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010<\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R\"\u0010A\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bA\u0010B\u001a\u0004\bC\u0010\u0018\"\u0004\bD\u0010ER\"\u0010F\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bF\u0010&\u001a\u0004\bG\u0010(\"\u0004\bH\u0010*R$\u0010J\u001a\u0004\u0018\u00010I8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bJ\u0010K\u001a\u0004\bL\u0010M\"\u0004\bN\u0010OR$\u0010P\u001a\u0004\u0018\u00010\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010\u001b\u001a\u0004\bQ\u0010\u001d\"\u0004\bR\u0010\u001fR(\u0010T\u001a\b\u0012\u0004\u0012\u00020\u00000S8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010U\u001a\u0004\bV\u0010W\"\u0004\bX\u0010Y¨\u0006["}, d2 = {"Lsnap/clean/boost/fast/security/master/data/JunkInfo;", "", "<init>", "()V", "Lsnap/clean/boost/fast/security/master/data/JunkInfo$a;", "builder", "(Lsnap/clean/boost/fast/security/master/data/JunkInfo$a;)V", "another", "", "compareTo", "(Lsnap/clean/boost/fast/security/master/data/JunkInfo;)I", "junk", "Lo/dd8;", "addChild", "(Lsnap/clean/boost/fast/security/master/data/JunkInfo;)V", "", "toString", "()Ljava/lang/String;", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "hashCode", "()I", "", "junkId", "Ljava/lang/Long;", "getJunkId", "()Ljava/lang/Long;", "setJunkId", "(Ljava/lang/Long;)V", "junkName", "Ljava/lang/String;", "getJunkName", "setJunkName", "(Ljava/lang/String;)V", "junkSize", "J", "getJunkSize", "()J", "setJunkSize", "(J)V", "packageName", "getPackageName", "setPackageName", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "getPath", "setPath", "isCheck", "Z", "()Z", "setCheck", "(Z)V", "isChild", "setChild", "isVisible", "setVisible", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "junkType", "Lsnap/clean/boost/fast/security/master/data/GarbageType;", "getJunkType", "()Lsnap/clean/boost/fast/security/master/data/GarbageType;", "setJunkType", "(Lsnap/clean/boost/fast/security/master/data/GarbageType;)V", "filesCount", "I", "getFilesCount", "setFilesCount", "(I)V", Format.Fields.LAST_MODIFIED, "getLastModified", "setLastModified", "Landroid/graphics/drawable/Drawable;", "junkIcon", "Landroid/graphics/drawable/Drawable;", "getJunkIcon", "()Landroid/graphics/drawable/Drawable;", "setJunkIcon", "(Landroid/graphics/drawable/Drawable;)V", "parentId", "getParentId", "setParentId", "", "children", "Ljava/util/List;", "getChildren", "()Ljava/util/List;", "setChildren", "(Ljava/util/List;)V", "a", "lib-core_release"}, k = 1, mv = {1, 7, 1})
@Entity(indices = {@Index(unique = true, value = {MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "junk_type"})}, tableName = "junk_info")
/* loaded from: classes5.dex */
public final class JunkInfo implements Comparable<JunkInfo> {
    @Ignore
    @NotNull
    private List<JunkInfo> children;
    @ColumnInfo(name = "files_count")
    private int filesCount;
    @ColumnInfo(name = "is_check")
    private boolean isCheck;
    @ColumnInfo(name = "is_child")
    private boolean isChild;
    @ColumnInfo(name = "is_visible")
    private boolean isVisible;
    @Ignore
    @Nullable
    private Drawable junkIcon;
    @PrimaryKey(autoGenerate = true)
    @ColumnInfo(name = "junk_id")
    @Nullable
    private Long junkId;
    @ColumnInfo(name = "junk_name")
    @Nullable
    private String junkName;
    @ColumnInfo(name = "junk_size")
    private long junkSize;
    @ColumnInfo(name = "junk_type")
    @Nullable
    private GarbageType junkType;
    @ColumnInfo(name = "last_modified")
    private long lastModified;
    @ColumnInfo(name = CampaignEx.JSON_KEY_PACKAGE_NAME)
    @Nullable
    private String packageName;
    @ColumnInfo(name = "parent_id")
    @Nullable
    private Long parentId;
    @ColumnInfo(name = MBridgeConstans.DYNAMIC_VIEW_WX_PATH)
    @Nullable
    private String path;

    /* loaded from: classes5.dex */
    public static final class a {
        public String a;
        public long b;
        public String c;
        public String d;
        public boolean e;
        public boolean f;
        public boolean g;
        public GarbageType h;
        public int i;
        public Drawable j;
        public List k = new ArrayList();

        public final List a() {
            return this.k;
        }

        public final int b() {
            return this.i;
        }

        public final Drawable c() {
            return this.j;
        }

        public final String d() {
            return this.a;
        }

        public final long e() {
            return this.b;
        }

        public final GarbageType f() {
            return this.h;
        }

        public final String g() {
            return this.c;
        }

        public final String h() {
            return this.d;
        }

        public final boolean i() {
            return this.g;
        }

        public final boolean j() {
            return this.f;
        }

        public final boolean k() {
            return this.e;
        }
    }

    public JunkInfo() {
        this.isChild = true;
        this.children = new LinkedList();
    }

    public final void addChild(@NotNull JunkInfo junkInfo) {
        cr3.f(junkInfo, "junk");
        this.children.add(junkInfo);
    }

    public boolean equals(@Nullable Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!cr3.a(JunkInfo.class, cls)) {
            return false;
        }
        cr3.d(obj, "null cannot be cast to non-null type snap.clean.boost.fast.security.master.data.JunkInfo");
        JunkInfo junkInfo = (JunkInfo) obj;
        String str = this.path;
        if (str == null) {
            if (junkInfo.hashCode() == hashCode()) {
                return true;
            }
            return false;
        } else if (cr3.a(str, junkInfo.path) && this.junkType == junkInfo.junkType) {
            return true;
        } else {
            return false;
        }
    }

    @NotNull
    public final List<JunkInfo> getChildren() {
        return this.children;
    }

    public final int getFilesCount() {
        return this.filesCount;
    }

    @Nullable
    public final Drawable getJunkIcon() {
        return this.junkIcon;
    }

    @Nullable
    public final Long getJunkId() {
        return this.junkId;
    }

    @Nullable
    public final String getJunkName() {
        return this.junkName;
    }

    public final long getJunkSize() {
        return this.junkSize;
    }

    @Nullable
    public final GarbageType getJunkType() {
        return this.junkType;
    }

    public final long getLastModified() {
        return this.lastModified;
    }

    @Nullable
    public final String getPackageName() {
        return this.packageName;
    }

    @Nullable
    public final Long getParentId() {
        return this.parentId;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        int i;
        String str = this.path;
        if (str == null) {
            return super.hashCode();
        }
        int i2 = 0;
        if (str != null) {
            i = str.hashCode();
        } else {
            i = 0;
        }
        int i3 = i * 31;
        GarbageType garbageType = this.junkType;
        if (garbageType != null) {
            i2 = garbageType.hashCode();
        }
        return i3 + i2;
    }

    public final boolean isCheck() {
        return this.isCheck;
    }

    public final boolean isChild() {
        return this.isChild;
    }

    public final boolean isVisible() {
        return this.isVisible;
    }

    public final void setCheck(boolean z) {
        this.isCheck = z;
    }

    public final void setChild(boolean z) {
        this.isChild = z;
    }

    public final void setChildren(@NotNull List<JunkInfo> list) {
        cr3.f(list, "<set-?>");
        this.children = list;
    }

    public final void setFilesCount(int i) {
        this.filesCount = i;
    }

    public final void setJunkIcon(@Nullable Drawable drawable) {
        this.junkIcon = drawable;
    }

    public final void setJunkId(@Nullable Long l) {
        this.junkId = l;
    }

    public final void setJunkName(@Nullable String str) {
        this.junkName = str;
    }

    public final void setJunkSize(long j) {
        this.junkSize = j;
    }

    public final void setJunkType(@Nullable GarbageType garbageType) {
        this.junkType = garbageType;
    }

    public final void setLastModified(long j) {
        this.lastModified = j;
    }

    public final void setPackageName(@Nullable String str) {
        this.packageName = str;
    }

    public final void setParentId(@Nullable Long l) {
        this.parentId = l;
    }

    public final void setPath(@Nullable String str) {
        this.path = str;
    }

    public final void setVisible(boolean z) {
        this.isVisible = z;
    }

    @NotNull
    public String toString() {
        return "JunkInfo(junkId=" + this.junkId + ", junkName=" + this.junkName + ", junkSize=" + this.junkSize + ", packageName=" + this.packageName + ", path=" + this.path + ", isCheck=" + this.isCheck + ", isChild=" + this.isChild + ", isVisible=" + this.isVisible + ", junkType=" + this.junkType + ", filesCount=" + this.filesCount + ", junkIcon=" + this.junkIcon + ", parentId=" + this.parentId + ", children=" + this.children + ')';
    }

    @Override // java.lang.Comparable
    public int compareTo(@Nullable JunkInfo junkInfo) {
        if (junkInfo != null) {
            long j = this.junkSize;
            long j2 = junkInfo.junkSize;
            if (j <= j2) {
                return j < j2 ? -1 : 0;
            }
        }
        return 1;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public JunkInfo(@NotNull a aVar) {
        this();
        cr3.f(aVar, "builder");
        this.junkName = aVar.d();
        this.junkSize = aVar.e();
        this.packageName = aVar.g();
        this.path = aVar.h();
        this.isVisible = aVar.k();
        this.isChild = aVar.j();
        this.isCheck = aVar.i();
        this.junkType = aVar.f();
        this.filesCount = aVar.b();
        this.junkIcon = aVar.c();
        this.children = aVar.a();
    }
}
