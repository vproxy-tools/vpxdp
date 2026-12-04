package io.vproxy.vpxdp;

import io.vproxy.pni.*;
import io.vproxy.pni.hack.*;
import io.vproxy.pni.graal.*;
import io.vproxy.r.org.graalvm.nativeimage.*;
import java.lang.foreign.*;
import java.nio.ByteBuffer;
import org.graalvm.nativeimage.*;
import org.graalvm.nativeimage.hosted.*;

public class NativeAccessGraalFeature implements org.graalvm.nativeimage.hosted.Feature {
    @Override
    public void duringSetup(DuringSetupAccess access) {
        /* PNIFunc & PNIRef & GraalThread */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class), PanamaHack.getCriticalOption());
        RuntimeClassInitialization.initializeAtBuildTime(GraalPNIFunc.class);
        RuntimeClassInitialization.initializeAtBuildTime(GraalPNIRef.class);
        /* ImageInfo */
        RuntimeClassInitialization.initializeAtRunTime(ImageInfoDelegate.class);
        for (var m : ImageInfo.class.getMethods()) {
            RuntimeReflection.register(m);
        }

        /* vp_xsk_add_into_map */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, int.class /* key */, MemoryLayout.class /* io.vproxy.vpxdp.XskInfo.LAYOUT.getClass() */ /* xsk */), PanamaHack.getCriticalOption());

        /* vp_mac2port_add_into_map */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, MemorySegment.class /* mac */, String.class /* ifname */), PanamaHack.getCriticalOption());

        /* vp_port2dev_add_into_map */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, String.class /* ifname */), PanamaHack.getCriticalOption());

        /* bpf_map__lookup_elem */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, MemorySegment.class /* key */, long.class /* keySize */, MemorySegment.class /* value */, long.class /* valueSize */, long.class /* flags */), PanamaHack.getCriticalOption());

        /* bpf_map__update_elem */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, MemorySegment.class /* key */, long.class /* keySize */, MemorySegment.class /* value */, long.class /* valueSize */, long.class /* flags */), PanamaHack.getCriticalOption());

        /* bpf_map__delete_elem */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, MemorySegment.class /* key */, long.class /* keySize */, long.class /* flags */), PanamaHack.getCriticalOption());

        /* bpf_map__pin */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, String.class /* path */), PanamaHack.getCriticalOption());

        /* bpf_map__unpin */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, String.class /* path */), PanamaHack.getCriticalOption());

        /* bpf_map__pin_path */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(String.class, MemorySegment.class /* self */), PanamaHack.getCriticalOption());

        /* bpf_map__get_next_key */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, MemorySegment.class /* cur */, MemorySegment.class /* nx */, long.class /* keySize */), PanamaHack.getCriticalOption());

        /* vp_bpfobj_find_map_by_name */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.BPFMap.LAYOUT.getClass() */, MemorySegment.class /* self */, String.class /* name */), PanamaHack.getCriticalOption());

        /* vp_bpfobj_release */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class /* self */), PanamaHack.getCriticalOption());

        /* vp_pkt_ether_csum */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* raw */, int.class /* len */, int.class /* flags */), PanamaHack.getCriticalOption());

        /* vp_pkt_ether_csum_ex */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* raw */, int.class /* len */, int.class /* flags */, MemoryLayout.class /* io.vproxy.vpxdp.ChecksumOut.LAYOUT.getClass() */ /* out */), PanamaHack.getCriticalOption());

        /* vp_chunk_seek */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.ChunkInfo.LAYOUT.getClass() */, MemorySegment.class /* self */, long.class /* addrOff */), PanamaHack.getCriticalOption());

        /* vp_chunk_fetch */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.ChunkInfo.LAYOUT.getClass() */, MemorySegment.class /* self */), PanamaHack.getCriticalOption());

        /* vp_chunk_release */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class /* self */, MemoryLayout.class /* io.vproxy.vpxdp.ChunkInfo.LAYOUT.getClass() */ /* chunk */), PanamaHack.getCriticalOption());

        /* poll */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* fds */, int.class /* nfds */, int.class /* timeout */));

        /* vp_umem_share */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.UMemInfo.LAYOUT.getClass() */, MemorySegment.class /* self */), PanamaHack.getCriticalOption());

        /* vp_umem_close */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class /* self */, boolean.class /* cleanBuffer */), PanamaHack.getCriticalOption());

        /* vp_xdp_fill_ring_fillup */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class /* self */), PanamaHack.getCriticalOption());

        /* vp_bpfobj_load */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.BPFObject.LAYOUT.getClass() */, String.class /* filepath */, MemorySegment.class /* maps */), PanamaHack.getCriticalOption());

        /* vp_bpfobj_attach_to_if */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.BPFObject.LAYOUT.getClass() */, String.class /* filepath */, String.class /* prog */, String.class /* ifname */, int.class /* attachFlags */), PanamaHack.getCriticalOption());

        /* vp_bpfobj_attach_to_if_and_reuse_map */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.BPFObject.LAYOUT.getClass() */, String.class /* filepath */, String.class /* prog */, String.class /* ifname */, int.class /* attachFlags */, MemorySegment.class /* maps */), PanamaHack.getCriticalOption());

        /* vp_bpfobj_detach_from_if */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, String.class /* ifname */), PanamaHack.getCriticalOption());

        /* vp_umem_create */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.UMemInfo.LAYOUT.getClass() */, int.class /* chunksCount */, int.class /* fillRingSize */, int.class /* compRingSize */, int.class /* frameSize */, int.class /* headroom */, int.class /* metaLen */), PanamaHack.getCriticalOption());

        /* vp_umem_create_flags */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.UMemInfo.LAYOUT.getClass() */, int.class /* chunksCount */, int.class /* fillRingSize */, int.class /* compRingSize */, int.class /* frameSize */, int.class /* headroom */, int.class /* metaLen */, int.class /* flags */), PanamaHack.getCriticalOption());

        /* vp_xsk_create */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(MemoryLayout.class /* io.vproxy.vpxdp.XskInfo.LAYOUT.getClass() */, String.class /* ifname */, int.class /* queueId */, MemoryLayout.class /* io.vproxy.vpxdp.UMemInfo.LAYOUT.getClass() */ /* umem */, int.class /* rxRingSize */, int.class /* txRingSize */, int.class /* xdpFlags */, int.class /* bindFlags */, int.class /* busyPollBudget */, int.class /* vpFlags */), PanamaHack.getCriticalOption());

        /* vp_xsk_close */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class /* self */), PanamaHack.getCriticalOption());

        /* vp_xdp_fetch_pkt */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, MemorySegment.class /* idxRxPtr */, MemorySegment.class /* chunkPtrs */), PanamaHack.getCriticalOption());

        /* vp_xdp_rx_release */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class /* self */, int.class /* cnt */), PanamaHack.getCriticalOption());

        /* vp_xdp_write_pkt */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, MemoryLayout.class /* io.vproxy.vpxdp.ChunkInfo.LAYOUT.getClass() */ /* chunk */), PanamaHack.getCriticalOption());

        /* vp_xdp_write_pkts */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */, int.class /* size */, MemorySegment.class /* chunkPtrs */), PanamaHack.getCriticalOption());

        /* vp_xdp_complete_tx */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(void.class, MemorySegment.class /* self */), PanamaHack.getCriticalOption());

        /* xsk_socket__fd */
        RuntimeForeignAccess.registerForDowncall(PanamaUtils.buildCriticalFunctionDescriptor(int.class, MemorySegment.class /* self */), PanamaHack.getCriticalOption());
    }
}
// metadata.generator-version: pni 0.0.21
// sha256:623b2bf59e26e2ac396d18db3afc838e940ebbd1fc31bf41b7d2a647d19306f3
