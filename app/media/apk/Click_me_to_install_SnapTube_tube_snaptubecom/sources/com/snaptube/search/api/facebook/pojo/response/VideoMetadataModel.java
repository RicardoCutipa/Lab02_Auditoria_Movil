package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0006HÆ\u0003J-\u0010\u0015\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u001aHÖ\u0001J\t\u0010\u001b\u001a\u00020\u0003HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR \u0010\u0005\u001a\u0004\u0018\u00010\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011¨\u0006\u001c"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/VideoMetadataModel;", "", "relativeTimeString", "", "title", "videoOwnerProfile", "Lcom/snaptube/search/api/facebook/pojo/response/Profile;", "(Ljava/lang/String;Ljava/lang/String;Lcom/snaptube/search/api/facebook/pojo/response/Profile;)V", "getRelativeTimeString", "()Ljava/lang/String;", "setRelativeTimeString", "(Ljava/lang/String;)V", "getTitle", "setTitle", "getVideoOwnerProfile", "()Lcom/snaptube/search/api/facebook/pojo/response/Profile;", "setVideoOwnerProfile", "(Lcom/snaptube/search/api/facebook/pojo/response/Profile;)V", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class VideoMetadataModel {
    @SerializedName("relative_time_string")
    @Nullable
    private String relativeTimeString;
    @Nullable
    private String title;
    @SerializedName("video_owner_profile")
    @Nullable
    private Profile videoOwnerProfile;

    public VideoMetadataModel() {
        this(null, null, null, 7, null);
    }

    public static /* synthetic */ VideoMetadataModel copy$default(VideoMetadataModel videoMetadataModel, String str, String str2, Profile profile, int i, Object obj) {
        if ((i & 1) != 0) {
            str = videoMetadataModel.relativeTimeString;
        }
        if ((i & 2) != 0) {
            str2 = videoMetadataModel.title;
        }
        if ((i & 4) != 0) {
            profile = videoMetadataModel.videoOwnerProfile;
        }
        return videoMetadataModel.copy(str, str2, profile);
    }

    @Nullable
    public final String component1() {
        return this.relativeTimeString;
    }

    @Nullable
    public final String component2() {
        return this.title;
    }

    @Nullable
    public final Profile component3() {
        return this.videoOwnerProfile;
    }

    @NotNull
    public final VideoMetadataModel copy(@Nullable String str, @Nullable String str2, @Nullable Profile profile) {
        return new VideoMetadataModel(str, str2, profile);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof VideoMetadataModel) {
            VideoMetadataModel videoMetadataModel = (VideoMetadataModel) obj;
            return cr3.a(this.relativeTimeString, videoMetadataModel.relativeTimeString) && cr3.a(this.title, videoMetadataModel.title) && cr3.a(this.videoOwnerProfile, videoMetadataModel.videoOwnerProfile);
        }
        return false;
    }

    @Nullable
    public final String getRelativeTimeString() {
        return this.relativeTimeString;
    }

    @Nullable
    public final String getTitle() {
        return this.title;
    }

    @Nullable
    public final Profile getVideoOwnerProfile() {
        return this.videoOwnerProfile;
    }

    public int hashCode() {
        String str = this.relativeTimeString;
        int hashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.title;
        int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Profile profile = this.videoOwnerProfile;
        return hashCode2 + (profile != null ? profile.hashCode() : 0);
    }

    public final void setRelativeTimeString(@Nullable String str) {
        this.relativeTimeString = str;
    }

    public final void setTitle(@Nullable String str) {
        this.title = str;
    }

    public final void setVideoOwnerProfile(@Nullable Profile profile) {
        this.videoOwnerProfile = profile;
    }

    @NotNull
    public String toString() {
        String str = this.relativeTimeString;
        String str2 = this.title;
        Profile profile = this.videoOwnerProfile;
        return "VideoMetadataModel(relativeTimeString=" + str + ", title=" + str2 + ", videoOwnerProfile=" + profile + ")";
    }

    public VideoMetadataModel(@Nullable String str, @Nullable String str2, @Nullable Profile profile) {
        this.relativeTimeString = str;
        this.title = str2;
        this.videoOwnerProfile = profile;
    }

    public /* synthetic */ VideoMetadataModel(String str, String str2, Profile profile, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : profile);
    }
}
