package dev.nonlog.colorosnative.panels;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

final class MediaEntryBridge {
    private final Map<Object, Entry> sources = new HashMap();
    private final Map<Object, Supplied> supplied = new HashMap();
    private final Set<Object> updated = new HashSet();
    private final Set<Object> reactivated = new HashSet();
    private final Set<Object> observed = new HashSet();

    interface Store {
        void add(Object obj) throws Exception;

        default boolean dismissed() throws Exception {
            return false;
        }

        Map<?, ?> entries() throws Exception;

        void remove(Object obj, Object obj2) throws Exception;
    }

    static final class Entry {
        private final Object data;
        private final Object id;
        private final boolean playing;
        private final Object token;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Entry)) {
                return false;
            }
            Entry entry = (Entry) obj;
            return this.playing == entry.playing && Objects.equals(this.data, entry.data) && Objects.equals(this.id, entry.id) && Objects.equals(this.token, entry.token);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.data, this.id, this.token, Boolean.valueOf(this.playing)};
        }

        Entry(Object data, Object id, Object token, boolean playing) {
            this.data = data;
            this.id = id;
            this.token = token;
            this.playing = playing;
        }

        public Object data() {
            return this.data;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.playing, this.data, this.id, this.token);
        }

        public Object id() {
            return this.id;
        }

        public boolean playing() {
            return this.playing;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Entry.class, "data;id;token;playing");
        }

        public Object token() {
            return this.token;
        }
    }

    MediaEntryBridge() {
    }

    private static final class Supplied {
        private final Object source;
        private final Object stored;

        private /* synthetic */ boolean $record$equals(Object obj) {
            if (!(obj instanceof Supplied)) {
                return false;
            }
            Supplied supplied = (Supplied) obj;
            return Objects.equals(this.stored, supplied.stored) && Objects.equals(this.source, supplied.source);
        }

        private /* synthetic */ Object[] $record$getFieldsAsObjects() {
            return new Object[]{this.stored, this.source};
        }

        private Supplied(Object stored, Object source) {
            this.stored = stored;
            this.source = source;
        }

        public final boolean equals(Object obj) {
            return $record$equals(obj);
        }

        public final int hashCode() {
            return RecordSupport.m(this.stored, this.source);
        }

        public Object source() {
            return this.source;
        }

        public Object stored() {
            return this.stored;
        }

        public final String toString() {
            return RecordSupport.m($record$getFieldsAsObjects(), Supplied.class, "stored;source");
        }
    }

    void loaded(Object obj, Object obj2, Entry entry) {
        Entry entryRemove = (obj2 == null || obj2.equals(obj)) ? this.sources.get(obj) : this.sources.remove(obj2);
        if (entry.token() == null) {
            this.sources.remove(obj);
            return;
        }
        this.sources.put(obj, entry);
        this.updated.add(entry.id());
        if (entryRemove != null) {
            if (!Objects.equals(entryRemove.token(), entry.token()) || (!entryRemove.playing() && entry.playing())) {
                this.reactivated.add(entry.id());
            }
        }
    }

    void removed(Object obj) {
        this.sources.remove(obj);
    }

    void refresh(Store store) throws Exception {
        HashMap map = new HashMap();
        for (Entry entry : this.sources.values()) {
            map.put(entry.id(), entry);
        }
        this.observed.retainAll(map.keySet());
        Map<?, ?> mapEntries = store.entries();
        for (Object obj : new ArrayList(this.supplied.keySet())) {
            if (!map.containsKey(obj)) {
                Object objStored = this.supplied.get(obj).stored();
                if (mapEntries.get(obj) == objStored) {
                    store.remove(obj, objStored);
                }
                this.supplied.remove(obj);
            }
        }
        boolean zDismissed = store.dismissed();
        for (Object rawEntry : map.values()) {
            Entry entry2 = (Entry) rawEntry;
            Object objId = entry2.id();
            Object objData = entry2.data();
            Supplied supplied = this.supplied.get(objId);
            Object objStored2 = supplied == null ? null : supplied.stored();
            Object obj2 = mapEntries.get(objId);
            boolean zContains = this.observed.contains(objId);
            if (obj2 != null) {
                this.observed.add(objId);
            }
            if (CombinedMedia.canSupply(obj2, objStored2) && (!zDismissed || !zContains || this.reactivated.contains(objId))) {
                if (obj2 != null || !zContains || this.reactivated.contains(objId)) {
                    if (supplied == null || obj2 != objStored2 || supplied.source() != objData || this.updated.contains(objId)) {
                        store.add(objData);
                        mapEntries = store.entries();
                        Object obj3 = mapEntries.get(objId);
                        if (obj3 != objData && (obj3 == null || obj3 != objStored2)) {
                            obj3 = objData;
                        }
                        this.supplied.put(objId, new Supplied(obj3, objData));
                        this.observed.add(objId);
                    }
                }
            }
        }
        this.updated.clear();
        this.reactivated.clear();
    }

    void clear(Store store) throws Exception {
        if (store != null) {
            try {
                Map<?, ?> mapEntries = store.entries();
                Exception exc = null;
                for (Map.Entry<Object, Supplied> entry : this.supplied.entrySet()) {
                    Object objStored = entry.getValue().stored();
                    if (mapEntries.get(entry.getKey()) == objStored) {
                        try {
                            store.remove(entry.getKey(), objStored);
                        } catch (Exception e) {
                            if (exc == null) {
                                exc = e;
                            } else if (exc != e) {
                                exc.addSuppressed(e);
                            }
                        }
                    }
                }
                if (exc != null) {
                    throw exc;
                }
            } catch (Throwable th) {
                this.sources.clear();
                this.supplied.clear();
                this.updated.clear();
                this.reactivated.clear();
                this.observed.clear();
                throw th;
            }
        }
        this.sources.clear();
        this.supplied.clear();
        this.updated.clear();
        this.reactivated.clear();
        this.observed.clear();
    }

    int size() {
        return this.supplied.size();
    }
}
