package edu.agh.wfiis.solid.ocp.task2;

import javax.servlet.http.Cookie;


public class SessionCookie implements CookieCreator {
    @Override
    public Cookie create(String value) {
        Cookie cookie = new Cookie("Session", value);
        cookie.setMaxAge(1000);
        cookie.setSecure(true);
        cookie.setDomain("security");
        return cookie;
    }
}
