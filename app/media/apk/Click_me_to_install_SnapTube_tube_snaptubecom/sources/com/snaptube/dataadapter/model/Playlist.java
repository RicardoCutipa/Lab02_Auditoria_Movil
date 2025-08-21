package com.snaptube.dataadapter.model;

import java.util.List;
import javax.annotation.Nullable;
/* loaded from: classes3.dex */
public class Playlist {
    @Nullable
    private Author author;
    @Nullable
    private String description;
    private NavigationEndpoint detailEndpoint;
    @Nullable
    private NavigationEndpoint playAllEndpoint;
    private String playlistId;
    private int renderType;
    private Integer selectedVideoIndex;
    private String shareUrl;
    private List<Thumbnail> thumbnails;
    private String title;
    private int totalVideos;
    @Nullable
    private String totalVideosText;
    private long totalViews;
    @Nullable
    private String totalViewsText;
    @Nullable
    private String updateTime;
    private String videoCountShortText;
    @Nullable
    private PagedList<Video> videos;

    /* loaded from: classes3.dex */
    public static class PlaylistBuilder {
        private Author author;
        private String description;
        private NavigationEndpoint detailEndpoint;
        private NavigationEndpoint playAllEndpoint;
        private String playlistId;
        private int renderType;
        private Integer selectedVideoIndex;
        private String shareUrl;
        private List<Thumbnail> thumbnails;
        private String title;
        private int totalVideos;
        private String totalVideosText;
        private long totalViews;
        private String totalViewsText;
        private String updateTime;
        private String videoCountShortText;
        private PagedList<Video> videos;

        public PlaylistBuilder author(@Nullable Author author) {
            this.author = author;
            return this;
        }

        public Playlist build() {
            return new Playlist(this.playlistId, this.title, this.description, this.thumbnails, this.videos, this.selectedVideoIndex, this.totalVideos, this.totalVideosText, this.videoCountShortText, this.totalViews, this.totalViewsText, this.updateTime, this.author, this.playAllEndpoint, this.detailEndpoint, this.shareUrl, this.renderType);
        }

        public PlaylistBuilder description(@Nullable String str) {
            this.description = str;
            return this;
        }

        public PlaylistBuilder detailEndpoint(NavigationEndpoint navigationEndpoint) {
            this.detailEndpoint = navigationEndpoint;
            return this;
        }

        public PlaylistBuilder playAllEndpoint(@Nullable NavigationEndpoint navigationEndpoint) {
            this.playAllEndpoint = navigationEndpoint;
            return this;
        }

        public PlaylistBuilder playlistId(String str) {
            this.playlistId = str;
            return this;
        }

        public PlaylistBuilder renderType(int i) {
            this.renderType = i;
            return this;
        }

        public PlaylistBuilder selectedVideoIndex(Integer num) {
            this.selectedVideoIndex = num;
            return this;
        }

        public PlaylistBuilder shareUrl(String str) {
            this.shareUrl = str;
            return this;
        }

        public PlaylistBuilder thumbnails(List<Thumbnail> list) {
            this.thumbnails = list;
            return this;
        }

        public PlaylistBuilder title(String str) {
            this.title = str;
            return this;
        }

        public String toString() {
            String str = this.playlistId;
            String str2 = this.title;
            String str3 = this.description;
            List<Thumbnail> list = this.thumbnails;
            PagedList<Video> pagedList = this.videos;
            Integer num = this.selectedVideoIndex;
            int i = this.totalVideos;
            String str4 = this.totalVideosText;
            String str5 = this.videoCountShortText;
            long j = this.totalViews;
            String str6 = this.totalViewsText;
            String str7 = this.updateTime;
            Author author = this.author;
            NavigationEndpoint navigationEndpoint = this.playAllEndpoint;
            NavigationEndpoint navigationEndpoint2 = this.detailEndpoint;
            String str8 = this.shareUrl;
            int i2 = this.renderType;
            return "Playlist.PlaylistBuilder(playlistId=" + str + ", title=" + str2 + ", description=" + str3 + ", thumbnails=" + list + ", videos=" + pagedList + ", selectedVideoIndex=" + num + ", totalVideos=" + i + ", totalVideosText=" + str4 + ", videoCountShortText=" + str5 + ", totalViews=" + j + ", totalViewsText=" + str6 + ", updateTime=" + str7 + ", author=" + author + ", playAllEndpoint=" + navigationEndpoint + ", detailEndpoint=" + navigationEndpoint2 + ", shareUrl=" + str8 + ", renderType=" + i2 + ")";
        }

        public PlaylistBuilder totalVideos(int i) {
            this.totalVideos = i;
            return this;
        }

        public PlaylistBuilder totalVideosText(@Nullable String str) {
            this.totalVideosText = str;
            return this;
        }

        public PlaylistBuilder totalViews(long j) {
            this.totalViews = j;
            return this;
        }

        public PlaylistBuilder totalViewsText(@Nullable String str) {
            this.totalViewsText = str;
            return this;
        }

        public PlaylistBuilder updateTime(@Nullable String str) {
            this.updateTime = str;
            return this;
        }

        public PlaylistBuilder videoCountShortText(String str) {
            this.videoCountShortText = str;
            return this;
        }

        public PlaylistBuilder videos(@Nullable PagedList<Video> pagedList) {
            this.videos = pagedList;
            return this;
        }
    }

    public Playlist(String str, String str2, @Nullable String str3, List<Thumbnail> list, @Nullable PagedList<Video> pagedList, Integer num, int i, @Nullable String str4, String str5, long j, @Nullable String str6, @Nullable String str7, @Nullable Author author, @Nullable NavigationEndpoint navigationEndpoint, NavigationEndpoint navigationEndpoint2, String str8, int i2) {
        this.playlistId = str;
        this.title = str2;
        this.description = str3;
        this.thumbnails = list;
        this.videos = pagedList;
        this.selectedVideoIndex = num;
        this.totalVideos = i;
        this.totalVideosText = str4;
        this.videoCountShortText = str5;
        this.totalViews = j;
        this.totalViewsText = str6;
        this.updateTime = str7;
        this.author = author;
        this.playAllEndpoint = navigationEndpoint;
        this.detailEndpoint = navigationEndpoint2;
        this.shareUrl = str8;
        this.renderType = i2;
    }

    public static PlaylistBuilder builder() {
        return new PlaylistBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof Playlist;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof Playlist)) {
            return false;
        }
        Playlist playlist = (Playlist) obj;
        if (!playlist.canEqual(this) || getTotalVideos() != playlist.getTotalVideos() || getTotalViews() != playlist.getTotalViews() || getRenderType() != playlist.getRenderType()) {
            return false;
        }
        Integer selectedVideoIndex = getSelectedVideoIndex();
        Integer selectedVideoIndex2 = playlist.getSelectedVideoIndex();
        if (selectedVideoIndex != null ? !selectedVideoIndex.equals(selectedVideoIndex2) : selectedVideoIndex2 != null) {
            return false;
        }
        String playlistId = getPlaylistId();
        String playlistId2 = playlist.getPlaylistId();
        if (playlistId != null ? !playlistId.equals(playlistId2) : playlistId2 != null) {
            return false;
        }
        String title = getTitle();
        String title2 = playlist.getTitle();
        if (title != null ? !title.equals(title2) : title2 != null) {
            return false;
        }
        String description = getDescription();
        String description2 = playlist.getDescription();
        if (description != null ? !description.equals(description2) : description2 != null) {
            return false;
        }
        List<Thumbnail> thumbnails = getThumbnails();
        List<Thumbnail> thumbnails2 = playlist.getThumbnails();
        if (thumbnails != null ? !thumbnails.equals(thumbnails2) : thumbnails2 != null) {
            return false;
        }
        PagedList<Video> videos = getVideos();
        PagedList<Video> videos2 = playlist.getVideos();
        if (videos != null ? !videos.equals(videos2) : videos2 != null) {
            return false;
        }
        String totalVideosText = getTotalVideosText();
        String totalVideosText2 = playlist.getTotalVideosText();
        if (totalVideosText != null ? !totalVideosText.equals(totalVideosText2) : totalVideosText2 != null) {
            return false;
        }
        String videoCountShortText = getVideoCountShortText();
        String videoCountShortText2 = playlist.getVideoCountShortText();
        if (videoCountShortText != null ? !videoCountShortText.equals(videoCountShortText2) : videoCountShortText2 != null) {
            return false;
        }
        String totalViewsText = getTotalViewsText();
        String totalViewsText2 = playlist.getTotalViewsText();
        if (totalViewsText != null ? !totalViewsText.equals(totalViewsText2) : totalViewsText2 != null) {
            return false;
        }
        String updateTime = getUpdateTime();
        String updateTime2 = playlist.getUpdateTime();
        if (updateTime != null ? !updateTime.equals(updateTime2) : updateTime2 != null) {
            return false;
        }
        Author author = getAuthor();
        Author author2 = playlist.getAuthor();
        if (author != null ? !author.equals(author2) : author2 != null) {
            return false;
        }
        NavigationEndpoint playAllEndpoint = getPlayAllEndpoint();
        NavigationEndpoint playAllEndpoint2 = playlist.getPlayAllEndpoint();
        if (playAllEndpoint != null ? !playAllEndpoint.equals(playAllEndpoint2) : playAllEndpoint2 != null) {
            return false;
        }
        NavigationEndpoint detailEndpoint = getDetailEndpoint();
        NavigationEndpoint detailEndpoint2 = playlist.getDetailEndpoint();
        if (detailEndpoint != null ? !detailEndpoint.equals(detailEndpoint2) : detailEndpoint2 != null) {
            return false;
        }
        String shareUrl = getShareUrl();
        String shareUrl2 = playlist.getShareUrl();
        if (shareUrl != null ? shareUrl.equals(shareUrl2) : shareUrl2 == null) {
            return true;
        }
        return false;
    }

    @Nullable
    public Author getAuthor() {
        return this.author;
    }

    @Nullable
    public String getDescription() {
        return this.description;
    }

    public NavigationEndpoint getDetailEndpoint() {
        return this.detailEndpoint;
    }

    @Nullable
    public NavigationEndpoint getPlayAllEndpoint() {
        return this.playAllEndpoint;
    }

    public String getPlaylistId() {
        return this.playlistId;
    }

    public int getRenderType() {
        return this.renderType;
    }

    public Integer getSelectedVideoIndex() {
        return this.selectedVideoIndex;
    }

    public String getShareUrl() {
        return this.shareUrl;
    }

    public List<Thumbnail> getThumbnails() {
        return this.thumbnails;
    }

    public String getTitle() {
        return this.title;
    }

    public int getTotalVideos() {
        return this.totalVideos;
    }

    @Nullable
    public String getTotalVideosText() {
        return this.totalVideosText;
    }

    public long getTotalViews() {
        return this.totalViews;
    }

    @Nullable
    public String getTotalViewsText() {
        return this.totalViewsText;
    }

    @Nullable
    public String getUpdateTime() {
        return this.updateTime;
    }

    public String getVideoCountShortText() {
        return this.videoCountShortText;
    }

    @Nullable
    public PagedList<Video> getVideos() {
        return this.videos;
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
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        long totalViews = getTotalViews();
        int totalVideos = ((((getTotalVideos() + 59) * 59) + ((int) (totalViews ^ (totalViews >>> 32)))) * 59) + getRenderType();
        Integer selectedVideoIndex = getSelectedVideoIndex();
        int i = totalVideos * 59;
        int i2 = 43;
        if (selectedVideoIndex == null) {
            hashCode = 43;
        } else {
            hashCode = selectedVideoIndex.hashCode();
        }
        int i3 = i + hashCode;
        String playlistId = getPlaylistId();
        int i4 = i3 * 59;
        if (playlistId == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = playlistId.hashCode();
        }
        int i5 = i4 + hashCode2;
        String title = getTitle();
        int i6 = i5 * 59;
        if (title == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = title.hashCode();
        }
        int i7 = i6 + hashCode3;
        String description = getDescription();
        int i8 = i7 * 59;
        if (description == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = description.hashCode();
        }
        int i9 = i8 + hashCode4;
        List<Thumbnail> thumbnails = getThumbnails();
        int i10 = i9 * 59;
        if (thumbnails == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = thumbnails.hashCode();
        }
        int i11 = i10 + hashCode5;
        PagedList<Video> videos = getVideos();
        int i12 = i11 * 59;
        if (videos == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = videos.hashCode();
        }
        int i13 = i12 + hashCode6;
        String totalVideosText = getTotalVideosText();
        int i14 = i13 * 59;
        if (totalVideosText == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = totalVideosText.hashCode();
        }
        int i15 = i14 + hashCode7;
        String videoCountShortText = getVideoCountShortText();
        int i16 = i15 * 59;
        if (videoCountShortText == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = videoCountShortText.hashCode();
        }
        int i17 = i16 + hashCode8;
        String totalViewsText = getTotalViewsText();
        int i18 = i17 * 59;
        if (totalViewsText == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = totalViewsText.hashCode();
        }
        int i19 = i18 + hashCode9;
        String updateTime = getUpdateTime();
        int i20 = i19 * 59;
        if (updateTime == null) {
            hashCode10 = 43;
        } else {
            hashCode10 = updateTime.hashCode();
        }
        int i21 = i20 + hashCode10;
        Author author = getAuthor();
        int i22 = i21 * 59;
        if (author == null) {
            hashCode11 = 43;
        } else {
            hashCode11 = author.hashCode();
        }
        int i23 = i22 + hashCode11;
        NavigationEndpoint playAllEndpoint = getPlayAllEndpoint();
        int i24 = i23 * 59;
        if (playAllEndpoint == null) {
            hashCode12 = 43;
        } else {
            hashCode12 = playAllEndpoint.hashCode();
        }
        int i25 = i24 + hashCode12;
        NavigationEndpoint detailEndpoint = getDetailEndpoint();
        int i26 = i25 * 59;
        if (detailEndpoint == null) {
            hashCode13 = 43;
        } else {
            hashCode13 = detailEndpoint.hashCode();
        }
        int i27 = i26 + hashCode13;
        String shareUrl = getShareUrl();
        int i28 = i27 * 59;
        if (shareUrl != null) {
            i2 = shareUrl.hashCode();
        }
        return i28 + i2;
    }

    public void setAuthor(@Nullable Author author) {
        this.author = author;
    }

    public void setDescription(@Nullable String str) {
        this.description = str;
    }

    public void setDetailEndpoint(NavigationEndpoint navigationEndpoint) {
        this.detailEndpoint = navigationEndpoint;
    }

    public void setPlayAllEndpoint(@Nullable NavigationEndpoint navigationEndpoint) {
        this.playAllEndpoint = navigationEndpoint;
    }

    public void setPlaylistId(String str) {
        this.playlistId = str;
    }

    public void setRenderType(int i) {
        this.renderType = i;
    }

    public void setSelectedVideoIndex(Integer num) {
        this.selectedVideoIndex = num;
    }

    public void setShareUrl(String str) {
        this.shareUrl = str;
    }

    public void setThumbnails(List<Thumbnail> list) {
        this.thumbnails = list;
    }

    public void setTitle(String str) {
        this.title = str;
    }

    public void setTotalVideos(int i) {
        this.totalVideos = i;
    }

    public void setTotalVideosText(@Nullable String str) {
        this.totalVideosText = str;
    }

    public void setTotalViews(long j) {
        this.totalViews = j;
    }

    public void setTotalViewsText(@Nullable String str) {
        this.totalViewsText = str;
    }

    public void setUpdateTime(@Nullable String str) {
        this.updateTime = str;
    }

    public void setVideoCountShortText(String str) {
        this.videoCountShortText = str;
    }

    public void setVideos(@Nullable PagedList<Video> pagedList) {
        this.videos = pagedList;
    }

    public String toString() {
        String playlistId = getPlaylistId();
        String title = getTitle();
        String description = getDescription();
        List<Thumbnail> thumbnails = getThumbnails();
        PagedList<Video> videos = getVideos();
        Integer selectedVideoIndex = getSelectedVideoIndex();
        int totalVideos = getTotalVideos();
        String totalVideosText = getTotalVideosText();
        String videoCountShortText = getVideoCountShortText();
        long totalViews = getTotalViews();
        String totalViewsText = getTotalViewsText();
        String updateTime = getUpdateTime();
        Author author = getAuthor();
        NavigationEndpoint playAllEndpoint = getPlayAllEndpoint();
        NavigationEndpoint detailEndpoint = getDetailEndpoint();
        String shareUrl = getShareUrl();
        int renderType = getRenderType();
        return "Playlist(playlistId=" + playlistId + ", title=" + title + ", description=" + description + ", thumbnails=" + thumbnails + ", videos=" + videos + ", selectedVideoIndex=" + selectedVideoIndex + ", totalVideos=" + totalVideos + ", totalVideosText=" + totalVideosText + ", videoCountShortText=" + videoCountShortText + ", totalViews=" + totalViews + ", totalViewsText=" + totalViewsText + ", updateTime=" + updateTime + ", author=" + author + ", playAllEndpoint=" + playAllEndpoint + ", detailEndpoint=" + detailEndpoint + ", shareUrl=" + shareUrl + ", renderType=" + renderType + ")";
    }
}
