package dragon.me.solar.api.gates

import org.bukkit.block.data.BlockData

data class GateBlock(
    val x: Int,
    val y: Int,
    val z: Int,

    val originalData: BlockData
)
