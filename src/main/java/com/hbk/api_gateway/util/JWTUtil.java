package com.hbk.api_gateway.util;

import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.io.Decoders;
import io.jsonwebtoken.security.Keys;

import java.security.Key;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;

public class JWTUtil {

    public static final String SECRET_KEY = "7c73c5a83fa580b5d6f8208768adc931ef3123291ac8bc335a1277a39d256d9a";

    public static void validateToken(String token) {
        Jwts.parserBuilder().setSigningKey(getSignKey()).build().parse(token);
    }

    static Key getSignKey() {
        return Keys.hmacShaKeyFor(Decoders.BASE64.decode(SECRET_KEY));
    }
}
