package o;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.widget.ImageView;
import com.phoenix.card.models.CardViewModel;
import com.phoenix.download.card.model.TaskCardModel;
import com.snaptube.media.model.IMediaFile;
import com.snaptube.premium.R;
import com.snaptube.premium.files.downloaded.view.DownloadItemActionDialog;
import com.snaptube.premium.files.view.DownloadThumbView;
import com.snaptube.taskManager.datasets.TaskInfo;
import java.io.File;
import java.util.ArrayList;
import java.util.List;
import net.pubnative.library.request.PubnativeRequest;
import o.u3;
/* loaded from: classes4.dex */
public final class ap4 {
    public static final a c = new a(null);
    public final boolean a;
    public Dialog b;

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final List a(Context context, IMediaFile iMediaFile, String str) {
            cr3.f(context, "context");
            cr3.f(iMediaFile, PubnativeRequest.Parameters.META_FIELDS);
            cr3.f(str, "from");
            ArrayList arrayList = new ArrayList(2);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            dr7.g(context, arrayList2, iMediaFile, str);
            dr7.m(context, arrayList2, iMediaFile.z(), str);
            if (!ws4.h(iMediaFile.z())) {
                dr7.o(context, arrayList2, iMediaFile);
            }
            dr7.d(context, arrayList2, iMediaFile, str);
            if (!arrayList2.isEmpty()) {
                arrayList.add(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(arrayList3);
            }
            return arrayList;
        }

        public final List b(Context context, IMediaFile iMediaFile) {
            cr3.f(context, "context");
            cr3.f(iMediaFile, PubnativeRequest.Parameters.META_FIELDS);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            if (iMediaFile.getMediaType() == 3) {
                dr7.n(context, arrayList2, iMediaFile.z());
            }
            dr7.r(context, arrayList2, iMediaFile.z());
            dr7.c(context, arrayList2, 0L, iMediaFile.z(), "");
            arrayList.add(arrayList2);
            return arrayList;
        }

        public final List c(Context context, IMediaFile iMediaFile, String str) {
            cr3.f(context, "context");
            cr3.f(iMediaFile, "iMediaFile");
            cr3.f(str, "from");
            ArrayList arrayList = new ArrayList(2);
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            dr7.h(context, arrayList2, iMediaFile.z(), str);
            dr7.m(context, arrayList2, iMediaFile.z(), str);
            dr7.o(context, arrayList3, iMediaFile);
            dr7.d(context, arrayList3, iMediaFile, str);
            if (!arrayList2.isEmpty()) {
                arrayList.add(arrayList2);
            }
            if (!arrayList3.isEmpty()) {
                arrayList.add(arrayList3);
            }
            return arrayList;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ap4(boolean z) {
        this.a = z;
    }

    public static final void f(ap4 ap4Var, DialogInterface dialogInterface) {
        cr3.f(ap4Var, "this$0");
        ap4Var.b = null;
    }

    public static final void h(ap4 ap4Var, DialogInterface dialogInterface) {
        cr3.f(ap4Var, "this$0");
        ap4Var.b = null;
    }

    public final u3 c(DownloadThumbView downloadThumbView, ImageView imageView, CardViewModel cardViewModel) {
        if (downloadThumbView != null && cardViewModel != null) {
            return new ur1(downloadThumbView, imageView, cardViewModel);
        }
        return new u3.a();
    }

    public final u3 d(DownloadThumbView downloadThumbView, IMediaFile iMediaFile) {
        if (downloadThumbView != null && iMediaFile != null) {
            if (iMediaFile.getMediaType() == 2) {
                return new p54(downloadThumbView, iMediaFile);
            }
            if (iMediaFile.getMediaType() == 3) {
                return new y74(downloadThumbView, iMediaFile);
            }
            return new u3.a();
        }
        return new u3.a();
    }

    public final void e(Context context, IMediaFile iMediaFile, String str, DownloadItemActionDialog.b bVar) {
        List list;
        List list2;
        cr3.f(context, "context");
        cr3.f(iMediaFile, PubnativeRequest.Parameters.META_FIELDS);
        cr3.f(str, "from");
        cr3.f(bVar, "playAction");
        Dialog dialog = this.b;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        DownloadItemActionDialog downloadItemActionDialog = new DownloadItemActionDialog(vv7.i(context));
        u3 d = d(downloadItemActionDialog.b0(), iMediaFile);
        if (!di2.d(new File(iMediaFile.z()).getParentFile())) {
            downloadItemActionDialog.j0(y41.d(context, R.color.text_secondary_color));
        }
        CardViewModel.MediaType mediaType = CardViewModel.MediaType.UNKNOWN;
        if (iMediaFile.getMediaType() == 3) {
            mediaType = CardViewModel.MediaType.VIDEO;
            list = c.c(context, iMediaFile, str);
        } else if (iMediaFile.getMediaType() == 2) {
            mediaType = CardViewModel.MediaType.AUDIO;
            list = c.a(context, iMediaFile, str);
        } else {
            list = null;
        }
        CardViewModel.MediaType mediaType2 = mediaType;
        if (this.a) {
            List b = c.b(context, iMediaFile);
            downloadItemActionDialog.l0(R.color.gray_weak);
            list2 = b;
        } else {
            list2 = list;
        }
        downloadItemActionDialog.k0(iMediaFile.M(), iMediaFile.getDuration(), iMediaFile.f0(), iMediaFile.e0(), mediaType2, d, list2);
        downloadItemActionDialog.o0(bVar);
        downloadItemActionDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.yo4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ap4.f(ap4.this, dialogInterface);
            }
        });
        downloadItemActionDialog.show();
        this.b = downloadItemActionDialog;
    }

    public final void g(Context context, TaskInfo taskInfo, DownloadItemActionDialog.b bVar) {
        cr3.f(context, "context");
        cr3.f(taskInfo, "taskInfo");
        cr3.f(bVar, "playAction");
        Dialog dialog = this.b;
        if (dialog != null && dialog.isShowing()) {
            return;
        }
        TaskCardModel a2 = mx7.a(taskInfo);
        DownloadItemActionDialog downloadItemActionDialog = new DownloadItemActionDialog(vv7.i(context));
        String str = taskInfo.k;
        cr3.e(str, "taskInfo.title");
        String i = taskInfo.i();
        cr3.e(i, "taskInfo.filePath");
        if (!TextUtils.isEmpty(i) && !di2.d(new File(i).getParentFile())) {
            downloadItemActionDialog.j0(y41.d(context, R.color.text_secondary_color));
        }
        List c2 = com.snaptube.premium.model.a.c(context, true ^ this.a, taskInfo.S());
        downloadItemActionDialog.k0(str, taskInfo.s, taskInfo.n(), "", a2.e().getMediaType(), c(downloadItemActionDialog.b0(), null, a2.e()), c2);
        downloadItemActionDialog.o0(bVar);
        downloadItemActionDialog.m0(new c12(vv7.i(context), i, "myfiles_download"));
        downloadItemActionDialog.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: o.zo4
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                ap4.h(ap4.this, dialogInterface);
            }
        });
        downloadItemActionDialog.show();
        this.b = downloadItemActionDialog;
    }
}
