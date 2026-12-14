package dragon.me.solar.api.arena

import dragon.me.solar.api.gates.Gate

/** Public arena identity. Arena editing and regeneration remain plugin-owned operations. */
data class Arena(val name: String,
    val gates: List<Gate>
)
