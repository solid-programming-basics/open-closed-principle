package edu.agh.wfiis.solid.ocp.task2;

import java.util.EnumMap;
import java.util.Map;

import javax.servlet.http.Cookie;


public class CookieFactory {

    private final Map<HeaderType, CookieCreator> creators =
            new EnumMap<>(HeaderType.class);

    public CookieFactory() {
        creators.put(HeaderType.SESSION, new SessionCookie());
        creators.put(HeaderType.ISM, new IsmCookie());
    }

    public Cookie create(HeaderType headerType, String value) {
        CookieCreator creator = creators.get(headerType);
        return creator.create(value);
    }
}
