package com.snaptube.premium.fragment.youtube;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import androidx.annotation.Nullable;
import com.snaptube.dataadapter.plugin.push.impl.IntentUtil;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.CardAnnotation;
import o.ei0;
import o.gu4;
import o.jk1;
import o.ri0;
import o.x69;
/* loaded from: classes4.dex */
public class YtbListExpandFragment extends AdCardInjectFragment {
    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public boolean C4() {
        return false;
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment
    public void Z2() {
        w3().addItemDecoration(new x69(getContext(), jk1.b(getContext(), 16)));
    }

    @Override // com.snaptube.mixed_list.fragment.MixedListFragment, o.vc3
    public boolean g0(Context context, Card card, Intent intent) {
        String str;
        if (context != null && card != null && intent != null) {
            str = intent.getAction();
        } else {
            str = "";
        }
        if ("phoenix.intent.action.channel.list_expand".equals(str)) {
            return u5(card);
        }
        if ("snaptube.intent.action.SHARE".equals(str) || "snaptube.intent.action.GET_SHARE_POS".equals(str)) {
            v5(card, intent);
        }
        return super.g0(context, card, intent);
    }

    @Override // com.snaptube.player_guide.view.BaseSnaptubeFragment, com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
    }

    public boolean u5(Card card) {
        gu4 o3 = o3();
        if (o3 != null) {
            boolean e = ri0.e(card, 20071);
            CardAnnotation c = ri0.c(card, 20071);
            Card.Builder newBuilder = card.newBuilder();
            newBuilder.annotation.remove(c);
            newBuilder.annotation.add(ei0.o(20071, !e ? 1 : 0));
            Card build = newBuilder.build();
            if (!e) {
                return o3.m(card, build, card.subcard, ri0.f(card, 20070));
            }
            return o3.B(card, build, card.subcard, ri0.f(card, 20070));
        }
        return false;
    }

    public void v5(Card card, Intent intent) {
        String str;
        String stringExtra = intent.getStringExtra(IntentUtil.POS);
        Uri parse = Uri.parse(this.S);
        if (TextUtils.isEmpty(stringExtra)) {
            stringExtra = parse.getQueryParameter(IntentUtil.POS);
        }
        if ("youtube_home_channels_top_music".equals(stringExtra)) {
            intent.putExtra(IntentUtil.POS, "youtube_music");
            return;
        }
        String path = parse.getPath();
        if ("/list/youtube/channel/featured".equals(path)) {
            stringExtra = w5(stringExtra);
            str = "channel_home";
        } else if ("/list/youtube/channel/videos".equals(path)) {
            stringExtra = w5(stringExtra);
            str = "channel_videos";
        } else if ("/list/youtube/channel/playlists".equals(path)) {
            stringExtra = w5(stringExtra);
            str = "channel_playlists";
        } else if ("/list/youtube/channel/channels".equals(path)) {
            stringExtra = w5(stringExtra);
            str = "channel_channels";
        } else {
            String u = ri0.u(card);
            if (TextUtils.isEmpty(u)) {
                str = ri0.y(card);
            } else {
                str = u;
            }
        }
        if (!TextUtils.isEmpty(stringExtra)) {
            str = com.snaptube.premium.share.c.m(com.snaptube.premium.share.c.f(stringExtra, str));
        }
        intent.putExtra(IntentUtil.POS, str);
    }

    public final String w5(String str) {
        int lastIndexOf;
        if (TextUtils.isEmpty(str)) {
            return str;
        }
        if ((str.endsWith("channel_home") || str.endsWith("channel_videos") || str.endsWith("channel_playlists") || str.endsWith("channel_channels") || str.endsWith("watch")) && (lastIndexOf = str.lastIndexOf(47)) >= 0) {
            return str.substring(0, lastIndexOf);
        }
        return str;
    }
}
