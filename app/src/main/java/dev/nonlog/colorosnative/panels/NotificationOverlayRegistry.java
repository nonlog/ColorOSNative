package dev.nonlog.colorosnative.panels;

import android.graphics.drawable.Drawable;
import android.view.View;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.function.Predicate;

final class NotificationOverlayRegistry {
    private final ArrayList<Entry> entries = new ArrayList<>();

    NotificationOverlayRegistry() {
    }

    void register(Drawable drawable, View view, View view2) {
        View view3;
        prune();
        Iterator<Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            if (it.next().target.get() == view) {
                it.remove();
            }
        }
        if (drawable == null || view == null || view2 == null || view.getBackground() != drawable) {
            view3 = view;
        } else {
            view3 = view;
            this.entries.add(new Entry(drawable, drawable, view3, view2, null));
        }
        if (view3 != null) {
            view3.invalidate();
        }
    }

    void registerDefault(Drawable drawable, Drawable drawable2, View view, View view2, Method method) {
        View view3;
        prune();
        Iterator<Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            if (next.target.get() == view && next.getter != null) {
                it.remove();
            }
        }
        if (drawable == null || drawable2 == null || drawable == drawable2 || view == null || view2 == null || method == null || view.getBackground() != drawable2) {
            view3 = view;
        } else {
            view3 = view;
            Entry entry = new Entry(drawable, drawable2, view3, view2, method);
            if (entry.matchesDefault()) {
                this.entries.add(entry);
            }
        }
        if (view3 != null) {
            view3.invalidate();
        }
    }

    View ownerOf(Drawable drawable) {
        return ownerOf(drawable, null, false);
    }

    View ownerOf(Drawable drawable, View view) {
        if (view == null) {
            return null;
        }
        return ownerOf(drawable, view, true);
    }

    boolean isEmpty() {
        return this.entries.isEmpty();
    }

    List<View> targetsForOwner(final View view, final View view2) {
        View view3;
        if (this.entries.isEmpty() || view == null || view2 == null) {
            return Collections.emptyList();
        }
        prune();
        if (this.entries.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList<View> arrayList = null;
        for (int i = 0, n = this.entries.size(); i < n; i++) {
            Entry entry = this.entries.get(i);
            if (entry.getter == null && entry.owner.get() == view && (view3 = entry.target.get()) != null) {
                if (arrayList == null) {
                    arrayList = new ArrayList<>(2);
                }
                arrayList.add(view3);
            }
        }
        if (arrayList == null) {
            return Collections.emptyList();
        }
        for (int i = arrayList.size() - 1; i >= 0; i--) {
            View targetView = arrayList.get(i);
            if (ownerOf(targetView.getBackground(), view2) != view) {
                arrayList.remove(i);
            }
        }
        return arrayList;
    }

    private View ownerOf(Drawable drawable, View view, boolean z) {
        prune();
        Iterator<Entry> it = this.entries.iterator();
        Drawable drawable2 = null;
        View view2 = null;
        View view3 = null;
        boolean z2 = true;
        while (it.hasNext()) {
            Entry next = it.next();
            if (next.drawable.get() == drawable) {
                if (!next.matchesDefault()) {
                    it.remove();
                    View view4 = next.target.get();
                    if (view4 != null) {
                        view4.invalidate();
                    }
                } else {
                    View view5 = next.target.get();
                    if (view2 != null && view2 != view5) {
                        return null;
                    }
                    view3 = next.owner.get();
                    Drawable drawable3 = next.background.get();
                    z2 &= drawable3 != null && drawable3.getCallback() == view5 && (next.getter == null || drawable.getCallback() == drawable3);
                    view2 = view5;
                    drawable2 = drawable3;
                }
            }
        }
        if (drawable2 != null) {
            for (Entry entry : this.entries) {
                if (entry.background.get() == drawable2 && entry.target.get() != view2) {
                    return null;
                }
            }
        }
        if (view2 == null || view3 == null || view2.getBackground() != drawable2 || !z2 || (z && !(view2.getRootView() == view && view3.getRootView() == view))) {
            return null;
        }
        return view3;
    }

    void clear() {
        invalidateAll();
        this.entries.clear();
    }

    void invalidateAll() {
        prune();
        Iterator<Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            View view = it.next().target.get();
            if (view != null) {
                view.invalidate();
            }
        }
    }

    void invalidateOwner(View view) {
        View view2;
        prune();
        if (view == null) {
            return;
        }
        for (Entry entry : this.entries) {
            if (entry.owner.get() == view && (view2 = entry.target.get()) != null) {
                view2.invalidate();
            }
        }
    }

    private void prune() {
        Iterator<Entry> it = this.entries.iterator();
        while (it.hasNext()) {
            Entry next = it.next();
            View view = next.target.get();
            Drawable drawable = next.drawable.get();
            Drawable drawable2 = next.background.get();
            if (view == null || drawable == null || drawable2 == null || next.owner.get() == null || view.getBackground() != drawable2) {
                it.remove();
                if (view != null) {
                    view.invalidate();
                }
            }
        }
    }

    private static final class Entry {
        final WeakReference<Drawable> background;
        final WeakReference<Drawable> drawable;
        final Method getter;
        final WeakReference<View> owner;
        final WeakReference<View> target;

        Entry(Drawable drawable, Drawable drawable2, View view, View view2, Method method) {
            this.drawable = new WeakReference<>(drawable);
            this.background = new WeakReference<>(drawable2);
            this.target = new WeakReference<>(view);
            this.owner = new WeakReference<>(view2);
            this.getter = method;
        }

        boolean matchesDefault() {
            if (this.getter == null) {
                return true;
            }
            Drawable drawable = this.background.get();
            Drawable drawable2 = this.drawable.get();
            if (drawable != null && drawable2 != null) {
                try {
                    if (this.getter.invoke(drawable, Reflect.EMPTY_ARGS) == drawable2) {
                        return true;
                    }
                } catch (Exception unused) {
                }
            }
            return false;
        }
    }
}
