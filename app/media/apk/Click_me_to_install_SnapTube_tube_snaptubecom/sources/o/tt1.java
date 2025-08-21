package o;

import androidx.recyclerview.widget.BaseViewHolder;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.files.view.DownloadThumbView;
/* loaded from: classes4.dex */
public final class tt1 {
    public final BaseViewHolder a;

    /* loaded from: classes4.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CardViewModel.MediaType.values().length];
            try {
                iArr[CardViewModel.MediaType.AUDIO.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CardViewModel.MediaType.VIDEO.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CardViewModel.MediaType.IMAGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CardViewModel.MediaType.APK.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            a = iArr;
        }
    }

    public tt1(BaseViewHolder baseViewHolder) {
        cr3.f(baseViewHolder, "holder");
        this.a = baseViewHolder;
    }

    public static /* synthetic */ void b(tt1 tt1Var, CardViewModel.MediaType mediaType, String str, String str2, int i, Object obj) {
        if ((i & 4) != 0) {
            str2 = null;
        }
        tt1Var.a(mediaType, str, str2);
    }

    public final void a(CardViewModel.MediaType mediaType, String str, String str2) {
        cr3.f(mediaType, "mediaType");
        com.snaptube.premium.files.view.a.b((DownloadThumbView) this.a.getView(R.id.icon_layout), mediaType, str, str2);
    }

    public final void c(String str) {
        this.a.setText(R.id.tv_file_size, str);
    }

    public final void d(String str) {
        this.a.setText(R.id.tv_sub_title, str);
    }

    public final void e(boolean z) {
        this.a.setVisible(R.id.iv_divider_subtitle, z);
        this.a.setVisible(R.id.iv_subtitle, z);
    }

    public final void f(String str) {
        this.a.setText(R.id.tv_title, str);
    }

    public final void g(CardViewModel.MediaType mediaType) {
        cr3.f(mediaType, "mediaType");
        this.a.setImageResource(R.id.iv_type, h(mediaType));
    }

    public final int h(CardViewModel.MediaType mediaType) {
        int i = a.a[mediaType.ordinal()];
        if (i == 1) {
            return R.drawable.ic_music;
        }
        if (i != 2) {
            if (i != 3) {
                if (i != 4) {
                    return R.drawable.ic_music;
                }
                return R.drawable.ic_appmanager;
            }
            return R.drawable.ic_image;
        }
        return R.drawable.ic_youtube;
    }
}
