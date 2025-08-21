package o;

import android.content.Intent;
import android.view.View;
import com.snaptube.premium.R;
import com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.em.common.protomodel.Card;
/* loaded from: classes4.dex */
public class qa9 extends YouTubeCommentViewHolder {
    public View V;

    public qa9(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
    }

    @Override // com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder
    public void B1(Card card) {
        super.B1(card);
        this.E.setVisibility(8);
        this.F.setVisibility(8);
    }

    @Override // com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder, o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        super.m(card);
        if (getAdapterPosition() == 0) {
            this.V.setBackgroundResource(R.color.background_block_pressed_color);
        } else {
            this.V.setBackgroundResource(R.color.background_block_normal_color);
        }
    }

    @Override // com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder
    public Intent n1(Card card) {
        boolean z;
        Intent intent = new Intent("phoenix.intent.action.comment.reply_replies");
        intent.putExtra("intent_type", 2);
        if (ri0.f(card, 20068) != 0) {
            z = true;
        } else {
            z = false;
        }
        intent.putExtra("intent_show_name", z);
        return intent;
    }

    @Override // com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder
    public String p1() {
        return "from_reply";
    }

    @Override // com.snaptube.premium.youtube.comment.YouTubeCommentViewHolder, o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.V = this.itemView.findViewById(R.id.cover_container);
    }
}
