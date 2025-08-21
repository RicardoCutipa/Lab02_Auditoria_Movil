package com.snaptube.dataadapter.youtube;

import com.snaptube.dataadapter.model.NavigationEndpoint;
import com.snaptube.dataadapter.model.PageType;
/* loaded from: classes3.dex */
public class Endpoints {
    private static final String YOUTUBE_BASE_URL = "https://www.youtube.com";
    private static final String YOUTUBE_MOBILE_BASE_URL = "https://m.youtube.com";
    private static final String YOUTUBE_MUSIC_BASE_URL = "https://music.youtube.com";

    public static NavigationEndpoint channelChannels(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/channel/" + str + "/channels").type(PageType.CHANNEL_CHANNELS).build();
    }

    public static NavigationEndpoint channelHome(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/channel/" + str).type(PageType.CHANNEL).build();
    }

    public static NavigationEndpoint channelPath(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com" + str).type(PageType.CHANNEL).build();
    }

    public static NavigationEndpoint channelTab(String str, String str2, PageType pageType) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com" + str + "?tabId=" + str2).type(pageType).build();
    }

    public static NavigationEndpoint channelVideo() {
        return NavigationEndpoint.builder().url("https://www.youtube.com/user/videos").type(PageType.CHANNEL_VIDEOS).build();
    }

    public static NavigationEndpoint music(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://music.youtube.com/watch?v=" + str).type(PageType.WATCH).build();
    }

    public static NavigationEndpoint musicPlaylist(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://music.youtube.com/playlist?list=" + str).type(PageType.PLAYLIST).build();
    }

    public static NavigationEndpoint playlist(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/playlist?list=" + str).type(PageType.PLAYLIST).build();
    }

    public static NavigationEndpoint playlistWithMobile(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://m.youtube.com/playlist?list=" + str).type(PageType.PLAYLIST).build();
    }

    public static NavigationEndpoint shorts(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/shorts/" + str).type(PageType.WATCH).build();
    }

    public static NavigationEndpoint userChannels(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/user/" + str + "/channels").type(PageType.USER_CHANNELS).build();
    }

    public static NavigationEndpoint userHome(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/user/" + str).type(PageType.USER).build();
    }

    public static NavigationEndpoint userType(PageType pageType) {
        return NavigationEndpoint.builder().url("https://www.youtube.com/user/videos").type(pageType).build();
    }

    public static NavigationEndpoint watch(String str) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/watch?v=" + str).type(PageType.WATCH).build();
    }

    public static NavigationEndpoint watch(String str, String str2) {
        NavigationEndpoint.NavigationEndpointBuilder builder = NavigationEndpoint.builder();
        return builder.url("https://www.youtube.com/watch?v=" + str + "&list=" + str2).type(PageType.WATCH).build();
    }
}
