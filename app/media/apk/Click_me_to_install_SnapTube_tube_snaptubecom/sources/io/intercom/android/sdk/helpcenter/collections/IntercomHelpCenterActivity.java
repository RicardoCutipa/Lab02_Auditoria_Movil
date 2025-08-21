package io.intercom.android.sdk.helpcenter.collections;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import androidx.fragment.app.FragmentTransaction;
import io.intercom.android.sdk.R;
import io.intercom.android.sdk.helpcenter.IntercomHelpCenterBaseActivity;
import java.util.ArrayList;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.JvmStatic;
import o.cr3;
import o.nf1;
import o.ve6;
import o.vu0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\nJ\u0019\u0010\r\u001a\u00020\b2\b\u0010\f\u001a\u0004\u0018\u00010\u000bH\u0014¢\u0006\u0004\b\r\u0010\u000eJ\u0015\u0010\u000f\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000f\u0010\u0010J\u0015\u0010\u0011\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0011\u0010\u0010¨\u0006\u0013"}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/IntercomHelpCenterActivity;", "Lio/intercom/android/sdk/helpcenter/IntercomHelpCenterBaseActivity;", "<init>", "()V", "", "collectionId", "", "addToBackStack", "Lo/dd8;", "displayCollectionContent", "(Ljava/lang/String;Z)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "displayCollection", "(Ljava/lang/String;)V", "displayCollectionWithoutBackStack", "Companion", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1})
/* loaded from: classes5.dex */
public final class IntercomHelpCenterActivity extends IntercomHelpCenterBaseActivity {
    @NotNull
    private static final String COLLECTION_IDS = "COLLECTION_IDS";
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final String METRIC_PLACE = "METRIC_PLACE";

    @Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J,\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00040\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004H\u0007J\u000e\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0007R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u0010"}, d2 = {"Lio/intercom/android/sdk/helpcenter/collections/IntercomHelpCenterActivity$Companion;", "", "()V", IntercomHelpCenterActivity.COLLECTION_IDS, "", IntercomHelpCenterActivity.METRIC_PLACE, "buildIntent", "Landroid/content/Intent;", "context", "Landroid/content/Context;", "collectionIds", "", "metricPlace", "getArguments", "Lio/intercom/android/sdk/helpcenter/collections/CollectionsListArgs;", "intent", "intercom-sdk-base_release"}, k = 1, mv = {1, 5, 1}, xi = 48)
    /* loaded from: classes5.dex */
    public static final class Companion {
        private Companion() {
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Intent buildIntent$default(Companion companion, Context context, List list, String str, int i, Object obj) {
            if ((i & 2) != 0) {
                list = vu0.j();
            }
            if ((i & 4) != 0) {
                str = null;
            }
            return companion.buildIntent(context, list, str);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent buildIntent(@NotNull Context context) {
            cr3.f(context, "context");
            return buildIntent$default(this, context, null, null, 6, null);
        }

        @NotNull
        public final CollectionsListArgs getArguments(@NotNull Intent intent) {
            cr3.f(intent, "intent");
            List stringArrayListExtra = intent.getStringArrayListExtra(IntercomHelpCenterActivity.COLLECTION_IDS);
            if (stringArrayListExtra == null) {
                stringArrayListExtra = vu0.j();
            }
            String stringExtra = intent.getStringExtra(IntercomHelpCenterActivity.METRIC_PLACE);
            if (stringExtra == null) {
                stringExtra = "";
            }
            return new CollectionsListArgs(stringArrayListExtra, stringExtra);
        }

        public /* synthetic */ Companion(nf1 nf1Var) {
            this();
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent buildIntent(@NotNull Context context, @NotNull List<String> list) {
            cr3.f(context, "context");
            cr3.f(list, "collectionIds");
            return buildIntent$default(this, context, list, null, 4, null);
        }

        @JvmStatic
        @JvmOverloads
        @NotNull
        public final Intent buildIntent(@NotNull Context context, @NotNull List<String> list, @Nullable String str) {
            cr3.f(context, "context");
            cr3.f(list, "collectionIds");
            Intent intent = new Intent(context, IntercomHelpCenterActivity.class);
            if (!list.isEmpty()) {
                intent.putStringArrayListExtra(IntercomHelpCenterActivity.COLLECTION_IDS, new ArrayList<>(list));
            }
            if (str == null) {
                str = "";
            }
            intent.putExtra(IntercomHelpCenterActivity.METRIC_PLACE, str);
            intent.setFlags(268435456);
            return intent;
        }
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent buildIntent(@NotNull Context context) {
        return Companion.buildIntent(context);
    }

    private final void displayCollectionContent(String str, boolean z) {
        CollectionContentFragment newInstance = CollectionContentFragment.Companion.newInstance(str);
        String o2 = cr3.o(ve6.b(CollectionContentFragment.class).d(), "collection");
        FragmentTransaction replace = getSupportFragmentManager().beginTransaction().replace(R.id.fragment, newInstance, o2);
        cr3.e(replace, "supportFragmentManager.beginTransaction().replace(R.id.fragment, fragment, tag)");
        if (z) {
            replace.addToBackStack(o2);
        }
        replace.commit();
    }

    public final void displayCollection(@NotNull String str) {
        cr3.f(str, "collectionId");
        displayCollectionContent(str, true);
    }

    public final void displayCollectionWithoutBackStack(@NotNull String str) {
        cr3.f(str, "collectionId");
        displayCollectionContent(str, false);
    }

    @Override // io.intercom.android.sdk.helpcenter.IntercomHelpCenterBaseActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(@Nullable Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.intercom_activity_collections_list);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent buildIntent(@NotNull Context context, @NotNull List<String> list) {
        return Companion.buildIntent(context, list);
    }

    @JvmStatic
    @JvmOverloads
    @NotNull
    public static final Intent buildIntent(@NotNull Context context, @NotNull List<String> list, @Nullable String str) {
        return Companion.buildIntent(context, list, str);
    }
}
