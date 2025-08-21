package com.snaptube.premium.activity;

import com.snaptube.mixed_list.fragment.AbstractMultiTabFragment;
import com.snaptube.mixed_list.fragment.MixedListFragment;
import com.snaptube.mixed_list.fragment.NetworkMixedListFragment;
import com.snaptube.mixed_list.view.card.PlayableViewHolder;
import com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder;
import com.snaptube.premium.activity.BaseMixedListActivity;
import com.snaptube.premium.activity.ExploreActivity;
import com.snaptube.premium.activity.LandingActivity;
import com.snaptube.premium.activity.VideoWebViewActivity;
import com.snaptube.premium.fragment.HomePageFragment;
import com.snaptube.premium.fragment.youtube.YouTubeLoginFragment;
import com.snaptube.premium.fragment.youtube.YtbWaterFallCommentsFragment;
import com.snaptube.premium.fragment.youtube.a;
import com.snaptube.premium.home.SearchHomeFragment;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.snaptube.premium.mixed_list.view.card.YoutubeHistoryListVideoHeaderCardViewHolder;
import com.snaptube.premium.playback.detail.VideoPlaybackController;
import com.snaptube.premium.playback.detail.VideoPlaybackFragment;
import com.snaptube.premium.share.view.ShareNetworkMediaDialogLayoutImpl;
import com.snaptube.premium.sites.SpeedDialFragment;
import com.snaptube.premium.youtube.PlaylistVideoFragment;
import com.snaptube.premium.ytb_playlist.WatchHistoryAction;
import com.snaptube.search.view.SearchResultListFragment;
import com.snaptube.search.view.YouTubeVideoListFragment;
import o.ak0;
import o.ax0;
import o.ed;
import o.j6;
import o.k22;
import o.kd6;
import o.md6;
import o.tb4;
import o.th3;
import o.vz3;
import o.y55;
import o.y7;
/* loaded from: classes3.dex */
public interface a extends VideoDetailCardViewHolder.i, ExploreActivity.j, YouTubeLoginFragment.b, VideoPlaybackFragment.b, VideoPlaybackController.c0, VideoWebViewActivity.d, SpeedDialFragment.k, LandingActivity.a, BaseMixedListActivity.a, YouTubeVideoListFragment.e, PlaylistVideoFragment.f, SearchResultListFragment.d, kd6.a, AbstractMultiTabFragment.e, y55.a, YouTubeVideoCardViewHolder.d, k22.b, ax0.a, MixedListFragment.j, NetworkMixedListFragment.c, md6.c, YoutubeHistoryListVideoHeaderCardViewHolder.g, vz3.a, tb4.b, ak0.d, YtbWaterFallCommentsFragment.i, a.g, ed.b, PlayableViewHolder.a, y7.d, WatchHistoryAction.f, ShareNetworkMediaDialogLayoutImpl.c, HomePageFragment.e, SearchHomeFragment.b {

    /* renamed from: com.snaptube.premium.activity.a$a  reason: collision with other inner class name */
    /* loaded from: classes3.dex */
    public interface InterfaceC0400a {
        InterfaceC0400a a(j6 j6Var);

        a build();
    }

    void b(YtbVideoDetailsFragment ytbVideoDetailsFragment);

    void i(YtbPlaylistFragment ytbPlaylistFragment);

    th3 w();
}
