package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.phoenix.card.models.CardViewModel;
import com.snaptube.premium.R;
import com.snaptube.premium.action.OpenMediaFileAction;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.files.downloaded.view.DownloadItemActionDialog;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.premium.model.LocalVideoAlbumInfo;
import com.snaptube.premium.model.NetVideoInfo;
import com.snaptube.premium.vault.LockManager;
import com.snaptube.premium.views.ContentCardView;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.wandoujia.mvc.BaseController;
import java.util.List;
import o.u3;
/* loaded from: classes3.dex */
public class ti0 implements BaseController {
    public Dialog a;
    public h b;

    /* loaded from: classes3.dex */
    public class a implements View.OnClickListener {
        public final /* synthetic */ CardViewModel a;
        public final /* synthetic */ b20 b;

        public a(CardViewModel cardViewModel, b20 b20Var) {
            this.a = cardViewModel;
            this.b = b20Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u3 z = this.a.z(this.b.getView());
            if (z != null) {
                z.execute();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class b implements View.OnClickListener {
        public final /* synthetic */ b20 a;
        public final /* synthetic */ CardViewModel b;

        public b(b20 b20Var, CardViewModel cardViewModel) {
            this.a = b20Var;
            this.b = cardViewModel;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m40 m40Var;
            View view2 = this.a.getView();
            u3 c = this.b.c(this.a.getView());
            if (c != null && (c instanceof jo3)) {
                c.execute();
                com.snaptube.premium.selfupgrade.incremental_upgrade.b.r(true, "click_download_apk");
            }
            if (view2 instanceof ContentCardView) {
                m40Var = ((ContentCardView) view2).getImageView();
            } else {
                m40Var = null;
            }
            if (m40Var != null && m40Var.getImageView() != null) {
                if (c != null && (c instanceof di5)) {
                    di5 di5Var = (di5) c;
                    if (di5Var.c()) {
                        OpenMediaFileAction.a(di5Var.b(), di5Var.a(), OpenMediaFileAction.From.TASK_CARD_BUTTON).execute();
                    }
                }
            } else if (c != null) {
                c.execute();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class c implements View.OnClickListener {
        public final /* synthetic */ CardViewModel a;
        public final /* synthetic */ b20 b;

        public c(CardViewModel cardViewModel, b20 b20Var) {
            this.a = cardViewModel;
            this.b = b20Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            u3 f = this.a.f(this.b.g());
            if (f != null) {
                f.execute();
            }
        }
    }

    /* loaded from: classes3.dex */
    public class d implements View.OnClickListener {
        public final /* synthetic */ CardViewModel a;
        public final /* synthetic */ b20 b;

        public d(CardViewModel cardViewModel, b20 b20Var) {
            this.a = cardViewModel;
            this.b = b20Var;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (this.a instanceof yi0) {
                Config.i6();
            }
            ti0 ti0Var = ti0.this;
            Context context = view.getContext();
            CardViewModel cardViewModel = this.a;
            ti0Var.o(context, cardViewModel, cardViewModel.A(this.b.r()));
        }
    }

    /* loaded from: classes3.dex */
    public class e implements DownloadItemActionDialog.b {
        public e() {
        }
    }

    /* loaded from: classes3.dex */
    public class f implements DialogInterface.OnDismissListener {
        public f() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            ti0.this.a = null;
        }
    }

    /* loaded from: classes3.dex */
    public static /* synthetic */ class g {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[CardViewModel.MediaType.values().length];
            a = iArr;
            try {
                iArr[CardViewModel.MediaType.IMAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                a[CardViewModel.MediaType.AUDIO_WITH_META.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                a[CardViewModel.MediaType.AUDIO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                a[CardViewModel.MediaType.VIDEO.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    /* loaded from: classes3.dex */
    public interface h {
    }

    @Override // com.wandoujia.mvc.BaseController
    /* renamed from: c */
    public void bind(b20 b20Var, CardViewModel cardViewModel) {
        String str;
        CardViewModel.MediaType mediaType;
        j(b20Var, cardViewModel);
        i(b20Var, cardViewModel);
        g(b20Var, cardViewModel);
        f(b20Var, cardViewModel);
        e(b20Var, cardViewModel);
        h(b20Var, cardViewModel);
        CharSequence tag = cardViewModel.getTag();
        if (TextUtils.isEmpty(tag)) {
            if (b20Var.i() != null) {
                b20Var.i().setVisibility(8);
            }
            if (b20Var.h() != null) {
                b20Var.h().setVisibility(8);
            }
            bv8.d(b20Var.o(), false);
            bv8.d(b20Var.c(), false);
        } else {
            String[] split = tag.toString().split(" ");
            String str2 = "";
            if (split.length != 1) {
                str = "";
            } else {
                str = split[0];
            }
            if (split.length == 2) {
                if (TextUtils.equals(split[0], split[1])) {
                    str = split[0];
                } else {
                    str2 = split[0];
                    str = split[1];
                }
            }
            if (b20Var.h() != null) {
                if (TextUtils.isEmpty(str2)) {
                    b20Var.h().setVisibility(8);
                    bv8.d(b20Var.c(), false);
                } else {
                    b20Var.h().setVisibility(0);
                    b20Var.h().setText(str2);
                    bv8.d(b20Var.c(), true);
                }
            }
            if (b20Var.i() != null) {
                if (TextUtils.isEmpty(str)) {
                    b20Var.i().setVisibility(8);
                    bv8.d(b20Var.o(), false);
                } else {
                    b20Var.i().setVisibility(0);
                    bv8.d(b20Var.o(), true);
                    b20Var.i().setText(str);
                    b20Var.i().setOnClickListener(new a(cardViewModel, b20Var));
                }
            }
        }
        if (b20Var.getView() != null) {
            b20Var.getView().setOnClickListener(new b(b20Var, cardViewModel));
        }
        if (b20Var.g() != null && (mediaType = cardViewModel.getMediaType()) != null && mediaType != CardViewModel.MediaType.UNKNOWN) {
            b20Var.g().setOnClickListener(new c(cardViewModel, b20Var));
        }
    }

    public void d(b20 b20Var, CardViewModel cardViewModel, h hVar) {
        this.b = hVar;
        bind(b20Var, cardViewModel);
    }

    public final void e(b20 b20Var, CardViewModel cardViewModel) {
        if (b20Var.e() == null) {
            return;
        }
        b20Var.e().setVisibility(8);
    }

    public final void f(b20 b20Var, CardViewModel cardViewModel) {
        if (b20Var.d() != null) {
            b20Var.d().setText(cardViewModel.getDescription());
        }
    }

    public void g(b20 b20Var, CardViewModel cardViewModel) {
        int i;
        if (b20Var.g() == null) {
            return;
        }
        CardViewModel.MediaType mediaType = cardViewModel.getMediaType();
        if (mediaType == null) {
            b20Var.g().setVisibility(8);
            return;
        }
        int i2 = g.a[mediaType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2 && i2 != 3) {
                if (i2 != 4) {
                    b20Var.g().setVisibility(8);
                    return;
                }
                i = 0;
            } else {
                i = R.drawable.ic_music_old;
            }
        } else {
            i = R.drawable.ic_image_old;
        }
        if (i == 0) {
            b20Var.g().setVisibility(8);
            return;
        }
        b20Var.g().setImageResource(i);
        b20Var.g().setVisibility(0);
    }

    public void h(b20 b20Var, CardViewModel cardViewModel) {
        if (b20Var.r() != null) {
            if (!cardViewModel.E(b20Var.r())) {
                b20Var.r().setVisibility(8);
                return;
            }
            b20Var.r().setVisibility(0);
            b20Var.r().setOnClickListener(new d(cardViewModel, b20Var));
        }
    }

    public void i(b20 b20Var, CardViewModel cardViewModel) {
        if (b20Var.getSubTitleView() != null) {
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
            List C = cardViewModel.C();
            if (C != null && !C.isEmpty()) {
                spannableStringBuilder.append(fi0.c(b20Var.getSubTitleView().getContext(), (int) b20Var.getSubTitleView().getTextSize(), C));
            }
            CharSequence i = cardViewModel.i(b20Var.getSubTitleView());
            if (i != null) {
                spannableStringBuilder.append(i);
            }
            b20Var.getSubTitleView().setText(spannableStringBuilder);
        }
    }

    public final void j(b20 b20Var, CardViewModel cardViewModel) {
        TextView titleView = b20Var.getTitleView();
        if (titleView != null) {
            titleView.setText(q99.D(LockManager.a.F(cardViewModel.a(titleView).toString())));
        }
    }

    public final u3 k(DownloadThumbView downloadThumbView, ImageView imageView, CardViewModel cardViewModel) {
        if (downloadThumbView != null && cardViewModel != null) {
            return new ur1(downloadThumbView, imageView, cardViewModel);
        }
        return new u3.a();
    }

    public final long l(CardViewModel cardViewModel) {
        NetVideoInfo netVideoInfo;
        if (cardViewModel instanceof xi0) {
            TaskInfo b2 = ((xi0) cardViewModel).b();
            if (b2 == null) {
                return 0L;
            }
            return b2.s;
        } else if (!(cardViewModel instanceof yi0)) {
            return 0L;
        } else {
            LocalVideoAlbumInfo k = ((yi0) cardViewModel).k();
            if (k == null) {
                netVideoInfo = null;
            } else {
                netVideoInfo = k.getNetVideoInfo();
            }
            if (netVideoInfo == null) {
                return 0L;
            }
            return netVideoInfo.getDuration();
        }
    }

    public final String m(CardViewModel cardViewModel) {
        if (cardViewModel instanceof yi0) {
            return ((yi0) cardViewModel).k().getFilePath();
        }
        return null;
    }

    public final String n(CardViewModel cardViewModel) {
        NetVideoInfo netVideoInfo;
        if (cardViewModel instanceof xi0) {
            TaskInfo b2 = ((xi0) cardViewModel).b();
            if (b2 == null) {
                return "";
            }
            return b2.n();
        } else if (!(cardViewModel instanceof yi0)) {
            return "";
        } else {
            LocalVideoAlbumInfo k = ((yi0) cardViewModel).k();
            if (k == null) {
                netVideoInfo = null;
            } else {
                netVideoInfo = k.getNetVideoInfo();
            }
            if (netVideoInfo == null) {
                return "";
            }
            return netVideoInfo.getSource();
        }
    }

    public final void o(Context context, CardViewModel cardViewModel, List list) {
        if (list == null || list.isEmpty() || !vv7.U(context)) {
            return;
        }
        Dialog dialog = this.a;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        DownloadItemActionDialog downloadItemActionDialog = new DownloadItemActionDialog(vv7.i(context));
        String charSequence = cardViewModel.a(null).toString();
        String m = m(cardViewModel);
        String n = n(cardViewModel);
        downloadItemActionDialog.k0(charSequence, l(cardViewModel), n, "", cardViewModel.getMediaType(), k(downloadItemActionDialog.b0(), null, cardViewModel), list);
        downloadItemActionDialog.o0(new e());
        downloadItemActionDialog.m0(new c12(vv7.i(context), m, "myfiles_download"));
        downloadItemActionDialog.setOnDismissListener(new f());
        downloadItemActionDialog.show();
        this.a = downloadItemActionDialog;
    }
}
