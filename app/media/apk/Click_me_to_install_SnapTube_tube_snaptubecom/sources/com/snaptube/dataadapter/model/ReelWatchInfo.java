package com.snaptube.dataadapter.model;

import java.util.List;
/* loaded from: classes3.dex */
public class ReelWatchInfo {
    private NavigationEndpoint channelNavigation;
    private List<Thumbnail> channelThumbnail;
    private String channelTitle;
    private String id;
    private ReelWatchEndpoint reelWatchEndpoint;
    private String sequenceContinuation;
    private String title;

    /* loaded from: classes3.dex */
    public static class ReelWatchInfoBuilder {
        private NavigationEndpoint channelNavigation;
        private List<Thumbnail> channelThumbnail;
        private String channelTitle;
        private String id;
        private ReelWatchEndpoint reelWatchEndpoint;
        private String sequenceContinuation;
        private String title;

        public ReelWatchInfo build() {
            return new ReelWatchInfo(this.title, this.id, this.channelThumbnail, this.channelNavigation, this.sequenceContinuation, this.reelWatchEndpoint, this.channelTitle);
        }

        public ReelWatchInfoBuilder channelNavigation(NavigationEndpoint navigationEndpoint) {
            this.channelNavigation = navigationEndpoint;
            return this;
        }

        public ReelWatchInfoBuilder channelThumbnail(List<Thumbnail> list) {
            this.channelThumbnail = list;
            return this;
        }

        public ReelWatchInfoBuilder channelTitle(String str) {
            this.channelTitle = str;
            return this;
        }

        public ReelWatchInfoBuilder id(String str) {
            this.id = str;
            return this;
        }

        public ReelWatchInfoBuilder reelWatchEndpoint(ReelWatchEndpoint reelWatchEndpoint) {
            this.reelWatchEndpoint = reelWatchEndpoint;
            return this;
        }

        public ReelWatchInfoBuilder sequenceContinuation(String str) {
            this.sequenceContinuation = str;
            return this;
        }

        public ReelWatchInfoBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.title;
            String str2 = this.id;
            List<Thumbnail> list = this.channelThumbnail;
            NavigationEndpoint navigationEndpoint = this.channelNavigation;
            String str3 = this.sequenceContinuation;
            ReelWatchEndpoint reelWatchEndpoint = this.reelWatchEndpoint;
            String str4 = this.channelTitle;
            return "ReelWatchInfo.ReelWatchInfoBuilder(title=" + str + ", id=" + str2 + ", channelThumbnail=" + list + ", channelNavigation=" + navigationEndpoint + ", sequenceContinuation=" + str3 + ", reelWatchEndpoint=" + reelWatchEndpoint + ", channelTitle=" + str4 + ")";
        }
    }

    public ReelWatchInfo(String str, String str2, List<Thumbnail> list, NavigationEndpoint navigationEndpoint, String str3, ReelWatchEndpoint reelWatchEndpoint, String str4) {
        this.title = str;
        this.id = str2;
        this.channelThumbnail = list;
        this.channelNavigation = navigationEndpoint;
        this.sequenceContinuation = str3;
        this.reelWatchEndpoint = reelWatchEndpoint;
        this.channelTitle = str4;
    }

    public static ReelWatchInfoBuilder builder() {
        return new ReelWatchInfoBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof ReelWatchInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof ReelWatchInfo)) {
            return false;
        }
        ReelWatchInfo reelWatchInfo = (ReelWatchInfo) obj;
        if (!reelWatchInfo.canEqual(this)) {
            return false;
        }
        String title = getTitle();
        String title2 = reelWatchInfo.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        String id = getId();
        String id2 = reelWatchInfo.getId();
        if (id != null ? !id.equals(id2) : id2 != null) {
            return false;
        }
        List<Thumbnail> channelThumbnail = getChannelThumbnail();
        List<Thumbnail> channelThumbnail2 = reelWatchInfo.getChannelThumbnail();
        if (channelThumbnail != null ? !channelThumbnail.equals(channelThumbnail2) : channelThumbnail2 != null) {
            return false;
        }
        NavigationEndpoint channelNavigation = getChannelNavigation();
        NavigationEndpoint channelNavigation2 = reelWatchInfo.getChannelNavigation();
        if (channelNavigation != null ? !channelNavigation.equals(channelNavigation2) : channelNavigation2 != null) {
            return false;
        }
        String sequenceContinuation = getSequenceContinuation();
        String sequenceContinuation2 = reelWatchInfo.getSequenceContinuation();
        if (sequenceContinuation != null ? !sequenceContinuation.equals(sequenceContinuation2) : sequenceContinuation2 != null) {
            return false;
        }
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        ReelWatchEndpoint reelWatchEndpoint2 = reelWatchInfo.getReelWatchEndpoint();
        if (reelWatchEndpoint != null ? !reelWatchEndpoint.equals(reelWatchEndpoint2) : reelWatchEndpoint2 != null) {
            return false;
        }
        String channelTitle = getChannelTitle();
        String channelTitle2 = reelWatchInfo.getChannelTitle();
        if (channelTitle != null ? channelTitle.equals(channelTitle2) : channelTitle2 == null) {
            return true;
        }
        return false;
    }

    public NavigationEndpoint getChannelNavigation() {
        return this.channelNavigation;
    }

    public List<Thumbnail> getChannelThumbnail() {
        return this.channelThumbnail;
    }

    public String getChannelTitle() {
        return this.channelTitle;
    }

    public String getId() {
        return this.id;
    }

    public ReelWatchEndpoint getReelWatchEndpoint() {
        return this.reelWatchEndpoint;
    }

    public String getSequenceContinuation() {
        return this.sequenceContinuation;
    }

    public String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        String title = getTitle();
        int i = 43;
        if (title == null) {
            hashCode = 43;
        } else {
            hashCode = title.hashCode();
        }
        String id = getId();
        int i2 = (hashCode + 59) * 59;
        if (id == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = id.hashCode();
        }
        int i3 = i2 + hashCode2;
        List<Thumbnail> channelThumbnail = getChannelThumbnail();
        int i4 = i3 * 59;
        if (channelThumbnail == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = channelThumbnail.hashCode();
        }
        int i5 = i4 + hashCode3;
        NavigationEndpoint channelNavigation = getChannelNavigation();
        int i6 = i5 * 59;
        if (channelNavigation == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = channelNavigation.hashCode();
        }
        int i7 = i6 + hashCode4;
        String sequenceContinuation = getSequenceContinuation();
        int i8 = i7 * 59;
        if (sequenceContinuation == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = sequenceContinuation.hashCode();
        }
        int i9 = i8 + hashCode5;
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        int i10 = i9 * 59;
        if (reelWatchEndpoint == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = reelWatchEndpoint.hashCode();
        }
        int i11 = i10 + hashCode6;
        String channelTitle = getChannelTitle();
        int i12 = i11 * 59;
        if (channelTitle != null) {
            i = channelTitle.hashCode();
        }
        return i12 + i;
    }

    public void setChannelNavigation(NavigationEndpoint navigationEndpoint) {
        this.channelNavigation = navigationEndpoint;
    }

    public void setChannelThumbnail(List<Thumbnail> list) {
        this.channelThumbnail = list;
    }

    public void setChannelTitle(String str) {
        this.channelTitle = str;
    }

    public void setId(String str) {
        this.id = str;
    }

    public void setReelWatchEndpoint(ReelWatchEndpoint reelWatchEndpoint) {
        this.reelWatchEndpoint = reelWatchEndpoint;
    }

    public void setSequenceContinuation(String str) {
        this.sequenceContinuation = str;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public String toString() {
        String title = getTitle();
        String id = getId();
        List<Thumbnail> channelThumbnail = getChannelThumbnail();
        NavigationEndpoint channelNavigation = getChannelNavigation();
        String sequenceContinuation = getSequenceContinuation();
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        String channelTitle = getChannelTitle();
        return "ReelWatchInfo(title=" + title + ", id=" + id + ", channelThumbnail=" + channelThumbnail + ", channelNavigation=" + channelNavigation + ", sequenceContinuation=" + sequenceContinuation + ", reelWatchEndpoint=" + reelWatchEndpoint + ", channelTitle=" + channelTitle + ")";
    }
}
