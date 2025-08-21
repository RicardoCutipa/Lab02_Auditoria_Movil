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
@Metadata(d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\u0002\u0010\nJ\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0005HÆ\u0003J\u0011\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J=\u0010\u001d\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0001J\u0013\u0010\u001e\u001a\u00020\u001f2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010!\u001a\u00020\"HÖ\u0001J\t\u0010#\u001a\u00020$HÖ\u0001R \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001e\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\f\"\u0004\b\u0010\u0010\u000eR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014R&\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018¨\u0006%"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/AttachmentMetaData;", "", "media", "Lcom/snaptube/search/api/facebook/pojo/response/MetaData;", "allSubAttachMents", "Lcom/snaptube/search/api/facebook/pojo/response/AllSubAttachments;", "footerPhotosSubattachments", "styleInfos", "", "Lcom/snaptube/search/api/facebook/pojo/response/FBShortsShareAttachmentStyleInfo;", "(Lcom/snaptube/search/api/facebook/pojo/response/MetaData;Lcom/snaptube/search/api/facebook/pojo/response/AllSubAttachments;Lcom/snaptube/search/api/facebook/pojo/response/AllSubAttachments;Ljava/util/List;)V", "getAllSubAttachMents", "()Lcom/snaptube/search/api/facebook/pojo/response/AllSubAttachments;", "setAllSubAttachMents", "(Lcom/snaptube/search/api/facebook/pojo/response/AllSubAttachments;)V", "getFooterPhotosSubattachments", "setFooterPhotosSubattachments", "getMedia", "()Lcom/snaptube/search/api/facebook/pojo/response/MetaData;", "setMedia", "(Lcom/snaptube/search/api/facebook/pojo/response/MetaData;)V", "getStyleInfos", "()Ljava/util/List;", "setStyleInfos", "(Ljava/util/List;)V", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class AttachmentMetaData {
    @SerializedName("all_subattachments")
    @Nullable
    private AllSubAttachments allSubAttachMents;
    @SerializedName("footer_photos_subattachments")
    @NotNull
    private AllSubAttachments footerPhotosSubattachments;
    @Nullable
    private MetaData media;
    @SerializedName("style_infos")
    @Nullable
    private List<FBShortsShareAttachmentStyleInfo> styleInfos;

    public AttachmentMetaData(@Nullable MetaData metaData, @Nullable AllSubAttachments allSubAttachments, @NotNull AllSubAttachments allSubAttachments2, @Nullable List<FBShortsShareAttachmentStyleInfo> list) {
        cr3.f(allSubAttachments2, "footerPhotosSubattachments");
        this.media = metaData;
        this.allSubAttachMents = allSubAttachments;
        this.footerPhotosSubattachments = allSubAttachments2;
        this.styleInfos = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ AttachmentMetaData copy$default(AttachmentMetaData attachmentMetaData, MetaData metaData, AllSubAttachments allSubAttachments, AllSubAttachments allSubAttachments2, List list, int i, Object obj) {
        if ((i & 1) != 0) {
            metaData = attachmentMetaData.media;
        }
        if ((i & 2) != 0) {
            allSubAttachments = attachmentMetaData.allSubAttachMents;
        }
        if ((i & 4) != 0) {
            allSubAttachments2 = attachmentMetaData.footerPhotosSubattachments;
        }
        if ((i & 8) != 0) {
            list = attachmentMetaData.styleInfos;
        }
        return attachmentMetaData.copy(metaData, allSubAttachments, allSubAttachments2, list);
    }

    @Nullable
    public final MetaData component1() {
        return this.media;
    }

    @Nullable
    public final AllSubAttachments component2() {
        return this.allSubAttachMents;
    }

    @NotNull
    public final AllSubAttachments component3() {
        return this.footerPhotosSubattachments;
    }

    @Nullable
    public final List<FBShortsShareAttachmentStyleInfo> component4() {
        return this.styleInfos;
    }

    @NotNull
    public final AttachmentMetaData copy(@Nullable MetaData metaData, @Nullable AllSubAttachments allSubAttachments, @NotNull AllSubAttachments allSubAttachments2, @Nullable List<FBShortsShareAttachmentStyleInfo> list) {
        cr3.f(allSubAttachments2, "footerPhotosSubattachments");
        return new AttachmentMetaData(metaData, allSubAttachments, allSubAttachments2, list);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof AttachmentMetaData) {
            AttachmentMetaData attachmentMetaData = (AttachmentMetaData) obj;
            return cr3.a(this.media, attachmentMetaData.media) && cr3.a(this.allSubAttachMents, attachmentMetaData.allSubAttachMents) && cr3.a(this.footerPhotosSubattachments, attachmentMetaData.footerPhotosSubattachments) && cr3.a(this.styleInfos, attachmentMetaData.styleInfos);
        }
        return false;
    }

    @Nullable
    public final AllSubAttachments getAllSubAttachMents() {
        return this.allSubAttachMents;
    }

    @NotNull
    public final AllSubAttachments getFooterPhotosSubattachments() {
        return this.footerPhotosSubattachments;
    }

    @Nullable
    public final MetaData getMedia() {
        return this.media;
    }

    @Nullable
    public final List<FBShortsShareAttachmentStyleInfo> getStyleInfos() {
        return this.styleInfos;
    }

    public int hashCode() {
        MetaData metaData = this.media;
        int hashCode = (metaData == null ? 0 : metaData.hashCode()) * 31;
        AllSubAttachments allSubAttachments = this.allSubAttachMents;
        int hashCode2 = (((hashCode + (allSubAttachments == null ? 0 : allSubAttachments.hashCode())) * 31) + this.footerPhotosSubattachments.hashCode()) * 31;
        List<FBShortsShareAttachmentStyleInfo> list = this.styleInfos;
        return hashCode2 + (list != null ? list.hashCode() : 0);
    }

    public final void setAllSubAttachMents(@Nullable AllSubAttachments allSubAttachments) {
        this.allSubAttachMents = allSubAttachments;
    }

    public final void setFooterPhotosSubattachments(@NotNull AllSubAttachments allSubAttachments) {
        cr3.f(allSubAttachments, "<set-?>");
        this.footerPhotosSubattachments = allSubAttachments;
    }

    public final void setMedia(@Nullable MetaData metaData) {
        this.media = metaData;
    }

    public final void setStyleInfos(@Nullable List<FBShortsShareAttachmentStyleInfo> list) {
        this.styleInfos = list;
    }

    @NotNull
    public String toString() {
        MetaData metaData = this.media;
        AllSubAttachments allSubAttachments = this.allSubAttachMents;
        AllSubAttachments allSubAttachments2 = this.footerPhotosSubattachments;
        List<FBShortsShareAttachmentStyleInfo> list = this.styleInfos;
        return "AttachmentMetaData(media=" + metaData + ", allSubAttachMents=" + allSubAttachments + ", footerPhotosSubattachments=" + allSubAttachments2 + ", styleInfos=" + list + ")";
    }

    public /* synthetic */ AttachmentMetaData(MetaData metaData, AllSubAttachments allSubAttachments, AllSubAttachments allSubAttachments2, List list, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : metaData, (i & 2) != 0 ? null : allSubAttachments, allSubAttachments2, (i & 8) != 0 ? null : list);
    }
}
