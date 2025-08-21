package com.snaptube.dataadapter.model;

import java.util.List;
/* loaded from: classes3.dex */
public class WatchHistory {
    private List<Button> buttons;
    private PagedList<Video> videoList;

    /* loaded from: classes3.dex */
    public static class WatchHistoryBuilder {
        private List<Button> buttons;
        private PagedList<Video> videoList;

        public WatchHistory build() {
            return new WatchHistory(this.videoList, this.buttons);
        }

        public WatchHistoryBuilder buttons(List<Button> list) {
            this.buttons = list;
            return this;
        }

        public String toString() {
            PagedList<Video> pagedList = this.videoList;
            List<Button> list = this.buttons;
            return "WatchHistory.WatchHistoryBuilder(videoList=" + pagedList + ", buttons=" + list + ")";
        }

        public WatchHistoryBuilder videoList(PagedList<Video> pagedList) {
            this.videoList = pagedList;
            return this;
        }
    }

    public WatchHistory(PagedList<Video> pagedList, List<Button> list) {
        this.videoList = pagedList;
        this.buttons = list;
    }

    public static WatchHistoryBuilder builder() {
        return new WatchHistoryBuilder();
    }

    public boolean canEqual(Object obj) {
        return obj instanceof WatchHistory;
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof WatchHistory)) {
            return false;
        }
        WatchHistory watchHistory = (WatchHistory) obj;
        if (!watchHistory.canEqual(this)) {
            return false;
        }
        PagedList<Video> videoList = getVideoList();
        PagedList<Video> videoList2 = watchHistory.getVideoList();
        if (videoList != null ? !videoList.equals(videoList2) : videoList2 != null) {
            return false;
        }
        List<Button> buttons = getButtons();
        List<Button> buttons2 = watchHistory.getButtons();
        if (buttons != null ? buttons.equals(buttons2) : buttons2 == null) {
            return true;
        }
        return false;
    }

    public List<Button> getButtons() {
        return this.buttons;
    }

    public PagedList<Video> getVideoList() {
        return this.videoList;
    }

    public int hashCode() {
        int hashCode;
        PagedList<Video> videoList = getVideoList();
        int i = 43;
        if (videoList == null) {
            hashCode = 43;
        } else {
            hashCode = videoList.hashCode();
        }
        List<Button> buttons = getButtons();
        int i2 = (hashCode + 59) * 59;
        if (buttons != null) {
            i = buttons.hashCode();
        }
        return i2 + i;
    }

    public void setButtons(List<Button> list) {
        this.buttons = list;
    }

    public void setVideoList(PagedList<Video> pagedList) {
        this.videoList = pagedList;
    }

    public String toString() {
        PagedList<Video> videoList = getVideoList();
        List<Button> buttons = getButtons();
        return "WatchHistory(videoList=" + videoList + ", buttons=" + buttons + ")";
    }
}
