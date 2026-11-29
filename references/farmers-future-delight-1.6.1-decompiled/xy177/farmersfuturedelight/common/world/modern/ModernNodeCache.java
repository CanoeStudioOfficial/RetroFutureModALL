/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  it.unimi.dsi.fastutil.HashCommon
 *  it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap
 */
package xy177.farmersfuturedelight.common.world.modern;

import it.unimi.dsi.fastutil.HashCommon;
import it.unimi.dsi.fastutil.longs.Long2ObjectLinkedOpenHashMap;

final class ModernNodeCache {
    private static final int SEGMENT_COUNT = 16;
    private static final int SEGMENT_CAPACITY = 4096;
    private final Segment[] segments = new Segment[16];

    ModernNodeCache() {
        for (int index = 0; index < this.segments.length; ++index) {
            this.segments[index] = new Segment();
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    double[] get(long key) {
        Segment segment;
        Segment segment2 = segment = this.segment(key);
        synchronized (segment2) {
            return (double[])segment.values.getAndMoveToLast(key);
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void put(long key, double[] values) {
        Segment segment;
        Segment segment2 = segment = this.segment(key);
        synchronized (segment2) {
            if (segment.values.getAndMoveToLast(key) != null) {
                return;
            }
            segment.values.put(key, (Object)values);
            if (segment.values.size() > 4096) {
                segment.values.removeFirst();
            }
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    int size() {
        int size = 0;
        Segment[] segmentArray = this.segments;
        int n = segmentArray.length;
        for (int i = 0; i < n; ++i) {
            Segment segment;
            Segment segment2 = segment = segmentArray[i];
            synchronized (segment2) {
                size += segment.values.size();
                continue;
            }
        }
        return size;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    void clear() {
        Segment[] segmentArray = this.segments;
        int n = segmentArray.length;
        for (int i = 0; i < n; ++i) {
            Segment segment;
            Segment segment2 = segment = segmentArray[i];
            synchronized (segment2) {
                segment.values.clear();
                continue;
            }
        }
    }

    private Segment segment(long key) {
        return this.segments[(int)(HashCommon.mix((long)key) >>> 60)];
    }

    private static final class Segment {
        private final Long2ObjectLinkedOpenHashMap<double[]> values = new Long2ObjectLinkedOpenHashMap(4096);

        private Segment() {
        }
    }
}

