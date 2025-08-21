package com.wandoujia.feedback.model;

import androidx.annotation.Keep;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0005J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J!\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0003HÖ\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0007¨\u0006\u0014"}, d2 = {"Lcom/wandoujia/feedback/model/FileSelectItem;", "", MBridgeConstans.DYNAMIC_VIEW_WX_PATH, "", "type", "(Ljava/lang/String;Ljava/lang/String;)V", "getPath", "()Ljava/lang/String;", "setPath", "(Ljava/lang/String;)V", "getType", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FileSelectItem {
    @Nullable
    private String path;
    @Nullable
    private final String type;

    public FileSelectItem(@Nullable String str, @Nullable String str2) {
        this.path = str;
        this.type = str2;
    }

    public static /* synthetic */ FileSelectItem copy$default(FileSelectItem fileSelectItem, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = fileSelectItem.path;
        }
        if ((i & 2) != 0) {
            str2 = fileSelectItem.type;
        }
        return fileSelectItem.copy(str, str2);
    }

    @Nullable
    public final String component1() {
        return this.path;
    }

    @Nullable
    public final String component2() {
        return this.type;
    }

    @NotNull
    public final FileSelectItem copy(@Nullable String str, @Nullable String str2) {
        return new FileSelectItem(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof FileSelectItem) {
            FileSelectItem fileSelectItem = (FileSelectItem) obj;
            return cr3.a(this.path, fileSelectItem.path) && cr3.a(this.type, fileSelectItem.type);
        }
        return false;
    }

    @Nullable
    public final String getPath() {
        return this.path;
    }

    @Nullable
    public final String getType() {
        return this.type;
    }

    public int hashCode() {
        String str = this.path;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.type;
        return hashCode + (str2 != null ? str2.hashCode() : 0);
    }

    public final void setPath(@Nullable String str) {
        this.path = str;
    }

    @NotNull
    public String toString() {
        String str = this.path;
        String str2 = this.type;
        return "FileSelectItem(path=" + str + ", type=" + str2 + ")";
    }

    public /* synthetic */ FileSelectItem(String str, String str2, int i, nf1 nf1Var) {
        this(str, (i & 2) != 0 ? "" : str2);
    }
}
