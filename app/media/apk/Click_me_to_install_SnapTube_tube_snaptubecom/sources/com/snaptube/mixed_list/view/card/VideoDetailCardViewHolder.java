package com.snaptube.mixed_list.view.card;

import android.app.Dialog;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.snaptube.mixed_list.R$id;
import com.snaptube.mixed_list.model.VideoInfo;
import com.snaptube.mixed_list.util.VideoSource;
import com.snaptube.mixed_list.view.card.VideoDetailCardViewHolder;
import com.snaptube.premium.base.ui.R$drawable;
import com.snaptube.util.ProductionEnv;
import com.trello.rxlifecycle.android.FragmentEvent;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.R$plurals;
import com.wandoujia.base.R$string;
import com.wandoujia.em.common.protomodel.Card;
import java.util.Locale;
import javax.inject.Inject;
import o.e08;
import o.fb1;
import o.hb9;
import o.pu2;
import o.qr7;
import o.r34;
import o.rk1;
import o.u4;
import o.v3;
import o.vc3;
import o.vv7;
import o.w3;
import o.wu4;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;
import retrofit2.http.GET;
import retrofit2.http.Query;
/* loaded from: classes3.dex */
public class VideoDetailCardViewHolder extends wu4 implements Callback {
    public static final String E = "VideoDetailCardViewHolder";
    public long A;
    public Context B;
    public DescriptionLoadState C;
    @Inject
    j D;
    public TextView m;
    public TextView n;

    /* renamed from: o  reason: collision with root package name */
    public TextView f383o;
    public TextView p;
    public TextView q;
    public LinearLayout r;
    public ImageView s;
    public View t;
    public TextView u;
    public View v;
    public boolean w;
    public Call x;
    public String y;
    public String z;

    /* loaded from: classes3.dex */
    public enum DescriptionLoadState {
        LOAD_READY,
        LOADING,
        LOAD_END
    }

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            VideoDetailCardViewHolder videoDetailCardViewHolder = VideoDetailCardViewHolder.this;
            videoDetailCardViewHolder.w = !videoDetailCardViewHolder.w;
            VideoDetailCardViewHolder videoDetailCardViewHolder2 = VideoDetailCardViewHolder.this;
            videoDetailCardViewHolder2.v0(videoDetailCardViewHolder2.w);
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (VideoDetailCardViewHolder.this.C.equals(DescriptionLoadState.LOAD_READY)) {
                VideoDetailCardViewHolder.this.t0();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ String a;

        public c(String str) {
            this.a = str;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            ClipboardManager clipboardManager = (ClipboardManager) VideoDetailCardViewHolder.this.B.getSystemService("clipboard");
            if (clipboardManager == null) {
                return;
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText(null, this.a));
            dialogInterface.dismiss();
        }
    }

    /* loaded from: classes3.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            ProductionEnv.throwExceptForDebugging(new RuntimeException("Dismiss dialog failed", th));
        }
    }

    /* loaded from: classes3.dex */
    public class e implements v3 {
        public final /* synthetic */ Dialog a;

        public e(Dialog dialog) {
            this.a = dialog;
        }

        @Override // o.v3
        public void call() {
            if (this.a.isShowing()) {
                this.a.dismiss();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class f implements pu2 {
        public f() {
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(FragmentEvent fragmentEvent) {
            boolean z;
            if (fragmentEvent == FragmentEvent.DESTROY_VIEW) {
                z = true;
            } else {
                z = false;
            }
            return Boolean.valueOf(z);
        }
    }

    /* loaded from: classes3.dex */
    public class g implements DialogInterface.OnDismissListener {
        public final /* synthetic */ qr7 a;

        public g(qr7 qr7Var) {
            this.a = qr7Var;
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (!this.a.isUnsubscribed()) {
                this.a.unsubscribe();
            }
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class h {
        public static final /* synthetic */ int[] a;
        public static final /* synthetic */ int[] b;

        static {
            int[] iArr = new int[VideoSource.values().length];
            b = iArr;
            try {
                iArr[VideoSource.YOUTUBE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                b[VideoSource.FACEBOOK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                b[VideoSource.INSTAGRAM.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                b[VideoSource.VIMEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                b[VideoSource.MUSICALLY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                b[VideoSource.UNKNOWN.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            int[] iArr2 = new int[DescriptionLoadState.values().length];
            a = iArr2;
            try {
                iArr2[DescriptionLoadState.LOAD_READY.ordinal()] = 1;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                a[DescriptionLoadState.LOADING.ordinal()] = 2;
            } catch (NoSuchFieldError unused8) {
            }
            try {
                a[DescriptionLoadState.LOAD_END.ordinal()] = 3;
            } catch (NoSuchFieldError unused9) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface i {
        void G(VideoDetailCardViewHolder videoDetailCardViewHolder);
    }

    /* loaded from: classes3.dex */
    public interface j {
        @GET("youtube/v3/videos")
        Call<VideoInfo> a(@Query("part") String str, @Query("id") String str2, @Query("key") String str3);
    }

    public VideoDetailCardViewHolder(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.w = false;
        this.C = DescriptionLoadState.LOAD_READY;
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
    }

    public final void m0(DescriptionLoadState descriptionLoadState) {
        this.C = descriptionLoadState;
    }

    public final void n0() {
        int i2 = h.b[VideoSource.parseSource(this.y).ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
                ProductionEnv.throwExceptForDebugging(new IllegalArgumentException("Unknown video url"));
                return;
            }
            return;
        }
        o0();
    }

    public final void o0() {
        String a2 = rk1.a(this.B);
        if (a2 != null) {
            String H = hb9.H(this.y);
            if (TextUtils.isEmpty(H)) {
                s0(false);
                return;
            }
            Call<VideoInfo> a3 = this.D.a("snippet", H, a2);
            this.x = a3;
            a3.enqueue(this);
            return;
        }
        s0(false);
    }

    @Override // retrofit2.Callback
    public void onFailure(Call call, Throwable th) {
        String str = E;
        ProductionEnv.d(str, "onFailure: " + th.getMessage());
        s0(false);
    }

    @Override // retrofit2.Callback
    public void onResponse(Call call, Response response) {
        if (response.body() != null && ((VideoInfo) response.body()).getItems().size() > 0) {
            for (VideoInfo.Item item : ((VideoInfo) response.body()).getItems()) {
                if (item.getSnippet() != null) {
                    if (item.getSnippet().getChannelTitle() != null) {
                        this.p.setText(item.getSnippet().getChannelTitle());
                    }
                    if (item.getSnippet().getDescription() != null) {
                        this.f383o.setText(item.getSnippet().getDescription());
                    }
                }
            }
            this.q.setText(p0());
            s0(true);
        } else if (response.code() == 400) {
            rk1.b();
            n0();
        } else {
            s0(false);
        }
    }

    public final String p0() {
        if (TextUtils.isEmpty(this.y)) {
            return this.B.getString(R$string.unknown);
        }
        VideoSource parseSource = VideoSource.parseSource(this.y);
        int i2 = h.b[parseSource.ordinal()];
        if (i2 != 1 && i2 != 2 && i2 != 3 && i2 != 4 && i2 != 5) {
            return this.B.getString(R$string.unknown);
        }
        return parseSource.getName();
    }

    public final /* synthetic */ boolean q0(View view) {
        return u0();
    }

    public final void r0() {
        m0(DescriptionLoadState.LOAD_READY);
        Call call = this.x;
        if (call != null) {
            call.cancel();
        }
    }

    @Override // o.xc3
    public void s(int i2, View view) {
        ((i) fb1.a(view.getContext())).G(this);
        this.m = (TextView) view.findViewById(R$id.video_title);
        this.n = (TextView) view.findViewById(R$id.count);
        this.f383o = (TextView) view.findViewById(R$id.video_description);
        this.p = (TextView) view.findViewById(R$id.video_author);
        this.q = (TextView) view.findViewById(R$id.video_from);
        this.r = (LinearLayout) view.findViewById(R$id.wrapper_author);
        this.s = (ImageView) view.findViewById(R$id.show_more_details);
        this.t = view.findViewById(R$id.loadingContainer);
        this.u = (TextView) view.findViewById(R$id.loadingText);
        this.t.setVisibility(8);
        View findViewById = view.findViewById(R$id.more_details_container);
        this.v = findViewById;
        findViewById.setVisibility(8);
        x0();
        v0(this.w);
        this.f383o.setOnLongClickListener(new View.OnLongClickListener() { // from class: o.sm8
            @Override // android.view.View.OnLongClickListener
            public final boolean onLongClick(View view2) {
                boolean q0;
                q0 = VideoDetailCardViewHolder.this.q0(view2);
                return q0;
            }
        });
        this.s.setOnClickListener(new a());
        this.t.setOnClickListener(new b());
        this.B = view.getContext().getApplicationContext();
    }

    public final void s0(boolean z) {
        if (z) {
            m0(DescriptionLoadState.LOAD_END);
            this.t.setVisibility(8);
            this.w = true;
            this.v.setVisibility(0);
            return;
        }
        m0(DescriptionLoadState.LOAD_READY);
        TextView textView = this.u;
        textView.setText(textView.getContext().getString(R$string.video_description_load_fail));
    }

    public final void t0() {
        if (!this.C.equals(DescriptionLoadState.LOAD_END)) {
            DescriptionLoadState descriptionLoadState = this.C;
            DescriptionLoadState descriptionLoadState2 = DescriptionLoadState.LOADING;
            if (!descriptionLoadState.equals(descriptionLoadState2)) {
                m0(descriptionLoadState2);
                TextView textView = this.u;
                textView.setText(textView.getContext().getString(R$string.video_description_loading));
                this.t.setVisibility(0);
                n0();
            }
        }
    }

    public boolean u0() {
        String charSequence = this.f383o.getText().toString();
        if (TextUtils.isEmpty(charSequence)) {
            return false;
        }
        r34.a aVar = new r34.a(V());
        aVar.g(true);
        aVar.b(R$string.copy, new c(charSequence));
        Dialog d2 = aVar.d();
        d2.setOnDismissListener(new g(W().C2().E(new f()).t0(u4.a(), new d(), new e(d2))));
        if (vv7.U(V())) {
            d2.show();
        }
        return true;
    }

    public final void v0(boolean z) {
        if (!z) {
            this.s.setImageResource(R$drawable.ic_expand_more);
            this.v.setVisibility(8);
            this.t.setVisibility(8);
            if (this.C.equals(DescriptionLoadState.LOADING)) {
                r0();
                return;
            }
            return;
        }
        this.s.setImageResource(R$drawable.ic_expand_less);
        int i2 = h.a[this.C.ordinal()];
        if (i2 != 1) {
            if (i2 == 3) {
                this.v.setVisibility(0);
                return;
            }
            return;
        }
        t0();
    }

    public final void x0() {
        TextView textView = this.m;
        if (textView != null) {
            textView.setText(this.z);
        }
        TextView textView2 = this.n;
        if (textView2 != null) {
            textView2.setText(String.format(Locale.ENGLISH, V().getResources().getQuantityString(R$plurals.view_count, (int) this.A), e08.j(this.A)));
        }
    }
}
