package dev.nonlog.colorosnative.panels;

import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.Insets;
import android.graphics.drawable.GradientDrawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowManager;
import android.view.WindowMetrics;
import android.content.res.Configuration;
import android.graphics.PorterDuff;
import android.view.ViewTreeObserver;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import dev.nonlog.colorosnative.nativeui.AospPanelsBridge;
import io.github.libxposed.api.XposedInterface;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.Objects;

final class RecorderTileDialog {
    private final ThreadLocal<Object> clickSource = new ThreadLocal<>();
    private final PanelRuntime r;
    private volatile Display showing;

    static final class Display {
        final Object detail;
        final AlertDialog dialog;
        private boolean finished;
        private Runnable selection;

        Display(Object obj, AlertDialog alertDialog) {
            this.detail = obj;
            this.dialog = alertDialog;
        }

        void select(Runnable runnable) {
            if (!this.finished && this.selection == null && this.dialog.isShowing()) {
                this.selection = runnable;
                this.dialog.dismiss();
            }
        }

        void finish() {
            this.finished = true;
            Runnable runnable = this.selection;
            this.selection = null;
            if (runnable != null) {
                runnable.run();
            }
        }
    }

    RecorderTileDialog(PanelRuntime panelRuntime) {
        this.r = panelRuntime;
    }

    void install() throws ReflectiveOperationException {
        Class<?> clsType = this.r.type("com.android.systemui.animation.Expandable");
        Method declaredMethod = this.r.type("com.oplus.systemui.qs.detail.interactor.OplusQSDetailInteractor").getDeclaredMethod("show", View.class);
        final XposedInterface.Invoker type = this.r.module.getInvoker(declaredMethod).setType(XposedInterface.Invoker.Type.ORIGIN);
        this.r.module.hook(declaredMethod).setId("native-panels:recorder-dialog").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$1(type, chain);
            }
        });
        this.r.module.hook(this.r.type("com.oplusos.systemui.viewdialog.domain.SysUIViewDialogInteractor").getMethod("dismissDialog", String.class)).setId("native-panels:recorder-dialog-dismiss").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$2(chain);
            }
        });
        Class<?> clsType2 = this.r.type("com.oplus.systemui.qs.tiles.ScreenRecorderTile");
        Method declaredMethod2 = clsType2.getDeclaredMethod("handleSecondaryClick", clsType);
        this.r.module.hook(declaredMethod2).setId("native-panels:recorder-dialog-source").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$3(chain);
            }
        });
        this.r.module.deoptimize(declaredMethod2);
        final Method declaredMethod3 = this.r.type(clsType2.getName() + "$OplusScreenRecordDetailAdapter$updateItem$2").getDeclaredMethod("onDetailItemClick", this.r.type("com.oplus.systemui.qs.base.dialog.OplusQSDetailItems$Item"));
        this.r.module.hook(declaredMethod3).setId("native-panels:recorder-dialog-selection").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$5(declaredMethod3, chain);
            }
        });
        Method declaredMethod4 = this.r.type("com.oplus.systemui.qs.tileex.CustomTileEx").getDeclaredMethod("handleSecondaryClick", this.r.type("com.android.systemui.plugins.qs.QSTile"), Message.class, Handler.class);
        this.r.module.hook(declaredMethod4).setId("native-panels:recorder-service-dialog-source").intercept(new XposedInterface.Hooker() {
            public final Object intercept(XposedInterface.Chain chain) throws Throwable {
                return lambda$install$6(chain);
            }
        });
        this.r.module.deoptimize(declaredMethod4);
        this.r.module.deoptimize(this.r.type("com.oplus.systemui.qs.tileex.QSTileExImpl").getDeclaredMethod("onInterceptTileMessage", declaredMethod4.getParameterTypes()));
        this.r.module.deoptimize(this.r.type("com.android.systemui.qs.tileimpl.QSTileImpl$H").getDeclaredMethod("handleMessage", Message.class));
    }

    public /* synthetic */ Object lambda$install$1(final XposedInterface.Invoker invoker, XposedInterface.Chain chain) throws Throwable {
        final Object objSource = source();
        final Object thisObject = chain.getThisObject();
        if (objSource == null || !CombinedTileClicks.recorderSpec((String) Reflect.call(thisObject, "getViewTag")) || !this.r.combinedQs.layout.hasCombinedGrid() || this.r.locked() || ((Boolean) Reflect.call(thisObject, "isShowing")).booleanValue()) {
            return chain.proceed();
        }
        final View view = (View) chain.getArg(0);
        return Boolean.valueOf(this.r.main.post(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$install$0(thisObject, objSource, invoker, view); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        }));
    }

    public /* synthetic */ void lambda$install$0(Object obj, Object obj2, XposedInterface.Invoker invoker, View view) throws Throwable {
        if (this.r.combinedQs.layout.active() && !this.r.locked() && this.showing == null) {
            try {
                if (present(obj, obj2)) {
                    return;
                }
            } catch (Throwable th) {
                this.r.combinedQs.layout.warn(th);
            }
            try {
                invoker.invoke(obj, new Object[]{view});
            } catch (Throwable th2) {
                this.r.combinedQs.layout.warn(th2);
            }
        }
    }

    public /* synthetic */ Object lambda$install$2(XposedInterface.Chain chain) throws Throwable {
        Display display = this.showing;
        if (display != null && Reflect.get(display.detail, "viewDialogInteractor") == chain.getThisObject()) {
            close(display, "instant".equals(chain.getArg(0)));
        }
        return chain.proceed();
    }

    public /* synthetic */ Object lambda$install$3(XposedInterface.Chain chain) throws Throwable {
        Object arg = chain.getArg(0);
        Objects.requireNonNull(chain);
        return withinClick(arg, chain::proceed);
    }

    public /* synthetic */ Object lambda$install$5(final Method method, XposedInterface.Chain chain) throws Throwable {
        Display display = this.showing;
        if (display == null) {
            return chain.proceed();
        }
        final Object thisObject = chain.getThisObject();
        final Object arg = chain.getArg(0);
        final Object obj = Reflect.get(thisObject, "this$0");
        if (display.detail != Reflect.get(obj, "detailInteractor")) {
            return chain.proceed();
        }
        dev.nonlog.colorosnative.nativeui.AospPanelsBridge.notifyQsDialogActivityLaunch();
        display.select(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$install$4(obj, method, thisObject, arg); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        return null;
    }

    public /* synthetic */ void lambda$install$4(Object obj, Method method, Object obj2, Object obj3) throws Throwable {
        try {
            if (this.r.locked() || ((Boolean) Reflect.call(obj, "screenRecordDisabled")).booleanValue()) {
                return;
            }
            dev.nonlog.colorosnative.nativeui.AospPanelsBridge.notifyQsDialogActivityLaunch();
            Reflect.invoke(method, obj2, obj3);
        } catch (Throwable th) {
            this.r.combinedQs.layout.warn(th);
        }
    }

    public /* synthetic */ Object lambda$install$6(XposedInterface.Chain chain) throws Throwable {
        Object obj = ((Message) chain.getArg(1)).obj;
        if (obj instanceof WeakReference) {
            WeakReference weakReference = (WeakReference) obj;
            if (CombinedTileClicks.recorderSpec((String) Reflect.call(chain.getArg(0), "getTileSpec"))) {
                Object obj2 = weakReference.get();
                Objects.requireNonNull(chain);
                return withinClick(obj2, chain::proceed);
            }
        }
        return chain.proceed();
    }

    Object withinClick(Object obj, PanelRuntime.Work work) throws Throwable {
        Object obj2 = this.clickSource.get();
        this.clickSource.set(obj);
        try {
            return work.run();
        } finally {
            if (obj2 == null) {
                this.clickSource.remove();
            } else {
                this.clickSource.set(obj2);
            }
        }
    }

    Object source() {
        return this.clickSource.get();
    }

    private boolean present(Object obj, Object obj2) throws Throwable {
        final Display display;
        Object objDialogController = this.r.motion.dialogController(obj2, "screenrecord");
        if (objDialogController == null) {
            return false;
        }
        Object obj3 = Reflect.get(this.r.provider("internetDialogManagerProvider"), "systemUIDialogFactory");
        AlertDialog alertDialog = (AlertDialog) Reflect.invoke(Reflect.method(obj3.getClass(), "create", Context.class), obj3, (Context) Reflect.call(this.r.provider("provideShadeDialogContextInteractorProvider"), "getContext"));
        Context context = (Context) Reflect.call(obj, "updateThemeContext");
        Object obj4 = Reflect.get(obj, "adapter");
        FrameLayout frameLayout = new FrameLayout(context);
        View view = (View) Reflect.invoke(this.r.type("com.android.systemui.plugins.qs.DetailAdapter").getMethod("createDetailView", Context.class, ViewGroup.class, Boolean.TYPE), obj4, context, frameLayout, false);
        if (view == null) {
            return false;
        }
        final Context dialogThemeCtx = alertDialog.getContext();
        applyDialogContentColors(dialogThemeCtx, frameLayout);
        applyDialogContentColors(dialogThemeCtx, view);
        setContent(alertDialog, frameLayout, view, (CharSequence) Reflect.call(obj4, "getTitle"));
        frameLayout.getViewTreeObserver().addOnPreDrawListener(new ViewTreeObserver.OnPreDrawListener() {
            @Override
            public boolean onPreDraw() {
                if (!alertDialog.isShowing()) {
                    if (frameLayout.getViewTreeObserver().isAlive()) {
                        frameLayout.getViewTreeObserver().removeOnPreDrawListener(this);
                    }
                    return true;
                }
                applyDialogContentColors(dialogThemeCtx, frameLayout);
                return true;
            }
        });
        Display display2 = new Display(obj, alertDialog);
        final Intent intent = (Intent) Reflect.call(obj4, "getSettingsIntent");
        if (intent != null) {
            int identifier = context.getResources().getIdentifier("quick_more_settings", "string", "com.android.systemui");
            final Object objProvider = this.r.provider("activityStarterImplProvider");
            final Method method = Reflect.method(objProvider.getClass(), "postStartActivityDismissingKeyguard", Intent.class, Integer.TYPE);
            CharSequence text = context.getText(identifier);
            display = display2;
            alertDialog.setButton(-1, text, new DialogInterface.OnClickListener() {
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i) {
                    try { lambda$present$8(display, method, objProvider, intent, dialogInterface, i); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
                }
            });
        } else {
            display = display2;
        }
        Object objProvider2 = this.r.provider("provideDialogTransitionAnimatorProvider");
        setWindowSurface(alertDialog);
        alertDialog.create();
        fitWindow(alertDialog);
        alertDialog.setOnDismissListener(new DialogInterface.OnDismissListener() {
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                try { lambda$present$9(display, dialogInterface); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
        this.showing = display;
        AospPanelsBridge.onQsDetailDialogShown(alertDialog);
        PanelMotion.clearWindowFadeForMorph(alertDialog);
        try {
            Reflect.call(obj, "onShow");
            applyDialogContentColors(dialogThemeCtx, frameLayout);
            if (this.r.motion.showWithController(alertDialog, objProvider2, objDialogController) || alertDialog.isShowing()) {
                if (!alertDialog.isShowing()) {
                    release(display);
                }
                return true;
            }
            if (!alertDialog.isShowing()) {
                release(display);
            }
            return false;
        } catch (Throwable th) {
            try {
                if (alertDialog.isShowing()) {
                    this.r.combinedQs.layout.warn(th);
                    if (!alertDialog.isShowing()) {
                        release(display);
                    }
                    return true;
                }
                throw th;
            } catch (Throwable th2) {
                if (!alertDialog.isShowing()) {
                    release(display);
                }
                try { throw th2; } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        }
    }

    public /* synthetic */ void lambda$present$8(Display display, final Method method, final Object obj, final Intent intent, DialogInterface dialogInterface, int i) throws Throwable {
        AospPanelsBridge.notifyQsDialogActivityLaunch();
        display.select(new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$present$7(method, obj, intent); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        });
    }

    public /* synthetic */ void lambda$present$7(Method method, Object obj, Intent intent) throws Throwable {
        try {
            if (this.r.locked()) {
                return;
            }
            Reflect.invoke(method, obj, intent, 0);
        } catch (Throwable th) {
            this.r.combinedQs.layout.warn(th);
        }
    }

    public /* synthetic */ void lambda$present$9(Display display, DialogInterface dialogInterface) throws Throwable {
        release(display);
    }

    static void setContent(AlertDialog alertDialog, FrameLayout frameLayout, View view, CharSequence charSequence) {
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        frameLayout.addView(view, new FrameLayout.LayoutParams(-1, (layoutParams == null || layoutParams.height <= 0) ? -2 : layoutParams.height));
        alertDialog.setView(frameLayout);
        alertDialog.setTitle(charSequence);
    }

    private static final int[] DIALOG_SURFACE_ATTRS = new int[]{android.R.attr.colorBackground, android.R.attr.dialogCornerRadius};
    private static volatile int cachedSideMarginId = -1;
    private static volatile int cachedDetailWidthId = -1;

    static void setWindowSurface(AlertDialog alertDialog) {
        TypedArray typedArrayObtainStyledAttributes = alertDialog.getContext().obtainStyledAttributes(DIALOG_SURFACE_ATTRS);
        try {
            ColorStateList colorStateList = typedArrayObtainStyledAttributes.getColorStateList(0);
            if (colorStateList != null && typedArrayObtainStyledAttributes.hasValue(1)) {
                GradientDrawable gradientDrawable = new GradientDrawable();
                gradientDrawable.setColor(colorStateList);
                gradientDrawable.setCornerRadius(typedArrayObtainStyledAttributes.getDimension(1, 0.0f));
                alertDialog.getWindow().setBackgroundDrawable(gradientDrawable);
            }
        } finally {
            typedArrayObtainStyledAttributes.recycle();
        }
    }

    private static void fitWindow(AlertDialog alertDialog) {
        Window window = alertDialog.getWindow();
        WindowMetrics currentWindowMetrics = window.getWindowManager().getCurrentWindowMetrics();
        Insets insetsIgnoringVisibility = currentWindowMetrics.getWindowInsets().getInsetsIgnoringVisibility(WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout());
        int iWidth = (currentWindowMetrics.getBounds().width() - insetsIgnoringVisibility.left) - insetsIgnoringVisibility.right;
        Resources resources = alertDialog.getContext().getResources();
        int identifier = cachedSideMarginId;
        if (identifier < 0) {
            identifier = resources.getIdentifier("qs_detail_background_side_margin", "dimen", "com.android.systemui");
            cachedSideMarginId = identifier;
        }
        int identifier2 = cachedDetailWidthId;
        if (identifier2 < 0) {
            identifier2 = resources.getIdentifier("qs_detail_width", "dimen", "com.android.systemui");
            cachedDetailWidthId = identifier2;
        }
        float f = resources.getDisplayMetrics().density;
        int iRound = identifier == 0 ? Math.round(24.0f * f) : resources.getDimensionPixelSize(identifier);
        int iRound2 = identifier2 == 0 ? Math.round(f * 312.0f) : resources.getDimensionPixelSize(identifier2);
        WindowManager.LayoutParams attributes = window.getAttributes();
        window.setLayout(cardWidth(attributes.width, iWidth, iRound, iRound2), attributes.height);
    }

    static int cardWidth(int i, int i2, int i3, int i4) {
        if (i2 <= 0) {
            return i;
        }
        int iMin = i3 == 0 ? Math.min(i2, i4) : Math.max(1, i2 - (i3 * 2));
        return i > 0 ? Math.min(i, iMin) : iMin;
    }

    private void close(final Display display, final boolean z) {
        Runnable runnable = new Runnable() {
            @Override // java.lang.Runnable
            public final void run() {
                try { lambda$close$10(display, z); } catch (Throwable _t) { throw Reflect.sneaky(_t); }
            }
        };
        if (Looper.myLooper() == this.r.main.getLooper()) {
            runnable.run();
        } else {
            this.r.main.post(runnable);
        }
    }

    public /* synthetic */ void lambda$close$10(Display display, boolean z) throws Throwable {
        if (this.showing != display) {
            return;
        }
        if (z) {
            try {
                for (Object obj : (Iterable) Reflect.call(this.r.provider("provideDialogTransitionAnimatorProvider"), "getOpenedDialogs")) {
                    if (Reflect.call(obj, "getDialog") == display.dialog) {
                        Reflect.method(obj.getClass(), "setExitAnimationDisabled", Boolean.TYPE).invoke(obj, true);
                        break;
                    }
                }
            } catch (Throwable th) {
                this.r.combinedQs.layout.warn(th);
            }
        }
        AospPanelsBridge.onQsDetailDialogDismissing(display.dialog);
        display.dialog.dismiss();
    }

    static void applyDialogContentColors(Context dialogCtx, View root) {
        if (dialogCtx == null || root == null) {
            return;
        }
        boolean isDark = (dialogCtx.getResources().getConfiguration().uiMode & Configuration.UI_MODE_NIGHT_MASK) == Configuration.UI_MODE_NIGHT_YES;
        int onSurface = dialogCtx.getColor(isDark ? android.R.color.system_neutral1_50 : android.R.color.system_neutral1_900);
        int onSurfaceVariant = dialogCtx.getColor(isDark ? android.R.color.system_neutral2_200 : android.R.color.system_neutral2_700);
        int primaryAccent = dialogCtx.getColor(isDark ? android.R.color.system_accent1_200 : android.R.color.system_accent1_600);
        tintDetailSubtree(root, onSurface, onSurfaceVariant, primaryAccent);
    }

    private static void tintDetailSubtree(View v, int onSurface, int onSurfaceVariant, int primaryAccent) {
        if (v == null) {
            return;
        }
        if (v instanceof TextView && !(v instanceof Button)) {
            TextView tv = (TextView) v;
            String resName = "";
            if (tv.getId() != View.NO_ID) {
                try {
                    resName = tv.getResources().getResourceEntryName(tv.getId()).toLowerCase();
                } catch (Throwable unused) {
                }
            }
            boolean isSecondary = resName.contains("summary") || resName.contains("secondary") || resName.contains("sub");
            int targetColor = (tv.isSelected() || tv.isActivated()) ? primaryAccent : (isSecondary ? onSurfaceVariant : onSurface);
            if (tv.getCurrentTextColor() != targetColor) {
                tv.setTextColor(targetColor);
            }
        } else if (v instanceof ImageView) {
            ImageView iv = (ImageView) v;
            int targetTint = (iv.isSelected() || iv.isActivated()) ? primaryAccent : onSurface;
            iv.setImageTintList(ColorStateList.valueOf(targetTint));
            iv.setColorFilter(targetTint, PorterDuff.Mode.SRC_IN);
            if (iv.getDrawable() != null) {
                iv.getDrawable().mutate().setTint(targetTint);
            }
        }
        if (v instanceof ViewGroup) {
            ViewGroup vg = (ViewGroup) v;
            int count = vg.getChildCount();
            for (int i = 0; i < count; i++) {
                tintDetailSubtree(vg.getChildAt(i), onSurface, onSurfaceVariant, primaryAccent);
            }
        }
    }

    private void release(Display display) {
        if (this.showing != display) {
            return;
        }
        this.showing = null;
        AospPanelsBridge.onQsDetailDialogStopped(display.dialog);
        try {
            Reflect.call(display.detail, "onDismiss");
        } catch (Throwable th) {
            this.r.combinedQs.layout.warn(th);
        }
        display.finish();
    }
}
