package o;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.extractor.pluginlib.youtube.YoutubeCodec;
import com.snaptube.premium.R;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import java.util.List;
/* loaded from: classes4.dex */
public class yi0 implements CardViewModel {
    public final LocalVideoAlbumInfo a;
    public CardViewModel.MediaType b;
    public String c;
    public String d;
    public String e;

    public yi0(LocalVideoAlbumInfo localVideoAlbumInfo) {
        this.a = localVideoAlbumInfo;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public List A(View view) {
        boolean z;
        Context context = view.getContext();
        if (view.getTag(R.id.more_from) != null) {
            z = true;
        } else {
            z = false;
        }
        return com.snaptube.premium.model.a.c(context, z, this.a);
    }

    @Override // com.phoenix.card.models.CardViewModel
    public List C() {
        return null;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public boolean E(View view) {
        return com.snaptube.premium.model.a.l(view.getContext(), this.a);
    }

    @Override // com.phoenix.card.models.CardViewModel
    public u3 c(View view) {
        return new di5(vv7.i(view.getContext()), this.a);
    }

    @Override // com.phoenix.card.models.CardViewModel
    public List d(View view) {
        return com.snaptube.premium.model.a.g(view.getContext(), this.a);
    }

    @Override // com.phoenix.card.models.CardViewModel
    public u3 f(View view) {
        if (getMediaType() == CardViewModel.MediaType.AUDIO_WITH_META) {
            return new c12(g6.d(), this.a.getId(), "card");
        }
        return null;
    }

    @Override // com.phoenix.card.models.CardViewModel
    /* renamed from: g */
    public String getDescription() {
        return null;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public String getIcon() {
        if (!TextUtils.isEmpty(this.d)) {
            return this.d;
        }
        String d = com.snaptube.premium.model.a.d(getMediaType(), this.a);
        if (!TextUtils.isEmpty(d)) {
            this.d = d;
        } else {
            this.d = ii0.b(q99.R(this.a.getFilePath()));
        }
        return this.d;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public CardViewModel.MediaType getMediaType() {
        if (this.b == null) {
            this.b = o();
        }
        return this.b;
    }

    @Override // com.phoenix.card.models.CardViewModel
    public CharSequence i(TextView textView) {
        if (this.c == null) {
            this.c = com.snaptube.premium.model.a.h(this.a);
        }
        return this.c;
    }

    public LocalVideoAlbumInfo k() {
        return this.a;
    }

    @Override // com.phoenix.card.models.CardViewModel
    /* renamed from: l */
    public String getTag() {
        LocalVideoAlbumInfo localVideoAlbumInfo = this.a;
        if (localVideoAlbumInfo != null && localVideoAlbumInfo.getNetVideoInfo() != null) {
            String str = this.e;
            if (str != null) {
                return str;
            }
            if (getMediaType() == CardViewModel.MediaType.IMAGE) {
                String upperCase = di2.C(this.a.getFilePath()).toUpperCase();
                this.e = upperCase;
                return upperCase;
            }
            String format = this.a.getNetVideoInfo().getFormat();
            if (!TextUtils.isEmpty(format) && YoutubeCodec.queryCodec(format) != null) {
                if ("extract_audio".equals(format)) {
                    this.e = "MP3 128K";
                    return "MP3 128K";
                }
                String formatAndRateStrByTag = YoutubeCodec.getFormatAndRateStrByTag(format);
                this.e = formatAndRateStrByTag;
                return formatAndRateStrByTag;
            }
            String upperCase2 = qj7.a(this.a.getFilePath()).toUpperCase();
            this.e = upperCase2;
            return upperCase2;
        }
        return null;
    }

    @Override // com.phoenix.card.models.CardViewModel
    /* renamed from: m */
    public String a(TextView textView) {
        if (getMediaType() == CardViewModel.MediaType.APK && this.a.getNetVideoInfo() != null && !TextUtils.isEmpty(this.a.getNetVideoInfo().getTitle())) {
            return this.a.getNetVideoInfo().getTitle();
        }
        return this.a.getDisplayName();
    }

    public final CardViewModel.MediaType o() {
        NetVideoInfo netVideoInfo = this.a.getNetVideoInfo();
        if (netVideoInfo == null) {
            return null;
        }
        String filePath = this.a.getFilePath();
        if (TextUtils.isEmpty(filePath)) {
            return null;
        }
        String C = di2.C(filePath);
        if (MediaUtil.d(C)) {
            if (netVideoInfo.isHasMediaMeta() && c12.j()) {
                return CardViewModel.MediaType.AUDIO_WITH_META;
            }
            return CardViewModel.MediaType.AUDIO;
        } else if (MediaUtil.n(C)) {
            return CardViewModel.MediaType.VIDEO;
        } else {
            if (MediaUtil.e(C)) {
                return CardViewModel.MediaType.IMAGE;
            }
            if (!"apk".equalsIgnoreCase(C)) {
                return null;
            }
            return CardViewModel.MediaType.APK;
        }
    }

    @Override // com.phoenix.card.models.CardViewModel
    public u3 z(View view) {
        return null;
    }
}
