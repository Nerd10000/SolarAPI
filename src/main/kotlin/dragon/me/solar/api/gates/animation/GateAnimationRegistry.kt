package dragon.me.solar.api.gates.animation

/**
 * Server-thread registry for addon-provided gate animations.
 * Register after Solar enables and unregister the same instance when the addon disables.
 */
interface GateAnimationRegistry {
    /** Registers an animation. IDs must be unique and contain lowercase letters, digits, _ or -. */
    fun register(animation: GateAnimation)

    /** Removes this instance if it is still registered. Returns whether it was removed. */
    fun unregister(animation: GateAnimation): Boolean

    /** Returns the IDs currently available for gate configuration. */
    fun ids(): Set<String>
}
