package com.wandoujia.zendesk.main;

import android.text.Editable;
import androidx.appcompat.widget.AppCompatEditText;
import com.wandoujia.zendesk.main.ChoiceFileAdapter;
import com.wandoujia.zendesk.main.ZendeskDraftManager;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Lambda;
import o.cr3;
import o.dd8;
import o.vu2;
import org.jetbrains.annotations.Nullable;
@Metadata(d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0010\u0005\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, d2 = {"Lcom/wandoujia/zendesk/main/ZendeskDraftManager$Draft;", "draft", "Lo/dd8;", "invoke", "(Lcom/wandoujia/zendesk/main/ZendeskDraftManager$Draft;)V", "<anonymous>"}, k = 3, mv = {1, 8, 0})
/* loaded from: classes4.dex */
public final class ZendeskMainFragment$restoreFromDraft$1 extends Lambda implements vu2 {
    final /* synthetic */ ZendeskMainFragment this$0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ZendeskMainFragment$restoreFromDraft$1(ZendeskMainFragment zendeskMainFragment) {
        super(1);
        this.this$0 = zendeskMainFragment;
    }

    public static final void b(ZendeskMainFragment zendeskMainFragment) {
        int i;
        cr3.f(zendeskMainFragment, "this$0");
        AppCompatEditText appCompatEditText = zendeskMainFragment.i3().c;
        Editable text = zendeskMainFragment.i3().c.getText();
        if (text != null) {
            i = text.length();
        } else {
            i = 0;
        }
        appCompatEditText.setSelection(i);
        zendeskMainFragment.i3().l.scrollTo(0, zendeskMainFragment.i3().c.getBottom());
    }

    @Override // o.vu2
    public /* bridge */ /* synthetic */ Object invoke(Object obj) {
        invoke((ZendeskDraftManager.Draft) obj);
        return dd8.a;
    }

    public final void invoke(@Nullable ZendeskDraftManager.Draft draft) {
        if (draft != null) {
            final ZendeskMainFragment zendeskMainFragment = this.this$0;
            String detailContent = draft.getDetailContent();
            if (detailContent != null) {
                zendeskMainFragment.i3().c.setText(detailContent);
                zendeskMainFragment.i3().c.post(new Runnable() { // from class: com.wandoujia.zendesk.main.a
                    @Override // java.lang.Runnable
                    public final void run() {
                        ZendeskMainFragment$restoreFromDraft$1.b(ZendeskMainFragment.this);
                    }
                });
            }
            String contract = draft.getContract();
            if (contract != null) {
                zendeskMainFragment.i3().b.setText(contract);
            }
            List<ChoiceFileAdapter.ChoiceFile> choiceFilesList = draft.getChoiceFilesList();
            if (choiceFilesList != null) {
                ChoiceFileAdapter h3 = zendeskMainFragment.h3();
                if (h3 != null) {
                    h3.setList(choiceFilesList);
                }
                zendeskMainFragment.T3(choiceFilesList.size());
            }
        }
    }
}
