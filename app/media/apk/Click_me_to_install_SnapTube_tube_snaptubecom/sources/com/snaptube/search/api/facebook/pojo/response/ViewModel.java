package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.android.gms.common.Scopes;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b+\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bk\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012¢\u0006\u0002\u0010\u0013J\u000b\u00104\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u0011\u00107\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\tHÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\fHÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0010HÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0012HÆ\u0003Jo\u0010<\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012HÆ\u0001J\u0013\u0010=\u001a\u00020>2\b\u0010?\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010@\u001a\u00020AHÖ\u0001J\t\u0010B\u001a\u00020\u0003HÖ\u0001R \u0010\u000b\u001a\u0004\u0018\u00010\f8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R&\u0010\b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR \u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R \u0010\u000f\u001a\u0004\u0018\u00010\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u0010\u0011\u001a\u0004\u0018\u00010\u00128\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u00101\"\u0004\b2\u00103¨\u0006C"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/ViewModel;", "", "typeName", "", Scopes.PROFILE, "Lcom/snaptube/search/api/facebook/pojo/response/Profile;", "primaryTextEntities", "Lcom/snaptube/search/api/facebook/pojo/response/PrimaryTextEntities;", "metaSnippetConfigs", "", "Lcom/snaptube/search/api/facebook/pojo/response/SearchSnippetConfig;", "clickModel", "Lcom/snaptube/search/api/facebook/pojo/response/ClickModel;", "videoClickModel", "Lcom/snaptube/search/api/facebook/pojo/response/VideoClickModel;", "videoMetadataModel", "Lcom/snaptube/search/api/facebook/pojo/response/VideoMetadataModel;", "videoThumbnailModel", "Lcom/snaptube/search/api/facebook/pojo/response/VideoThumbnailModel;", "(Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/Profile;Lcom/snaptube/search/api/facebook/pojo/response/PrimaryTextEntities;Ljava/util/List;Lcom/snaptube/search/api/facebook/pojo/response/ClickModel;Lcom/snaptube/search/api/facebook/pojo/response/VideoClickModel;Lcom/snaptube/search/api/facebook/pojo/response/VideoMetadataModel;Lcom/snaptube/search/api/facebook/pojo/response/VideoThumbnailModel;)V", "getClickModel", "()Lcom/snaptube/search/api/facebook/pojo/response/ClickModel;", "setClickModel", "(Lcom/snaptube/search/api/facebook/pojo/response/ClickModel;)V", "getMetaSnippetConfigs", "()Ljava/util/List;", "setMetaSnippetConfigs", "(Ljava/util/List;)V", "getPrimaryTextEntities", "()Lcom/snaptube/search/api/facebook/pojo/response/PrimaryTextEntities;", "setPrimaryTextEntities", "(Lcom/snaptube/search/api/facebook/pojo/response/PrimaryTextEntities;)V", "getProfile", "()Lcom/snaptube/search/api/facebook/pojo/response/Profile;", "setProfile", "(Lcom/snaptube/search/api/facebook/pojo/response/Profile;)V", "getTypeName", "()Ljava/lang/String;", "setTypeName", "(Ljava/lang/String;)V", "getVideoClickModel", "()Lcom/snaptube/search/api/facebook/pojo/response/VideoClickModel;", "setVideoClickModel", "(Lcom/snaptube/search/api/facebook/pojo/response/VideoClickModel;)V", "getVideoMetadataModel", "()Lcom/snaptube/search/api/facebook/pojo/response/VideoMetadataModel;", "setVideoMetadataModel", "(Lcom/snaptube/search/api/facebook/pojo/response/VideoMetadataModel;)V", "getVideoThumbnailModel", "()Lcom/snaptube/search/api/facebook/pojo/response/VideoThumbnailModel;", "setVideoThumbnailModel", "(Lcom/snaptube/search/api/facebook/pojo/response/VideoThumbnailModel;)V", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ViewModel {
    @SerializedName("click_model")
    @Nullable
    private ClickModel clickModel;
    @SerializedName("meta_snippet_configs")
    @Nullable
    private List<SearchSnippetConfig> metaSnippetConfigs;
    @SerializedName("primary_snippet_text_with_entities")
    @Nullable
    private PrimaryTextEntities primaryTextEntities;
    @Nullable
    private Profile profile;
    @SerializedName("__typename")
    @Nullable
    private String typeName;
    @SerializedName("video_click_model")
    @Nullable
    private VideoClickModel videoClickModel;
    @SerializedName("video_metadata_model")
    @Nullable
    private VideoMetadataModel videoMetadataModel;
    @SerializedName("video_thumbnail_model")
    @Nullable
    private VideoThumbnailModel videoThumbnailModel;

    public ViewModel() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    @Nullable
    public final String component1() {
        return this.typeName;
    }

    @Nullable
    public final Profile component2() {
        return this.profile;
    }

    @Nullable
    public final PrimaryTextEntities component3() {
        return this.primaryTextEntities;
    }

    @Nullable
    public final List<SearchSnippetConfig> component4() {
        return this.metaSnippetConfigs;
    }

    @Nullable
    public final ClickModel component5() {
        return this.clickModel;
    }

    @Nullable
    public final VideoClickModel component6() {
        return this.videoClickModel;
    }

    @Nullable
    public final VideoMetadataModel component7() {
        return this.videoMetadataModel;
    }

    @Nullable
    public final VideoThumbnailModel component8() {
        return this.videoThumbnailModel;
    }

    @NotNull
    public final ViewModel copy(@Nullable String str, @Nullable Profile profile, @Nullable PrimaryTextEntities primaryTextEntities, @Nullable List<SearchSnippetConfig> list, @Nullable ClickModel clickModel, @Nullable VideoClickModel videoClickModel, @Nullable VideoMetadataModel videoMetadataModel, @Nullable VideoThumbnailModel videoThumbnailModel) {
        return new ViewModel(str, profile, primaryTextEntities, list, clickModel, videoClickModel, videoMetadataModel, videoThumbnailModel);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ViewModel) {
            ViewModel viewModel = (ViewModel) obj;
            return cr3.a(this.typeName, viewModel.typeName) && cr3.a(this.profile, viewModel.profile) && cr3.a(this.primaryTextEntities, viewModel.primaryTextEntities) && cr3.a(this.metaSnippetConfigs, viewModel.metaSnippetConfigs) && cr3.a(this.clickModel, viewModel.clickModel) && cr3.a(this.videoClickModel, viewModel.videoClickModel) && cr3.a(this.videoMetadataModel, viewModel.videoMetadataModel) && cr3.a(this.videoThumbnailModel, viewModel.videoThumbnailModel);
        }
        return false;
    }

    @Nullable
    public final ClickModel getClickModel() {
        return this.clickModel;
    }

    @Nullable
    public final List<SearchSnippetConfig> getMetaSnippetConfigs() {
        return this.metaSnippetConfigs;
    }

    @Nullable
    public final PrimaryTextEntities getPrimaryTextEntities() {
        return this.primaryTextEntities;
    }

    @Nullable
    public final Profile getProfile() {
        return this.profile;
    }

    @Nullable
    public final String getTypeName() {
        return this.typeName;
    }

    @Nullable
    public final VideoClickModel getVideoClickModel() {
        return this.videoClickModel;
    }

    @Nullable
    public final VideoMetadataModel getVideoMetadataModel() {
        return this.videoMetadataModel;
    }

    @Nullable
    public final VideoThumbnailModel getVideoThumbnailModel() {
        return this.videoThumbnailModel;
    }

    public int hashCode() {
        String str = this.typeName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        Profile profile = this.profile;
        int hashCode2 = (hashCode + (profile == null ? 0 : profile.hashCode())) * 31;
        PrimaryTextEntities primaryTextEntities = this.primaryTextEntities;
        int hashCode3 = (hashCode2 + (primaryTextEntities == null ? 0 : primaryTextEntities.hashCode())) * 31;
        List<SearchSnippetConfig> list = this.metaSnippetConfigs;
        int hashCode4 = (hashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        ClickModel clickModel = this.clickModel;
        int hashCode5 = (hashCode4 + (clickModel == null ? 0 : clickModel.hashCode())) * 31;
        VideoClickModel videoClickModel = this.videoClickModel;
        int hashCode6 = (hashCode5 + (videoClickModel == null ? 0 : videoClickModel.hashCode())) * 31;
        VideoMetadataModel videoMetadataModel = this.videoMetadataModel;
        int hashCode7 = (hashCode6 + (videoMetadataModel == null ? 0 : videoMetadataModel.hashCode())) * 31;
        VideoThumbnailModel videoThumbnailModel = this.videoThumbnailModel;
        return hashCode7 + (videoThumbnailModel != null ? videoThumbnailModel.hashCode() : 0);
    }

    public final void setClickModel(@Nullable ClickModel clickModel) {
        this.clickModel = clickModel;
    }

    public final void setMetaSnippetConfigs(@Nullable List<SearchSnippetConfig> list) {
        this.metaSnippetConfigs = list;
    }

    public final void setPrimaryTextEntities(@Nullable PrimaryTextEntities primaryTextEntities) {
        this.primaryTextEntities = primaryTextEntities;
    }

    public final void setProfile(@Nullable Profile profile) {
        this.profile = profile;
    }

    public final void setTypeName(@Nullable String str) {
        this.typeName = str;
    }

    public final void setVideoClickModel(@Nullable VideoClickModel videoClickModel) {
        this.videoClickModel = videoClickModel;
    }

    public final void setVideoMetadataModel(@Nullable VideoMetadataModel videoMetadataModel) {
        this.videoMetadataModel = videoMetadataModel;
    }

    public final void setVideoThumbnailModel(@Nullable VideoThumbnailModel videoThumbnailModel) {
        this.videoThumbnailModel = videoThumbnailModel;
    }

    @NotNull
    public String toString() {
        String str = this.typeName;
        Profile profile = this.profile;
        PrimaryTextEntities primaryTextEntities = this.primaryTextEntities;
        List<SearchSnippetConfig> list = this.metaSnippetConfigs;
        ClickModel clickModel = this.clickModel;
        VideoClickModel videoClickModel = this.videoClickModel;
        VideoMetadataModel videoMetadataModel = this.videoMetadataModel;
        VideoThumbnailModel videoThumbnailModel = this.videoThumbnailModel;
        return "ViewModel(typeName=" + str + ", profile=" + profile + ", primaryTextEntities=" + primaryTextEntities + ", metaSnippetConfigs=" + list + ", clickModel=" + clickModel + ", videoClickModel=" + videoClickModel + ", videoMetadataModel=" + videoMetadataModel + ", videoThumbnailModel=" + videoThumbnailModel + ")";
    }

    public ViewModel(@Nullable String str, @Nullable Profile profile, @Nullable PrimaryTextEntities primaryTextEntities, @Nullable List<SearchSnippetConfig> list, @Nullable ClickModel clickModel, @Nullable VideoClickModel videoClickModel, @Nullable VideoMetadataModel videoMetadataModel, @Nullable VideoThumbnailModel videoThumbnailModel) {
        this.typeName = str;
        this.profile = profile;
        this.primaryTextEntities = primaryTextEntities;
        this.metaSnippetConfigs = list;
        this.clickModel = clickModel;
        this.videoClickModel = videoClickModel;
        this.videoMetadataModel = videoMetadataModel;
        this.videoThumbnailModel = videoThumbnailModel;
    }

    public /* synthetic */ ViewModel(String str, Profile profile, PrimaryTextEntities primaryTextEntities, List list, ClickModel clickModel, VideoClickModel videoClickModel, VideoMetadataModel videoMetadataModel, VideoThumbnailModel videoThumbnailModel, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : profile, (i & 4) != 0 ? null : primaryTextEntities, (i & 8) != 0 ? null : list, (i & 16) != 0 ? null : clickModel, (i & 32) != 0 ? null : videoClickModel, (i & 64) != 0 ? null : videoMetadataModel, (i & 128) == 0 ? videoThumbnailModel : null);
    }
}
