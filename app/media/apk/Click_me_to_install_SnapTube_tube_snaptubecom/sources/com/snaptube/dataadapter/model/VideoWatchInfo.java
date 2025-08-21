package com.snaptube.dataadapter.model;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Map;
/* loaded from: classes3.dex */
public class VideoWatchInfo {
    private VideoActions actions;
    private List<CaptionTrack> captionTracks;
    private Continuation commentContinuation;
    private String description;
    private Playlist playlist;
    private Map<String, Object> recommendReportExtra;
    private PagedList<Video> recommendedVideos;
    private PagedList<ContentCollection> recommends;
    private List<Tracking> trackings;
    private Video video;

    /* loaded from: classes3.dex */
    public static class VideoWatchInfoBuilder {
        private VideoActions actions;
        private ArrayList<CaptionTrack> captionTracks;
        private Continuation commentContinuation;
        private String description;
        private Playlist playlist;
        private Map<String, Object> recommendReportExtra;
        private PagedList<Video> recommendedVideos;
        private PagedList<ContentCollection> recommends;
        private ArrayList<Tracking> trackings;
        private Video video;

        public VideoWatchInfoBuilder actions(VideoActions videoActions) {
            this.actions = videoActions;
            return this;
        }

        public VideoWatchInfo build() {
            int size;
            List emptyList;
            int size2;
            List emptyList2;
            ArrayList<Tracking> arrayList = this.trackings;
            if (arrayList == null) {
                size = 0;
            } else {
                size = arrayList.size();
            }
            if (size != 0) {
                if (size != 1) {
                    emptyList = Collections.unmodifiableList(new ArrayList(this.trackings));
                } else {
                    emptyList = Collections.singletonList(this.trackings.get(0));
                }
            } else {
                emptyList = Collections.emptyList();
            }
            List list = emptyList;
            ArrayList<CaptionTrack> arrayList2 = this.captionTracks;
            if (arrayList2 == null) {
                size2 = 0;
            } else {
                size2 = arrayList2.size();
            }
            if (size2 != 0) {
                if (size2 != 1) {
                    emptyList2 = Collections.unmodifiableList(new ArrayList(this.captionTracks));
                } else {
                    emptyList2 = Collections.singletonList(this.captionTracks.get(0));
                }
            } else {
                emptyList2 = Collections.emptyList();
            }
            return new VideoWatchInfo(this.video, this.description, this.playlist, this.actions, list, this.commentContinuation, emptyList2, this.recommends, this.recommendedVideos, this.recommendReportExtra);
        }

        public VideoWatchInfoBuilder captionTrack(CaptionTrack captionTrack) {
            if (this.captionTracks == null) {
                this.captionTracks = new ArrayList<>();
            }
            this.captionTracks.add(captionTrack);
            return this;
        }

        public VideoWatchInfoBuilder captionTracks(Collection<? extends CaptionTrack> collection) {
            if (collection != null) {
                if (this.captionTracks == null) {
                    this.captionTracks = new ArrayList<>();
                }
                this.captionTracks.addAll(collection);
                return this;
            }
            throw new NullPointerException("captionTracks cannot be null");
        }

        public VideoWatchInfoBuilder clearCaptionTracks() {
            ArrayList<CaptionTrack> arrayList = this.captionTracks;
            if (arrayList != null) {
                arrayList.clear();
            }
            return this;
        }

        public VideoWatchInfoBuilder clearTrackings() {
            ArrayList<Tracking> arrayList = this.trackings;
            if (arrayList != null) {
                arrayList.clear();
            }
            return this;
        }

        public VideoWatchInfoBuilder commentContinuation(Continuation continuation) {
            this.commentContinuation = continuation;
            return this;
        }

        public VideoWatchInfoBuilder description(String str) {
            this.description = str;
            return this;
        }

        public VideoWatchInfoBuilder playlist(Playlist playlist) {
            this.playlist = playlist;
            return this;
        }

        public VideoWatchInfoBuilder recommendReportExtra(Map<String, Object> map) {
            this.recommendReportExtra = map;
            return this;
        }

        public VideoWatchInfoBuilder recommendedVideos(PagedList<Video> pagedList) {
            this.recommendedVideos = pagedList;
            return this;
        }

        public VideoWatchInfoBuilder recommends(PagedList<ContentCollection> pagedList) {
            this.recommends = pagedList;
            return this;
        }

        public String toString() {
            Video video = this.video;
            String str = this.description;
            Playlist playlist = this.playlist;
            VideoActions videoActions = this.actions;
            ArrayList<Tracking> arrayList = this.trackings;
            Continuation continuation = this.commentContinuation;
            ArrayList<CaptionTrack> arrayList2 = this.captionTracks;
            PagedList<ContentCollection> pagedList = this.recommends;
            PagedList<Video> pagedList2 = this.recommendedVideos;
            Map<String, Object> map = this.recommendReportExtra;
            return "VideoWatchInfo.VideoWatchInfoBuilder(video=" + video + ", description=" + str + ", playlist=" + playlist + ", actions=" + videoActions + ", trackings=" + arrayList + ", commentContinuation=" + continuation + ", captionTracks=" + arrayList2 + ", recommends=" + pagedList + ", recommendedVideos=" + pagedList2 + ", recommendReportExtra=" + map + ")";
        }

        public VideoWatchInfoBuilder tracking(Tracking tracking) {
            if (this.trackings == null) {
                this.trackings = new ArrayList<>();
            }
            this.trackings.add(tracking);
            return this;
        }

        public VideoWatchInfoBuilder trackings(Collection<? extends Tracking> collection) {
            if (collection != null) {
                if (this.trackings == null) {
                    this.trackings = new ArrayList<>();
                }
                this.trackings.addAll(collection);
                return this;
            }
            throw new NullPointerException("trackings cannot be null");
        }

        public VideoWatchInfoBuilder video(Video video) {
            this.video = video;
            return this;
        }
    }

    public VideoWatchInfo(Video video, String str, Playlist playlist, VideoActions videoActions, List<Tracking> list, Continuation continuation, List<CaptionTrack> list2, PagedList<ContentCollection> pagedList, PagedList<Video> pagedList2, Map<String, Object> map) {
        this.video = video;
        this.description = str;
        this.playlist = playlist;
        this.actions = videoActions;
        this.trackings = list;
        this.commentContinuation = continuation;
        this.captionTracks = list2;
        this.recommends = pagedList;
        this.recommendedVideos = pagedList2;
        this.recommendReportExtra = map;
    }

    public static VideoWatchInfoBuilder builder() {
        return new VideoWatchInfoBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof VideoWatchInfo;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof VideoWatchInfo)) {
            return false;
        }
        VideoWatchInfo videoWatchInfo = (VideoWatchInfo) obj;
        if (!videoWatchInfo.canEqual(this)) {
            return false;
        }
        Video video = getVideo();
        Video video2 = videoWatchInfo.getVideo();
        if (video != null ? !video.equals(video2) : video2 != null) {
            return false;
        }
        String description = getDescription();
        String description2 = videoWatchInfo.getDescription();
        if (description != null ? !description.equals(description2) : description2 != null) {
            return false;
        }
        Playlist playlist = getPlaylist();
        Playlist playlist2 = videoWatchInfo.getPlaylist();
        if (playlist != null ? !playlist.equals(playlist2) : playlist2 != null) {
            return false;
        }
        VideoActions actions = getActions();
        VideoActions actions2 = videoWatchInfo.getActions();
        if (actions != null ? !actions.equals(actions2) : actions2 != null) {
            return false;
        }
        List<Tracking> trackings = getTrackings();
        List<Tracking> trackings2 = videoWatchInfo.getTrackings();
        if (trackings != null ? !trackings.equals(trackings2) : trackings2 != null) {
            return false;
        }
        Continuation commentContinuation = getCommentContinuation();
        Continuation commentContinuation2 = videoWatchInfo.getCommentContinuation();
        if (commentContinuation != null ? !commentContinuation.equals(commentContinuation2) : commentContinuation2 != null) {
            return false;
        }
        List<CaptionTrack> captionTracks = getCaptionTracks();
        List<CaptionTrack> captionTracks2 = videoWatchInfo.getCaptionTracks();
        if (captionTracks != null ? !captionTracks.equals(captionTracks2) : captionTracks2 != null) {
            return false;
        }
        PagedList<ContentCollection> recommends = getRecommends();
        PagedList<ContentCollection> recommends2 = videoWatchInfo.getRecommends();
        if (recommends != null ? !recommends.equals(recommends2) : recommends2 != null) {
            return false;
        }
        PagedList<Video> recommendedVideos = getRecommendedVideos();
        PagedList<Video> recommendedVideos2 = videoWatchInfo.getRecommendedVideos();
        if (recommendedVideos != null ? !recommendedVideos.equals(recommendedVideos2) : recommendedVideos2 != null) {
            return false;
        }
        Map<String, Object> recommendReportExtra = getRecommendReportExtra();
        Map<String, Object> recommendReportExtra2 = videoWatchInfo.getRecommendReportExtra();
        if (recommendReportExtra != null ? recommendReportExtra.equals(recommendReportExtra2) : recommendReportExtra2 == null) {
            return true;
        }
        return false;
    }

    public VideoActions getActions() {
        return this.actions;
    }

    public List<CaptionTrack> getCaptionTracks() {
        return this.captionTracks;
    }

    public Continuation getCommentContinuation() {
        return this.commentContinuation;
    }

    public String getDescription() {
        return this.description;
    }

    public Playlist getPlaylist() {
        return this.playlist;
    }

    public Map<String, Object> getRecommendReportExtra() {
        return this.recommendReportExtra;
    }

    public PagedList<Video> getRecommendedVideos() {
        return this.recommendedVideos;
    }

    public PagedList<ContentCollection> getRecommends() {
        return this.recommends;
    }

    public List<Tracking> getTrackings() {
        return this.trackings;
    }

    public Video getVideo() {
        return this.video;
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
        Video video = getVideo();
        int i = 43;
        if (video == null) {
            hashCode = 43;
        } else {
            hashCode = video.hashCode();
        }
        String description = getDescription();
        int i2 = (hashCode + 59) * 59;
        if (description == null) {
            hashCode2 = 43;
        } else {
            hashCode2 = description.hashCode();
        }
        int i3 = i2 + hashCode2;
        Playlist playlist = getPlaylist();
        int i4 = i3 * 59;
        if (playlist == null) {
            hashCode3 = 43;
        } else {
            hashCode3 = playlist.hashCode();
        }
        int i5 = i4 + hashCode3;
        VideoActions actions = getActions();
        int i6 = i5 * 59;
        if (actions == null) {
            hashCode4 = 43;
        } else {
            hashCode4 = actions.hashCode();
        }
        int i7 = i6 + hashCode4;
        List<Tracking> trackings = getTrackings();
        int i8 = i7 * 59;
        if (trackings == null) {
            hashCode5 = 43;
        } else {
            hashCode5 = trackings.hashCode();
        }
        int i9 = i8 + hashCode5;
        Continuation commentContinuation = getCommentContinuation();
        int i10 = i9 * 59;
        if (commentContinuation == null) {
            hashCode6 = 43;
        } else {
            hashCode6 = commentContinuation.hashCode();
        }
        int i11 = i10 + hashCode6;
        List<CaptionTrack> captionTracks = getCaptionTracks();
        int i12 = i11 * 59;
        if (captionTracks == null) {
            hashCode7 = 43;
        } else {
            hashCode7 = captionTracks.hashCode();
        }
        int i13 = i12 + hashCode7;
        PagedList<ContentCollection> recommends = getRecommends();
        int i14 = i13 * 59;
        if (recommends == null) {
            hashCode8 = 43;
        } else {
            hashCode8 = recommends.hashCode();
        }
        int i15 = i14 + hashCode8;
        PagedList<Video> recommendedVideos = getRecommendedVideos();
        int i16 = i15 * 59;
        if (recommendedVideos == null) {
            hashCode9 = 43;
        } else {
            hashCode9 = recommendedVideos.hashCode();
        }
        int i17 = i16 + hashCode9;
        Map<String, Object> recommendReportExtra = getRecommendReportExtra();
        int i18 = i17 * 59;
        if (recommendReportExtra != null) {
            i = recommendReportExtra.hashCode();
        }
        return i18 + i;
    }

    public void setActions(VideoActions videoActions) {
        this.actions = videoActions;
    }

    public void setCaptionTracks(List<CaptionTrack> list) {
        this.captionTracks = list;
    }

    public void setCommentContinuation(Continuation continuation) {
        this.commentContinuation = continuation;
    }

    public void setDescription(String str) {
        this.description = str;
    }

    public void setPlaylist(Playlist playlist) {
        this.playlist = playlist;
    }

    public void setRecommendReportExtra(Map<String, Object> map) {
        this.recommendReportExtra = map;
    }

    public void setRecommendedVideos(PagedList<Video> pagedList) {
        this.recommendedVideos = pagedList;
    }

    public void setRecommends(PagedList<ContentCollection> pagedList) {
        this.recommends = pagedList;
    }

    public void setTrackings(List<Tracking> list) {
        this.trackings = list;
    }

    public void setVideo(Video video) {
        this.video = video;
    }

    public String toString() {
        Video video = getVideo();
        String description = getDescription();
        Playlist playlist = getPlaylist();
        VideoActions actions = getActions();
        List<Tracking> trackings = getTrackings();
        Continuation commentContinuation = getCommentContinuation();
        List<CaptionTrack> captionTracks = getCaptionTracks();
        PagedList<ContentCollection> recommends = getRecommends();
        PagedList<Video> recommendedVideos = getRecommendedVideos();
        Map<String, Object> recommendReportExtra = getRecommendReportExtra();
        return "VideoWatchInfo(video=" + video + ", description=" + description + ", playlist=" + playlist + ", actions=" + actions + ", trackings=" + trackings + ", commentContinuation=" + commentContinuation + ", captionTracks=" + captionTracks + ", recommends=" + recommends + ", recommendedVideos=" + recommendedVideos + ", recommendReportExtra=" + recommendReportExtra + ")";
    }
}
