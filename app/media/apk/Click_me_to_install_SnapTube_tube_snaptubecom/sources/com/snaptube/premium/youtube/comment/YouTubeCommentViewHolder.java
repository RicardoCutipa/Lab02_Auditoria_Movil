package com.snaptube.premium.youtube.comment;

import android.content.Intent;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.method.LinkMovementMethod;
import android.text.style.URLSpan;
import android.util.SparseBooleanArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.ms.square.android.expandabletextview.ExpandableTextView;
import com.snaptube.dataadapter.model.Button;
import com.snaptube.dataadapter.model.Comment;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.base.ui.DrawableCompatTextView;
import com.trello.rxlifecycle.components.RxFragment;
import com.vungle.ads.internal.protos.Sdk;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import o.bw0;
import o.d28;
import o.e08;
import o.ri0;
import o.tv0;
import o.uv0;
import o.vc3;
import o.xv0;
/* loaded from: classes4.dex */
public class YouTubeCommentViewHolder extends bw0 {
    public static final SparseBooleanArray U = new SparseBooleanArray();
    public ExpandableTextView A;
    public DrawableCompatTextView B;
    public DrawableCompatTextView C;
    public DrawableCompatTextView D;
    public TextView E;
    public ImageView F;
    public long G;
    public long H;
    public String I;
    public String J;
    public String K;
    public String L;
    public String M;
    public String N;
    public CharSequence O;
    public Pattern P;
    public Pattern Q;
    public vc3 R;
    public d28 S;
    public uv0 T;
    public View y;
    public TextView z;

    /* loaded from: classes4.dex */
    public static class NavigationUrlSpan extends URLSpan {
        public NavigationUrlSpan(String str) {
            super(str);
        }

        @Override // android.text.style.URLSpan, android.text.style.ClickableSpan
        public void onClick(View view) {
            String url = getURL();
            if (TextUtils.isEmpty(url)) {
                return;
            }
            if (!url.toLowerCase().startsWith("http")) {
                url = Format.DOWNLOAD_HTTPS + url;
            }
            NavigationManager.W0(PhoenixApplication.y(), url, url, false, null);
        }
    }

    /* loaded from: classes4.dex */
    public class a implements d28.b {
        public a() {
        }

        @Override // o.d28.b
        public void a(Card card) {
        }

        @Override // o.d28.b
        public void b(Card card) {
            YouTubeCommentViewHolder.this.g1();
        }

        @Override // o.d28.b
        public void c(Card card, boolean z, Button button, Button button2) {
            YouTubeCommentViewHolder.this.o1(z);
        }
    }

    /* loaded from: classes4.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YouTubeCommentViewHolder.this.E.performClick();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements ExpandableTextView.d {
        public final /* synthetic */ int a;

        public c(int i) {
            this.a = i;
        }

        @Override // com.ms.square.android.expandabletextview.ExpandableTextView.d
        public void a(TextView textView, boolean z) {
            YouTubeCommentViewHolder.U.put(this.a, false);
        }
    }

    /* loaded from: classes4.dex */
    public class d implements View.OnClickListener {
        public d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            YouTubeCommentViewHolder.this.x1();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements View.OnClickListener {
        public final /* synthetic */ Card a;

        public e(Card card) {
            this.a = card;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YouTubeCommentViewHolder.this.S != null) {
                YouTubeCommentViewHolder.this.S.e(this.a, false, view);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class f implements View.OnClickListener {
        public final /* synthetic */ Card a;

        public f(Card card) {
            this.a = card;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (YouTubeCommentViewHolder.this.S != null) {
                YouTubeCommentViewHolder.this.S.e(this.a, true, view);
            }
        }
    }

    /* loaded from: classes4.dex */
    public class g implements View.OnClickListener {
        public final /* synthetic */ Card a;

        public g(Card card) {
            this.a = card;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            xv0.i();
            YouTubeCommentViewHolder.this.T.y(new tv0(this.a, new Intent("phoenix.intent.action.comment.view_replies")));
        }
    }

    public YouTubeCommentViewHolder(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.R = vc3Var;
        this.T = uv0.s(rxFragment);
    }

    public final void A1(Card card) {
        this.z.setText(String.format(Locale.US, "%s · %s", this.L, ri0.h(card, 20008)));
    }

    public void B1(Card card) {
        int i;
        if (TextUtils.isEmpty(this.K)) {
            i = 8;
        } else {
            i = 0;
        }
        this.E.setVisibility(i);
        this.F.setVisibility(i);
        this.E.setText(this.K);
        this.E.setOnClickListener(new g(card));
    }

    public final void C1() {
        String str;
        Matcher matcher = q1().matcher(this.K);
        if (matcher.find()) {
            str = matcher.group(0);
        } else {
            str = "";
        }
        this.J = str;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0 */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r1v3, types: [android.text.SpannableString] */
    /* JADX WARN: Type inference failed for: r1v4 */
    public final void D1(String str) {
        if (TextUtils.isEmpty(str)) {
            return;
        }
        String trim = str.trim();
        Matcher matcher = s1().matcher(trim);
        ?? r1 = 0;
        while (matcher.find()) {
            if (r1 == 0) {
                r1 = new SpannableString(trim);
            }
            r1.setSpan(new NavigationUrlSpan(matcher.group()), matcher.start(), matcher.end(), 33);
            r1 = r1;
        }
        if (r1 != 0) {
            trim = r1;
        }
        this.O = trim;
    }

    public final void g1() {
        this.G = this.H;
        this.M = this.N;
        m1();
        l1();
    }

    public final void h1(Card card) {
        this.C.setOnClickListener(new e(card));
        this.B.setOnClickListener(new f(card));
    }

    public final void i1() {
        Button button = (Button) ri0.t(this.r, 20066, Button.class);
        if (button != null && (button.getDisabled() == null || !button.getDisabled().booleanValue())) {
            this.A.setVisibility(0);
            this.D.setDrawable(R.drawable.ic_video_detail_comment_small, 0);
            this.D.setText(this.J);
            this.D.setOnClickListener(new d());
            return;
        }
        this.A.setVisibility(8);
    }

    public final void l1() {
        int i;
        DrawableCompatTextView drawableCompatTextView = this.C;
        if (t1()) {
            i = R.drawable.ic_video_detail_thumb_down_clicked_small;
        } else {
            i = R.drawable.ic_video_detail_thumb_down_small;
        }
        drawableCompatTextView.setDrawable(i, 0);
    }

    @Override // o.bw0, o.wu4, o.xc3
    public void m(Card card) {
        boolean z;
        super.m(card);
        this.I = ri0.h(card, 9);
        this.S = new d28(W(), new a(), p1());
        this.O = null;
        this.L = ri0.h(card, Sdk.SDKError.Reason.AD_SERVER_ERROR_VALUE);
        this.G = ri0.g(card, Sdk.SDKError.Reason.AD_NO_FILL_VALUE);
        this.M = ri0.h(card, 20065);
        this.K = ri0.h(card, 20037);
        View view = this.itemView;
        if (this.D.getVisibility() == 0) {
            z = true;
        } else {
            z = false;
        }
        view.setClickable(z);
        this.itemView.setOnClickListener(new b());
        this.y.setOnClickListener(this);
        A1(card);
        z1(card);
        B1(card);
        y1(card);
    }

    public final void m1() {
        int i;
        this.B.setText(e08.j(this.G));
        DrawableCompatTextView drawableCompatTextView = this.B;
        if (u1()) {
            i = R.drawable.ic_video_detail_thumb_up_clicked_small;
        } else {
            i = R.drawable.ic_video_detail_thumb_up_small;
        }
        drawableCompatTextView.setDrawable(i, 0);
    }

    public Intent n1(Card card) {
        Intent intent = new Intent("phoenix.intent.action.comment.reply");
        boolean z = false;
        intent.putExtra("intent_type", 0);
        if (ri0.f(card, 20068) != 0) {
            z = true;
        }
        intent.putExtra("intent_show_name", z);
        return intent;
    }

    public final void o1(boolean z) {
        this.H = this.G;
        this.N = this.M;
        if (z) {
            if (u1()) {
                this.G--;
                this.M = Comment.VoteStatus.INDIFFERENT.name();
            } else {
                this.G++;
                this.M = Comment.VoteStatus.LIKE.name();
            }
        } else if (u1()) {
            this.G--;
            this.M = Comment.VoteStatus.DISLIKE.name();
        } else if (t1()) {
            this.M = Comment.VoteStatus.INDIFFERENT.name();
        } else {
            this.M = Comment.VoteStatus.DISLIKE.name();
        }
        m1();
        l1();
    }

    public String p1() {
        return "from_comment";
    }

    public final Pattern q1() {
        if (this.P == null) {
            this.P = Pattern.compile("\\d+\\.?\\d*[kKwWmM]?");
        }
        return this.P;
    }

    public final CharSequence r1(String str) {
        if (TextUtils.isEmpty(this.O)) {
            D1(str);
        }
        return this.O;
    }

    @Override // o.bw0, o.xc3
    public void s(int i, View view) {
        super.s(i, view);
        this.y = this.itemView.findViewById(R.id.round_icon);
        this.z = (TextView) this.itemView.findViewById(R.id.tv_title);
        ExpandableTextView expandableTextView = (ExpandableTextView) this.itemView.findViewById(R.id.tv_content);
        this.A = expandableTextView;
        expandableTextView.getInnerTextView().setMovementMethod(LinkMovementMethod.getInstance());
        this.A.getInnerTextView().setHighlightColor(0);
        this.B = (DrawableCompatTextView) this.itemView.findViewById(R.id.tv_like);
        this.C = (DrawableCompatTextView) this.itemView.findViewById(R.id.tv_dislike);
        this.D = (DrawableCompatTextView) this.itemView.findViewById(R.id.tv_comment);
        this.E = (TextView) this.itemView.findViewById(R.id.tv_view_replies);
        this.F = (ImageView) this.itemView.findViewById(R.id.iv_reply_arrow);
    }

    public final Pattern s1() {
        if (this.Q == null) {
            this.Q = Pattern.compile("(((ht|f)tp(s?))\\\\://)?(www.|[a-zA-Z].)?[a-zA-Z0-9\\-\\.]+(\\.(com|edu|gov|mil|net|org|biz|info|name|museum|us|ca|uk|hk|cn|mobi|wiki|app|pub))+(/?\\S*)?");
        }
        return this.Q;
    }

    public final boolean t1() {
        return Comment.VoteStatus.DISLIKE.name().equals(this.M);
    }

    public final boolean u1() {
        return Comment.VoteStatus.LIKE.name().equals(this.M);
    }

    public final void x1() {
        uv0 uv0Var = this.T;
        Card card = this.r;
        uv0Var.y(new tv0(card, n1(card)));
        xv0.c(p1());
    }

    public final void y1(Card card) {
        C1();
        m1();
        l1();
        i1();
        h1(card);
    }

    public final void z1(Card card) {
        int hashCode = hashCode();
        CharSequence r1 = r1(ri0.h(card, 20016));
        SparseBooleanArray sparseBooleanArray = U;
        if (!sparseBooleanArray.get(hashCode, true)) {
            sparseBooleanArray.put(hashCode, true);
            this.A.setText(r1, sparseBooleanArray, hashCode());
        } else {
            this.A.setText(r1);
        }
        this.A.setOnExpandStateChangeListener(new c(hashCode));
    }
}
