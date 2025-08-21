package com.snaptube.premium.search.model;

import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\"\u0010\u0003\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/snaptube/premium/search/model/Filter;", "Ljava/io/Serializable;", "()V", "filterOptions", "", "Lcom/snaptube/premium/search/model/FilterOption;", "getFilterOptions", "()Ljava/util/List;", "setFilterOptions", "(Ljava/util/List;)V", "title", "", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "search-plugin-lib_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class Filter implements Serializable {
    @Nullable
    private List<FilterOption> filterOptions;
    @Nullable
    private String title;

    @Nullable
    public final List<FilterOption> getFilterOptions() {
        return this.filterOptions;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setFilterOptions(@Nullable List<FilterOption> list) {
        this.filterOptions = list;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }
}
