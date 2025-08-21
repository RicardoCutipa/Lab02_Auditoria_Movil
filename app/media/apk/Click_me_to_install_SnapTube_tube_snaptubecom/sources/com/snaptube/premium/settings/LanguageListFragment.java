package com.snaptube.premium.settings;

import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import android.widget.BaseAdapter;
import android.widget.ListAdapter;
import android.widget.ListView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.appcompat.widget.Toolbar;
import com.snaptube.base.BaseFragment;
import com.snaptube.dataadapter.model.SettingChoice;
import com.snaptube.dataadapter.model.Settings;
import com.snaptube.mixed_list.data.youtube.YouTubeSettingCache;
import com.snaptube.premium.NavigationManager;
import com.snaptube.premium.R;
import com.snaptube.premium.adapter.SettingListAdapter;
import com.snaptube.premium.app.PhoenixApplication;
import com.snaptube.premium.configs.Config;
import com.snaptube.premium.notification.NotificationToolBarHelper;
import com.snaptube.premium.settings.LanguageListFragment;
import com.snaptube.util.ProductionEnv;
import com.wandoujia.base.view.c;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import o.e08;
import o.fr2;
import o.h97;
import o.io7;
import o.iz3;
import o.k93;
import o.m03;
import o.pu2;
import o.q48;
import o.qr7;
import o.qz3;
import o.ru0;
import o.rz3;
import o.u56;
import o.w3;
import o.yh;
/* loaded from: classes4.dex */
public class LanguageListFragment extends BaseFragment implements k93 {
    public static String[][] m = {new String[]{"ku", "كوردی"}, new String[]{"ur", "اردو"}, new String[]{"ar_EG", "العربية"}, new String[]{"zh", "简体中文"}, new String[]{"zh-cn", "简体中文"}, new String[]{"zh-tw", "繁體中文"}, new String[]{"zh-hk", "繁體中文"}};
    public static final String[][] n = {new String[]{"gu", "મ", "ત"}};

    /* renamed from: o  reason: collision with root package name */
    public static final Locale f464o = new Locale("en");
    public ListView f;
    public String g;
    public List h;
    public List i;
    public Dialog j;
    public qr7 k;
    public DialogInterface.OnDismissListener l = new g();

    /* loaded from: classes4.dex */
    public class a implements AdapterView.OnItemClickListener {

        /* renamed from: com.snaptube.premium.settings.LanguageListFragment$a$a  reason: collision with other inner class name */
        /* loaded from: classes4.dex */
        public class DialogInterface$OnClickListenerC0437a implements DialogInterface.OnClickListener {
            public final /* synthetic */ AdapterView a;
            public final /* synthetic */ int b;

            public DialogInterface$OnClickListenerC0437a(AdapterView adapterView, int i) {
                this.a = adapterView;
                this.b = i;
            }

            @Override // android.content.DialogInterface.OnClickListener
            public void onClick(DialogInterface dialogInterface, int i) {
                YouTubeSettingCache.c cVar = (YouTubeSettingCache.c) this.a.getAdapter().getItem(this.b);
                Object obj = cVar.a;
                if (obj instanceof SettingListAdapter.a) {
                    LanguageListFragment.this.V2((SettingListAdapter.a) obj);
                } else if (obj instanceof SettingChoice) {
                    LanguageListFragment.this.X2((BaseAdapter) this.a.getAdapter(), cVar);
                }
            }
        }

        public a() {
        }

        @Override // android.widget.AdapterView.OnItemClickListener
        public void onItemClick(AdapterView adapterView, View view, int i, long j) {
            if (!((YouTubeSettingCache.c) adapterView.getAdapter().getItem(i)).b) {
                LanguageListFragment.this.k3(adapterView.getContext(), new DialogInterface$OnClickListenerC0437a(adapterView, i));
            }
        }
    }

    /* loaded from: classes4.dex */
    public class b implements DialogInterface.OnClickListener {
        public b() {
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            dialogInterface.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class c implements DialogInterface.OnClickListener {
        public final /* synthetic */ DialogInterface.OnClickListener a;

        public c(DialogInterface.OnClickListener onClickListener) {
            this.a = onClickListener;
        }

        @Override // android.content.DialogInterface.OnClickListener
        public void onClick(DialogInterface dialogInterface, int i) {
            DialogInterface.OnClickListener onClickListener = this.a;
            if (onClickListener != null) {
                onClickListener.onClick(dialogInterface, i);
            }
            dialogInterface.dismiss();
        }
    }

    /* loaded from: classes4.dex */
    public class d implements w3 {
        public d() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Boolean bool) {
            LanguageListFragment.this.m3();
            LanguageListFragment.this.o3();
            u56.c(LanguageListFragment.this.getContext(), LanguageListFragment.this.j);
            NotificationToolBarHelper.h = true;
            LanguageListFragment.this.j3();
        }
    }

    /* loaded from: classes4.dex */
    public class e implements w3 {
        public e() {
        }

        @Override // o.w3
        /* renamed from: a */
        public void call(Throwable th) {
            LanguageListFragment.this.m3();
            LanguageListFragment.this.i3();
            q48.l(LanguageListFragment.this.getContext(), R.string.toast_operation_failed);
            u56.c(LanguageListFragment.this.getContext(), LanguageListFragment.this.j);
            ProductionEnv.throwExceptForDebugging(th);
        }
    }

    /* loaded from: classes4.dex */
    public class f implements pu2 {
        public final /* synthetic */ String a;

        public f(String str) {
            this.a = str;
        }

        @Override // o.pu2
        /* renamed from: a */
        public Boolean call(Settings settings) {
            YouTubeSettingCache.setSettings(settings);
            String b = b();
            Config.P6(b);
            LanguageListFragment.this.n3(b);
            m03.b0().c().e();
            iz3.c();
            return Boolean.TRUE;
        }

        public final String b() {
            String languageCode = YouTubeSettingCache.getLanguageCode();
            if (languageCode == null || !languageCode.startsWith(this.a)) {
                return this.a;
            }
            return languageCode;
        }
    }

    /* loaded from: classes4.dex */
    public class g implements DialogInterface.OnDismissListener {
        public g() {
        }

        @Override // android.content.DialogInterface.OnDismissListener
        public void onDismiss(DialogInterface dialogInterface) {
            if (LanguageListFragment.this.m3()) {
                LanguageListFragment.this.i3();
            }
        }
    }

    public static String Y2(String str) {
        if (f3(str)) {
            return Z2(new Locale(str));
        }
        return "";
    }

    public static String Z2(Locale locale) {
        String locale2 = locale.toString();
        int length = m.length;
        for (int i = 0; i < length; i++) {
            if (TextUtils.equals(m[i][0], locale2)) {
                return m[i][1];
            }
        }
        return l3(locale.getDisplayLanguage(locale));
    }

    public static Locale c3() {
        Locale locale = Resources.getSystem().getConfiguration().locale;
        if (!g3(locale.getLanguage())) {
            return f464o;
        }
        return locale;
    }

    private void d3() {
        Object obj;
        this.h = YouTubeSettingCache.getSettingLanguageChoiceList(TextUtils.isEmpty(Config.z2()));
        this.g = getString(R.string.default_language);
        List<YouTubeSettingCache.c> a3 = a3();
        if (ru0.c(this.h)) {
            this.i = a3;
            return;
        }
        String A2 = Config.A2();
        ArrayList arrayList = new ArrayList();
        a3.remove(0);
        for (YouTubeSettingCache.c cVar : a3) {
            if (cVar != null && (obj = cVar.a) != null && (obj instanceof SettingListAdapter.a)) {
                SettingListAdapter.a aVar = (SettingListAdapter.a) obj;
                boolean z = false;
                for (YouTubeSettingCache.c cVar2 : this.h) {
                    if (cVar2 != null) {
                        Object obj2 = cVar2.a;
                        if (obj2 instanceof SettingChoice) {
                            SettingChoice settingChoice = (SettingChoice) obj2;
                            if (TextUtils.isEmpty(aVar.d()) || TextUtils.isEmpty(settingChoice.getStringValue()) || TextUtils.equals(aVar.d().toLowerCase(), settingChoice.getStringValue().toLowerCase())) {
                                z = true;
                            }
                        }
                    }
                }
                if (!z) {
                    if (aVar.d().equals(A2)) {
                        cVar.b = true;
                    }
                    arrayList.add(cVar);
                }
            }
        }
        this.h.addAll(arrayList);
    }

    private void e3() {
        SettingListAdapter settingListAdapter;
        int findSettingChoiceSelectPos;
        if (ru0.c(this.h)) {
            settingListAdapter = new SettingListAdapter(0, this.i, this.g);
            findSettingChoiceSelectPos = b3(this.i, 0);
        } else {
            settingListAdapter = new SettingListAdapter(2, this.h, this.g);
            findSettingChoiceSelectPos = YouTubeSettingCache.findSettingChoiceSelectPos(this.h, 0);
        }
        this.f.setAdapter((ListAdapter) settingListAdapter);
        this.f.setSelection(findSettingChoiceSelectPos);
        this.f.setOnItemClickListener(new a());
    }

    public static boolean f3(String str) {
        String[][] strArr;
        for (String[] strArr2 : n) {
            if (strArr2[0].equals(str)) {
                return rz3.f(strArr2[1], strArr2[2]);
            }
        }
        return true;
    }

    public static boolean g3(String str) {
        if (TextUtils.isEmpty(str)) {
            return false;
        }
        String lowerCase = str.toLowerCase();
        for (String str2 : qz3.a) {
            if (str2.equals(lowerCase)) {
                return true;
            }
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public /* synthetic */ void h3(View view) {
        fr2.a(this).O();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void i3() {
        d3();
        e3();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void k3(Context context, DialogInterface.OnClickListener onClickListener) {
        new c.e(context).f(R.string.apply_new_language).k(R.string.ok, new c(onClickListener)).h(R.string.cancel, new b()).p();
    }

    public static String l3(String str) {
        if (str.length() == 0) {
            return str;
        }
        return Character.toUpperCase(str.charAt(0)) + str.substring(1);
    }

    public final void V2(SettingListAdapter.a aVar) {
        if (aVar.b().equals(this.g)) {
            Config.C6(true);
        } else {
            Config.C6(false);
        }
        String language = aVar.c().getLanguage();
        Config.O6(language);
        m03.b0().c().e();
        if (Build.VERSION.SDK_INT >= 25) {
            h97.a.a().n();
        }
        W2(language);
    }

    public final void W2(String str) {
        rx.c d2;
        if (TextUtils.isEmpty(str) || (d2 = PhoenixApplication.B().b().q().d(YouTubeSettingCache.getSettings(), str)) == null) {
            return;
        }
        if (this.j == null) {
            this.j = u56.a(getContext(), R.layout.dialog_loading_view, this.l);
        } else {
            u56.d(getContext(), this.j, this.l);
        }
        m3();
        this.k = d2.S(new f(str)).W(yh.c()).s0(new d(), new e());
    }

    public final void X2(BaseAdapter baseAdapter, YouTubeSettingCache.c cVar) {
        for (YouTubeSettingCache.c cVar2 : this.h) {
            if (cVar2 != null && cVar2.b) {
                cVar2.b = false;
            }
        }
        if (cVar != null) {
            cVar.b = true;
        }
        baseAdapter.notifyDataSetChanged();
        if (cVar != null) {
            Object obj = cVar.a;
            if (obj instanceof SettingChoice) {
                W2(((SettingChoice) obj).getStringValue());
            }
        }
    }

    public final List a3() {
        String[] strArr;
        ArrayList arrayList = new ArrayList();
        arrayList.add(new SettingListAdapter.a(this.g, c3()));
        for (String str : qz3.a) {
            if (f3(str)) {
                Locale locale = new Locale(str);
                arrayList.add(new SettingListAdapter.a(Z2(locale), locale));
            }
        }
        int size = arrayList.size();
        SettingListAdapter.a[] aVarArr = new SettingListAdapter.a[size];
        for (int i = 0; i < size; i++) {
            aVarArr[i] = (SettingListAdapter.a) arrayList.get(i);
        }
        Arrays.sort(aVarArr, 1, size - 1);
        ArrayList arrayList2 = new ArrayList(size);
        for (int i2 = 0; i2 < size; i2++) {
            arrayList2.add(new YouTubeSettingCache.c(aVarArr[i2], false));
        }
        return arrayList2;
    }

    public final int b3(List list, int i) {
        if (ru0.c(list)) {
            return i;
        }
        String a2 = rz3.a();
        for (int i2 = 0; i2 < list.size(); i2++) {
            if (TextUtils.equals(a2, ((SettingListAdapter.a) ((YouTubeSettingCache.c) list.get(i2)).a).c().getLanguage())) {
                return i2;
            }
        }
        return i;
    }

    public final void j3() {
        fr2.a(this).O();
        NavigationManager.e(getContext());
    }

    public final boolean m3() {
        qr7 qr7Var = this.k;
        if (qr7Var != null) {
            qr7Var.unsubscribe();
            this.k = null;
            return true;
        }
        return false;
    }

    public final void n3(String str) {
        rz3.h(str);
    }

    public final void o3() {
        e08.F();
    }

    @Override // com.snaptube.base.BaseFragment, androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        return layoutInflater.inflate(R.layout.fragment_list_view, viewGroup, false);
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        m3();
    }

    @Override // com.snaptube.base.BaseFragment, com.trello.rxlifecycle.components.RxFragment, androidx.fragment.app.Fragment
    public void onViewCreated(@NonNull View view, @Nullable Bundle bundle) {
        super.onViewCreated(view, bundle);
        Toolbar toolbar = (Toolbar) view.findViewById(R.id.toolbar);
        io7.e(view, true, false, false);
        toolbar.setTitle(R.string.language_of_snaptube);
        toolbar.setTitleTextAppearance(getContext(), R.style.SecondaryTitleTextSize);
        toolbar.setNavigationOnClickListener(new View.OnClickListener() { // from class: o.oz3
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                LanguageListFragment.this.h3(view2);
            }
        });
        this.f = (ListView) D2(R.id.list);
        d3();
        e3();
    }
}
