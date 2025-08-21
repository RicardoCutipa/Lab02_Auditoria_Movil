package com.snaptube.premium.mixed_list.view.card;

import com.snaptube.dataadapter.IYouTubeDataAdapter;
import dagger.internal.InjectedFieldSignature;
import o.yp4;
/* loaded from: classes4.dex */
public abstract class b implements yp4 {
    @InjectedFieldSignature("com.snaptube.premium.mixed_list.view.card.YoutubeHistoryListVideoHeaderCardViewHolder.youTubeDataAdapter")
    public static void a(YoutubeHistoryListVideoHeaderCardViewHolder youtubeHistoryListVideoHeaderCardViewHolder, IYouTubeDataAdapter iYouTubeDataAdapter) {
        youtubeHistoryListVideoHeaderCardViewHolder.p = iYouTubeDataAdapter;
    }
}
