package com.snaptube.dataadapter.model;

import java.util.List;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class Video {
    private Author author;
    @Nullable
    private List<Thumbnail> channelThumbnails;
    private long duration;
    @Nullable
    private String durationText;
    private boolean live;
    @Nullable
    private List<Menu> menus;
    @Nullable
    private String musicVideoType;
    private NavigationEndpoint navigationEndpoint;
    @Nullable
    private List<Button> overlayButtons;
    @Nullable
    private String publishTime;
    private List<Thumbnail> richThumbnails;
    private List<Thumbnail> thumbnails;
    private String title;
    @Nullable
    private List<Button> topLevelButtons;
    private String videoId;
    private long views;
    private String viewsTextLong;
    private String viewsTextShort;

    /* loaded from: classes3.dex */
    public static class VideoBuilder {
        private Author author;
        private List<Thumbnail> channelThumbnails;
        private long duration;
        private String durationText;
        private boolean live;
        private List<Menu> menus;
        private String musicVideoType;
        private NavigationEndpoint navigationEndpoint;
        private List<Button> overlayButtons;
        private String publishTime;
        private List<Thumbnail> richThumbnails;
        private List<Thumbnail> thumbnails;
        private String title;
        private List<Button> topLevelButtons;
        private String videoId;
        private long views;
        private String viewsTextLong;
        private String viewsTextShort;

        public VideoBuilder author(Author author) {
            this.author = author;
            return this;
        }

        public Video build() {
            return new Video(this.videoId, this.title, this.navigationEndpoint, this.views, this.viewsTextShort, this.viewsTextLong, this.duration, this.durationText, this.author, this.live, this.publishTime, this.thumbnails, this.richThumbnails, this.menus, this.overlayButtons, this.topLevelButtons, this.channelThumbnails, this.musicVideoType);
        }

        public VideoBuilder channelThumbnails(@Nullable List<Thumbnail> list) {
            this.channelThumbnails = list;
            return this;
        }

        public VideoBuilder duration(long j) {
            this.duration = j;
            return this;
        }

        public VideoBuilder durationText(@Nullable String str) {
            this.durationText = str;
            return this;
        }

        public VideoBuilder live(boolean z) {
            this.live = z;
            return this;
        }

        public VideoBuilder menus(@Nullable List<Menu> list) {
            this.menus = list;
            return this;
        }

        public VideoBuilder musicVideoType(@Nullable String str) {
            this.musicVideoType = str;
            return this;
        }

        public VideoBuilder navigationEndpoint(NavigationEndpoint navigationEndpoint) {
            this.navigationEndpoint = navigationEndpoint;
            return this;
        }

        public VideoBuilder overlayButtons(@Nullable List<Button> list) {
            this.overlayButtons = list;
            return this;
        }

        public VideoBuilder publishTime(@Nullable String str) {
            this.publishTime = str;
            return this;
        }

        public VideoBuilder richThumbnails(List<Thumbnail> list) {
            this.richThumbnails = list;
            return this;
        }

        public VideoBuilder thumbnails(List<Thumbnail> list) {
            this.thumbnails = list;
            return this;
        }

        public VideoBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.videoId;
            String str2 = this.title;
            NavigationEndpoint navigationEndpoint = this.navigationEndpoint;
            long j = this.views;
            String str3 = this.viewsTextShort;
            String str4 = this.viewsTextLong;
            long j2 = this.duration;
            String str5 = this.durationText;
            Author author = this.author;
            boolean z = this.live;
            String str6 = this.publishTime;
            List<Thumbnail> list = this.thumbnails;
            List<Thumbnail> list2 = this.richThumbnails;
            List<Menu> list3 = this.menus;
            List<Button> list4 = this.overlayButtons;
            List<Button> list5 = this.topLevelButtons;
            List<Thumbnail> list6 = this.channelThumbnails;
            String str7 = this.musicVideoType;
            return "Video.VideoBuilder(videoId=" + str + ", title=" + str2 + ", navigationEndpoint=" + navigationEndpoint + ", views=" + j + ", viewsTextShort=" + str3 + ", viewsTextLong=" + str4 + ", duration=" + j2 + ", durationText=" + str5 + ", author=" + author + ", live=" + z + ", publishTime=" + str6 + ", thumbnails=" + list + ", richThumbnails=" + list2 + ", menus=" + list3 + ", overlayButtons=" + list4 + ", topLevelButtons=" + list5 + ", channelThumbnails=" + list6 + ", musicVideoType=" + str7 + ")";
        }

        public VideoBuilder topLevelButtons(@Nullable List<Button> list) {
            this.topLevelButtons = list;
            return this;
        }

        public VideoBuilder videoId(String str) {
            this.videoId = str;
            return this;
        }

        public VideoBuilder views(long j) {
            this.views = j;
            return this;
        }

        public VideoBuilder viewsTextLong(String str) {
            this.viewsTextLong = str;
            return this;
        }

        public VideoBuilder viewsTextShort(String str) {
            this.viewsTextShort = str;
            return this;
        }
    }

    public Video(String str, String str2, NavigationEndpoint navigationEndpoint, long j, String str3, String str4, long j2, @Nullable String str5, Author author, boolean z, @Nullable String str6, List<Thumbnail> list, List<Thumbnail> list2, @Nullable List<Menu> list3, @Nullable List<Button> list4, @Nullable List<Button> list5, @Nullable List<Thumbnail> list6, @Nullable String str7) {
        this.videoId = str;
        this.title = str2;
        this.navigationEndpoint = navigationEndpoint;
        this.views = j;
        this.viewsTextShort = str3;
        this.viewsTextLong = str4;
        this.duration = j2;
        this.durationText = str5;
        this.author = author;
        this.live = z;
        this.publishTime = str6;
        this.thumbnails = list;
        this.richThumbnails = list2;
        this.menus = list3;
        this.overlayButtons = list4;
        this.topLevelButtons = list5;
        this.channelThumbnails = list6;
        this.musicVideoType = str7;
    }

    public static VideoBuilder builder() {
        return new VideoBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Video;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Video)) {
            return false;
        }
        Video video = (Video) obj;
        if (!video.canEqual(this) || getViews() != video.getViews() || getDuration() != video.getDuration() || isLive() != video.isLive()) {
            return false;
        }
        String videoId = getVideoId();
        String videoId2 = video.getVideoId();
        if (videoId != null ? !videoId.equals(videoId2) : videoId2 != null) {
            return false;
        }
        String title = getTitle();
        String title2 = video.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        NavigationEndpoint navigationEndpoint = getNavigationEndpoint();
        NavigationEndpoint navigationEndpoint2 = video.getNavigationEndpoint();
        if (navigationEndpoint != null ? !navigationEndpoint.equals(navigationEndpoint2) : navigationEndpoint2 != null) {
            return false;
        }
        String viewsTextShort = getViewsTextShort();
        String viewsTextShort2 = video.getViewsTextShort();
        if (viewsTextShort != null ? !viewsTextShort.equals(viewsTextShort2) : viewsTextShort2 != null) {
            return false;
        }
        String viewsTextLong = getViewsTextLong();
        String viewsTextLong2 = video.getViewsTextLong();
        if (viewsTextLong != null ? !viewsTextLong.equals(viewsTextLong2) : viewsTextLong2 != null) {
            return false;
        }
        String durationText = getDurationText();
        String durationText2 = video.getDurationText();
        if (durationText != null ? !durationText.equals(durationText2) : durationText2 != null) {
            return false;
        }
        Author author = getAuthor();
        Author author2 = video.getAuthor();
        if (author != null ? !author.equals(author2) : author2 != null) {
            return false;
        }
        String publishTime = getPublishTime();
        String publishTime2 = video.getPublishTime();
        if (publishTime != null ? !publishTime.equals(publishTime2) : publishTime2 != null) {
            return false;
        }
        List<Thumbnail> thumbnails = getThumbnails();
        List<Thumbnail> thumbnails2 = video.getThumbnails();
        if (thumbnails != null ? !thumbnails.equals(thumbnails2) : thumbnails2 != null) {
            return false;
        }
        List<Thumbnail> richThumbnails = getRichThumbnails();
        List<Thumbnail> richThumbnails2 = video.getRichThumbnails();
        if (richThumbnails != null ? !richThumbnails.equals(richThumbnails2) : richThumbnails2 != null) {
            return false;
        }
        List<Menu> menus = getMenus();
        List<Menu> menus2 = video.getMenus();
        if (menus != null ? !menus.equals(menus2) : menus2 != null) {
            return false;
        }
        List<Button> overlayButtons = getOverlayButtons();
        List<Button> overlayButtons2 = video.getOverlayButtons();
        if (overlayButtons != null ? !overlayButtons.equals(overlayButtons2) : overlayButtons2 != null) {
            return false;
        }
        List<Button> topLevelButtons = getTopLevelButtons();
        List<Button> topLevelButtons2 = video.getTopLevelButtons();
        if (topLevelButtons != null ? !topLevelButtons.equals(topLevelButtons2) : topLevelButtons2 != null) {
            return false;
        }
        List<Thumbnail> channelThumbnails = getChannelThumbnails();
        List<Thumbnail> channelThumbnails2 = video.getChannelThumbnails();
        if (channelThumbnails != null ? !channelThumbnails.equals(channelThumbnails2) : channelThumbnails2 != null) {
            return false;
        }
        String musicVideoType = getMusicVideoType();
        String musicVideoType2 = video.getMusicVideoType();
        if (musicVideoType != null ? musicVideoType.equals(musicVideoType2) : musicVideoType2 == null) {
            return true;
        }
        return false;
    }

    public Author getAuthor() {
        return this.author;
    }

    @Nullable
    public List<Thumbnail> getChannelThumbnails() {
        return this.channelThumbnails;
    }

    public long getDuration() {
        return this.duration;
    }

    @Nullable
    public String getDurationText() {
        return this.durationText;
    }

    @Nullable
    public List<Menu> getMenus() {
        return this.menus;
    }

    @Nullable
    public String getMusicVideoType() {
        return this.musicVideoType;
    }

    public NavigationEndpoint getNavigationEndpoint() {
        return this.navigationEndpoint;
    }

    @Nullable
    public List<Button> getOverlayButtons() {
        return this.overlayButtons;
    }

    @Nullable
    public String getPublishTime() {
        return this.publishTime;
    }

    public List<Thumbnail> getRichThumbnails() {
        return this.richThumbnails;
    }

    public List<Thumbnail> getThumbnails() {
        return this.thumbnails;
    }

    public String getTitle() {
        return this.title;
    }

    @Nullable
    public List<Button> getTopLevelButtons() {
        return this.topLevelButtons;
    }

    public String getVideoId() {
        return this.videoId;
    }

    public long getViews() {
        return this.views;
    }

    public String getViewsTextLong() {
        return this.viewsTextLong;
    }

    public String getViewsTextShort() {
        return this.viewsTextShort;
    }

    public int hashCode() {
        int i;
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        long views = getViews();
        long duration = getDuration();
        int i2 = (((((int) (views ^ (views >>> 32))) + 59) * 59) + ((int) ((duration >>> 32) ^ duration))) * 59;
        if (isLive()) {
            i = 79;
        } else {
            i = 97;
        }
        int i3 = i2 + i;
        String videoId = getVideoId();
        int i4 = i3 * 59;
        int i5 = 43;
        if (videoId == null) {
            hashCode = 43;
        } else {
            hashCode = videoId.hashCode();
        }
        int i6 = i4 + hashCode;
        String title = getTitle();
        int i7 = i6 * 59;
        if (title == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = title.hashCode();
        }
        int i8 = i7 + hashCode2;
        NavigationEndpoint navigationEndpoint = getNavigationEndpoint();
        int i9 = i8 * 59;
        if (navigationEndpoint == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = navigationEndpoint.hashCode();
        }
        int i10 = i9 + hashCode3;
        String viewsTextShort = getViewsTextShort();
        int i11 = i10 * 59;
        if (viewsTextShort == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = viewsTextShort.hashCode();
        }
        int i12 = i11 + hashCode4;
        String viewsTextLong = getViewsTextLong();
        int i13 = i12 * 59;
        if (viewsTextLong == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = viewsTextLong.hashCode();
        }
        int i14 = i13 + hashCode5;
        String durationText = getDurationText();
        int i15 = i14 * 59;
        if (durationText == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = durationText.hashCode();
        }
        int i16 = i15 + hashCode6;
        Author author = getAuthor();
        int i17 = i16 * 59;
        if (author == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = author.hashCode();
        }
        int i18 = i17 + hashCode7;
        String publishTime = getPublishTime();
        int i19 = i18 * 59;
        if (publishTime == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = publishTime.hashCode();
        }
        int i20 = i19 + hashCode8;
        List<Thumbnail> thumbnails = getThumbnails();
        int i21 = i20 * 59;
        if (thumbnails == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = thumbnails.hashCode();
        }
        int i22 = i21 + hashCode9;
        List<Thumbnail> richThumbnails = getRichThumbnails();
        int i23 = i22 * 59;
        if (richThumbnails == null) {
            hashCode10 = 43;
        } else {
            hashCode10 = richThumbnails.hashCode();
        }
        int i24 = i23 + hashCode10;
        List<Menu> menus = getMenus();
        int i25 = i24 * 59;
        if (menus == null) {
            hashCode11 = 43;
        } else {
            hashCode11 = menus.hashCode();
        }
        int i26 = i25 + hashCode11;
        List<Button> overlayButtons = getOverlayButtons();
        int i27 = i26 * 59;
        if (overlayButtons == null) {
            hashCode12 = 43;
        } else {
            hashCode12 = overlayButtons.hashCode();
        }
        int i28 = i27 + hashCode12;
        List<Button> topLevelButtons = getTopLevelButtons();
        int i29 = i28 * 59;
        if (topLevelButtons == null) {
            hashCode13 = 43;
        } else {
            hashCode13 = topLevelButtons.hashCode();
        }
        int i30 = i29 + hashCode13;
        List<Thumbnail> channelThumbnails = getChannelThumbnails();
        int i31 = i30 * 59;
        if (channelThumbnails == null) {
            hashCode14 = 43;
        } else {
            hashCode14 = channelThumbnails.hashCode();
        }
        int i32 = i31 + hashCode14;
        String musicVideoType = getMusicVideoType();
        int i33 = i32 * 59;
        if (musicVideoType != null) {
            i5 = musicVideoType.hashCode();
        }
        return i33 + i5;
    }

    public boolean isLive() {
        return this.live;
    }

    public void setAuthor(Author author) {
        this.author = author;
    }

    public void setChannelThumbnails(@Nullable List<Thumbnail> list) {
        this.channelThumbnails = list;
    }

    public void setDuration(long j) {
        this.duration = j;
    }

    public void setDurationText(@Nullable String str) {
        this.durationText = str;
    }

    public void setLive(boolean z) {
        this.live = z;
    }

    public void setMenus(@Nullable List<Menu> list) {
        this.menus = list;
    }

    public void setMusicVideoType(@Nullable String str) {
        this.musicVideoType = str;
    }

    public void setNavigationEndpoint(NavigationEndpoint navigationEndpoint) {
        this.navigationEndpoint = navigationEndpoint;
    }

    public void setOverlayButtons(@Nullable List<Button> list) {
        this.overlayButtons = list;
    }

    public void setPublishTime(@Nullable String str) {
        this.publishTime = str;
    }

    public void setRichThumbnails(List<Thumbnail> list) {
        this.richThumbnails = list;
    }

    public void setThumbnails(List<Thumbnail> list) {
        this.thumbnails = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTopLevelButtons(@Nullable List<Button> list) {
        this.topLevelButtons = list;
    }

    public void setVideoId(String str) {
        this.videoId = str;
    }

    public void setViews(long j) {
        this.views = j;
    }

    public void setViewsTextLong(String str) {
        this.viewsTextLong = str;
    }

    public void setViewsTextShort(String str) {
        this.viewsTextShort = str;
    }

    public String toString() {
        String videoId = getVideoId();
        String title = getTitle();
        NavigationEndpoint navigationEndpoint = getNavigationEndpoint();
        long views = getViews();
        String viewsTextShort = getViewsTextShort();
        String viewsTextLong = getViewsTextLong();
        long duration = getDuration();
        String durationText = getDurationText();
        Author author = getAuthor();
        boolean isLive = isLive();
        String publishTime = getPublishTime();
        List<Thumbnail> thumbnails = getThumbnails();
        List<Thumbnail> richThumbnails = getRichThumbnails();
        List<Menu> menus = getMenus();
        List<Button> overlayButtons = getOverlayButtons();
        List<Button> topLevelButtons = getTopLevelButtons();
        List<Thumbnail> channelThumbnails = getChannelThumbnails();
        String musicVideoType = getMusicVideoType();
        return "Video(videoId=" + videoId + ", title=" + title + ", navigationEndpoint=" + navigationEndpoint + ", views=" + views + ", viewsTextShort=" + viewsTextShort + ", viewsTextLong=" + viewsTextLong + ", duration=" + duration + ", durationText=" + durationText + ", author=" + author + ", live=" + isLive + ", publishTime=" + publishTime + ", thumbnails=" + thumbnails + ", richThumbnails=" + richThumbnails + ", menus=" + menus + ", overlayButtons=" + overlayButtons + ", topLevelButtons=" + topLevelButtons + ", channelThumbnails=" + channelThumbnails + ", musicVideoType=" + musicVideoType + ")";
    }
}
