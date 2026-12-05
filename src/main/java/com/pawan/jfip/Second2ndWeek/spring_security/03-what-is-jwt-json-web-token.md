# 03) What is JWT (JSON Web Token) ?

-> JWT STANDS for JSON Web Token

-> JWT is an OPEN STANDARD (RFC 7519) for SECURELY TRANSMITTING INFORMATION BETWEEN TWO PARTIES (Ex: a CLIENT and a SERVER) as a JSON OBJECT, in a COMPACT, SELF-CONTAINED, and DIGITALLY SIGNED FORMAT

-> THE TOKEN ITSELF CONTAINS ALL the NECESSARY INFORMATION (Ex: USER ID, ROLES, EXPIRATION TIME) NEEDED to VERIFY the USER's IDENTITY, WITHOUT REQUIRING the SERVER to MAINTAIN ANY SESSION STATE/STORAGE (THIS is WHY JWT is COMMONLY USED for "STATELESS" Authentication in MODERN REST APIs/Microservices)

-> JWT is "SELF-CONTAINED" -> the TOKEN ITSELF CARRIES ALL the REQUIRED USER INFO/CLAIMS, so the SERVER DOESN'T NEED to QUERY a DATABASE/SESSION STORE EVERY TIME to VALIDATE WHO the USER IS (it ONLY NEEDS to VERIFY the TOKEN's SIGNATURE)

Why is JWT "DIGITALLY SIGNED" IMPORTANT ?

		-> the SIGNATURE ENSURES the TOKEN's INTEGRITY (PROVES IT HASN'T been TAMPERED WITH AFTER BEING ISSUED by the SERVER)

		-> ANYONE CAN "READ"/DECODE a JWT's CONTENTS (the PAYLOAD is JUST BASE64-ENCODED JSON, NOT ENCRYPTED by DEFAULT) - BUT ONLY the SERVER (WHICH KNOWS the SECRET KEY USED to SIGN it) CAN VERIFY IF the TOKEN's SIGNATURE is VALID/UNTAMPERED

		-> SO, JWT PROVIDES "INTEGRITY" (TAMPER-PROOF), NOT NECESSARILY "CONFIDENTIALITY" (the DATA INSIDE is NOT HIDDEN/ENCRYPTED, UNLESS we SPECIFICALLY USE an ENCRYPTED VARIANT LIKE JWE - JSON Web Encryption, WHICH is LESS COMMONLY USED THAN the STANDARD SIGNED JWT)

Ex (a SAMPLE JWT TOKEN - JUST a LONG STRING)::

	eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJqb2huMTIzIiwicm9sZSI6IkFETUlOIiwiZXhwIjoxNzUwMTIzNDU2fQ.4f8b2e1a9c3d7f6e5a2b1c8d9e0f3a4b5c6d7e8f9a0b1c2d3e4f5a6b7c8d9e0f

Interview Answer (Short):
"JWT (JSON Web Token) is an open standard for securely transmitting information between a client and server as a compact, self-contained, digitally signed JSON object. It's called self-contained because the token itself carries all necessary user information like user ID, roles, and expiration time, meaning the server doesn't need to maintain any session state to validate the user - it only needs to verify the token's signature. Importantly, JWT provides integrity (proving the token hasn't been tampered with) but not confidentiality by default, since the payload is just Base64-encoded JSON that anyone can decode and read, not actually encrypted."
