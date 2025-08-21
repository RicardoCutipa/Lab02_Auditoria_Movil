package com.snaptube.premium.reyclerbin.adapter;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.chad.library.adapter.base.viewholder.multiselect.MultiSelector;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.f;
import com.snaptube.premium.R;
import com.snaptube.premium.reyclerbin.adapter.RecordViewHolder;
import com.snaptube.premium.reyclerbin.adapter.a;
import com.snaptube.ui.BaseSwappingHolder;
import kotlin.Metadata;
import o.cr3;
import o.e08;
import o.ek1;
import o.ep4;
import o.fe6;
import o.gk3;
import o.hi6;
@Metadata(d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000e\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0014\u001a\u0004\u0018\u00010\rH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J!\u0010\u001a\u001a\u0004\u0018\u00010\u00192\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0013\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001c\u0010(\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b&\u0010'R\u001c\u0010+\u001a\n %*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b)\u0010*R\u001c\u0010-\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b,\u0010'R\u001c\u0010/\u001a\n %*\u0004\u0018\u00010$0$8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b.\u0010'R\u001c\u0010\u0011\u001a\n %*\u0004\u0018\u00010\u00100\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b0\u0010*¨\u00061"}, d2 = {"Lcom/snaptube/premium/reyclerbin/adapter/RecordViewHolder;", "Lcom/snaptube/ui/BaseSwappingHolder;", "Landroid/view/View;", MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW, "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "ms", "<init>", "(Landroid/view/View;Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;)V", "Lcom/snaptube/premium/reyclerbin/adapter/a$b;", "wrapper", "Lo/dd8;", "R", "(Lcom/snaptube/premium/reyclerbin/adapter/a$b;)V", "", "U", "(Lcom/snaptube/premium/reyclerbin/adapter/a$b;)Ljava/lang/String;", "Landroid/widget/ImageView;", "ivIcon", "", "mediaType", "cover", "W", "(Landroid/widget/ImageView;ILjava/lang/String;)V", "Landroid/content/Context;", "context", "Landroid/graphics/drawable/Drawable;", "V", "(Landroid/content/Context;I)Landroid/graphics/drawable/Drawable;", "b", "Landroid/view/View;", "getView", "()Landroid/view/View;", com.snaptube.player_guide.c.a, "Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "getMs", "()Lcom/chad/library/adapter/base/viewholder/multiselect/MultiSelector;", "Landroid/widget/TextView;", "kotlin.jvm.PlatformType", "d", "Landroid/widget/TextView;", "tvTitle", "e", "Landroid/widget/ImageView;", "ivType", f.c, "tvFileSize", "g", "tvDuration", h.a, "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class RecordViewHolder extends BaseSwappingHolder {
    public final View b;
    public final MultiSelector c;
    public final TextView d;
    public final ImageView e;
    public final TextView f;
    public final TextView g;
    public final ImageView h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RecordViewHolder(View view, MultiSelector multiSelector) {
        super(view, multiSelector);
        cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
        cr3.f(multiSelector, "ms");
        this.b = view;
        this.c = multiSelector;
        this.d = (TextView) view.findViewById(R.id.tv_title);
        this.e = (ImageView) view.findViewById(R.id.iv_type);
        this.f = (TextView) view.findViewById(R.id.tv_file_size);
        this.g = (TextView) view.findViewById(R.id.tv_duration);
        this.h = (ImageView) view.findViewById(R.id.iv_icon);
        setSelectionModeBackgroundDrawable(null);
    }

    public static final void S(RecordViewHolder recordViewHolder, View view) {
        cr3.f(recordViewHolder, "this$0");
        recordViewHolder.c.tapSelection(recordViewHolder.getAdapterPosition(), recordViewHolder.getItemId());
    }

    public final void R(a.b bVar) {
        ek1 b;
        if (bVar != null && (b = bVar.b()) != null) {
            this.d.setText(b.m());
            this.e.setImageResource(fe6.a(bVar.b().k()));
            this.g.setText(U(bVar));
            this.f.setText(e08.m(b.h()));
            ImageView imageView = this.h;
            cr3.e(imageView, "ivIcon");
            W(imageView, bVar.b().k(), bVar.b().a());
            this.itemView.setOnClickListener(new View.OnClickListener() { // from class: o.rd6
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    RecordViewHolder.S(RecordViewHolder.this, view);
                }
            });
        }
    }

    public final String U(a.b bVar) {
        int k = bVar.b().k();
        ep4.a aVar = ep4.a;
        if (k == aVar.c()) {
            return "IMAGE";
        }
        if (k == aVar.a()) {
            return "APK";
        }
        long g = bVar.b().g() * 1000;
        if (g < 0) {
            g = 0;
        }
        String q = e08.q(g);
        cr3.e(q, "{\n        var duration =…eMillis(duration)\n      }");
        return q;
    }

    public final Drawable V(Context context, int i) {
        ep4.a aVar = ep4.a;
        if (i == aVar.b()) {
            return gk3.i(context, R.drawable.bg_files_default_music_cover, R.drawable.ic_music);
        }
        if (i == aVar.c()) {
            return gk3.i(context, R.drawable.bg_files_default_image_cover, R.drawable.ic_image);
        }
        if (i == aVar.d()) {
            return gk3.i(context, R.drawable.bg_files_default_video_cover, R.drawable.ic_youtube);
        }
        return gk3.i(context, R.drawable.bg_files_default_other_cover, R.drawable.ic_more_horizontal);
    }

    public final void W(ImageView imageView, int i, String str) {
        Context context = imageView.getContext();
        cr3.e(context, "ivIcon.context");
        Drawable V = V(context, i);
        imageView.setImageDrawable(V);
        ((hi6) ((hi6) com.bumptech.glide.a.v(imageView.getContext()).y(str).f0(V)).n(V)).H0(imageView);
    }
}
