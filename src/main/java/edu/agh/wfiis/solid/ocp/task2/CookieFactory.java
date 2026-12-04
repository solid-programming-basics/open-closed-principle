package edu.agh.wfiis.solid.ocp.task2;

import javax.servlet.http.Cookie;

public class CookieFactory {

    public Cookie create(HeaderType headerType, String value) {
        switch (headerType) {
            case SESSION: {
                CookieCreator creator = new SessionCookie();
                return creator.create(value);
            }
            case ISM: {
                CookieCreator creator = new IsmCookie();
                return creator.create(value);
            }
            default: {
                CookieCreator creator = new DefaultCookie();
                return creator.create(value);
            }
        }
    }
}