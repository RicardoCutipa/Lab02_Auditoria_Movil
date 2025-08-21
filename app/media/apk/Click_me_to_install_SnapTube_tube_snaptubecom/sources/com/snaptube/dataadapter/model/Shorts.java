package com.snaptube.dataadapter.model;

import java.util.List;
import lombok.NonNull;
/* loaded from: classes3.dex */
public class Shorts {
    private String entityId;
    @NonNull
    private ReelWatchEndpoint reelWatchEndpoint;
    private List<Thumbnail> thumbnails;
    private String title;
    private String viewCountText;

    /* loaded from: classes3.dex */
    public static class ShortsBuilder {
        private String entityId;
        private ReelWatchEndpoint reelWatchEndpoint;
        private List<Thumbnail> thumbnails;
        private String title;
        private String viewCountText;

        public Shorts build() {
            return new Shorts(this.entityId, this.viewCountText, this.title, this.thumbnails, this.reelWatchEndpoint);
        }

        public ShortsBuilder entityId(String str) {
            this.entityId = str;
            return this;
        }

        public ShortsBuilder reelWatchEndpoint(@NonNull ReelWatchEndpoint reelWatchEndpoint) {
            if (reelWatchEndpoint != null) {
                this.reelWatchEndpoint = reelWatchEndpoint;
                return this;
            }
            throw new NullPointerException("reelWatchEndpoint is marked non-null but is null");
        }

        public ShortsBuilder thumbnails(List<Thumbnail> list) {
            this.thumbnails = list;
            return this;
        }

        public ShortsBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.entityId;
            String str2 = this.viewCountText;
            String str3 = this.title;
            List<Thumbnail> list = this.thumbnails;
            ReelWatchEndpoint reelWatchEndpoint = this.reelWatchEndpoint;
            return "Shorts.ShortsBuilder(entityId=" + str + ", viewCountText=" + str2 + ", title=" + str3 + ", thumbnails=" + list + ", reelWatchEndpoint=" + reelWatchEndpoint + ")";
        }

        public ShortsBuilder viewCountText(String str) {
            this.viewCountText = str;
            return this;
        }
    }

    public Shorts(String str, String str2, String str3, List<Thumbnail> list, @NonNull ReelWatchEndpoint reelWatchEndpoint) {
        if (reelWatchEndpoint != null) {
            this.entityId = str;
            this.viewCountText = str2;
            this.title = str3;
            this.thumbnails = list;
            this.reelWatchEndpoint = reelWatchEndpoint;
            return;
        }
        throw new NullPointerException("reelWatchEndpoint is marked non-null but is null");
    }

    public static ShortsBuilder builder() {
        return new ShortsBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Shorts;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Shorts)) {
            return false;
        }
        Shorts shorts = (Shorts) obj;
        if (!shorts.canEqual(this)) {
            return false;
        }
        String entityId = getEntityId();
        String entityId2 = shorts.getEntityId();
        if (entityId != null ? !entityId.equals(entityId2) : entityId2 != null) {
            return false;
        }
        String viewCountText = getViewCountText();
        String viewCountText2 = shorts.getViewCountText();
        if (viewCountText != null ? !viewCountText.equals(viewCountText2) : viewCountText2 != null) {
            return false;
        }
        String title = getTitle();
        String title2 = shorts.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        List<Thumbnail> thumbnails = getThumbnails();
        List<Thumbnail> thumbnails2 = shorts.getThumbnails();
        if (thumbnails != null ? !thumbnails.equals(thumbnails2) : thumbnails2 != null) {
            return false;
        }
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        ReelWatchEndpoint reelWatchEndpoint2 = shorts.getReelWatchEndpoint();
        if (reelWatchEndpoint != null ? reelWatchEndpoint.equals(reelWatchEndpoint2) : reelWatchEndpoint2 == null) {
            return true;
        }
        return false;
    }

    public String getEntityId() {
        return this.entityId;
    }

    @NonNull
    public ReelWatchEndpoint getReelWatchEndpoint() {
        return this.reelWatchEndpoint;
    }

    public List<Thumbnail> getThumbnails() {
        return this.thumbnails;
    }

    public String getTitle() {
        return this.title;
    }

    public String getViewCountText() {
        return this.viewCountText;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String entityId = getEntityId();
        int i = 43;
        if (entityId == null) {
            hashCode = 43;
        } else {
            hashCode = entityId.hashCode();
        }
        String viewCountText = getViewCountText();
        int i2 = (hashCode + 59) * 59;
        if (viewCountText == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = viewCountText.hashCode();
        }
        int i3 = i2 + hashCode2;
        String title = getTitle();
        int i4 = i3 * 59;
        if (title == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = title.hashCode();
        }
        int i5 = i4 + hashCode3;
        List<Thumbnail> thumbnails = getThumbnails();
        int i6 = i5 * 59;
        if (thumbnails == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = thumbnails.hashCode();
        }
        int i7 = i6 + hashCode4;
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        int i8 = i7 * 59;
        if (reelWatchEndpoint != null) {
            i = reelWatchEndpoint.hashCode();
        }
        return i8 + i;
    }

    public void setEntityId(String str) {
        this.entityId = str;
    }

    public void setReelWatchEndpoint(@NonNull ReelWatchEndpoint reelWatchEndpoint) {
        if (reelWatchEndpoint != null) {
            this.reelWatchEndpoint = reelWatchEndpoint;
            return;
        }
        throw new NullPointerException("reelWatchEndpoint is marked non-null but is null");
    }

    public void setThumbnails(List<Thumbnail> list) {
        this.thumbnails = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setViewCountText(String str) {
        this.viewCountText = str;
    }

    public String toString() {
        String entityId = getEntityId();
        String viewCountText = getViewCountText();
        String title = getTitle();
        List<Thumbnail> thumbnails = getThumbnails();
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        return "Shorts(entityId=" + entityId + ", viewCountText=" + viewCountText + ", title=" + title + ", thumbnails=" + thumbnails + ", reelWatchEndpoint=" + reelWatchEndpoint + ")";
    }
}
