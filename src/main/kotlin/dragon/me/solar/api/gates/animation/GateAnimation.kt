package dragon.me.solar.api.gates.animation

import dragon.me.solar.api.gates.Gate
import dragon.me.solar.api.gates.GateBlock
import org.bukkit.block.data.BlockData
import org.bukkit.entity.BlockDisplay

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

    /** Block data configured as the gate's open state. */
    val openBlock: BlockData

    fun setBlock(block: GateBlock, data: BlockData)

    /**
     * Spawns a block display at the gate block's world position, using its original data.
     * Displays are removed automatically when playback ends or the round is cancelled.
     * Call on the server thread during playback.
     */
    fun spawnBlockDisplay(block: GateBlock): BlockDisplay
}


