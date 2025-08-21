package com.snaptube.premium.playback.detail.options.caption;

import android.app.Dialog;
import android.content.Context;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.View;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.BaseViewHolder;
import androidx.recyclerview.widget.RecyclerView;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.chad.library.adapter.base.listener.OnItemClickListener;
import com.snaptube.player_guide.c;
import com.snaptube.premium.Caption;
import com.snaptube.premium.R;
import com.snaptube.premium.log.video.VideoTracker;
import com.snaptube.premium.playback.detail.options.caption.CaptionsSelectDialog;
import com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.fj5;
import o.nf1;
import o.ni8;
import o.pe3;
import o.rr5;
import o.wh0;
import o.xz2;
@Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u0000 \u00172\u00020\u0001:\u0002\u0018\u000fB!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0019"}, d2 = {"Lcom/snaptube/premium/playback/detail/options/caption/CaptionsSelectDialog;", "Lcom/snaptube/premium/playback/detail/options/ui/BaseOptionsDialog;", "Landroid/content/Context;", "context", "Lo/pe3;", "player", "", "from", "<init>", "(Landroid/content/Context;Lo/pe3;Ljava/lang/String;)V", "Landroid/os/Bundle;", "savedInstanceState", "Lo/dd8;", "onCreate", "(Landroid/os/Bundle;)V", "b", "Lo/pe3;", "getPlayer", "()Lo/pe3;", c.a, "Ljava/lang/String;", "getFrom", "()Ljava/lang/String;", "d", "a", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class CaptionsSelectDialog extends BaseOptionsDialog {
    public static final b d = new b(null);
    public final pe3 b;
    public final String c;

    /* loaded from: classes4.dex */
    public static final class a extends fj5 {
        public final List a;
        public final String b;

        public a(List list, String str) {
            cr3.f(list, "captions");
            this.a = list;
            this.b = str;
            setNewInstance(CollectionsKt___CollectionsKt.M0(list));
        }

        @Override // com.chad.library.adapter.base.BaseQuickAdapter
        /* renamed from: p */
        public void convert(BaseViewHolder baseViewHolder, Caption caption) {
            boolean z;
            cr3.f(baseViewHolder, "holder");
            cr3.f(caption, "item");
            if (cr3.a(caption, Caption.f)) {
                View view = baseViewHolder.itemView;
                cr3.e(view, "holder.itemView");
                String string = getContext().getString(R.string.caption_turn_off);
                cr3.e(string, "context.getString(com.wa….string.caption_turn_off)");
                fj5.o(this, view, string, null, false, false, 16, null);
                return;
            }
            String str = this.b;
            if (str != null) {
                z = cr3.a(str, ni8.u0(caption.c()));
            } else {
                z = false;
            }
            if (caption.e()) {
                View view2 = baseViewHolder.itemView;
                cr3.e(view2, "holder.itemView");
                String g = wh0.g(caption.c());
                if (g == null) {
                    g = "";
                }
                n(view2, g, getContext().getString(R.string.auto_generate), z, false);
                return;
            }
            View view3 = baseViewHolder.itemView;
            cr3.e(view3, "holder.itemView");
            String c = caption.c();
            cr3.e(c, "item.name");
            fj5.o(this, view3, c, null, z, false, 16, null);
        }
    }

    /* loaded from: classes4.dex */
    public static final class b {
        public b() {
        }

        public final Dialog a(Context context, pe3 pe3Var, String str) {
            cr3.f(context, "context");
            cr3.f(pe3Var, "player");
            CaptionsSelectDialog captionsSelectDialog = new CaptionsSelectDialog(context, pe3Var, str);
            captionsSelectDialog.show();
            return captionsSelectDialog;
        }

        public /* synthetic */ b(nf1 nf1Var) {
            this();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptionsSelectDialog(Context context, pe3 pe3Var, String str) {
        super(context);
        cr3.f(context, "context");
        cr3.f(pe3Var, "player");
        this.b = pe3Var;
        this.c = str;
    }

    public static final void g(ArrayList arrayList, CaptionsSelectDialog captionsSelectDialog, BaseQuickAdapter baseQuickAdapter, View view, int i) {
        cr3.f(arrayList, "$captions");
        cr3.f(captionsSelectDialog, "this$0");
        cr3.f(baseQuickAdapter, "<anonymous parameter 0>");
        cr3.f(view, "<anonymous parameter 1>");
        Object obj = arrayList.get(i);
        cr3.e(obj, "captions[position]");
        Caption caption = (Caption) obj;
        Caption caption2 = Caption.f;
        if (cr3.a(caption, caption2)) {
            captionsSelectDialog.b.P(false);
            Context context = captionsSelectDialog.getContext();
            cr3.e(context, "context");
            wh0.j(context, false, null, 4, null);
        } else {
            rr5 rr5Var = rr5.a;
            String b2 = caption.b();
            cr3.e(b2, "newCaption.languageCode");
            rr5Var.h(b2);
            rr5Var.f(caption.e());
            captionsSelectDialog.b.F(caption);
            Context context2 = captionsSelectDialog.getContext();
            cr3.e(context2, "context");
            wh0.i(context2, true, caption);
        }
        VideoTracker.d(!cr3.a(caption, caption2), captionsSelectDialog.c, captionsSelectDialog.b.e());
        captionsSelectDialog.dismiss();
    }

    public static final Dialog h(Context context, pe3 pe3Var, String str) {
        return d.a(context, pe3Var, str);
    }

    @Override // com.snaptube.premium.playback.detail.options.ui.BaseOptionsDialog, android.app.Dialog
    public void onCreate(Bundle bundle) {
        Drawable drawable;
        super.onCreate(bundle);
        final ArrayList arrayList = new ArrayList(this.b.x());
        boolean T = this.b.T();
        if (T) {
            arrayList.add(0, Caption.f);
        }
        RecyclerView c = c();
        a aVar = new a(arrayList, this.b.U());
        aVar.setOnItemClickListener(new OnItemClickListener() { // from class: o.xh0
            @Override // com.chad.library.adapter.base.listener.OnItemClickListener
            public final void onItemClick(BaseQuickAdapter baseQuickAdapter, View view, int i) {
                CaptionsSelectDialog.g(arrayList, this, baseQuickAdapter, view, i);
            }
        });
        c.setAdapter(aVar);
        if (T && (drawable = ContextCompat.getDrawable(getContext(), R.drawable.list_group_divider)) != null) {
            c().addItemDecoration(new xz2(new int[]{1}, drawable));
        }
    }
}
