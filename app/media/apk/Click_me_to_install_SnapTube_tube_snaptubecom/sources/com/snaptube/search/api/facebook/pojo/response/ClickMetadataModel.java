package com.snaptube.search.api.facebook.pojo.response;

import androidx.annotation.Keep;
import com.google.gson.annotations.SerializedName;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import kotlin.Metadata;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Keep
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005HÆ\u0003J!\u0010\u0011\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0005HÖ\u0001R \u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR \u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Lcom/snaptube/search/api/facebook/pojo/response/ClickMetadataModel;", "", "payload", "Lcom/snaptube/search/api/facebook/pojo/response/Payload;", IntentUtil.KEY_SNAPTUBE_VIDEO_ID, "", "(Lcom/snaptube/search/api/facebook/pojo/response/Payload;Ljava/lang/String;)V", "getPayload", "()Lcom/snaptube/search/api/facebook/pojo/response/Payload;", "setPayload", "(Lcom/snaptube/search/api/facebook/pojo/response/Payload;)V", "getVideoId", "()Ljava/lang/String;", "setVideoId", "(Ljava/lang/String;)V", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes4.dex */
public final class ClickMetadataModel {
    @SerializedName("payload")
    @Nullable
    private Payload payload;
    @SerializedName("video_id")
    @Nullable
    private String videoId;

    public ClickMetadataModel() {
        this(null, null, 3, null);
    }

    public static /* synthetic */ ClickMetadataModel copy$default(ClickMetadataModel clickMetadataModel, Payload payload, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            payload = clickMetadataModel.payload;
        }
        if ((i & 2) != 0) {
            str = clickMetadataModel.videoId;
        }
        return clickMetadataModel.copy(payload, str);
    }

    @Nullable
    public final Payload component1() {
        return this.payload;
    }

    @Nullable
    public final String component2() {
        return this.videoId;
    }

    @NotNull
    public final ClickMetadataModel copy(@Nullable Payload payload, @Nullable String str) {
        return new ClickMetadataModel(payload, str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof ClickMetadataModel) {
            ClickMetadataModel clickMetadataModel = (ClickMetadataModel) obj;
            return cr3.a(this.payload, clickMetadataModel.payload) && cr3.a(this.videoId, clickMetadataModel.videoId);
        }
        return false;
    }

    @Nullable
    public final Payload getPayload() {
        return this.payload;
    }

    @Nullable
    public final String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        Payload payload = this.payload;
        int hashCode = (payload == null ? 0 : payload.hashCode()) * 31;
        String str = this.videoId;
        return hashCode + (str != null ? str.hashCode() : 0);
    }

    public final void setPayload(@Nullable Payload payload) {
        this.payload = payload;
    }

    public final void setVideoId(@Nullable String str) {
        this.videoId = str;
    }

    @NotNull
    public String toString() {
        Payload payload = this.payload;
        String str = this.videoId;
        return "ClickMetadataModel(payload=" + payload + ", videoId=" + str + ")";
    }

    public ClickMetadataModel(@Nullable Payload payload, @Nullable String str) {
        this.payload = payload;
        this.videoId = str;
    }

    public /* synthetic */ ClickMetadataModel(Payload payload, String str, int i, nf1 nf1Var) {
        this((i & 1) != 0 ? null : payload, (i & 2) != 0 ? null : str);
    }
}
