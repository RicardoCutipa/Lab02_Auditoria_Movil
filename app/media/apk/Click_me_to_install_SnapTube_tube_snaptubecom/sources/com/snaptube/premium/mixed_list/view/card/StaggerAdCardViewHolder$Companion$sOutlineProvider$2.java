package com.snaptube.premium.mixed_list.view.card;

import android.graphics.Outline;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.mbridge.msdk.MBridgeConstans;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.tu2;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000\u0007\n\u0002\b\u0004*\u0001\u0000\u0010\u0003\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, d2 = {"com/snaptube/premium/mixed_list/view/card/StaggerAdCardViewHolder$Companion$sOutlineProvider$2$a", "invoke", "()Lcom/snaptube/premium/mixed_list/view/card/StaggerAdCardViewHolder$Companion$sOutlineProvider$2$a;", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
final class StaggerAdCardViewHolder$Companion$sOutlineProvider$2 extends Lambda implements tu2 {
    public static final StaggerAdCardViewHolder$Companion$sOutlineProvider$2 INSTANCE = new StaggerAdCardViewHolder$Companion$sOutlineProvider$2();

    /* loaded from: classes4.dex */
    public static final class a extends ViewOutlineProvider {
        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(outline, "outline");
            Drawable background = view.getBackground();
            if (background != null) {
                background.getOutline(outline);
                outline.setAlpha(0.4f);
                return;
            }
            outline.setRect(0, 0, view.getWidth(), view.getHeight());
            outline.setAlpha(0.0f);
        }
    }

    public StaggerAdCardViewHolder$Companion$sOutlineProvider$2() {
        super(0);
    }

    @Override // o.tu2
    @NotNull
    public final a invoke() {
        return new a();
    }
}
