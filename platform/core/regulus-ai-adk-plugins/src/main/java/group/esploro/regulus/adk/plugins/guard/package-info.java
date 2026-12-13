/**
 * Runtime Identity-related guards that run as ADK plugins. The first guard
 * in the BeforeModel chain is
 * {@link group.esploro.regulus.adk.plugins.guard.RegulusIdentityExpiryGuard},
 * which short-circuits any request bound to an expired
 * {@link group.esploro.regulus.identity.Identity}.
 */
package group.esploro.regulus.adk.plugins.guard;
