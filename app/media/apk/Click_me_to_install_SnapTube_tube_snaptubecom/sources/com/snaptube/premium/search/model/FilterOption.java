package com.snaptube.premium.search.model;

import com.snaptube.ads.mraid.SnapAdConstants;
import com.snaptube.extractor.pluginlib.models.Format;
import java.io.Serializable;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001c\u0010\t\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\f\"\u0004\b\u0011\u0010\u000eR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001a\u0010\u0015\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001a\u0010\u0018\u001a\u00020\u0019X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, d2 = {"Lcom/snaptube/premium/search/model/FilterOption;", "Ljava/io/Serializable;", "()V", "enabled", "", "getEnabled", "()Z", "setEnabled", "(Z)V", "name", "", "getName", "()Ljava/lang/String;", "setName", "(Ljava/lang/String;)V", SnapAdConstants.KEY_PARAMS, "getParams", "setParams", "removable", "getRemovable", "setRemovable", "selected", "getSelected", "setSelected", Format.Fields.TAG, "", "getTag", "()I", "setTag", "(I)V", "search-plugin-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class FilterOption implements Serializable {
    private boolean enabled;
    @Nullable
    private String name;
    @Nullable
    private String params;
    private boolean removable;
    private boolean selected;
    private int tag = -1;

    public final boolean getEnabled() {
        return this.enabled;
    }

    @Nullable
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getParams() {
        return this.params;
    }

    public final boolean getRemovable() {
        return this.removable;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    public final int getTag() {
        return this.tag;
    }

    public final void setEnabled(boolean z) {
        this.enabled = z;
    }

    public final void setName(@Nullable String str) {
        this.name = str;
    }

    public final void setParams(@Nullable String str) {
        this.params = str;
    }

    public final void setRemovable(boolean z) {
        this.removable = z;
    }

    public final void setSelected(boolean z) {
        this.selected = z;
    }

    public final void setTag(int i) {
        this.tag = i;
    }
}
