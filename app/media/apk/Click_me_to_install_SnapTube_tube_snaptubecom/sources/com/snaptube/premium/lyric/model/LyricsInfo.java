package com.snaptube.premium.lyric.model;

import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.TextPaint;
import android.text.style.RelativeSizeSpan;
import androidx.core.content.ContextCompat;
import com.mbridge.msdk.playercommon.exoplayer2.text.ttml.TtmlNode;
import com.snaptube.extractor.pluginlib.models.Format;
import com.snaptube.premium.R;
import com.wandoujia.base.config.GlobalConfig;
import java.util.HashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt___CollectionsKt;
import o.cr3;
import o.nf1;
import o.sf4;
import o.vu2;
import org.jetbrains.annotations.NotNull;
/* loaded from: classes4.dex */
public final class LyricsInfo {
    public static final a e = new a(null);
    public List a;
    public String b;
    public String c;
    public HashMap d;

    @Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\r\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, d2 = {"Lcom/snaptube/premium/lyric/model/LyricsInfo$RelativeSizeColorSpan;", "Landroid/text/style/RelativeSizeSpan;", "", Format.Fields.SIZE, "", TtmlNode.ATTR_TTS_COLOR, "<init>", "(FI)V", "Landroid/text/TextPaint;", "ds", "Lo/dd8;", "updateDrawState", "(Landroid/text/TextPaint;)V", "a", "I", "getColor", "()I", "snaptube_classicNormalRelease"}, k = 1, mv = {1, 8, 0})
    /* loaded from: classes4.dex */
    public static final class RelativeSizeColorSpan extends RelativeSizeSpan {
        public final int a;

        public RelativeSizeColorSpan(float f, int i) {
            super(f);
            this.a = i;
        }

        @Override // android.text.style.RelativeSizeSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint textPaint) {
            cr3.f(textPaint, "ds");
            super.updateDrawState(textPaint);
            textPaint.setColor(this.a);
            textPaint.setFakeBoldText(true);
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

    public LyricsInfo(List list, String str) {
        cr3.f(str, "type");
        this.a = list;
        this.b = str;
        this.c = "";
    }

    public final CharSequence a(String str) {
        cr3.f(str, "selectedString");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        List<sf4> list = this.a;
        if (list != null) {
            boolean z = false;
            for (sf4 sf4Var : list) {
                if (cr3.a(sf4Var.c(), str)) {
                    spannableStringBuilder.append((CharSequence) e(sf4Var.c()));
                    spannableStringBuilder.append((CharSequence) "\n");
                    z = true;
                } else if (z) {
                    spannableStringBuilder.append((CharSequence) sf4Var.c());
                    spannableStringBuilder.append((CharSequence) "\n");
                }
            }
        }
        return spannableStringBuilder;
    }

    public final String b() {
        String i0;
        List list = this.a;
        if (list == null || (i0 = CollectionsKt___CollectionsKt.i0(list, "\n", null, null, 0, null, new vu2() { // from class: com.snaptube.premium.lyric.model.LyricsInfo$getLyricsContent$1
            @Override // o.vu2
            @NotNull
            public final CharSequence invoke(@NotNull sf4 sf4Var) {
                cr3.f(sf4Var, "it");
                return sf4Var.c();
            }
        }, 30, null)) == null) {
            return "";
        }
        return i0;
    }

    public final List c() {
        return this.a;
    }

    public final String d() {
        return this.c;
    }

    public final SpannableString e(String str) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new RelativeSizeColorSpan(1.2f, ContextCompat.getColor(GlobalConfig.getAppContext(), R.color.white_opacity100)), 0, str.length(), 17);
        return spannableString;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof LyricsInfo) {
            LyricsInfo lyricsInfo = (LyricsInfo) obj;
            return cr3.a(this.a, lyricsInfo.a) && cr3.a(this.b, lyricsInfo.b);
        }
        return false;
    }

    public final String f() {
        return this.b;
    }

    public final void g(String str) {
        cr3.f(str, "<set-?>");
        this.c = str;
    }

    public final void h(HashMap hashMap) {
        this.d = hashMap;
    }

    public int hashCode() {
        List list = this.a;
        return ((list == null ? 0 : list.hashCode()) * 31) + this.b.hashCode();
    }

    public String toString() {
        List list = this.a;
        String str = this.b;
        return "LyricsInfo(lyricsInfoList=" + list + ", type=" + str + ")";
    }
}
