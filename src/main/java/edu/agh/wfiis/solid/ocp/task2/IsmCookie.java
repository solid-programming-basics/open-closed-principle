package edu.agh.wfiis.solid.ocp.task2;

import javax.servlet.http.Cookie;


public class IsmCookie implements CookieCreator {
    @Override
    public Cookie create(String value) {
        Cookie cookie = new Cookie("ISM", value);
        cookie.setDomain("ism");
        cookie.setSecure(true);
        return cookie;
    }
}
