package o;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import com.google.android.gms.auth.api.proxy.AuthApiStatusCodes;
import com.snaptube.mixed_list.R$layout;
import com.snaptube.mixed_list.view.card.FixedIconGridViewHolder;
import com.snaptube.mixed_list.view.card.PlayableViewHolder;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.em.common.protomodel.Card;
import javax.inject.Inject;
/* loaded from: classes3.dex */
public class ax0 implements hm6 {
    public final vc3 a;
    @Inject
    wc3 b;

    /* loaded from: classes3.dex */
    public interface a {
        void x(ax0 ax0Var);
    }

    public ax0(Context context, vc3 vc3Var) {
        ((a) fb1.a(context)).x(this);
        this.a = vc3Var;
    }

    public static int a(int i) {
        switch (i) {
            case 1:
                return R$layout.card_progress;
            case 2:
                return R$layout.card_load_failed;
            case 13:
                return R$layout.card_creator_view_all;
            case 14:
                return R$layout.card_creator_view_more;
            case 15:
                return R$layout.card_medium_video;
            case 23:
                return R$layout.card_feed_video_detail;
            case 26:
                return R$layout.card_related_text;
            case 27:
                return R$layout.card_horizontal_tags_container;
            case 1000:
                return R$layout.card_common_video;
            case 1001:
            case 1003:
            case 1159:
            case 1202:
            case AD_LOAD_TOO_FREQUENTLY_VALUE:
                if (GlobalConfig.useNotFullScreenVideoCard()) {
                    return R$layout.card_big_cover_video_not_full_screen;
                }
                if (GlobalConfig.useVideoCardV2()) {
                    return R$layout.card_big_cover_video_v2;
                }
                return R$layout.card_big_cover_video;
            case 1002:
                return R$layout.card_simple_video;
            case 1005:
                return R$layout.card_recommended_video;
            case 1020:
                return R$layout.card_snaplist;
            case 1024:
                return R$layout.card_recommended_snaplist;
            case 1042:
                return R$layout.card_singer_brief;
            case 1060:
                return R$layout.card_strip_button;
            case 1061:
                return R$layout.card_square_button;
            case 1062:
                return R$layout.card_browse_channels;
            case 1080:
                return R$layout.card_cover;
            case 1081:
                return R$layout.card_cover_size_not_fixed;
            case 1100:
                return R$layout.card_cover_info;
            case 1101:
                return R$layout.card_song_info;
            case 1120:
                return R$layout.card_text;
            case 1121:
                return R$layout.card_tab_list;
            case 1122:
                return R$layout.card_search_text;
            case 1123:
                return R$layout.card_search_category;
            case 1140:
                return R$layout.card_promo;
            case 1152:
                return R$layout.card_creator_mini;
            case 1155:
                return R$layout.card_creator_video_empty;
            case 1162:
                return R$layout.card_carousel_banner;
            case 1164:
                return R$layout.card_multi_resolution_video;
            case 1165:
                return R$layout.card_banner;
            case 1166:
                return R$layout.card_comment;
            case 1167:
                return R$layout.card_simple_header;
            case 1168:
                return R$layout.card_comment_with_video;
            case 1169:
                return R$layout.card_empty_comments;
            case 1170:
                return R$layout.card_local_header_with_icon;
            case 1172:
                return R$layout.card_creator_preview_video;
            case 1174:
                return R$layout.card_grid_small_video;
            case 1175:
                return R$layout.card_playlist_info;
            case 1176:
                return R$layout.card_grid_playlist;
            case 1178:
                return R$layout.youtube_card_big_cover_video;
            case 1179:
                return R$layout.flat_channel_card;
            case 1180:
                return R$layout.card_square_channel;
            case 1181:
                return R$layout.card_channel_about_header;
            case 1182:
                return R$layout.card_channel_about_body;
            case 1184:
                return R$layout.card_youtube_channels_empty;
            case 1191:
                return R$layout.card_channel_home_author;
            case 1192:
                return R$layout.card_load_more;
            case 1198:
                return R$layout.card_load_end;
            case 1203:
                return R$layout.card_playlist_middle;
            case 1205:
                return R$layout.card_playlist_radio;
            case 1206:
                return R$layout.card_playlist_middle_mix;
            case 1207:
                return R$layout.card_playlist_big;
            case 1500:
                return R$layout.card_mini_banner;
            case 1501:
                return R$layout.card_hashtag_text;
            case 1502:
                return R$layout.card_fixed_icon;
            case 1503:
                return R$layout.card_immersive_video;
            case 1507:
                return R$layout.card_header_with_only_bold_text_card;
            case 1512:
                return R$layout.card_youtube_large_ads_video;
            case 1513:
                return R$layout.card_youtube_mini_ads_video;
            case 1514:
                return R$layout.card_horizontal_sliding_collection_ads_video;
            case 1515:
                return R$layout.card_collection_video;
            case 1516:
                return R$layout.card_collection_more;
            case 1518:
                return R$layout.card_fixed_icon_with_background;
            case 1519:
                return R$layout.card_fixed_icon_container_v2;
            case 1527:
                return R$layout.card_horizontal_sliding_collection_ads_video;
            case 1530:
                return R$layout.card_home_login_guide;
            case 2000:
                return R$layout.card_horizontal_sliding;
            case 2001:
                return R$layout.card_grid_container;
            case 2002:
                return R$layout.card_vertical_list;
            case 2003:
                return R$layout.card_unlimited_gird_container;
            case 2005:
                return R$layout.card_complex_special;
            case 2008:
                return R$layout.card_hot_music_searches;
            case 2009:
                return R$layout.card_board_container;
            case 2011:
                return R$layout.card_carousel_container;
            case 2012:
                return R$layout.card_recommended_horizontal_sliding;
            case 2013:
                return R$layout.card_special_tab_sliding_list;
            case 2014:
                return R$layout.card_creator_horizontal_list;
            case 2017:
            case 2023:
            case 2100:
                return R$layout.card_horizontal_sliding_without_header;
            case 2027:
                return R$layout.card_hot_music_searches;
            case 2028:
                return R$layout.card_horizontal_youtube_channel;
            case 2029:
                return R$layout.card_search_result_collection;
            case 2030:
                return R$layout.card_search_horizontal_list;
            case 2031:
                return R$layout.card_search_albums_item;
            case 2032:
                return R$layout.card_search_hero_mix;
            case 2035:
                return R$layout.card_search_mix;
            case 2036:
                return R$layout.card_search_horizontal_list;
            case 2037:
                return R$layout.card_search_also_item;
            case 2038:
                return R$layout.card_search_single_hero_mix;
            case 2041:
                return R$layout.card_search_horizontal_list;
            case 2042:
                return R$layout.card_search_adult_site_item;
            case 2044:
                return R$layout.card_shorts_horizontal_list;
            case 2101:
                return R$layout.card_fixed_icon_grid;
            case AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS /* 3000 */:
                return R$layout.card_alert;
            case 3001:
                return R$layout.card_debug_placeholder;
            case 10000:
                return R$layout.card_ranking_video;
            case AD_NO_FILL_VALUE:
                return R$layout.card_ranking_update_time;
            default:
                return R$layout.card_empty;
        }
    }

    public wu4 b(RxFragment rxFragment, int i, View view) {
        if (i != 1) {
            if (i != 2) {
                if (i != 26) {
                    if (i != 27) {
                        if (i != 1023) {
                            if (i != 1024) {
                                if (i != 1080 && i != 1081 && i != 1100 && i != 1101) {
                                    if (i != 1159) {
                                        if (i != 1160) {
                                            switch (i) {
                                                case 13:
                                                case 14:
                                                case 15:
                                                case 16:
                                                case 1020:
                                                case 1042:
                                                case 1167:
                                                case 1169:
                                                case 1170:
                                                case 1172:
                                                case 1180:
                                                case 1500:
                                                case 1501:
                                                case 1502:
                                                case 1507:
                                                case 1516:
                                                case 1518:
                                                case 2031:
                                                case 2037:
                                                case 2038:
                                                case AuthApiStatusCodes.AUTH_API_INVALID_CREDENTIALS /* 3000 */:
                                                case 3001:
                                                case AD_NO_FILL_VALUE:
                                                    break;
                                                case 23:
                                                    return new ef2(rxFragment, view, this.a);
                                                case 1005:
                                                case 1515:
                                                    return new km8(rxFragment, view, this.a);
                                                case 1155:
                                                    return new m22(rxFragment, view, this.a);
                                                case 1164:
                                                    return new com.snaptube.mixed_list.view.card.a(rxFragment, view, this.a);
                                                case 1165:
                                                    return new iu(rxFragment, view, this.a);
                                                case 1175:
                                                    return new ew5(rxFragment, view, this.a);
                                                case 1176:
                                                case 1203:
                                                case 1205:
                                                case 1206:
                                                case 1207:
                                                    return new kq4(rxFragment, view, this.a);
                                                case 1179:
                                                    return new rk0(rxFragment, view, this.a);
                                                case 1181:
                                                    return new ak0(rxFragment, view, this.a);
                                                case 1182:
                                                    return new zj0(rxFragment, view, this.a);
                                                case 1191:
                                                    return new ik0(rxFragment, view, this.a);
                                                case 1202:
                                                    break;
                                                case 1512:
                                                    return new w69(rxFragment, view, this.a);
                                                case 1513:
                                                    return new x79(rxFragment, view, this.a);
                                                case 1519:
                                                    return new pm2(rxFragment, view, this.a);
                                                case 2000:
                                                case 2017:
                                                    break;
                                                case 2001:
                                                case 2003:
                                                case 2005:
                                                    return new tz2(rxFragment, view, this.a);
                                                case 2002:
                                                case 2009:
                                                    return new sl8(rxFragment, view, this.a);
                                                case 2008:
                                                    return new jx6(rxFragment, view, this.a);
                                                case 2011:
                                                    return new aj0(rxFragment, view, this.a);
                                                case 2012:
                                                    return new pd6(rxFragment, view, this.a);
                                                case 2013:
                                                    return new ej7(rxFragment, view, this.a);
                                                case 2023:
                                                case 2028:
                                                    return h53.g1(rxFragment, view, this.a);
                                                case 2027:
                                                    return new mw6(rxFragment, view, this.a);
                                                case 2029:
                                                    return new s82(rxFragment, view, this.a);
                                                case 2030:
                                                case 2036:
                                                    return new kw6(rxFragment, view, this.a);
                                                case 2032:
                                                    return new lx6(rxFragment, view, this.a);
                                                case 2041:
                                                    return new iw6(rxFragment, view, this.a);
                                                case 2042:
                                                    return new hw6(rxFragment, view, this.a);
                                                case 2100:
                                                    return new at4(rxFragment, view, this.a);
                                                case 2101:
                                                    return new FixedIconGridViewHolder(rxFragment, view, this.a);
                                                case AD_LOAD_TOO_FREQUENTLY_VALUE:
                                                    return new ay(rxFragment, view, this.a);
                                                default:
                                                    switch (i) {
                                                        case 1000:
                                                        case 1002:
                                                            break;
                                                        case 1001:
                                                        case 1003:
                                                            break;
                                                        default:
                                                            switch (i) {
                                                                case 1060:
                                                                case 1061:
                                                                case 1062:
                                                                    break;
                                                                default:
                                                                    switch (i) {
                                                                        case 1120:
                                                                            return new u82(rxFragment, view, this.a);
                                                                        case 1121:
                                                                        case 1122:
                                                                            break;
                                                                        case 1123:
                                                                            return new z53(rxFragment, view, this.a);
                                                                        default:
                                                                            return new b32(rxFragment, view, this.a);
                                                                    }
                                                            }
                                                    }
                                            }
                                        }
                                    }
                                    return new PlayableViewHolder(rxFragment, view, this.a, false);
                                }
                            } else {
                                return new md6(rxFragment, view, this.a);
                            }
                        }
                    }
                    return new h53(rxFragment, view, this.a);
                }
                return new bw0(rxFragment, view, this.a);
            }
            return new u44(rxFragment, view, this.a);
        }
        return new n56(rxFragment, view, this.a);
    }

    @Override // o.hm6
    /* renamed from: c */
    public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        View a2;
        wu4 b;
        int g2 = this.b.g2(i);
        if (g2 != 0) {
            a2 = ul3.a(viewGroup.getContext(), g2, viewGroup);
            b = this.b.M0(i, rxFragment, a2, this.a);
            if (b == null) {
                ProductionEnv.errorLog("mixed_list", "failed to create card for cardId: " + i);
                b = new b32(rxFragment, a2, this.a);
            }
        } else {
            a2 = ul3.a(viewGroup.getContext(), a(i), viewGroup);
            b = b(rxFragment, i, a2);
        }
        b.s(i, a2);
        return b;
    }

    @Override // o.hm6
    public int x0(int i, Card card) {
        Integer num;
        if (card == null || (num = card.cardId) == null) {
            return -1;
        }
        return num.intValue();
    }
}
