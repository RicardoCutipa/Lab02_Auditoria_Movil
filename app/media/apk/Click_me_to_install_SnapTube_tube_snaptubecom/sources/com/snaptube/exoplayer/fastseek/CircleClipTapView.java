package com.snaptube.exoplayer.fastseek;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.View;
import com.mbridge.msdk.c.h;
import com.snaptube.player_guide.c;
import com.snaptube.player_guide.f;
import com.snaptube.premium.base.ui.R$color;
import kotlin.Metadata;
import o.cr3;
import org.jetbrains.annotations.NotNull;
@Metadata(d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ/\u0010\u0012\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\r2\u0006\u0010\u0011\u001a\u00020\rH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u0014H\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0018\u0010\u0019R\u0016\u0010\u001c\u001a\u00020\u001a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010\u001bR\u0016\u0010\u001e\u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u000b\u0010\u001dR\u0016\u0010 \u001a\u00020\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001f\u0010\u001dR\u0016\u0010$\u001a\u00020!8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010#R\u0016\u0010(\u001a\u00020%8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010+\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006,"}, d2 = {"Lcom/snaptube/exoplayer/fastseek/CircleClipTapView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "newIsLeft", "Lo/dd8;", "b", "(Z)V", "", "w", h.a, "oldw", "oldh", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", "a", "()V", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "backgroundPaint", "I", "widthPx", c.a, "heightPx", "Landroid/graphics/Path;", "d", "Landroid/graphics/Path;", "shapePath", "", "e", "F", "arcSize", f.c, "Z", "isLeft", "exoplayer_release"}, k = 1, mv = {1, 8, 0})
/* loaded from: classes3.dex */
public final class CircleClipTapView extends View {
    public Paint a;
    public int b;
    public int c;
    public Path d;
    public float e;
    public boolean f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CircleClipTapView(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        cr3.f(context, "context");
        cr3.f(attributeSet, "attrs");
        this.a = new Paint();
        this.d = new Path();
        this.e = 80.0f;
        this.f = true;
        Paint paint = this.a;
        paint.setStyle(Paint.Style.FILL);
        paint.setAntiAlias(true);
        paint.setColor(getResources().getColor(R$color.fast_seek_controller_color));
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        this.b = displayMetrics.widthPixels;
        this.c = displayMetrics.heightPixels;
        a();
    }

    public final void a() {
        float f;
        int i;
        float f2 = this.b * 0.5f;
        this.d.reset();
        boolean z = this.f;
        if (z) {
            f = 0.0f;
        } else {
            f = this.b;
        }
        if (z) {
            i = 1;
        } else {
            i = -1;
        }
        this.d.moveTo(f, 0.0f);
        float f3 = i;
        this.d.lineTo(((f2 - this.e) * f3) + f, 0.0f);
        Path path = this.d;
        float f4 = this.e;
        int i2 = this.c;
        path.quadTo(((f2 + f4) * f3) + f, i2 / 2, (f3 * (f2 - f4)) + f, i2);
        this.d.lineTo(f, this.c);
        this.d.close();
        invalidate();
    }

    public final void b(boolean z) {
        if (this.f != z) {
            this.f = z;
            a();
        }
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        cr3.f(canvas, "canvas");
        super.onDraw(canvas);
        canvas.clipPath(this.d);
        canvas.drawPath(this.d, this.a);
    }

    @Override // android.view.View
    public void onSizeChanged(int i, int i2, int i3, int i4) {
        super.onSizeChanged(i, i2, i3, i4);
        this.b = i;
        this.c = i2;
        a();
    }
}
