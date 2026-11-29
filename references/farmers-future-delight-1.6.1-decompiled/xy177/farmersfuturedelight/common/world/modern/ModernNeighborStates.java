/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  net.minecraft.block.state.IBlockState
 */
package xy177.farmersfuturedelight.common.world.modern;

import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReferenceArray;
import net.minecraft.block.state.IBlockState;

final class ModernNeighborStates {
    private final AtomicReferenceArray<AtomicReferenceArray<IBlockState>> sections = new AtomicReferenceArray(24);
    private final AtomicInteger populated = new AtomicInteger();
    private final AtomicInteger allocated = new AtomicInteger();

    ModernNeighborStates() {
    }

    IBlockState get(int localX, int blockY, int localZ) {
        int height = blockY - -64;
        AtomicReferenceArray<IBlockState> section = this.sections.get(height >> 4);
        return section == null ? null : section.get(ModernNeighborStates.index(localX, height, localZ));
    }

    void remember(int localX, int blockY, int localZ, IBlockState state) {
        int height = blockY - -64;
        int sectionIndex = height >> 4;
        AtomicReferenceArray<Object> section = this.sections.get(sectionIndex);
        if (section == null) {
            AtomicReferenceArray created = new AtomicReferenceArray(4096);
            if (this.sections.compareAndSet(sectionIndex, null, created)) {
                section = created;
                this.allocated.incrementAndGet();
            } else {
                section = this.sections.get(sectionIndex);
            }
        }
        if (section.compareAndSet(ModernNeighborStates.index(localX, height, localZ), null, state)) {
            this.populated.incrementAndGet();
        }
    }

    int populatedStates() {
        return this.populated.get();
    }

    int allocatedSections() {
        return this.allocated.get();
    }

    private static int index(int localX, int height, int localZ) {
        return (height & 0xF) << 8 | (localZ & 0xF) << 4 | localX & 0xF;
    }
}

