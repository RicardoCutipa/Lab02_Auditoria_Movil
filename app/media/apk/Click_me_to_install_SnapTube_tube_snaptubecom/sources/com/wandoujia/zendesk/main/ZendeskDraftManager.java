package com.wandoujia.zendesk.main;

import android.content.SharedPreferences;
import androidx.annotation.Keep;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.wandoujia.base.config.GlobalConfig;
import com.wandoujia.zendesk.main.ChoiceFileAdapter;
import com.wandoujia.zendesk.main.ZendeskDraftManager;
import java.io.Serializable;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.d03;
import o.nf1;
import o.nn1;
import o.o18;
import o.vu2;
import o.zd0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class ZendeskDraftManager {
    public static Draft b;
    public static final ZendeskDraftManager a = new ZendeskDraftManager();
    public static final SharedPreferences c = GlobalConfig.getAppContext().getSharedPreferences("zendesk.record", 0);

    @Keep
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006¢\u0006\u0002\u0010\bJ\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0011\u0010\u0015\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003J3\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aHÖ\u0003J\t\u0010\u001b\u001a\u00020\u001cHÖ\u0001J\t\u0010\u001d\u001a\u00020\u0003HÖ\u0001R\"\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u000e\"\u0004\b\u0012\u0010\u0010¨\u0006\u001e"}, d2 = {"Lcom/wandoujia/zendesk/main/ZendeskDraftManager$Draft;", "Ljava/io/Serializable;", "detailContent", "", "contract", "choiceFilesList", "", "Lcom/wandoujia/zendesk/main/ChoiceFileAdapter$ChoiceFile;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getChoiceFilesList", "()Ljava/util/List;", "setChoiceFilesList", "(Ljava/util/List;)V", "getContract", "()Ljava/lang/String;", "setContract", "(Ljava/lang/String;)V", "getDetailContent", "setDetailContent", "component1", "component2", "component3", "copy", "equals", "", "other", "", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class Draft implements Serializable {
        @Nullable
        private List<ChoiceFileAdapter.ChoiceFile> choiceFilesList;
        @Nullable
        private String contract;
        @Nullable
        private String detailContent;

        public Draft() {
            this(null, null, null, 7, null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Draft copy$default(Draft draft, String str, String str2, List list, int i, Object obj) {
            if ((i & 1) != 0) {
                str = draft.detailContent;
            }
            if ((i & 2) != 0) {
                str2 = draft.contract;
            }
            if ((i & 4) != 0) {
                list = draft.choiceFilesList;
            }
            return draft.copy(str, str2, list);
        }

        @Nullable
        public final String component1() {
            return this.detailContent;
        }

        @Nullable
        public final String component2() {
            return this.contract;
        }

        @Nullable
        public final List<ChoiceFileAdapter.ChoiceFile> component3() {
            return this.choiceFilesList;
        }

        @NotNull
        public final Draft copy(@Nullable String str, @Nullable String str2, @Nullable List<ChoiceFileAdapter.ChoiceFile> list) {
            return new Draft(str, str2, list);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj instanceof Draft) {
                Draft draft = (Draft) obj;
                return cr3.a(this.detailContent, draft.detailContent) && cr3.a(this.contract, draft.contract) && cr3.a(this.choiceFilesList, draft.choiceFilesList);
            }
            return false;
        }

        @Nullable
        public final List<ChoiceFileAdapter.ChoiceFile> getChoiceFilesList() {
            return this.choiceFilesList;
        }

        @Nullable
        public final String getContract() {
            return this.contract;
        }

        @Nullable
        public final String getDetailContent() {
            return this.detailContent;
        }

        public int hashCode() {
            String str = this.detailContent;
            int hashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.contract;
            int hashCode2 = (hashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            List<ChoiceFileAdapter.ChoiceFile> list = this.choiceFilesList;
            return hashCode2 + (list != null ? list.hashCode() : 0);
        }

        public final void setChoiceFilesList(@Nullable List<ChoiceFileAdapter.ChoiceFile> list) {
            this.choiceFilesList = list;
        }

        public final void setContract(@Nullable String str) {
            this.contract = str;
        }

        public final void setDetailContent(@Nullable String str) {
            this.detailContent = str;
        }

        @NotNull
        public String toString() {
            String str = this.detailContent;
            String str2 = this.contract;
            List<ChoiceFileAdapter.ChoiceFile> list = this.choiceFilesList;
            return "Draft(detailContent=" + str + ", contract=" + str2 + ", choiceFilesList=" + list + ")";
        }

        public Draft(@Nullable String str, @Nullable String str2, @Nullable List<ChoiceFileAdapter.ChoiceFile> list) {
            this.detailContent = str;
            this.contract = str2;
            this.choiceFilesList = list;
        }

        public /* synthetic */ Draft(String str, String str2, List list, int i, nf1 nf1Var) {
            this((i & 1) != 0 ? null : str, (i & 2) != 0 ? null : str2, (i & 4) != 0 ? null : list);
        }
    }

    public static final void g(Draft draft) {
        String x;
        if (draft == null) {
            x = "";
        } else {
            x = d03.g().x(draft);
        }
        c.edit().putString("key.draft", x).apply();
    }

    public final void e(LifecycleCoroutineScope lifecycleCoroutineScope, vu2 vu2Var) {
        cr3.f(vu2Var, "onComplete");
        Draft draft = b;
        if (draft != null) {
            vu2Var.invoke(draft);
        } else if (lifecycleCoroutineScope != null) {
            zd0.d(lifecycleCoroutineScope, nn1.b(), null, new ZendeskDraftManager$getDraft$1(vu2Var, null), 2, null);
        }
    }

    public final void f(final Draft draft) {
        b = draft;
        o18.i(new Runnable() { // from class: o.nd9
            @Override // java.lang.Runnable
            public final void run() {
                ZendeskDraftManager.g(ZendeskDraftManager.Draft.this);
            }
        });
    }
}
