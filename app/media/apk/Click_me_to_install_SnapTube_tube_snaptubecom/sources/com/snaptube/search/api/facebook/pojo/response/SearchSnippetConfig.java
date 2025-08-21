package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0003HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/SearchSnippetConfig;", "", "typeName", "", "textWithEntities", "Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;", "(Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;)V", "getTextWithEntities", "()Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;", "setTextWithEntities", "(Lcom/snaptube/search/api/facebook/pojo/response/TextWithEntities;)V", "getTypeName", "()Ljava/lang/String;", "setTypeName", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class SearchSnippetConfig {
    @SerializedName("text_with_entities")
    @Nullable
    private TextWithEntities textWithEntities;
    @SerializedName("__typename")
    @Nullable
    private String typeName;

    public SearchSnippetConfig() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ SearchSnippetConfig copy$default(SearchSnippetConfig searchSnippetConfig, String str, TextWithEntities textWithEntities, int i, Object obj) {
        if ((i & 1) != 0) {
            str = searchSnippetConfig.typeName;
        }
        if ((i & 2) != 0) {
            textWithEntities = searchSnippetConfig.textWithEntities;
        }
        return searchSnippetConfig.copy(str, textWithEntities);
    }

    @Nullable
    public final String component1() {
        return this.typeName;
    }

    @Nullable
    public final TextWithEntities component2() {
        return this.textWithEntities;
    }

    @NotNull
    public final SearchSnippetConfig copy(@Nullable String str, @Nullable TextWithEntities textWithEntities) {
        return new SearchSnippetConfig(str, textWithEntities);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof SearchSnippetConfig) {
            SearchSnippetConfig searchSnippetConfig = (SearchSnippetConfig) obj;
            return cr3.a(this.typeName, searchSnippetConfig.typeName) && cr3.a(this.textWithEntities, searchSnippetConfig.textWithEntities);
        }
        return false;
    }

    @Nullable
    public final TextWithEntities getTextWithEntities() {
        return this.textWithEntities;
    }

    @Nullable
    public final String getTypeName() {
        return this.typeName;
    }

    public int hashCode() {
        String str = this.typeName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        TextWithEntities textWithEntities = this.textWithEntities;
        return hashCode + (textWithEntities != null ? textWithEntities.hashCode() : 0);
    }

    public final void setTextWithEntities(@Nullable TextWithEntities textWithEntities) {
        this.textWithEntities = textWithEntities;
    }

    public final void setTypeName(@Nullable String str) {
        this.typeName = str;
    }

    @NotNull
    public String toString() {
        String str = this.typeName;
        TextWithEntities textWithEntities = this.textWithEntities;
        return "SearchSnippetConfig(typeName=" + str + ", textWithEntities=" + textWithEntities + ")";
    }

    public SearchSnippetConfig(@Nullable String str, @Nullable TextWithEntities textWithEntities) {
        this.typeName = str;
        this.textWithEntities = textWithEntities;
    }

    public /* synthetic */ SearchSnippetConfig(String str, TextWithEntities textWithEntities, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : textWithEntities);
    }
}
