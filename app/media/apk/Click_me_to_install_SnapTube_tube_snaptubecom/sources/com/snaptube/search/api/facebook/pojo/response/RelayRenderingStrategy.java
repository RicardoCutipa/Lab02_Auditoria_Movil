package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u0007HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001a\u001a\u00020\u001bHÖ\u0001J\t\u0010\u001c\u001a\u00020\u0003HÖ\u0001R\u001e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0000\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012¨\u0006\u001d"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/RelayRenderingStrategy;", "", "typeName", "", "viewMode", "Lcom/snaptube/search/api/facebook/pojo/response/ViewModel;", "resultRenderingStrategies", "", "(Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/ViewModel;Ljava/util/List;)V", "getResultRenderingStrategies", "()Ljava/util/List;", "getTypeName", "()Ljava/lang/String;", "setTypeName", "(Ljava/lang/String;)V", "getViewMode", "()Lcom/snaptube/search/api/facebook/pojo/response/ViewModel;", "setViewMode", "(Lcom/snaptube/search/api/facebook/pojo/response/ViewModel;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class RelayRenderingStrategy {
    @SerializedName("result_rendering_strategies")
    @Nullable
    private final List<RelayRenderingStrategy> resultRenderingStrategies;
    @SerializedName("__typename")
    @Nullable
    private String typeName;
    @SerializedName("view_model")
    @Nullable
    private ViewModel viewMode;

    public RelayRenderingStrategy() {
        this(null, null, null, 7, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ RelayRenderingStrategy copy$default(RelayRenderingStrategy relayRenderingStrategy, String str, ViewModel viewModel, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            str = relayRenderingStrategy.typeName;
        }
        if ((i & 2) != 0) {
            viewModel = relayRenderingStrategy.viewMode;
        }
        if ((i & 4) != 0) {
            list = relayRenderingStrategy.resultRenderingStrategies;
        }
        return relayRenderingStrategy.copy(str, viewModel, list);
    }

    @Nullable
    public final String component1() {
        return this.typeName;
    }

    @Nullable
    public final ViewModel component2() {
        return this.viewMode;
    }

    @Nullable
    public final List<RelayRenderingStrategy> component3() {
        return this.resultRenderingStrategies;
    }

    @NotNull
    public final RelayRenderingStrategy copy(@Nullable String str, @Nullable ViewModel viewModel, @Nullable List<RelayRenderingStrategy> list) {
        return new RelayRenderingStrategy(str, viewModel, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof RelayRenderingStrategy) {
            RelayRenderingStrategy relayRenderingStrategy = (RelayRenderingStrategy) obj;
            return cr3.a(this.typeName, relayRenderingStrategy.typeName) && cr3.a(this.viewMode, relayRenderingStrategy.viewMode) && cr3.a(this.resultRenderingStrategies, relayRenderingStrategy.resultRenderingStrategies);
        }
        return false;
    }

    @Nullable
    public final List<RelayRenderingStrategy> getResultRenderingStrategies() {
        return this.resultRenderingStrategies;
    }

    @Nullable
    public final String getTypeName() {
        return this.typeName;
    }

    @Nullable
    public final ViewModel getViewMode() {
        return this.viewMode;
    }

    public int hashCode() {
        String str = this.typeName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        ViewModel viewModel = this.viewMode;
        int hashCode2 = (hashCode + (viewModel == null ? 0 : viewModel.hashCode())) * 31;
        List<RelayRenderingStrategy> list = this.resultRenderingStrategies;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setTypeName(@Nullable String str) {
        this.typeName = str;
    }

    public final void setViewMode(@Nullable ViewModel viewModel) {
        this.viewMode = viewModel;
    }

    @NotNull
    public String toString() {
        String str = this.typeName;
        ViewModel viewModel = this.viewMode;
        List<RelayRenderingStrategy> list = this.resultRenderingStrategies;
        return "RelayRenderingStrategy(typeName=" + str + ", viewMode=" + viewModel + ", resultRenderingStrategies=" + list + ")";
    }

    public RelayRenderingStrategy(@Nullable String str, @Nullable ViewModel viewModel, @Nullable List<RelayRenderingStrategy> list) {
        this.typeName = str;
        this.viewMode = viewModel;
        this.resultRenderingStrategies = list;
    }

    public /* synthetic */ RelayRenderingStrategy(String str, ViewModel viewModel, List list, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : viewModel, (i & 4) != 0 ? null : list);
    }
}
