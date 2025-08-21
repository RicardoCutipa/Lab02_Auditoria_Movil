package o;

import android.content.Context;
import android.text.TextUtils;
import com.phoenix.download.DownloadInfo;
import com.phoenix.view.CardHeaderView;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.model.VideoType;
import o.l74;
/* loaded from: classes4.dex */
public class xn8 extends j40 {
    public CardHeaderView c;
    public yn8 d;
    public final l74.c e;

    /* loaded from: classes4.dex */
    public class a implements l74.c {
        public a() {
        }

        @Override // o.l74.c
        public void a(long j, LocalVideoAlbumInfo localVideoAlbumInfo) {
            xn8.this.g();
        }
    }

    /* loaded from: classes4.dex */
    public class b implements u3 {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // o.u3
        public void execute() {
            OpenMediaFileAction.a(this.a, DownloadInfo.ContentType.VIDEO.name(), OpenMediaFileAction.From.TASK_CARD_BUTTON).execute();
            xn8.this.e();
        }
    }

    /* loaded from: classes4.dex */
    public class c extends ak1 {
        public c(Context context, long j, String str) {
            super(context, j, str);
        }

        @Override // o.ak1, o.u3
        public void execute() {
            super.execute();
            xn8.this.e();
        }
    }

    public xn8() {
        a aVar = new a();
        this.e = aVar;
        l74.i().d(aVar);
    }

    @Override // o.j40
    /* renamed from: h */
    public void d(CardHeaderView cardHeaderView, yn8 yn8Var) {
        VideoType videoType;
        this.c = cardHeaderView;
        this.d = yn8Var;
        Context context = cardHeaderView.getView().getContext();
        CardHeaderView.a holder = cardHeaderView.getHolder();
        NetVideoInfo netVideoInfo = yn8Var.e;
        holder.c.setVisibility(8);
        if (!TextUtils.isEmpty(yn8Var.a)) {
            com.bumptech.glide.a.w(cardHeaderView).y(yn8Var.a).a(((xi6) xi6.w0().d0(R.dimen.card_cover_large_width, R.dimen.card_cover_large_height)).e0(R.color.bg_image_default)).H0(holder.a);
        } else {
            holder.a.setImageResource(R.color.bg_image_default);
        }
        if (yn8Var.d != null) {
            if (netVideoInfo != null) {
                videoType = VideoType.getVideoType(netVideoInfo.getType());
            } else {
                videoType = null;
            }
            String filePath = ho8.a(yn8Var.d).getFilePath();
            if (videoType != VideoType.MOVIE && (videoType != VideoType.BT_MOVIE || !ws4.g(filePath))) {
                holder.e.s().setVisibility(8);
            } else {
                holder.e.s().setState(new com.phoenix.view.button.a(R.attr.state_highLight, R.string.play, new b(filePath)));
            }
            if (videoType != VideoType.BT_MOVIE && yn8Var.d.getNetVideoInfo() != null && !TextUtils.isEmpty(yn8Var.d.getNetVideoInfo().getSource())) {
                holder.g.s().setState(new com.phoenix.view.button.a(R.attr.state_unHighLight, R.string.video_go_to_website_all_uppercase, new uy2(context, yn8Var.d.getVideoTitle(), yn8Var.d.getNetVideoInfo().getSource()).a(false).b("downloaded_item")));
            } else {
                holder.g.s().setVisibility(8);
            }
            holder.f.s().setState(new com.phoenix.view.button.a(R.attr.state_unHighLight, R.string.delete_all_uppercase, new c(context, yn8Var.d.getId(), yn8Var.d.getFilePath())));
            return;
        }
        holder.e.s().setVisibility(8);
        holder.g.s().setVisibility(8);
        holder.f.s().setVisibility(8);
    }

    @Override // o.j40
    /* renamed from: i */
    public void f(CardHeaderView cardHeaderView, yn8 yn8Var) {
    }
}
