package com.snaptube.premium.playback.detail.options.more;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.DrawableRes;
import androidx.annotation.StringRes;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.snaptube.premium.R;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.playback.detail.options.more.MoreOptionsDialog;
import com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog;
import java.util.ArrayList;
import kotlin.Metadata;
import o.cr3;
import o.fe3;
import o.gt5;
import o.ik3;
import o.nf1;
@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0003\u0016\u0017\u000eJ\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0014¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\u000b\u0010\fR\u0018\u0010\u0010\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000e\u0010\u000fR\u001c\u0010\u0014\u001a\b\u0018\u00010\u0011R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0018"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/more/MoreOptionsDialog;", "Lcom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog;", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "g", "()V", "Lcom/snaptube/premium/playback/detail/options/more/MoreOptionsDialog$MoreOptions;", "option", "i", "(Lcom/snaptube/premium/playback/detail/options/more/MoreOptionsDialog$MoreOptions;)V", "Lo/fe3;", "b", "Lo/fe3;", "playbackMenuHandler", "Lcom/snaptube/premium/playback/detail/options/more/MoreOptionsDialog$b;", com.snaptube.player_guide.c.a, "Lcom/snaptube/premium/playback/detail/options/more/MoreOptionsDialog$b;", "optionsAdapter", "d", "a", "MoreOptions", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class MoreOptionsDialog extends BaseOptionsDialog {
    public static final a d = new a(null);
    public fe3 b;
    public b c;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\b\n\u0002\b\t\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u001b\b\u0002\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007j\u0002\b\tj\u0002\b\nj\u0002\b\u000b¨\u0006\f"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/more/MoreOptionsDialog$MoreOptions;", "", "icon", "", "title", "(Ljava/lang/String;III)V", "getIcon", "()I", "getTitle", "SHARE", "LIKE", "ADD_TO_WATCH_LATER", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public enum MoreOptions {
        SHARE(R.drawable.ic_share, R.string.share),
        LIKE(R.drawable.ic_thumb_ups, R.string.like),
        ADD_TO_WATCH_LATER(R.drawable.ic_watchlater, R.string.add_to_watch_later);
        
        private final int icon;
        private final int title;

        MoreOptions(@DrawableRes int i, @StringRes int i2) {
            this.icon = i;
            this.title = i2;
        }

        public final int getIcon() {
            return this.icon;
        }

        public final int getTitle() {
            return this.title;
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    /* loaded from: classes4.dex */
    public final class b extends BaseQuickAdapter {
        public b() {
            super(R.layout.playback_options_dialog_item, null, 2, null);
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: m */
        public void convert(BaseViewHolder baseViewHolder, MoreOptions moreOptions) {
            cr3.f(baseViewHolder, "holder");
            cr3.f(moreOptions, "item");
            gt5 a = gt5.a(baseViewHolder.itemView);
            cr3.e(a, "bind(holder.itemView)");
            ImageView imageView = a.b;
            cr3.e(imageView, "binding.ivOptionIcon");
            ik3.b(imageView, moreOptions.getIcon(), R.color.content_main);
            a.e.setText(getContext().getString(moreOptions.getTitle()));
        }
    }

    /* loaded from: classes4.dex */
    public /* synthetic */ class c {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[MoreOptions.values().length];
            try {
                iArr[MoreOptions.SHARE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[MoreOptions.LIKE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[MoreOptions.ADD_TO_WATCH_LATER.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final void h(MoreOptionsDialog moreOptionsDialog, b bVar, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(moreOptionsDialog, "this$0");
        cr3.f(bVar, "$this_apply");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        moreOptionsDialog.i((MoreOptions) bVar.getItem(i));
    }

    public final void g() {
        ArrayList arrayList = new ArrayList(MoreOptions.values().length);
        for (MoreOptions moreOptions : MoreOptions.values()) {
            arrayList.add(moreOptions);
        }
        final b bVar = new b();
        bVar.setList(arrayList);
        bVar.setOnItemClickListener(new OnItemClickListener() { // from class: o.jv4
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                MoreOptionsDialog.h(MoreOptionsDialog.this, bVar, baseQuickAdapter, view, i);
            }
        });
        this.c = bVar;
        c().setAdapter(this.c);
    }

    public final void i(MoreOptions moreOptions) {
        getContext();
        int i = c.a[moreOptions.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    fe3 fe3Var = this.b;
                    if (fe3Var != null) {
                        fe3Var.p2();
                    }
                    VideoTracker.o("click_add_to_watch_later");
                }
            } else {
                fe3 fe3Var2 = this.b;
                if (fe3Var2 != null) {
                    fe3Var2.q0();
                }
                VideoTracker.o("youtube_like_video");
            }
        } else {
            fe3 fe3Var3 = this.b;
            if (fe3Var3 != null) {
                fe3Var3.I();
            }
        }
        dismiss();
    }

    @Override // com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        g();
    }
}
