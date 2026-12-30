package probe;

import net.minecraft.client.gui.screen.multiplayer.*;
import io.github.thevoidblock.idontwannascrollagain.ScrollRestore;
import io.github.thevoidblock.idontwannascrollagain.mixin.MultiplayerScreenAccessor;

public final class Check implements net.fabricmc.loader.api.entrypoint.PreLaunchEntrypoint {
    static final class ListWidget extends MultiplayerServerListWidget {
        int count;
        ListWidget(int n){super(null,null,400,300,20,260,36); count=n;}
        @Override protected int getEntryCount(){return count;}
    }
    public void onPreLaunch() {
        try {
            net.minecraft.SharedConstants.createGameVersion();
            net.minecraft.Bootstrap.initialize();
            if (!MultiplayerScreenAccessor.class.isAssignableFrom(MultiplayerScreen.class)) throw new AssertionError("mixin");
            int cases=0;
            for (int oldSize:new int[]{0,1,6,10,100,1000})
            for (int newSize:new int[]{0,1,6,10,100,1000}) {
                var oldList=new ListWidget(oldSize);
                var newList=new ListWidget(newSize);
                if (oldSize>10 && oldList.getMaxScroll()==0) throw new AssertionError("empty fixture");
                for(int i=0;i<=100;i++){
                    double offset=oldList.getMaxScroll()*i/100d;
                    oldList.setScrollAmount(offset);
                    ScrollRestore.apply(oldList,newList,null,null);
                    double expected=i==100 && oldList.getMaxScroll()>0 ? newList.getMaxScroll() : Math.min(offset,newList.getMaxScroll());
                    if(Math.abs(expected-newList.getScrollAmount())>0.001) throw new AssertionError("offset "+offset);
                    cases++;
                }
                ScrollRestore.apply(null,newList,null,null);
                ScrollRestore.apply(oldList,null,null,null);
            }
            var a=new net.minecraft.client.network.ServerInfo("A","a.invalid",false);
            var b=new net.minecraft.client.network.ServerInfo("B","b.invalid",false);
            var c=new net.minecraft.client.network.ServerInfo("C","c.invalid",false);
            var original=java.util.List.of(a,b,c);
            var moved=java.util.List.of(c,a,b);
            var duplicate=java.util.List.of(b,a,b);
            var removed=java.util.List.of(a,c);
            if (ScrollRestore.anchor(47.5,3,original::get,3,moved::get)!=83.5 ||
                ScrollRestore.anchor(47.5,3,original::get,3,duplicate::get)!=47.5 ||
                ScrollRestore.anchor(47.5,3,original::get,2,removed::get)!=47.5 ||
                ScrollRestore.anchor(47.5,3,duplicate::get,3,original::get)!=11.5 ||
                ScrollRestore.anchor(73,3,duplicate::get,3,moved::get)!=73 ||
                ScrollRestore.anchor(0,3,original::get,3,moved::get)!=0) throw new AssertionError("anchor");
            System.out.println("PASS server list scroll "+cases);
            Runtime.getRuntime().halt(0);
        } catch(Throwable t) {
            t.printStackTrace();
            Runtime.getRuntime().halt(3);
        }
    }
}
