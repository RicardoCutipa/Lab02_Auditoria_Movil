package o;

import android.content.Context;
import android.graphics.Paint;
import android.graphics.Typeface;
import android.os.Build;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import androidx.core.content.ContextCompat;
import com.snaptube.premium.R;
import com.snaptube.premium.lyric.view.AbsLyricsView;
/* loaded from: classes4.dex */
public final class ee4 {
    public final AbsLyricsView a;
    public final Context b;
    public final float c;
    public final float d;
    public final int e;
    public final int f;
    public final int g;
    public final TextPaint h;
    public final TextPaint i;

    public ee4(AbsLyricsView absLyricsView, int i, int i2, float f) {
        cr3.f(absLyricsView, "absLyricsView");
        this.a = absLyricsView;
        Context context = absLyricsView.getContext();
        this.b = context;
        float a = mp3.a(i);
        this.c = a;
        float a2 = mp3.a(i2);
        this.d = a2;
        this.e = pn2.a(f);
        int color = ContextCompat.getColor(absLyricsView.getContext(), R.color.white_opacity60);
        this.f = color;
        this.g = ContextCompat.getColor(absLyricsView.getContext(), R.color.white_opacity100);
        TextPaint textPaint = new TextPaint();
        textPaint.setColor(color);
        textPaint.setAntiAlias(true);
        textPaint.setTextSize(a);
        Paint.Align align = Paint.Align.LEFT;
        textPaint.setTextAlign(align);
        textPaint.setFakeBoldText(true);
        this.h = textPaint;
        TextPaint textPaint2 = new TextPaint();
        textPaint2.setColor(ContextCompat.getColor(context, R.color.night_foreground_primary));
        textPaint2.setAntiAlias(true);
        textPaint2.setTextSize(a2);
        textPaint2.setTextAlign(align);
        textPaint2.setFakeBoldText(true);
        textPaint2.setTypeface(Typeface.create(Typeface.SANS_SERIF, 1));
        this.i = textPaint2;
    }

    public final AbsLyricsView a() {
        return this.a;
    }

    public final int b() {
        return this.g;
    }

    public final int c() {
        return this.f;
    }

    public final TextPaint d() {
        return this.h;
    }

    public final float e() {
        return this.c;
    }

    public final int f() {
        return this.e;
    }

    public final TextPaint g() {
        return this.i;
    }

    public final float h() {
        return this.d;
    }

    public final float i() {
        return this.d - this.c;
    }

    public final StaticLayout j(TextPaint textPaint, sf4 sf4Var) {
        StaticLayout.Builder obtain;
        StaticLayout.Builder lineSpacing;
        StaticLayout.Builder includePad;
        StaticLayout.Builder alignment;
        StaticLayout build;
        cr3.f(textPaint, "textPaint");
        cr3.f(sf4Var, "lineInfo");
        String c = sf4Var.c();
        if (!wq7.A(c) && this.a.getWidth() >= 0) {
            if (Build.VERSION.SDK_INT >= 23) {
                obtain = StaticLayout.Builder.obtain(c, 0, c.length(), textPaint, this.a.getWidth());
                lineSpacing = obtain.setLineSpacing(6.0f, 1.0f);
                includePad = lineSpacing.setIncludePad(false);
                alignment = includePad.setAlignment(Layout.Alignment.ALIGN_NORMAL);
                build = alignment.build();
                return build;
            }
            return new StaticLayout(c, textPaint, this.a.getWidth(), Layout.Alignment.ALIGN_NORMAL, 1.0f, 6.0f, false);
        }
        return null;
    }

    public /* synthetic */ ee4(AbsLyricsView absLyricsView, int i, int i2, float f, int i3, nf1 nf1Var) {
        this(absLyricsView, (i3 & 2) != 0 ? 18 : i, (i3 & 4) != 0 ? 24 : i2, (i3 & 8) != 0 ? 9.0f : f);
    }
}
