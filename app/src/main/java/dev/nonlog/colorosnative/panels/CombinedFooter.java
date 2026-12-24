package dev.nonlog.colorosnative.panels;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.view.ContextThemeWrapper;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import io.github.libxposed.api.XposedInterface;
import java.lang.reflect.Method;

final class CombinedFooter {
    private static volatile int cachedDialogThemeId = -1;
    private static final int[] FOOTER_TEXT_ATTRS = new int[]{android.R.attr.textColorPrimary, android.R.attr.textColorLink};

    CombinedFooter() {
    }

    static int dialogTheme(Context context) {
        int id = cachedDialogThemeId;
        if (id < 0) {
            id = context.getResources().getIdentifier("Theme.SystemUI.Dialog", "style", "com.android.systemui");
            cachedDialogThemeId = id;
        }
        return id;
    }

    static void applyTextColors(View view, ColorStateList colorStateList, ColorStateList colorStateList2) {
        if (view instanceof TextView) {
            TextView textView = (TextView) view;
            if (colorStateList != null) {
                textView.setTextColor(colorStateList);
            }
            if (colorStateList2 != null) {
                textView.setLinkTextColor(colorStateList2);
                return;
            }
            return;
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            for (int i = 0; i < viewGroup.getChildCount(); i++) {
                applyTextColors(viewGroup.getChildAt(i), colorStateList, colorStateList2);
            }
        }
    }

    static void installDisclosure(final PanelRuntime panelRuntime) throws Exception {
        Class<?> clsType = panelRuntime.type("com.android.systemui.qs.QSSecurityFooterUtils");
        final Class<?> clsType2 = panelRuntime.type(clsType.getName() + "$1");
        panelRuntime.module.hook(panelRuntime.type("com.android.systemui.statusbar.phone.SystemUIDialog$Factory").getDeclaredMethod("create", panelRuntime.type("com.android.systemui.statusbar.phone.DialogDelegate"), Context.class, Integer.TYPE, Boolean.TYPE, Boolean.TYPE)).setId("native-panels:disclosure-window").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedFooter.lambda$installDisclosure$0(clsType2, panelRuntime, chain);
            }
        });
        panelRuntime.module.hook(clsType.getMethod("createDialogView", Context.class)).setId("native-panels:disclosure-content").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return CombinedFooter.lambda$installDisclosure$1(panelRuntime, chain);
            }
        });
        for (Method method : clsType.getDeclaredMethods()) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            if (parameterTypes.length == 4 && parameterTypes[0] == clsType && parameterTypes[1] == String.class && parameterTypes[2] == View.class) {
                panelRuntime.module.deoptimize(method);
            }
        }
    }

    static /* synthetic */ Object lambda$installDisclosure$0(Class cls, PanelRuntime panelRuntime, XposedInterface.Chain chain) throws Throwable {
        int iDialogTheme;
        if (cls.isInstance(chain.getArg(0)) && ((Integer) chain.getArg(2)).intValue() == 0 && panelRuntime.combinedQs.layout.active() && (iDialogTheme = dialogTheme((Context) chain.getArg(1))) != 0) {
            return chain.proceed(new Object[]{chain.getArg(0), chain.getArg(1), Integer.valueOf(iDialogTheme), chain.getArg(3), chain.getArg(4)});
        }
        return chain.proceed();
    }

    static /* synthetic */ Object lambda$installDisclosure$1(PanelRuntime panelRuntime, XposedInterface.Chain chain) throws Throwable {
        int iDialogTheme;
        Context context = (Context) chain.getArg(0);
        if (panelRuntime.combinedQs.layout.hasCombinedGrid() && (iDialogTheme = dialogTheme(context)) != 0) {
            ContextThemeWrapper contextThemeWrapper = new ContextThemeWrapper(context, iDialogTheme);
            View view = (View) chain.proceed(new Object[]{contextThemeWrapper});
            TypedArray typedArrayObtainStyledAttributes = contextThemeWrapper.obtainStyledAttributes(FOOTER_TEXT_ATTRS);
            try {
                applyTextColors(view, typedArrayObtainStyledAttributes.getColorStateList(0), typedArrayObtainStyledAttributes.getColorStateList(1));
                return view;
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        return chain.proceed();
    }
}
