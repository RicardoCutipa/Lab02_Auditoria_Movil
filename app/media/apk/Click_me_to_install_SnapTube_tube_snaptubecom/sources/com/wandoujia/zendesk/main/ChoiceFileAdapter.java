package com.wandoujia.zendesk.main;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.Keep;
import androidx.recyclerview.widget.BaseViewHolder;
import com.chad.library.adapter.base.BaseQuickAdapter;
import com.wandoujia.feedback.R$id;
import com.wandoujia.feedback.R$layout;
import com.wandoujia.zendesk.main.ChoiceFileAdapter;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import o.cr3;
import o.hi6;
import o.nf1;
import o.yw1;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
/* loaded from: classes4.dex */
public final class ChoiceFileAdapter extends BaseQuickAdapter {
    public static final a a = new a(null);

    @Keep
    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fHÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0010"}, d2 = {"Lcom/wandoujia/zendesk/main/ChoiceFileAdapter$ChoiceFile;", "Ljava/io/Serializable;", "url", "", "(Ljava/lang/String;)V", "getUrl", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "", "hashCode", "", "toString", "feedback_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: classes4.dex */
    public static final class ChoiceFile implements Serializable {
        @NotNull
        private final String url;

        public ChoiceFile(@NotNull String str) {
            cr3.f(str, "url");
            this.url = str;
        }

        public static /* synthetic */ ChoiceFile copy$default(ChoiceFile choiceFile, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                str = choiceFile.url;
            }
            return choiceFile.copy(str);
        }

        @NotNull
        public final String component1() {
            return this.url;
        }

        @NotNull
        public final ChoiceFile copy(@NotNull String str) {
            cr3.f(str, "url");
            return new ChoiceFile(str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof ChoiceFile) && cr3.a(this.url, ((ChoiceFile) obj).url);
        }

        @NotNull
        public final String getUrl() {
            return this.url;
        }

        public int hashCode() {
            return this.url.hashCode();
        }

        @NotNull
        public String toString() {
            String str = this.url;
            return "ChoiceFile(url=" + str + ")";
        }
    }

    /* loaded from: classes4.dex */
    public static final class a {
        public a() {
        }

        public final List a(List list) {
            int i;
            if (list != null) {
                i = list.size();
            } else {
                i = 0;
            }
            ArrayList arrayList = new ArrayList(i);
            if (list != null) {
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    arrayList.add(new ChoiceFile((String) it2.next()));
                }
            }
            return arrayList;
        }

        public /* synthetic */ a(nf1 nf1Var) {
            this();
        }
    }

    public ChoiceFileAdapter() {
        super(R$layout.item_layout_choice_file, null, 2, null);
    }

    public static final void o(BaseViewHolder baseViewHolder, ChoiceFileAdapter choiceFileAdapter, View view) {
        cr3.f(baseViewHolder, "$holder");
        cr3.f(choiceFileAdapter, "this$0");
        int adapterPosition = baseViewHolder.getAdapterPosition();
        if (adapterPosition >= 0 && adapterPosition < choiceFileAdapter.getData().size()) {
            choiceFileAdapter.remove(adapterPosition);
        }
    }

    @Override // com.chad.library.adapter.base.BaseQuickAdapter
    /* renamed from: n */
    public void convert(final BaseViewHolder baseViewHolder, ChoiceFile choiceFile) {
        cr3.f(baseViewHolder, "holder");
        cr3.f(choiceFile, "item");
        ImageView imageView = (ImageView) baseViewHolder.getView(R$id.iv_thumbnail);
        ((hi6) com.bumptech.glide.a.v(imageView.getContext()).y(choiceFile.getUrl()).c()).Y0(yw1.j()).H0(imageView);
        baseViewHolder.getView(R$id.iv_delete).setOnClickListener(new View.OnClickListener() { // from class: o.em0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                ChoiceFileAdapter.o(BaseViewHolder.this, this, view);
            }
        });
    }
}
