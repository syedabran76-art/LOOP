# LOOP security and end-to-end encryption plan

## Accurate security claims

The current project does NOT implement end-to-end encryption. It is a starter UI and
backend schema. Do not market it as a fully secure or fully encrypted social network.

E2EE for direct/group messages does not automatically encrypt public posts, usernames,
profile fields, follower relationships, reports, login metadata or network metadata.
Those require separate access controls and data minimization.

## Messaging requirements before release

1. Select a mature, independently reviewed E2EE protocol and maintained implementation.
2. Specify identity keys, signed prekeys, one-time prekeys, session setup, key rotation,
   multi-device support, group membership changes and key verification.
3. Keep private keys on user devices in protected storage; never upload plaintext keys.
4. Store ciphertext only on the server for message bodies.
5. Encrypt attachments locally with authenticated encryption and share file keys only
   inside the encrypted message payload.
6. Design encrypted backup and account recovery without silent key escrow.
7. Define metadata minimization and retention policies.
8. Arrange an independent cryptographic and application security audit before launch.

Do not invent a cryptographic protocol. Do not treat homemade AES/RSA code as a substitute
for a reviewed messaging protocol.

## Threat model limitations

E2EE cannot protect a compromised or unlocked endpoint. A recipient can copy, export or
photograph content. Timing, IP addresses, participant identifiers and traffic patterns may
still expose metadata unless separately minimized.

## Release gate

Do not enable a public “E2EE protected” claim until the chosen protocol is integrated,
tested across devices, independently reviewed and documented. Until then, label messaging
as unavailable or clearly marked experimental.
