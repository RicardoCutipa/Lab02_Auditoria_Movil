package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import io.intercom.android.sdk.models.carousel.AppearanceType;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b1\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0089\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0012J\u000b\u00103\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\tHÆ\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u000eHÆ\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000bHÆ\u0003J\u008d\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000bHÆ\u0001J\u0013\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010B\u001a\u00020CHÖ\u0001J\t\u0010D\u001a\u00020\u0003HÖ\u0001R \u0010\u0011\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\u001c\u0010\n\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0014\"\u0004\b\u0018\u0010\u0016R \u0010\u0010\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R \u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR \u0010\b\u001a\u0004\u0018\u00010\t8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010$\"\u0004\b%\u0010&R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\u0014\"\u0004\b(\u0010\u0016R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u001c\"\u0004\b*\u0010\u001eR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b+\u0010\u001c\"\u0004\b,\u0010\u001eR \u0010\r\u001a\u0004\u0018\u00010\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b1\u0010\u001c\"\u0004\b2\u0010\u001e¨\u0006E"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/MetaData;", "", "typeName", "", "overrideUrl", "videoOverrideUrl", "story", "Lcom/snaptube/search/api/facebook/pojo/response/MetaDataStory;", "photoImage", "Lcom/snaptube/search/api/facebook/pojo/response/ProfilePicture;", AppearanceType.IMAGE, "Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;", "url", "videoGridRenderer", "Lcom/snaptube/search/api/facebook/pojo/response/VideoAttachmentGridRenderer;", "thumbnailImage", "largeShareImage", "croppedImage", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/MetaDataStory;Lcom/snaptube/search/api/facebook/pojo/response/ProfilePicture;Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/VideoAttachmentGridRenderer;Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;)V", "getCroppedImage", "()Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;", "setCroppedImage", "(Lcom/snaptube/search/api/facebook/pojo/response/ThumbnailImage;)V", "getImage", "setImage", "getLargeShareImage", "setLargeShareImage", "getOverrideUrl", "()Ljava/lang/String;", "setOverrideUrl", "(Ljava/lang/String;)V", "getPhotoImage", "()Lcom/snaptube/search/api/facebook/pojo/response/ProfilePicture;", "setPhotoImage", "(Lcom/snaptube/search/api/facebook/pojo/response/ProfilePicture;)V", "getStory", "()Lcom/snaptube/search/api/facebook/pojo/response/MetaDataStory;", "setStory", "(Lcom/snaptube/search/api/facebook/pojo/response/MetaDataStory;)V", "getThumbnailImage", "setThumbnailImage", "getTypeName", "setTypeName", "getUrl", "setUrl", "getVideoGridRenderer", "()Lcom/snaptube/search/api/facebook/pojo/response/VideoAttachmentGridRenderer;", "setVideoGridRenderer", "(Lcom/snaptube/search/api/facebook/pojo/response/VideoAttachmentGridRenderer;)V", "getVideoOverrideUrl", "setVideoOverrideUrl", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class MetaData {
    @SerializedName("cropped_image")
    @Nullable
    private ThumbnailImage croppedImage;
    @Nullable
    private ThumbnailImage image;
    @SerializedName("large_share_image")
    @Nullable
    private ThumbnailImage largeShareImage;
    @SerializedName("override_url")
    @Nullable
    private String overrideUrl;
    @SerializedName("photo_image")
    @Nullable
    private ProfilePicture photoImage;
    @Nullable
    private MetaDataStory story;
    @Nullable
    private ThumbnailImage thumbnailImage;
    @SerializedName("__typename")
    @Nullable
    private String typeName;
    @Nullable
    private String url;
    @SerializedName("video_grid_renderer")
    @Nullable
    private VideoAttachmentGridRenderer videoGridRenderer;
    @SerializedName("video_override_url")
    @Nullable
    private String videoOverrideUrl;

    public MetaData() {
        this(null, null, null, null, null, null, null, null, null, null, null, 2047, null);
    }

    @Nullable
    public final String component1() {
        return this.typeName;
    }

    @Nullable
    public final ThumbnailImage component10() {
        return this.largeShareImage;
    }

    @Nullable
    public final ThumbnailImage component11() {
        return this.croppedImage;
    }

    @Nullable
    public final String component2() {
        return this.overrideUrl;
    }

    @Nullable
    public final String component3() {
        return this.videoOverrideUrl;
    }

    @Nullable
    public final MetaDataStory component4() {
        return this.story;
    }

    @Nullable
    public final ProfilePicture component5() {
        return this.photoImage;
    }

    @Nullable
    public final ThumbnailImage component6() {
        return this.image;
    }

    @Nullable
    public final String component7() {
        return this.url;
    }

    @Nullable
    public final VideoAttachmentGridRenderer component8() {
        return this.videoGridRenderer;
    }

    @Nullable
    public final ThumbnailImage component9() {
        return this.thumbnailImage;
    }

    @NotNull
    public final MetaData copy(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable MetaDataStory metaDataStory, @Nullable ProfilePicture profilePicture, @Nullable ThumbnailImage thumbnailImage, @Nullable String str4, @Nullable VideoAttachmentGridRenderer videoAttachmentGridRenderer, @Nullable ThumbnailImage thumbnailImage2, @Nullable ThumbnailImage thumbnailImage3, @Nullable ThumbnailImage thumbnailImage4) {
        return new MetaData(str, str2, str3, metaDataStory, profilePicture, thumbnailImage, str4, videoAttachmentGridRenderer, thumbnailImage2, thumbnailImage3, thumbnailImage4);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof MetaData) {
            MetaData metaData = (MetaData) obj;
            return cr3.a(this.typeName, metaData.typeName) && cr3.a(this.overrideUrl, metaData.overrideUrl) && cr3.a(this.videoOverrideUrl, metaData.videoOverrideUrl) && cr3.a(this.story, metaData.story) && cr3.a(this.photoImage, metaData.photoImage) && cr3.a(this.image, metaData.image) && cr3.a(this.url, metaData.url) && cr3.a(this.videoGridRenderer, metaData.videoGridRenderer) && cr3.a(this.thumbnailImage, metaData.thumbnailImage) && cr3.a(this.largeShareImage, metaData.largeShareImage) && cr3.a(this.croppedImage, metaData.croppedImage);
        }
        return false;
    }

    @Nullable
    public final ThumbnailImage getCroppedImage() {
        return this.croppedImage;
    }

    @Nullable
    public final ThumbnailImage getImage() {
        return this.image;
    }

    @Nullable
    public final ThumbnailImage getLargeShareImage() {
        return this.largeShareImage;
    }

    @Nullable
    public final String getOverrideUrl() {
        return this.overrideUrl;
    }

    @Nullable
    public final ProfilePicture getPhotoImage() {
        return this.photoImage;
    }

    @Nullable
    public final MetaDataStory getStory() {
        return this.story;
    }

    @Nullable
    public final ThumbnailImage getThumbnailImage() {
        return this.thumbnailImage;
    }

    @Nullable
    public final String getTypeName() {
        return this.typeName;
    }

    @Nullable
    public final String getUrl() {
        return this.url;
    }

    @Nullable
    public final VideoAttachmentGridRenderer getVideoGridRenderer() {
        return this.videoGridRenderer;
    }

    @Nullable
    public final String getVideoOverrideUrl() {
        return this.videoOverrideUrl;
    }

    public int hashCode() {
        String str = this.typeName;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.overrideUrl;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.videoOverrideUrl;
        int hashCode3 = (hashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        MetaDataStory metaDataStory = this.story;
        int hashCode4 = (hashCode3 + (metaDataStory == null ? 0 : metaDataStory.hashCode())) * 31;
        ProfilePicture profilePicture = this.photoImage;
        int hashCode5 = (hashCode4 + (profilePicture == null ? 0 : profilePicture.hashCode())) * 31;
        ThumbnailImage thumbnailImage = this.image;
        int hashCode6 = (hashCode5 + (thumbnailImage == null ? 0 : thumbnailImage.hashCode())) * 31;
        String str4 = this.url;
        int hashCode7 = (hashCode6 + (str4 == null ? 0 : str4.hashCode())) * 31;
        VideoAttachmentGridRenderer videoAttachmentGridRenderer = this.videoGridRenderer;
        int hashCode8 = (hashCode7 + (videoAttachmentGridRenderer == null ? 0 : videoAttachmentGridRenderer.hashCode())) * 31;
        ThumbnailImage thumbnailImage2 = this.thumbnailImage;
        int hashCode9 = (hashCode8 + (thumbnailImage2 == null ? 0 : thumbnailImage2.hashCode())) * 31;
        ThumbnailImage thumbnailImage3 = this.largeShareImage;
        int hashCode10 = (hashCode9 + (thumbnailImage3 == null ? 0 : thumbnailImage3.hashCode())) * 31;
        ThumbnailImage thumbnailImage4 = this.croppedImage;
        return hashCode10 + (thumbnailImage4 != null ? thumbnailImage4.hashCode() : 0);
    }

    public final void setCroppedImage(@Nullable ThumbnailImage thumbnailImage) {
        this.croppedImage = thumbnailImage;
    }

    public final void setImage(@Nullable ThumbnailImage thumbnailImage) {
        this.image = thumbnailImage;
    }

    public final void setLargeShareImage(@Nullable ThumbnailImage thumbnailImage) {
        this.largeShareImage = thumbnailImage;
    }

    public final void setOverrideUrl(@Nullable String str) {
        this.overrideUrl = str;
    }

    public final void setPhotoImage(@Nullable ProfilePicture profilePicture) {
        this.photoImage = profilePicture;
    }

    public final void setStory(@Nullable MetaDataStory metaDataStory) {
        this.story = metaDataStory;
    }

    public final void setThumbnailImage(@Nullable ThumbnailImage thumbnailImage) {
        this.thumbnailImage = thumbnailImage;
    }

    public final void setTypeName(@Nullable String str) {
        this.typeName = str;
    }

    public final void setUrl(@Nullable String str) {
        this.url = str;
    }

    public final void setVideoGridRenderer(@Nullable VideoAttachmentGridRenderer videoAttachmentGridRenderer) {
        this.videoGridRenderer = videoAttachmentGridRenderer;
    }

    public final void setVideoOverrideUrl(@Nullable String str) {
        this.videoOverrideUrl = str;
    }

    @NotNull
    public String toString() {
        String str = this.typeName;
        String str2 = this.overrideUrl;
        String str3 = this.videoOverrideUrl;
        MetaDataStory metaDataStory = this.story;
        ProfilePicture profilePicture = this.photoImage;
        ThumbnailImage thumbnailImage = this.image;
        String str4 = this.url;
        VideoAttachmentGridRenderer videoAttachmentGridRenderer = this.videoGridRenderer;
        ThumbnailImage thumbnailImage2 = this.thumbnailImage;
        ThumbnailImage thumbnailImage3 = this.largeShareImage;
        ThumbnailImage thumbnailImage4 = this.croppedImage;
        return "MetaData(typeName=" + str + ", overrideUrl=" + str2 + ", videoOverrideUrl=" + str3 + ", story=" + metaDataStory + ", photoImage=" + profilePicture + ", image=" + thumbnailImage + ", url=" + str4 + ", videoGridRenderer=" + videoAttachmentGridRenderer + ", thumbnailImage=" + thumbnailImage2 + ", largeShareImage=" + thumbnailImage3 + ", croppedImage=" + thumbnailImage4 + ")";
    }

    public MetaData(@Nullable String str, @Nullable String str2, @Nullable String str3, @Nullable MetaDataStory metaDataStory, @Nullable ProfilePicture profilePicture, @Nullable ThumbnailImage thumbnailImage, @Nullable String str4, @Nullable VideoAttachmentGridRenderer videoAttachmentGridRenderer, @Nullable ThumbnailImage thumbnailImage2, @Nullable ThumbnailImage thumbnailImage3, @Nullable ThumbnailImage thumbnailImage4) {
        this.typeName = str;
        this.overrideUrl = str2;
        this.videoOverrideUrl = str3;
        this.story = metaDataStory;
        this.photoImage = profilePicture;
        this.image = thumbnailImage;
        this.url = str4;
        this.videoGridRenderer = videoAttachmentGridRenderer;
        this.thumbnailImage = thumbnailImage2;
        this.largeShareImage = thumbnailImage3;
        this.croppedImage = thumbnailImage4;
    }

    public /* synthetic */ MetaData(String str, String str2, String str3, MetaDataStory metaDataStory, ProfilePicture profilePicture, ThumbnailImage thumbnailImage, String str4, VideoAttachmentGridRenderer videoAttachmentGridRenderer, ThumbnailImage thumbnailImage2, ThumbnailImage thumbnailImage3, ThumbnailImage thumbnailImage4, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : str3, (i & 8) != 0 ? null : metaDataStory, (i & 16) != 0 ? null : profilePicture, (i & 32) != 0 ? null : thumbnailImage, (i & 64) != 0 ? null : str4, (i & 128) != 0 ? null : videoAttachmentGridRenderer, (i & 256) != 0 ? null : thumbnailImage2, (i & 512) != 0 ? null : thumbnailImage3, (i & 1024) == 0 ? thumbnailImage4 : null);
    }
}
