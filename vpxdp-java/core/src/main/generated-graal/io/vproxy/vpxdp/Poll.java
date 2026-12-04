package io.vproxy.vpxdp;

import io.vproxy.pni.*;
import io.vproxy.pni.hack.*;
import io.vproxy.pni.array.*;
import java.lang.foreign.*;
import java.lang.invoke.*;
import java.nio.ByteBuffer;
import io.vproxy.pni.graal.*;
import org.graalvm.nativeimage.*;
import org.graalvm.nativeimage.c.function.*;
import org.graalvm.nativeimage.c.type.VoidPointer;
import org.graalvm.word.WordFactory;

public class Poll {
    private Poll() {
    }

    private static final Poll INSTANCE = new Poll();

    public static Poll get() {
        return INSTANCE;
    }

    private static final MethodHandle pollMH = PanamaUtils.lookupPNICriticalFunction(new PNILinkOptions(), int.class, "poll", MemorySegment.class /* fds */, int.class /* nfds */, int.class /* timeout */);

    public int poll(io.vproxy.vpxdp.PNIPollFD.Array fds, int nfds, int timeout) {
        int RESULT;
        try {
            RESULT = (int) pollMH.invokeExact((MemorySegment) (fds == null ? MemorySegment.NULL : fds.MEMORY), nfds, timeout);
        } catch (Throwable THROWABLE) {
            throw PanamaUtils.convertInvokeExactException(THROWABLE);
        }
        return RESULT;
    }
}
// metadata.generator-version: pni 0.0.20
// sha256:01c99f88c5d146107adada8091c208c48bb8362869868c3ab6c2b2c354b496da
