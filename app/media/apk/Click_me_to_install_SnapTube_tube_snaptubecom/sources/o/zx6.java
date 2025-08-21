package o;

import android.content.DialogInterface;
import android.view.View;
import com.snaptube.mixed_list.api.AnnotationEntry;
import com.snaptube.mixed_list.view.list.FlowLayout;
import com.snaptube.premium.R;
import com.snaptube.premium.log.ReportPropertyBuilder;
import com.snaptube.premium.manager.SearchHistoryManager;
import com.snaptube.premium.search.SearchHistoryFragment;
import com.trello.rxlifecycle.components.RxFragment;
import com.wandoujia.base.view.c;
import com.wandoujia.em.common.protomodel.Card;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
/* loaded from: classes4.dex */
public class zx6 extends wu4 {
    public FlowLayout m;
    public ux6 n;

    /* renamed from: o  reason: collision with root package name */
    public final Map f694o;

    public zx6(RxFragment rxFragment, View view, vc3 vc3Var) {
        super(rxFragment, view, vc3Var);
        this.f694o = new HashMap();
    }

    public static /* synthetic */ void j0(DialogInterface dialogInterface, int i) {
        SearchHistoryManager.d().b();
    }

    public final void k0(View view) {
        new c.e(view.getContext()).m(R.string.p4_search_clean_history).f(R.string.p4_search_clean_history_dialog_message).h(R.string.cancel, new DialogInterface.OnClickListener() { // from class: o.xx6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                dialogInterface.dismiss();
            }
        }).k(R.string.ok, new DialogInterface.OnClickListener() { // from class: o.yx6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                zx6.j0(dialogInterface, i);
            }
        }).p();
        ReportPropertyBuilder.e().setEventName("Click").setAction("click_recent_search_batch_delete").reportEvent();
    }

    @Override // o.wu4, o.xc3
    public void m(Card card) {
        if (card == null) {
            return;
        }
        this.n.r();
        d0(card, this.f694o);
    }

    @Override // o.xc3
    public void s(int i, View view) {
        int i2;
        LinkedList<AnnotationEntry> linkedList = new LinkedList();
        linkedList.add(new AnnotationEntry(R.id.name, 20005, AnnotationEntry.AnnotationValueType.STRING));
        for (AnnotationEntry annotationEntry : linkedList) {
            View findViewById = view.findViewById(annotationEntry.b);
            if (findViewById != null) {
                this.f694o.put(findViewById, annotationEntry);
            }
        }
        boolean z = !(this.d.get() instanceof SearchHistoryFragment);
        View findViewById2 = view.findViewById(R.id.name);
        if (z) {
            i2 = 0;
        } else {
            i2 = 8;
        }
        findViewById2.setVisibility(i2);
        this.m = (FlowLayout) view.findViewById(R.id.rv_history);
        this.n = ux6.g((RxFragment) this.d.get(), this.m, null);
        view.findViewById(R.id.ib_delete).setOnClickListener(new View.OnClickListener() { // from class: o.wx6
            @Override // android.view.View.OnClickListener
            public final void onClick(View view2) {
                zx6.this.k0(view2);
            }
        });
    }
}
