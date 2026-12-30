package io.github.thevoidblock.idontwannascrollagain;

import net.minecraft.client.gui.screen.multiplayer.MultiplayerServerListWidget;
import net.minecraft.client.network.ServerInfo;
import net.minecraft.client.option.ServerList;
import java.util.function.IntFunction;

public final class ScrollRestore {
    private ScrollRestore() {}

    public static void apply(MultiplayerServerListWidget previous, MultiplayerServerListWidget next, ServerList before, ServerList after) {
        if (previous == null || next == null || previous == next) return;
        double offset = previous.getScrollAmount();
        if (!Double.isFinite(offset)) return;
        // Keep the last row in view if new servers appeared while refreshing.
        if (previous.getMaxScroll() > 0 && offset >= previous.getMaxScroll()) {
            offset = next.getMaxScroll();
        } else if (before != null && after != null) {
            offset = anchor(offset,before.size(),before::get,after.size(),after::get);
        }
        next.setScrollAmount(Math.max(0, Math.min(offset, next.getMaxScroll())));
    }

    // The vanilla 1.20.1 MultiplayerScreen creates 36-pixel rows.
    public static double anchor(double offset, int oldCount, IntFunction<ServerInfo> before,
                                int newCount, IntFunction<ServerInfo> after) {
        if (offset <= 0 || !Double.isFinite(offset)) return offset;
        int row = (int)(offset / 36);
        if (row >= oldCount) return offset;
        ServerInfo current = before.apply(row);
        if (uniqueIndex(current,oldCount,before) != row) return offset;
        int index = uniqueIndex(current,newCount,after);
        return index < 0 ? offset : offset + (index-row)*36.0;
    }

    private static int uniqueIndex(ServerInfo target,int count,IntFunction<ServerInfo> entries) {
        int found=-1;
        for (int i=0;i<count;i++) {
            var candidate=entries.apply(i);
            if (target.address.equals(candidate.address) && target.name.equals(candidate.name)) {
                if (found>=0) return -1;
                found=i;
            }
        }
        return found;
    }
}
