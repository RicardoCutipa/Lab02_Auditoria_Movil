package o;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.style.DynamicDrawableSpan;
import android.text.style.ForegroundColorSpan;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.R$styleable;
import com.snaptube.premium.app.PhoenixApplication;
import java.util.Iterator;
import java.util.List;
/* loaded from: classes3.dex */
public abstract class fi0 {

    /* loaded from: classes3.dex */
    public class a extends DynamicDrawableSpan {
        public final /* synthetic */ int a;
        public final /* synthetic */ int b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i, int i2, int i3) {
            super(i);
            this.a = i2;
            this.b = i3;
        }

        @Override // android.text.style.DynamicDrawableSpan
        public Drawable getDrawable() {
            Drawable drawable = PhoenixApplication.y().getResources().getDrawable(this.a);
            if (drawable != null && drawable.getIntrinsicHeight() != 0) {
                float f = this.b;
                drawable.setBounds(0, 0, (int) ((drawable.getIntrinsicWidth() * f) / drawable.getIntrinsicHeight()), (int) f);
            }
            return drawable;
        }
    }

    public static DynamicDrawableSpan a(int i, int i2) {
        return new a(1, i2, i);
    }

    public static CharSequence b(String str, int i) {
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(i), 0, str.length(), 17);
        return spannableString;
    }

    public static CharSequence c(Context context, int i, List list) {
        int textColor;
        if (list != null && !list.isEmpty()) {
            StringBuilder sb = new StringBuilder();
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                CardViewModel.SubBadgeType subBadgeType = (CardViewModel.SubBadgeType) it2.next();
                if (subBadgeType.isText()) {
                    sb.append(subBadgeType.getText());
                } else {
                    sb.append(" ");
                }
                sb.append(" ");
            }
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(sb.toString());
            Iterator it3 = list.iterator();
            int i2 = 0;
            while (it3.hasNext()) {
                CardViewModel.SubBadgeType subBadgeType2 = (CardViewModel.SubBadgeType) it3.next();
                if (subBadgeType2.isText()) {
                    if (subBadgeType2.isVerticalColor()) {
                        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(R$styleable.NirvanaTheme);
                        textColor = context.getResources().getColor(obtainStyledAttributes.getResourceId(6, R.color.explore_home_color_normal));
                        obtainStyledAttributes.recycle();
                    } else {
                        textColor = subBadgeType2.getTextColor();
                    }
                    spannableStringBuilder.setSpan(new ForegroundColorSpan(textColor), i2, subBadgeType2.getText().length() + i2, 17);
                    i2 += subBadgeType2.getText().length() + 1;
                } else {
                    spannableStringBuilder.setSpan(a(i, subBadgeType2.getImageResId()), i2, i2 + 1, 17);
                    i2 += 2;
                }
            }
            return spannableStringBuilder;
        }
        return "";
    }
}
