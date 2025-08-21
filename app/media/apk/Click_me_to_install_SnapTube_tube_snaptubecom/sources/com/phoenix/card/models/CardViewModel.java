package com.phoenix.card.models;

import android.view.View;
import android.widget.TextView;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.wandoujia.mvc.BaseModel;
import java.util.List;
import o.u3;
/* loaded from: classes3.dex */
public interface CardViewModel extends BaseModel {

    /* loaded from: classes3.dex */
    public enum MediaType {
        IMAGE,
        AUDIO_WITH_META,
        AUDIO,
        VIDEO,
        APK,
        AD,
        UNKNOWN
    }

    /* loaded from: classes3.dex */
    public enum SubBadgeType {
        NOT_DOWNLOADED(PhoenixApplication.y().getString(R.string.about_dialog_version));
        
        private int imageResId;
        private boolean isText = true;
        private boolean isVerticalColor = true;
        private String text;
        private int textColor;

        SubBadgeType(String str) {
            this.text = str;
        }

        public int getImageResId() {
            return this.imageResId;
        }

        public String getText() {
            return this.text;
        }

        public int getTextColor() {
            return this.textColor;
        }

        public boolean isText() {
            return this.isText;
        }

        public boolean isVerticalColor() {
            return this.isVerticalColor;
        }
    }

    List A(View view);

    List C();

    boolean E(View view);

    CharSequence a(TextView textView);

    u3 c(View view);

    List d(View view);

    u3 f(View view);

    CharSequence getDescription();

    String getIcon();

    MediaType getMediaType();

    CharSequence getTag();

    CharSequence i(TextView textView);

    u3 z(View view);
}
