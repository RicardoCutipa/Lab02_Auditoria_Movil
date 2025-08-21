package com.snaptube.premium.search.model;

import java.io.Serializable;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import o.cr3;
import o.dd8;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\u0018\u0000 \u001f2\u00020\u0001:\u0001 B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J!\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tR$\u0010\n\u001a\u0004\u0018\u00010\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR*\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0011\u0018\u00010\u00108\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\"\u0010\u0019\u001a\u00020\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006!"}, d2 = {"Lcom/snaptube/premium/search/model/FilterData;", "Ljava/io/Serializable;", "<init>", "()V", "", "skipKey", "Lcom/snaptube/premium/search/model/FilterOption;", "filterOption", "getSelectedFilter", "(Ljava/lang/String;Lcom/snaptube/premium/search/model/FilterOption;)Ljava/lang/String;", "title", "Ljava/lang/String;", "getTitle", "()Ljava/lang/String;", "setTitle", "(Ljava/lang/String;)V", "", "Lcom/snaptube/premium/search/model/Filter;", "filters", "Ljava/util/List;", "getFilters", "()Ljava/util/List;", "setFilters", "(Ljava/util/List;)V", "", "from", "I", "getFrom", "()I", "setFrom", "(I)V", "Companion", "a", "search-plugin-lib_release"}, k = 1, mv = {1, 8, 0})
@SourceDebugExtension({"SMAP\nFilter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 Filter.kt\ncom/snaptube/premium/search/model/FilterData\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,57:1\n1855#2:58\n1855#2,2:59\n1856#2:61\n*S KotlinDebug\n*F\n+ 1 Filter.kt\ncom/snaptube/premium/search/model/FilterData\n*L\n25#1:58\n32#1:59,2\n25#1:61\n*E\n"})
/* loaded from: classes4.dex */
public final class FilterData implements Serializable {
    @NotNull
    public static final a Companion = new a(null);
    public static final int FROM_WEB_API = 1;
    public static final int FROM_YOUTUBE_API = 2;
    @Nullable
    private List<Filter> filters;
    private int from = 1;
    @Nullable
    private String title;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    @Nullable
    public final List<Filter> getFilters() {
        return this.filters;
    }

    public final int getFrom() {
        return this.from;
    }

    @Nullable
    public final String getSelectedFilter(@Nullable String str, @NotNull FilterOption filterOption) {
        cr3.f(filterOption, "filterOption");
        List<Filter> list = this.filters;
        if (list != null) {
            HashMap hashMap = new HashMap();
            for (Filter filter : list) {
                if (cr3.a(filter.getTitle(), str) && filterOption.getSelected()) {
                    hashMap.put(filter.getTitle(), filterOption.getName());
                } else {
                    List<FilterOption> filterOptions = filter.getFilterOptions();
                    if (filterOptions != null) {
                        for (FilterOption filterOption2 : filterOptions) {
                            if (filterOption2.getSelected()) {
                                hashMap.put(filter.getTitle(), filterOption2.getName());
                            }
                        }
                        dd8 dd8Var = dd8.a;
                    }
                }
            }
            return hashMap.toString();
        }
        return null;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    public final void setFilters(@Nullable List<Filter> list) {
        this.filters = list;
    }

    public final void setFrom(int i) {
        this.from = i;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }
}
