package dragon.me.solar.api.gates.animation

import dragon.me.solar.api.gates.Gate
import dragon.me.solar.api.gates.GateBlock
import org.bukkit.block.data.BlockData

interface GateAnimation {

    val id: String

    fun create(ctx: GateAnimationCtx): GateAnimationSession

}

interface GateAnimationSession {
    fun tick(elapsedTicks: Int)

    fun finish()
}


interface GateAnimationCtx {
    val gate: Gate
    val blocks: List<GateBlock>
    val duration: Int

    fun setBlock(block: GateBlock, data: BlockData)
}
