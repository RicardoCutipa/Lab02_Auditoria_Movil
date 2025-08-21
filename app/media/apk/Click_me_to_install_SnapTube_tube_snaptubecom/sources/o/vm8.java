package o;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.snaptube.premium.R;
import com.snaptube.premium.mixed_list.view.card.YouTubeVideoCardViewHolder;
import com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
import com.wandoujia.em.common.protomodel.ListPageResponse;
import java.util.Collections;
import java.util.List;
/* loaded from: classes4.dex */
public class vm8 extends ax0 {
    public final vc3 c;

    public vm8(Context context, vc3 vc3Var) {
        super(context, vc3Var);
        this.c = vc3Var;
    }

    public static int a(int i) {
        if (ri0.G(i)) {
            return R.layout.card_ad_unit;
        }
        if (i != 1004) {
            if (i != 1023) {
                if (i != 1178) {
                    if (i != 1183) {
                        if (i != 1194) {
                            if (i != 1198) {
                                if (i != 1203) {
                                    if (i != 2015) {
                                        return ax0.a(i);
                                    }
                                    return R.layout.card_snaplist_horizontal_play;
                                }
                                return R.layout.card_playlist_middle_mix;
                            }
                            return R.layout.card_load_end;
                        }
                        return R.layout.ytb_card_comment_item;
                    }
                    return R.layout.card_watch_header_ytb;
                }
                return R.layout.youtube_card_recommend;
            }
            return R.layout.card_youtube_video_header_auto_play;
        }
        return R.layout.card_video_details;
    }

    public static rx.c d() {
        return rx.c.O(new ListPageResponse.Builder().card(Collections.singletonList(new Card.Builder().cardId(1198).build())).build());
    }

    public static boolean e(List list) {
        if (ru0.c(list) || ((Card) list.get(0)).cardId.intValue() != 1198) {
            return false;
        }
        return true;
    }

    @Override // o.ax0, o.hm6
    /* renamed from: c */
    public wu4 W1(RxFragment rxFragment, ViewGroup viewGroup, int i, gu4 gu4Var) {
        wu4 wu4Var;
        int a = a(i);
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(a, viewGroup, false);
        ee1.f(inflate, a);
        if (ri0.G(i)) {
            wu4Var = new x7(rxFragment, inflate, this.c);
        } else if (i == 1023) {
            wu4Var = new bl1(rxFragment, inflate, this.c);
        } else if (i == 1178) {
            wu4Var = new YouTubeVideoCardViewHolder(rxFragment, inflate, this.c);
        } else if (i == 1194) {
            wu4Var = new YouTubeCommentViewHolder(rxFragment, inflate, this.c);
        } else if (i == 1198) {
            wu4Var = new wv0(rxFragment, inflate, this.c);
        } else if (i == 1203) {
            wu4Var = new kq4(rxFragment, inflate, this.c);
        } else {
            wu4Var = null;
        }
        if (wu4Var != null) {
            wu4Var.s(i, inflate);
            return wu4Var;
        }
        return super.W1(rxFragment, viewGroup, i, gu4Var);
    }
}
