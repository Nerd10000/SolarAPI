package dragon.me.solar.api.gates

import dragon.me.solar.api.arena.Arena

interface Gate {
    val id: String
    val arena: Arena

    val blocks: List<GateBlock>
    val renderMode: GateRenderMode

}
