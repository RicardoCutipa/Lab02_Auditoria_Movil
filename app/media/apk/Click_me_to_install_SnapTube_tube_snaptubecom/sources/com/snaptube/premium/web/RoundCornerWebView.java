package com.snaptube.premium.web;

import android.content.Context;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.mbridge.msdk.MBridgeConstans;
import com.snaptube.util.ProductionEnv;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import o.cr3;
import o.nf1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\t\u0018\u00002\u00020\u0001:\u0001\nB\u001d\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007R*\u0010\u0010\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b8\u0006@FX\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/snaptube/premium/web/RoundCornerWebView;", "Lcom/snaptube/premium/web/NoCrashWebView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "value", "a", "I", "getTopRadius", "()I", "setTopRadius", "(I)V", "topRadius", "base_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class RoundCornerWebView extends NoCrashWebView {
    public int a;

    /* loaded from: classes4.dex */
    public final class a extends ViewOutlineProvider {
        public a() {
        }

        public final Path a(int i, int i2, int i3) {
            int i4;
            Path path = new Path();
            float f = i3;
            path.moveTo(f, 0.0f);
            path.lineTo(i - i3, 0.0f);
            float f2 = i;
            float f3 = i3 * 2;
            path.arcTo(new RectF(i - i4, 0.0f, f2, f3), -90.0f, 90.0f, false);
            float f4 = i2;
            path.lineTo(f2, f4);
            path.lineTo(0.0f, f4);
            path.lineTo(0.0f, f);
            path.arcTo(new RectF(0.0f, 0.0f, f3, f3), 180.0f, 90.0f, false);
            path.close();
            return path;
        }

        @Override // android.view.ViewOutlineProvider
        public void getOutline(View view, Outline outline) {
            cr3.f(view, MBridgeConstans.DYNAMIC_VIEW_KEY_VIEW);
            cr3.f(outline, "outline");
            int width = view.getWidth();
            int height = view.getHeight();
            try {
                outline.setRoundRect(0, 0, width, height, RoundCornerWebView.this.getTopRadius());
                outline.setRoundRect(0, 0, width, height, RoundCornerWebView.this.getTopRadius());
                if (a(width, height, RoundCornerWebView.this.getTopRadius()).isConvex()) {
                    outline.setConvexPath(a(width, height, RoundCornerWebView.this.getTopRadius()));
                }
            } catch (Exception e) {
                ProductionEnv.printStacktrace(e);
            }
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundCornerWebView(@NotNull Context context) {
        this(context, null, 2, null);
        cr3.f(context, "context");
    }

    public final int getTopRadius() {
        return this.a;
    }

    public final void setTopRadius(int i) {
        this.a = i;
        invalidate();
    }

    public /* synthetic */ RoundCornerWebView(Context context, AttributeSet attributeSet, int i, nf1 nf1Var) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public RoundCornerWebView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        setOutlineProvider(new a());
        setClipToOutline(true);
    }
}
