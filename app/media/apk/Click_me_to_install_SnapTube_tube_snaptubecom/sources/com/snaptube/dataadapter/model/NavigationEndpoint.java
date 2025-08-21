package com.snaptube.dataadapter.model;

import java.util.List;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class NavigationEndpoint {
    private BrowseEndpoint browseEndpoint;
    @Nullable
    private String clickTrackingParams;
    private List<Thumbnail> icon;
    private IconType iconType;
    @Nullable
    private ReelWatchEndpoint reelWatchEndpoint;
    private String title;
    private PageType type;
    private String url;
    private String videoId;

    /* loaded from: classes3.dex */
    public static class NavigationEndpointBuilder {
        private BrowseEndpoint browseEndpoint;
        private String clickTrackingParams;
        private List<Thumbnail> icon;
        private IconType iconType;
        private ReelWatchEndpoint reelWatchEndpoint;
        private String title;
        private PageType type;
        private String url;
        private String videoId;

        public NavigationEndpointBuilder browseEndpoint(BrowseEndpoint browseEndpoint) {
            this.browseEndpoint = browseEndpoint;
            return this;
        }

        public NavigationEndpoint build() {
            return new NavigationEndpoint(this.title, this.url, this.type, this.icon, this.iconType, this.clickTrackingParams, this.videoId, this.browseEndpoint, this.reelWatchEndpoint);
        }

        public NavigationEndpointBuilder clickTrackingParams(@Nullable String str) {
            this.clickTrackingParams = str;
            return this;
        }

        public NavigationEndpointBuilder icon(List<Thumbnail> list) {
            this.icon = list;
            return this;
        }

        public NavigationEndpointBuilder iconType(IconType iconType) {
            this.iconType = iconType;
            return this;
        }

        public NavigationEndpointBuilder reelWatchEndpoint(@Nullable ReelWatchEndpoint reelWatchEndpoint) {
            this.reelWatchEndpoint = reelWatchEndpoint;
            return this;
        }

        public NavigationEndpointBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.title;
            String str2 = this.url;
            PageType pageType = this.type;
            List<Thumbnail> list = this.icon;
            IconType iconType = this.iconType;
            String str3 = this.clickTrackingParams;
            String str4 = this.videoId;
            BrowseEndpoint browseEndpoint = this.browseEndpoint;
            ReelWatchEndpoint reelWatchEndpoint = this.reelWatchEndpoint;
            return "NavigationEndpoint.NavigationEndpointBuilder(title=" + str + ", url=" + str2 + ", type=" + pageType + ", icon=" + list + ", iconType=" + iconType + ", clickTrackingParams=" + str3 + ", videoId=" + str4 + ", browseEndpoint=" + browseEndpoint + ", reelWatchEndpoint=" + reelWatchEndpoint + ")";
        }

        public NavigationEndpointBuilder type(PageType pageType) {
            this.type = pageType;
            return this;
        }

        public NavigationEndpointBuilder url(String str) {
            this.url = str;
            return this;
        }

        public NavigationEndpointBuilder videoId(String str) {
            this.videoId = str;
            return this;
        }
    }

    public NavigationEndpoint(String str, String str2, PageType pageType, List<Thumbnail> list, IconType iconType, @Nullable String str3, String str4, BrowseEndpoint browseEndpoint, @Nullable ReelWatchEndpoint reelWatchEndpoint) {
        this.title = str;
        this.url = str2;
        this.type = pageType;
        this.icon = list;
        this.iconType = iconType;
        this.clickTrackingParams = str3;
        this.videoId = str4;
        this.browseEndpoint = browseEndpoint;
        this.reelWatchEndpoint = reelWatchEndpoint;
    }

    public static NavigationEndpointBuilder builder() {
        return new NavigationEndpointBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof NavigationEndpoint;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof NavigationEndpoint)) {
            return false;
        }
        NavigationEndpoint navigationEndpoint = (NavigationEndpoint) obj;
        if (!navigationEndpoint.canEqual(this)) {
            return false;
        }
        String title = getTitle();
        String title2 = navigationEndpoint.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        String url = getUrl();
        String url2 = navigationEndpoint.getUrl();
        if (url != null ? !url.equals(url2) : url2 != null) {
            return false;
        }
        PageType type = getType();
        PageType type2 = navigationEndpoint.getType();
        if (type != null ? !type.equals(type2) : type2 != null) {
            return false;
        }
        List<Thumbnail> icon = getIcon();
        List<Thumbnail> icon2 = navigationEndpoint.getIcon();
        if (icon != null ? !icon.equals(icon2) : icon2 != null) {
            return false;
        }
        IconType iconType = getIconType();
        IconType iconType2 = navigationEndpoint.getIconType();
        if (iconType != null ? !iconType.equals(iconType2) : iconType2 != null) {
            return false;
        }
        String clickTrackingParams = getClickTrackingParams();
        String clickTrackingParams2 = navigationEndpoint.getClickTrackingParams();
        if (clickTrackingParams != null ? !clickTrackingParams.equals(clickTrackingParams2) : clickTrackingParams2 != null) {
            return false;
        }
        String videoId = getVideoId();
        String videoId2 = navigationEndpoint.getVideoId();
        if (videoId != null ? !videoId.equals(videoId2) : videoId2 != null) {
            return false;
        }
        BrowseEndpoint browseEndpoint = getBrowseEndpoint();
        BrowseEndpoint browseEndpoint2 = navigationEndpoint.getBrowseEndpoint();
        if (browseEndpoint != null ? !browseEndpoint.equals(browseEndpoint2) : browseEndpoint2 != null) {
            return false;
        }
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        ReelWatchEndpoint reelWatchEndpoint2 = navigationEndpoint.getReelWatchEndpoint();
        if (reelWatchEndpoint != null ? reelWatchEndpoint.equals(reelWatchEndpoint2) : reelWatchEndpoint2 == null) {
            return true;
        }
        return false;
    }

    public BrowseEndpoint getBrowseEndpoint() {
        return this.browseEndpoint;
    }

    @Nullable
    public String getClickTrackingParams() {
        return this.clickTrackingParams;
    }

    public List<Thumbnail> getIcon() {
        return this.icon;
    }

    public IconType getIconType() {
        return this.iconType;
    }

    @Nullable
    public ReelWatchEndpoint getReelWatchEndpoint() {
        return this.reelWatchEndpoint;
    }

    public String getTitle() {
        return this.title;
    }

    public PageType getType() {
        return this.type;
    }

    public String getUrl() {
        return this.url;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        String title = getTitle();
        int i = 43;
        if (title == null) {
            hashCode = 43;
        } else {
            hashCode = title.hashCode();
        }
        String url = getUrl();
        int i2 = (hashCode + 59) * 59;
        if (url == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = url.hashCode();
        }
        int i3 = i2 + hashCode2;
        PageType type = getType();
        int i4 = i3 * 59;
        if (type == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = type.hashCode();
        }
        int i5 = i4 + hashCode3;
        List<Thumbnail> icon = getIcon();
        int i6 = i5 * 59;
        if (icon == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = icon.hashCode();
        }
        int i7 = i6 + hashCode4;
        IconType iconType = getIconType();
        int i8 = i7 * 59;
        if (iconType == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = iconType.hashCode();
        }
        int i9 = i8 + hashCode5;
        String clickTrackingParams = getClickTrackingParams();
        int i10 = i9 * 59;
        if (clickTrackingParams == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = clickTrackingParams.hashCode();
        }
        int i11 = i10 + hashCode6;
        String videoId = getVideoId();
        int i12 = i11 * 59;
        if (videoId == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = videoId.hashCode();
        }
        int i13 = i12 + hashCode7;
        BrowseEndpoint browseEndpoint = getBrowseEndpoint();
        int i14 = i13 * 59;
        if (browseEndpoint == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = browseEndpoint.hashCode();
        }
        int i15 = i14 + hashCode8;
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        int i16 = i15 * 59;
        if (reelWatchEndpoint != null) {
            i = reelWatchEndpoint.hashCode();
        }
        return i16 + i;
    }

    public void setBrowseEndpoint(BrowseEndpoint browseEndpoint) {
        this.browseEndpoint = browseEndpoint;
    }

    public void setClickTrackingParams(@Nullable String str) {
        this.clickTrackingParams = str;
    }

    public void setIcon(List<Thumbnail> list) {
        this.icon = list;
    }

    public void setIconType(IconType iconType) {
        this.iconType = iconType;
    }

    public void setReelWatchEndpoint(@Nullable ReelWatchEndpoint reelWatchEndpoint) {
        this.reelWatchEndpoint = reelWatchEndpoint;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setType(PageType pageType) {
        this.type = pageType;
    }

    public void setUrl(String str) {
        this.url = str;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public String toString() {
        String title = getTitle();
        String url = getUrl();
        PageType type = getType();
        List<Thumbnail> icon = getIcon();
        IconType iconType = getIconType();
        String clickTrackingParams = getClickTrackingParams();
        String videoId = getVideoId();
        BrowseEndpoint browseEndpoint = getBrowseEndpoint();
        ReelWatchEndpoint reelWatchEndpoint = getReelWatchEndpoint();
        return "NavigationEndpoint(title=" + title + ", url=" + url + ", type=" + type + ", icon=" + icon + ", iconType=" + iconType + ", clickTrackingParams=" + clickTrackingParams + ", videoId=" + videoId + ", browseEndpoint=" + browseEndpoint + ", reelWatchEndpoint=" + reelWatchEndpoint + ")";
    }

    public NavigationEndpoint withBrowseEndpoint(BrowseEndpoint browseEndpoint) {
        if (this.browseEndpoint == browseEndpoint) {
            return this;
        }
        return new NavigationEndpoint(this.title, this.url, this.type, this.icon, this.iconType, this.clickTrackingParams, this.videoId, browseEndpoint, this.reelWatchEndpoint);
    }

    public NavigationEndpoint withClickTrackingParams(@Nullable String str) {
        if (this.clickTrackingParams == str) {
            return this;
        }
        return new NavigationEndpoint(this.title, this.url, this.type, this.icon, this.iconType, str, this.videoId, this.browseEndpoint, this.reelWatchEndpoint);
    }

    public NavigationEndpoint withIcon(List<Thumbnail> list) {
        if (this.icon == list) {
            return this;
        }
        return new NavigationEndpoint(this.title, this.url, this.type, list, this.iconType, this.clickTrackingParams, this.videoId, this.browseEndpoint, this.reelWatchEndpoint);
    }

    public NavigationEndpoint withIconType(IconType iconType) {
        if (this.iconType == iconType) {
            return this;
        }
        return new NavigationEndpoint(this.title, this.url, this.type, this.icon, iconType, this.clickTrackingParams, this.videoId, this.browseEndpoint, this.reelWatchEndpoint);
    }

    public NavigationEndpoint withReelWatchEndpoint(@Nullable ReelWatchEndpoint reelWatchEndpoint) {
        if (this.reelWatchEndpoint == reelWatchEndpoint) {
            return this;
        }
        return new NavigationEndpoint(this.title, this.url, this.type, this.icon, this.iconType, this.clickTrackingParams, this.videoId, this.browseEndpoint, reelWatchEndpoint);
    }

    public NavigationEndpoint withTitle(String str) {
        if (this.title == str) {
            return this;
        }
        return new NavigationEndpoint(str, this.url, this.type, this.icon, this.iconType, this.clickTrackingParams, this.videoId, this.browseEndpoint, this.reelWatchEndpoint);
    }

    public NavigationEndpoint withType(PageType pageType) {
        if (this.type == pageType) {
            return this;
        }
        return new NavigationEndpoint(this.title, this.url, pageType, this.icon, this.iconType, this.clickTrackingParams, this.videoId, this.browseEndpoint, this.reelWatchEndpoint);
    }

    public NavigationEndpoint withUrl(String str) {
        if (this.url == str) {
            return this;
        }
        return new NavigationEndpoint(this.title, str, this.type, this.icon, this.iconType, this.clickTrackingParams, this.videoId, this.browseEndpoint, this.reelWatchEndpoint);
    }

    public NavigationEndpoint withVideoId(String str) {
        if (this.videoId == str) {
            return this;
        }
        return new NavigationEndpoint(this.title, this.url, this.type, this.icon, this.iconType, this.clickTrackingParams, str, this.browseEndpoint, this.reelWatchEndpoint);
    }
}
