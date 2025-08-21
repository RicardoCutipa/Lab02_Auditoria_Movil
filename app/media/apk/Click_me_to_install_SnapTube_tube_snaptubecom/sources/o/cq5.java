package o;

import com.dayuwuxian.clean.util.AppUtil;
import com.snaptube.premium.log.ReportPropertyBuilder;
import kotlin.Pair;
import snap.clean.boost.fast.security.master.data.GarbageType;
/* loaded from: classes2.dex */
public abstract class cq5 {

    /* loaded from: classes2.dex */
    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        static {
            int[] iArr = new int[GarbageType.values().length];
            try {
                iArr[GarbageType.TYPE_SCREENSHOTS_JUNK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[GarbageType.TYPE_DUPLICATE_PHOTO_JUNK.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[GarbageType.TYPE_SIMILAR_PHOTO_JUNK.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            a = iArr;
        }
    }

    public static final String a(GarbageType garbageType) {
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    return "photos_clean_keep";
                }
                return "photos_clean_similar";
            }
            return "photos_clean_duplicated";
        }
        return "photos_clean_screenshot";
    }

    public static final void b(GarbageType garbageType, String str, Pair pair) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        cr3.f(pair, "sizeInfo");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "click_photos_clean_similar_card";
                }
            } else {
                str2 = "click_photos_clean_duplicated_card";
            }
        } else {
            str2 = "click_photos_clean_screenshot_card";
        }
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str2).setProperty("from", str).setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).reportEvent();
    }

    public static final void c(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "photos_clean_similar_card_exposure";
                }
            } else {
                str2 = "photos_clean_duplicated_card_exposure";
            }
        } else {
            str2 = "photos_clean_screenshot_card_exposure";
        }
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str2).setProperty("from", str).reportEvent();
    }

    public static final void d(String str, Pair pair) {
        cr3.f(str, "action");
        cr3.f(pair, "sizeInfo");
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str).setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).reportEvent();
    }

    public static final void e(GarbageType garbageType, Pair pair) {
        cr3.f(garbageType, "type");
        cr3.f(pair, "sizeInfo");
        ReportPropertyBuilder.e().setEventName("Clean").setAction("photos_clean_delete_confirm_popup_confirm").setProperty("position_source", a(garbageType)).setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).reportEvent();
    }

    public static final void f(GarbageType garbageType) {
        cr3.f(garbageType, "type");
        ReportPropertyBuilder.e().setEventName("Clean").setAction("photos_clean_delete_confirm_popup_exposure").setProperty("position_source", a(garbageType)).reportEvent();
    }

    public static final void g(GarbageType garbageType, Pair pair) {
        cr3.f(garbageType, "type");
        cr3.f(pair, "sizeInfo");
        ReportPropertyBuilder.e().setEventName("Clean").setAction("photos_clean_clean_succeed").setProperty("position_source", a(garbageType)).setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).reportEvent();
    }

    public static final void h(GarbageType garbageType, String str, Pair pair) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        cr3.f(pair, "sizeInfo");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "photos_clean_similar_list_delete_selected";
                }
            } else {
                str2 = "photos_clean_duplicated_delete_selected";
            }
        } else {
            str2 = "photos_clean_screenshot_list_clean";
        }
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str2).setProperty("from", str).setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).reportEvent();
    }

    public static final void i(GarbageType garbageType, String str, Pair pair, int i) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        cr3.f(pair, "sizeInfo");
        int i2 = a.a[garbageType.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 != 3) {
                    str2 = "";
                } else {
                    str2 = "photos_clean_similar_list_exposure";
                }
            } else {
                str2 = "photos_clean_duplicated_list_exposure";
            }
        } else {
            str2 = "photos_clean_screenshot_list_exposure";
        }
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str2).setProperty("from", str).setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).setProperty("image_group_amount", Integer.valueOf(i)).reportEvent();
    }

    public static final void j(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        int i = a.a[garbageType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                str2 = "";
            } else {
                str2 = "photos_clean_similar_list_keep_all";
            }
        } else {
            str2 = "photos_clean_duplicated_keep_all";
        }
        ir0.d(str2, str);
    }

    public static final void k(GarbageType garbageType, String str, boolean z) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        if (a.a[garbageType.ordinal()] == 1) {
            if (z) {
                str2 = "photos_clean_screenshot_list_select_all";
            } else {
                str2 = "photos_clean_screenshot_list_select_invert";
            }
        } else {
            str2 = "";
        }
        ir0.d(str2, str);
    }

    public static final void l(GarbageType garbageType) {
        String str;
        cr3.f(garbageType, "type");
        int i = a.a[garbageType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                str = "";
            } else {
                str = "photos_clean_similar_preview_slide_navigation_bar";
            }
        } else {
            str = "photos_clean_duplicated_preview_slide_navigation_bar";
        }
        ir0.c(str);
    }

    public static final void m(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "photos_clean_similar_list_to_preview";
                }
            } else {
                str2 = "photos_clean_duplicated_list_to_preview";
            }
        } else {
            str2 = "photos_clean_screenshot_list_to_preview";
        }
        ir0.d(str2, str);
    }

    public static final void n(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        int i = a.a[garbageType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                str2 = "";
            } else {
                str2 = "photos_clean_similar_list_delete_directly";
            }
        } else {
            str2 = "photos_clean_duplicated_delete_directly";
        }
        ir0.d(str2, str);
    }

    public static final void o(Pair pair) {
        cr3.f(pair, "sizeInfo");
        ReportPropertyBuilder.e().setEventName("Clean").setAction("photos_clean_keep_list_clean_directly").setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).reportEvent();
    }

    public static final void p(boolean z) {
        String str;
        if (z) {
            str = "photos_clean_keep_list_select_all";
        } else {
            str = "photos_clean_keep_list_select_invert";
        }
        ir0.c(str);
    }

    public static final void q(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "photos_clean_similar_to_preview";
                }
            } else {
                str2 = "photos_clean_duplicated_to_preview";
            }
        } else {
            str2 = "photos_clean_screenshot_to_preview";
        }
        ir0.d(str2, str);
    }

    public static final void r(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        if (a.a[garbageType.ordinal()] == 1) {
            str2 = "click_photos_clean_screenshot_preview_keep";
        } else {
            str2 = "";
        }
        ir0.d(str2, str);
    }

    public static final void s(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        int i = a.a[garbageType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    str2 = "";
                } else {
                    str2 = "photos_clean_similar_slide_navigation_bar";
                }
            } else {
                str2 = "photos_clean_duplicated_slide_navigation_bar";
            }
        } else {
            str2 = "photos_clean_screenshot_slide_navigation_bar";
        }
        ir0.d(str2, str);
    }

    public static final void t(GarbageType garbageType, String str, Pair pair) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        cr3.f(pair, "sizeInfo");
        int i = a.a[garbageType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                str2 = "";
            } else {
                str2 = "photos_clean_similar_selected_photos_clean";
            }
        } else {
            str2 = "photos_clean_duplicated_selected_photos_clean";
        }
        ReportPropertyBuilder.e().setEventName("Clean").setAction(str2).setProperty("from", str).setProperty("image_file_size", Float.valueOf(AppUtil.q(((Number) pair.getSecond()).longValue()))).setProperty("image_task_amount", pair.getFirst()).reportEvent();
    }

    public static final void u(GarbageType garbageType, String str) {
        String str2;
        cr3.f(garbageType, "type");
        cr3.f(str, "from");
        int i = a.a[garbageType.ordinal()];
        if (i != 2) {
            if (i != 3) {
                str2 = "";
            } else {
                str2 = "photos_clean_similar_selected_photos_exposure";
            }
        } else {
            str2 = "photos_clean_duplicated_selected_photos_exposure";
        }
        ir0.d(str2, str);
    }
}
