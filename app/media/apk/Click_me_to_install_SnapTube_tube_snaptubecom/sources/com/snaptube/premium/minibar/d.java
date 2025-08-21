package com.snaptube.premium.minibar;

import android.content.Context;
import android.support.v4.media.session.PlaybackStateCompat;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.g;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.premium.R;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.minibar.d;
import com.snaptube.premium.minibar.e;
import com.snaptube.premium.view.SpectrumView;
import o.cr3;
import o.kj3;
import o.ll5;
import o.qt4;
import o.sh5;
import o.vu0;
/* loaded from: classes4.dex */
public final class d extends ll5 {
    public final OnlineAudioViewModel e;
    public String f;
    public Integer g;
    public c h;
    public b i;

    /* loaded from: classes4.dex */
    public static final class a extends g.f {
        public static final a a = new a();

        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: a */
        public boolean areContentsTheSame(sh5 sh5Var, sh5 sh5Var2) {
            cr3.f(sh5Var, "oldItem");
            cr3.f(sh5Var2, "newItem");
            return false;
        }

        @Override // androidx.recyclerview.widget.g.f
        /* renamed from: b */
        public boolean areItemsTheSame(sh5 sh5Var, sh5 sh5Var2) {
            cr3.f(sh5Var, "oldItem");
            cr3.f(sh5Var2, "newItem");
            return false;
        }
    }

    /* loaded from: classes4.dex */
    public interface b {
        void a(View view, int i);
    }

    /* loaded from: classes4.dex */
    public interface c {
        void a(View view, int i);
    }

    /* renamed from: com.snaptube.premium.minibar.d$d  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0419d extends RecyclerView.a0 {
        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C0419d(View view) {
            super(view);
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(OnlineAudioViewModel onlineAudioViewModel) {
        super(a.a, null, null, 6, null);
        Integer num;
        cr3.f(onlineAudioViewModel, "viewModel");
        this.e = onlineAudioViewModel;
        this.f = "";
        PlaybackStateCompat t = OnlineMusicPlaybackController.a.t();
        if (t != null) {
            num = Integer.valueOf(t.getState());
        } else {
            num = null;
        }
        this.g = num;
    }

    public static final void v(d dVar, C0419d c0419d, View view) {
        cr3.f(dVar, "this$0");
        cr3.f(c0419d, "$holder");
        c cVar = dVar.h;
        if (cVar != null) {
            cr3.e(view, "it");
            cVar.a(view, c0419d.getBindingAdapterPosition());
        }
    }

    public static final void w(d dVar, C0419d c0419d, View view) {
        cr3.f(dVar, "this$0");
        cr3.f(c0419d, "$holder");
        b bVar = dVar.i;
        if (bVar != null) {
            cr3.e(view, "it");
            bVar.a(view, c0419d.getBindingAdapterPosition());
        }
    }

    public static final void x(d dVar, C0419d c0419d, View view) {
        cr3.f(dVar, "this$0");
        cr3.f(c0419d, "$holder");
        b bVar = dVar.i;
        if (bVar != null) {
            cr3.e(view, "it");
            bVar.a(view, c0419d.getBindingAdapterPosition());
        }
    }

    public static final void y(C0419d c0419d, d dVar, sh5 sh5Var, View view) {
        cr3.f(c0419d, "$holder");
        cr3.f(dVar, "this$0");
        cr3.f(sh5Var, "$currentOnlineMedia");
        if (c0419d.getBindingAdapterPosition() == -1) {
            return;
        }
        b bVar = dVar.i;
        if (bVar != null) {
            cr3.e(view, "it");
            bVar.a(view, c0419d.getBindingAdapterPosition());
        }
        dVar.e.C(new e.a(sh5Var));
    }

    public final void A(int i) {
        String E0 = Config.E0();
        cr3.e(E0, "getLastOnlineAudioMediaId()");
        Integer num = this.g;
        if (num == null || num.intValue() != i || !TextUtils.equals(E0, this.f)) {
            this.g = Integer.valueOf(i);
            this.f = E0;
            notifyDataSetChanged();
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: B */
    public void onViewAttachedToWindow(C0419d c0419d) {
        cr3.f(c0419d, "holder");
        View findViewById = c0419d.itemView.findViewById(R.id.spectrum_view);
        cr3.e(findViewById, "holder.itemView.findViewById(R.id.spectrum_view)");
        SpectrumView spectrumView = (SpectrumView) findViewById;
        sh5 sh5Var = (sh5) getItem(c0419d.getBindingAdapterPosition());
        if (sh5Var != null) {
            if (TextUtils.equals(this.f, sh5Var.j())) {
                Integer num = this.g;
                if (num != null && num.intValue() == 3) {
                    spectrumView.setVisibility(0);
                    spectrumView.setSelected(true);
                    return;
                } else if (num != null && num.intValue() == 6) {
                    spectrumView.setVisibility(8);
                    return;
                } else {
                    spectrumView.setVisibility(0);
                    spectrumView.setSelected(false);
                    return;
                }
            }
            spectrumView.setVisibility(8);
        }
    }

    public final void C(String str) {
        cr3.f(str, "<set-?>");
        this.f = str;
    }

    public final void D(b bVar) {
        cr3.f(bVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.i = bVar;
    }

    public final void E(c cVar) {
        cr3.f(cVar, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        this.h = cVar;
    }

    public final int t() {
        String str;
        int i = 0;
        for (Object obj : n()) {
            int i2 = i + 1;
            if (i < 0) {
                vu0.s();
            }
            sh5 sh5Var = (sh5) obj;
            String str2 = this.f;
            if (sh5Var != null) {
                str = sh5Var.j();
            } else {
                str = null;
            }
            if (TextUtils.equals(str2, str)) {
                return i;
            }
            i = i2;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: u */
    public void onBindViewHolder(final C0419d c0419d, int i) {
        cr3.f(c0419d, "holder");
        View findViewById = c0419d.itemView.findViewById(R.id.shadow);
        View findViewById2 = c0419d.itemView.findViewById(R.id.pb_loading);
        View findViewById3 = c0419d.itemView.findViewById(R.id.iv_download);
        View findViewById4 = c0419d.itemView.findViewById(R.id.iv_play_ytb);
        View findViewById5 = c0419d.itemView.findViewById(R.id.iv_delete);
        TextView textView = (TextView) c0419d.itemView.findViewById(R.id.tv_title);
        TextView textView2 = (TextView) c0419d.itemView.findViewById(R.id.tv_subtitle);
        c0419d.itemView.setOnClickListener(new View.OnClickListener() { // from class: o.fh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.snaptube.premium.minibar.d.v(com.snaptube.premium.minibar.d.this, c0419d, view);
            }
        });
        findViewById3.setOnClickListener(new View.OnClickListener() { // from class: o.gh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.snaptube.premium.minibar.d.w(com.snaptube.premium.minibar.d.this, c0419d, view);
            }
        });
        findViewById4.setOnClickListener(new View.OnClickListener() { // from class: o.hh5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.snaptube.premium.minibar.d.x(com.snaptube.premium.minibar.d.this, c0419d, view);
            }
        });
        final sh5 sh5Var = (sh5) getItem(c0419d.getBindingAdapterPosition());
        if (sh5Var == null) {
            return;
        }
        findViewById5.setOnClickListener(new View.OnClickListener() { // from class: o.ih5
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                com.snaptube.premium.minibar.d.y(d.C0419d.this, this, sh5Var, view);
            }
        });
        sh5 sh5Var2 = (sh5) getItem(c0419d.getBindingAdapterPosition());
        if (sh5Var2 != null) {
            textView.setText(sh5Var2.n());
            textView2.setText(sh5Var2.g());
            int i2 = 0;
            if (TextUtils.equals(this.f, sh5Var2.j())) {
                cr3.e(findViewById3, "ivDownload");
                findViewById3.setVisibility(0);
                cr3.e(findViewById4, "ivPlayYtb");
                findViewById4.setVisibility(0);
                textView.setTextColor(ContextCompat.getColor(c0419d.itemView.getContext(), R.color.attention_main));
                textView2.setTextColor(ContextCompat.getColor(c0419d.itemView.getContext(), R.color.attention_main));
                cr3.e(findViewById, "shadowView");
                findViewById.setVisibility(0);
                findViewById.setBackgroundColor(ContextCompat.getColor(c0419d.itemView.getContext(), R.color.black_opacity20));
                Integer num = this.g;
                if (num != null && num.intValue() == 3) {
                    cr3.e(findViewById2, "pbLoading");
                    findViewById2.setVisibility(8);
                } else if (num != null && num.intValue() == 6) {
                    cr3.e(findViewById2, "pbLoading");
                    findViewById2.setVisibility(0);
                } else {
                    cr3.e(findViewById2, "pbLoading");
                    findViewById2.setVisibility(8);
                }
            } else {
                int i3 = R.color.black_opacity20;
                cr3.e(findViewById, "shadowView");
                if (sh5Var2.o()) {
                    i2 = 8;
                }
                findViewById.setVisibility(i2);
                cr3.e(findViewById2, "pbLoading");
                findViewById2.setVisibility(8);
                Context context = c0419d.itemView.getContext();
                if (!sh5Var2.o()) {
                    i3 = R.color.white_opacity60;
                }
                findViewById.setBackgroundColor(ContextCompat.getColor(context, i3));
                if (sh5Var2.o()) {
                    textView.setTextColor(ContextCompat.getColor(c0419d.itemView.getContext(), R.color.content_main));
                    textView2.setTextColor(ContextCompat.getColor(c0419d.itemView.getContext(), R.color.content_main));
                } else {
                    textView.setTextColor(ContextCompat.getColor(c0419d.itemView.getContext(), R.color.content_weak));
                    textView2.setTextColor(ContextCompat.getColor(c0419d.itemView.getContext(), R.color.content_weak));
                }
                cr3.e(findViewById3, "ivDownload");
                findViewById3.setVisibility(8);
                cr3.e(findViewById4, "ivPlayYtb");
                findViewById4.setVisibility(8);
            }
            kj3.k((ImageView) c0419d.itemView.findViewById(R.id.iv_cover), sh5Var2.f(), qt4.e(), null, null);
        }
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    /* renamed from: z */
    public C0419d onCreateViewHolder(ViewGroup viewGroup, int i) {
        cr3.f(viewGroup, "parent");
        View inflate = LayoutInflater.from(viewGroup.getContext()).inflate(R.layout.layout_online_playlist_item, viewGroup, false);
        cr3.e(inflate, "from(parent.context)\n   …list_item, parent, false)");
        return new C0419d(inflate);
    }
}
