package o;

import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.snaptube.premium.R;
import com.snaptube.premium.playback.detail.options.PlaybackOption;
/* loaded from: classes4.dex */
public final class et5 extends BaseQuickAdapter {
    public final pe3 a;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[PlaybackOption.values().length];
            try {
                iArr[PlaybackOption.QUALITY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[PlaybackOption.CAPTIONS.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[PlaybackOption.SPEED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[PlaybackOption.AUTO_PLAY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[PlaybackOption.LOOP_PLAY.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            a = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public et5(pe3 pe3Var) {
        super(R.layout.playback_options_dialog_item, null, 2, null);
        cr3.f(pe3Var, "player");
        this.a = pe3Var;
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: m */
    public void convert(BaseViewHolder baseViewHolder, PlaybackOption playbackOption) {
        cr3.f(baseViewHolder, "holder");
        cr3.f(playbackOption, "item");
        gt5 a2 = gt5.a(baseViewHolder.itemView);
        cr3.e(a2, "bind(holder.itemView)");
        ImageView imageView = a2.b;
        cr3.e(imageView, "binding.ivOptionIcon");
        ik3.b(imageView, playbackOption.getIcon(), R.color.content_main);
        a2.e.setText(getContext().getString(playbackOption.getTitle()));
        p(a2, playbackOption);
    }

    public final String n(String str) {
        String g = wh0.g(str);
        if (g == null) {
            return str;
        }
        return getContext().getString(R.string.caption_auto_generate, g);
    }

    public final void o(gt5 gt5Var, String str) {
        int i;
        TextView textView = gt5Var.c;
        if (str != null && !wq7.A(str)) {
            i = 0;
        } else {
            i = 8;
        }
        textView.setVisibility(i);
        gt5Var.d.setText(str);
    }

    /* JADX WARN: Code restructure failed: missing block: B:35:0x00b3, code lost:
        if (r6 == null) goto L40;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void p(o.gt5 r5, com.snaptube.premium.playback.detail.options.PlaybackOption r6) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: o.et5.p(o.gt5, com.snaptube.premium.playback.detail.options.PlaybackOption):void");
    }
}
