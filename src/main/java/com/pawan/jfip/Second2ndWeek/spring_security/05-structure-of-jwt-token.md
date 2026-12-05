# 05) Structure of JWT Token

-> a JWT TOKEN CONSISTS of THREE PARTS, SEPARATED by DOTS (.) -> Header.Payload.Signature

Ex (FULL TOKEN STRUCTURE)::

	eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9 . eyJzdWIiOiJqb2huMTIzIiwicm9sZSI6IkFETUlOIiwiZXhwIjoxNzUwMTIzNDU2fQ . 4f8b2e1a9c3d7f6e5a2b1c8d9e0f3a4b5c6d7e8f9a0b1c2d3e4f5a6b7c8d9e0f
	[----------------HEADER----------------]   [----------------------------PAYLOAD----------------------------]   [---------------------------SIGNATURE---------------------------]

1) Header

		-> CONTAINS METADATA ABOUT the TOKEN ITSELF -> TYPICALLY SPECIFIES the SIGNING ALGORITHM USED (Ex: HS256, RS256), and the TOKEN TYPE (TYPICALLY "JWT")

		-> THIS PART is BASE64-ENCODED JSON

		Ex (DECODED Header)::
			{
				"alg": "HS256",
				"typ": "JWT"
			}

2) Payload (ALSO CALLED "CLAIMS")

		-> CONTAINS the ACTUAL DATA/INFORMATION BEING TRANSMITTED ABOUT the USER (Ex: USER ID, USERNAME, ROLES, EXPIRATION TIME)

		-> THESE PIECES of INFORMATION are CALLED "CLAIMS" - THERE are 3 TYPES of CLAIMS:

				a) REGISTERED CLAIMS -> PREDEFINED, STANDARD CLAIM NAMES (Ex: "sub" - SUBJECT/USER IDENTIFIER, "iss" - ISSUER, "exp" - EXPIRATION TIME, "iat" - ISSUED AT TIME)

				b) PUBLIC CLAIMS -> CUSTOM CLAIMS DEFINED by THOSE USING JWTs, BUT REGISTERED in the IANA JWT REGISTRY (OR DEFINED to AVOID COLLISION) - LESS COMMONLY USED in TYPICAL APPLICATIONS

				c) PRIVATE CLAIMS -> CUSTOM CLAIMS CREATED to SHARE INFORMATION SPECIFIC to YOUR APPLICATION (Ex: "role", "department", "userId") - the MOST COMMONLY USED TYPE in REAL-TIME PROJECTS

		-> THIS PART is ALSO BASE64-ENCODED JSON (IMPORTANT NOTE: NOT ENCRYPTED, JUST ENCODED -> ANYONE CAN DECODE and READ THIS DATA, so we SHOULD NEVER PUT SENSITIVE INFORMATION LIKE PASSWORDS DIRECTLY in the JWT PAYLOAD)

		Ex (DECODED Payload)::
			{
				"sub": "john123",
				"role": "ADMIN",
				"iat": 1750120000,
				"exp": 1750123456
			}

3) Signature

		-> USED to VERIFY that the TOKEN HASN'T been TAMPERED WITH/MODIFIED AFTER BEING ISSUED (ENSURES INTEGRITY)

		-> CREATED by TAKING the ENCODED Header, ENCODED Payload, a SECRET KEY (KNOWN ONLY to the SERVER), and RUNNING them THROUGH the SPECIFIED SIGNING ALGORITHM (Ex: HMACSHA256)

		Ex (CONCEPTUAL SIGNATURE GENERATION)::

			HMACSHA256(
				base64UrlEncode(header) + "." + base64UrlEncode(payload),
				secretKey
			)

		-> WHEN the SERVER LATER RECEIVES the TOKEN (in a SUBSEQUENT REQUEST), it RE-COMPUTES the SIGNATURE USING the SAME ALGORITHM and SECRET KEY, and COMPARES it WITH the SIGNATURE in the RECEIVED TOKEN -> IF THEY MATCH, the TOKEN is VALID/UNTAMPERED; IF THEY DON'T MATCH, the TOKEN has been TAMPERED WITH (or the SECRET KEY USED to SIGN it WAS DIFFERENT), and the SERVER REJECTS the TOKEN

Interview Answer (Short):
"A JWT token consists of three parts separated by dots - Header, Payload, and Signature. The Header contains metadata like the signing algorithm used. The Payload contains the actual claims - information about the user like ID, roles, and expiration time - and is just Base64-encoded (not encrypted), so it shouldn't contain sensitive data like passwords. The Signature is created by running the encoded header and payload through a signing algorithm along with a secret key known only to the server, and it's used to verify the token's integrity - when the server receives a token, it recomputes the signature and compares it with the one in the token to detect any tampering."
