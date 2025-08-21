package com.snaptube.premium.dialog;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.app.Activity;
import android.app.Dialog;
import android.app.DialogFragment;
import android.app.Fragment;
import android.app.FragmentManager;
import android.app.FragmentTransaction;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcelable;
import android.provider.MediaStore;
import android.support.v4.media.MediaMetadataCompat;
import android.text.Editable;
import android.text.SpannableString;
import android.text.TextUtils;
import android.text.TextWatcher;
import android.text.style.ForegroundColorSpan;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.View;
import android.view.WindowManager;
import android.view.animation.CycleInterpolator;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import com.snaptube.extractor.pluginlib.utils.MediaUtil;
import com.snaptube.premium.R;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.dialog.ViewMusicInfoDialogFragment;
import com.snaptube.premium.reyclerbin.MediaBakProvider;
import com.snaptube.taskManager.datasets.TaskInfo;
import com.snaptube.taskManager.provider.TaskInfoDBUtils;
import com.wandoujia.base.reflect.JavaCalls;
import com.wandoujia.base.utils.MediaUtilsV30;
import com.wandoujia.base.utils.RxBus;
import com.wandoujia.base.view.a;
import java.io.File;
import java.util.ArrayList;
import java.util.concurrent.Callable;
import o.ai;
import o.d88;
import o.dd8;
import o.di2;
import o.e08;
import o.gk3;
import o.iq6;
import o.jk1;
import o.jn4;
import o.pm4;
import o.q18;
import o.q48;
import o.q99;
import o.rh2;
import o.sy4;
import o.ta0;
import o.tu2;
import o.ub7;
import o.un4;
import o.wh7;
import o.x6;
import o.xi6;
import o.y22;
import o.yl4;
/* loaded from: classes4.dex */
public class ViewMusicInfoDialogFragment extends DialogFragment implements View.OnClickListener, a.c {
    public static final String k = "ViewMusicInfoDialogFragment";
    public Drawable a;
    public TaskInfo b;
    public String c;
    public MediaMetadataCompat.Builder e;
    public Bitmap f;
    public boolean g;
    public boolean h;
    public com.wandoujia.base.view.a i;
    public long d = 0;
    public int j = 200;

    /* loaded from: classes4.dex */
    public class a extends ub7 {
        public final /* synthetic */ Dialog d;
        public final /* synthetic */ MediaMetadataCompat.Builder e;
        public final /* synthetic */ long f;

        public a(Dialog dialog, MediaMetadataCompat.Builder builder, long j) {
            this.d = dialog;
            this.e = builder;
            this.f = j;
        }

        @Override // o.ax7
        /* renamed from: q */
        public void i(Bitmap bitmap, d88 d88Var) {
            ViewMusicInfoDialogFragment.this.t(this.d, this.e, this.f, ta0.a(bitmap));
        }
    }

    /* loaded from: classes4.dex */
    public class b extends AnimatorListenerAdapter {
        public final /* synthetic */ View a;

        public b(View view) {
            this.a = view;
        }

        @Override // android.animation.AnimatorListenerAdapter, android.animation.Animator.AnimatorListener
        public void onAnimationEnd(Animator animator) {
            this.a.setTranslationX(0.0f);
        }
    }

    /* loaded from: classes4.dex */
    public class c extends iq6 {

        /* loaded from: classes4.dex */
        public class a implements tu2 {
            public a() {
            }

            @Override // o.tu2
            /* renamed from: a */
            public dd8 invoke() {
                ViewMusicInfoDialogFragment.this.dismissAllowingStateLoss();
                return null;
            }
        }

        public c() {
        }

        @Override // o.iq6
        /* renamed from: h */
        public f b(e... eVarArr) {
            boolean z;
            boolean z2 = false;
            e eVar = eVarArr[0];
            String str = eVar.b;
            String str2 = eVar.a;
            f fVar = new f();
            fVar.a = str2;
            fVar.b = str;
            fVar.c = true;
            MediaMetadataCompat mediaMetadataCompat = eVar.c;
            if (mediaMetadataCompat != null && !jn4.v(mediaMetadataCompat, ViewMusicInfoDialogFragment.this.c)) {
                z = false;
            } else {
                z = true;
            }
            if (z && eVar.c != null) {
                pm4.p(str);
            }
            if (!TextUtils.isEmpty(str) && !TextUtils.isEmpty(str2)) {
                boolean U = di2.U(ViewMusicInfoDialogFragment.this.c, str);
                if (U) {
                    TaskInfoDBUtils.f1(ViewMusicInfoDialogFragment.this.b.a, str);
                    TaskInfoDBUtils.j1(ViewMusicInfoDialogFragment.this.b.a, str2);
                    MediaBakProvider.f(ViewMusicInfoDialogFragment.this.c, str);
                    pm4.r(ViewMusicInfoDialogFragment.this.c, str2);
                    pm4.q(ViewMusicInfoDialogFragment.this.c, str);
                    wh7.k(ViewMusicInfoDialogFragment.this.c, str);
                }
                fVar.c = U;
            }
            if (z && fVar.c) {
                z2 = true;
            }
            fVar.c = z2;
            return fVar;
        }

        @Override // o.iq6
        /* renamed from: i */
        public void g(f fVar) {
            ViewMusicInfoDialogFragment.this.b.k = fVar.a;
            ViewMusicInfoDialogFragment.this.b.P(fVar.b);
            ViewMusicInfoDialogFragment.this.x(fVar);
            if (fVar.c) {
                if (!TextUtils.isEmpty(fVar.a)) {
                    un4.c(PhoenixApplication.y(), ViewMusicInfoDialogFragment.this.b.i(), new a());
                } else {
                    ViewMusicInfoDialogFragment.this.dismissAllowingStateLoss();
                }
            }
        }
    }

    /* loaded from: classes4.dex */
    public class d implements TextWatcher {
        public d() {
        }

        @Override // android.text.TextWatcher
        public void afterTextChanged(Editable editable) {
            ViewMusicInfoDialogFragment.this.I(editable.toString());
        }

        @Override // android.text.TextWatcher
        public void beforeTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }

        @Override // android.text.TextWatcher
        public void onTextChanged(CharSequence charSequence, int i, int i2, int i3) {
        }
    }

    /* loaded from: classes4.dex */
    public static class e {
        public String a;
        public String b;
        public MediaMetadataCompat c;
    }

    /* loaded from: classes4.dex */
    public static class f {
        public String a;
        public String b;
        public boolean c;

        public f() {
        }

        public f(String str, String str2, boolean z) {
            this.a = str;
            this.b = str2;
            this.c = z;
        }
    }

    public static void E(Dialog dialog, int i, CharSequence charSequence) {
        View findViewById = dialog.findViewById(i);
        if (findViewById instanceof TextView) {
            ((TextView) findViewById).setText(charSequence);
        }
    }

    public static void F(Dialog dialog, int i, int i2) {
        View findViewById = dialog.findViewById(i);
        if (findViewById != null) {
            findViewById.setVisibility(i2);
        }
    }

    public static ViewMusicInfoDialogFragment G(Activity activity, long j, String str, MediaMetadataCompat mediaMetadataCompat, boolean z) {
        FragmentTransaction beginTransaction = activity.getFragmentManager().beginTransaction();
        FragmentManager fragmentManager = activity.getFragmentManager();
        String str2 = k;
        Fragment findFragmentByTag = fragmentManager.findFragmentByTag(str2);
        if (findFragmentByTag != null) {
            beginTransaction.remove(findFragmentByTag);
        }
        beginTransaction.addToBackStack(null);
        beginTransaction.commitAllowingStateLoss();
        ViewMusicInfoDialogFragment viewMusicInfoDialogFragment = new ViewMusicInfoDialogFragment();
        Bundle bundle = new Bundle();
        bundle.putLong("TASKINFO_ID", j);
        bundle.putString("FILE_PATH", str);
        bundle.putParcelable("META", mediaMetadataCompat);
        viewMusicInfoDialogFragment.setArguments(bundle);
        try {
            JavaCalls.callMethodOrThrow(viewMusicInfoDialogFragment, "showAllowingStateLoss", activity.getFragmentManager(), str2);
        } catch (Exception e2) {
            viewMusicInfoDialogFragment.show(activity.getFragmentManager(), k);
            e2.printStackTrace();
        }
        viewMusicInfoDialogFragment.h = z;
        return viewMusicInfoDialogFragment;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void I(String str) {
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        boolean x = e08.x(str, this.j);
        EditText editText = (EditText) dialog.findViewById(R.id.title);
        TextView textView = (TextView) dialog.findViewById(R.id.save);
        View findViewById = dialog.findViewById(R.id.error_line);
        if (x) {
            findViewById.setVisibility(8);
            editText.setBackground(this.a);
            textView.setTextColor(getResources().getColor(R.color.v5_accent_secondary_color));
            return;
        }
        findViewById.setVisibility(0);
        editText.setBackground(null);
        textView.setTextColor(getResources().getColor(R.color.text_secondary_color));
    }

    public static Bitmap k(Context context, Uri uri) {
        return gk3.c(context, uri, 720, 1080, Bitmap.Config.RGB_565);
    }

    public static /* synthetic */ void o(EditText editText, View view) {
        editText.setMinWidth(view.getWidth());
    }

    private boolean u() {
        dismiss();
        return true;
    }

    private void w() {
        MediaMetadataCompat build;
        int i;
        Dialog dialog = getDialog();
        if (dialog == null) {
            return;
        }
        String trim = ((TextView) dialog.findViewById(R.id.title)).getText().toString().trim();
        String trim2 = ((TextView) dialog.findViewById(R.id.artist)).getText().toString().trim();
        String trim3 = ((TextView) dialog.findViewById(R.id.album)).getText().toString().trim();
        if (!e08.x(trim, this.j)) {
            View findViewById = dialog.findViewById(R.id.error_line);
            findViewById.setTranslationX(0.0f);
            findViewById.animate().translationX(jk1.b(getActivity(), 4)).setInterpolator(new CycleInterpolator(4.0f)).setDuration(400L).setListener(new b(findViewById)).start();
            Context y = PhoenixApplication.y();
            if (TextUtils.isEmpty(trim)) {
                i = R.string.hint_input_filename;
            } else {
                i = R.string.file_name_exceed_limit;
            }
            q48.l(y, i);
            return;
        }
        this.g = isCancelable();
        setCancelable(false);
        boolean m = m();
        if (m) {
            this.e.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, jn4.f(trim2));
            this.e.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, jn4.e(trim3));
        }
        Bitmap bitmap = this.f;
        if (bitmap != null) {
            this.e.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, bitmap);
        }
        if (!m && this.f == null) {
            build = null;
        } else {
            MediaMetadataCompat build2 = this.e.build();
            if (yl4.s(build2) == null) {
                this.e.putString(MediaMetadataCompat.METADATA_KEY_TITLE, "");
            }
            if (yl4.b(build2) == null) {
                this.e.putString(MediaMetadataCompat.METADATA_KEY_ARTIST, "");
            }
            if (yl4.a(build2) == null) {
                this.e.putString(MediaMetadataCompat.METADATA_KEY_ALBUM, "");
            }
            build = this.e.build();
        }
        A(trim, build);
    }

    private void z(Dialog dialog) {
        WindowManager.LayoutParams attributes = dialog.getWindow().getAttributes();
        attributes.width = (int) TypedValue.applyDimension(1, 300.0f, getActivity().getResources().getDisplayMetrics());
        attributes.height = -2;
        dialog.getWindow().setAttributes(attributes);
    }

    public final void A(String str, MediaMetadataCompat mediaMetadataCompat) {
        String str2 = this.b.k;
        if (TextUtils.equals(str, str2) && mediaMetadataCompat == null) {
            dismiss();
            return;
        }
        final e eVar = new e();
        eVar.c = mediaMetadataCompat;
        if (!TextUtils.equals(str, str2)) {
            String O = q99.O(str);
            String b2 = rh2.b(this.c);
            String replace = this.c.replace(b2 + ".", O + ".");
            if (new File(replace).exists()) {
                if (getActivity() != null) {
                    q48.e(getActivity(), R.string.toast_file_exist);
                    return;
                }
                return;
            }
            eVar.a = str;
            eVar.b = replace;
        }
        if (ai.c() && mediaMetadataCompat != null) {
            ArrayList arrayList = new ArrayList();
            arrayList.add(this.c);
            MediaUtilsV30.j(arrayList, x6.c(), new tu2() { // from class: o.ot8
                @Override // o.tu2
                public final Object invoke() {
                    dd8 r;
                    r = ViewMusicInfoDialogFragment.this.r(eVar);
                    return r;
                }
            }, new tu2() { // from class: o.pt8
                @Override // o.tu2
                public final Object invoke() {
                    dd8 s;
                    s = ViewMusicInfoDialogFragment.this.s();
                    return s;
                }
            });
            return;
        }
        B(eVar);
    }

    public final void B(e eVar) {
        sy4.c(getActivity(), getString(R.string.saving_music_info), null, false);
        new c().c(eVar);
    }

    public final void C(Dialog dialog, Bitmap bitmap) {
        if (dialog == null) {
            return;
        }
        this.d++;
        if (bitmap == null) {
            return;
        }
        View findViewById = dialog.findViewById(R.id.artwork);
        if (!(findViewById instanceof ImageView)) {
            return;
        }
        ((ImageView) findViewById).setImageBitmap(bitmap);
    }

    public final void D(Dialog dialog, MediaMetadataCompat.Builder builder) {
        long j = this.d + 1;
        this.d = j;
        MediaMetadataCompat build = builder.build();
        String j2 = yl4.j(build);
        Bitmap i = yl4.i(build);
        if (i != null) {
            t(dialog, builder, j, i);
        } else if (!TextUtils.isEmpty(j2)) {
            com.bumptech.glide.a.v(dialog.getContext()).c().Q0(j2).a((xi6) ((xi6) xi6.C0(R.drawable.bg_layer).c()).d0(400, 400)).E0(new a(dialog, builder, j));
        }
    }

    public final boolean H() {
        TaskInfo taskInfo = this.b;
        if (!taskInfo.z) {
            taskInfo.z = true;
            TaskInfoDBUtils.c1(taskInfo.a, true);
            return true;
        }
        return false;
    }

    @Override // com.wandoujia.base.view.a.c
    public void close() {
        if (this.h) {
            dismissAllowingStateLoss();
        }
    }

    public final void l(Dialog dialog) {
        String string;
        int i = 0;
        this.f = null;
        MediaMetadataCompat.Builder builder = this.e;
        dialog.setContentView(R.layout.music_info_dialog_view_layout);
        z(dialog);
        String string2 = getActivity().getString(R.string.music_title);
        String str = string2.toString() + " *";
        SpannableString spannableString = new SpannableString(str);
        spannableString.setSpan(new ForegroundColorSpan(-65536), str.length() - 1, str.length(), 33);
        E(dialog, R.id.label_title, spannableString);
        MediaMetadataCompat build = builder.build();
        E(dialog, R.id.file_name, di2.D(this.b.i()));
        E(dialog, R.id.title, this.b.k);
        E(dialog, R.id.album, yl4.a(build));
        E(dialog, R.id.artist, yl4.b(build));
        String o2 = yl4.o(build);
        if (TextUtils.isEmpty(o2)) {
            string = "";
        } else {
            string = getActivity().getString(R.string.music_search_source, o2);
        }
        E(dialog, R.id.search_provider, string);
        D(dialog, builder);
        View findViewById = dialog.findViewById(R.id.artwork);
        F(dialog, R.id.edit_artwork, 0);
        F(dialog, R.id.search_provider, 8);
        F(dialog, R.id.back, 0);
        F(dialog, R.id.save, 0);
        F(dialog, R.id.edit, 4);
        if (!m()) {
            F(dialog, R.id.label_album, 8);
            F(dialog, R.id.album, 8);
            F(dialog, R.id.label_artist, 8);
            F(dialog, R.id.artist, 8);
        }
        dialog.findViewById(R.id.search_provider).setOnClickListener(this);
        dialog.findViewById(R.id.edit_artwork).setOnClickListener(this);
        findViewById.setOnClickListener(this);
        dialog.findViewById(R.id.back).setOnClickListener(this);
        dialog.findViewById(R.id.save).setOnClickListener(this);
        dialog.findViewById(R.id.edit).setOnClickListener(this);
        final View findViewById2 = dialog.findViewById(R.id.scroll_view_title);
        final EditText editText = (EditText) dialog.findViewById(R.id.title);
        findViewById2.post(new Runnable() { // from class: o.rt8
            @Override // java.lang.Runnable
            public final void run() {
                ViewMusicInfoDialogFragment.o(editText, findViewById2);
            }
        });
        this.a = editText.getBackground();
        String obj = editText.getText().toString();
        if (obj.length() > this.j) {
            this.j = obj.length();
        }
        if (!TextUtils.isEmpty(obj)) {
            i = obj.length();
        }
        editText.setSelection(i);
        editText.addTextChangedListener(new d());
        I(obj);
    }

    public final boolean m() {
        return Config.o3();
    }

    public final boolean n() {
        if (this.b != null && !TextUtils.isEmpty(this.c) && this.e != null) {
            return true;
        }
        return false;
    }

    @Override // android.app.Fragment
    public void onActivityResult(int i, int i2, Intent intent) {
        super.onActivityResult(i, i2, intent);
        if (intent != null && i == 101 && i2 == -1) {
            this.f = k(getActivity(), intent.getData());
            C(getDialog(), this.f);
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int id = view.getId();
        if (id == R.id.back) {
            u();
        } else if (id == R.id.save) {
            w();
        } else if (id == R.id.edit_artwork || id == R.id.artwork) {
            v();
        }
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onCreate(Bundle bundle) {
        TaskInfo.TaskType taskType;
        super.onCreate(bundle);
        if (getArguments() != null) {
            long j = getArguments().getLong("TASKINFO_ID");
            Parcelable parcelable = getArguments().getParcelable("META");
            if (parcelable instanceof MediaMetadataCompat) {
                this.e = new MediaMetadataCompat.Builder((MediaMetadataCompat) parcelable);
                getArguments().remove("META");
            }
            String string = getArguments().getString("FILE_PATH");
            this.c = string;
            if (j == -1) {
                String C = di2.C(string);
                if (MediaUtil.g(C)) {
                    taskType = TaskInfo.TaskType.TASK_MP3;
                } else if (MediaUtil.f(C)) {
                    taskType = TaskInfo.TaskType.TASK_M4A;
                } else {
                    taskType = TaskInfo.TaskType.UNKNOWN;
                }
                TaskInfo taskInfo = new TaskInfo(taskType);
                this.b = taskInfo;
                taskInfo.P(this.c);
            } else {
                this.b = TaskInfoDBUtils.x0(j);
            }
        }
        if (this.e == null) {
            dismiss();
        }
        if (!n()) {
            dismiss();
        }
    }

    @Override // android.app.DialogFragment
    public Dialog onCreateDialog(Bundle bundle) {
        if (this.h) {
            this.i = com.wandoujia.base.view.a.c(this.i, this);
        }
        Dialog dialog = new Dialog(getActivity(), R.style.no_frame_dialog);
        if (!n()) {
            return dialog;
        }
        dialog.getWindow().setSoftInputMode(3);
        dialog.setOnKeyListener(new DialogInterface.OnKeyListener() { // from class: o.qt8
            @Override // android.content.DialogInterface.OnKeyListener
            public final boolean onKey(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
                boolean p;
                p = ViewMusicInfoDialogFragment.this.p(dialogInterface, i, keyEvent);
                return p;
            }
        });
        l(dialog);
        setCancelable(false);
        return dialog;
    }

    @Override // android.app.DialogFragment, android.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        com.wandoujia.base.view.a.f(this.i);
    }

    @Override // android.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialogInterface) {
        super.onDismiss(dialogInterface);
    }

    public final /* synthetic */ boolean p(DialogInterface dialogInterface, int i, KeyEvent keyEvent) {
        if (i == 4 && keyEvent.getAction() == 0 && u()) {
            return true;
        }
        return false;
    }

    public final /* synthetic */ Void q(f fVar) {
        this.b.k = fVar.a;
        if (!H()) {
            RxBus.d().f(2);
        }
        RxBus.d().i(new RxBus.d(9, (Object) Long.MAX_VALUE));
        return null;
    }

    public final /* synthetic */ dd8 r(e eVar) {
        B(eVar);
        return null;
    }

    public final /* synthetic */ dd8 s() {
        x(new f(null, null, false));
        dismiss();
        return null;
    }

    public final void t(Dialog dialog, MediaMetadataCompat.Builder builder, long j, Bitmap bitmap) {
        if (bitmap != null && j == this.d) {
            C(dialog, bitmap);
            builder.putBitmap(MediaMetadataCompat.METADATA_KEY_ALBUM_ART, bitmap);
        }
    }

    public final void v() {
        y();
    }

    public final void x(final f fVar) {
        int i;
        sy4.b();
        Activity activity = getActivity();
        if (fVar.c) {
            i = R.string.save_music_info_success;
        } else {
            i = R.string.save_music_info_failed;
        }
        q48.m(activity, getString(i));
        setCancelable(this.g);
        if (fVar.c) {
            this.e = null;
            this.f = null;
            if (TextUtils.isEmpty(fVar.a)) {
                TaskInfo taskInfo = this.b;
                if (!taskInfo.z) {
                    taskInfo.z = true;
                    TaskInfoDBUtils.s(taskInfo.a, true);
                }
            } else {
                rx.c.K(new Callable() { // from class: o.st8
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        Void q;
                        q = ViewMusicInfoDialogFragment.this.q(fVar);
                        return q;
                    }
                }).x0(q18.b).v0(new y22());
            }
            RxBus.d().i(new RxBus.d(1021, Long.valueOf(this.b.a)));
        }
    }

    public final void y() {
        Intent intent = new Intent("android.intent.action.GET_CONTENT");
        intent.setType("image/*");
        Intent intent2 = new Intent("android.intent.action.PICK", MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
        intent.setType("image/*");
        Intent createChooser = Intent.createChooser(intent, getActivity().getString(R.string.select_image));
        createChooser.putExtra("android.intent.extra.INITIAL_INTENTS", new Intent[]{intent2});
        startActivityForResult(createChooser, 101);
    }
}
